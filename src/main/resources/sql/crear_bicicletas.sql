CREATE TABLE BICICLETAS (
                            ID NUMBER(19) PRIMARY KEY,
                            CODIGO VARCHAR2(50) NOT NULL UNIQUE,
                            MODELO VARCHAR2(100) NOT NULL,
                            TIPO VARCHAR2(20) NOT NULL,
                            MARCHAS NUMBER(10),
                            AUTONOMIA_KM NUMBER(10),

                            CONSTRAINT CK_TIPO_BICICLETA
                                CHECK (TIPO IN ('CONVENCIONAL', 'ELECTRICA')),

                            CONSTRAINT CK_DATOS_BICICLETA
                                CHECK (
                                    (TIPO = 'CONVENCIONAL'
                                        AND MARCHAS > 0
                                        AND AUTONOMIA_KM IS NULL)
                                        OR
                                    (TIPO = 'ELECTRICA'
                                        AND AUTONOMIA_KM > 0
                                        AND MARCHAS IS NULL)
                                    )
);

CREATE SEQUENCE SEQ_BICICLETAS
    START WITH 1
    INCREMENT BY 1;
// Copyright (C) 2026 Jesús Seiler — AppManagePets
// SPDX-License-Identifier: AGPL-3.0-or-later OR LicenseRef-AppManagePets-Comercial

package cl.jesus.appmanagepets;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AppManagePetsApplicationTests {

    @Test
    void elContextoArranca() {
        // Si las entidades, los repositorios o la config de seguridad estan mal
        // enlazados, falla aqui y no en produccion.
    }
}

package de.neoludolph.expense_tracker_api.Service;

import de.neoludolph.expense_tracker_api.Dto.RegisterRequest;

public interface AuthService {
    public boolean emailExists(String email);
    public void register(RegisterRequest registerRequest);
}

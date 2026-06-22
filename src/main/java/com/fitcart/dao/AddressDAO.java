package com.fitcart.dao;

import com.fitcart.model.Address;
import java.util.List;

public interface AddressDAO {

    boolean addAddress(Address address);

    List<Address> getAddressesByUserId(int userId);

    Address getAddressById(int id);

    boolean updateAddress(Address address);

    boolean deleteAddress(int id);
}
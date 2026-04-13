package com.estoque.util;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.json.JettisonMappedXmlDriver;
import com.thoughtworks.xstream.security.AnyTypePermission;

public class JSONUtil {
    public static String serializar(Object obj) {
        XStream x = new XStream(new JettisonMappedXmlDriver());
        x.addPermission(AnyTypePermission.ANY);
        return x.toXML(obj);
    }

    public static Object deserializar(String json) {
        XStream x = new XStream(new JettisonMappedXmlDriver());
        x.addPermission(AnyTypePermission.ANY);
        return x.fromXML(json);
    }
}
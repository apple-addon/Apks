package com.apple.android.music.playback.util;

import android.util.Base64;
import android.util.Xml;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PersistableMap {
    private static final String ATTRIBUTE_TYPE = "type";
    private static final String ENCODING = "UTF-8";
    private static final String TAG = "PersistableMap";
    private static final String TAG_ARRAY = "array";
    private static final String TAG_BYTE = "byte";
    private static final String TAG_CHAR = "char";
    private static final String TAG_FALSE = "false";
    private static final String TAG_FLOAT = "float";
    private static final String TAG_INT = "int";
    private static final String TAG_KEY = "key";
    private static final String TAG_LONG = "long";
    private static final String TAG_MAP = "map";
    private static final String TAG_NULL = "null";
    private static final String TAG_STRING = "string";
    private static final String TAG_TRUE = "true";
    private final C1199a<String, Object> values;

    public PersistableMap() {
        this.values = new C1199a<>();
    }

    public static PersistableMap createFromByteArray(byte[] bArr) throws IOException {
        return createFromInputStream(new ByteArrayInputStream(bArr));
    }

    public static PersistableMap createFromInputStream(InputStream inputStream) throws IOException {
        PersistableMap persistableMap = new PersistableMap();
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(inputStream, "UTF-8");
            String strNextText = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    if (TAG_KEY.equals(xmlPullParserNewPullParser.getName())) {
                        strNextText = xmlPullParserNewPullParser.nextText();
                    } else {
                        Object valueTag = readValueTag(xmlPullParserNewPullParser);
                        if (strNextText != null) {
                            persistableMap.values.put(strNextText, valueTag);
                        }
                    }
                }
            }
            return persistableMap;
        } catch (XmlPullParserException e10) {
            throw new IOException(e10);
        }
    }

    private static Object readValueTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        try {
            if (TAG_BYTE.equals(name)) {
                return Byte.valueOf(Byte.parseByte(xmlPullParser.nextText()));
            }
            if (TAG_CHAR.equals(name)) {
                return Character.valueOf(xmlPullParser.nextText().charAt(0));
            }
            if (TAG_FALSE.equals(name)) {
                return Boolean.FALSE;
            }
            if (TAG_FLOAT.equals(name)) {
                return Float.valueOf(Float.parseFloat(xmlPullParser.nextText()));
            }
            if (TAG_INT.equals(name)) {
                return Integer.valueOf(Integer.parseInt(xmlPullParser.nextText()));
            }
            if (TAG_LONG.equals(name)) {
                return Long.valueOf(Long.parseLong(xmlPullParser.nextText()));
            }
            if (TAG_NULL.equals(name)) {
                return null;
            }
            if (TAG_STRING.equals(name)) {
                return xmlPullParser.nextText();
            }
            if (TAG_TRUE.equals(name)) {
                return Boolean.TRUE;
            }
            if (TAG_ARRAY.equals(name) && TAG_BYTE.equals(xmlPullParser.getAttributeValue(null, ATTRIBUTE_TYPE))) {
                return Base64.decode(xmlPullParser.nextText(), 3);
            }
            return null;
        } catch (NullPointerException | NumberFormatException unused) {
        }
    }

    public static byte[] writeToByteArray(PersistableMap persistableMap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        writeToOutputStream(persistableMap, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void writeToOutputStream(PersistableMap persistableMap, OutputStream outputStream) throws IOException {
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(outputStream, "UTF-8");
        xmlSerializerNewSerializer.startTag(null, TAG_MAP);
        int i10 = persistableMap.values.f3600c;
        for (int i11 = 0; i11 < i10; i11++) {
            xmlSerializerNewSerializer.startTag(null, TAG_KEY);
            xmlSerializerNewSerializer.text(persistableMap.values.m2095h(i11));
            xmlSerializerNewSerializer.endTag(null, TAG_KEY);
            writeValue(xmlSerializerNewSerializer, persistableMap.values.m2099l(i11));
        }
        xmlSerializerNewSerializer.endTag(null, TAG_MAP);
        xmlSerializerNewSerializer.flush();
    }

    private static void writeValue(XmlSerializer xmlSerializer, Object obj) throws IOException {
        if (obj == null) {
            writeValueTag(xmlSerializer, TAG_NULL, null);
            return;
        }
        if (obj instanceof Boolean) {
            writeValueTag(xmlSerializer, obj.toString(), null);
            return;
        }
        if (obj instanceof Byte) {
            writeValueTag(xmlSerializer, TAG_BYTE, obj.toString());
            return;
        }
        if (obj instanceof Character) {
            writeValueTag(xmlSerializer, TAG_CHAR, obj.toString());
            return;
        }
        if (obj instanceof Float) {
            writeValueTag(xmlSerializer, TAG_FLOAT, obj.toString());
            return;
        }
        if (obj instanceof Integer) {
            writeValueTag(xmlSerializer, TAG_INT, obj.toString());
            return;
        }
        if (obj instanceof Long) {
            writeValueTag(xmlSerializer, TAG_LONG, obj.toString());
            return;
        }
        if (obj instanceof String) {
            writeValueTag(xmlSerializer, TAG_STRING, obj.toString());
        } else if (obj instanceof byte[]) {
            xmlSerializer.startTag(null, TAG_ARRAY);
            xmlSerializer.attribute(null, ATTRIBUTE_TYPE, TAG_BYTE);
            xmlSerializer.text(Base64.encodeToString((byte[]) obj, 3));
            xmlSerializer.endTag(null, TAG_ARRAY);
        }
    }

    private static void writeValueTag(XmlSerializer xmlSerializer, String str, String str2) throws IOException {
        xmlSerializer.startTag(null, str);
        if (str2 != null) {
            xmlSerializer.text(str2);
        }
        xmlSerializer.endTag(null, str);
    }

    public void clear() {
        this.values.clear();
    }

    public boolean containsKey(String str) {
        return this.values.containsKey(str);
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public byte getByte(String str) {
        return getByte(str, (byte) 0);
    }

    public byte[] getByteArray(String str) {
        return getByteArray(str, null);
    }

    public char getChar(String str) {
        return getChar(str, (char) 0);
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public String getString(String str) {
        return getString(str, null);
    }

    public Set<String> keySet() {
        return this.values.keySet();
    }

    public void putBoolean(String str, boolean z10) {
        this.values.put(str, Boolean.valueOf(z10));
    }

    public void putByte(String str, byte b10) {
        this.values.put(str, Byte.valueOf(b10));
    }

    public void putByteArray(String str, byte[] bArr) {
        this.values.put(str, bArr);
    }

    public void putChar(String str, char c10) {
        this.values.put(str, Character.valueOf(c10));
    }

    public void putFloat(String str, float f10) {
        this.values.put(str, Float.valueOf(f10));
    }

    public void putInt(String str, int i10) {
        this.values.put(str, Integer.valueOf(i10));
    }

    public void putLong(String str, long j10) {
        this.values.put(str, Long.valueOf(j10));
    }

    public void putString(String str, String str2) {
        this.values.put(str, str2);
    }

    public boolean getBoolean(String str, boolean z10) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof Boolean)) ? ((Boolean) obj).booleanValue() : z10;
    }

    public byte getByte(String str, byte b10) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof Byte)) ? ((Byte) obj).byteValue() : b10;
    }

    public byte[] getByteArray(String str, byte[] bArr) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof byte[])) ? (byte[]) obj : bArr;
    }

    public char getChar(String str, char c10) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof Character)) ? ((Character) obj).charValue() : c10;
    }

    public float getFloat(String str, float f10) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof Float)) ? ((Float) obj).floatValue() : f10;
    }

    public int getInt(String str, int i10) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof Integer)) ? ((Integer) obj).intValue() : i10;
    }

    public long getLong(String str, long j10) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof Long)) ? ((Long) obj).longValue() : j10;
    }

    public String getString(String str, String str2) {
        Object obj = this.values.get(str);
        return (obj != null && (obj instanceof String)) ? (String) obj : str2;
    }

    public PersistableMap(int i10) {
        this.values = new C1199a<>(i10);
    }
}

package com.apple.android.music.storeapi.bplist;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import p000A.C0001b;
import p134G4.C1505A;
import p196J4.C2802w1;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15332h {

    /* JADX INFO: renamed from: a */
    public static SAXParserFactory f51941a;

    static {
        Logger.getLogger("XmlPlistParser");
    }

    /* JADX INFO: renamed from: a */
    public static C15325a m19207a(InputStream inputStream) throws ParserConfigurationException, SAXException, IOException {
        if (f51941a == null) {
            f51941a = SAXParserFactory.newInstance();
        }
        SAXParser sAXParserNewSAXParser = f51941a.newSAXParser();
        a aVar = new a();
        aVar.f51942a = new ArrayDeque();
        aVar.f51943b = new ArrayDeque();
        aVar.f51944c = null;
        aVar.f51945d = null;
        aVar.f51946e = null;
        aVar.f51947f = null;
        sAXParserNewSAXParser.parse(inputStream, aVar);
        return aVar.f51947f;
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends DefaultHandler {

        /* JADX INFO: renamed from: a */
        public ArrayDeque f51942a;

        /* JADX INFO: renamed from: b */
        public ArrayDeque f51943b;

        /* JADX INFO: renamed from: c */
        public String f51944c;

        /* JADX INFO: renamed from: d */
        public Serializable f51945d;

        /* JADX INFO: renamed from: e */
        public StringBuilder f51946e;

        /* JADX INFO: renamed from: f */
        public C15325a f51947f;

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void characters(char[] cArr, int i10, int i11) throws SAXException {
            String str = new String(cArr, i10, i11);
            String str2 = (String) this.f51943b.peek();
            if (str2 == null || str2.length() == 0) {
                throw new SAXException(C0001b.m5e("Invalid tag=", str2));
            }
            switch (str2) {
                case "string":
                case "key":
                case "data":
                case "date":
                case "real":
                case "true":
                case "false":
                case "integer":
                    this.f51946e.append(str);
                    return;
                default:
                    return;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endDocument() throws SAXException {
            if (!this.f51942a.isEmpty() || !this.f51943b.isEmpty()) {
                throw new SAXException("End Of Document while parsing!");
            }
        }

        /* JADX WARN: Code duplicated, block: B:49:0x009c  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Type inference failed for: r5v17, types: [byte[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r5v18, types: [byte[], java.io.Serializable] */
        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endElement(String str, String str2, String str3) throws SAXException {
            byte b10;
            if (str3 == null || str3.length() == 0) {
                throw new SAXException(C0001b.m5e("Invalid qName=", str3));
            }
            String str4 = (String) this.f51943b.pop();
            if (!str3.equals(str4)) {
                throw new SAXException(C2802w1.m4655d("tag mismatch open=", str4, ", close=", str3));
            }
            try {
                try {
                    switch (str3.hashCode()) {
                        case -891985903:
                            if (!str3.equals("string")) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        case 106079:
                            if (!str3.equals("key")) {
                                b10 = -1;
                            } else {
                                b10 = 6;
                            }
                            break;
                        case 3076010:
                            if (!str3.equals("data")) {
                                b10 = -1;
                            } else {
                                b10 = 7;
                            }
                            break;
                        case 3076014:
                            if (!str3.equals("date")) {
                                b10 = -1;
                            } else {
                                b10 = 8;
                            }
                            break;
                        case 3083190:
                            if (!str3.equals("dict")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 3496350:
                            if (!str3.equals("real")) {
                                b10 = -1;
                            } else {
                                b10 = 10;
                            }
                            break;
                        case 3569038:
                            if (!str3.equals("true")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case 93090393:
                            if (!str3.equals("array")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 97196323:
                            if (!str3.equals("false")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 106756366:
                            if (!str3.equals("plist")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1958052158:
                            if (!str3.equals("integer")) {
                                b10 = -1;
                            } else {
                                b10 = 9;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    ArrayDeque arrayDeque = this.f51942a;
                    switch (b10) {
                        case 0:
                        case 1:
                        case 2:
                            arrayDeque.pop();
                            break;
                        case 3:
                            this.f51945d = Boolean.TRUE;
                            break;
                        case 4:
                            this.f51945d = Boolean.FALSE;
                            break;
                        case 5:
                            this.f51945d = this.f51946e.toString();
                            break;
                        case 6:
                            this.f51944c = this.f51946e.toString();
                            break;
                        case 7:
                            String strReplaceAll = this.f51946e.toString().replaceAll("\\s+", "");
                            if (strReplaceAll.length() >= 1) {
                                this.f51945d = C15329e.m19204a(strReplaceAll.getBytes(C16311C.ASCII_NAME));
                            } else {
                                this.f51945d = new byte[0];
                            }
                            break;
                        case 8:
                            this.f51945d = C15331g.f51940a.parse(this.f51946e.toString());
                            break;
                        case 9:
                            this.f51945d = Long.valueOf(this.f51946e.toString());
                            break;
                        case 10:
                            String string = this.f51946e.toString();
                            if (string.equalsIgnoreCase("nan")) {
                                this.f51945d = Double.valueOf(Double.NaN);
                            } else if (string.equalsIgnoreCase("+infinity") || string.equalsIgnoreCase("+inf") || string.equalsIgnoreCase("infinity")) {
                                this.f51945d = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (string.equalsIgnoreCase("-infinity") || string.equalsIgnoreCase("-inf")) {
                                this.f51945d = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else {
                                this.f51945d = Double.valueOf(string);
                            }
                            break;
                        default:
                            throw new SAXException("Invalid qName=".concat(str3));
                    }
                    this.f51946e = null;
                    String str5 = this.f51944c;
                    if (str5 != null && this.f51945d != null) {
                        Object objPeek = arrayDeque.peek();
                        if (!(objPeek instanceof Map)) {
                            throw new SAXException(C1505A.m2595b(objPeek, "Invalid hierarchy - key value pair found for non dictionary container="));
                        }
                        ((Map) objPeek).put(this.f51944c, this.f51945d);
                        this.f51944c = null;
                        this.f51945d = null;
                        return;
                    }
                    if (str5 != null || this.f51945d == null) {
                        return;
                    }
                    Object objPeek2 = arrayDeque.peek();
                    if (objPeek2 instanceof C15325a) {
                        ((C15325a) objPeek2).m19187a(this.f51945d);
                    } else {
                        if (!(objPeek2 instanceof List)) {
                            throw new SAXException(C1505A.m2595b(objPeek2, "Invalid hierarchy - key is missing for dictionary container="));
                        }
                        ((List) objPeek2).add(this.f51945d);
                    }
                    this.f51945d = null;
                } catch (Exception e10) {
                    throw new SAXException("Parse Error", e10);
                }
            } catch (Throwable th2) {
                this.f51946e = null;
                throw th2;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            String str4;
            String str5;
            if (str3 == null || str3.length() == 0) {
                throw new SAXException(C0001b.m5e("Invalid qName=", str3));
            }
            this.f51943b.push(str3);
            ArrayDeque arrayDeque = this.f51942a;
            switch (str3) {
                case "string":
                case "key":
                case "data":
                case "date":
                case "real":
                case "true":
                case "false":
                case "integer":
                    this.f51946e = new StringBuilder();
                    return;
                case "dict":
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object objPeek = arrayDeque.peek();
                    if (objPeek instanceof C15325a) {
                        ((C15325a) objPeek).m19187a(linkedHashMap);
                    } else if (objPeek instanceof List) {
                        ((List) objPeek).add(linkedHashMap);
                    } else {
                        if (!(objPeek instanceof Map) || (str4 = this.f51944c) == null) {
                            throw new SAXException("Invalid hierarchy");
                        }
                        ((Map) objPeek).put(str4, linkedHashMap);
                        this.f51944c = null;
                    }
                    arrayDeque.push(linkedHashMap);
                    return;
                case "array":
                    ArrayList arrayList = new ArrayList();
                    Object objPeek2 = arrayDeque.peek();
                    if (objPeek2 instanceof C15325a) {
                        ((C15325a) objPeek2).m19187a(arrayList);
                    } else if (objPeek2 instanceof List) {
                        ((List) objPeek2).add(arrayList);
                    } else {
                        if (!(objPeek2 instanceof Map) || (str5 = this.f51944c) == null) {
                            throw new SAXException("Invalid hierarchy");
                        }
                        ((Map) objPeek2).put(str5, arrayList);
                        this.f51944c = null;
                    }
                    arrayDeque.push(arrayList);
                    return;
                case "plist":
                    C15325a c15325a = new C15325a();
                    this.f51947f = c15325a;
                    arrayDeque.push(c15325a);
                    return;
                default:
                    throw new SAXException("Invalid qName=".concat(str3));
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startDocument() throws SAXException {
        }
    }
}

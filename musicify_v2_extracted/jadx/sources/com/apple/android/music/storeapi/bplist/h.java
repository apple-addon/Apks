package com.apple.android.music.storeapi.bplist;

import G4.A;
import J4.C1480w1;
import com.google.android.exoplayer2.C;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SAXParserFactory f50570a;

    static {
        Logger.getLogger("XmlPlistParser");
    }

    public static com.apple.android.music.storeapi.bplist.a a(InputStream inputStream) throws ParserConfigurationException, SAXException, IOException {
        if (f50570a == null) {
            f50570a = SAXParserFactory.newInstance();
        }
        SAXParser sAXParserNewSAXParser = f50570a.newSAXParser();
        a aVar = new a();
        aVar.f50571a = new ArrayDeque();
        aVar.f50572b = new ArrayDeque();
        aVar.f50573c = null;
        aVar.f50574d = null;
        aVar.f50575e = null;
        aVar.f50576f = null;
        sAXParserNewSAXParser.parse(inputStream, aVar);
        return aVar.f50576f;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends DefaultHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayDeque f50571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayDeque f50572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f50573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Serializable f50574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public StringBuilder f50575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.apple.android.music.storeapi.bplist.a f50576f;

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void characters(char[] cArr, int i10, int i11) throws SAXException {
            String str = new String(cArr, i10, i11);
            String str2 = (String) this.f50572b.peek();
            if (str2 == null || str2.length() == 0) {
                throw new SAXException(A.b.e("Invalid tag=", str2));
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
                    this.f50575e.append(str);
                    return;
                default:
                    return;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endDocument() throws SAXException {
            if (!this.f50571a.isEmpty() || !this.f50572b.isEmpty()) {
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
                throw new SAXException(A.b.e("Invalid qName=", str3));
            }
            String str4 = (String) this.f50572b.pop();
            if (!str3.equals(str4)) {
                throw new SAXException(C1480w1.d("tag mismatch open=", str4, ", close=", str3));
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
                    ArrayDeque arrayDeque = this.f50571a;
                    switch (b10) {
                        case 0:
                        case 1:
                        case 2:
                            arrayDeque.pop();
                            break;
                        case 3:
                            this.f50574d = Boolean.TRUE;
                            break;
                        case 4:
                            this.f50574d = Boolean.FALSE;
                            break;
                        case 5:
                            this.f50574d = this.f50575e.toString();
                            break;
                        case 6:
                            this.f50573c = this.f50575e.toString();
                            break;
                        case 7:
                            String strReplaceAll = this.f50575e.toString().replaceAll("\\s+", "");
                            if (strReplaceAll.length() >= 1) {
                                this.f50574d = e.a(strReplaceAll.getBytes(C.ASCII_NAME));
                            } else {
                                this.f50574d = new byte[0];
                            }
                            break;
                        case 8:
                            this.f50574d = g.f50569a.parse(this.f50575e.toString());
                            break;
                        case 9:
                            this.f50574d = Long.valueOf(this.f50575e.toString());
                            break;
                        case 10:
                            String string = this.f50575e.toString();
                            if (string.equalsIgnoreCase("nan")) {
                                this.f50574d = Double.valueOf(Double.NaN);
                            } else if (string.equalsIgnoreCase("+infinity") || string.equalsIgnoreCase("+inf") || string.equalsIgnoreCase("infinity")) {
                                this.f50574d = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (string.equalsIgnoreCase("-infinity") || string.equalsIgnoreCase("-inf")) {
                                this.f50574d = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else {
                                this.f50574d = Double.valueOf(string);
                            }
                            break;
                        default:
                            throw new SAXException("Invalid qName=".concat(str3));
                    }
                    this.f50575e = null;
                    String str5 = this.f50573c;
                    if (str5 != null && this.f50574d != null) {
                        Object objPeek = arrayDeque.peek();
                        if (!(objPeek instanceof Map)) {
                            throw new SAXException(A.b(objPeek, "Invalid hierarchy - key value pair found for non dictionary container="));
                        }
                        ((Map) objPeek).put(this.f50573c, this.f50574d);
                        this.f50573c = null;
                        this.f50574d = null;
                        return;
                    }
                    if (str5 != null || this.f50574d == null) {
                        return;
                    }
                    Object objPeek2 = arrayDeque.peek();
                    if (objPeek2 instanceof com.apple.android.music.storeapi.bplist.a) {
                        ((com.apple.android.music.storeapi.bplist.a) objPeek2).a(this.f50574d);
                    } else {
                        if (!(objPeek2 instanceof List)) {
                            throw new SAXException(A.b(objPeek2, "Invalid hierarchy - key is missing for dictionary container="));
                        }
                        ((List) objPeek2).add(this.f50574d);
                    }
                    this.f50574d = null;
                } catch (Exception e10) {
                    throw new SAXException("Parse Error", e10);
                }
            } catch (Throwable th2) {
                this.f50575e = null;
                throw th2;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            String str4;
            String str5;
            if (str3 == null || str3.length() == 0) {
                throw new SAXException(A.b.e("Invalid qName=", str3));
            }
            this.f50572b.push(str3);
            ArrayDeque arrayDeque = this.f50571a;
            switch (str3) {
                case "string":
                case "key":
                case "data":
                case "date":
                case "real":
                case "true":
                case "false":
                case "integer":
                    this.f50575e = new StringBuilder();
                    return;
                case "dict":
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object objPeek = arrayDeque.peek();
                    if (objPeek instanceof com.apple.android.music.storeapi.bplist.a) {
                        ((com.apple.android.music.storeapi.bplist.a) objPeek).a(linkedHashMap);
                    } else if (objPeek instanceof List) {
                        ((List) objPeek).add(linkedHashMap);
                    } else {
                        if (!(objPeek instanceof Map) || (str4 = this.f50573c) == null) {
                            throw new SAXException("Invalid hierarchy");
                        }
                        ((Map) objPeek).put(str4, linkedHashMap);
                        this.f50573c = null;
                    }
                    arrayDeque.push(linkedHashMap);
                    return;
                case "array":
                    ArrayList arrayList = new ArrayList();
                    Object objPeek2 = arrayDeque.peek();
                    if (objPeek2 instanceof com.apple.android.music.storeapi.bplist.a) {
                        ((com.apple.android.music.storeapi.bplist.a) objPeek2).a(arrayList);
                    } else if (objPeek2 instanceof List) {
                        ((List) objPeek2).add(arrayList);
                    } else {
                        if (!(objPeek2 instanceof Map) || (str5 = this.f50573c) == null) {
                            throw new SAXException("Invalid hierarchy");
                        }
                        ((Map) objPeek2).put(str5, arrayList);
                        this.f50573c = null;
                    }
                    arrayDeque.push(arrayList);
                    return;
                case "plist":
                    com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
                    this.f50576f = aVar;
                    arrayDeque.push(aVar);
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

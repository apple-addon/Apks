package com.apple.android.music.storeapi.bplist;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import p133G3.C1491f;
import p134G4.C1505A;
import p195J3.C2446B;
import p399T1.C6263a;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15333i {

    /* JADX INFO: renamed from: a */
    public static final String f51948a = System.lineSeparator();

    /* JADX INFO: renamed from: a */
    public static String m19208a(C15325a c15325a) {
        StringBuilder sbM2562c = C1491f.m2562c("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        String str = f51948a;
        C1505A.m2596c(sbM2562c, str, "<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">", str, "<plist version=\"1.0\">");
        sbM2562c.append(str);
        int size = c15325a.f51927a.size();
        for (int i10 = 0; i10 < size; i10++) {
            m19209b(0, c15325a.f51927a.get(i10), str, sbM2562c);
        }
        return C2446B.m3847a(sbM2562c, "</plist>", str);
    }

    /* JADX INFO: renamed from: b */
    public static void m19209b(int i10, Object obj, String str, StringBuilder sb2) {
        String str2;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append("\t");
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Collection) {
                str2 = "array";
                C1505A.m2596c(sb2, "<", "array", ">", str);
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m19209b(i10 + 1, it.next(), str, sb2);
                }
                while (i11 < i10) {
                    sb2.append("\t");
                    i11++;
                }
            } else if (obj instanceof String) {
                String str3 = (String) obj;
                int length = str3.length();
                StringBuilder sb3 = new StringBuilder(length);
                while (i11 < length) {
                    char cCharAt = str3.charAt(i11);
                    if (cCharAt == '\"') {
                        sb3.append("&quot;");
                    } else if (cCharAt == '<') {
                        sb3.append("&lt;");
                    } else if (cCharAt == '>') {
                        sb3.append("&gt;");
                    } else if (cCharAt == '&') {
                        sb3.append("&amp;");
                    } else if (cCharAt != '\'') {
                        sb3.append(cCharAt);
                    } else {
                        sb3.append("&apos;");
                    }
                    i11++;
                }
                m19210c(sb2, "string", sb3.toString());
            } else if (obj instanceof Boolean) {
                sb2.append("<");
                sb2.append(((Boolean) obj).booleanValue() ? "true" : "false");
                sb2.append("/>");
            } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
                m19210c(sb2, "integer", obj.toString());
            } else if (obj instanceof Date) {
                m19210c(sb2, "date", C15331g.f51940a.format((Date) obj));
            } else if ((obj instanceof Float) || (obj instanceof Double) || (obj instanceof BigDecimal)) {
                m19210c(sb2, "real", obj.toString());
            } else {
                if (!(obj instanceof byte[])) {
                    throw new RuntimeException(C1505A.m2595b(obj, "Unknown object type: "));
                }
                m19210c(sb2, "data", new String(C15329e.m19205b((byte[]) obj)));
            }
            sb2.append(str);
        }
        str2 = "dict";
        C1505A.m2596c(sb2, "<", "dict", ">", str);
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String string = entry.getKey().toString();
            int i13 = i10 + 1;
            for (int i14 = 0; i14 < i13; i14++) {
                sb2.append("\t");
            }
            m19210c(sb2, "key", string);
            sb2.append(str);
            m19209b(i13, entry.getValue(), str, sb2);
        }
        while (i11 < i10) {
            sb2.append("\t");
            i11++;
        }
        C6263a.m8587a(sb2, "</", str2, ">");
        sb2.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m19210c(StringBuilder sb2, String str, String str2) {
        C1505A.m2596c(sb2, "<", str, ">", str2);
        C6263a.m8587a(sb2, "</", str, ">");
    }
}

package com.apple.android.music.storeapi.bplist;

import G4.A;
import J3.B;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f50577a = System.lineSeparator();

    public static String a(a aVar) {
        StringBuilder sbC = G3.f.c("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        String str = f50577a;
        A.c(sbC, str, "<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">", str, "<plist version=\"1.0\">");
        sbC.append(str);
        int size = aVar.f50556a.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(0, aVar.f50556a.get(i10), str, sbC);
        }
        return B.a(sbC, "</plist>", str);
    }

    public static void b(int i10, Object obj, String str, StringBuilder sb2) {
        String str2;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append("\t");
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Collection) {
                str2 = "array";
                A.c(sb2, "<", "array", ">", str);
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    b(i10 + 1, it.next(), str, sb2);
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
                c(sb2, "string", sb3.toString());
            } else if (obj instanceof Boolean) {
                sb2.append("<");
                sb2.append(((Boolean) obj).booleanValue() ? "true" : "false");
                sb2.append("/>");
            } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
                c(sb2, "integer", obj.toString());
            } else if (obj instanceof Date) {
                c(sb2, "date", g.f50569a.format((Date) obj));
            } else if ((obj instanceof Float) || (obj instanceof Double) || (obj instanceof BigDecimal)) {
                c(sb2, "real", obj.toString());
            } else {
                if (!(obj instanceof byte[])) {
                    throw new RuntimeException(A.b(obj, "Unknown object type: "));
                }
                c(sb2, "data", new String(e.b((byte[]) obj)));
            }
            sb2.append(str);
        }
        str2 = "dict";
        A.c(sb2, "<", "dict", ">", str);
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String string = entry.getKey().toString();
            int i13 = i10 + 1;
            for (int i14 = 0; i14 < i13; i14++) {
                sb2.append("\t");
            }
            c(sb2, "key", string);
            sb2.append(str);
            b(i13, entry.getValue(), str, sb2);
        }
        while (i11 < i10) {
            sb2.append("\t");
            i11++;
        }
        T1.a.a(sb2, "</", str2, ">");
        sb2.append(str);
    }

    public static void c(StringBuilder sb2, String str, String str2) {
        A.c(sb2, "<", str, ">", str2);
        T1.a.a(sb2, "</", str, ">");
    }
}

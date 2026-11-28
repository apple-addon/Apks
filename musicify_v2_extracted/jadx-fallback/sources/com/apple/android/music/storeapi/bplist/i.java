package com.apple.android.music.storeapi.bplist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f50577a = null;

    static {
            java.lang.String r0 = java.lang.System.lineSeparator()
            com.apple.android.music.storeapi.bplist.i.f50577a = r0
            return
    }

    public static java.lang.String a(com.apple.android.music.storeapi.bplist.a r6) {
            java.lang.String r0 = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r1 = com.apple.android.music.storeapi.bplist.i.f50577a
            java.lang.String r2 = "<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">"
            java.lang.String r3 = "<plist version=\"1.0\">"
            G4.A.c(r0, r1, r2, r1, r3)
            r0.append(r1)
            java.util.ArrayList r2 = r6.f50556a
            int r2 = r2.size()
            r3 = 0
            r4 = r3
        L1a:
            if (r4 >= r2) goto L28
            java.util.ArrayList r5 = r6.f50556a
            java.lang.Object r5 = r5.get(r4)
            b(r3, r5, r1, r0)
            int r4 = r4 + 1
            goto L1a
        L28:
            java.lang.String r6 = "</plist>"
            java.lang.String r6 = J3.B.a(r0, r6, r1)
            return r6
    }

    public static void b(int r9, java.lang.Object r10, java.lang.String r11, java.lang.StringBuilder r12) {
            r0 = 0
            r1 = r0
        L2:
            java.lang.String r2 = "\t"
            if (r1 >= r9) goto Lc
            r12.append(r2)
            int r1 = r1 + 1
            goto L2
        Lc:
            boolean r1 = r10 instanceof java.util.Map
            java.lang.String r3 = "</"
            java.lang.String r4 = "<"
            java.lang.String r5 = ">"
            if (r1 == 0) goto L61
            java.lang.String r1 = "dict"
            G4.A.c(r12, r4, r1, r5, r11)
            java.util.Map r10 = (java.util.Map) r10
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L25:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L54
            java.lang.Object r4 = r10.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r6 = r4.getKey()
            java.lang.String r6 = r6.toString()
            int r7 = r9 + 1
            r8 = r0
        L3c:
            if (r8 >= r7) goto L44
            r12.append(r2)
            int r8 = r8 + 1
            goto L3c
        L44:
            java.lang.String r8 = "key"
            c(r12, r8, r6)
            r12.append(r11)
            java.lang.Object r4 = r4.getValue()
            b(r7, r4, r11, r12)
            goto L25
        L54:
            if (r0 >= r9) goto L5c
            r12.append(r2)
            int r0 = r0 + 1
            goto L54
        L5c:
            T1.a.a(r12, r3, r1, r5)
            goto L165
        L61:
            boolean r1 = r10 instanceof java.util.Collection
            if (r1 == 0) goto L88
            java.lang.String r1 = "array"
            G4.A.c(r12, r4, r1, r5, r11)
            java.util.Collection r10 = (java.util.Collection) r10
            java.util.Iterator r10 = r10.iterator()
        L70:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L80
            java.lang.Object r4 = r10.next()
            int r6 = r9 + 1
            b(r6, r4, r11, r12)
            goto L70
        L80:
            if (r0 >= r9) goto L5c
            r12.append(r2)
            int r0 = r0 + 1
            goto L80
        L88:
            boolean r9 = r10 instanceof java.lang.String
            if (r9 == 0) goto Le0
            java.lang.String r10 = (java.lang.String) r10
            int r9 = r10.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
        L97:
            if (r0 >= r9) goto Ld5
            char r2 = r10.charAt(r0)
            r3 = 34
            if (r2 == r3) goto Lcd
            r3 = 60
            if (r2 == r3) goto Lc7
            r3 = 62
            if (r2 == r3) goto Lc1
            r3 = 38
            if (r2 == r3) goto Lbb
            r3 = 39
            if (r2 == r3) goto Lb5
            r1.append(r2)
            goto Ld2
        Lb5:
            java.lang.String r2 = "&apos;"
            r1.append(r2)
            goto Ld2
        Lbb:
            java.lang.String r2 = "&amp;"
            r1.append(r2)
            goto Ld2
        Lc1:
            java.lang.String r2 = "&gt;"
            r1.append(r2)
            goto Ld2
        Lc7:
            java.lang.String r2 = "&lt;"
            r1.append(r2)
            goto Ld2
        Lcd:
            java.lang.String r2 = "&quot;"
            r1.append(r2)
        Ld2:
            int r0 = r0 + 1
            goto L97
        Ld5:
            java.lang.String r9 = r1.toString()
            java.lang.String r10 = "string"
            c(r12, r10, r9)
            goto L165
        Le0:
            boolean r9 = r10 instanceof java.lang.Boolean
            if (r9 == 0) goto Lfd
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            r12.append(r4)
            boolean r9 = r10.booleanValue()
            if (r9 == 0) goto Lf2
            java.lang.String r9 = "true"
            goto Lf4
        Lf2:
            java.lang.String r9 = "false"
        Lf4:
            r12.append(r9)
            java.lang.String r9 = "/>"
            r12.append(r9)
            goto L165
        Lfd:
            boolean r9 = r10 instanceof java.lang.Byte
            if (r9 != 0) goto L15c
            boolean r9 = r10 instanceof java.lang.Short
            if (r9 != 0) goto L15c
            boolean r9 = r10 instanceof java.lang.Integer
            if (r9 != 0) goto L15c
            boolean r9 = r10 instanceof java.lang.Long
            if (r9 != 0) goto L15c
            boolean r9 = r10 instanceof java.math.BigInteger
            if (r9 == 0) goto L112
            goto L15c
        L112:
            boolean r9 = r10 instanceof java.util.Date
            if (r9 == 0) goto L124
            java.text.SimpleDateFormat r9 = com.apple.android.music.storeapi.bplist.g.f50569a
            java.util.Date r10 = (java.util.Date) r10
            java.lang.String r9 = r9.format(r10)
            java.lang.String r10 = "date"
            c(r12, r10, r9)
            goto L165
        L124:
            boolean r9 = r10 instanceof java.lang.Float
            if (r9 != 0) goto L152
            boolean r9 = r10 instanceof java.lang.Double
            if (r9 != 0) goto L152
            boolean r9 = r10 instanceof java.math.BigDecimal
            if (r9 == 0) goto L131
            goto L152
        L131:
            boolean r9 = r10 instanceof byte[]
            if (r9 == 0) goto L146
            java.lang.String r9 = new java.lang.String
            byte[] r10 = (byte[]) r10
            byte[] r10 = com.apple.android.music.storeapi.bplist.e.b(r10)
            r9.<init>(r10)
            java.lang.String r10 = "data"
            c(r12, r10, r9)
            goto L165
        L146:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.String r11 = "Unknown object type: "
            java.lang.String r10 = G4.A.b(r10, r11)
            r9.<init>(r10)
            throw r9
        L152:
            java.lang.String r9 = "real"
            java.lang.String r10 = r10.toString()
            c(r12, r9, r10)
            goto L165
        L15c:
            java.lang.String r9 = "integer"
            java.lang.String r10 = r10.toString()
            c(r12, r9, r10)
        L165:
            r12.append(r11)
            return
    }

    public static void c(java.lang.StringBuilder r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "<"
            java.lang.String r1 = ">"
            G4.A.c(r2, r0, r3, r1, r4)
            java.lang.String r4 = "</"
            T1.a.a(r2, r4, r3, r1)
            return
    }
}

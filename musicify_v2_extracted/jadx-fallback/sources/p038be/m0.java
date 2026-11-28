package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f36039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List f36040b;

    public /* synthetic */ m0(java.lang.String r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f36039a = r1
            java.util.List r2 = (java.util.List) r2
            r0.f36040b = r2
            return
    }

    public final java.lang.String a() {
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "com.google.android.gms.cast.CATEGORY_CAST"
            r0.<init>(r1)
            java.lang.String r1 = "/"
            java.lang.String r2 = r11.f36039a
            if (r2 == 0) goto L2e
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r3 = r2.toUpperCase(r3)
            java.lang.String r4 = "[A-F0-9]+"
            boolean r4 = r3.matches(r4)
            if (r4 == 0) goto L22
            r0.append(r1)
            r0.append(r3)
            goto L2e
        L22:
            java.lang.String r11 = "Invalid application ID: "
            java.lang.String r11 = r11.concat(r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r11)
            throw r0
        L2e:
            r3 = 1
            r4 = 0
            java.util.List r11 = r11.f36040b
            if (r11 == 0) goto Ld8
            boolean r5 = r11.isEmpty()
            if (r5 != 0) goto Ld0
            if (r2 != 0) goto L3e
            r5 = r4
            goto L3f
        L3e:
            r5 = r3
        L3f:
            if (r2 != 0) goto L44
            r0.append(r1)
        L44:
            r0.append(r1)
            java.util.Iterator r2 = r11.iterator()
            r6 = r3
        L4c:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto Lce
            java.lang.Object r7 = r2.next()
            java.lang.String r7 = (java.lang.String) r7
            p146ge.C4992a.c(r7)
            if (r6 != 0) goto L62
            java.lang.String r6 = ","
            r0.append(r6)
        L62:
            java.util.regex.Pattern r6 = p146ge.C4992a.f58768a
            java.util.regex.Matcher r6 = r6.matcher(r7)
            boolean r6 = r6.matches()
            if (r6 == 0) goto L6f
            goto Lc8
        L6f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r8 = r7.length()
            r6.<init>(r8)
            r8 = r4
        L79:
            int r9 = r7.length()
            if (r8 >= r9) goto Lc4
            char r9 = r7.charAt(r8)
            r10 = 65
            if (r9 < r10) goto L8b
            r10 = 90
            if (r9 <= r10) goto Lbe
        L8b:
            r10 = 97
            if (r9 < r10) goto L93
            r10 = 122(0x7a, float:1.71E-43)
            if (r9 <= r10) goto Lbe
        L93:
            r10 = 48
            if (r9 < r10) goto L9b
            r10 = 57
            if (r9 <= r10) goto Lbe
        L9b:
            r10 = 95
            if (r9 == r10) goto Lbe
            r10 = 45
            if (r9 != r10) goto La4
            goto Lbe
        La4:
            r10 = 46
            if (r9 == r10) goto Lbe
            r10 = 58
            if (r9 == r10) goto Lbe
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r10 = "%%%04x"
            java.lang.String r9 = java.lang.String.format(r10, r9)
            r6.append(r9)
            goto Lc1
        Lbe:
            r6.append(r9)
        Lc1:
            int r8 = r8 + 1
            goto L79
        Lc4:
            java.lang.String r7 = r6.toString()
        Lc8:
            r0.append(r7)
            r6 = r4
            goto L4c
        Lce:
            r4 = r5
            goto Ldc
        Ld0:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Must specify at least one namespace"
            r11.<init>(r0)
            throw r11
        Ld8:
            if (r2 != 0) goto Ldb
            goto Ldc
        Ldb:
            r4 = r3
        Ldc:
            if (r3 == r4) goto Le3
            if (r11 != 0) goto Le3
            r0.append(r1)
        Le3:
            if (r11 != 0) goto Le8
            r0.append(r1)
        Le8:
            java.lang.String r11 = "//ALLOW_IPV6"
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            return r11
    }
}

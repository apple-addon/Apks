package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements jk.v {
    @Override // jk.v
    public final jk.D a(ok.f r8) {
            r7 = this;
            jk.A r7 = r8.f67438e
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r7.f61282e
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object r0 = r1.cast(r0)
            boolean r1 = r0 instanceof com.apple.android.music.storeapi.modelprivate.Request
            if (r1 == 0) goto L15
            com.apple.android.music.storeapi.modelprivate.Request r0 = (com.apple.android.music.storeapi.modelprivate.Request) r0
            goto L16
        L15:
            r0 = 0
        L16:
            java.lang.String r1 = "Cookie"
            java.lang.String r2 = ""
            if (r0 == 0) goto L2b
            boolean r3 = r0.getIncludeDefaultCookies()
            r4 = 1
            if (r3 != r4) goto L2b
            jk.t r3 = r7.f61280c
            java.lang.String r3 = r3.d(r1)
            if (r3 != 0) goto L2c
        L2b:
            r3 = r2
        L2c:
            if (r0 == 0) goto L6b
            java.util.List r0 = r0.getExtraCookies()
            if (r0 == 0) goto L6b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L3a:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L6b
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.CharSequence r5 = Gj.A.k0(r3)
            java.lang.String r5 = r5.toString()
            int r5 = r5.length()
            if (r5 != 0) goto L56
            r5 = r2
            goto L58
        L56:
            java.lang.String r5 = "; "
        L58:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            r6.append(r5)
            r6.append(r4)
            java.lang.String r3 = r6.toString()
            goto L3a
        L6b:
            jk.A$a r7 = r7.b()
            r7.d(r1, r3)
            jk.A r7 = r7.b()
            jk.D r7 = r8.b(r7)
            return r7
    }
}

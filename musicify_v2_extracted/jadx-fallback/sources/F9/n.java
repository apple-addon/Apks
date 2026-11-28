package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Dh.g<p434v6.a, java.util.Map<java.lang.Long, java.util.List<p434v6.a.C0853a>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f4127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashMap f4128b;

    public n(java.util.List r1, java.util.LinkedHashMap r2) {
            r0 = this;
            r0.<init>()
            r0.f4127a = r1
            r0.f4128b = r2
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.util.Map<java.lang.Long, java.util.List<p434v6.a.C0853a>> mo3apply(p434v6.a r9) throws java.lang.Throwable {
            r8 = this;
            v6.a r9 = (p434v6.a) r9
            java.util.LinkedHashMap r0 = r8.f4128b
            if (r9 == 0) goto L80
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r1 = r9.f77394a
            java.util.Set r1 = r1.keySet()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L80
            java.util.List r8 = r8.f4127a
            java.util.Iterator r8 = r8.iterator()
        L18:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L80
            java.lang.Object r1 = r8.next()
            M6.d r1 = (M6.d) r1
            java.util.Vector r2 = r9.a(r1)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L18
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L37:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L68
            java.lang.Object r4 = r2.next()
            v6.a$a r4 = (p434v6.a.C0853a) r4
            java.lang.String r5 = r4.f77396b
            java.lang.String r6 = r4.f77395a
            if (r5 == 0) goto L59
            boolean r5 = r5.equalsIgnoreCase(r6)
            if (r5 != 0) goto L59
            java.lang.String r5 = r4.f77396b
            r7 = 1
            java.lang.String r5 = p179i7.e.b(r5, r7)
            r4.f77396b = r5
            goto L5a
        L59:
            r5 = 0
        L5a:
            if (r5 != 0) goto L64
            boolean r5 = android.webkit.URLUtil.isValidUrl(r6)
            if (r5 == 0) goto L64
            r4.f77396b = r6
        L64:
            r3.add(r4)
            goto L37
        L68:
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L18
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r1 = r1.get()
            long r1 = r1.itemID()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.put(r1, r3)
            goto L18
        L80:
            return r0
    }
}

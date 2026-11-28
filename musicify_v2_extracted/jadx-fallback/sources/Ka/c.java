package Ka;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class c extends com.apple.android.music.common.C3466g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f10746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.C1093a<java.lang.Integer, com.apple.android.music.common.w0> f10748f;

    public c(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f10746d = r1
            r0.f10747e = r2
            F.a r1 = new F.a
            r2 = 4
            r1.<init>(r2)
            r0.f10748f = r1
            return
    }

    public final boolean r() {
            r3 = this;
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r3 = r3.f10748f
            java.util.Collection r3 = r3.values()
            F.a$e r3 = (F.C1093a.e) r3
            java.util.Iterator r3 = r3.iterator()
            r0 = 1
        Ld:
            r1 = r3
            F.e r1 = (F.AbstractC1097e) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r1 = r1.next()
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            boolean r2 = r1 instanceof Ka.a
            if (r2 == 0) goto L26
            Ka.a r1 = (Ka.a) r1
            boolean r1 = r1.f10743g
        L24:
            r0 = r0 & r1
            goto Ld
        L26:
            boolean r1 = r1.isEnabled()
            goto L24
        L2b:
            return r0
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
            r2 = this;
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r2 = r2.f10748f
            java.util.Collection r2 = r2.values()
            F.a$e r2 = (F.C1093a.e) r2
            java.util.Iterator r2 = r2.iterator()
        Lc:
            r0 = r2
            F.e r0 = (F.AbstractC1097e) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r0 = r0.next()
            com.apple.android.music.common.w0 r0 = (com.apple.android.music.common.w0) r0
            r0.release()
            goto Lc
        L1f:
            return
    }

    @Override // com.apple.android.music.common.w0, p120f9.i
    public final void removeItem(int r1) {
            r0 = this;
            return
    }

    public final void t(com.apple.android.medialibrary.results.l r4, int r5) {
            r3 = this;
            Ka.a r0 = new Ka.a
            r0.<init>()
            r1 = 0
            r0.f10741e = r1
            android.content.Context r1 = r3.f10746d
            r0.f10739c = r1
            r2 = 1
            if (r5 == r2) goto L6a
            r2 = 2
            if (r5 == r2) goto L5c
            r2 = 3
            if (r5 == r2) goto L4e
            r2 = 5
            if (r5 == r2) goto L4e
            r2 = 6
            if (r5 == r2) goto L40
            r2 = 27
            if (r5 == r2) goto L32
            r2 = 30
            if (r5 == r2) goto L24
            goto L77
        L24:
            r0.n(r4)
            r4 = 2132019714(0x7f140a02, float:1.967777E38)
            java.lang.String r4 = r1.getString(r4)
            r0.setTitle(r4)
            goto L77
        L32:
            r0.n(r4)
            r4 = 2132019722(0x7f140a0a, float:1.9677787E38)
            java.lang.String r4 = r1.getString(r4)
            r0.setTitle(r4)
            goto L77
        L40:
            r0.n(r4)
            r4 = 2132017679(0x7f14020f, float:1.9673643E38)
            java.lang.String r4 = r1.getString(r4)
            r0.setTitle(r4)
            goto L77
        L4e:
            r0.n(r4)
            r4 = 2132017549(0x7f14018d, float:1.967338E38)
            java.lang.String r4 = r1.getString(r4)
            r0.setTitle(r4)
            goto L77
        L5c:
            r0.n(r4)
            r4 = 2132019972(0x7f140b04, float:1.9678294E38)
            java.lang.String r4 = r1.getString(r4)
            r0.setTitle(r4)
            goto L77
        L6a:
            r0.n(r4)
            r4 = 2132019977(0x7f140b09, float:1.9678304E38)
            java.lang.String r4 = r1.getString(r4)
            r0.setTitle(r4)
        L77:
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r3 = r3.f10748f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r3.put(r4, r0)
            return
    }
}

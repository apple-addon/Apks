package Sb;

/* JADX INFO: renamed from: Sb.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2228k5 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20296d;

    public /* synthetic */ C2228k5(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f20293a = r4
            r0.f20294b = r1
            r0.f20295c = r2
            r0.f20296d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f20295c
            java.lang.Object r1 = r7.f20296d
            java.lang.Object r2 = r7.f20294b
            int r7 = r7.f20293a
            switch(r7) {
                case 0: goto L24;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r2
            k7.e r7 = r2.f38619H
            if (r7 == 0) goto L1d
            k7.c r2 = p220k7.c.BUTTON
            java.lang.String r1 = (java.lang.String) r1
            android.content.Context r0 = (android.content.Context) r0
            r7.e(r0, r1, r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1d:
            java.lang.String r7 = "classicalHelper"
            kotlin.jvm.internal.l.m(r7)
            r7 = 0
            throw r7
        L24:
            java.util.Set<t8.d> r7 = Sb.C2214i5.f20215o
            Sb.i5 r2 = (Sb.C2214i5) r2
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r2.f()
            if (r7 != 0) goto L32
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto Lb1
        L32:
            java.lang.Long r3 = r7.getPersistentId()
            if (r3 == 0) goto L3d
            long r3 = r3.longValue()
            goto L3f
        L3d:
            r3 = 0
        L3f:
            t8.b r0 = (p398t8.b) r0
            t8.d r1 = (p398t8.d) r1
            if (r0 == 0) goto L7e
            long r5 = r0.f76163c
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto Laf
            int[] r7 = Sb.C2214i5.a.f20229a
            int r0 = r1.ordinal()
            r7 = r7[r0]
            r0 = 0
            r1 = 2
            switch(r7) {
                case 1: goto L7a;
                case 2: goto L65;
                case 3: goto L61;
                case 4: goto L61;
                case 5: goto L5d;
                case 6: goto L59;
                default: goto L58;
            }
        L58:
            goto Laf
        L59:
            r2.k()
            goto Laf
        L5d:
            r2.l(r1, r0)
            goto Laf
        L61:
            r2.l(r1, r0)
            goto Laf
        L65:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r2.f()
            if (r7 == 0) goto L75
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
            if (r7 == 0) goto L75
            r1 = 1
            r7.setDownloaded(r1)
        L75:
            r7 = 3
            r2.l(r7, r0)
            goto Laf
        L7a:
            r2.k()
            goto Laf
        L7e:
            java.util.Set<t8.d> r0 = Sb.C2214i5.f20215o
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Laf
            int[] r0 = Sb.C2214i5.a.f20229a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 7: goto Lac;
                case 8: goto L96;
                case 9: goto L92;
                case 10: goto L92;
                default: goto L91;
            }
        L91:
            goto Laf
        L92:
            r2.k()
            goto Laf
        L96:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.m(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto La8
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r7.setDownloadProgress(r0)
        La8:
            r2.j()
            goto Laf
        Lac:
            r2.d(r7)
        Laf:
            kotlin.Unit r7 = kotlin.Unit.f62964a
        Lb1:
            return r7
    }
}

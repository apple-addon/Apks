package Sb;

/* JADX INFO: renamed from: Sb.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2221j5 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f20262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20263c;

    public /* synthetic */ C2221j5(java.lang.Object r1, float r2, int r3) {
            r0 = this;
            r0.f20261a = r3
            r0.f20263c = r1
            r0.f20262b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            float r0 = r4.f20262b
            java.lang.Object r1 = r4.f20263c
            int r4 = r4.f20261a
            switch(r4) {
                case 0: goto L33;
                default: goto L9;
            }
        L9:
            z0.D1 r1 = (p506z0.D1) r1
            java.lang.Object r4 = r1.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L1f
            goto L2e
        L1f:
            r1 = 0
            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r3 > 0) goto L26
            r2 = r1
            goto L2e
        L26:
            float r4 = r4 / r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r4 = Nj.K.b(r4, r0)
            float r2 = r2 - r4
        L2e:
            java.lang.Float r4 = java.lang.Float.valueOf(r2)
            return r4
        L33:
            java.util.Set<t8.d> r4 = Sb.C2214i5.f20215o
            Sb.i5 r1 = (Sb.C2214i5) r1
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r1.f()
            if (r4 != 0) goto L40
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L52
        L40:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L4d
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            r4.setDownloadProgress(r2)
        L4d:
            r1.m(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L52:
            return r4
    }
}

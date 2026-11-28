package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24958e;

    public /* synthetic */ v(Wb.A r2, Wb.C2668b r3, kotlin.jvm.internal.B r4, kotlin.jvm.internal.C r5) {
            r1 = this;
            r0 = 0
            r1.f24954a = r0
            r1.<init>()
            r1.f24955b = r2
            r1.f24956c = r3
            r1.f24957d = r4
            r1.f24958e = r5
            return
    }

    public /* synthetic */ v(p446w0.C6464o0 r1, p446w0.C6384c4 r2, p446w0.n6 r3, H0.h r4, int r5) {
            r0 = this;
            r5 = 1
            r0.f24954a = r5
            r0.<init>()
            r0.f24955b = r1
            r0.f24956c = r2
            r0.f24957d = r3
            r0.f24958e = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f24954a
            switch(r0) {
                case 0: goto L2d;
                default: goto L5;
            }
        L5:
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r9 = 3073(0xc01, float:4.306E-42)
            int r6 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f24958e
            r4 = r9
            H0.h r4 = (H0.h) r4
            java.lang.Object r9 = r8.f24955b
            r1 = r9
            w0.o0 r1 = (p446w0.C6464o0) r1
            java.lang.Object r9 = r8.f24956c
            r2 = r9
            w0.c4 r2 = (p446w0.C6384c4) r2
            java.lang.Object r8 = r8.f24957d
            r3 = r8
            w0.n6 r3 = (p446w0.n6) r3
            p446w0.Z1.b(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2d:
            i1.x r9 = (p173i1.x) r9
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            r0 = 1
            long r1 = Oc.c.m(r9, r0)
            Wb.C$a r3 = Wb.C.Companion
            r3.getClass()
            Wb.C r3 = Wb.C.a.a(r10)
            if (r3 == 0) goto L91
            java.lang.Object r4 = r8.f24955b
            Wb.A r4 = (Wb.A) r4
            int r3 = r4.a(r3)
            if (r3 <= 0) goto L91
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            java.lang.Object r2 = r8.f24956c
            Wb.b r2 = (Wb.C2668b) r2
            float r1 = java.lang.Math.abs(r1)
            double r4 = (double) r1
            float r1 = java.lang.Math.abs(r3)
            double r6 = (double) r1
            double r3 = java.lang.Math.atan2(r4, r6)
            float r1 = (float) r3
            float r2 = r2.f24868g
            double r2 = (double) r2
            double r2 = java.lang.Math.toRadians(r2)
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L91
            java.lang.Object r1 = r8.f24957d
            kotlin.jvm.internal.B r1 = (kotlin.jvm.internal.B) r1
            r1.f62965a = r0
            java.lang.Object r8 = r8.f24958e
            kotlin.jvm.internal.C r8 = (kotlin.jvm.internal.C) r8
            r8.f62966a = r10
            r9.a()
        L91:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

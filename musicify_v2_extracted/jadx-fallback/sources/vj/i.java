package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p426uj.H implements p484xj.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p484xj.b f77907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.m f77908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p426uj.o0 f77909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p426uj.W f77910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77912g;

    public i(p484xj.b r8, vj.m r9, p426uj.o0 r10, p426uj.W r11, boolean r12, int r13) {
            r7 = this;
            r0 = r13 & 8
            if (r0 == 0) goto Lb
            uj.W$a r11 = p426uj.W.f77019b
            r11.getClass()
            uj.W r11 = p426uj.W.f77020c
        Lb:
            r4 = r11
            r11 = r13 & 16
            if (r11 == 0) goto L11
            r12 = 0
        L11:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public i(p484xj.b r2, vj.m r3, p426uj.o0 r4, p426uj.W r5, boolean r6, boolean r7) {
            r1 = this;
            java.lang.String r0 = "captureStatus"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f77907b = r2
            r1.f77908c = r3
            r1.f77909d = r4
            r1.f77910e = r5
            r1.f77911f = r6
            r1.f77912g = r7
            return
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            boolean r0 = r0.f77911f
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final /* bridge */ /* synthetic */ p426uj.AbstractC6333z J0(vj.g r1) {
            r0 = this;
            vj.i r0 = r0.Q0(r1)
            return r0
    }

    @Override // p426uj.H, p426uj.o0
    public final p426uj.o0 L0(boolean r8) {
            r7 = this;
            vj.i r0 = new vj.i
            vj.m r2 = r7.f77908c
            r6 = 32
            xj.b r1 = r7.f77907b
            uj.o0 r3 = r7.f77909d
            uj.W r4 = r7.f77910e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p426uj.o0
    public final /* bridge */ /* synthetic */ p426uj.o0 M0(vj.g r1) {
            r0 = this;
            vj.i r0 = r0.Q0(r1)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r8) {
            r7 = this;
            vj.i r0 = new vj.i
            vj.m r2 = r7.f77908c
            r6 = 32
            xj.b r1 = r7.f77907b
            uj.o0 r3 = r7.f77909d
            uj.W r4 = r7.f77910e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r9) {
            r8 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r9, r0)
            vj.i r1 = new vj.i
            uj.o0 r4 = r8.f77909d
            boolean r6 = r8.f77911f
            xj.b r2 = r8.f77907b
            vj.m r3 = r8.f77908c
            boolean r7 = r8.f77912g
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    public final vj.i Q0(vj.g r12) {
            r11 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r12, r0)
            vj.m r0 = r11.f77908c
            r0.getClass()
            java.lang.String r1 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r12, r1)
            uj.d0 r1 = r0.f77917a
            uj.d0 r1 = r1.a(r12)
            oi.a<? extends java.util.List<? extends uj.o0>> r2 = r0.f77918b
            if (r2 == 0) goto L20
            Xa.l r2 = new Xa.l
            r3 = 1
            r2.<init>(r0, r3, r12)
            goto L21
        L20:
            r2 = 0
        L21:
            vj.m r3 = r0.f77919c
            if (r3 != 0) goto L26
            r3 = r0
        L26:
            vj.m r6 = new vj.m
            Ei.g0 r0 = r0.f77920d
            r6.<init>(r1, r2, r3, r0)
            uj.o0 r0 = r11.f77909d
            if (r0 == 0) goto L3b
            uj.z r12 = r12.h(r0)
            uj.o0 r12 = r12.K0()
        L39:
            r7 = r12
            goto L3d
        L3b:
            r12 = 0
            goto L39
        L3d:
            vj.i r4 = new vj.i
            boolean r9 = r11.f77911f
            r10 = 32
            xj.b r5 = r11.f77907b
            uj.W r8 = r11.f77910e
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.W U() {
            r0 = this;
            uj.W r0 = r0.f77910e
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
            r2 = this;
            wj.h r2 = wj.h.CAPTURED_TYPE_SCOPE
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 1
            wj.g r2 = wj.l.a(r2, r1, r0)
            return r2
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.Y n0() {
            r0 = this;
            vj.m r0 = r0.f77908c
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final java.util.List<p426uj.d0> y() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }
}

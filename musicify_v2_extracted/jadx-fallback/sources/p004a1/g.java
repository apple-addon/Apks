package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Z0.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.f0 f28655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p004a1.j f28656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p004a1.i f28657h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V0.C2559z f28659k;

    public g(V0.f0 r1, p004a1.j r2, p004a1.i r3) {
            r0 = this;
            r0.<init>()
            r0.f28655f = r1
            r0.f28656g = r2
            r0.f28657h = r3
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f28658j = r1
            O1.n r0 = O1.n.Ltr
            return
    }

    @Override // Z0.c
    public final boolean a(float r1) {
            r0 = this;
            r0.f28658j = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            r0.f28659k = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final void c(O1.n r1) {
            r0 = this;
            return
    }

    @Override // Z0.c
    public final long h() {
            r2 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r0
    }

    @Override // Z0.c
    public final void i(X0.e r18) {
            r17 = this;
            r0 = r17
            long r3 = r18.c()
            O1.n r5 = r18.getLayoutDirection()
            a1.i r1 = r0.f28657h
            V0.f0 r2 = r0.f28655f
            a1.j r7 = r0.f28656g
            r6 = r18
            a1.h r8 = r1.b(r2, r3, r5, r6, r7)
            V0.z r10 = r0.f28659k
            long r11 = r18.c()
            a1.j r1 = r0.f28656g
            long r13 = r1.f28670e
            float r0 = r0.f28658j
            float r2 = r1.f28671f
            float r0 = r0 * r2
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            float r15 = p425ui.j.g(r0, r2, r3)
            int r0 = r1.f28669d
            r9 = r18
            r16 = r0
            r8.b(r9, r10, r11, r13, r15, r16)
            return
    }
}

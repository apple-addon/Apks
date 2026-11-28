package K;

/* JADX INFO: renamed from: K.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/v;", "Lo1/Y;", "LK/y;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1563v extends p291o1.Y<K.C1569y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.AbstractC2555v f9813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V0.f0 f9815d;

    public C1563v() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C1563v(long r1, V0.S r3, V0.f0 r4, p1.G0.a r5, int r6) {
            r0 = this;
            r5 = r6 & 1
            if (r5 == 0) goto L6
            long r1 = V0.C2558y.f23311i
        L6:
            r5 = r6 & 2
            if (r5 == 0) goto Lb
            r3 = 0
        Lb:
            r0.<init>()
            r0.f9812a = r1
            r0.f9813b = r3
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f9814c = r1
            r0.f9815d = r4
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            K.y r0 = new K.y
            r0.<init>()
            long r1 = r3.f9812a
            r0.f9837L = r1
            V0.v r1 = r3.f9813b
            r0.f9838M = r1
            float r1 = r3.f9814c
            r0.f9839Q = r1
            V0.f0 r3 = r3.f9815d
            r0.f9840T = r3
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.f9841U = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            K.y r3 = (K.C1569y) r3
            long r0 = r2.f9812a
            r3.f9837L = r0
            V0.v r0 = r2.f9813b
            r3.f9838M = r0
            float r0 = r2.f9814c
            r3.f9839Q = r0
            V0.f0 r0 = r3.f9840T
            V0.f0 r2 = r2.f9815d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L21
            r3.f9840T = r2
            o1.E r2 = p291o1.C5571k.g(r3)
            r2.Q()
        L21:
            p291o1.C5583s.a(r3)
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof K.C1563v
            if (r0 == 0) goto L7
            K.v r6 = (K.C1563v) r6
            goto L8
        L7:
            r6 = 0
        L8:
            r0 = 0
            if (r6 != 0) goto Lc
            return r0
        Lc:
            long r1 = r5.f9812a
            long r3 = r6.f9812a
            boolean r1 = V0.C2558y.c(r1, r3)
            if (r1 == 0) goto L34
            V0.v r1 = r5.f9813b
            V0.v r2 = r6.f9813b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L34
            float r1 = r5.f9814c
            float r2 = r6.f9814c
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L34
            V0.f0 r5 = r5.f9815d
            V0.f0 r6 = r6.f9815d
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L34
            r5 = 1
            return r5
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r3.f9812a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            V0.v r2 = r3.f9813b
            if (r2 == 0) goto L14
            int r2 = r2.hashCode()
            goto L15
        L14:
            r2 = 0
        L15:
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r2 = r3.f9814c
            int r0 = F9.g.b(r2, r0, r1)
            V0.f0 r3 = r3.f9815d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}

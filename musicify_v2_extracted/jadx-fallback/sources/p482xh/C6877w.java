package p482xh;

/* JADX INFO: renamed from: xh.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6877w extends kotlin.jvm.internal.n implements p308oi.q<java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.P<java.lang.Object> f84100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O1.c f84101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f84102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f84104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f84105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f84106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f84107h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f84108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H0.h f84109k;
    public final /* synthetic */ H0.h l;

    public C6877w(p482xh.P r1, O1.c r2, float r3, boolean r4, V0.f0 r5, long r6, long r8, float r10, float r11, H0.h r12, H0.h r13) {
            r0 = this;
            r0.f84100a = r1
            r0.f84101b = r2
            r0.f84102c = r3
            r0.f84103d = r4
            r0.f84104e = r5
            r0.f84105f = r6
            r0.f84106g = r8
            r0.f84107h = r10
            r0.f84108j = r11
            r0.f84109k = r12
            r0.l = r13
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.Integer r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r15 = r19
            z0.n r15 = (p506z0.InterfaceC6988n) r15
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 14
            if (r3 != 0) goto L24
            boolean r3 = r15.e(r1)
            if (r3 == 0) goto L22
            r3 = 4
            goto L23
        L22:
            r3 = 2
        L23:
            r2 = r2 | r3
        L24:
            r2 = r2 & 91
            r3 = 18
            if (r2 != r3) goto L35
            boolean r2 = r15.j()
            if (r2 != 0) goto L31
            goto L35
        L31:
            r15.I()
            goto La8
        L35:
            r2 = -1811412425(0xffffffff94080a37, float:-6.86826E-27)
            r15.z(r2)
            xh.P<java.lang.Object> r2 = r0.f84100a
            boolean r3 = r15.O(r2)
            boolean r4 = r15.e(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r15.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L50
            if (r4 != r5) goto L58
        L50:
            xh.t r4 = new xh.t
            r4.<init>(r2, r1)
            r15.t(r4)
        L58:
            oi.a r4 = (p308oi.a) r4
            r15.N()
            z0.S r3 = p506z0.V.f85954a
            r15.D(r4)
            xh.Q<T> r3 = r2.f83965a
            r4 = -1811412120(0xffffffff94080b68, float:-6.868495E-27)
            r15.z(r4)
            boolean r4 = r15.e(r1)
            O1.c r6 = r0.f84101b
            boolean r7 = r15.O(r6)
            r4 = r4 | r7
            boolean r7 = r15.O(r2)
            r4 = r4 | r7
            java.lang.Object r7 = r15.A()
            if (r4 != 0) goto L82
            if (r7 != r5) goto L8a
        L82:
            xh.v r7 = new xh.v
            r7.<init>(r1, r6, r2)
            r15.t(r7)
        L8a:
            oi.l r7 = (p308oi.l) r7
            r15.N()
            H0.h r13 = r0.f84109k
            H0.h r14 = r0.l
            float r12 = r0.f84108j
            r16 = 0
            float r4 = r0.f84102c
            boolean r5 = r0.f84103d
            V0.f0 r6 = r0.f84104e
            r2 = r3
            r3 = r7
            long r7 = r0.f84105f
            long r9 = r0.f84106g
            float r11 = r0.f84107h
            p482xh.N.c(r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16)
        La8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f6279a;

    public final Hd.n a() {
            r12 = this;
            android.content.Context r12 = r12.f6279a
            if (r12 == 0) goto L81
            Hd.n r0 = new Hd.n
            r0.<init>()
            Hd.q r1 = Hd.q.a.f6288a
            Zh.a r1 = Jd.a.a(r1)
            r0.f6280a = r1
            Jd.c r1 = new Jd.c
            r1.<init>(r12)
            r0.f6281b = r1
            Id.j r12 = new Id.j
            r12.<init>(r1)
            Id.l r2 = new Id.l
            r2.<init>(r1, r12)
            Zh.a r12 = Jd.a.a(r2)
            r0.f6282c = r12
            Jd.c r12 = r0.f6281b
            sa.d r1 = new sa.d
            r1.<init>(r12)
            r0.f6283d = r1
            B5.c r1 = new B5.c
            r2 = 2
            r1.<init>(r12, r2)
            Zh.a r12 = Jd.a.a(r1)
            sa.d r1 = r0.f6283d
            Od.n r2 = new Od.n
            r2.<init>(r1, r12)
            Zh.a r6 = Jd.a.a(r2)
            r0.f6284e = r6
            Ei.N r12 = new Ei.N
            r12.<init>()
            Jd.c r1 = r0.f6281b
            Ei.S r7 = new Ei.S
            r2 = 1
            r7.<init>(r1, r6, r12, r2)
            Zh.a<java.util.concurrent.Executor> r4 = r0.f6280a
            Zh.a r5 = r0.f6282c
            Md.d r3 = new Md.d
            r8 = r6
            r11 = r7
            r7 = r6
            r6 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r12 = r7
            r7 = r6
            r6 = r12
            r12 = r3
            Nd.m r3 = new Nd.m
            r9 = r6
            r10 = r6
            r8 = r4
            r4 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r4 = r8
            Nd.p r1 = new Nd.p
            r1.<init>(r4, r6, r7, r6)
            Hd.z r2 = new Hd.z
            r2.<init>(r12, r3, r1)
            Zh.a r12 = Jd.a.a(r2)
            r0.f6285f = r12
            return r0
        L81:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r1 = r1.getCanonicalName()
            r0.append(r1)
            java.lang.String r1 = " must be set"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            throw r12
    }
}

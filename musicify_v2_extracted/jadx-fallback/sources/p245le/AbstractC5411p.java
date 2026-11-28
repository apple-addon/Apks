package p245le;

import ke.a.b;

/* JADX INFO: renamed from: le.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5411p<A extends ke.a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p206je.C5157d[] f64443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f64444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64445c;

    /* JADX INFO: renamed from: le.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<A extends ke.a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p245le.InterfaceC5409n f64446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f64447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p206je.C5157d[] f64448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f64449d;

        public final p245le.P a() {
                r4 = this;
                le.n r0 = r4.f64446a
                if (r0 == 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                java.lang.String r1 = "execute parameter required"
                p283ne.C5538m.a(r1, r0)
                le.P r0 = new le.P
                je.d[] r1 = r4.f64448c
                boolean r2 = r4.f64447b
                int r3 = r4.f64449d
                r0.<init>(r4, r1, r2, r3)
                return r0
        }
    }

    public AbstractC5411p(p206je.C5157d[] r2, boolean r3, int r4) {
            r1 = this;
            r1.<init>()
            r1.f64443a = r2
            r0 = 0
            if (r2 == 0) goto Lb
            if (r3 == 0) goto Lb
            r0 = 1
        Lb:
            r1.f64444b = r0
            r1.f64445c = r4
            return
    }

    public static <A extends ke.a.b, ResultT> p245le.AbstractC5411p.a<A, ResultT> a() {
            le.p$a r0 = new le.p$a
            r0.<init>()
            r1 = 1
            r0.f64447b = r1
            r1 = 0
            r0.f64449d = r1
            return r0
    }
}

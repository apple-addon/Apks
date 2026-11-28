package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O4.C1808s f16849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O4.G f16850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f16851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.AbstractC2922u.b f16852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O4.P f16853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f16854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f16855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p218k5.d f16856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.lifecycle.D f16858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.lifecycle.AbstractC2922u.b f16859k;
    public final androidx.lifecycle.W l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p020ai.t f16860m;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LR4/c$a;", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/SavedStateHandle;", "handle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.lifecycle.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.SavedStateHandle f16861a;

        public a(androidx.lifecycle.SavedStateHandle r2) {
                r1 = this;
                java.lang.String r0 = "handle"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f16861a = r2
                return
        }
    }

    public c(O4.C1808s r4) {
            r3 = this;
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f16849a = r4
            O4.G r0 = r4.f14721b
            r3.f16850b = r0
            android.os.Bundle r0 = r4.f14722c
            r3.f16851c = r0
            androidx.lifecycle.u$b r0 = r4.f14723d
            r3.f16852d = r0
            O4.P r0 = r4.f14724e
            r3.f16853e = r0
            java.lang.String r0 = r4.f14725f
            r3.f16854f = r0
            android.os.Bundle r0 = r4.f14726g
            r3.f16855g = r0
            m5.b r0 = new m5.b
            I.x0 r1 = new I.x0
            r2 = 9
            r1.<init>(r4, r2)
            r0.<init>(r4, r1)
            k5.d r1 = new k5.d
            r1.<init>(r0)
            r3.f16856h = r1
            J0.b r0 = new J0.b
            r1 = 1
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            androidx.lifecycle.D r1 = new androidx.lifecycle.D
            r1.<init>(r4)
            r3.f16858j = r1
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            r3.f16859k = r4
            java.lang.Object r4 = r0.getValue()
            androidx.lifecycle.W r4 = (androidx.lifecycle.W) r4
            r3.l = r4
            R4.b r4 = new R4.b
            r0 = 0
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.f16860m = r4
            return
    }

    public final android.os.Bundle a() {
            r2 = this;
            android.os.Bundle r2 = r2.f16851c
            if (r2 != 0) goto L6
            r2 = 0
            return r2
        L6:
            r0 = 0
            kotlin.Pair[] r1 = new kotlin.Pair[r0]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            kotlin.Pair[] r0 = (kotlin.Pair[]) r0
            android.os.Bundle r0 = p352r2.c.a(r0)
            r0.putAll(r2)
            return r0
    }

    public final void b() {
            r3 = this;
            boolean r0 = r3.f16857i
            if (r0 != 0) goto L1c
            k5.d r0 = r3.f16856h
            m5.b r1 = r0.f61876a
            r1.a()
            r1 = 1
            r3.f16857i = r1
            O4.P r1 = r3.f16853e
            if (r1 == 0) goto L17
            O4.s r1 = r3.f16849a
            androidx.lifecycle.U.b(r1)
        L17:
            android.os.Bundle r1 = r3.f16855g
            r0.a(r1)
        L1c:
            androidx.lifecycle.u$b r0 = r3.f16852d
            int r0 = r0.ordinal()
            androidx.lifecycle.u$b r1 = r3.f16859k
            int r1 = r1.ordinal()
            androidx.lifecycle.D r2 = r3.f16858j
            if (r0 >= r1) goto L32
            androidx.lifecycle.u$b r3 = r3.f16852d
            r2.i(r3)
            return
        L32:
            androidx.lifecycle.u$b r3 = r3.f16859k
            r2.i(r3)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            O4.s r1 = r3.f16849a
            java.lang.Class r1 = r1.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "("
            r1.<init>(r2)
            java.lang.String r2 = r3.f16854f
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = " destination="
            r0.append(r1)
            O4.G r3 = r3.f16850b
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }
}

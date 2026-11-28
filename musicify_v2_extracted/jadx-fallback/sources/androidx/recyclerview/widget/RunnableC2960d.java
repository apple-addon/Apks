package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2960d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f33388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List f33389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.C2961e f33391d;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RunnableC2960d f33392a;

        public a(androidx.recyclerview.widget.RunnableC2960d r1) {
                r0 = this;
                r0.f33392a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.m.b
        public final boolean a(int r2, int r3) {
                r1 = this;
                androidx.recyclerview.widget.d r1 = r1.f33392a
                java.util.List r0 = r1.f33388a
                java.lang.Object r2 = r0.get(r2)
                java.util.List r0 = r1.f33389b
                java.lang.Object r3 = r0.get(r3)
                if (r2 == 0) goto L1d
                if (r3 == 0) goto L1d
                androidx.recyclerview.widget.e r1 = r1.f33391d
                androidx.recyclerview.widget.c<T> r1 = r1.f33397b
                androidx.recyclerview.widget.m$e<T> r1 = r1.f33385c
                boolean r1 = r1.a(r2, r3)
                return r1
            L1d:
                if (r2 != 0) goto L23
                if (r3 != 0) goto L23
                r1 = 1
                return r1
            L23:
                java.lang.AssertionError r1 = new java.lang.AssertionError
                r1.<init>()
                throw r1
        }

        @Override // androidx.recyclerview.widget.m.b
        public final boolean b(int r2, int r3) {
                r1 = this;
                androidx.recyclerview.widget.d r1 = r1.f33392a
                java.util.List r0 = r1.f33388a
                java.lang.Object r2 = r0.get(r2)
                java.util.List r0 = r1.f33389b
                java.lang.Object r3 = r0.get(r3)
                if (r2 == 0) goto L1d
                if (r3 == 0) goto L1d
                androidx.recyclerview.widget.e r1 = r1.f33391d
                androidx.recyclerview.widget.c<T> r1 = r1.f33397b
                androidx.recyclerview.widget.m$e<T> r1 = r1.f33385c
                boolean r1 = r1.b(r2, r3)
                return r1
            L1d:
                if (r2 != 0) goto L23
                if (r3 != 0) goto L23
                r1 = 1
                return r1
            L23:
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.m.b
        public final java.lang.Object c(int r2, int r3) {
                r1 = this;
                androidx.recyclerview.widget.d r1 = r1.f33392a
                java.util.List r0 = r1.f33388a
                java.lang.Object r2 = r0.get(r2)
                java.util.List r0 = r1.f33389b
                java.lang.Object r3 = r0.get(r3)
                if (r2 == 0) goto L1d
                if (r3 == 0) goto L1d
                androidx.recyclerview.widget.e r1 = r1.f33391d
                androidx.recyclerview.widget.c<T> r1 = r1.f33397b
                androidx.recyclerview.widget.m$e<T> r1 = r1.f33385c
                java.lang.Object r1 = r1.c(r2, r3)
                return r1
            L1d:
                java.lang.AssertionError r1 = new java.lang.AssertionError
                r1.<init>()
                throw r1
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int d() {
                r0 = this;
                androidx.recyclerview.widget.d r0 = r0.f33392a
                java.util.List r0 = r0.f33389b
                int r0 = r0.size()
                return r0
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int e() {
                r0 = this;
                androidx.recyclerview.widget.d r0 = r0.f33392a
                java.util.List r0 = r0.f33388a
                int r0 = r0.size()
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.m.d f33393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RunnableC2960d f33394b;

        public b(androidx.recyclerview.widget.RunnableC2960d r1, androidx.recyclerview.widget.m.d r2) {
                r0 = this;
                r0.<init>()
                r0.f33394b = r1
                r0.f33393a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                androidx.recyclerview.widget.d r0 = r4.f33394b
                androidx.recyclerview.widget.e r1 = r0.f33391d
                int r2 = r1.f33402g
                int r3 = r0.f33390c
                if (r2 != r3) goto L20
                java.util.List<T> r2 = r1.f33401f
                java.util.List r0 = r0.f33389b
                r1.f33400e = r0
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.f33401f = r0
                androidx.recyclerview.widget.m$d r4 = r4.f33393a
                androidx.recyclerview.widget.b r0 = r1.f33396a
                r4.b(r0)
                r1.a(r2)
            L20:
                return
        }
    }

    public RunnableC2960d(androidx.recyclerview.widget.C2961e r1, java.util.List r2, java.util.List r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f33391d = r1
            r0.f33388a = r2
            r0.f33389b = r3
            r0.f33390c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            androidx.recyclerview.widget.d$a r0 = new androidx.recyclerview.widget.d$a
            r0.<init>(r3)
            androidx.recyclerview.widget.m$d r0 = androidx.recyclerview.widget.m.a(r0)
            androidx.recyclerview.widget.e r1 = r3.f33391d
            java.util.concurrent.Executor r1 = r1.f33398c
            androidx.recyclerview.widget.d$b r2 = new androidx.recyclerview.widget.d$b
            r2.<init>(r3, r0)
            r1.execute(r2)
            return
    }
}

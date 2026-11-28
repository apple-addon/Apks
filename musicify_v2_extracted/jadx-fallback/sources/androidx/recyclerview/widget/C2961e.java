package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2961e<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.recyclerview.widget.C2961e.b f33395h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.C2958b f33396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.recyclerview.widget.C2959c<T> f33397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.Executor f33398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f33399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<T> f33400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<T> f33401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33402g;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void a();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.util.concurrent.Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f33403a;

        public b() {
                r2 = this;
                r2.<init>()
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                r2.f33403a = r0
                return
        }

        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r1) {
                r0 = this;
                android.os.Handler r0 = r0.f33403a
                r0.post(r1)
                return
        }
    }

    static {
            androidx.recyclerview.widget.e$b r0 = new androidx.recyclerview.widget.e$b
            r0.<init>()
            androidx.recyclerview.widget.C2961e.f33395h = r0
            return
    }

    public C2961e(androidx.recyclerview.widget.C2958b r2, androidx.recyclerview.widget.C2959c r3) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f33399d = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f33401f = r0
            r1.f33396a = r2
            r1.f33397b = r3
            o6.a r2 = r3.f33383a
            if (r2 == 0) goto L19
            r1.f33398c = r2
            return
        L19:
            androidx.recyclerview.widget.e$b r2 = androidx.recyclerview.widget.C2961e.f33395h
            r1.f33398c = r2
            return
    }

    public final void a(java.util.List r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f33399d
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            androidx.recyclerview.widget.e$a r1 = (androidx.recyclerview.widget.C2961e.a) r1
            r1.a()
            goto L6
        L16:
            return
    }
}

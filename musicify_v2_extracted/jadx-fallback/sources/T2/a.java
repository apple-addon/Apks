package T2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T2.a.C0209a f20789a;

    /* JADX INFO: renamed from: T2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0209a extends T2.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.widget.EditText f20790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T2.g f20791b;

        public C0209a(android.widget.EditText r5) {
                r4 = this;
                r4.<init>()
                r4.f20790a = r5
                T2.g r0 = new T2.g
                r0.<init>(r5)
                r4.f20791b = r0
                r5.addTextChangedListener(r0)
                T2.b r4 = T2.b.f20793b
                if (r4 != 0) goto L37
                java.lang.Object r4 = T2.b.f20792a
                monitor-enter(r4)
                T2.b r0 = T2.b.f20793b     // Catch: java.lang.Throwable -> L31
                if (r0 != 0) goto L33
                T2.b r0 = new T2.b     // Catch: java.lang.Throwable -> L31
                r0.<init>()     // Catch: java.lang.Throwable -> L31
                java.lang.String r1 = "android.text.DynamicLayout$ChangeWatcher"
                java.lang.Class<T2.b> r2 = T2.b.class
                java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L2e
                r3 = 0
                java.lang.Class r1 = java.lang.Class.forName(r1, r3, r2)     // Catch: java.lang.Throwable -> L2e
                T2.b.f20794c = r1     // Catch: java.lang.Throwable -> L2e
            L2e:
                T2.b.f20793b = r0     // Catch: java.lang.Throwable -> L31
                goto L33
            L31:
                r5 = move-exception
                goto L35
            L33:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
                goto L37
            L35:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
                throw r5
            L37:
                T2.b r4 = T2.b.f20793b
                r5.setEditableFactory(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    public a(android.widget.EditText r2) {
            r1 = this;
            r1.<init>()
            T2.a$a r0 = new T2.a$a
            r0.<init>(r2)
            r1.f20789a = r0
            return
    }
}

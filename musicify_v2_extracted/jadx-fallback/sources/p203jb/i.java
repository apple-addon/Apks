package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p203jb.i f61050a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.ArrayList<java.lang.Runnable> f61051b = null;

    static {
            jb.i r0 = new jb.i
            r0.<init>()
            p203jb.i.f61050a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p203jb.i.f61051b = r0
            return
    }

    public static void a() {
            java.util.ArrayList<java.lang.Runnable> r0 = p203jb.i.f61051b
            int r1 = r0.size()
            r2 = 0
        L7:
            if (r2 >= r1) goto L15
            java.lang.Object r3 = r0.get(r2)
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r3.run()
            int r2 = r2 + 1
            goto L7
        L15:
            return
    }
}

package p112f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f57472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.MotionEvent f57474c;

    public a(java.util.ArrayList r1, int r2, android.view.MotionEvent r3) {
            r0 = this;
            r0.<init>()
            r0.f57472a = r1
            r0.f57473b = r2
            r0.f57474c = r3
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L10
            return
        L10:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "changes cannot be empty"
            r0.<init>(r1)
            throw r0
    }
}

package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n2.e.a f75824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Typeface f75825b;

    public a(n2.e.a r1, android.graphics.Typeface r2) {
            r0 = this;
            r0.<init>()
            r0.f75824a = r1
            r0.f75825b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            n2.e$a r0 = r1.f75824a
            m2.g$c r0 = r0.f65679a
            if (r0 == 0) goto Lb
            android.graphics.Typeface r1 = r1.f75825b
            r0.c(r1)
        Lb:
            return
    }
}

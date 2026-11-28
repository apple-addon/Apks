package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n2.e.a f75828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p392t2.o f75829b;

    public c(n2.e.a r1, p392t2.o r2) {
            r0 = this;
            r0.<init>()
            r0.f75828a = r1
            r0.f75829b = r2
            return
    }

    public final void a(t2.k.a r3) {
            r2 = this;
            int r0 = r3.f75855b
            t2.o r1 = r2.f75829b
            n2.e$a r2 = r2.f75828a
            if (r0 != 0) goto L13
            t2.a r0 = new t2.a
            android.graphics.Typeface r3 = r3.f75854a
            r0.<init>(r2, r3)
            r1.execute(r0)
            return
        L13:
            t2.b r3 = new t2.b
            r3.<init>(r2, r0)
            r1.execute(r3)
            return
    }
}

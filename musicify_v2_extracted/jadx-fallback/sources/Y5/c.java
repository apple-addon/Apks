package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p219k6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y5.b f26740a;

    public c(Y5.b r1) {
            r0 = this;
            r0.<init>()
            r0.f26740a = r1
            return
    }

    @Override // p219k6.a
    public final void a(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // p219k6.a
    public final void b(android.graphics.drawable.Drawable r2) {
            r1 = this;
            Y5.b$b$c r0 = new Y5.b$b$c
            Y5.b r1 = r1.f26740a
            if (r2 == 0) goto Lb
            Z0.c r2 = r1.j(r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0.<init>(r2)
            r1.k(r0)
            return
    }
}

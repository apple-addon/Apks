package p480xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p426uj.AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Typeface f83825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p480xf.a.InterfaceC0889a f83826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f83827c;

    /* JADX INFO: renamed from: xf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0889a {
        void a(android.graphics.Typeface r1);
    }

    public a(p480xf.a.InterfaceC0889a r1, android.graphics.Typeface r2) {
            r0 = this;
            r0.<init>()
            r0.f83825a = r2
            r0.f83826b = r1
            return
    }

    @Override // p426uj.AbstractC6315g
    public final void a(int r1) {
            r0 = this;
            boolean r1 = r0.f83827c
            if (r1 != 0) goto Lb
            xf.a$a r1 = r0.f83826b
            android.graphics.Typeface r0 = r0.f83825a
            r1.a(r0)
        Lb:
            return
    }

    @Override // p426uj.AbstractC6315g
    public final void b(android.graphics.Typeface r1, boolean r2) {
            r0 = this;
            boolean r2 = r0.f83827c
            if (r2 != 0) goto L9
            xf.a$a r0 = r0.f83826b
            r0.a(r1)
        L9:
            return
    }
}

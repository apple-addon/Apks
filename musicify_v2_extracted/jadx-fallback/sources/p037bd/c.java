package p037bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements p037bd.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p015ad.d f35873c;

    public c() {
            r2 = this;
            r2.<init>()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r1 = p103ed.l.i(r0, r0)
            if (r1 == 0) goto L10
            r2.f35871a = r0
            r2.f35872b = r0
            return
        L10:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648"
            r2.<init>(r0)
            throw r2
    }

    @Override // Xc.f
    public final void a() {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void b(p015ad.d r1) {
            r0 = this;
            r0.f35873c = r1
            return
    }

    @Override // p037bd.i
    public final void e(p015ad.i r1) {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void f(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final p015ad.d getRequest() {
            r0 = this;
            ad.d r0 = r0.f35873c
            return r0
    }

    @Override // p037bd.i
    public final void h(p015ad.i r2) {
            r1 = this;
            int r0 = r1.f35871a
            int r1 = r1.f35872b
            r2.c(r0, r1)
            return
    }

    @Override // p037bd.i
    public final void i(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // Xc.f
    public final void k() {
            r0 = this;
            return
    }

    @Override // Xc.f
    public final void onDestroy() {
            r0 = this;
            return
    }
}

package p037bd;

import android.graphics.drawable.Drawable;
import p015ad.d;
import p015ad.i;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f35873c;

    public c() {
        if (!l.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f35871a = Integer.MIN_VALUE;
        this.f35872b = Integer.MIN_VALUE;
    }

    @Override // p037bd.i
    public final void b(d dVar) {
        this.f35873c = dVar;
    }

    @Override // p037bd.i
    public final d getRequest() {
        return this.f35873c;
    }

    @Override // p037bd.i
    public final void h(i iVar) throws Throwable {
        iVar.c(this.f35871a, this.f35872b);
    }

    @Override // Xc.f
    public final void a() {
    }

    @Override // Xc.f
    public final void k() {
    }

    @Override // Xc.f
    public final void onDestroy() {
    }

    @Override // p037bd.i
    public final void e(i iVar) {
    }

    @Override // p037bd.i
    public final void f(Drawable drawable) {
    }

    @Override // p037bd.i
    public final void i(Drawable drawable) {
    }
}

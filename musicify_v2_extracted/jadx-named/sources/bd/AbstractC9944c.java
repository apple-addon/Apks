package bd;

import ad.C8489i;
import ad.InterfaceC8484d;
import android.graphics.drawable.Drawable;
import p622ed.C18279l;

/* JADX INFO: renamed from: bd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9944c<T> implements InterfaceC9950i<T> {

    /* JADX INFO: renamed from: a */
    public final int f36426a;

    /* JADX INFO: renamed from: b */
    public final int f36427b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8484d f36428c;

    public AbstractC9944c() {
        if (!C18279l.m24296i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f36426a = Integer.MIN_VALUE;
        this.f36427b = Integer.MIN_VALUE;
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: b */
    public final void mo10996b(InterfaceC8484d interfaceC8484d) {
        this.f36428c = interfaceC8484d;
    }

    @Override // bd.InterfaceC9950i
    public final InterfaceC8484d getRequest() {
        return this.f36428c;
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: h */
    public final void mo11000h(C8489i c8489i) throws Throwable {
        c8489i.mo11004c(this.f36426a, this.f36427b);
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final void mo10253a() {
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final void mo10254k() {
    }

    @Override // p489Xc.InterfaceC7799f
    public final void onDestroy() {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: e */
    public final void mo10998e(C8489i c8489i) {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: f */
    public final void mo10999f(Drawable drawable) {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: i */
    public final void mo11001i(Drawable drawable) {
    }
}

package p369Rc;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p225Kc.InterfaceC3277r;
import p225Kc.InterfaceC3281v;
import p315P0.C4569o;

/* JADX INFO: renamed from: Rc.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5107v implements InterfaceC3281v<BitmapDrawable>, InterfaceC3277r {

    /* JADX INFO: renamed from: a */
    public final Resources f17375a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> f17376b;

    public C5107v(Resources resources, InterfaceC3281v<Bitmap> interfaceC3281v) {
        C4569o.m6867h(resources, "Argument must not be null");
        this.f17375a = resources;
        C4569o.m6867h(interfaceC3281v, "Argument must not be null");
        this.f17376b = interfaceC3281v;
    }

    @Override // p225Kc.InterfaceC3277r
    /* JADX INFO: renamed from: a */
    public final void mo5169a() {
        InterfaceC3281v<Bitmap> interfaceC3281v = this.f17376b;
        if (interfaceC3281v instanceof InterfaceC3277r) {
            ((InterfaceC3277r) interfaceC3281v).mo5169a();
        }
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final void mo5162b() {
        this.f17376b.mo5162b();
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<BitmapDrawable> mo5163c() {
        return BitmapDrawable.class;
    }

    @Override // p225Kc.InterfaceC3281v
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.f17375a, this.f17376b.get());
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        return this.f17376b.getSize();
    }
}

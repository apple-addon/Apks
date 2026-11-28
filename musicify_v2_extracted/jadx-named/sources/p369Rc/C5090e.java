package p369Rc;

import android.graphics.Bitmap;
import p225Kc.InterfaceC3277r;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;
import p315P0.C4569o;
import p622ed.C18279l;

/* JADX INFO: renamed from: Rc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5090e implements InterfaceC3281v<Bitmap>, InterfaceC3277r {

    /* JADX INFO: renamed from: a */
    public final Bitmap f17325a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3493b f17326b;

    public C5090e(InterfaceC3493b interfaceC3493b, Bitmap bitmap) {
        C4569o.m6867h(bitmap, "Bitmap must not be null");
        this.f17325a = bitmap;
        C4569o.m6867h(interfaceC3493b, "BitmapPool must not be null");
        this.f17326b = interfaceC3493b;
    }

    /* JADX INFO: renamed from: d */
    public static C5090e m7378d(InterfaceC3493b interfaceC3493b, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C5090e(interfaceC3493b, bitmap);
    }

    @Override // p225Kc.InterfaceC3277r
    /* JADX INFO: renamed from: a */
    public final void mo5169a() {
        this.f17325a.prepareToDraw();
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final void mo5162b() {
        this.f17326b.mo5416c(this.f17325a);
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<Bitmap> mo5163c() {
        return Bitmap.class;
    }

    @Override // p225Kc.InterfaceC3281v
    public final Bitmap get() {
        return this.f17325a;
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        return C18279l.m24290c(this.f17325a);
    }
}

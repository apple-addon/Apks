package p369Rc;

import android.graphics.Bitmap;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p622ed.C18279l;

/* JADX INFO: renamed from: Rc.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5083C implements InterfaceC2366k<Bitmap, Bitmap> {
    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo3734a(Bitmap bitmap, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(Bitmap bitmap, int i10, int i11, C2364i c2364i) throws IOException {
        return new a(bitmap);
    }

    /* JADX INFO: renamed from: Rc.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3281v<Bitmap> {

        /* JADX INFO: renamed from: a */
        public final Bitmap f17306a;

        public a(Bitmap bitmap) {
            this.f17306a = bitmap;
        }

        @Override // p225Kc.InterfaceC3281v
        /* JADX INFO: renamed from: c */
        public final Class<Bitmap> mo5163c() {
            return Bitmap.class;
        }

        @Override // p225Kc.InterfaceC3281v
        public final Bitmap get() {
            return this.f17306a;
        }

        @Override // p225Kc.InterfaceC3281v
        public final int getSize() {
            return C18279l.m24290c(this.f17306a);
        }

        @Override // p225Kc.InterfaceC3281v
        /* JADX INFO: renamed from: b */
        public final void mo5162b() {
        }
    }
}

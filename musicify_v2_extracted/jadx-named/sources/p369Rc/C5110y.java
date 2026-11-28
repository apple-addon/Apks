package p369Rc;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;
import p410Tc.AbstractC6442c;
import p410Tc.C6444e;

/* JADX INFO: renamed from: Rc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5110y implements InterfaceC2366k<Uri, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C6444e f17384a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3493b f17385b;

    public C5110y(C6444e c6444e, InterfaceC3493b interfaceC3493b) {
        this.f17384a = c6444e;
        this.f17385b = interfaceC3493b;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(Uri uri, C2364i c2364i) throws IOException {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(Uri uri, int i10, int i11, C2364i c2364i) throws IOException {
        InterfaceC3281v interfaceC3281vM8688c = this.f17384a.m8688c(uri, c2364i);
        if (interfaceC3281vM8688c == null) {
            return null;
        }
        return C5100o.m7398a(this.f17385b, (Drawable) ((AbstractC6442c) interfaceC3281vM8688c).get(), i10, i11);
    }
}

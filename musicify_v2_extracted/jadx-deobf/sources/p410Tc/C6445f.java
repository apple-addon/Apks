package p410Tc;

import android.graphics.drawable.Drawable;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Tc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6445f implements InterfaceC2366k<Drawable, Drawable> {
    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo3734a(Drawable drawable, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Drawable> mo3735b(Drawable drawable, int i10, int i11, C2364i c2364i) throws IOException {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new C6443d(drawable2);
        }
        return null;
    }
}

package p470Wc;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.apple.android.music.library3.librarypin.C13012j;
import p183Ic.C2364i;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;
import p369Rc.C5090e;
import p450Vc.C7175c;

/* JADX INFO: renamed from: Wc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7465b implements InterfaceC7466c<Drawable, byte[]> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3493b f25325a;

    /* JADX INFO: renamed from: b */
    public final C7464a f25326b;

    /* JADX INFO: renamed from: c */
    public final C13012j f25327c;

    public C7465b(InterfaceC3493b interfaceC3493b, C7464a c7464a, C13012j c13012j) {
        this.f25325a = interfaceC3493b;
        this.f25326b = c7464a;
        this.f25327c = c13012j;
    }

    @Override // p470Wc.InterfaceC7466c
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<byte[]> mo2675b(InterfaceC3281v<Drawable> interfaceC3281v, C2364i c2364i) {
        Drawable drawable = interfaceC3281v.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f25326b.mo2675b(C5090e.m7378d(this.f25325a, ((BitmapDrawable) drawable).getBitmap()), c2364i);
        }
        if (drawable instanceof C7175c) {
            return this.f25327c.mo2675b(interfaceC3281v, c2364i);
        }
        return null;
    }
}

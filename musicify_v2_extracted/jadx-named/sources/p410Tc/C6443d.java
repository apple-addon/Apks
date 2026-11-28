package p410Tc;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: Tc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6443d extends AbstractC6442c<Drawable> {
    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<Drawable> mo5163c() {
        return this.f21717a.getClass();
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        T t9 = this.f21717a;
        return Math.max(1, t9.getIntrinsicHeight() * t9.getIntrinsicWidth() * 4);
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final void mo5162b() {
    }
}

package Tc;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c<Drawable> {
    @Override // Kc.v
    public final Class<Drawable> c() {
        return this.f21451a.getClass();
    }

    @Override // Kc.v
    public final int getSize() {
        T t9 = this.f21451a;
        return Math.max(1, t9.getIntrinsicHeight() * t9.getIntrinsicWidth() * 4);
    }

    @Override // Kc.v
    public final void b() {
    }
}

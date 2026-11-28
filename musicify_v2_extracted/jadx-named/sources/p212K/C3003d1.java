package p212K;

import android.widget.Magnifier;

/* JADX INFO: renamed from: K.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C3003d1 implements InterfaceC2997b1 {

    /* JADX INFO: renamed from: a */
    public final Magnifier f9765a;

    public C3003d1(Magnifier magnifier) {
        this.f9765a = magnifier;
    }

    @Override // p212K.InterfaceC2997b1
    /* JADX INFO: renamed from: a */
    public final long mo4819a() {
        Magnifier magnifier = this.f9765a;
        return (((long) magnifier.getWidth()) << 32) | (((long) magnifier.getHeight()) & 4294967295L);
    }

    @Override // p212K.InterfaceC2997b1
    /* JADX INFO: renamed from: c */
    public final void mo4821c() {
        this.f9765a.update();
    }

    @Override // p212K.InterfaceC2997b1
    public final void dismiss() {
        this.f9765a.dismiss();
    }
}

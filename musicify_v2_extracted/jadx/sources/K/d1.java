package K;

import android.widget.Magnifier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d1 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f9653a;

    public d1(Magnifier magnifier) {
        this.f9653a = magnifier;
    }

    @Override // K.b1
    public final long a() {
        Magnifier magnifier = this.f9653a;
        return (((long) magnifier.getWidth()) << 32) | (((long) magnifier.getHeight()) & 4294967295L);
    }

    @Override // K.b1
    public final void c() {
        this.f9653a.update();
    }

    @Override // K.b1
    public final void dismiss() {
        this.f9653a.dismiss();
    }
}

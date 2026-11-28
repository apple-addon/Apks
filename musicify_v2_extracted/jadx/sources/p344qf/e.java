package p344qf;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.e f74325a;

    public e(com.google.android.material.floatingactionbutton.e eVar) {
        this.f74325a = eVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        com.google.android.material.floatingactionbutton.e eVar = this.f74325a;
        float rotation = eVar.f54845v.getRotation();
        if (eVar.f54838o == rotation) {
            return true;
        }
        eVar.f54838o = rotation;
        eVar.p();
        return true;
    }
}

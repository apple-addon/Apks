package p834qf;

import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.C17631e;

/* JADX INFO: renamed from: qf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewTreeObserverOnPreDrawListenerC22809e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17631e f76039a;

    public ViewTreeObserverOnPreDrawListenerC22809e(C17631e c17631e) {
        this.f76039a = c17631e;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C17631e c17631e = this.f76039a;
        float rotation = c17631e.f56304v.getRotation();
        if (c17631e.f56297o == rotation) {
            return true;
        }
        c17631e.f56297o = rotation;
        c17631e.mo22439p();
        return true;
    }
}

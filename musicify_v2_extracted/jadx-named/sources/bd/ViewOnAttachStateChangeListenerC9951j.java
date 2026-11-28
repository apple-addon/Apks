package bd;

import ad.InterfaceC8484d;
import android.view.View;
import com.apple.android.music.common.CustomImageView;

/* JADX INFO: renamed from: bd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC9951j implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CustomImageView.C11494c f36437a;

    public ViewOnAttachStateChangeListenerC9951j(CustomImageView.C11494c c11494c) {
        this.f36437a = c11494c;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        InterfaceC8484d request = this.f36437a.getRequest();
        if (request == null || !request.mo10989f()) {
            return;
        }
        request.mo10993j();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        CustomImageView.C11494c c11494c = this.f36437a;
        InterfaceC8484d request = c11494c.getRequest();
        if (request != null) {
            c11494c.f36443e = true;
            request.clear();
            c11494c.f36443e = false;
        }
    }
}

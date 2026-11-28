package p037bd;

import android.view.View;
import com.apple.android.music.common.CustomImageView;
import p015ad.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomImageView.c f35882a;

    public j(CustomImageView.c cVar) {
        this.f35882a = cVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        d request = this.f35882a.getRequest();
        if (request == null || !request.f()) {
            return;
        }
        request.j();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        CustomImageView.c cVar = this.f35882a;
        d request = cVar.getRequest();
        if (request != null) {
            cVar.f35888e = true;
            request.clear();
            cVar.f35888e = false;
        }
    }
}

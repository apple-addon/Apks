package p600d9;

import android.view.MotionEvent;
import android.view.View;
import p524Z6.C8237d;

/* JADX INFO: renamed from: d9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC18068c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8237d.b f58175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18069d f58176b;

    public ViewOnTouchListenerC18068c(C18069d c18069d, C8237d.b bVar) {
        this.f58176b = c18069d;
        this.f58175a = bVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        this.f58176b.f58178t.mo16461L0(this.f58175a);
        return false;
    }
}

package p077d9;

import Z6.d;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.b f56671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f56672b;

    public c(d dVar, d.b bVar) {
        this.f56672b = dVar;
        this.f56671a = bVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        this.f56672b.f56674t.L0(this.f56671a);
        return false;
    }
}

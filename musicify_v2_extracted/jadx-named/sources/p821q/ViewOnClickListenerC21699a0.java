package p821q;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.C8659c;
import p806p.C21288a;

/* JADX INFO: renamed from: q.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC21699a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final C21288a f70496a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8659c f70497b;

    public ViewOnClickListenerC21699a0(C8659c c8659c) {
        this.f70497b = c8659c;
        Context context = c8659c.f30264a.getContext();
        CharSequence charSequence = c8659c.f30271h;
        C21288a c21288a = new C21288a();
        c21288a.f69141e = 4096;
        c21288a.f69143g = 4096;
        c21288a.f69148l = null;
        c21288a.f69149m = null;
        c21288a.f69150n = false;
        c21288a.f69151o = false;
        c21288a.f69152p = 16;
        c21288a.f69145i = context;
        c21288a.f69137a = charSequence;
        this.f70496a = c21288a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C8659c c8659c = this.f70497b;
        Window.Callback callback = c8659c.f30274k;
        if (callback == null || !c8659c.f30275l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f70496a);
    }
}

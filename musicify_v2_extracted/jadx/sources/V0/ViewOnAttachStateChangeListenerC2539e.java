package V0;

import android.content.Context;
import android.view.View;
import kotlin.Unit;

/* JADX INFO: renamed from: V0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC2539e implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2540f f23244a;

    public ViewOnAttachStateChangeListenerC2539e(C2540f c2540f) {
        this.f23244a = c2540f;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Context context = view.getContext();
        C2540f c2540f = this.f23244a;
        if (c2540f.f23251c) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(c2540f.f23253e);
        c2540f.f23251c = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Context context = view.getContext();
        C2540f c2540f = this.f23244a;
        if (c2540f.f23251c) {
            context.getApplicationContext().unregisterComponentCallbacks(c2540f.f23253e);
            c2540f.f23251c = false;
        }
        p004a1.a aVar = c2540f.f23252d;
        if (aVar != null) {
            synchronized (aVar) {
                try {
                    F.K<p004a1.a.C0327a, p004a1.e> k10 = aVar.f28636c;
                    if (k10 != null) {
                        k10.g();
                    }
                    F.K<p004a1.a.C0327a, p004a1.h> k11 = aVar.f28637d;
                    if (k11 != null) {
                        k11.g();
                    }
                    aVar.f28638e = null;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        c2540f.f23252d = null;
    }
}

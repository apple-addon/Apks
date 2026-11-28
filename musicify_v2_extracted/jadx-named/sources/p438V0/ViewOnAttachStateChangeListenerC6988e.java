package p438V0;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import p108F.C1184K;
import p540a1.C8366a;
import p540a1.C8370e;
import p540a1.C8373h;

/* JADX INFO: renamed from: V0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC6988e implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6990f f23545a;

    public ViewOnAttachStateChangeListenerC6988e(C6990f c6990f) {
        this.f23545a = c6990f;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Context context = view.getContext();
        C6990f c6990f = this.f23545a;
        if (c6990f.f23552c) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(c6990f.f23554e);
        c6990f.f23552c = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Context context = view.getContext();
        C6990f c6990f = this.f23545a;
        if (c6990f.f23552c) {
            context.getApplicationContext().unregisterComponentCallbacks(c6990f.f23554e);
            c6990f.f23552c = false;
        }
        C8366a c8366a = c6990f.f23553d;
        if (c8366a != null) {
            synchronized (c8366a) {
                try {
                    C1184K<C8366a.a, C8370e> c1184k = c8366a.f29044c;
                    if (c1184k != null) {
                        c1184k.m2040g();
                    }
                    C1184K<C8366a.a, C8373h> c1184k2 = c8366a.f29045d;
                    if (c1184k2 != null) {
                        c1184k2.m2040g();
                    }
                    c8366a.f29046e = null;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        c6990f.f23553d = null;
    }
}

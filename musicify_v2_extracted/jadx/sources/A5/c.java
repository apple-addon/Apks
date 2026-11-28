package A5;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.A;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends G.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f320c;

    public c(b bVar, ComponentCallbacksC2867o componentCallbacksC2867o, FrameLayout frameLayout) {
        this.f320c = bVar;
        this.f318a = componentCallbacksC2867o;
        this.f319b = frameLayout;
    }

    @Override // androidx.fragment.app.G.m
    public final void g(G g10, ComponentCallbacksC2867o componentCallbacksC2867o, View view, Bundle bundle) {
        if (componentCallbacksC2867o == this.f318a) {
            A a10 = g10.f30893n;
            synchronized (a10.f30848a) {
                try {
                    int size = a10.f30848a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (a10.f30848a.get(i10).f30850a == this) {
                            a10.f30848a.remove(i10);
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b bVar = this.f320c;
            FrameLayout frameLayout = this.f319b;
            bVar.getClass();
            b.w(view, frameLayout);
        }
    }
}

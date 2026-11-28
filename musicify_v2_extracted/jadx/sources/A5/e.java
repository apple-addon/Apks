package A5;

import android.os.Handler;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f323b;

    public e(Handler handler, d dVar) {
        this.f322a = handler;
        this.f323b = dVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar == AbstractC2922u.a.ON_DESTROY) {
            this.f322a.removeCallbacks(this.f323b);
            c10.getLifecycle().d(this);
        }
    }
}

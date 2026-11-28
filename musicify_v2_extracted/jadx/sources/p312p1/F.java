package p312p1;

import android.content.Context;
import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f67791b;

    public F(Context context, H h3) {
        this.f67790a = context;
        this.f67791b = h3;
    }

    @Override // p506z0.Q
    public final void dispose() {
        this.f67790a.getApplicationContext().unregisterComponentCallbacks(this.f67791b);
    }
}

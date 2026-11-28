package p312p1;

import android.content.Context;
import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K f67806b;

    public I(Context context, K k10) {
        this.f67805a = context;
        this.f67806b = k10;
    }

    @Override // p506z0.Q
    public final void dispose() {
        this.f67805a.getApplicationContext().unregisterComponentCallbacks(this.f67806b);
    }
}

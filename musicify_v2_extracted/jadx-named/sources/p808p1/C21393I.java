package p808p1;

import android.content.Context;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: p1.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21393I implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f69489a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C21397K f69490b;

    public C21393I(Context context, ComponentCallbacks2C21397K componentCallbacks2C21397K) {
        this.f69489a = context;
        this.f69490b = componentCallbacks2C21397K;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        this.f69489a.getApplicationContext().unregisterComponentCallbacks(this.f69490b);
    }
}

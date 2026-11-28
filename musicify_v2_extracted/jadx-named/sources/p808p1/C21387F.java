package p808p1;

import android.content.Context;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: p1.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21387F implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f69474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C21391H f69475b;

    public C21387F(Context context, ComponentCallbacks2C21391H componentCallbacks2C21391H) {
        this.f69474a = context;
        this.f69475b = componentCallbacks2C21391H;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        this.f69474a.getApplicationContext().unregisterComponentCallbacks(this.f69475b);
    }
}

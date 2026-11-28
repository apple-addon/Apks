package p184ic;

import com.apple.android.music.common.StoreResponseViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T extends com.apple.android.music.common.StoreResponseViewModel> implements androidx.lifecycle.e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.figarometrics.events.PageRenderEvent f59775a;

    public b(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>()
            r0.f59775a = r1
            return
    }

    @Override // androidx.lifecycle.e0.c
    public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r3) {
            r2 = this;
            java.lang.Class<com.apple.android.music.figarometrics.events.PageRenderEvent> r0 = com.apple.android.music.figarometrics.events.PageRenderEvent.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Exception -> L17
            java.lang.reflect.Constructor r0 = r3.getConstructor(r0)     // Catch: java.lang.Exception -> L17
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.f59775a     // Catch: java.lang.Exception -> L17
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L17
            java.lang.Object r2 = r0.newInstance(r2)     // Catch: java.lang.Exception -> L17
            androidx.lifecycle.b0 r2 = (androidx.lifecycle.b0) r2     // Catch: java.lang.Exception -> L17
            return r2
        L17:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Cannot create an instance of "
            java.lang.String r3 = Hd.a.c(r3, r1)
            r0.<init>(r3, r2)
            throw r0
    }
}

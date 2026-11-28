package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.res.Configuration f67801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p411u1.b f67802b;

    public H(android.content.res.Configuration r1, p411u1.b r2) {
            r0 = this;
            r0.<init>()
            r0.f67801a = r1
            r0.f67802b = r2
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r4) {
            r3 = this;
            android.content.res.Configuration r0 = r3.f67801a
            int r1 = r0.updateFrom(r4)
            u1.b r3 = r3.f67802b
            java.util.HashMap<u1.b$b, java.lang.ref.WeakReference<u1.b$a>> r3 = r3.f76391a
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L12:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r2 = r2.get()
            u1.b$a r2 = (u1.b.a) r2
            if (r2 == 0) goto L34
            int r2 = r2.f76393b
            boolean r2 = android.content.res.Configuration.needNewResources(r1, r2)
            if (r2 == 0) goto L12
        L34:
            r3.remove()
            goto L12
        L38:
            r0.setTo(r4)
            return
    }

    @Override // android.content.ComponentCallbacks
    @p020ai.InterfaceC2824d
    public final void onLowMemory() {
            r0 = this;
            u1.b r0 = r0.f67802b
            java.util.HashMap<u1.b$b, java.lang.ref.WeakReference<u1.b$a>> r0 = r0.f76391a
            r0.clear()
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r1) {
            r0 = this;
            u1.b r0 = r0.f67802b
            java.util.HashMap<u1.b$b, java.lang.ref.WeakReference<u1.b$a>> r0 = r0.f76391a
            r0.clear()
            return
    }
}

package Vi;

/* JADX INFO: renamed from: Vi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2605b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f24298c;

    public /* synthetic */ C2605b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f24296a = r2
            r0.f24297b = r1
            r0.f24298c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f24296a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Object r3 = r2.f24297b
            androidx.lifecycle.H r3 = (androidx.lifecycle.H) r3
            java.lang.Object r2 = r2.f24298c
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1 r2 = (com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1) r2
            r3.removeObserver(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L15:
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r0 = r2.f24297b
            Vi.c0 r0 = (Vi.c0) r0
            if (r0 == 0) goto L2f
            java.util.LinkedHashMap r0 = r0.f24301a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            Vi.h r0 = (Vi.C2611h) r0
            if (r0 != 0) goto L3d
        L2f:
            if (r3 < 0) goto L3b
            java.lang.Object r2 = r2.f24298c
            Vi.h[] r2 = (Vi.C2611h[]) r2
            int r0 = r2.length
            if (r3 >= r0) goto L3b
            r0 = r2[r3]
            goto L3d
        L3b:
            Vi.h r0 = Vi.C2611h.f24315e
        L3d:
            return r0
    }
}

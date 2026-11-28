package W3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.media.Spatializer f24737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f24739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W3.j.a f24740d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.media.Spatializer$OnSpatializerStateChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f24741a;

        public a(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>()
                r0.f24741a = r1
                return
        }

        public final void onSpatializerAvailableChanged(android.media.Spatializer r2, boolean r3) {
                r1 = this;
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r0 = "onSpatializerAvailableChanged() available: "
                r2.<init>(r0)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                C3.C1005x.b(r2)
                java.lang.Runnable r1 = r1.f24741a
                r1.run()
                return
        }

        public final void onSpatializerEnabledChanged(android.media.Spatializer r2, boolean r3) {
                r1 = this;
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r0 = "onSpatializerEnabledChanged() enabled: "
                r2.<init>(r0)
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                C3.C1005x.b(r2)
                java.lang.Runnable r1 = r1.f24741a
                r1.run()
                return
        }
    }

    public j(android.content.Context r3, java.lang.Runnable r4, java.lang.Boolean r5) {
            r2 = this;
            r2.<init>()
            r0 = 0
            if (r3 != 0) goto L8
            r3 = r0
            goto Lc
        L8:
            android.media.AudioManager r3 = A3.j.a(r3)
        Lc:
            r1 = 0
            if (r3 == 0) goto L5a
            if (r5 == 0) goto L18
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L18
            goto L5a
        L18:
            android.media.Spatializer r3 = W3.b.a(r3)
            r2.f24737a = r3
            int r5 = W3.c.a(r3)
            if (r5 == 0) goto L25
            r1 = 1
        L25:
            r2.f24738b = r1
            int r5 = W3.c.a(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SpatializerWrapper() immersiveAudioLevel: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            C3.C1005x.b(r5)
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            r5.<init>(r0)
            r2.f24739c = r5
            W3.j$a r0 = new W3.j$a
            r0.<init>(r4)
            r2.f24740d = r0
            K3.A r2 = new K3.A
            r2.<init>(r5)
            W3.d.a(r3, r2, r0)
            return
        L5a:
            r2.f24737a = r0
            r2.f24738b = r1
            r2.f24739c = r0
            r2.f24740d = r0
            return
    }
}

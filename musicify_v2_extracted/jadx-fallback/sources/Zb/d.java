package Zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List f28269d;

    public /* synthetic */ d(com.apple.android.music.connect.fragments.ReportConcernFragment r2, java.util.List r3, int r4) {
            r1 = this;
            r0 = 2
            r1.f28266a = r0
            r1.<init>()
            r1.f28267b = r2
            r1.f28269d = r3
            r1.f28268c = r4
            return
    }

    public /* synthetic */ d(p308oi.p r1, int r2, java.util.List r3, int r4) {
            r0 = this;
            r0.f28266a = r4
            r0.f28267b = r1
            r0.f28268c = r2
            r0.f28269d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f28268c
            java.util.List r1 = r4.f28269d
            java.lang.Object r2 = r4.f28267b
            int r4 = r4.f28266a
            switch(r4) {
                case 0: goto L4f;
                case 1: goto L43;
                default: goto Lb;
            }
        Lb:
            int r4 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.connect.fragments.ReportConcernFragment r2 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r2
            com.apple.android.music.connect.activity.ReportConcernViewModel r4 = r2.t1()
            com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r2.t1()
            Qj.x0 r2 = r2.getSelectedConcernFlow()
            java.lang.Object r2 = r2.getValue()
            java.lang.Object r3 = r1.get(r0)
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3c
            java.lang.Object r0 = r1.get(r0)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            goto L3d
        L3c:
            r0 = 0
        L3d:
            r4.notifyConcernSelected(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L43:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            oi.p r2 = (p308oi.p) r2
            r2.invoke(r4, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4f:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            oi.p r2 = (p308oi.p) r2
            r2.invoke(r4, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34111c;

    public /* synthetic */ n(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f34109a = r2
            r0.f34110b = r1
            r0.f34111c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            java.lang.Object r0 = r10.f34111c
            java.lang.Object r1 = r10.f34110b
            int r10 = r10.f34109a
            switch(r10) {
                case 0: goto L33;
                case 1: goto L12;
                default: goto L9;
            }
        L9:
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            com.apple.android.music.listennow.ListenNowEpoxyController r0 = (com.apple.android.music.listennow.ListenNowEpoxyController) r0
            androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.listennow.ListenNowEpoxyController.u(r1, r0)
            return r10
        L12:
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            r2 = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            r2.D1()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r6 = r2.getMetricPageId()
            r7 = 0
            r8 = 0
            java.lang.String r5 = "contextualAction"
            r9 = 488(0x1e8, float:6.84E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L33:
            K.w0 r1 = (K.C1566w0) r1
            androidx.work.impl.WorkDatabase r0 = (androidx.work.impl.WorkDatabase) r0
            java.lang.Object r10 = r1.invoke(r0)
            return r10
    }
}

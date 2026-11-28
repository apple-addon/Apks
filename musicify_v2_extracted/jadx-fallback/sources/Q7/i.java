package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends com.apple.android.music.pushnotifications.BaseDBChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.activity.TopNavigationActivity f15711a;

    public i(com.apple.android.music.common.activity.TopNavigationActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f15711a = r1
            return
    }

    public static void a(androidx.fragment.app.G r3, java.lang.String r4) {
            androidx.fragment.app.Q r3 = r3.f30883c
            java.util.List r3 = r3.f()
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.next()
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            boolean r1 = r0 instanceof com.apple.android.music.common.J0
            if (r1 == 0) goto L26
            r1 = r0
            com.apple.android.music.common.J0 r1 = (com.apple.android.music.common.J0) r1
            boolean r2 = r1.z(r4)
            if (r2 == 0) goto L26
            r1.P()
        L26:
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            a(r0, r4)
            goto La
        L2e:
            return
    }

    public static void b(androidx.fragment.app.G r3, java.lang.String r4) {
            androidx.fragment.app.Q r3 = r3.f30883c
            java.util.List r3 = r3.f()
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r3.next()
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            boolean r1 = r0 instanceof com.apple.android.music.common.J0
            if (r1 == 0) goto L26
            r1 = r0
            com.apple.android.music.common.J0 r1 = (com.apple.android.music.common.J0) r1
            boolean r2 = r1.h0(r4)
            if (r2 == 0) goto L26
            r1.P()
        L26:
            java.util.Objects.toString(r0)
            r0.isAdded()
            boolean r1 = r0.isAdded()
            if (r1 == 0) goto La
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            b(r0, r4)
            goto La
        L3a:
            return
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public final void onItemRemoved(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.common.activity.TopNavigationActivity r0 = r0.f15711a
            androidx.fragment.app.H r0 = r0.M()
            a(r0, r1)
            return
    }

    @Override // com.apple.android.music.pushnotifications.BaseDBChangeListener, com.apple.android.music.model.notifications.DBChangeListener
    public final void onItemUpdatedByBannerSetId(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.common.activity.TopNavigationActivity r0 = r0.f15711a
            androidx.fragment.app.H r0 = r0.M()
            b(r0, r1)
            return
    }
}

package J3;

/* JADX INFO: renamed from: J3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1334e implements C3.C1004w.a, W0.i, com.airbnb.epoxy.AbstractC3245w.b, Dh.e, com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener {
    public static java.lang.String a(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.StringBuilder c(int r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            r0.append(r3)
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.model.BaseResponse r1 = (com.apple.android.music.model.BaseResponse) r1
            com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.a(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.e(r1, r2, r3)
            return r0
    }

    @Override // W0.i
    public double h(double r1) {
            r0 = this;
            float[] r0 = W0.e.f24662a
            W0.p r0 = W0.e.f24665d
            double r0 = W0.e.d(r0, r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
            r0 = this;
            com.google.android.exoplayer2.offline.DownloadHelper.d()
            return
    }
}

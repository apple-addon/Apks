package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements J4.C1391e1.c, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8182c;

    public /* synthetic */ M(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8180a = r2
            r0.f8181b = r1
            r0.f8182c = r3
            r0.<init>()
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r4, int r5) {
            r3 = this;
            java.lang.Object r0 = r3.f8181b
            J4.e1 r0 = (J4.C1391e1) r0
            int r1 = r0.x0()
            java.lang.Object r3 = r3.f8182c
            z3.w r3 = (p509z3.C7059w) r3
            r2 = 1
            android.os.Bundle r3 = r3.d(r1, r2)
            J4.z1 r0 = r0.f8499c
            r4.f3(r0, r5, r3, r2)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            int r0 = r1.f8180a
            switch(r0) {
                case 1: goto L15;
                default: goto L5;
            }
        L5:
            com.apple.android.music.F0 r2 = (com.apple.android.music.F0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8182c
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            java.lang.Object r1 = r1.f8181b
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.profiles.BaseProfileEpoxyController.x(r1, r0, r2, r3, r4)
            return
        L15:
            com.apple.android.music.A0 r2 = (com.apple.android.music.A0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8181b
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
            java.lang.Object r1 = r1.f8182c
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r1 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r1
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.c(r0, r1, r2, r3, r4)
            return
    }
}

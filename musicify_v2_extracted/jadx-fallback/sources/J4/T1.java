package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T1 implements J4.G2.e, com.airbnb.epoxy.i0, com.airbnb.epoxy.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8277c;

    public /* synthetic */ T1(java.lang.Object r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r0 = this;
            r0.f8276b = r1
            r0.f8277c = r2
            r0.f8275a = r3
            r0.<init>()
            return
    }

    public /* synthetic */ T1(java.lang.String r1, int r2, J4.A1.a r3) {
            r0 = this;
            r0.<init>()
            r0.f8276b = r1
            r0.f8275a = r2
            r0.f8277c = r3
            return
    }

    @Override // com.airbnb.epoxy.f0
    public boolean a(com.airbnb.epoxy.AbstractC3245w r8, java.lang.Object r9, android.view.View r10, int r11) {
            r7 = this;
            r3 = r8
            q7.e r3 = (p337q7.e) r3
            r4 = r9
            q7.d$a r4 = (q7.d.a) r4
            java.lang.Object r8 = r7.f8276b
            r1 = r8
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            java.lang.Object r8 = r7.f8277c
            r2 = r8
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            int r0 = r7.f8275a
            r5 = r10
            r6 = r11
            boolean r7 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.R(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r3, int r4) {
            r2 = this;
            int r0 = r2.f8275a
            java.lang.Object r1 = r2.f8277c
            J4.A1$a r1 = (J4.A1.a) r1
            java.lang.Object r2 = r2.f8276b
            java.lang.String r2 = (java.lang.String) r2
            r3.i(r4, r0, r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            if (r3 != 0) goto L18
            java.lang.Object r1 = r0.f8276b
            X8.m0 r1 = (X8.m0) r1
            com.apple.android.music.room.h r1 = r1.f26057g
            java.lang.Object r2 = r0.f8277c
            com.apple.android.music.mediaapi.models.EditorialElement r2 = (com.apple.android.music.mediaapi.models.EditorialElement) r2
            r1.getClass()
            int r0 = r0.f8275a
            com.apple.android.music.room.h.a(r2, r0)
        L18:
            return
    }
}

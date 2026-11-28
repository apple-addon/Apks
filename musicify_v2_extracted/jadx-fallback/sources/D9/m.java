package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Dh.e, J4.i4.f, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2820b;

    public /* synthetic */ m(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f2819a = r1
            r0.f2820b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r0 = r3.f2819a
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r0 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction) r0
            r0.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RemoveOfflineAvailableMLAction clearItemDownloadState threw for entity with type "
            r1.<init>(r2)
            java.lang.Object r3 = r3.f2820b
            M6.d r3 = (M6.d) r3
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = r3.c()
            r1.append(r3)
            java.lang.String r3 = ": "
            r1.append(r3)
            java.lang.String r3 = r4.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            com.apple.android.music.model.BaseContentItem r4 = r0.f45406g
            r0.q(r4, r3)
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r4, J4.C1452q2.e r5, int r6) {
            r3 = this;
            J4.b2 r4 = (J4.C1377b2) r4
            J4.q2$e r6 = r4.z(r5)
            J4.A1$b$b r0 = r4.f8440H
            J4.A1$b r1 = r4.f8439G
            java.lang.Object r2 = r3.f2819a
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r3.f2820b
            J4.A1$a r3 = (J4.A1.a) r3
            Zf.q r3 = r0.r(r3, r1, r6, r2)
            J4.Y1 r6 = new J4.Y1
            r6.<init>(r4, r3, r5)
            J4.U1 r5 = new J4.U1
            r5.<init>(r4)
            r3.o(r6, r5)
            return r3
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            c8.a r2 = (p054c8.a) r2
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r3 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r3
            java.lang.Object r0 = r1.f2820b
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            java.lang.Object r1 = r1.f2819a
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.profiles.BaseProfileEpoxyController.g(r1, r0, r2, r3, r4)
            return
    }
}

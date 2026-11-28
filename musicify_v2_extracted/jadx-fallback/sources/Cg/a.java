package Cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Ed.g, C3.C1004w.a, Dh.g, com.airbnb.epoxy.b0, com.airbnb.epoxy.i0, Dh.e, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2146a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f2146a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ a(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r1 = 4
            r0.f2146a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.library.LibraryShowsDetailViewModel.c(r1)
            return
    }

    @Override // Ed.g
    public java.lang.Object apply(java.lang.Object r4) {
            r3 = this;
            int r3 = r3.f2146a
            switch(r3) {
                case 0: goto L46;
                case 1: goto L5;
                case 2: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.lang.String r3 = "ex"
            kotlin.jvm.internal.l.g(r4, r3)
            r4.getMessage()
            Kh.i r3 = Kh.i.f11080a
            return r3
        L14:
            com.apple.android.music.storeapi.modelprivate.Response r4 = (com.apple.android.music.storeapi.modelprivate.Response) r4
            com.apple.android.music.model.BaseResponse r3 = new com.apple.android.music.model.BaseResponse
            r3.<init>()
            int r0 = r4.getStatusCode()
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 < r1) goto L2b
            int r0 = r4.getStatusCode()
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 < r1) goto L45
        L2b:
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "HTTP "
            r1.<init>(r2)
            int r4 = r4.getStatusCode()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            r3.setErrorThrowable(r0)
        L45:
            return r3
        L46:
            yg.F r4 = (p501yg.F) r4
            zg.a r3 = Cg.b.f2147b
            r3.getClass()
            Ck.q0 r3 = p521zg.a.f87518a
            java.lang.String r3 = r3.b(r4)
            java.lang.String r4 = "UTF-8"
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)
            byte[] r3 = r3.getBytes(r4)
            return r3
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r1) {
            r0 = this;
            java.lang.Integer r0 = com.google.firebase.messaging.FcmBroadcastProcessor.c(r1)
            return r0
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.Y r1 = (com.apple.android.music.Y) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            K3.h$a r1 = (K3.InterfaceC1605h.a) r1
            r1.a()
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.c1 r1 = (com.apple.android.music.C3257c1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController.a(r1, r2, r3)
            return
    }
}

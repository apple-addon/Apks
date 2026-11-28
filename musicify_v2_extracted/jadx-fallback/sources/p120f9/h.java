package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.apple.android.music.model.BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p120f9.g f58060a;

    public h(p120f9.g r1) {
            r0 = this;
            r0.f58060a = r1
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getDescription() {
            r2 = this;
            lb.b r0 = D1.v.e()
            java.lang.String r0 = r0.k()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r1 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_US
            java.lang.String r1 = r1.getStoreFrontId()
            boolean r0 = r1.equals(r0)
            f9.g r2 = r2.f58060a
            if (r0 == 0) goto L20
            android.content.Context r2 = r2.f58050d
            r0 = 2132018721(0x7f140621, float:1.9675757E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
        L20:
            android.content.Context r2 = r2.f58050d
            r0 = 2132018720(0x7f140620, float:1.9675755E38)
            java.lang.String r2 = r2.getString(r0)
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getLabel() {
            r5 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            Qj.y0 r1 = p202ja.a1.f60657H
            java.lang.Object r2 = r1.getValue()
            O2.e r2 = (O2.e) r2
            java.lang.String r3 = ""
            if (r2 == 0) goto L1c
            O2.e$a<java.lang.String> r4 = p202ja.a1.f60672o
            java.lang.Object r2 = r2.c(r4)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L1d
        L1c:
            r2 = r3
        L1d:
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L2a
            r2 = 2132018190(0x7f14040e, float:1.967468E38)
            java.lang.String r2 = r0.getString(r2)
        L2a:
            boolean r4 = p202ja.a1.d()
            if (r4 == 0) goto L53
            java.lang.Object r1 = r1.getValue()
            O2.e r1 = (O2.e) r1
            if (r1 == 0) goto L44
            O2.e$a<java.lang.String> r2 = p202ja.a1.f60673p
            java.lang.Object r1 = r1.c(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L43
            goto L44
        L43:
            r3 = r1
        L44:
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L52
            r1 = 2132018189(0x7f14040d, float:1.9674678E38)
            java.lang.String r2 = r0.getString(r1)
            goto L53
        L52:
            r2 = r3
        L53:
            f9.g r5 = r5.f58060a
            boolean r5 = r5.l
            if (r5 == 0) goto L61
            r5 = 2132019733(0x7f140a15, float:1.967781E38)
            java.lang.String r5 = r0.getString(r5)
            return r5
        L61:
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r1 = this;
            f9.g r1 = r1.f58060a
            android.content.Context r1 = r1.f58050d
            r0 = 2132018722(0x7f140622, float:1.9675759E38)
            java.lang.String r1 = r1.getString(r0)
            return r1
    }
}

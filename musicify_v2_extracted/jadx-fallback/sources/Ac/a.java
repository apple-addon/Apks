package Ac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f420b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f419a = r2
            r0.f420b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r4.f420b
            int r4 = r4.f419a
            switch(r4) {
                case 0: goto Lf8;
                case 1: goto Le1;
                case 2: goto Lbc;
                case 3: goto La4;
                case 4: goto L8f;
                case 5: goto L86;
                case 6: goto L7a;
                case 7: goto L51;
                case 8: goto L31;
                default: goto L9;
            }
        L9:
            m1.A r5 = (p252m1.A) r5
            java.lang.String r4 = "coordinates"
            kotlin.jvm.internal.l.g(r5, r4)
            m1.A r4 = r5.E()
            r0 = 0
            if (r4 == 0) goto L1c
            long r0 = r4.q(r5, r0)
        L1c:
            r4 = 32
            long r4 = r0 >> r4
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r4 = p347qi.a.b(r4)
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L31:
            java.util.List r5 = (java.util.List) r5
            l0.t r2 = (p233l0.C5305t) r2
            b0.U0 r4 = r2.f63370U
            b0.O1 r4 = r4.d()
            if (r4 == 0) goto L4c
            b0.U0 r4 = r2.f63370U
            b0.O1 r4 = r4.d()
            kotlin.jvm.internal.l.d(r4)
            z1.Q r4 = r4.f34333a
            r5.add(r4)
            r0 = r1
        L4c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        L51:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            fk.b0 r2 = (fk.C4958b0) r2
            java.lang.String[] r0 = r2.f58301e
            r0 = r0[r4]
            r5.append(r0)
            java.lang.String r0 = ": "
            r5.append(r0)
            dk.e r4 = r2.g(r4)
            java.lang.String r4 = r4.h()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            return r4
        L7a:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            fc.d r2 = (p123fc.d) r2
            Qj.y0 r4 = r2.f58088k
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L86:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents) r2
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage) r5
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.a(r2, r5)
            return r4
        L8f:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = "newTitle"
            kotlin.jvm.internal.l.g(r5, r4)
            java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r2.A1()
            r4.setTitleToShow(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        La4:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r2.get(r4)
            com.apple.android.music.model.Link r4 = (com.apple.android.music.model.Link) r4
            java.lang.String r4 = r4.getId()
            java.lang.String r5 = "getId(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
        Lbc:
            m1.y0$a r5 = (m1.y0.a) r5
            java.lang.String r4 = "$this$layout"
            kotlin.jvm.internal.l.g(r5, r4)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r4 = r2.iterator()
            r1 = r0
        Lca:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto Lde
            java.lang.Object r2 = r4.next()
            m1.y0 r2 = (p252m1.y0) r2
            r3 = 0
            r5.h(r2, r1, r0, r3)
            int r2 = r2.f65019a
            int r1 = r1 + r2
            goto Lca
        Lde:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Le1:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = "key"
            kotlin.jvm.internal.l.g(r5, r4)
            O4.E r2 = (O4.E) r2
            java.util.ArrayList r4 = r2.b()
            boolean r4 = r4.contains(r5)
            r4 = r4 ^ r1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        Lf8:
            java.lang.Long r5 = (java.lang.Long) r5
            long r4 = r5.longValue()
            org.bytedeco.javacpp.Pointer r2 = (org.bytedeco.javacpp.Pointer) r2
            org.bytedeco.javacpp.Pointer r4 = com.apple.mediaservices.amskit.bindings.utils.PointerExtKt.a(r2, r4)
            return r4
    }
}

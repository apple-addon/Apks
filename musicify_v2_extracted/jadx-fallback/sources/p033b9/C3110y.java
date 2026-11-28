package p033b9;

/* JADX INFO: renamed from: b9.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3110y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35587c;

    public /* synthetic */ C3110y(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f35585a = r2
            r0.f35586b = r1
            r0.f35587c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            java.lang.Object r0 = r9.f35587c
            java.lang.Object r1 = r9.f35586b
            int r9 = r9.f35585a
            switch(r9) {
                case 0: goto L2e;
                case 1: goto L12;
                default: goto L9;
            }
        L9:
            oi.l r1 = (p308oi.l) r1
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            kotlin.Unit r9 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.f(r1, r0)
            return r9
        L12:
            T0.o r1 = (T0.InterfaceC2347o) r1
            r9 = 0
            r1.x(r9)
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r0.A1()
            J9.a r9 = r9.getPlaylistSession()
            if (r9 == 0) goto L2b
            J9.a$a r0 = J9.a.EnumC0078a.START
            r9.t(r0)
        L2b:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L2e:
            int r9 = p033b9.AbstractC3109x.f35576j
            r3 = r1
            b9.x r3 = (p033b9.AbstractC3109x) r3
            z0.C0 r9 = r3.f35579g
            java.lang.Object r9 = r9.getValue()
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L3f
            goto L7e
        L3f:
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r9.a()
            java.lang.String r4 = r9.userEmail()
            int r9 = r3.A1()
            java.lang.String r9 = r3.getString(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r4}
            r1 = 2132019474(0x7f140912, float:1.9677284E38)
            java.lang.String r7 = r3.getString(r1, r9)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.l.f(r7, r9)
            androidx.lifecycle.C r9 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r9, r1)
            androidx.lifecycle.x r9 = E.a.g(r9)
            b9.A r2 = new b9.A
            r8 = 0
            r6 = r0
            w0.W4 r6 = (p446w0.W4) r6
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0 = 3
            r1 = 0
            Nj.C1699g.c(r9, r1, r1, r2, r0)
        L7e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}

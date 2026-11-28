package Sa;

/* JADX INFO: renamed from: Sa.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2143q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19307c;

    public /* synthetic */ C2143q(com.apple.android.music.collection.fragment.DialogHostFragment r1, com.apple.android.music.collection.fragment.DialogHostFragment.b r2, p338q8.AbstractC6074q4 r3) {
            r0 = this;
            r1 = 1
            r0.f19305a = r1
            r0.<init>()
            r0.f19306b = r2
            r0.f19307c = r3
            return
    }

    public /* synthetic */ C2143q(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19305a = r2
            r0.f19306b = r1
            r0.f19307c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            java.lang.Object r0 = r5.f19307c
            java.lang.Object r1 = r5.f19306b
            int r5 = r5.f19305a
            switch(r5) {
                case 0: goto L5a;
                case 1: goto L4a;
                case 2: goto L40;
                case 3: goto L36;
                default: goto L9;
            }
        L9:
            g0.b r1 = (p132g0.C4984b) r1
            M0.s r5 = r1.f58397f
            N5.B r2 = new N5.B
            i0.h r0 = (p172i0.h) r0
            r3 = 10
            r2.<init>(r0, r3)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            L1.i r3 = new L1.i
            r4 = 4
            r3.<init>(r0, r4, r2)
            M0.t r1 = r1.f58396e
            java.lang.String r2 = "dataBuilder"
            r1.c(r2, r5, r3)
            T r5 = r0.f62969a
            if (r5 == 0) goto L2f
            e0.c r5 = (p090e0.c) r5
            return r5
        L2f:
            java.lang.String r5 = "result"
            kotlin.jvm.internal.l.m(r5)
            r5 = 0
            throw r5
        L36:
            Aa.m r1 = (Aa.m) r1
            Oa.d r0 = (Oa.d) r0
            r1.invoke(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L40:
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a$c$b r1 = (com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c.b) r1
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            r1.onDestroy(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L4a:
            java.lang.String r5 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            com.apple.android.music.collection.fragment.DialogHostFragment$b r1 = (com.apple.android.music.collection.fragment.DialogHostFragment.b) r1
            q8.q4 r0 = (p338q8.AbstractC6074q4) r0
            r1.onDestroyActionMode()
            r5 = 0
            r0.q0(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L5a:
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r1 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r1
            com.apple.android.music.download.g r0 = (com.apple.android.music.download.g) r0
            kotlin.Unit r5 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.a(r1, r0)
            return r5
    }
}

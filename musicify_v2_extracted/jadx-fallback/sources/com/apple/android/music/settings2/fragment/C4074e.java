package com.apple.android.music.settings2.fragment;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4074e implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sa.d0 f49542a;

    public C4074e(Sa.d0 r1) {
            r0 = this;
            r0.<init>()
            r0.f49542a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            S.A r2 = (S.A) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$GroupedSection"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L26
        L20:
            Sa.d0 r1 = r1.f49542a
            r2 = 0
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.h(r1, r3, r2)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

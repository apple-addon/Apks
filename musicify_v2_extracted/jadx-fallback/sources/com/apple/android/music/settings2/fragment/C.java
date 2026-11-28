package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings2.fragment.ListPreferenceFragment$PageContent$1$1$1$1$1$1$1$1", f = "ListPreferenceFragment.kt", l = {110}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.fragment.ListPreferenceFragment f49337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f49338c;

    public C(com.apple.android.music.settings2.fragment.ListPreferenceFragment r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.C> r3) {
            r0 = this;
            r0.f49337b = r1
            r0.f49338c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.settings2.fragment.C r2 = new com.apple.android.music.settings2.fragment.C
            com.apple.android.music.settings2.fragment.ListPreferenceFragment r0 = r1.f49337b
            int r1 = r1.f49338c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.settings2.fragment.C r0 = (com.apple.android.music.settings2.fragment.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f49336a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L3c
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            com.apple.android.music.settings2.fragment.ListPreferenceFragment r6 = r5.f49337b
            androidx.lifecycle.d0 r1 = r6.f49435a
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.settings2.model.SettingsViewModel r1 = (com.apple.android.music.settings2.model.SettingsViewModel) r1
            ja.E0 r1 = r1.getSettingsManager()
            java.lang.String r6 = r6.f49439e
            O2.e$a r6 = O2.h.b(r6)
            java.lang.Integer r3 = new java.lang.Integer
            int r4 = r5.f49338c
            r3.<init>(r4)
            r5.f49336a = r2
            java.lang.Object r5 = r1.g(r6, r3, r5)
            if (r5 != r0) goto L3c
            return r0
        L3c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}

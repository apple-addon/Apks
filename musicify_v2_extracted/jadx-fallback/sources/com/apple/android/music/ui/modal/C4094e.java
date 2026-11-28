package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheet$2$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4094e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f50881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f50882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M0.q<p453w7.p0> f50883c;

    public C4094e(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, androidx.lifecycle.C r2, M0.q<p453w7.p0> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.C4094e> r4) {
            r0 = this;
            r0.f50881a = r1
            r0.f50882b = r2
            r0.f50883c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.ui.modal.e r3 = new com.apple.android.music.ui.modal.e
            androidx.lifecycle.C r0 = r2.f50882b
            M0.q<w7.p0> r1 = r2.f50883c
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r2.f50881a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.e r0 = (com.apple.android.music.ui.modal.C4094e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r3.f50881a
            r0 = 0
            androidx.lifecycle.H r4 = r4.getSuggestedSongs(r0)
            R4.j r0 = new R4.j
            M0.q<w7.p0> r1 = r3.f50883c
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.android.music.ui.modal.AnthemBottomSheetKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.ui.modal.AnthemBottomSheetKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            androidx.lifecycle.C r3 = r3.f50882b
            r4.observe(r3, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}

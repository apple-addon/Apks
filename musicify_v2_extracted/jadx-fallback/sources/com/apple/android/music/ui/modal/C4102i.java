package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$4$1", f = "AnthemBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class C4102i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f50915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f50917c;

    public C4102i(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50915a = r1
            r0.f50916b = r2
            r0.f50917c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.ui.modal.i r3 = new com.apple.android.music.ui.modal.i
            z0.t0 r0 = r2.f50916b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r2.f50915a
            z0.t0<java.lang.String> r2 = r2.f50917c
            r3.<init>(r1, r0, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.i r0 = (com.apple.android.music.ui.modal.C4102i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50916b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
            if (r2 == r0) goto L26
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r1.f50915a
            z0.t0 r2 = r2.getLoadingText()
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L21
            java.lang.String r2 = ""
        L21:
            z0.t0<java.lang.String> r1 = r1.f50917c
            r1.setValue(r2)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

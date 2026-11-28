package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC6996r0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$5$4$1$1$2$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3278e1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39131b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3278e1(PlaylistEditFragment playlistEditFragment, InterfaceC6996r0 interfaceC6996r0, Continuation<? super C3278e1> continuation) {
        super(2, continuation);
        this.f39130a = playlistEditFragment;
        this.f39131b = interfaceC6996r0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3278e1(this.f39130a, this.f39131b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3278e1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        if (this.f39130a.showModalSheet() != null) {
            this.f39131b.f(-1);
        }
        return Unit.f62964a;
    }
}

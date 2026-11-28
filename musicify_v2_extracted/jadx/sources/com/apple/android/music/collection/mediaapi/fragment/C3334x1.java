package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$bottomSheetValues$5$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3334x1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f39328b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3334x1(PlaylistEditFragment playlistEditFragment, boolean z10, Continuation<? super C3334x1> continuation) {
        super(2, continuation);
        this.f39327a = playlistEditFragment;
        this.f39328b = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3334x1(this.f39327a, this.f39328b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3334x1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        HashMap<String, String> map = PlaylistEditFragment.f38861e;
        this.f39327a.A1().playlistPublicStateUpdated(this.f39328b);
        return Unit.f62964a;
    }
}

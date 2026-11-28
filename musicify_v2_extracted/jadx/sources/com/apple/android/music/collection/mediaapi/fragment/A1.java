package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$updateSelectModeAtPosition$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class A1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Boolean, Unit> f38595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f38597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38598d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(int i10, PlaylistEditFragment playlistEditFragment, Continuation continuation, p308oi.l lVar, boolean z10) {
        super(2, continuation);
        this.f38595a = lVar;
        this.f38596b = z10;
        this.f38597c = playlistEditFragment;
        this.f38598d = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new A1(this.f38598d, this.f38597c, continuation, this.f38595a, this.f38596b);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((A1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        boolean z10 = this.f38596b;
        this.f38595a.invoke(Boolean.valueOf(z10));
        HashMap<String, String> map = PlaylistEditFragment.f38861e;
        this.f38597c.A1().selectTrackIndexForDeletion(z10, this.f38598d);
        return Unit.f62964a;
    }
}

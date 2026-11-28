package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$onPositionSelectedForDeletion$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3340z1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p337q7.l, Unit> f39338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f39340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3340z1(int i10, PlaylistEditFragment playlistEditFragment, Continuation continuation, p308oi.l lVar, boolean z10) {
        super(2, continuation);
        this.f39338a = lVar;
        this.f39339b = playlistEditFragment;
        this.f39340c = z10;
        this.f39341d = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        boolean z10 = this.f39340c;
        return new C3340z1(this.f39341d, this.f39339b, continuation, this.f39338a, z10);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3340z1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f39338a.invoke(p337q7.l.NONE);
        HashMap<String, String> map = PlaylistEditFragment.f38861e;
        this.f39339b.A1().selectTrackIndexForDeletion(this.f39340c, this.f39341d);
        return Unit.f62964a;
    }
}

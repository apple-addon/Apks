package com.apple.android.music.collection.mediaapi.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.playback.BR;
import com.google.android.material.appbar.AppBarLayout;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$initSearchAppBar$2", f = "PlaylistFragment.kt", l = {BR.sourceData}, m = "invokeSuspend")
public final class P1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f38839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f38840c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1(PlaylistFragment playlistFragment, Continuation<? super P1> continuation) {
        super(2, continuation);
        this.f38840c = playlistFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        P1 p8 = new P1(this.f38840c, continuation);
        p8.f38839b = obj;
        return p8;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((P1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Nj.G g10;
        Integer num;
        AbstractC6131tb abstractC6131tb;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f38838a;
        PlaylistFragment playlistFragment = this.f38840c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f38839b;
            com.apple.android.music.K k10 = new com.apple.android.music.K();
            k10.p("Header");
            long j10 = k10.f37592a;
            PlaylistFragment.a aVar2 = PlaylistFragment.f38916g0;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = playlistFragment.f38936e;
            if (exclusiveViewPoolEpoxyRecyclerView == null) {
                kotlin.jvm.internal.l.m("recyclerView");
                throw null;
            }
            RecyclerView.f adapter = exclusiveViewPoolEpoxyRecyclerView.getAdapter();
            if (adapter != null) {
                this.f38839b = g11;
                this.f38838a = 1;
                Object objC = com.apple.android.music.common.views.G.c(adapter, j10, this);
                if (objC == aVar) {
                    return aVar;
                }
                obj = objC;
                g10 = g11;
            } else {
                g10 = g11;
                num = null;
            }
            if (num != null) {
                abstractC6131tb = playlistFragment.f38934d;
                if (abstractC6131tb != null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                AppBarLayout collapsingSearchAppBar = abstractC6131tb.f73566b0;
                kotlin.jvm.internal.l.f(collapsingSearchAppBar, "collapsingSearchAppBar");
                PlaylistFragment.N1(collapsingSearchAppBar, true);
            } else {
                Nj.H.d(g10, new CancellationException("recyclerView adapter is null. This should never happen!"));
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g10 = (Nj.G) this.f38839b;
        p020ai.r.b(obj);
        num = (Integer) obj;
        if (num != null) {
            abstractC6131tb = playlistFragment.f38934d;
            if (abstractC6131tb != null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar2 = abstractC6131tb.f73566b0;
            kotlin.jvm.internal.l.f(collapsingSearchAppBar2, "collapsingSearchAppBar");
            PlaylistFragment.N1(collapsingSearchAppBar2, true);
        } else {
            Nj.H.d(g10, new CancellationException("recyclerView adapter is null. This should never happen!"));
        }
        return Unit.f62964a;
    }
}

package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.C10574K;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.appbar.AppBarLayout;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$initSearchAppBar$2", m24904f = "PlaylistFragment.kt", m24905l = {C13449BR.sourceData}, m24906m = "invokeSuspend")
public final class C10867P1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40009a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f40010b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlaylistFragment f40011c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10867P1(PlaylistFragment playlistFragment, Continuation<? super C10867P1> continuation) {
        super(2, continuation);
        this.f40011c = playlistFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C10867P1 c10867p1 = new C10867P1(this.f40011c, continuation);
        c10867p1.f40010b = obj;
        return c10867p1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10867P1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4052G interfaceC4052G;
        Integer num;
        AbstractC22656tb abstractC22656tb;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40009a;
        PlaylistFragment playlistFragment = this.f40011c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f40010b;
            C10574K c10574k = new C10574K();
            c10574k.m14988p("Header");
            long j10 = c10574k.f38181a;
            PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = playlistFragment.f40108e;
            if (exclusiveViewPoolEpoxyRecyclerView == null) {
                C19981l.m26531m("recyclerView");
                throw null;
            }
            RecyclerView.AbstractC9405f adapter = exclusiveViewPoolEpoxyRecyclerView.getAdapter();
            if (adapter != null) {
                this.f40010b = interfaceC4052G2;
                this.f40009a = 1;
                Object objM16143c = C12079G.m16143c(adapter, j10, this);
                if (objM16143c == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM16143c;
                interfaceC4052G = interfaceC4052G2;
            } else {
                interfaceC4052G = interfaceC4052G2;
                num = null;
            }
            if (num != null) {
                abstractC22656tb = playlistFragment.f40106d;
                if (abstractC22656tb != null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                AppBarLayout collapsingSearchAppBar = abstractC22656tb.f75274b0;
                C19981l.m26524f(collapsingSearchAppBar, "collapsingSearchAppBar");
                PlaylistFragment.m15526N1(collapsingSearchAppBar, true);
            } else {
                C4054H.m6145d(interfaceC4052G, new CancellationException("recyclerView adapter is null. This should never happen!"));
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC4052G = (InterfaceC4052G) this.f40010b;
        C8541r.m11034b(obj);
        num = (Integer) obj;
        if (num != null) {
            abstractC22656tb = playlistFragment.f40106d;
            if (abstractC22656tb != null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar2 = abstractC22656tb.f75274b0;
            C19981l.m26524f(collapsingSearchAppBar2, "collapsingSearchAppBar");
            PlaylistFragment.m15526N1(collapsingSearchAppBar2, true);
        } else {
            C4054H.m6145d(interfaceC4052G, new CancellationException("recyclerView adapter is null. This should never happen!"));
        }
        return Unit.f64582a;
    }
}

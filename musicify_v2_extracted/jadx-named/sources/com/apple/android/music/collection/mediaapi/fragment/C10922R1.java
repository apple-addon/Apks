package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import android.util.Log;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.C10574K;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.common.views.C12155r;
import com.apple.android.music.common.views.C12157s;
import com.apple.android.music.common.views.C12163v;
import com.apple.android.music.common.views.C12165w;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22159R1;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$launchSearchFilterMode$1", m24904f = "PlaylistFragment.kt", m24905l = {C13449BR.tilesPerRow, C13449BR.topTitle, C13449BR.trackProfileOwner, C13449BR.upcomingTime}, m24906m = "invokeSuspend")
public final class C10922R1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40165a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f40166b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlaylistFragment f40167c;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.R1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlaylistFragment f40168a;

        public a(PlaylistFragment playlistFragment) {
            this.f40168a = playlistFragment;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
            PlaylistFragment playlistFragment = this.f40168a;
            AbstractC22159R1 abstractC22159R1M15530A1 = playlistFragment.m15530A1();
            if (abstractC22159R1M15530A1 != null) {
                if (playlistFragment.f40118y) {
                    Object tag = abstractC22159R1M15530A1.f72685X.getTag(R.id.original_height);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    if (num != null) {
                        playlistFragment.m15544u1(num.intValue(), true);
                    }
                } else {
                    AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
                    if (abstractC22656tb == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22656tb.f75278f0.getPaddingTop();
                }
                abstractC22159R1M15530A1.f72686Y.performClick();
                playlistFragment.m15531B1().getPlaylistSearchTerm();
                abstractC22159R1M15530A1.f72689b0.m11309s(playlistFragment.m15531B1().getPlaylistSearchTerm(), false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10922R1(PlaylistFragment playlistFragment, Continuation<? super C10922R1> continuation) {
        super(2, continuation);
        this.f40167c = playlistFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C10922R1 c10922r1 = new C10922R1(this.f40167c, continuation);
        c10922r1.f40166b = obj;
        return c10922r1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10922R1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x0112  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a7  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r12 == r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0114, code lost:
    
        if (r11 == r0) goto L69;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4052G interfaceC4052G;
        Integer num;
        AbstractC22656tb abstractC22656tb;
        AbstractC22656tb abstractC22656tb2;
        AbstractC22656tb abstractC22656tb3;
        Object objM6244r;
        AbstractC22656tb abstractC22656tb4;
        PlaylistPageController playlistPageController;
        C4111l c4111l;
        C12157s c12157s;
        Object objM6244r2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40165a;
        PlaylistFragment playlistFragment = this.f40167c;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f40166b;
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                    abstractC22656tb4 = playlistFragment.f40106d;
                    if (abstractC22656tb4 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    this.f40165a = 3;
                    if (C12079G.m16145e(abstractC22656tb4, this) != enumC18475a) {
                        PlaylistFragment.C10894a c10894a2 = PlaylistFragment.f40088g0;
                        playlistPageController = playlistFragment.f40112g;
                        if (playlistPageController != null) {
                            C19981l.m26531m("playlistPageController");
                            throw null;
                        }
                        this.f40166b = null;
                        this.f40165a = 4;
                        c4111l = new C4111l(1, C12957W.m16698c(this));
                        c4111l.m6245s();
                        c12157s = new C12157s(playlistPageController, c4111l);
                        c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                        if (playlistPageController.isBuildingModelsInProgress()) {
                            playlistPageController.addModelBuildListener(c12157s);
                        } else if (c4111l.isActive()) {
                            c4111l.resumeWith(Unit.f64582a);
                        }
                        objM6244r2 = c4111l.m6244r();
                        if (objM6244r2 != enumC18475a) {
                            objM6244r2 = Unit.f64582a;
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    C8541r.m11034b(obj);
                    PlaylistFragment.C10894a c10894a3 = PlaylistFragment.f40088g0;
                    playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController != null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    this.f40166b = null;
                    this.f40165a = 4;
                    c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    c12157s = new C12157s(playlistPageController, c4111l);
                    c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                    if (playlistPageController.isBuildingModelsInProgress()) {
                        playlistPageController.addModelBuildListener(c12157s);
                    } else if (c4111l.isActive()) {
                        c4111l.resumeWith(Unit.f64582a);
                    }
                    objM6244r2 = c4111l.m6244r();
                    if (objM6244r2 != enumC18475a) {
                        objM6244r2 = Unit.f64582a;
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            }
            PlaylistFragment.C10894a c10894a4 = PlaylistFragment.f40088g0;
            AbstractC22656tb abstractC22656tb5 = playlistFragment.f40106d;
            if (abstractC22656tb5 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            CoordinatorLayout playlistFragmentContainer = abstractC22656tb5.f75278f0;
            C19981l.m26524f(playlistFragmentContainer, "playlistFragmentContainer");
            if (!playlistFragmentContainer.isLaidOut() || playlistFragmentContainer.isLayoutRequested()) {
                playlistFragmentContainer.addOnLayoutChangeListener(new a(playlistFragment));
            } else {
                AbstractC22159R1 abstractC22159R1M15530A1 = playlistFragment.m15530A1();
                if (abstractC22159R1M15530A1 != null) {
                    if (playlistFragment.f40118y) {
                        Object tag = abstractC22159R1M15530A1.f72685X.getTag(R.id.original_height);
                        Integer num2 = tag instanceof Integer ? (Integer) tag : null;
                        if (num2 != null) {
                            playlistFragment.m15544u1(num2.intValue(), true);
                        }
                    } else {
                        AbstractC22656tb abstractC22656tb6 = playlistFragment.f40106d;
                        if (abstractC22656tb6 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        C4060K.m6151c(Log.i("PlaylistFragment", "launchSearchFilterMode(): after layout, fragment root view padding: " + abstractC22656tb6.f75278f0.getPaddingTop()));
                    }
                    abstractC22159R1M15530A1.f72686Y.performClick();
                    playlistFragment.m15531B1().getPlaylistSearchTerm();
                    abstractC22159R1M15530A1.f72689b0.m11309s(playlistFragment.m15531B1().getPlaylistSearchTerm(), false);
                }
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4052G = (InterfaceC4052G) this.f40166b;
        C10574K c10574k = new C10574K();
        c10574k.m14988p("Header");
        long j10 = c10574k.f38181a;
        PlaylistFragment.C10894a c10894a5 = PlaylistFragment.f40088g0;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = playlistFragment.f40108e;
        if (exclusiveViewPoolEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        RecyclerView.AbstractC9405f adapter = exclusiveViewPoolEpoxyRecyclerView.getAdapter();
        if (adapter == null) {
            num = null;
            PlaylistFragment.C10894a c10894a6 = PlaylistFragment.f40088g0;
            if (num == null) {
                C4054H.m6145d(interfaceC4052G, new CancellationException("recyclerView adapter is null. This should never happen!"));
            } else if (playlistFragment.f40118y) {
                PlaylistFragment.C10894a c10894a7 = PlaylistFragment.f40088g0;
                playlistPageController = playlistFragment.f40112g;
                if (playlistPageController != null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                this.f40166b = null;
                this.f40165a = 4;
                c4111l = new C4111l(1, C12957W.m16698c(this));
                c4111l.m6245s();
                c12157s = new C12157s(playlistPageController, c4111l);
                c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                if (playlistPageController.isBuildingModelsInProgress()) {
                    playlistPageController.addModelBuildListener(c12157s);
                } else if (c4111l.isActive()) {
                    c4111l.resumeWith(Unit.f64582a);
                }
                objM6244r2 = c4111l.m6244r();
                if (objM6244r2 != enumC18475a) {
                    objM6244r2 = Unit.f64582a;
                }
            } else {
                abstractC22656tb = playlistFragment.f40106d;
                if (abstractC22656tb != null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                if (abstractC22656tb.f75278f0.getPaddingTop() != 0) {
                    PlaylistFragment.C10894a c10894a8 = PlaylistFragment.f40088g0;
                    playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController != null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    this.f40166b = null;
                    this.f40165a = 4;
                    c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    c12157s = new C12157s(playlistPageController, c4111l);
                    c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                    if (playlistPageController.isBuildingModelsInProgress()) {
                        playlistPageController.addModelBuildListener(c12157s);
                    } else if (c4111l.isActive()) {
                        c4111l.resumeWith(Unit.f64582a);
                    }
                    objM6244r2 = c4111l.m6244r();
                    if (objM6244r2 != enumC18475a) {
                        objM6244r2 = Unit.f64582a;
                    }
                } else {
                    abstractC22656tb2 = playlistFragment.f40106d;
                    if (abstractC22656tb2 != null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    if (abstractC22656tb2.mo11696v()) {
                        PlaylistFragment.C10894a c10894a9 = PlaylistFragment.f40088g0;
                        playlistPageController = playlistFragment.f40112g;
                        if (playlistPageController != null) {
                            C19981l.m26531m("playlistPageController");
                            throw null;
                        }
                        this.f40166b = null;
                        this.f40165a = 4;
                        c4111l = new C4111l(1, C12957W.m16698c(this));
                        c4111l.m6245s();
                        c12157s = new C12157s(playlistPageController, c4111l);
                        c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                        if (playlistPageController.isBuildingModelsInProgress()) {
                            playlistPageController.addModelBuildListener(c12157s);
                        } else if (c4111l.isActive()) {
                            c4111l.resumeWith(Unit.f64582a);
                        }
                        objM6244r2 = c4111l.m6244r();
                        if (objM6244r2 != enumC18475a) {
                            objM6244r2 = Unit.f64582a;
                        }
                    } else {
                        abstractC22656tb3 = playlistFragment.f40106d;
                        if (abstractC22656tb3 != null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        this.f40166b = null;
                        this.f40165a = 2;
                        C4111l c4111l2 = new C4111l(1, C12957W.m16698c(this));
                        c4111l2.m6245s();
                        C12165w c12165w = new C12165w(abstractC22656tb3, c4111l2);
                        c4111l2.m6247u(new C12163v(abstractC22656tb3, c12165w));
                        abstractC22656tb3.addOnPropertyChangedCallback(c12165w);
                        objM6244r = c4111l2.m6244r();
                        if (objM6244r != enumC18475a) {
                            objM6244r = Unit.f64582a;
                        }
                        if (objM6244r != enumC18475a) {
                            PlaylistFragment.C10894a c10894a10 = PlaylistFragment.f40088g0;
                            abstractC22656tb4 = playlistFragment.f40106d;
                            if (abstractC22656tb4 == null) {
                                C19981l.m26531m("mBinding");
                                throw null;
                            }
                            this.f40165a = 3;
                            if (C12079G.m16145e(abstractC22656tb4, this) != enumC18475a) {
                                PlaylistFragment.C10894a c10894a11 = PlaylistFragment.f40088g0;
                                playlistPageController = playlistFragment.f40112g;
                                if (playlistPageController != null) {
                                    C19981l.m26531m("playlistPageController");
                                    throw null;
                                }
                                this.f40166b = null;
                                this.f40165a = 4;
                                c4111l = new C4111l(1, C12957W.m16698c(this));
                                c4111l.m6245s();
                                c12157s = new C12157s(playlistPageController, c4111l);
                                c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                                if (playlistPageController.isBuildingModelsInProgress()) {
                                    playlistPageController.addModelBuildListener(c12157s);
                                } else if (c4111l.isActive()) {
                                    c4111l.resumeWith(Unit.f64582a);
                                }
                                objM6244r2 = c4111l.m6244r();
                                if (objM6244r2 != enumC18475a) {
                                    objM6244r2 = Unit.f64582a;
                                }
                            }
                        }
                    }
                }
            }
            return Unit.f64582a;
        }
        this.f40166b = interfaceC4052G;
        this.f40165a = 1;
        obj = C12079G.m16143c(adapter, j10, this);
        return enumC18475a;
        num = (Integer) obj;
        PlaylistFragment.C10894a c10894a12 = PlaylistFragment.f40088g0;
        if (num == null) {
            if (playlistFragment.f40118y) {
                PlaylistFragment.C10894a c10894a13 = PlaylistFragment.f40088g0;
                playlistPageController = playlistFragment.f40112g;
                if (playlistPageController != null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                this.f40166b = null;
                this.f40165a = 4;
                c4111l = new C4111l(1, C12957W.m16698c(this));
                c4111l.m6245s();
                c12157s = new C12157s(playlistPageController, c4111l);
                c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                if (playlistPageController.isBuildingModelsInProgress()) {
                    playlistPageController.addModelBuildListener(c12157s);
                } else if (c4111l.isActive()) {
                    c4111l.resumeWith(Unit.f64582a);
                }
                objM6244r2 = c4111l.m6244r();
                if (objM6244r2 != enumC18475a) {
                    objM6244r2 = Unit.f64582a;
                }
            } else {
                abstractC22656tb = playlistFragment.f40106d;
                if (abstractC22656tb != null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                if (abstractC22656tb.f75278f0.getPaddingTop() != 0) {
                    PlaylistFragment.C10894a c10894a14 = PlaylistFragment.f40088g0;
                    playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController != null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    this.f40166b = null;
                    this.f40165a = 4;
                    c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    c12157s = new C12157s(playlistPageController, c4111l);
                    c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                    if (playlistPageController.isBuildingModelsInProgress()) {
                        playlistPageController.addModelBuildListener(c12157s);
                    } else if (c4111l.isActive()) {
                        c4111l.resumeWith(Unit.f64582a);
                    }
                    objM6244r2 = c4111l.m6244r();
                    if (objM6244r2 != enumC18475a) {
                        objM6244r2 = Unit.f64582a;
                    }
                } else {
                    abstractC22656tb2 = playlistFragment.f40106d;
                    if (abstractC22656tb2 != null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    if (abstractC22656tb2.mo11696v()) {
                        PlaylistFragment.C10894a c10894a15 = PlaylistFragment.f40088g0;
                        playlistPageController = playlistFragment.f40112g;
                        if (playlistPageController != null) {
                            C19981l.m26531m("playlistPageController");
                            throw null;
                        }
                        this.f40166b = null;
                        this.f40165a = 4;
                        c4111l = new C4111l(1, C12957W.m16698c(this));
                        c4111l.m6245s();
                        c12157s = new C12157s(playlistPageController, c4111l);
                        c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                        if (playlistPageController.isBuildingModelsInProgress()) {
                            playlistPageController.addModelBuildListener(c12157s);
                        } else if (c4111l.isActive()) {
                            c4111l.resumeWith(Unit.f64582a);
                        }
                        objM6244r2 = c4111l.m6244r();
                        if (objM6244r2 != enumC18475a) {
                            objM6244r2 = Unit.f64582a;
                        }
                    } else {
                        abstractC22656tb3 = playlistFragment.f40106d;
                        if (abstractC22656tb3 != null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        this.f40166b = null;
                        this.f40165a = 2;
                        C4111l c4111l3 = new C4111l(1, C12957W.m16698c(this));
                        c4111l3.m6245s();
                        C12165w c12165w2 = new C12165w(abstractC22656tb3, c4111l3);
                        c4111l3.m6247u(new C12163v(abstractC22656tb3, c12165w2));
                        abstractC22656tb3.addOnPropertyChangedCallback(c12165w2);
                        objM6244r = c4111l3.m6244r();
                        if (objM6244r != enumC18475a) {
                            objM6244r = Unit.f64582a;
                        }
                        if (objM6244r != enumC18475a) {
                            PlaylistFragment.C10894a c10894a16 = PlaylistFragment.f40088g0;
                            abstractC22656tb4 = playlistFragment.f40106d;
                            if (abstractC22656tb4 == null) {
                                C19981l.m26531m("mBinding");
                                throw null;
                            }
                            this.f40165a = 3;
                            if (C12079G.m16145e(abstractC22656tb4, this) != enumC18475a) {
                                PlaylistFragment.C10894a c10894a17 = PlaylistFragment.f40088g0;
                                playlistPageController = playlistFragment.f40112g;
                                if (playlistPageController != null) {
                                    C19981l.m26531m("playlistPageController");
                                    throw null;
                                }
                                this.f40166b = null;
                                this.f40165a = 4;
                                c4111l = new C4111l(1, C12957W.m16698c(this));
                                c4111l.m6245s();
                                c12157s = new C12157s(playlistPageController, c4111l);
                                c4111l.m6247u(new C12155r(playlistPageController, c12157s));
                                if (playlistPageController.isBuildingModelsInProgress()) {
                                    playlistPageController.addModelBuildListener(c12157s);
                                } else if (c4111l.isActive()) {
                                    c4111l.resumeWith(Unit.f64582a);
                                }
                                objM6244r2 = c4111l.m6244r();
                                if (objM6244r2 != enumC18475a) {
                                    objM6244r2 = Unit.f64582a;
                                }
                            }
                        }
                    }
                }
            }
            return enumC18475a;
        }
        C4054H.m6145d(interfaceC4052G, new CancellationException("recyclerView adapter is null. This should never happen!"));
        return Unit.f64582a;
    }
}

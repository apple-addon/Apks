package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.C12079G;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1", m24904f = "AlbumFragment.kt", m24905l = {1122, 1131}, m24906m = "invokeSuspend")
public final class C11011p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40419a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f40420b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AlbumFragment f40421c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f40422d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$1", m24904f = "AlbumFragment.kt", m24905l = {1123}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40423a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlbumFragment f40424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumFragment albumFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40424b = albumFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f40424b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Boolean bool;
            MutableLiveData<Boolean> mutableLiveData;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40423a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AlbumFragment albumFragment = this.f40424b;
                ActivityC9033t activity = albumFragment.getActivity();
                bool = null;
                PlayerActivity playerActivity = activity instanceof PlayerActivity ? (PlayerActivity) activity : null;
                if (playerActivity != null && (mutableLiveData = playerActivity.f42434Y0) != null) {
                    ActivityC9033t activity2 = albumFragment.getActivity();
                    this.f40423a = 1;
                    obj = C12079G.m16147g(mutableLiveData, activity2, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
                int i11 = AlbumFragment.f39787a0;
                return new Integer(Log.i("AlbumFragment", "scrollToHighlightedTrack(): ... Player bottom sheet now initialized. Playing showing: " + bool + " ..."));
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            bool = (Boolean) obj;
            int i12 = AlbumFragment.f39787a0;
            return new Integer(Log.i("AlbumFragment", "scrollToHighlightedTrack(): ... Player bottom sheet now initialized. Playing showing: " + bool + " ..."));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$2", m24904f = "AlbumFragment.kt", m24905l = {1133}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40425a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f40426b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AlbumFragment f40427c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ View f40428a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f40429b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AlbumFragment f40430c;

            public a(View view, int i10, AlbumFragment albumFragment) {
                this.f40428a = view;
                this.f40429b = i10;
                this.f40430c = albumFragment;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i10 = AlbumFragment.f39787a0;
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40430c.f39804f;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                RecyclerView.AbstractC9413n layoutManager = exclusiveViewPoolEpoxyRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.mo13384H0(this.f40429b);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, AlbumFragment albumFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f40426b = j10;
            this.f40427c = albumFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f40426b, this.f40427c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0044  */
        /* JADX WARN: Code duplicated, block: B:22:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x004e  */
        /* JADX WARN: Code duplicated, block: B:26:0x0054  */
        /* JADX WARN: Code duplicated, block: B:28:0x005a  */
        /* JADX WARN: Code duplicated, block: B:30:0x005e  */
        /* JADX WARN: Code duplicated, block: B:32:0x0062  */
        /* JADX WARN: Code duplicated, block: B:34:0x006c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0070  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Integer num;
            int iIntValue;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3;
            RecyclerView.AbstractC9413n layoutManager;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40425a;
            AlbumFragment albumFragment = this.f40427c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                int i11 = AlbumFragment.f39787a0;
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView4 = albumFragment.f39804f;
                if (exclusiveViewPoolEpoxyRecyclerView4 == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                RecyclerView.AbstractC9405f adapter = exclusiveViewPoolEpoxyRecyclerView4.getAdapter();
                if (adapter != null) {
                    this.f40425a = 1;
                    obj = C12079G.m16143c(adapter, this.f40426b, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                    int i12 = AlbumFragment.f39787a0;
                    exclusiveViewPoolEpoxyRecyclerView = albumFragment.f39804f;
                    if (exclusiveViewPoolEpoxyRecyclerView != null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    if (exclusiveViewPoolEpoxyRecyclerView.isShown()) {
                        exclusiveViewPoolEpoxyRecyclerView2 = albumFragment.f39804f;
                        if (exclusiveViewPoolEpoxyRecyclerView2 != null) {
                            return ViewTreeObserverOnPreDrawListenerC24898t.m31047a(exclusiveViewPoolEpoxyRecyclerView2, new a(exclusiveViewPoolEpoxyRecyclerView2, iIntValue, albumFragment));
                        }
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    exclusiveViewPoolEpoxyRecyclerView3 = albumFragment.f39804f;
                    if (exclusiveViewPoolEpoxyRecyclerView3 != null) {
                        C19981l.m26531m("recyclerView");
                        throw null;
                    }
                    layoutManager = exclusiveViewPoolEpoxyRecyclerView3.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.mo13384H0(iIntValue);
                        return Unit.f64582a;
                    }
                }
                return null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
                int i13 = AlbumFragment.f39787a0;
                exclusiveViewPoolEpoxyRecyclerView = albumFragment.f39804f;
                if (exclusiveViewPoolEpoxyRecyclerView != null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                if (exclusiveViewPoolEpoxyRecyclerView.isShown()) {
                    exclusiveViewPoolEpoxyRecyclerView2 = albumFragment.f39804f;
                    if (exclusiveViewPoolEpoxyRecyclerView2 != null) {
                        return ViewTreeObserverOnPreDrawListenerC24898t.m31047a(exclusiveViewPoolEpoxyRecyclerView2, new a(exclusiveViewPoolEpoxyRecyclerView2, iIntValue, albumFragment));
                    }
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                exclusiveViewPoolEpoxyRecyclerView3 = albumFragment.f39804f;
                if (exclusiveViewPoolEpoxyRecyclerView3 != null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                layoutManager = exclusiveViewPoolEpoxyRecyclerView3.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.mo13384H0(iIntValue);
                    return Unit.f64582a;
                }
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11011p(long j10, AlbumFragment albumFragment, Continuation continuation) {
        super(2, continuation);
        this.f40421c = albumFragment;
        this.f40422d = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C11011p c11011p = new C11011p(this.f40422d, this.f40421c, continuation);
        c11011p.f40420b = obj;
        return c11011p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11011p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (p292Nj.C4076S0.m6183b(10000, r8, r7) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Nj.G] */
    /* JADX WARN: Type inference failed for: r7v7, types: [Nj.G] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? r10;
        ?? r11;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r12 = this.f40419a;
        AlbumFragment albumFragment = this.f40421c;
        try {
            try {
                if (r12 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f40420b;
                    a aVar = new a(albumFragment, null);
                    this.f40420b = interfaceC4052G;
                    this.f40419a = 1;
                    obj = C4076S0.m6183b(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, aVar, this);
                    r12 = interfaceC4052G;
                    if (obj == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (r12 == 1) {
                    InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f40420b;
                    C8541r.m11034b(obj);
                    r12 = interfaceC4052G2;
                } else {
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r11 = (InterfaceC4052G) this.f40420b;
                    try {
                        C8541r.m11034b(obj);
                    } catch (C4073Q0 e10) {
                        e = e10;
                        C4054H.m6144c(r11, "scrollToHighlightedTrack(): Attempting to scroll to the position of the highlighted track did not complete within the timeout (10000 ms)", e);
                    }
                }
                return Unit.f64582a;
                ((Number) obj).intValue();
                r10 = r12;
            } catch (C4073Q0 unused) {
                int i10 = AlbumFragment.f39787a0;
                r10 = r12;
            }
            b bVar = new b(this.f40422d, albumFragment, null);
            this.f40420b = r10;
            this.f40419a = 2;
        } catch (C4073Q0 e11) {
            e = e11;
            r11 = r10;
            C4054H.m6144c(r11, "scrollToHighlightedTrack(): Attempting to scroll to the position of the highlighted track did not complete within the timeout (10000 ms)", e);
        }
    }
}

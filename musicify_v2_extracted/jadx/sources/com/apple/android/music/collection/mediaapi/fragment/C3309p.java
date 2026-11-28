package com.apple.android.music.collection.mediaapi.fragment;

import android.util.Log;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1", f = "AlbumFragment.kt", l = {1122, 1131}, m = "invokeSuspend")
public final class C3309p extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f39242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlbumFragment f39243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f39244d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$1", f = "AlbumFragment.kt", l = {1123}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AlbumFragment f39246b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumFragment albumFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39246b = albumFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39246b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Integer> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Boolean bool;
            MutableLiveData<Boolean> mutableLiveData;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39245a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                AlbumFragment albumFragment = this.f39246b;
                ActivityC2871t activity = albumFragment.getActivity();
                bool = null;
                PlayerActivity playerActivity = activity instanceof PlayerActivity ? (PlayerActivity) activity : null;
                if (playerActivity != null && (mutableLiveData = playerActivity.f41242Y0) != null) {
                    ActivityC2871t activity2 = albumFragment.getActivity();
                    this.f39245a = 1;
                    obj = com.apple.android.music.common.views.G.g(mutableLiveData, activity2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                int i11 = AlbumFragment.f38618a0;
                return new Integer(Log.i("AlbumFragment", "scrollToHighlightedTrack(): ... Player bottom sheet now initialized. Playing showing: " + bool + " ..."));
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            bool = (Boolean) obj;
            int i12 = AlbumFragment.f38618a0;
            return new Integer(Log.i("AlbumFragment", "scrollToHighlightedTrack(): ... Player bottom sheet now initialized. Playing showing: " + bool + " ..."));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$2", f = "AlbumFragment.kt", l = {1133}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f39248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AlbumFragment f39249c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View f39250a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f39251b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ AlbumFragment f39252c;

            public a(View view, int i10, AlbumFragment albumFragment) {
                this.f39250a = view;
                this.f39251b = i10;
                this.f39252c = albumFragment;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i10 = AlbumFragment.f38618a0;
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39252c.f38635f;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                RecyclerView.n layoutManager = exclusiveViewPoolEpoxyRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.H0(this.f39251b);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, AlbumFragment albumFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39248b = j10;
            this.f39249c = albumFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f39248b, this.f39249c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Object> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Integer num;
            int iIntValue;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2;
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView3;
            RecyclerView.n layoutManager;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39247a;
            AlbumFragment albumFragment = this.f39249c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                int i11 = AlbumFragment.f38618a0;
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView4 = albumFragment.f38635f;
                if (exclusiveViewPoolEpoxyRecyclerView4 == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                RecyclerView.f adapter = exclusiveViewPoolEpoxyRecyclerView4.getAdapter();
                if (adapter != null) {
                    this.f39247a = 1;
                    obj = com.apple.android.music.common.views.G.c(adapter, this.f39248b, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                    int i12 = AlbumFragment.f38618a0;
                    exclusiveViewPoolEpoxyRecyclerView = albumFragment.f38635f;
                    if (exclusiveViewPoolEpoxyRecyclerView != null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    if (exclusiveViewPoolEpoxyRecyclerView.isShown()) {
                        exclusiveViewPoolEpoxyRecyclerView2 = albumFragment.f38635f;
                        if (exclusiveViewPoolEpoxyRecyclerView2 != null) {
                            return ViewTreeObserverOnPreDrawListenerC6775t.a(exclusiveViewPoolEpoxyRecyclerView2, new a(exclusiveViewPoolEpoxyRecyclerView2, iIntValue, albumFragment));
                        }
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    exclusiveViewPoolEpoxyRecyclerView3 = albumFragment.f38635f;
                    if (exclusiveViewPoolEpoxyRecyclerView3 != null) {
                        kotlin.jvm.internal.l.m("recyclerView");
                        throw null;
                    }
                    layoutManager = exclusiveViewPoolEpoxyRecyclerView3.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.H0(iIntValue);
                        return Unit.f62964a;
                    }
                }
                return null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
                int i13 = AlbumFragment.f38618a0;
                exclusiveViewPoolEpoxyRecyclerView = albumFragment.f38635f;
                if (exclusiveViewPoolEpoxyRecyclerView != null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                if (exclusiveViewPoolEpoxyRecyclerView.isShown()) {
                    exclusiveViewPoolEpoxyRecyclerView2 = albumFragment.f38635f;
                    if (exclusiveViewPoolEpoxyRecyclerView2 != null) {
                        return ViewTreeObserverOnPreDrawListenerC6775t.a(exclusiveViewPoolEpoxyRecyclerView2, new a(exclusiveViewPoolEpoxyRecyclerView2, iIntValue, albumFragment));
                    }
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                exclusiveViewPoolEpoxyRecyclerView3 = albumFragment.f38635f;
                if (exclusiveViewPoolEpoxyRecyclerView3 != null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                layoutManager = exclusiveViewPoolEpoxyRecyclerView3.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.H0(iIntValue);
                    return Unit.f62964a;
                }
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3309p(long j10, AlbumFragment albumFragment, Continuation continuation) {
        super(2, continuation);
        this.f39243c = albumFragment;
        this.f39244d = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3309p c3309p = new C3309p(this.f39244d, this.f39243c, continuation);
        c3309p.f39242b = obj;
        return c3309p;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3309p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (Nj.S0.b(10000, r8, r7) == r0) goto L25;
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
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f39241a
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = r7.f39243c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r7 = r7.f39242b
            Nj.G r7 = (Nj.G) r7
            p020ai.r.b(r8)     // Catch: Nj.Q0 -> L17
            goto L66
        L17:
            r8 = move-exception
            goto L61
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L21:
            java.lang.Object r1 = r7.f39242b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r8)     // Catch: Nj.Q0 -> L49
            goto L43
        L29:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f39242b
            r1 = r8
            Nj.G r1 = (Nj.G) r1
            com.apple.android.music.collection.mediaapi.fragment.p$a r8 = new com.apple.android.music.collection.mediaapi.fragment.p$a     // Catch: Nj.Q0 -> L49
            r8.<init>(r2, r3)     // Catch: Nj.Q0 -> L49
            r7.f39242b = r1     // Catch: Nj.Q0 -> L49
            r7.f39241a = r5     // Catch: Nj.Q0 -> L49
            r5 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r8 = Nj.S0.b(r5, r8, r7)     // Catch: Nj.Q0 -> L49
            if (r8 != r0) goto L43
            goto L5e
        L43:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: Nj.Q0 -> L49
            r8.intValue()     // Catch: Nj.Q0 -> L49
            goto L4b
        L49:
            int r8 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
        L4b:
            com.apple.android.music.collection.mediaapi.fragment.p$b r8 = new com.apple.android.music.collection.mediaapi.fragment.p$b     // Catch: Nj.Q0 -> L5f
            long r5 = r7.f39244d     // Catch: Nj.Q0 -> L5f
            r8.<init>(r5, r2, r3)     // Catch: Nj.Q0 -> L5f
            r7.f39242b = r1     // Catch: Nj.Q0 -> L5f
            r7.f39241a = r4     // Catch: Nj.Q0 -> L5f
            r2 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r7 = Nj.S0.b(r2, r8, r7)     // Catch: Nj.Q0 -> L5f
            if (r7 != r0) goto L66
        L5e:
            return r0
        L5f:
            r8 = move-exception
            r7 = r1
        L61:
            java.lang.String r0 = "scrollToHighlightedTrack(): Attempting to scroll to the position of the highlighted track did not complete within the timeout (10000 ms)"
            Nj.H.c(r7, r0, r8)
        L66:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.C3309p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

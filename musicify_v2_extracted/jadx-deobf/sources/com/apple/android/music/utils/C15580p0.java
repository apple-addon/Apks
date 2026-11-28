package com.apple.android.music.utils;

import ai.C8541r;
import ai.InterfaceC8534k;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.fragment.C13758S;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import p292Nj.C4054H;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: com.apple.android.music.utils.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1", m24904f = "LyricsCoroutines.kt", m24905l = {C13449BR.radioLikeState}, m24906m = "invokeSuspend")
public final class C15580p0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52754a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52755b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ActivityC9033t f52756c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC9131C f52757d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f52758e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f52759f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RecyclerView f52760g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C13758S f52761h;

    /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1$1", m24904f = "LyricsCoroutines.kt", m24905l = {356, 367, C13449BR.showBottomMargin}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f52762a;

        /* JADX INFO: renamed from: b */
        public C13758S f52763b;

        /* JADX INFO: renamed from: c */
        public int f52764c;

        /* JADX INFO: renamed from: d */
        public int f52765d;

        /* JADX INFO: renamed from: e */
        public int f52766e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC9033t f52767f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC9131C f52768g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f52769h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f52770j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f52771k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C13758S f52772l;

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26195a extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC9033t f52773a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26195a(ActivityC9033t activityC9033t) {
                super(0);
                this.f52773a = activityC9033t;
            }

            @Override // p803oi.InterfaceC21222a
            public final C9165e0.c invoke() {
                return this.f52773a.getDefaultViewModelProviderFactory();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC9033t f52774a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ActivityC9033t activityC9033t) {
                super(0);
                this.f52774a = activityC9033t;
            }

            @Override // p803oi.InterfaceC21222a
            public final C9167f0 invoke() {
                return this.f52774a.getViewModelStore();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC9033t f52775a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ActivityC9033t activityC9033t) {
                super(0);
                this.f52775a = activityC9033t;
            }

            @Override // p803oi.InterfaceC21222a
            public final AbstractC23015a invoke() {
                return this.f52775a.getDefaultViewModelCreationExtras();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f52776a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21233l f52777b;

            public d(RecyclerView recyclerView, int i10, InterfaceC21233l interfaceC21233l) {
                this.f52776a = i10;
                this.f52777b = interfaceC21233l;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f52777b.invoke(Integer.valueOf(this.f52776a));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityC9033t activityC9033t, InterfaceC9131C interfaceC9131C, String str, int i10, RecyclerView recyclerView, C13758S c13758s, Continuation continuation) {
            super(2, continuation);
            this.f52767f = activityC9033t;
            this.f52768g = interfaceC9131C;
            this.f52769h = str;
            this.f52770j = i10;
            this.f52771k = recyclerView;
            this.f52772l = c13758s;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f52767f, this.f52768g, this.f52769h, this.f52770j, this.f52771k, this.f52772l, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x005d  */
        /* JADX WARN: Code duplicated, block: B:17:0x0077  */
        /* JADX WARN: Code duplicated, block: B:20:0x0084  */
        /* JADX WARN: Code duplicated, block: B:23:0x0094  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:28:0x00af  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00ed, code lost:
        
            if (p292Nj.C4075S.m6178b(500, r10) == r0) goto L37;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ed -> B:38:0x00f0). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC8534k c9163d0;
            int i10;
            RecyclerView recyclerView;
            C13758S c13758s;
            int i11;
            int i12;
            SongInfo.SongInfoPtr songInfoPtr;
            Long l;
            Integer lyricLineIndex;
            int iIntValue;
            RecyclerView recyclerView2;
            RecyclerView.AbstractC9405f adapter;
            C13758S c13758s2;
            Object objM16143c;
            SongInfo.SongInfoNative songInfoNative;
            Object objM16147g;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i13 = this.f52766e;
            if (i13 == 0) {
                C8541r.m11034b(obj);
                ActivityC9033t activityC9033t = this.f52767f;
                c9163d0 = new C9163d0(C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class), new b(activityC9033t), new C26195a(activityC9033t), new c(activityC9033t));
                i10 = 3;
                if (i10 >= 0) {
                    AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> lyricsResult = ((PlayerLyricsViewModel) c9163d0.getValue()).getLyricsResult();
                    this.f52762a = c9163d0;
                    this.f52764c = i10;
                    this.f52766e = 1;
                    objM16147g = C12079G.m16147g(lyricsResult, this.f52768g, this);
                    if (objM16147g != enumC18475a) {
                        i12 = i10;
                        obj = objM16147g;
                        songInfoPtr = (SongInfo.SongInfoPtr) ((Pair) obj).getFirst();
                        if (songInfoPtr != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        if (this.f52769h.equals(String.valueOf(l))) {
                            lyricLineIndex = ((PlayerLyricsViewModel) c9163d0.getValue()).getLyricLineIndex(this.f52770j);
                            if (lyricLineIndex != null) {
                                iIntValue = lyricLineIndex.intValue();
                                recyclerView2 = this.f52771k;
                                adapter = recyclerView2.getAdapter();
                                if (adapter != null) {
                                    this.f52762a = recyclerView2;
                                    c13758s2 = this.f52772l;
                                    this.f52763b = c13758s2;
                                    this.f52764c = i12;
                                    this.f52765d = iIntValue;
                                    this.f52766e = 2;
                                    objM16143c = C12079G.m16143c(adapter, iIntValue, this);
                                    if (objM16143c != enumC18475a) {
                                        i11 = iIntValue;
                                        c13758s = c13758s2;
                                        obj = objM16143c;
                                        recyclerView = recyclerView2;
                                    }
                                }
                            }
                        } else {
                            this.f52762a = c9163d0;
                            this.f52764c = i12;
                            this.f52766e = 3;
                        }
                    }
                    return enumC18475a;
                }
                return Unit.f64582a;
            }
            if (i13 == 1) {
                i12 = this.f52764c;
                c9163d0 = (InterfaceC8534k) this.f52762a;
                C8541r.m11034b(obj);
                songInfoPtr = (SongInfo.SongInfoPtr) ((Pair) obj).getFirst();
                if (songInfoPtr != null) {
                    l = null;
                } else {
                    l = null;
                }
                if (this.f52769h.equals(String.valueOf(l))) {
                    lyricLineIndex = ((PlayerLyricsViewModel) c9163d0.getValue()).getLyricLineIndex(this.f52770j);
                    if (lyricLineIndex != null) {
                        iIntValue = lyricLineIndex.intValue();
                        recyclerView2 = this.f52771k;
                        adapter = recyclerView2.getAdapter();
                        if (adapter != null) {
                            this.f52762a = recyclerView2;
                            c13758s2 = this.f52772l;
                            this.f52763b = c13758s2;
                            this.f52764c = i12;
                            this.f52765d = iIntValue;
                            this.f52766e = 2;
                            objM16143c = C12079G.m16143c(adapter, iIntValue, this);
                            if (objM16143c != enumC18475a) {
                                i11 = iIntValue;
                                c13758s = c13758s2;
                                obj = objM16143c;
                                recyclerView = recyclerView2;
                            }
                        }
                    }
                    return Unit.f64582a;
                }
                this.f52762a = c9163d0;
                this.f52764c = i12;
                this.f52766e = 3;
                return enumC18475a;
            }
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = this.f52764c;
                c9163d0 = (InterfaceC8534k) this.f52762a;
                C8541r.m11034b(obj);
                i10 = i12 - 1;
                if (i10 >= 0) {
                    AbstractC9138H<Pair<SongInfo.SongInfoPtr, Exception>> lyricsResult2 = ((PlayerLyricsViewModel) c9163d0.getValue()).getLyricsResult();
                    this.f52762a = c9163d0;
                    this.f52764c = i10;
                    this.f52766e = 1;
                    objM16147g = C12079G.m16147g(lyricsResult2, this.f52768g, this);
                    if (objM16147g != enumC18475a) {
                        i12 = i10;
                        obj = objM16147g;
                        songInfoPtr = (SongInfo.SongInfoPtr) ((Pair) obj).getFirst();
                        if (songInfoPtr != null || (songInfoNative = songInfoPtr.get()) == null) {
                            l = null;
                        } else {
                            l = new Long(songInfoNative.getAdamId());
                        }
                        if (this.f52769h.equals(String.valueOf(l))) {
                            lyricLineIndex = ((PlayerLyricsViewModel) c9163d0.getValue()).getLyricLineIndex(this.f52770j);
                            if (lyricLineIndex != null) {
                                iIntValue = lyricLineIndex.intValue();
                                recyclerView2 = this.f52771k;
                                adapter = recyclerView2.getAdapter();
                                if (adapter != null) {
                                    this.f52762a = recyclerView2;
                                    c13758s2 = this.f52772l;
                                    this.f52763b = c13758s2;
                                    this.f52764c = i12;
                                    this.f52765d = iIntValue;
                                    this.f52766e = 2;
                                    objM16143c = C12079G.m16143c(adapter, iIntValue, this);
                                    if (objM16143c != enumC18475a) {
                                        i11 = iIntValue;
                                        c13758s = c13758s2;
                                        obj = objM16143c;
                                        recyclerView = recyclerView2;
                                    }
                                }
                            }
                        } else {
                            this.f52762a = c9163d0;
                            this.f52764c = i12;
                            this.f52766e = 3;
                        }
                    }
                    return enumC18475a;
                }
                return Unit.f64582a;
            }
            i11 = this.f52765d;
            c13758s = this.f52763b;
            recyclerView = (RecyclerView) this.f52762a;
            C8541r.m11034b(obj);
            ((Number) obj).intValue();
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(recyclerView, new d(recyclerView, i11, c13758s));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15580p0(ActivityC9033t activityC9033t, InterfaceC9131C interfaceC9131C, String str, int i10, RecyclerView recyclerView, C13758S c13758s, Continuation continuation) {
        super(2, continuation);
        this.f52756c = activityC9033t;
        this.f52757d = interfaceC9131C;
        this.f52758e = str;
        this.f52759f = i10;
        this.f52760g = recyclerView;
        this.f52761h = c13758s;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C15580p0 c15580p0 = new C15580p0(this.f52756c, this.f52757d, this.f52758e, this.f52759f, this.f52760g, this.f52761h, continuation);
        c15580p0.f52755b = obj;
        return c15580p0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15580p0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C4073Q0 c4073q0;
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52754a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f52755b;
            try {
                a aVar = new a(this.f52756c, this.f52757d, this.f52758e, this.f52759f, this.f52760g, this.f52761h, null);
                this.f52755b = interfaceC4052G2;
                this.f52754a = 1;
                if (C4076S0.m6183b(30000L, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } catch (C4073Q0 e10) {
                c4073q0 = e10;
                interfaceC4052G = interfaceC4052G2;
                C4054H.m6144c(interfaceC4052G, "scrollLyricsTo(): Attempting to scroll to the position of the shared lyric line did not complete within the timeout (30000 ms)", c4073q0);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f52755b;
            try {
                C8541r.m11034b(obj);
            } catch (C4073Q0 e11) {
                c4073q0 = e11;
                C4054H.m6144c(interfaceC4052G, "scrollLyricsTo(): Attempting to scroll to the position of the shared lyric line did not complete within the timeout (30000 ms)", c4073q0);
            }
        }
        return Unit.f64582a;
    }
}

package com.apple.android.music.utils;

import androidx.fragment.app.ActivityC2871t;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1", f = "LyricsCoroutines.kt", l = {BR.radioLikeState}, m = "invokeSuspend")
public final class C4168p0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f51373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f51374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f51375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f51376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f51377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f51378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.S f51379h;

    /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1$1", f = "LyricsCoroutines.kt", l = {356, 367, BR.showBottomMargin}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f51380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.player.fragment.S f51381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f51382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ActivityC2871t f51385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f51386g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f51387h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f51388j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f51389k;
        public final /* synthetic */ com.apple.android.music.player.fragment.S l;

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0617a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ActivityC2871t f51390a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0617a(ActivityC2871t activityC2871t) {
                super(0);
                this.f51390a = activityC2871t;
            }

            @Override // p308oi.a
            public final androidx.lifecycle.e0.c invoke() {
                return this.f51390a.getDefaultViewModelProviderFactory();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ActivityC2871t f51391a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ActivityC2871t activityC2871t) {
                super(0);
                this.f51391a = activityC2871t;
            }

            @Override // p308oi.a
            public final androidx.lifecycle.f0 invoke() {
                return this.f51391a.getViewModelStore();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ActivityC2871t f51392a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ActivityC2871t activityC2871t) {
                super(0);
                this.f51392a = activityC2871t;
            }

            @Override // p308oi.a
            public final p374s3.a invoke() {
                return this.f51392a.getDefaultViewModelCreationExtras();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f51393a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.l f51394b;

            public d(RecyclerView recyclerView, int i10, p308oi.l lVar) {
                this.f51393a = i10;
                this.f51394b = lVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f51394b.invoke(Integer.valueOf(this.f51393a));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityC2871t activityC2871t, androidx.lifecycle.C c10, String str, int i10, RecyclerView recyclerView, com.apple.android.music.player.fragment.S s10, Continuation continuation) {
            super(2, continuation);
            this.f51385f = activityC2871t;
            this.f51386g = c10;
            this.f51387h = str;
            this.f51388j = i10;
            this.f51389k = recyclerView;
            this.l = s10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f51385f, this.f51386g, this.f51387h, this.f51388j, this.f51389k, this.l, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        
            if (Nj.S.b(500, r10) == r0) goto L37;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ed -> B:38:0x00f0). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.C4168p0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4168p0(ActivityC2871t activityC2871t, androidx.lifecycle.C c10, String str, int i10, RecyclerView recyclerView, com.apple.android.music.player.fragment.S s10, Continuation continuation) {
        super(2, continuation);
        this.f51374c = activityC2871t;
        this.f51375d = c10;
        this.f51376e = str;
        this.f51377f = i10;
        this.f51378g = recyclerView;
        this.f51379h = s10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4168p0 c4168p0 = new C4168p0(this.f51374c, this.f51375d, this.f51376e, this.f51377f, this.f51378g, this.f51379h, continuation);
        c4168p0.f51373b = obj;
        return c4168p0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4168p0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.Q0 q2;
        Nj.G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51372a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f51373b;
            try {
                a aVar2 = new a(this.f51374c, this.f51375d, this.f51376e, this.f51377f, this.f51378g, this.f51379h, null);
                this.f51373b = g11;
                this.f51372a = 1;
                if (Nj.S0.b(30000L, aVar2, this) == aVar) {
                    return aVar;
                }
            } catch (Nj.Q0 e10) {
                q2 = e10;
                g10 = g11;
                Nj.H.c(g10, "scrollLyricsTo(): Attempting to scroll to the position of the shared lyric line did not complete within the timeout (30000 ms)", q2);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f51373b;
            try {
                p020ai.r.b(obj);
            } catch (Nj.Q0 e11) {
                q2 = e11;
                Nj.H.c(g10, "scrollLyricsTo(): Attempting to scroll to the position of the shared lyric line did not complete within the timeout (30000 ms)", q2);
            }
        }
        return Unit.f62964a;
    }
}

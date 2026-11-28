package p446w0;

import D1.v;
import I.C1231c;
import I.C1255o;
import Nj.C1699g;
import Nj.G;
import O.C1760l;
import O1.n;
import S1.U;
import V0.C2558y;
import W.K;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p089e.C4946b;
import p089e.m;
import p089e.t;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p466x0.C6753w;
import p466x0.C6754x;
import p468x2.C6777v;
import p468x2.T;
import p468x2.W;

/* JADX INFO: renamed from: w0.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC6473p2 extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.a<Unit> f79589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O2 f79590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f79591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f79592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C6466o2 f79593h;

    /* JADX INFO: renamed from: w0.p2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: renamed from: w0.p2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final G f79594d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C1231c<Float, C1255o> f79595e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C1760l f79596f;

        /* JADX INFO: renamed from: w0.p2$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", f = "ModalBottomSheet.android.kt", l = {638}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f79597a;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f79597a;
                if (i10 == 0) {
                    r.b(obj);
                    C1231c<Float, C1255o> c1231c = b.this.f79595e;
                    Float f10 = new Float(0.0f);
                    this.f79597a = 1;
                    if (C1231c.c(c1231c, f10, null, null, this, 14) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: w0.p2$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackProgressed$1", f = "ModalBottomSheet.android.kt", l = {627}, m = "invokeSuspend")
        public static final class C0859b extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f79599a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C4946b f79601c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0859b(C4946b c4946b, Continuation<? super C0859b> continuation) {
                super(2, continuation);
                this.f79601c = c4946b;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new C0859b(this.f79601c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0859b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f79599a;
                if (i10 == 0) {
                    r.b(obj);
                    C1231c<Float, C1255o> c1231c = b.this.f79595e;
                    Float f10 = new Float(C6753w.f82722a.a(this.f79601c.f56990c));
                    this.f79599a = 1;
                    if (c1231c.e(f10, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: w0.p2$b$c */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackStarted$1", f = "ModalBottomSheet.android.kt", l = {620}, m = "invokeSuspend")
        public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f79602a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C4946b f79604c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C4946b c4946b, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f79604c = c4946b;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new c(this.f79604c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f79602a;
                if (i10 == 0) {
                    r.b(obj);
                    C1231c<Float, C1255o> c1231c = b.this.f79595e;
                    Float f10 = new Float(C6753w.f82722a.a(this.f79604c.f56990c));
                    this.f79602a = 1;
                    if (c1231c.e(f10, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public b(boolean z10, G g10, C1231c c1231c, C1760l c1760l) {
            super(z10);
            this.f79594d = g10;
            this.f79595e = c1231c;
            this.f79596f = c1760l;
        }

        @Override // p089e.t
        public final void a() {
            C1699g.c(this.f79594d, null, null, new a(null), 3);
        }

        @Override // p089e.t
        public final void b() {
            this.f79596f.invoke();
        }

        @Override // p089e.t
        public final void c(C4946b c4946b) {
            C1699g.c(this.f79594d, null, null, new C0859b(c4946b, null), 3);
        }

        @Override // p089e.t
        public final void d(C4946b c4946b) {
            C1699g.c(this.f79594d, null, null, new c(c4946b, null), 3);
        }
    }

    /* JADX INFO: renamed from: w0.p2$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79605a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f79605a = iArr;
        }
    }

    public DialogC6473p2() {
        throw null;
    }

    public DialogC6473p2(p308oi.a aVar, O2 o10, long j10, View view, n nVar, O1.c cVar, UUID uuid, C1231c c1231c, G g10) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.f79589d = aVar;
        this.f79590e = o10;
        this.f79591f = j10;
        this.f79592g = view;
        float f10 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        T.a(window, false);
        C6466o2 c6466o2 = new C6466o2(getContext(), window);
        c6466o2.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c6466o2.setClipChildren(false);
        c6466o2.setElevation(cVar.A1(f10));
        c6466o2.setOutlineProvider(new a());
        this.f79593h = c6466o2;
        setContentView(c6466o2);
        Jc.a.e(c6466o2, Jc.a.b(view));
        v.k(c6466o2, v.d(view));
        K.h(c6466o2, K.d(view));
        c(this.f79589d, this.f79590e, this.f79591f, nVar);
        C6777v c6777v = new C6777v(window.getDecorView());
        W.a cVar2 = Build.VERSION.SDK_INT >= 35 ? new W.c(window, c6777v) : new W.a(window, c6777v);
        this.f79590e.getClass();
        long j11 = this.f79591f;
        long j12 = C2558y.f23310h;
        boolean z10 = !C2558y.c(j11, j12) && ((double) F3.m.D(j11)) <= 0.5d;
        Window window2 = cVar2.f82837c;
        WindowInsetsController windowInsetsController = cVar2.f82835a;
        if (z10) {
            if (window2 != null) {
                cVar2.d(C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            if (window2 != null) {
                cVar2.e(C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
        this.f79590e.getClass();
        long j13 = this.f79591f;
        boolean z11 = !C2558y.c(j13, j12) && ((double) F3.m.D(j13)) <= 0.5d;
        Window window3 = cVar2.f82837c;
        if (z11) {
            if (window3 != null) {
                cVar2.d(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            if (window3 != null) {
                cVar2.e(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
        this.f57035c.a(this, new b(this.f79590e.f78446b, g10, c1231c, new C1760l(this, 9)));
    }

    public final void c(p308oi.a<Unit> aVar, O2 o10, long j10, n nVar) {
        this.f79589d = aVar;
        this.f79590e = o10;
        this.f79591f = j10;
        U u9 = o10.f78445a;
        ViewGroup.LayoutParams layoutParams = this.f79592g.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i10 = 0;
        boolean z10 = (layoutParams2 == null || (layoutParams2.flags & C.ROLE_FLAG_EASY_TO_READ) == 0) ? false : true;
        int i11 = C6754x.f82727a[u9.ordinal()];
        if (i11 == 1) {
            z10 = false;
        } else if (i11 == 2) {
            z10 = true;
        } else if (i11 != 3) {
            throw new p020ai.n();
        }
        Window window = getWindow();
        l.d(window);
        window.setFlags(z10 ? 8192 : -8193, C.ROLE_FLAG_EASY_TO_READ);
        int i12 = c.f79605a[nVar.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new p020ai.n();
            }
            i10 = 1;
        }
        this.f79593h.setLayoutDirection(i10);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(48);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f79589d.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}

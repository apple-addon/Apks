package p920w0;

import ai.C8537n;
import ai.C8541r;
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
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p112F3.C1255m;
import p170I.C2098c;
import p170I.C2134o;
import p204Jc.C2859a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4227l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p379S1.EnumC5696U;
import p438V0.C7017y;
import p457W.C7296K;
import p609e.AbstractC18209t;
import p609e.C18191b;
import p609e.DialogC18202m;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p941x0.C24843w;
import p941x0.C24845x;
import p943x2.C24875T;
import p943x2.C24878W;
import p943x2.C24900v;

/* JADX INFO: renamed from: w0.p2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC24168p2 extends DialogC18202m {

    /* JADX INFO: renamed from: d */
    public InterfaceC21222a<Unit> f81400d;

    /* JADX INFO: renamed from: e */
    public C23965O2 f81401e;

    /* JADX INFO: renamed from: f */
    public long f81402f;

    /* JADX INFO: renamed from: g */
    public final View f81403g;

    /* JADX INFO: renamed from: h */
    public final C24160o2 f81404h;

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
    public static final class b extends AbstractC18209t {

        /* JADX INFO: renamed from: d */
        public final InterfaceC4052G f81405d;

        /* JADX INFO: renamed from: e */
        public final C2098c<Float, C2134o> f81406e;

        /* JADX INFO: renamed from: f */
        public final C4227l f81407f;

        /* JADX INFO: renamed from: w0.p2$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", m24904f = "ModalBottomSheet.android.kt", m24905l = {638}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f81408a;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f81408a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C2098c<Float, C2134o> c2098c = b.this.f81406e;
                    Float f10 = new Float(0.0f);
                    this.f81408a = 1;
                    if (C2098c.m3480c(c2098c, f10, null, null, this, 14) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: w0.p2$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackProgressed$1", m24904f = "ModalBottomSheet.android.kt", m24905l = {627}, m24906m = "invokeSuspend")
        public static final class C26277b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f81410a;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C18191b f81412c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26277b(C18191b c18191b, Continuation<? super C26277b> continuation) {
                super(2, continuation);
                this.f81412c = c18191b;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new C26277b(this.f81412c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26277b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f81410a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C2098c<Float, C2134o> c2098c = b.this.f81406e;
                    Float f10 = new Float(C24843w.f84570a.mo3390a(this.f81412c.f58502c));
                    this.f81410a = 1;
                    if (c2098c.m3482e(f10, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: w0.p2$b$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackStarted$1", m24904f = "ModalBottomSheet.android.kt", m24905l = {620}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f81413a;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C18191b f81415c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C18191b c18191b, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f81415c = c18191b;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return b.this.new c(this.f81415c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f81413a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C2098c<Float, C2134o> c2098c = b.this.f81406e;
                    Float f10 = new Float(C24843w.f84570a.mo3390a(this.f81415c.f58502c));
                    this.f81413a = 1;
                    if (c2098c.m3482e(f10, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        public b(boolean z10, InterfaceC4052G interfaceC4052G, C2098c c2098c, C4227l c4227l) {
            super(z10);
            this.f81405d = interfaceC4052G;
            this.f81406e = c2098c;
            this.f81407f = c4227l;
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: a */
        public final void mo24226a() {
            C4101g.m6221c(this.f81405d, null, null, new a(null), 3);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            this.f81407f.invoke();
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: c */
        public final void mo24227c(C18191b c18191b) {
            C4101g.m6221c(this.f81405d, null, null, new C26277b(c18191b, null), 3);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: d */
        public final void mo24228d(C18191b c18191b) {
            C4101g.m6221c(this.f81405d, null, null, new c(c18191b, null), 3);
        }
    }

    /* JADX INFO: renamed from: w0.p2$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f81416a;

        static {
            int[] iArr = new int[EnumC4300n.values().length];
            try {
                iArr[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f81416a = iArr;
        }
    }

    public DialogC24168p2() {
        throw null;
    }

    public DialogC24168p2(InterfaceC21222a interfaceC21222a, C23965O2 c23965o2, long j10, View view, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c, UUID uuid, C2098c c2098c, InterfaceC4052G interfaceC4052G) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.f81400d = interfaceC21222a;
        this.f81401e = c23965o2;
        this.f81402f = j10;
        this.f81403g = view;
        float f10 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        C24875T.m30975a(window, false);
        C24160o2 c24160o2 = new C24160o2(getContext(), window);
        c24160o2.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c24160o2.setClipChildren(false);
        c24160o2.setElevation(interfaceC4289c.mo6312A1(f10));
        c24160o2.setOutlineProvider(new a());
        this.f81404h = c24160o2;
        setContentView(c24160o2);
        C2859a.m4707e(c24160o2, C2859a.m4704b(view));
        C0767v.m1399k(c24160o2, C0767v.m1393d(view));
        C7296K.m9765h(c24160o2, C7296K.m9761d(view));
        m30420c(this.f81400d, this.f81401e, this.f81402f, enumC4300n);
        C24900v c24900v = new C24900v(window.getDecorView());
        C24878W.a cVar = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v);
        this.f81401e.getClass();
        long j11 = this.f81402f;
        long j12 = C7017y.f23611h;
        boolean z10 = !C7017y.m9470c(j11, j12) && ((double) C1255m.m2179D(j11)) <= 0.5d;
        Window window2 = cVar.f84686c;
        WindowInsetsController windowInsetsController = cVar.f84684a;
        if (z10) {
            if (window2 != null) {
                cVar.m31027d(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            if (window2 != null) {
                cVar.m31028e(C16311C.ROLE_FLAG_EASY_TO_READ);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
        this.f81401e.getClass();
        long j13 = this.f81402f;
        boolean z11 = !C7017y.m9470c(j13, j12) && ((double) C1255m.m2179D(j13)) <= 0.5d;
        Window window3 = cVar.f84686c;
        if (z11) {
            if (window3 != null) {
                cVar.m31027d(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            if (window3 != null) {
                cVar.m31028e(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
        this.f58548c.m24231a(this, new b(this.f81401e.f80225b, interfaceC4052G, c2098c, new C4227l(this, 9)));
    }

    /* JADX INFO: renamed from: c */
    public final void m30420c(InterfaceC21222a<Unit> interfaceC21222a, C23965O2 c23965o2, long j10, EnumC4300n enumC4300n) {
        this.f81400d = interfaceC21222a;
        this.f81401e = c23965o2;
        this.f81402f = j10;
        EnumC5696U enumC5696U = c23965o2.f80224a;
        ViewGroup.LayoutParams layoutParams = this.f81403g.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i10 = 0;
        boolean z10 = (layoutParams2 == null || (layoutParams2.flags & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) ? false : true;
        int i11 = C24845x.f84575a[enumC5696U.ordinal()];
        if (i11 == 1) {
            z10 = false;
        } else if (i11 == 2) {
            z10 = true;
        } else if (i11 != 3) {
            throw new C8537n();
        }
        Window window = getWindow();
        C19981l.m26522d(window);
        window.setFlags(z10 ? 8192 : -8193, C16311C.ROLE_FLAG_EASY_TO_READ);
        int i12 = c.f81416a[enumC4300n.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new C8537n();
            }
            i10 = 1;
        }
        this.f81404h.setLayoutDirection(i10);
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
            this.f81400d.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}

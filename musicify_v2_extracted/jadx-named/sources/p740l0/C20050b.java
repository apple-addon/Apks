package p740l0;

import ai.C8531h;
import ai.C8541r;
import android.os.Build;
import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.C10984h0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p438V0.C6973T;
import p702j0.C19257d;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21417U0;
import p984z0.C25602m0;

/* JADX INFO: renamed from: l0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", m24904f = "LegacyPlatformTextInputServiceAdapter.android.kt", m24905l = {125}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20050b extends AbstractC18781i implements InterfaceC21237p<InterfaceC21417U0, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64758a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f64759b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20047a f64760c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20053c f64761d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20108w0 f64762e;

    /* JADX INFO: renamed from: l0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", m24904f = "LegacyPlatformTextInputServiceAdapter.android.kt", m24905l = {C13449BR.frequencyTxt}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64763a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f64764b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21417U0 f64765c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20047a f64766d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C20053c f64767e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C20108w0 f64768f;

        /* JADX INFO: renamed from: l0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", m24904f = "LegacyPlatformTextInputServiceAdapter.android.kt", m24905l = {140, 141}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26237a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f64769a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C20053c f64770b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C20102t0 f64771c;

            /* JADX INFO: renamed from: l0.b$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26238a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C20102t0 f64772a;

                public C26238a(C20102t0 c20102t0) {
                    this.f64772a = c20102t0;
                }

                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C20102t0 c20102t0 = this.f64772a;
                    if (Build.VERSION.SDK_INT >= 34) {
                        c20102t0.m26644a().startStylusHandwriting(c20102t0.f65000a);
                    }
                    return Unit.f64582a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26237a(C20053c c20053c, C20102t0 c20102t0, Continuation continuation) {
                super(2, continuation);
                this.f64770b = c20053c;
                this.f64771c = c20102t0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26237a(this.f64770b, this.f64771c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26237a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                if (p355Qj.C4881o0.m7109l((p355Qj.C4881o0) r5, r1, r4) == r0) goto L17;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f64769a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C10984h0 c10984h0 = new C10984h0(2);
                    this.f64769a = 1;
                    if (C25602m0.m31794b(c10984h0, this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
                InterfaceC4869i0<Unit> interfaceC4869i0M26581k = this.f64770b.m26581k();
                if (interfaceC4869i0M26581k == null) {
                    return Unit.f64582a;
                }
                C26238a c26238a = new C26238a(this.f64771c);
                this.f64769a = 2;
            }
        }

        /* JADX INFO: renamed from: l0.b$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class b extends C19980k implements InterfaceC21233l<C6973T, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20108w0 f64773a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C20108w0 c20108w0) {
                super(1, C19981l.a.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                this.f64773a = c20108w0;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(C6973T c6973t) {
                float[] fArr = c6973t.f23504a;
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f64773a.f65011T.getValue();
                if (interfaceC20458A != null) {
                    if (!interfaceC20458A.mo26998b()) {
                        interfaceC20458A = null;
                    }
                    if (interfaceC20458A != null) {
                        interfaceC20458A.mo27003u(fArr);
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC21417U0 interfaceC21417U0, C20047a c20047a, C20053c c20053c, C20108w0 c20108w0, Continuation continuation) {
            super(2, continuation);
            this.f64765c = interfaceC21417U0;
            this.f64766d = c20047a;
            this.f64767e = c20053c;
            this.f64768f = c20108w0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f64765c, this.f64766d, this.f64767e, this.f64768f, continuation);
            aVar.f64764b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<?> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64763a;
            C20053c c20053c = this.f64767e;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f64764b;
                    C19999B0.a aVar = C19999B0.f64623a;
                    InterfaceC21417U0 interfaceC21417U0 = this.f64765c;
                    View view = interfaceC21417U0.getView();
                    aVar.getClass();
                    C20102t0 c20102t0 = new C20102t0(view);
                    C20001C0 c20001c0 = new C20001C0(interfaceC21417U0.getView(), new b(this.f64768f), c20102t0);
                    if (C19257d.f61549a) {
                        C4101g.m6221c(interfaceC4052G, null, null, new C26237a(c20053c, c20102t0, null), 3);
                    }
                    C20047a c20047a = this.f64766d;
                    if (c20047a != null) {
                        c20047a.invoke(c20001c0);
                    }
                    c20053c.f64811c = c20001c0;
                    this.f64763a = 1;
                    if (interfaceC21417U0.mo28154a(c20001c0, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            } catch (Throwable th2) {
                c20053c.f64811c = null;
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20050b(C20047a c20047a, C20053c c20053c, C20108w0 c20108w0, Continuation continuation) {
        super(2, continuation);
        this.f64760c = c20047a;
        this.f64761d = c20053c;
        this.f64762e = c20108w0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20050b c20050b = new C20050b(this.f64760c, this.f64761d, this.f64762e, continuation);
        c20050b.f64759b = obj;
        return c20050b;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC21417U0 interfaceC21417U0, Continuation<?> continuation) {
        return ((C20050b) create(interfaceC21417U0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64758a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a((InterfaceC21417U0) this.f64759b, this.f64760c, this.f64761d, this.f64762e, null);
            this.f64758a = 1;
            if (C4054H.m6146e(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}

package p641fc;

import ai.C8541r;
import android.graphics.Bitmap;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p388Sa.C5820y;
import p438V0.C6994h;
import p438V0.InterfaceC6969O;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p498Y0.C7880e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25602m0;

/* JADX INFO: renamed from: fc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.expressions.Expression9Kt$Expression9$1$1", m24904f = "Expression9.kt", m24905l = {67}, m24906m = "invokeSuspend")
public final class C18453j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f59650a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f59651b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f59652c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7880e f59653d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<Bitmap, Unit> f59654e;

    /* JADX INFO: renamed from: fc.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.expressions.Expression9Kt$Expression9$1$1$2", m24904f = "Expression9.kt", m24905l = {71}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f59655a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7880e f59656b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<Bitmap, Unit> f59657c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7880e c7880e, InterfaceC21233l interfaceC21233l, Continuation continuation) {
            super(2, continuation);
            this.f59656b = c7880e;
            this.f59657c = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f59656b, this.f59657c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f59655a;
            InterfaceC21233l<Bitmap, Unit> interfaceC21233l = this.f59657c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7880e c7880e = this.f59656b;
                long j10 = c7880e.f26916u;
                if (((int) (j10 >> 32)) <= 0 || ((int) (j10 & 4294967295L)) <= 0) {
                    int i11 = (int) 1890.0f;
                    interfaceC21233l.invoke(Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_8888));
                } else {
                    this.f59655a = 1;
                    obj = c7880e.m10331l(this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            interfaceC21233l.invoke(C6994h.m9432a((InterfaceC6969O) obj));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18453j(boolean z10, C7880e c7880e, InterfaceC21233l interfaceC21233l, Continuation continuation) {
        super(2, continuation);
        this.f59652c = z10;
        this.f59653d = c7880e;
        this.f59654e = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C18453j c18453j = new C18453j(this.f59652c, this.f59653d, this.f59654e, continuation);
        c18453j.f59651b = obj;
        return c18453j;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C18453j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f59650a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f59651b;
            if (this.f59652c) {
                C5820y c5820y = new C5820y(3);
                this.f59651b = interfaceC4052G2;
                this.f59650a = 1;
                if (C25602m0.m31793a(getContext()).mo25628o(c5820y, this) == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC4052G = interfaceC4052G2;
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC4052G = (InterfaceC4052G) this.f59651b;
        C8541r.m11034b(obj);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new a(this.f59653d, this.f59654e, null), 2);
        return Unit.f64582a;
    }
}

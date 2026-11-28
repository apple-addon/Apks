package p705j3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p480X2.AbstractC7613p;
import p803oi.InterfaceC21237p;
import p984z0.C25554U0;

/* JADX INFO: renamed from: j3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorkerKt$runSession$4", m24904f = "SessionWorker.kt", m24905l = {C13449BR.isDarkArtwork}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19297x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61702a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61703b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25554U0 f61704c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC19283j f61705d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4901y0 f61706e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f61707f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC7613p f61708g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC19269G f61709h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C19268F f61710j;

    /* JADX INFO: renamed from: j3.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorkerKt$runSession$4$1", m24904f = "SessionWorker.kt", m24905l = {224, C13449BR.isInUberHeader}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C25554U0.d, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61711a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f61712b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC19283j f61713c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C25554U0 f61714d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19963E f61715e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C4901y0 f61716f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Context f61717g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AbstractC7613p f61718h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC19269G f61719j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C19268F f61720k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC4052G f61721l;

        /* JADX INFO: renamed from: j3.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C26228a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f61722a;

            static {
                int[] iArr = new int[C25554U0.d.values().length];
                try {
                    iArr[C25554U0.d.Idle.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[C25554U0.d.ShutDown.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f61722a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC19283j abstractC19283j, C25554U0 c25554u0, C19963E c19963e, C4901y0 c4901y0, Context context, AbstractC7613p abstractC7613p, InterfaceC19269G interfaceC19269G, C19268F c19268f, InterfaceC4052G interfaceC4052G, Continuation continuation) {
            super(2, continuation);
            this.f61713c = abstractC19283j;
            this.f61714d = c25554u0;
            this.f61715e = c19963e;
            this.f61716f = c4901y0;
            this.f61717g = context;
            this.f61718h = abstractC7613p;
            this.f61719j = interfaceC19269G;
            this.f61720k = c19268f;
            this.f61721l = interfaceC4052G;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f61713c, this.f61714d, this.f61715e, this.f61716f, this.f61717g, this.f61718h, this.f61719j, this.f61720k, this.f61721l, continuation);
            aVar.f61712b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C25554U0.d dVar, Continuation<? super Unit> continuation) {
            return ((a) create(dVar, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
        
            if (kotlin.Unit.f64582a == r0) goto L27;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61711a;
            C19963E c19963e = this.f61715e;
            C25554U0 c25554u0 = this.f61714d;
            C4901y0 c4901y0 = this.f61716f;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                this.f61719j.mo25621n(this.f61720k.f61580a);
                c19963e.f64586a = c25554u0.f87835a;
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            int i11 = C26228a.f61722a[((C25554U0.d) this.f61712b).ordinal()];
            if (i11 == 1) {
                if (c25554u0.f87835a > c19963e.f64586a || !((Boolean) c4901y0.getValue()).booleanValue()) {
                    AbstractC7613p abstractC7613p = (AbstractC7613p) this.f61718h.mo10107b();
                    this.f61711a = 1;
                    obj = this.f61713c.mo10663d(this.f61717g, abstractC7613p, this);
                    if (obj != enumC18475a) {
                    }
                    return enumC18475a;
                }
                c19963e.f64586a = c25554u0.f87835a;
            } else if (i11 == 2) {
                C4054H.m6145d(this.f61721l, null);
            }
            return Unit.f64582a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!((Boolean) c4901y0.getValue()).booleanValue() && zBooleanValue) {
                Boolean bool = Boolean.TRUE;
                this.f61711a = 2;
                c4901y0.setValue(bool);
            }
            c19963e.f64586a = c25554u0.f87835a;
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19297x(C25554U0 c25554u0, AbstractC19283j abstractC19283j, C4901y0 c4901y0, Context context, AbstractC7613p abstractC7613p, InterfaceC19269G interfaceC19269G, C19268F c19268f, Continuation continuation) {
        super(2, continuation);
        this.f61704c = c25554u0;
        this.f61705d = abstractC19283j;
        this.f61706e = c4901y0;
        this.f61707f = context;
        this.f61708g = abstractC7613p;
        this.f61709h = interfaceC19269G;
        this.f61710j = c19268f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19297x c19297x = new C19297x(this.f61704c, this.f61705d, this.f61706e, this.f61707f, this.f61708g, this.f61709h, this.f61710j, continuation);
        c19297x.f61703b = obj;
        return c19297x;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19297x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61702a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f61703b;
            C19963E c19963e = new C19963E();
            C25554U0 c25554u0 = this.f61704c;
            c19963e.f64586a = c25554u0.f87835a;
            a aVar = new a(this.f61705d, c25554u0, c19963e, this.f61706e, this.f61707f, this.f61708g, this.f61709h, this.f61710j, interfaceC4052G, null);
            this.f61702a = 1;
            if (C12947Q0.m16681k(c25554u0.f87856v, aVar, this) == enumC18475a) {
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

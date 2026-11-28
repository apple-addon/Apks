package la;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2134o;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4305s;
import p418U.C6509L;
import p663h1.InterfaceC18861a;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;

/* JADX INFO: renamed from: la.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20299x1 implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public float f65868a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f65869b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4052G f65870c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6509L f65871d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f65872e;

    /* JADX INFO: renamed from: la.x1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1", m24904f = "ArtistScrollEffects.kt", m24905l = {327}, m24906m = "onPostFling-RZ2iAVY")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f65873a;

        /* JADX INFO: renamed from: c */
        public int f65875c;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f65873a = obj;
            this.f65875c |= Integer.MIN_VALUE;
            return C20299x1.this.mo6357z(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: la.x1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPostScroll$1", m24904f = "ArtistScrollEffects.kt", m24905l = {C13449BR.negativeOptionDrawable}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f65876a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2098c<Float, C2134o> f65877b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2098c<Float, C2134o> c2098c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f65877b = c2098c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f65877b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f65876a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Float f10 = new Float(0.0f);
                C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 1500.0f, null, 5);
                this.f65876a = 1;
                if (C2098c.m3480c(this.f65877b, f10, c2126l0M3508e, null, this, 12) == enumC18475a) {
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

    /* JADX INFO: renamed from: la.x1$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPostScroll$2", m24904f = "ArtistScrollEffects.kt", m24905l = {C13449BR.offline}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f65878a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2098c<Float, C2134o> f65879b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f65880c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2098c<Float, C2134o> c2098c, float f10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f65879b = c2098c;
            this.f65880c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f65879b, this.f65880c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f65878a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Float f10 = new Float(this.f65880c);
                this.f65878a = 1;
                if (this.f65879b.m3482e(f10, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: la.x1$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1", m24904f = "ArtistScrollEffects.kt", m24905l = {319}, m24906m = "onPreFling-QWom1Mo")
    public static final class d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f65881a;

        /* JADX INFO: renamed from: c */
        public int f65883c;

        public d(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f65881a = obj;
            this.f65883c |= Integer.MIN_VALUE;
            return C20299x1.this.mo25098F1(0L, this);
        }
    }

    /* JADX INFO: renamed from: la.x1$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPreScroll$1", m24904f = "ArtistScrollEffects.kt", m24905l = {C13449BR.memoryUsageString}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f65884a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2098c<Float, C2134o> f65885b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f65886c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2098c<Float, C2134o> c2098c, float f10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f65885b = c2098c;
            this.f65886c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f65885b, this.f65886c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f65884a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Float f10 = new Float(this.f65886c);
                this.f65884a = 1;
                if (this.f65885b.m3482e(f10, this) == enumC18475a) {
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

    public C20299x1(C2098c<Float, C2134o> c2098c, InterfaceC4052G interfaceC4052G, C6509L c6509l, float f10) {
        this.f65869b = c2098c;
        this.f65870c = interfaceC4052G;
        this.f65871d = c6509l;
        this.f65872e = f10;
        this.f65868a = c2098c.m3481d().floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: F1 */
    public final Object mo25098F1(long j10, Continuation<? super C4305s> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f65883c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f65883c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d((AbstractC18775c) continuation);
            }
        } else {
            dVar = new d((AbstractC18775c) continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f65881a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = dVar2.f65883c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (this.f65868a > 0.0f) {
                this.f65868a = 0.0f;
                Float f10 = new Float(0.0f);
                C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 1500.0f, null, 5);
                dVar2.f65883c = 1;
                if (C2098c.m3480c(this.f65869b, f10, c2126l0M3508e, null, dVar2, 12) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return new C4305s(0L);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        if (this.f65868a <= 0.0f) {
            return 0L;
        }
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i11) >= 0.0f) {
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i11);
        float f10 = this.f65868a;
        float f11 = -f10;
        if (fIntBitsToFloat < f11) {
            fIntBitsToFloat = f11;
        }
        float f12 = f10 + fIntBitsToFloat;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        this.f65868a = f12;
        C4101g.m6221c(this.f65870c, null, null, new e(this.f65869b, f12, null), 3);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        InterfaceC4052G interfaceC4052G = this.f65870c;
        C2098c<Float, C2134o> c2098c = this.f65869b;
        if (i10 == 2 && this.f65868a > 0.0f) {
            this.f65868a = 0.0f;
            C4101g.m6221c(interfaceC4052G, null, null, new b(c2098c, null), 3);
            return 0L;
        }
        int i11 = (int) (j11 & 4294967295L);
        if (Float.intBitsToFloat(i11) > 0.0f) {
            C6509L c6509l = this.f65871d;
            if (c6509l.m8757h() == 0 && c6509l.m8758i() == 0) {
                float fM29859g = C23539j.m29859g((Float.intBitsToFloat(i11) * 0.4f) + this.f65868a, 0.0f, this.f65872e);
                this.f65868a = fM29859g;
                C4101g.m6221c(interfaceC4052G, null, null, new c(c2098c, fM29859g, null), 3);
                return (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
            }
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f65875c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f65875c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = new a((AbstractC18775c) continuation);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f65873a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar2.f65875c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (this.f65868a > 0.0f) {
                this.f65868a = 0.0f;
                Float f10 = new Float(0.0f);
                C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 1500.0f, null, 5);
                aVar2.f65875c = 1;
                if (C2098c.m3480c(this.f65869b, f10, c2126l0M3508e, null, aVar2, 12) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return new C4305s(0L);
    }
}

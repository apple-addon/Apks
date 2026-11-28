package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19961C;
import p056Cc.C0620a;
import p212K.EnumC2970O0;
import p294O0.InterfaceC4280i;
import p294O0.InterfaceC4282k;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4177R0 {

    /* JADX INFO: renamed from: a */
    public static final C0620a f14022a = new C0620a(2);

    /* JADX INFO: renamed from: b */
    public static final b f14023b = new b();

    /* JADX INFO: renamed from: c */
    public static final a f14024c = new a();

    /* JADX INFO: renamed from: d */
    public static final c f14025d = new c();

    /* JADX INFO: renamed from: O.R0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4282k {
        @Override // p625ei.InterfaceC18310e
        public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
            return interfaceC21237p.invoke(r10, this);
        }

        @Override // p625ei.InterfaceC18310e
        public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
            return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
        }

        @Override // p294O0.InterfaceC4282k
        /* JADX INFO: renamed from: m */
        public final float mo6328m() {
            return 1.0f;
        }

        @Override // p625ei.InterfaceC18310e
        public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
            return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
        }

        @Override // p625ei.InterfaceC18310e
        public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
            return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
        }
    }

    /* JADX INFO: renamed from: O.R0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4289c {
        @Override // p295O1.InterfaceC4289c
        public final float getDensity() {
            return 1.0f;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public final float mo6325y1() {
            return 1.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6326a(C4232m1 c4232m1, long j10, AbstractC18775c abstractC18775c) {
        C4179S0 c4179s0;
        C19961C c19961c;
        C4232m1 c4232m2;
        if (abstractC18775c instanceof C4179S0) {
            c4179s0 = (C4179S0) abstractC18775c;
            int i10 = c4179s0.f14030d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4179s0.f14030d = i10 - Integer.MIN_VALUE;
            } else {
                c4179s0 = new C4179S0(abstractC18775c);
            }
        } else {
            c4179s0 = new C4179S0(abstractC18775c);
        }
        Object obj = c4179s0.f14029c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4179s0.f14030d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c19961c = new C19961C();
            EnumC2970O0 enumC2970O0 = EnumC2970O0.Default;
            C4183U0 c4183u0 = new C4183U0(c4232m1, j10, c19961c, null);
            c4179s0.f14027a = c4232m1;
            c4179s0.f14028b = c19961c;
            c4179s0.f14030d = 1;
            if (c4232m1.m6391f(enumC2970O0, c4183u0, c4179s0) == enumC18475a) {
                return enumC18475a;
            }
            c4232m2 = c4232m1;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C19961C c19961c2 = c4179s0.f14028b;
            C4232m1 c4232m3 = c4179s0.f14027a;
            C8541r.m11034b(obj);
            c19961c = c19961c2;
            c4232m2 = c4232m3;
        }
        return new C6543c(c4232m2.m6393h(c19961c.f64584a));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4280i m6327b(InterfaceC4280i interfaceC4280i, InterfaceC4208e1 interfaceC4208e1, EnumC4150D0 enumC4150D0, boolean z10, boolean z11, InterfaceC4709k interfaceC4709k) {
        return interfaceC4280i.mo6436d1(new C4176Q0(interfaceC4208e1, enumC4150D0, z10, z11, interfaceC4709k));
    }

    /* JADX INFO: renamed from: O.R0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4172O0 {
        @Override // p293O.InterfaceC4172O0
        /* JADX INFO: renamed from: c */
        public final float mo6310c(float f10) {
            return f10;
        }
    }
}

package p984z0;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25518E0 implements InterfaceC25596k0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25596k0 f87769a;

    /* JADX INFO: renamed from: b */
    public final C25584g0 f87770b = new C25584g0();

    /* JADX INFO: renamed from: z0.E0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.runtime.PausableMonotonicFrameClock", m24904f = "PausableMonotonicFrameClock.kt", m24905l = {61, 62}, m24906m = "withFrameNanos", m24907v = 1)
    public static final class a<R> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC21233l f87771a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f87772b;

        /* JADX INFO: renamed from: d */
        public int f87774d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f87772b = obj;
            this.f87774d |= Integer.MIN_VALUE;
            return C25518E0.this.mo25628o(null, this);
        }
    }

    public C25518E0(InterfaceC25596k0 interfaceC25596k0) {
        this.f87769a = interfaceC25596k0;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p984z0.InterfaceC25596k0
    /* JADX INFO: renamed from: o */
    public final <R> Object mo25628o(InterfaceC21233l<? super Long, ? extends R> interfaceC21233l, Continuation<? super R> continuation) throws Throwable {
        a aVar;
        boolean z10;
        Object objM6244r;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f87774d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f87774d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f87772b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f87774d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C25584g0 c25584g0 = this.f87770b;
            aVar.f87771a = interfaceC21233l;
            aVar.f87774d = 1;
            synchronized (c25584g0.f87937a) {
                z10 = c25584g0.f87940d;
            }
            if (z10) {
                objM6244r = Unit.f64582a;
            } else {
                C4111l c4111l = new C4111l(1, C12957W.m16698c(aVar));
                c4111l.m6245s();
                synchronized (c25584g0.f87937a) {
                    c25584g0.f87938b.add(c4111l);
                }
                c4111l.m6247u(new C25581f0(c25584g0, c4111l));
                objM6244r = c4111l.m6244r();
                if (objM6244r != enumC18475a) {
                    objM6244r = Unit.f64582a;
                }
            }
            if (objM6244r != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        interfaceC21233l = aVar.f87771a;
        C8541r.m11034b(obj);
        InterfaceC25596k0 interfaceC25596k0 = this.f87769a;
        aVar.f87771a = null;
        aVar.f87774d = 2;
        Object objMo25628o = interfaceC25596k0.mo25628o(interfaceC21233l, aVar);
        return objMo25628o == enumC18475a ? enumC18475a : objMo25628o;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}

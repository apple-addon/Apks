package p334Pj;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4040A;
import p292Nj.C4111l;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p625ei.C18311f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Pj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4692r {

    /* JADX INFO: renamed from: Pj.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.channels.ProduceKt", m24904f = "Produce.kt", m24905l = {C13449BR.networkBadgeVisible}, m24906m = "awaitClose")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC4694t f15748a;

        /* JADX INFO: renamed from: b */
        public InterfaceC21222a f15749b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f15750c;

        /* JADX INFO: renamed from: d */
        public int f15751d;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f15750c = obj;
            this.f15751d |= Integer.MIN_VALUE;
            return C4692r.m6982a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: Pj.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4111l f15752a;

        public b(C4111l c4111l) {
            this.f15752a = c4111l;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            Unit unit = Unit.f64582a;
            this.f15752a.resumeWith(unit);
            return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6982a(InterfaceC4694t<?> interfaceC4694t, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15751d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15751d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f15750c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15751d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                if (aVar.getContext().get(InterfaceC4124r0.a.f13827a) != interfaceC4694t) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                aVar.f15748a = interfaceC4694t;
                aVar.f15749b = interfaceC21222a;
                aVar.f15751d = 1;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(aVar));
                c4111l.m6245s();
                interfaceC4694t.mo6937D(new b(c4111l));
                if (c4111l.m6244r() == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC21222a = aVar.f15749b;
                C8541r.m11034b(obj);
            }
            interfaceC21222a.invoke();
            return Unit.f64582a;
        } catch (Throwable th2) {
            interfaceC21222a.invoke();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4693s m6983b(InterfaceC4052G interfaceC4052G, int i10, InterfaceC21237p interfaceC21237p, int i11) {
        C18311f c18311f = C18311f.f58862a;
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        EnumC4675a enumC4675a = EnumC4675a.SUSPEND;
        EnumC4056I enumC4056I = EnumC4056I.DEFAULT;
        C4693s c4693s = new C4693s(C4040A.m6119b(interfaceC4052G, c18311f), C4685k.m6971a(i10, 4, enumC4675a));
        c4693s.m6201B0(enumC4056I, c4693s, interfaceC21237p);
        return c4693s;
    }
}

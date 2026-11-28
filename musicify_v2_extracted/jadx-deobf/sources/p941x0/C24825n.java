package p941x0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Pair;
import kotlin.Unit;
import p292Nj.C4054H;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4298l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24825n {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m30885a(InterfaceC21222a interfaceC21222a, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C24821l c24821l;
        if (abstractC18775c instanceof C24821l) {
            c24821l = (C24821l) abstractC18775c;
            int i10 = c24821l.f84476b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24821l.f84476b = i10 - Integer.MIN_VALUE;
            } else {
                c24821l = new C24821l(abstractC18775c);
            }
        } else {
            c24821l = new C24821l(abstractC18775c);
        }
        Object obj = c24821l.f84475a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24821l.f84476b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C24823m c24823m = new C24823m(interfaceC21222a, interfaceC21237p, null);
                c24821l.f84476b = 1;
                if (C4054H.m6146e(c24823m, c24821l) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (C24813h unused) {
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC4280i m30886b(InterfaceC4280i interfaceC4280i, C24841v<T> c24841v, EnumC4150D0 enumC4150D0, InterfaceC21237p<? super C4298l, ? super C4287a, ? extends Pair<? extends InterfaceC24794V<T>, ? extends T>> interfaceC21237p) {
        return interfaceC4280i.mo6436d1(new C24795W(c24841v, interfaceC21237p, enumC4150D0));
    }
}

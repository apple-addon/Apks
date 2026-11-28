package p292Nj;

import gi.InterfaceC18776d;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p496Xj.C7858c;
import p625ei.C18311f;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4040A {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC18310e m6118a(InterfaceC18310e interfaceC18310e, InterfaceC18310e interfaceC18310e2, final boolean z10) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) interfaceC18310e.fold(bool, new C4135x(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC18310e2.fold(bool, new C4135x(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC18310e.plus(interfaceC18310e2);
        }
        final C19964F c19964f = new C19964F();
        c19964f.f64587a = interfaceC18310e2;
        C18311f c18311f = C18311f.f58862a;
        InterfaceC18310e interfaceC18310e3 = (InterfaceC18310e) interfaceC18310e.fold(c18311f, new InterfaceC21237p() { // from class: Nj.y
            /* JADX WARN: Type inference failed for: r3v3, types: [T, ei.e] */
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj, Object obj2) {
                InterfaceC18310e interfaceC18310e4 = (InterfaceC18310e) obj;
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj2;
                if (!(aVar instanceof InterfaceC4133w)) {
                    return interfaceC18310e4.plus(aVar);
                }
                C19964F c19964f2 = c19964f;
                if (((InterfaceC18310e) c19964f2.f64587a).get(aVar.getKey()) == null) {
                    return interfaceC18310e4.plus(z10 ? ((InterfaceC4133w) aVar).m6274r() : (InterfaceC4133w) aVar);
                }
                c19964f2.f64587a = ((InterfaceC18310e) c19964f2.f64587a).minusKey(aVar.getKey());
                return interfaceC18310e4.plus(((InterfaceC4133w) aVar).m6273C());
            }
        });
        if (zBooleanValue2) {
            c19964f.f64587a = ((InterfaceC18310e) c19964f.f64587a).fold(c18311f, new C4139z(0, (byte) 0));
        }
        return interfaceC18310e3.plus((InterfaceC18310e) c19964f.f64587a);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC18310e m6119b(InterfaceC4052G interfaceC4052G, InterfaceC18310e interfaceC18310e) {
        InterfaceC18310e interfaceC18310eM6118a = m6118a(interfaceC4052G.getCoroutineContext(), interfaceC18310e, true);
        C7858c c7858c = C4087Y.f13770a;
        return (interfaceC18310eM6118a == c7858c || interfaceC18310eM6118a.get(InterfaceC18309d.a.f58861a) != null) ? interfaceC18310eM6118a : interfaceC18310eM6118a.plus(c7858c);
    }

    /* JADX INFO: renamed from: c */
    public static final C4080U0<?> m6120c(Continuation<?> continuation, InterfaceC18310e interfaceC18310e, Object obj) {
        C4080U0<?> c4080u0 = null;
        if ((continuation instanceof InterfaceC18776d) && interfaceC18310e.get(C4082V0.f13765a) != null) {
            InterfaceC18776d callerFrame = (InterfaceC18776d) continuation;
            while (!(callerFrame instanceof C4081V) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof C4080U0) {
                    c4080u0 = (C4080U0) callerFrame;
                    break;
                }
            }
            if (c4080u0 != null) {
                c4080u0.m6190F0(interfaceC18310e, obj);
            }
        }
        return c4080u0;
    }
}

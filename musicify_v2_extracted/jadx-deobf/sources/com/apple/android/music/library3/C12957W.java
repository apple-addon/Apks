package com.apple.android.music.library3;

import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import fi.C18476b;
import fi.C18477c;
import fi.C18478d;
import fi.C18479e;
import gi.AbstractC18773a;
import gi.AbstractC18775c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0719u0;
import p064Ck.C0729z0;
import p292Nj.InterfaceC4052G;
import p293O.InterfaceC4208e1;
import p371Re.InterfaceC5193Q;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12957W implements InterfaceC5193Q {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static Continuation m16697b(Continuation continuation, Continuation continuation2, InterfaceC21237p interfaceC21237p) {
        C19981l.m26525g(interfaceC21237p, "<this>");
        if (interfaceC21237p instanceof AbstractC18773a) {
            return ((AbstractC18773a) interfaceC21237p).create(continuation, continuation2);
        }
        InterfaceC18310e context = continuation2.getContext();
        return context == C18311f.f58862a ? new C18476b(continuation2, continuation, interfaceC21237p) : new C18477c(continuation2, context, interfaceC21237p, continuation);
    }

    /* JADX INFO: renamed from: c */
    public static Continuation m16698c(Continuation continuation) {
        Continuation<Object> continuationIntercepted;
        C19981l.m26525g(continuation, "<this>");
        AbstractC18775c abstractC18775c = continuation instanceof AbstractC18775c ? (AbstractC18775c) continuation : null;
        return (abstractC18775c == null || (continuationIntercepted = abstractC18775c.intercepted()) == null) ? continuation : continuationIntercepted;
    }

    /* JADX INFO: renamed from: d */
    public static final C0719u0 m16699d(InterfaceC4208e1 scrollableState, InterfaceC21222a pixelAmountProvider, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(scrollableState, "scrollableState");
        C19981l.m26525g(pixelAmountProvider, "pixelAmountProvider");
        interfaceC25604n.mo31810P(996643712);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            C25549S c25549s = C25555V.f87862a;
            Object c25579e1 = new C25579e1(interfaceC25604n.mo31826p());
            interfaceC25604n.mo31830t(c25579e1);
            objMo31795A = c25579e1;
        }
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(pixelAmountProvider, interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M1095j2 = C0558f.m1095j(100L, interfaceC25604n);
        interfaceC25604n.mo31810P(1852585201);
        boolean zMo31816f = interfaceC25604n.mo31816f(100L) | interfaceC25604n.mo31809O(scrollableState) | interfaceC25604n.mo31809O(interfaceC4052G);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31816f || objMo31795A2 == obj) {
            objMo31795A2 = new C0719u0(scrollableState, interfaceC4052G, new C0729z0(interfaceC25623t0M1095j, 0, interfaceC25623t0M1095j2));
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C0719u0 c0719u0 = (C0719u0) objMo31795A2;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c0719u0;
    }

    /* JADX INFO: renamed from: e */
    public static Object m16700e(InterfaceC21237p interfaceC21237p, Object obj, Continuation continuation) {
        C19981l.m26525g(interfaceC21237p, "<this>");
        InterfaceC18310e context = continuation.getContext();
        Continuation c18478d = context == C18311f.f58862a ? new C18478d(continuation) : new C18479e(continuation, context);
        C19968J.m26506d(2, interfaceC21237p);
        return interfaceC21237p.invoke(obj, c18478d);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20921e());
    }
}

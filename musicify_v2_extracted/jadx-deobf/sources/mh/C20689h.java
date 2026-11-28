package mh;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: mh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20689h {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m27239a(InterfaceC4280i interfaceC4280i, C20704w c20704w, C20705x style, InterfaceC21233l<? super InterfaceC20696o, Unit> interfaceC21233l) {
        C19981l.m26525g(interfaceC4280i, "<this>");
        C19981l.m26525g(style, "style");
        return interfaceC4280i.mo6436d1(new C20693l(c20704w, style, interfaceC21233l));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4280i m27240b(InterfaceC4280i interfaceC4280i, C20704w c20704w, C20705x c20705x, InterfaceC21233l interfaceC21233l, int i10) {
        if ((i10 & 2) != 0) {
            c20705x = C20705x.f67268f;
        }
        if ((i10 & 4) != 0) {
            interfaceC21233l = null;
        }
        return m27239a(interfaceC4280i, c20704w, c20705x, interfaceC21233l);
    }
}

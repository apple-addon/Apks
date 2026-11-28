package p258M5;

import kotlin.jvm.internal.C19981l;
import p196J4.C2607N2;
import p292Nj.EnumC4056I;
import p399T1.C6265c;
import p443V5.InterfaceExecutorC7044a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: M5.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3638q {
    /* JADX INFO: renamed from: a */
    public static final C6265c.d m5641a(InterfaceExecutorC7044a interfaceExecutorC7044a, String str, InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(interfaceExecutorC7044a, "<this>");
        return C6265c.m8604a(new C3636o(str, interfaceExecutorC7044a, interfaceC21222a));
    }

    /* JADX INFO: renamed from: b */
    public static C6265c.d m5642b(InterfaceC18310e context, InterfaceC21237p interfaceC21237p) {
        EnumC4056I start = EnumC4056I.DEFAULT;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(start, "start");
        return C6265c.m8604a(new C2607N2(context, start, interfaceC21237p));
    }
}

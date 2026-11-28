package p354Qi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1152l;
import p168Hi.C2002a;
import p375Ri.C5457V;
import p435Ui.InterfaceC6863x;
import p435Ui.InterfaceC6864y;
import tj.InterfaceC23365h;

/* JADX INFO: renamed from: Qi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4820j implements InterfaceC4821k {

    /* JADX INFO: renamed from: a */
    public final C4819i f16110a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1152l f16111b;

    /* JADX INFO: renamed from: c */
    public final int f16112c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f16113d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23365h<InterfaceC6863x, C5457V> f16114e;

    public C4820j(C4819i c10, InterfaceC1152l interfaceC1152l, InterfaceC6864y typeParameterOwner, int i10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(typeParameterOwner, "typeParameterOwner");
        this.f16110a = c10;
        this.f16111b = interfaceC1152l;
        this.f16112c = i10;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i11));
            i11++;
        }
        this.f16113d = linkedHashMap;
        this.f16114e = this.f16110a.f16106a.f16071a.m29659f(new C2002a(this, 1));
    }

    @Override // p354Qi.InterfaceC4821k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1143g0 mo7093a(InterfaceC6863x javaTypeParameter) {
        C19981l.m26525g(javaTypeParameter, "javaTypeParameter");
        C5457V c5457vInvoke = this.f16114e.invoke(javaTypeParameter);
        return c5457vInvoke != null ? c5457vInvoke : this.f16110a.f16107b.mo7093a(javaTypeParameter);
    }
}

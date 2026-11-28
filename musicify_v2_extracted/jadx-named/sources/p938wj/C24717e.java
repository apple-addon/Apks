package p938wj;

import ai.C8535l;
import ai.C8543t;
import bi.C10085x;
import dj.C18164c;
import dj.C18167f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.C1107C;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1120P;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p127Fi.InterfaceC1441g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: wj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24717e implements InterfaceC1108D {

    /* JADX INFO: renamed from: a */
    public static final C24717e f84189a = new C24717e();

    /* JADX INFO: renamed from: b */
    public static final C18167f f84190b = C18167f.m24184q(EnumC24714b.ERROR_MODULE.m30708a());

    /* JADX INFO: renamed from: c */
    public static final C10085x f84191c = C10085x.f36819a;

    /* JADX INFO: renamed from: d */
    public static final C8543t f84192d = C8535l.m11031b(C24716d.f84188a);

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return null;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        return null;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return InterfaceC1441g.a.f4468a;
    }

    @Override // p106Ei.InterfaceC1150k
    public final C18167f getName() {
        return f84190b;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: i0 */
    public final <T> T mo1815i0(C1107C capability) {
        C19981l.m26525g(capability, "capability");
        return null;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo1816j() {
        return (AbstractC0422m) f84192d.getValue();
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: o0 */
    public final InterfaceC1120P mo1817o0(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: s */
    public final Collection<C18164c> mo1818s(C18164c fqName, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(fqName, "fqName");
        return C10085x.f36819a;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: w */
    public final boolean mo1819w(InterfaceC1108D targetModule) {
        C19981l.m26525g(targetModule, "targetModule");
        return false;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: y0 */
    public final List<InterfaceC1108D> mo1820y0() {
        return f84191c;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1150k mo1846a() {
        return this;
    }
}

package p520Z2;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19980k;
import p118F9.C1365k;
import p292Nj.C4060K;
import p480X2.AbstractC7613p;
import p480X2.C7599b;
import p480X2.InterfaceC7608k;
import p803oi.InterfaceC21222a;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: Z2.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8164w0 {

    /* JADX INFO: renamed from: Z2.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C8077O> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a f28316a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC21222a interfaceC21222a) {
            super(0);
            this.f28316a = interfaceC21222a;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [Z2.O, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C8077O invoke() {
            return this.f28316a.invoke();
        }
    }

    /* JADX INFO: renamed from: Z2.w0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C19980k implements InterfaceC21222a<C8077O> {

        /* JADX INFO: renamed from: a */
        public static final b f28317a = new b(0, C8077O.class, "<init>", "<init>()V", 0);

        @Override // p803oi.InterfaceC21222a
        public final C8077O invoke() {
            return new C8077O();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m10683a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1257244356);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = b.f28317a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31836z(-1115894518);
            c25613qMo31819i.mo31836z(1886828752);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(new a(interfaceC21222a));
            } else {
                c25613qMo31819i.mo31828r();
            }
            C1365k.m2303g(c25613qMo31819i, true, false, false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8162v0(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m10684b(InterfaceC7608k interfaceC7608k) {
        if (interfaceC7608k instanceof C8077O) {
            return true;
        }
        if (!(interfaceC7608k instanceof AbstractC7613p)) {
            return false;
        }
        ArrayList arrayList = ((AbstractC7613p) interfaceC7608k).f25876c;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m10684b((InterfaceC7608k) it.next())) {
                return true;
            }
        }
        return false;
    }
}

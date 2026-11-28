package p170I;

import bi.C10076o;
import dk.InterfaceC18177e;
import fk.C18546e0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p108F.C1175B;
import p108F.C1217l;
import p245Lc.InterfaceC3500i;
import p457W.C7311X;
import p457W.InterfaceC7312Y;
import p569bk.C10097i;
import p569bk.InterfaceC10098j;
import p622ed.C18279l;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18341d;
import p757m1.InterfaceC20506Z;

/* JADX INFO: renamed from: I.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2074Q0 implements InterfaceC18341d, InterfaceC18339b {

    /* JADX INFO: renamed from: a */
    public Object f6733a;

    public AbstractC2074Q0(int i10) {
        switch (i10) {
            case 1:
                char[] cArr = C18279l.f58759a;
                this.f6733a = new ArrayDeque(20);
                break;
            case 2:
                C1175B c1175b = C1217l.f3654a;
                this.f6733a = new C1175B();
                break;
            case 3:
                this.f6733a = new ArrayList();
                break;
            case 4:
                break;
            default:
                this.f6733a = C0558f.m1093h(Boolean.FALSE);
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m3423A(InterfaceC3500i interfaceC3500i) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f6733a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(interfaceC3500i);
        }
    }

    /* JADX INFO: renamed from: B */
    public Object m3424B() {
        ArrayList arrayList = (ArrayList) this.f6733a;
        if (arrayList.isEmpty()) {
            throw new C10097i("No tag in stack for requested element");
        }
        return arrayList.remove(C10076o.m14389s(arrayList));
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: D */
    public void mo3425D(InterfaceC18177e descriptor, int i10, float f10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3445k(m3464z(descriptor, i10), f10);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: D0 */
    public void mo3426D0(String value) {
        C19981l.m26525g(value, "value");
        mo3453p(m3424B(), value);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: G */
    public void mo3427G(InterfaceC18177e enumDescriptor, int i10) {
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        mo3443j(m3424B(), enumDescriptor, i10);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: H */
    public InterfaceC18341d mo3428H(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo3447l(m3424B(), descriptor);
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: L */
    public void mo3429L(C18546e0 descriptor, int i10, short s10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3451o(m3464z(descriptor, i10), s10);
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: N */
    public void mo3430N(InterfaceC18177e descriptor, int i10, double d10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3442i(m3464z(descriptor, i10), d10);
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: S */
    public void mo3431S(InterfaceC18177e descriptor, int i10, long j10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3450n(j10, m3464z(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: T */
    public void mo3432T(long j10) {
        mo3450n(j10, m3424B());
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: Y */
    public void mo3433Y(int i10, int i11, InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3449m(i11, m3464z(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: Z */
    public void mo3434Z(InterfaceC18177e descriptor, int i10, InterfaceC10098j serializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(serializer, "serializer");
        ((ArrayList) this.f6733a).add(m3464z(descriptor, i10));
        m24457x(serializer, obj);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo3435b(InterfaceC18177e interfaceC18177e, int i10);

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: c */
    public void mo3436c(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        if (!((ArrayList) this.f6733a).isEmpty()) {
            m3424B();
        }
        mo3454q(descriptor);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo3437d(Object obj, boolean z10);

    /* JADX INFO: renamed from: f */
    public abstract void mo3438f(byte b10, Object obj);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: f0 */
    public void mo3439f0(short s10) {
        mo3451o(m3424B(), s10);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo3440h(Object obj, char c10);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: h0 */
    public void mo3441h0(boolean z10) {
        mo3437d(m3424B(), z10);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo3442i(Object obj, double d10);

    /* JADX INFO: renamed from: j */
    public abstract void mo3443j(Object obj, InterfaceC18177e interfaceC18177e, int i10);

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: j0 */
    public void mo3444j0(C18546e0 descriptor, int i10, char c10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3440h(m3464z(descriptor, i10), c10);
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo3445k(Object obj, float f10);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: k0 */
    public void mo3446k0(float f10) {
        mo3445k(m3424B(), f10);
    }

    /* JADX INFO: renamed from: l */
    public abstract InterfaceC18341d mo3447l(Object obj, InterfaceC18177e interfaceC18177e);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: l0 */
    public void mo3448l0(char c10) {
        mo3440h(m3424B(), c10);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo3449m(int i10, Object obj);

    /* JADX INFO: renamed from: n */
    public abstract void mo3450n(long j10, Object obj);

    /* JADX INFO: renamed from: o */
    public abstract void mo3451o(Object obj, short s10);

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: o0 */
    public InterfaceC18341d mo3452o0(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo3447l(m3464z(descriptor, i10), descriptor.mo24200g(i10));
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo3453p(Object obj, String str);

    /* JADX INFO: renamed from: q */
    public abstract void mo3454q(InterfaceC18177e interfaceC18177e);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: r */
    public void mo3455r(double d10) {
        mo3442i(m3424B(), d10);
    }

    /* JADX INFO: renamed from: s */
    public abstract InterfaceC7312Y mo3456s(int i10, int i11, long j10, int i12);

    /* JADX INFO: renamed from: u */
    public List m3457u(C7311X c7311x, int i10, long j10) {
        C1175B c1175b = (C1175B) this.f6733a;
        List list = (List) c1175b.m2118b(i10);
        if (list != null) {
            return list;
        }
        List<InterfaceC20506Z> listM9771b = c7311x.m9771b(i10);
        int size = listM9771b.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(listM9771b.get(i11).mo27057z(j10));
        }
        c1175b.m2002i(i10, arrayList);
        return arrayList;
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: v */
    public void mo3458v(InterfaceC18177e descriptor, int i10, InterfaceC10098j serializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(serializer, "serializer");
        ((ArrayList) this.f6733a).add(m3464z(descriptor, i10));
        mo24454P(serializer, obj);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: w */
    public void mo3459w(byte b10) {
        mo3438f(b10, m3424B());
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: w0 */
    public void mo3460w0(InterfaceC18177e descriptor, int i10, String value) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(value, "value");
        mo3453p(m3464z(descriptor, i10), value);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: x0 */
    public void mo3461x0(int i10) {
        mo3449m(i10, m3424B());
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: y */
    public void mo3462y(InterfaceC18177e descriptor, int i10, boolean z10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3437d(m3464z(descriptor, i10), z10);
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: y0 */
    public void mo3463y0(C18546e0 descriptor, int i10, byte b10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo3438f(b10, m3464z(descriptor, i10));
    }

    /* JADX INFO: renamed from: z */
    public String m3464z(InterfaceC18177e interfaceC18177e, int i10) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        String nestedName = mo3435b(interfaceC18177e, i10);
        C19981l.m26525g(nestedName, "nestedName");
        return nestedName;
    }
}

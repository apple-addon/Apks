package de;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10422g;
import dk.InterfaceC18177e;
import fk.C18546e0;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p1003zk.InterfaceC25950b;
import p106Ei.InterfaceC1132b;
import p112F3.C1255m;
import p195J3.C2495e;
import p353Qh.EnumC4807d;
import p569bk.C10097i;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10098j;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p686i4.C19090a;
import p770n1.AbstractC20721c;
import p770n1.C20726h;
import p798od.AbstractC21189g;
import p803oi.InterfaceC21233l;
import p808p1.C21390G0;
import p987z3.C25747z;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: de.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18125f implements InterfaceC10422g, InterfaceC18340c, InterfaceC18338a, InterfaceC18341d, InterfaceC18339b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f58302a;

    public /* synthetic */ AbstractC18125f(int i10) {
        this.f58302a = i10;
    }

    /* JADX INFO: renamed from: I0 */
    public static String m24102I0(Object value, String message) {
        C19981l.m26525g(value, "value");
        C19981l.m26525g(message, "message");
        return message + " value: " + value;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: A0 */
    public abstract byte mo1924A0();

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: B */
    public abstract int mo1925B();

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: B0 */
    public byte mo1926B0(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1924A0();
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: C */
    public int mo1927C(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1925B();
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: C0 */
    public long mo1928C0(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1929I();
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: D */
    public void mo3425D(InterfaceC18177e descriptor, int i10, float f10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3446k0(f10);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: D0 */
    public void mo3426D0(String value) {
        C19981l.m26525g(value, "value");
        m24108N0(value);
    }

    /* JADX INFO: renamed from: E0 */
    public abstract void mo3359E0(InterfaceC1132b interfaceC1132b);

    /* JADX INFO: renamed from: F0 */
    public abstract Object mo2244F0();

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: G */
    public void mo3427G(InterfaceC18177e enumDescriptor, int i10) {
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        m24108N0(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: G0 */
    public abstract void mo3360G0(InterfaceC1132b interfaceC1132b, InterfaceC1132b interfaceC1132b2);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: H */
    public InterfaceC18341d mo3428H(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return this;
    }

    /* JADX INFO: renamed from: H0 */
    public abstract boolean mo24103H0(AbstractC20721c abstractC20721c);

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: I */
    public abstract long mo1929I();

    /* JADX INFO: renamed from: J0 */
    public C25747z m24104J0(C19090a c19090a) {
        ByteBuffer byteBuffer = c19090a.f6118d;
        byteBuffer.getClass();
        C1255m.m2200n(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo24105K0(c19090a, byteBuffer);
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: K */
    public boolean mo1930K(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1940d0();
    }

    /* JADX INFO: renamed from: K0 */
    public abstract C25747z mo24105K0(C19090a c19090a, ByteBuffer byteBuffer);

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: L */
    public void mo3429L(C18546e0 descriptor, int i10, short s10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3439f0(s10);
    }

    /* JADX INFO: renamed from: L0 */
    public void m24106L0() {
        throw new C10097i(C19965G.f64588a.mo26494b(getClass()) + " can't retrieve untyped values");
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: M */
    public String mo1931M(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1954p0();
    }

    /* JADX INFO: renamed from: M0 */
    public void mo24107M0(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: N */
    public void mo3430N(InterfaceC18177e descriptor, int i10, double d10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3455r(d10);
    }

    /* JADX INFO: renamed from: N0 */
    public void m24108N0(Object value) {
        C19981l.m26525g(value, "value");
        StringBuilder sb2 = new StringBuilder("Non-serializable ");
        Class<?> cls = value.getClass();
        C19966H c19966h = C19965G.f64588a;
        sb2.append(c19966h.mo26494b(cls));
        sb2.append(" is not supported by ");
        sb2.append(c19966h.mo26494b(getClass()));
        sb2.append(" encoder");
        throw new C10097i(sb2.toString());
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: O */
    public int mo1932O(InterfaceC18177e enumDescriptor) {
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        m24106L0();
        throw null;
    }

    /* JADX INFO: renamed from: O0 */
    public abstract Object mo24109O0(C20726h c20726h);

    /* JADX INFO: renamed from: P0 */
    public abstract Annotation mo24110P0(Class cls);

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: Q */
    public double mo1933Q(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1937X();
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract InterfaceC10091c mo24111Q0(InterfaceC23815d interfaceC23815d, List list);

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: R */
    public InterfaceC18340c mo1934R(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1958s0(descriptor.mo24200g(i10));
    }

    /* JADX INFO: renamed from: R0 */
    public abstract InterfaceC10090b mo24112R0(String str, InterfaceC23815d interfaceC23815d);

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: S */
    public void mo3431S(InterfaceC18177e descriptor, int i10, long j10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3432T(j10);
    }

    /* JADX INFO: renamed from: S0 */
    public abstract InterfaceC10098j mo24113S0(InterfaceC23815d interfaceC23815d, Object obj);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: T */
    public void mo3432T(long j10) {
        m24108N0(Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: T0 */
    public abstract Class mo24114T0();

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: U */
    public abstract short mo1935U();

    /* JADX INFO: renamed from: U0 */
    public abstract AbstractC21189g mo278U0();

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: V */
    public float mo1936V() {
        m24106L0();
        throw null;
    }

    /* JADX INFO: renamed from: V0 */
    public abstract AbstractC21189g mo24115V0();

    /* JADX INFO: renamed from: W0 */
    public abstract float mo7015W0(Object obj);

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: X */
    public double mo1937X() {
        m24106L0();
        throw null;
    }

    /* JADX INFO: renamed from: X0 */
    public abstract boolean mo15504X0(AbstractC10469w abstractC10469w);

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: Y */
    public void mo3433Y(int i10, int i11, InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3461x0(i11);
    }

    /* JADX INFO: renamed from: Y0 */
    public boolean mo279Y0() {
        return mo278U0() != null;
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: Z */
    public void mo3434Z(InterfaceC18177e descriptor, int i10, InterfaceC10098j serializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(serializer, "serializer");
        mo24107M0(descriptor, i10);
        m24457x(serializer, obj);
    }

    /* JADX INFO: renamed from: Z0 */
    public abstract void mo15505Z0(int i10, int i11, View view, AbstractC10469w abstractC10469w);

    /* JADX INFO: renamed from: a1 */
    public abstract int mo5472a1();

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: b0 */
    public void mo24116b0() {
        throw new C10097i("'null' is not supported by default");
    }

    /* JADX INFO: renamed from: b1 */
    public abstract AbstractC18125f mo2245b1(String str, InterfaceC21233l interfaceC21233l);

    @Override // p627ek.InterfaceC18338a, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: c */
    public void mo3436c(InterfaceC18177e descriptor) {
        switch (this.f58302a) {
            case 15:
                C19981l.m26525g(descriptor, "descriptor");
                break;
            default:
                C19981l.m26525g(descriptor, "descriptor");
                break;
        }
    }

    /* JADX INFO: renamed from: c1 */
    public void mo6845c1(InterfaceC1132b member, Collection collection) {
        C19981l.m26525g(member, "member");
        member.mo1859C0(collection);
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: d0 */
    public boolean mo1940d0() {
        m24106L0();
        throw null;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e */
    public InterfaceC18338a mo24117e(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return this;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e0 */
    public char mo1941e0() {
        m24106L0();
        throw null;
    }

    /* JADX INFO: renamed from: e1 */
    public abstract void mo7016e1(Object obj, float f10);

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: f0 */
    public void mo3439f0(short s10) {
        m24108N0(Short.valueOf(s10));
    }

    /* JADX INFO: renamed from: f1 */
    public abstract String mo286f1();

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: g0 */
    public short mo1943g0(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1935U();
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m24119g1(InterfaceC25950b[] interfaceC25950bArr) {
        Objects.requireNonNull(interfaceC25950bArr, "subscribers is null");
        int iMo5472a1 = mo5472a1();
        if (interfaceC25950bArr.length == iMo5472a1) {
            return true;
        }
        StringBuilder sbM3981c = C2495e.m3981c(iMo5472a1, "parallelism = ", ", subscribers = ");
        sbM3981c.append(interfaceC25950bArr.length);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(sbM3981c.toString());
        for (InterfaceC25950b interfaceC25950b : interfaceC25950bArr) {
            EnumC4807d.m7085a(illegalArgumentException, interfaceC25950b);
        }
        return false;
    }

    public abstract String getName();

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: h0 */
    public void mo3441h0(boolean z10) {
        m24108N0(Boolean.valueOf(z10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: i0 */
    public Object mo1946i0(InterfaceC18177e descriptor, int i10, InterfaceC10090b deserializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(deserializer, "deserializer");
        return mo24453a0(deserializer);
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: j0 */
    public void mo3444j0(C18546e0 descriptor, int i10, char c10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3448l0(c10);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: k0 */
    public void mo3446k0(float f10) {
        m24108N0(Float.valueOf(f10));
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: l0 */
    public void mo3448l0(char c10) {
        m24108N0(Character.valueOf(c10));
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: o0 */
    public InterfaceC18341d mo3452o0(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        return mo3428H(descriptor.mo24200g(i10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: p */
    public char mo1953p(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1941e0();
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: p0 */
    public String mo1954p0() {
        m24106L0();
        throw null;
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: r */
    public void mo3455r(double d10) {
        m24108N0(Double.valueOf(d10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: r0 */
    public float mo1957r0(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1936V();
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: s0 */
    public InterfaceC18340c mo1958s0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return this;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: t0 */
    public boolean mo24120t0() {
        return true;
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: v */
    public void mo3458v(InterfaceC18177e descriptor, int i10, InterfaceC10098j serializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(serializer, "serializer");
        mo24107M0(descriptor, i10);
        mo24454P(serializer, obj);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: w */
    public void mo3459w(byte b10) {
        m24108N0(Byte.valueOf(b10));
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: w0 */
    public void mo3460w0(InterfaceC18177e descriptor, int i10, String value) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(value, "value");
        mo24107M0(descriptor, i10);
        mo3426D0(value);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: x0 */
    public void mo3461x0(int i10) {
        m24108N0(Integer.valueOf(i10));
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: y */
    public void mo3462y(InterfaceC18177e descriptor, int i10, boolean z10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3441h0(z10);
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: y0 */
    public void mo3463y0(C18546e0 descriptor, int i10, byte b10) {
        C19981l.m26525g(descriptor, "descriptor");
        mo24107M0(descriptor, i10);
        mo3459w(b10);
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: z0 */
    public Object mo1963z0(InterfaceC18177e descriptor, int i10, InterfaceC10090b deserializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(deserializer, "deserializer");
        if (deserializer.getDescriptor().mo24195b() || mo24120t0()) {
            return mo24453a0(deserializer);
        }
        return null;
    }

    public /* synthetic */ AbstractC18125f(boolean z10, int i10) {
        this.f58302a = i10;
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: e */
    public InterfaceC18339b mo24118e(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return this;
    }

    public AbstractC18125f(C21390G0.a aVar) {
        this.f58302a = 23;
    }
}

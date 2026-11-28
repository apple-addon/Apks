package p082de;

import Ei.InterfaceC1069b;
import F3.m;
import J3.C1334e;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.InterfaceC3230g;
import ek.a;
import ek.b;
import ek.c;
import ek.d;
import fk.e0;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import p044bk.i;
import p044bk.j;
import p088dk.e;
import p271n1.h;
import p303od.g;
import p312p1.G0;
import p509z3.z;

/* JADX INFO: renamed from: de.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4927f implements InterfaceC3230g, c, a, d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56795a;

    public /* synthetic */ AbstractC4927f(int i10) {
        this.f56795a = i10;
    }

    public static String I0(Object value, String message) {
        l.g(value, "value");
        l.g(message, "message");
        return message + " value: " + value;
    }

    @Override // ek.c
    public abstract byte A0();

    @Override // ek.c
    public abstract int B();

    @Override // ek.a
    public byte B0(e0 descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return A0();
    }

    @Override // ek.a
    public int C(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return B();
    }

    @Override // ek.a
    public long C0(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return I();
    }

    @Override // ek.b
    public void D(e descriptor, int i10, float f10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        k0(f10);
    }

    @Override // ek.d
    public void D0(String value) {
        l.g(value, "value");
        N0(value);
    }

    public abstract void E0(InterfaceC1069b interfaceC1069b);

    public abstract Object F0();

    @Override // ek.d
    public void G(e enumDescriptor, int i10) {
        l.g(enumDescriptor, "enumDescriptor");
        N0(Integer.valueOf(i10));
    }

    public abstract void G0(InterfaceC1069b interfaceC1069b, InterfaceC1069b interfaceC1069b2);

    @Override // ek.d
    public d H(e descriptor) {
        l.g(descriptor, "descriptor");
        return this;
    }

    public abstract boolean H0(p271n1.c cVar);

    @Override // ek.c
    public abstract long I();

    public z J0(p176i4.a aVar) {
        ByteBuffer byteBuffer = aVar.f6068d;
        byteBuffer.getClass();
        m.n(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return K0(aVar, byteBuffer);
    }

    @Override // ek.a
    public boolean K(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return d0();
    }

    public abstract z K0(p176i4.a aVar, ByteBuffer byteBuffer);

    @Override // ek.b
    public void L(e0 descriptor, int i10, short s10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        f0(s10);
    }

    public void L0() {
        throw new i(G.f62970a.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // ek.a
    public String M(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return p0();
    }

    public void M0(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
    }

    @Override // ek.b
    public void N(e descriptor, int i10, double d10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        r(d10);
    }

    public void N0(Object value) {
        l.g(value, "value");
        StringBuilder sb2 = new StringBuilder("Non-serializable ");
        Class<?> cls = value.getClass();
        H h3 = G.f62970a;
        sb2.append(h3.b(cls));
        sb2.append(" is not supported by ");
        sb2.append(h3.b(getClass()));
        sb2.append(" encoder");
        throw new i(sb2.toString());
    }

    @Override // ek.c
    public int O(e enumDescriptor) {
        l.g(enumDescriptor, "enumDescriptor");
        L0();
        throw null;
    }

    public abstract Object O0(h hVar);

    public abstract Annotation P0(Class cls);

    @Override // ek.a
    public double Q(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return X();
    }

    public abstract p044bk.c Q0(p445vi.d dVar, List list);

    @Override // ek.a
    public c R(e0 descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return s0(descriptor.g(i10));
    }

    public abstract p044bk.b R0(String str, p445vi.d dVar);

    @Override // ek.b
    public void S(e descriptor, int i10, long j10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        T(j10);
    }

    public abstract j S0(p445vi.d dVar, Object obj);

    @Override // ek.d
    public void T(long j10) {
        N0(Long.valueOf(j10));
    }

    public abstract Class T0();

    @Override // ek.c
    public abstract short U();

    public abstract g U0();

    @Override // ek.c
    public float V() {
        L0();
        throw null;
    }

    public abstract g V0();

    public abstract float W0(Object obj);

    @Override // ek.c
    public double X() {
        L0();
        throw null;
    }

    public abstract boolean X0(AbstractC3245w abstractC3245w);

    @Override // ek.b
    public void Y(int i10, int i11, e descriptor) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        x0(i11);
    }

    public boolean Y0() {
        return U0() != null;
    }

    @Override // ek.b
    public void Z(e descriptor, int i10, j serializer, Object obj) {
        l.g(descriptor, "descriptor");
        l.g(serializer, "serializer");
        M0(descriptor, i10);
        x(serializer, obj);
    }

    public abstract void Z0(int i10, int i11, View view, AbstractC3245w abstractC3245w);

    public abstract int a1();

    @Override // ek.d
    public void b0() {
        throw new i("'null' is not supported by default");
    }

    public abstract AbstractC4927f b1(String str, p308oi.l lVar);

    @Override // ek.a, ek.b
    public void c(e descriptor) {
        switch (this.f56795a) {
            case 15:
                l.g(descriptor, "descriptor");
                break;
            default:
                l.g(descriptor, "descriptor");
                break;
        }
    }

    public void c1(InterfaceC1069b member, Collection collection) {
        l.g(member, "member");
        member.C0(collection);
    }

    @Override // ek.c
    public boolean d0() {
        L0();
        throw null;
    }

    @Override // ek.c
    public a e(e descriptor) {
        l.g(descriptor, "descriptor");
        return this;
    }

    @Override // ek.c
    public char e0() {
        L0();
        throw null;
    }

    public abstract void e1(Object obj, float f10);

    @Override // ek.d
    public void f0(short s10) {
        N0(Short.valueOf(s10));
    }

    public abstract String f1();

    @Override // ek.a
    public short g0(e0 descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return U();
    }

    public boolean g1(zk.b[] bVarArr) {
        Objects.requireNonNull(bVarArr, "subscribers is null");
        int iA1 = a1();
        if (bVarArr.length == iA1) {
            return true;
        }
        StringBuilder sbC = C1334e.c(iA1, "parallelism = ", ", subscribers = ");
        sbC.append(bVarArr.length);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(sbC.toString());
        for (zk.b bVar : bVarArr) {
            Qh.d.a(illegalArgumentException, bVar);
        }
        return false;
    }

    public abstract String getName();

    @Override // ek.d
    public void h0(boolean z10) {
        N0(Boolean.valueOf(z10));
    }

    @Override // ek.a
    public Object i0(e descriptor, int i10, p044bk.b deserializer, Object obj) {
        l.g(descriptor, "descriptor");
        l.g(deserializer, "deserializer");
        return a0(deserializer);
    }

    @Override // ek.b
    public void j0(e0 descriptor, int i10, char c10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        l0(c10);
    }

    @Override // ek.d
    public void k0(float f10) {
        N0(Float.valueOf(f10));
    }

    @Override // ek.d
    public void l0(char c10) {
        N0(Character.valueOf(c10));
    }

    @Override // ek.b
    public d o0(e0 descriptor, int i10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        return H(descriptor.g(i10));
    }

    @Override // ek.a
    public char p(e0 descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return e0();
    }

    @Override // ek.c
    public String p0() {
        L0();
        throw null;
    }

    @Override // ek.d
    public void r(double d10) {
        N0(Double.valueOf(d10));
    }

    @Override // ek.a
    public float r0(e descriptor, int i10) {
        l.g(descriptor, "descriptor");
        return V();
    }

    @Override // ek.c
    public c s0(e descriptor) {
        l.g(descriptor, "descriptor");
        return this;
    }

    @Override // ek.c
    public boolean t0() {
        return true;
    }

    @Override // ek.b
    public void v(e descriptor, int i10, j serializer, Object obj) {
        l.g(descriptor, "descriptor");
        l.g(serializer, "serializer");
        M0(descriptor, i10);
        P(serializer, obj);
    }

    @Override // ek.d
    public void w(byte b10) {
        N0(Byte.valueOf(b10));
    }

    @Override // ek.b
    public void w0(e descriptor, int i10, String value) {
        l.g(descriptor, "descriptor");
        l.g(value, "value");
        M0(descriptor, i10);
        D0(value);
    }

    @Override // ek.d
    public void x0(int i10) {
        N0(Integer.valueOf(i10));
    }

    @Override // ek.b
    public void y(e descriptor, int i10, boolean z10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        h0(z10);
    }

    @Override // ek.b
    public void y0(e0 descriptor, int i10, byte b10) {
        l.g(descriptor, "descriptor");
        M0(descriptor, i10);
        w(b10);
    }

    @Override // ek.a
    public Object z0(e descriptor, int i10, p044bk.b deserializer, Object obj) {
        l.g(descriptor, "descriptor");
        l.g(deserializer, "deserializer");
        if (deserializer.getDescriptor().b() || t0()) {
            return a0(deserializer);
        }
        return null;
    }

    public /* synthetic */ AbstractC4927f(boolean z10, int i10) {
        this.f56795a = i10;
    }

    @Override // ek.d
    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public b mo562e(e descriptor) {
        l.g(descriptor, "descriptor");
        return this;
    }

    public AbstractC4927f(G0.a aVar) {
        this.f56795a = 23;
    }
}

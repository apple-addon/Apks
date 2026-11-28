package hk;

import bi.C10080s;
import bi.C10083v;
import de.AbstractC18125f;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import fk.AbstractC18539b;
import fk.C18579v;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p111F2.C1236a;
import p149Gj.C1708A;
import p195J3.C2456G;
import p195J3.C2462J;
import p295O1.C4303q;
import p569bk.C10092d;
import p569bk.C10097i;
import p569bk.InterfaceC10090b;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18340c;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18814i;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;
import p700ik.C19249c;

/* JADX INFO: renamed from: hk.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18987U extends AbstractC18125f implements InterfaceC18816k {

    /* JADX INFO: renamed from: b */
    public final AbstractC18808c f60868b;

    /* JADX INFO: renamed from: c */
    public final EnumC18994a0 f60869c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18993a f60870d;

    /* JADX INFO: renamed from: e */
    public final C19249c f60871e;

    /* JADX INFO: renamed from: f */
    public int f60872f;

    /* JADX INFO: renamed from: g */
    public a f60873g;

    /* JADX INFO: renamed from: h */
    public final C18814i f60874h;

    /* JADX INFO: renamed from: j */
    public final C19016v f60875j;

    /* JADX INFO: renamed from: hk.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f60876a;
    }

    /* JADX INFO: renamed from: hk.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60877a;

        static {
            int[] iArr = new int[EnumC18994a0.values().length];
            try {
                iArr[EnumC18994a0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18994a0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18994a0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC18994a0.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f60877a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18987U(AbstractC18808c json, EnumC18994a0 mode, AbstractC18993a abstractC18993a, InterfaceC18177e descriptor, a aVar) {
        super(15);
        C19981l.m26525g(json, "json");
        C19981l.m26525g(mode, "mode");
        C19981l.m26525g(descriptor, "descriptor");
        this.f60868b = json;
        this.f60869c = mode;
        this.f60870d = abstractC18993a;
        this.f60871e = json.f60461b;
        this.f60872f = -1;
        this.f60873g = aVar;
        C18814i c18814i = json.f60460a;
        this.f60874h = c18814i;
        this.f60875j = c18814i.f60485e ? null : new C19016v(descriptor);
    }

    @Override // p660gk.InterfaceC18816k
    /* JADX INFO: renamed from: A */
    public final AbstractC18817l mo25057A() {
        return new C18984Q(this.f60868b.f60460a, this.f60870d).m25181b();
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: A0 */
    public final byte mo1924A0() {
        AbstractC18993a abstractC18993a = this.f60870d;
        long jM25213i = abstractC18993a.m25213i();
        byte b10 = (byte) jM25213i;
        if (jM25213i == b10) {
            return b10;
        }
        AbstractC18993a.m25205r(abstractC18993a, "Failed to parse byte for input '" + jM25213i + '\'', 0, null, 6);
        throw null;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: B */
    public final int mo1925B() {
        AbstractC18993a abstractC18993a = this.f60870d;
        long jM25213i = abstractC18993a.m25213i();
        int i10 = (int) jM25213i;
        if (jM25213i == i10) {
            return i10;
        }
        AbstractC18993a.m25205r(abstractC18993a, "Failed to parse int for input '" + jM25213i + '\'', 0, null, 6);
        throw null;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: I */
    public final long mo1929I() {
        return this.f60870d.m25213i();
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: O */
    public final int mo1932O(InterfaceC18177e enumDescriptor) {
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        return C18969B.m25166b(enumDescriptor, this.f60868b, mo1954p0(), " at path " + this.f60870d.f60893b.m25169a());
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: U */
    public final short mo1935U() {
        AbstractC18993a abstractC18993a = this.f60870d;
        long jM25213i = abstractC18993a.m25213i();
        short s10 = (short) jM25213i;
        if (jM25213i == s10) {
            return s10;
        }
        AbstractC18993a.m25205r(abstractC18993a, "Failed to parse short for input '" + jM25213i + '\'', 0, null, 6);
        throw null;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: V */
    public final float mo1936V() {
        AbstractC18993a abstractC18993a = this.f60870d;
        String strM25216l = abstractC18993a.m25216l();
        try {
            float f10 = Float.parseFloat(strM25216l);
            C18814i c18814i = this.f60868b.f60460a;
            if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
                return f10;
            }
            C4303q.m6521t(abstractC18993a, Float.valueOf(f10));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Failed to parse type 'float' for input '", strM25216l), 0, null, 6);
            throw null;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: X */
    public final double mo1937X() {
        AbstractC18993a abstractC18993a = this.f60870d;
        String strM25216l = abstractC18993a.m25216l();
        try {
            double d10 = Double.parseDouble(strM25216l);
            C18814i c18814i = this.f60868b.f60460a;
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            C4303q.m6521t(abstractC18993a, Double.valueOf(d10));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Failed to parse type 'double' for input '", strM25216l), 0, null, 6);
            throw null;
        }
    }

    @Override // p627ek.InterfaceC18340c, p627ek.InterfaceC18338a, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60871e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0122  */
    /* JADX WARN: Code duplicated, block: B:41:0x0123  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0123, please report this as an issue */
    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: a0 */
    public final <T> T mo24453a0(InterfaceC10090b<? extends T> deserializer) {
        String message;
        AbstractC18808c abstractC18808c = this.f60868b;
        AbstractC18993a abstractC18993a = this.f60870d;
        C18970C c18970c = abstractC18993a.f60893b;
        C19981l.m26525g(deserializer, "deserializer");
        try {
            if (!(deserializer instanceof AbstractC18539b)) {
                return deserializer.deserialize(this);
            }
            C18814i c18814i = abstractC18808c.f60460a;
            String strM25186c = C18985S.m25186c(((AbstractC18539b) deserializer).getDescriptor(), abstractC18808c);
            String strMo25198v = abstractC18993a.mo25198v(strM25186c, this.f60874h.f60483c);
            String strMo25048d = null;
            if (strMo25198v != null) {
                try {
                    InterfaceC10090b interfaceC10090bM1353d = C0744n.m1353d((AbstractC18539b) deserializer, this, strMo25198v);
                    a aVar = new a();
                    aVar.f60876a = strM25186c;
                    this.f60873g = aVar;
                    return (T) interfaceC10090bM1353d.deserialize(this);
                } catch (C10097i e10) {
                    String message2 = e10.getMessage();
                    C19981l.m26522d(message2);
                    String strM2866W = C1708A.m2866W(C1708A.m2877h0(message2, '\n'), ".");
                    String message3 = e10.getMessage();
                    C19981l.m26522d(message3);
                    AbstractC18993a.m25205r(abstractC18993a, strM2866W, 0, C1708A.m2873d0('\n', message3, ""), 2);
                    throw null;
                }
            }
            if (!(deserializer instanceof AbstractC18539b)) {
                return deserializer.deserialize(this);
            }
            C18814i c18814i2 = abstractC18808c.f60460a;
            String strM25186c2 = C18985S.m25186c(((AbstractC18539b) deserializer).getDescriptor(), abstractC18808c);
            AbstractC18817l abstractC18817lMo25057A = mo25057A();
            String strMo24201h = ((AbstractC18539b) deserializer).getDescriptor().mo24201h();
            if (!(abstractC18817lMo25057A instanceof C18830y)) {
                StringBuilder sb2 = new StringBuilder("Expected ");
                C19966H c19966h = C19965G.f64588a;
                sb2.append(c19966h.mo26494b(C18830y.class).mo26515i());
                sb2.append(", but had ");
                sb2.append(c19966h.mo26494b(abstractC18817lMo25057A.getClass()).mo26515i());
                sb2.append(" as the serialized body of ");
                sb2.append(strMo24201h);
                sb2.append(" at element: ");
                sb2.append(c18970c.m25169a());
                throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25057A.toString(), -1);
            }
            C18830y c18830y = (C18830y) abstractC18817lMo25057A;
            AbstractC18817l abstractC18817l = (AbstractC18817l) c18830y.get(strM25186c2);
            if (abstractC18817l != null) {
                AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                if (!(abstractC18803BM25070l instanceof C18828w)) {
                    strMo25048d = abstractC18803BM25070l.mo25048d();
                }
            }
            try {
                return (T) C1236a.m2161m(abstractC18808c, strM25186c2, c18830y, C0744n.m1353d((AbstractC18539b) deserializer, this, strMo25048d));
            } catch (C10097i e11) {
                String message4 = e11.getMessage();
                C19981l.m26522d(message4);
                throw C4303q.m6506e(message4, c18830y.toString(), -1);
            }
            message = e.getMessage();
            C19981l.m26522d(message);
            if (C1708A.m2849F(message, "at path", false)) {
                throw e;
            }
            throw new C10092d(e.f36910a, e.getMessage() + " at path: " + c18970c.m25169a(), e);
        } catch (C10092d e12) {
            message = e12.getMessage();
            C19981l.m26522d(message);
            if (C1708A.m2849F(message, "at path", false)) {
                throw e12;
            }
            throw new C10092d(e12.f36910a, e12.getMessage() + " at path: " + c18970c.m25169a(), e12);
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18338a, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: c */
    public final void mo3436c(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        int iMo24197d = descriptor.mo24197d();
        AbstractC18808c abstractC18808c = this.f60868b;
        if (iMo24197d == 0 && C18969B.m25167c(descriptor, abstractC18808c)) {
            while (mo24451v0(descriptor) != -1) {
            }
        }
        AbstractC18993a abstractC18993a = this.f60870d;
        if (abstractC18993a.m25207B()) {
            C18814i c18814i = abstractC18808c.f60460a;
            C4303q.m6513l(abstractC18993a, "");
            throw null;
        }
        abstractC18993a.mo25195h(this.f60869c.end);
        C18970C c18970c = abstractC18993a.f60893b;
        int i10 = c18970c.f60828c;
        int[] iArr = c18970c.f60827b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            c18970c.f60828c = i10 - 1;
        }
        int i11 = c18970c.f60828c;
        if (i11 != -1) {
            c18970c.f60828c = i11 - 1;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: d0 */
    public final boolean mo1940d0() {
        boolean z10;
        boolean z11;
        AbstractC18993a abstractC18993a = this.f60870d;
        int iMo25200z = abstractC18993a.mo25200z();
        if (iMo25200z == abstractC18993a.mo25197t().length()) {
            AbstractC18993a.m25205r(abstractC18993a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC18993a.mo25197t().charAt(iMo25200z) == '\"') {
            iMo25200z++;
            z10 = true;
        } else {
            z10 = false;
        }
        int iMo25199y = abstractC18993a.mo25199y(iMo25200z);
        if (iMo25199y >= abstractC18993a.mo25197t().length() || iMo25199y == -1) {
            AbstractC18993a.m25205r(abstractC18993a, "EOF", 0, null, 6);
            throw null;
        }
        int i10 = iMo25199y + 1;
        int iCharAt = abstractC18993a.mo25197t().charAt(iMo25199y) | ' ';
        if (iCharAt == 102) {
            abstractC18993a.m25211d(i10, "alse");
            z11 = false;
        } else {
            if (iCharAt != 116) {
                AbstractC18993a.m25205r(abstractC18993a, "Expected valid boolean literal prefix, but had '" + abstractC18993a.m25216l() + '\'', 0, null, 6);
                throw null;
            }
            abstractC18993a.m25211d(i10, "rue");
            z11 = true;
        }
        if (!z10) {
            return z11;
        }
        if (abstractC18993a.f60892a == abstractC18993a.mo25197t().length()) {
            AbstractC18993a.m25205r(abstractC18993a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC18993a.mo25197t().charAt(abstractC18993a.f60892a) == '\"') {
            abstractC18993a.f60892a++;
            return z11;
        }
        AbstractC18993a.m25205r(abstractC18993a, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e */
    public final InterfaceC18338a mo24117e(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        AbstractC18808c abstractC18808c = this.f60868b;
        EnumC18994a0 enumC18994a0M25229b = C18996b0.m25229b(descriptor, abstractC18808c);
        AbstractC18993a abstractC18993a = this.f60870d;
        C18970C c18970c = abstractC18993a.f60893b;
        int i10 = c18970c.f60828c + 1;
        c18970c.f60828c = i10;
        Object[] objArr = c18970c.f60826a;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            c18970c.f60826a = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(c18970c.f60827b, i11);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            c18970c.f60827b = iArrCopyOf;
        }
        c18970c.f60826a[i10] = descriptor;
        abstractC18993a.mo25195h(enumC18994a0M25229b.begin);
        if (abstractC18993a.m25222w() == 4) {
            AbstractC18993a.m25205r(abstractC18993a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i12 = b.f60877a[enumC18994a0M25229b.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            return new C18987U(this.f60868b, enumC18994a0M25229b, abstractC18993a, descriptor, this.f60873g);
        }
        if (this.f60869c == enumC18994a0M25229b && abstractC18808c.f60460a.f60485e) {
            return this;
        }
        return new C18987U(this.f60868b, enumC18994a0M25229b, abstractC18993a, descriptor, this.f60873g);
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e0 */
    public final char mo1941e0() {
        AbstractC18993a abstractC18993a = this.f60870d;
        String strM25216l = abstractC18993a.m25216l();
        if (strM25216l.length() == 1) {
            return strM25216l.charAt(0);
        }
        AbstractC18993a.m25205r(abstractC18993a, C2462J.m3878c('\'', "Expected single char, but got '", strM25216l), 0, null, 6);
        throw null;
    }

    @Override // p660gk.InterfaceC18816k
    /* JADX INFO: renamed from: g */
    public final AbstractC18808c mo25058g() {
        return this.f60868b;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: i0 */
    public final <T> T mo1946i0(InterfaceC18177e descriptor, int i10, InterfaceC10090b<? extends T> deserializer, T t9) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(deserializer, "deserializer");
        boolean z10 = this.f60869c == EnumC18994a0.MAP && (i10 & 1) == 0;
        C18970C c18970c = this.f60870d.f60893b;
        if (z10) {
            int[] iArr = c18970c.f60827b;
            int i11 = c18970c.f60828c;
            if (iArr[i11] == -2) {
                c18970c.f60826a[i11] = C18970C.a.f60829a;
            }
        }
        T t10 = (T) super.mo1946i0(descriptor, i10, deserializer, t9);
        if (z10) {
            int[] iArr2 = c18970c.f60827b;
            int i12 = c18970c.f60828c;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                c18970c.f60828c = i13;
                Object[] objArr = c18970c.f60826a;
                if (i13 == objArr.length) {
                    int i14 = i13 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
                    C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                    c18970c.f60826a = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf(c18970c.f60827b, i14);
                    C19981l.m26524f(iArrCopyOf, "copyOf(...)");
                    c18970c.f60827b = iArrCopyOf;
                }
            }
            Object[] objArr2 = c18970c.f60826a;
            int i15 = c18970c.f60828c;
            objArr2[i15] = t10;
            c18970c.f60827b[i15] = -2;
        }
        return t10;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: p0 */
    public final String mo1954p0() {
        C18814i c18814i = this.f60874h;
        AbstractC18993a abstractC18993a = this.f60870d;
        return c18814i.f60483c ? abstractC18993a.m25217m() : abstractC18993a.m25214j();
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: s0 */
    public final InterfaceC18340c mo1958s0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return C18989W.m25201a(descriptor) ? new C19014t(this.f60870d, this.f60868b) : this;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: t0 */
    public final boolean mo24120t0() {
        C19016v c19016v = this.f60875j;
        return ((c19016v != null ? c19016v.f60937b : false) || this.f60870d.m25208C(true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0296 A[EDGE_INSN: B:146:0x0296->B:176:0x02e9 BREAK  A[LOOP:2: B:129:0x0234->B:203:?]] */
    /* JADX WARN: Code duplicated, block: B:196:0x0218 A[EDGE_INSN: B:196:0x0218->B:123:0x0218 BREAK  A[LOOP:1: B:89:0x0184->B:94:0x0195], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0195 A[SYNTHETIC] */
    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: v0 */
    public final int mo24451v0(InterfaceC18177e descriptor) {
        int i10;
        boolean z10;
        char c10;
        String strM25223x;
        C19981l.m26525g(descriptor, "descriptor");
        int[] iArr = b.f60877a;
        EnumC18994a0 enumC18994a0 = this.f60869c;
        int i11 = iArr[enumC18994a0.ordinal()];
        AbstractC18993a abstractC18993a = this.f60870d;
        boolean z11 = true;
        int i12 = -1;
        boolean zM25207B = false;
        int i13 = 0;
        zM25207B = false;
        char c11 = ':';
        AbstractC18808c abstractC18808c = this.f60868b;
        C18970C c18970c = abstractC18993a.f60893b;
        if (i11 == 2) {
            int i14 = this.f60872f;
            boolean z12 = i14 % 2 != 0;
            if (z12) {
                i10 = -1;
                if (i14 != -1) {
                    zM25207B = abstractC18993a.m25207B();
                }
            } else {
                i10 = -1;
                abstractC18993a.mo25195h(':');
            }
            if (abstractC18993a.mo25192c()) {
                if (z12) {
                    if (this.f60872f == i10) {
                        int i15 = abstractC18993a.f60892a;
                        if (zM25207B) {
                            AbstractC18993a.m25205r(abstractC18993a, "Unexpected leading comma", i15, null, 4);
                            throw null;
                        }
                    } else {
                        int i16 = abstractC18993a.f60892a;
                        if (!zM25207B) {
                            AbstractC18993a.m25205r(abstractC18993a, "Expected comma after the key-value pair", i16, null, 4);
                            throw null;
                        }
                    }
                }
                i12 = this.f60872f + 1;
                this.f60872f = i12;
            } else {
                if (zM25207B) {
                    C18814i c18814i = abstractC18808c.f60460a;
                    C4303q.m6513l(abstractC18993a, "object");
                    throw null;
                }
                i12 = i10;
            }
        } else if (i11 != 4) {
            boolean zM25207B2 = abstractC18993a.m25207B();
            if (abstractC18993a.mo25192c()) {
                int i17 = this.f60872f;
                if (i17 != -1 && !zM25207B2) {
                    AbstractC18993a.m25205r(abstractC18993a, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i12 = i17 + 1;
                this.f60872f = i12;
            } else if (zM25207B2) {
                C18814i c18814i2 = abstractC18808c.f60460a;
                C4303q.m6513l(abstractC18993a, "array");
                throw null;
            }
        } else {
            boolean zM25207B3 = abstractC18993a.m25207B();
            while (true) {
                boolean zMo25192c = abstractC18993a.mo25192c();
                C19016v c19016v = this.f60875j;
                if (zMo25192c) {
                    C18814i c18814i3 = this.f60874h;
                    boolean z13 = c18814i3.f60483c;
                    int i18 = i12;
                    String strM25217m = z13 ? abstractC18993a.m25217m() : abstractC18993a.mo25193e();
                    abstractC18993a.mo25195h(c11);
                    int iM25165a = C18969B.m25165a(descriptor, abstractC18808c, strM25217m);
                    if (iM25165a != -3) {
                        if (c18814i3.f60487g) {
                            boolean zMo24202i = descriptor.mo24202i(iM25165a);
                            InterfaceC18177e interfaceC18177eMo24200g = descriptor.mo24200g(iM25165a);
                            if (zMo24202i && !interfaceC18177eMo24200g.mo24195b() && abstractC18993a.m25208C(z11)) {
                                z10 = z11;
                            } else {
                                z10 = z11;
                                if (C19981l.m26521c(interfaceC18177eMo24200g.getKind(), AbstractC18181i.b.f58487a) && ((!interfaceC18177eMo24200g.mo24195b() || !abstractC18993a.m25208C(false)) && (strM25223x = abstractC18993a.m25223x(z13)) != null)) {
                                    int iM25165a2 = C18969B.m25165a(interfaceC18177eMo24200g, abstractC18808c, strM25223x);
                                    boolean z14 = (abstractC18808c.f60460a.f60485e || !interfaceC18177eMo24200g.mo24195b()) ? false : z10;
                                    if (iM25165a2 == -3 && (zMo24202i || z14)) {
                                        abstractC18993a.m25214j();
                                    }
                                }
                            }
                            zM25207B3 = abstractC18993a.m25207B();
                            z11 = false;
                        }
                        if (c19016v != null) {
                            C18579v c18579v = c19016v.f60936a;
                            if (iM25165a < 64) {
                                c18579v.f59914c |= 1 << iM25165a;
                            } else {
                                int i19 = (iM25165a >>> 6) - 1;
                                long[] jArr = c18579v.f59915d;
                                jArr[i19] = jArr[i19] | (1 << (iM25165a & 63));
                            }
                        }
                        i12 = iM25165a;
                    } else {
                        z10 = z11;
                        zM25207B3 = false;
                    }
                    if (z11) {
                        if (!C18969B.m25167c(descriptor, abstractC18808c)) {
                            a aVar = this.f60873g;
                            if (aVar == null || !C19981l.m26521c(aVar.f60876a, strM25217m)) {
                                int i20 = c18970c.f60828c;
                                int[] iArr2 = c18970c.f60827b;
                                if (iArr2[i20] == -2) {
                                    iArr2[i20] = i18;
                                    c18970c.f60828c = i20 - 1;
                                }
                                int i21 = c18970c.f60828c;
                                if (i21 != i18) {
                                    c18970c.f60828c = i21 + i18;
                                }
                                int iM2862S = C1708A.m2862S(abstractC18993a.mo25188A(0, abstractC18993a.f60892a), strM25217m, 0, 6);
                                StringBuilder sbM3869c = C2456G.m3869c("Encountered an unknown key '", iM2862S, strM25217m, "' at offset ", " at path: ");
                                sbM3869c.append(c18970c.m25169a());
                                sbM3869c.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                                sbM3869c.append((Object) C4303q.m6516o(iM2862S, abstractC18993a.mo25197t()));
                                throw new C19015u(sbM3869c.toString());
                            }
                            aVar.f60876a = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bM25222w = abstractC18993a.m25222w();
                        if (bM25222w == 8 || bM25222w == 6) {
                            while (true) {
                                byte bM25222w2 = abstractC18993a.m25222w();
                                if (bM25222w2 != z10) {
                                    if (bM25222w2 != 8) {
                                        if (bM25222w2 == 6) {
                                            c10 = 6;
                                        } else {
                                            if (bM25222w2 == 9) {
                                                if (((Number) C10083v.m14456l0(arrayList)).byteValue() != 8) {
                                                    throw C4303q.m6506e("found ] instead of } at path: " + c18970c, abstractC18993a.mo25197t(), abstractC18993a.f60892a);
                                                }
                                                C10080s.m14409M(arrayList);
                                            } else if (bM25222w2 == 7) {
                                                if (((Number) C10083v.m14456l0(arrayList)).byteValue() != 6) {
                                                    throw C4303q.m6506e("found } instead of ] at path: " + c18970c, abstractC18993a.mo25197t(), abstractC18993a.f60892a);
                                                }
                                                C10080s.m14409M(arrayList);
                                            } else if (bM25222w2 == 10) {
                                                AbstractC18993a.m25205r(abstractC18993a, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                                throw null;
                                            }
                                            c10 = 6;
                                        }
                                        abstractC18993a.mo25194f();
                                        if (arrayList.size() == 0) {
                                            break;
                                        }
                                    } else {
                                        c10 = 6;
                                    }
                                    arrayList.add(Byte.valueOf(bM25222w2));
                                    abstractC18993a.mo25194f();
                                    if (arrayList.size() == 0) {
                                        break;
                                        break;
                                    }
                                } else if (z13) {
                                    abstractC18993a.m25216l();
                                } else {
                                    abstractC18993a.mo25193e();
                                }
                                z10 = true;
                            }
                        } else {
                            abstractC18993a.m25216l();
                            c10 = 6;
                        }
                        zM25207B3 = abstractC18993a.m25207B();
                        z11 = true;
                        i12 = -1;
                    } else {
                        z11 = true;
                        i12 = -1;
                    }
                    c11 = ':';
                } else if (!zM25207B3) {
                    if (c19016v == null) {
                        i12 = -1;
                        break;
                    }
                    C18579v c18579v2 = c19016v.f60936a;
                    InterfaceC18177e interfaceC18177e = c18579v2.f59912a;
                    int iMo24197d = interfaceC18177e.mo24197d();
                    while (true) {
                        long j10 = c18579v2.f59914c;
                        long j11 = -1;
                        C19016v.a aVar2 = c18579v2.f59913b;
                        if (j10 == -1) {
                            if (iMo24197d <= 64) {
                                i12 = -1;
                                break;
                            }
                            long[] jArr2 = c18579v2.f59915d;
                            int length = jArr2.length;
                            loop3: while (true) {
                                if (i13 >= length) {
                                    i12 = -1;
                                    break;
                                }
                                int i22 = i13 + 1;
                                int i23 = i22 * 64;
                                long j12 = jArr2[i13];
                                while (true) {
                                    if (j12 != j11) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j12);
                                        j12 |= 1 << iNumberOfTrailingZeros;
                                        int i24 = iNumberOfTrailingZeros + i23;
                                        if (((Boolean) aVar2.invoke(interfaceC18177e, Integer.valueOf(i24))).booleanValue()) {
                                            jArr2[i13] = j12;
                                            i12 = i24;
                                            break;
                                        }
                                        j11 = -1;
                                    } else {
                                        jArr2[i13] = j12;
                                        i13 = i22;
                                        j11 = -1;
                                    }
                                }
                            }
                        } else {
                            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j10);
                            c18579v2.f59914c |= 1 << iNumberOfTrailingZeros2;
                            if (((Boolean) aVar2.invoke(interfaceC18177e, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                                i12 = iNumberOfTrailingZeros2;
                                break;
                            }
                        }
                    }
                } else {
                    C18814i c18814i4 = abstractC18808c.f60460a;
                    C4303q.m6513l(abstractC18993a, "object");
                    throw null;
                }
            }
        }
        if (enumC18994a0 != EnumC18994a0.MAP) {
            c18970c.f60827b[c18970c.f60828c] = i12;
        }
        return i12;
    }
}

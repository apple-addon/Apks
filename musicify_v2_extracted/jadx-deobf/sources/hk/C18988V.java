package hk;

import ai.C8537n;
import de.AbstractC18125f;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import fk.AbstractC18539b;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p295O1.C4303q;
import p569bk.InterfaceC10098j;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18814i;
import p660gk.C18818m;
import p660gk.C18819n;
import p660gk.C18830y;
import p660gk.EnumC18806a;
import p660gk.InterfaceC18821p;
import p700ik.C19249c;

/* JADX INFO: renamed from: hk.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18988V extends AbstractC18125f implements InterfaceC18821p {

    /* JADX INFO: renamed from: b */
    public final C19009o f60878b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18808c f60879c;

    /* JADX INFO: renamed from: d */
    public final EnumC18994a0 f60880d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18821p[] f60881e;

    /* JADX INFO: renamed from: f */
    public final C19249c f60882f;

    /* JADX INFO: renamed from: g */
    public final C18814i f60883g;

    /* JADX INFO: renamed from: h */
    public boolean f60884h;

    /* JADX INFO: renamed from: j */
    public String f60885j;

    /* JADX INFO: renamed from: k */
    public String f60886k;

    /* JADX INFO: renamed from: hk.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60887a;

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
            f60887a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18988V(C19009o composer, AbstractC18808c json, EnumC18994a0 enumC18994a0, InterfaceC18821p[] interfaceC18821pArr) {
        super(16);
        C19981l.m26525g(composer, "composer");
        C19981l.m26525g(json, "json");
        this.f60878b = composer;
        this.f60879c = json;
        this.f60880d = enumC18994a0;
        this.f60881e = interfaceC18821pArr;
        this.f60882f = json.f60461b;
        this.f60883g = json.f60460a;
        int iOrdinal = enumC18994a0.ordinal();
        if (interfaceC18821pArr != null) {
            InterfaceC18821p interfaceC18821p = interfaceC18821pArr[iOrdinal];
            if (interfaceC18821p == null && interfaceC18821p == this) {
                return;
            }
            interfaceC18821pArr[iOrdinal] = this;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: D0 */
    public final void mo3426D0(String value) {
        C19981l.m26525g(value, "value");
        this.f60878b.mo25244j(value);
    }

    @Override // p660gk.InterfaceC18821p
    /* JADX INFO: renamed from: E */
    public final void mo25075E(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        if (this.f60885j == null || (element instanceof C18830y)) {
            mo24454P(C18819n.f60492a, element);
        } else {
            C18985S.m25187d(element, this.f60886k);
            throw null;
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: G */
    public final void mo3427G(InterfaceC18177e enumDescriptor, int i10) {
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        mo3426D0(enumDescriptor.mo24198e(i10));
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: H */
    public final InterfaceC18341d mo3428H(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        boolean zM25201a = C18989W.m25201a(descriptor);
        EnumC18994a0 enumC18994a0 = this.f60880d;
        AbstractC18808c abstractC18808c = this.f60879c;
        C19009o c19010p = this.f60878b;
        if (zM25201a) {
            if (!(c19010p instanceof C19011q)) {
                c19010p = new C19011q(c19010p.f60927a, this.f60884h);
            }
            return new C18988V(c19010p, abstractC18808c, enumC18994a0, null);
        }
        if (descriptor.isInline() && descriptor.equals(C18818m.f60491a)) {
            if (!(c19010p instanceof C19010p)) {
                c19010p = new C19010p(c19010p.f60927a, this.f60884h);
            }
            return new C18988V(c19010p, abstractC18808c, enumC18994a0, null);
        }
        if (this.f60885j != null) {
            this.f60886k = descriptor.mo24201h();
        }
        return this;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: M0 */
    public final void mo24107M0(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        int i11 = a.f60887a[this.f60880d.ordinal()];
        boolean z10 = true;
        C19009o c19009o = this.f60878b;
        if (i11 == 1) {
            if (!c19009o.f60928b) {
                c19009o.m25239e(',');
            }
            c19009o.mo25236b();
            return;
        }
        if (i11 == 2) {
            if (c19009o.f60928b) {
                this.f60884h = true;
                c19009o.mo25236b();
                return;
            }
            if (i10 % 2 == 0) {
                c19009o.m25239e(',');
                c19009o.mo25236b();
            } else {
                c19009o.m25239e(':');
                c19009o.mo25245k();
                z10 = false;
            }
            this.f60884h = z10;
            return;
        }
        if (i11 == 3) {
            if (i10 == 0) {
                this.f60884h = true;
            }
            if (i10 == 1) {
                c19009o.m25239e(',');
                c19009o.mo25245k();
                this.f60884h = false;
                return;
            }
            return;
        }
        if (!c19009o.f60928b) {
            c19009o.m25239e(',');
        }
        c19009o.mo25236b();
        AbstractC18808c json = this.f60879c;
        C19981l.m26525g(json, "json");
        C18969B.m25168d(descriptor, json);
        mo3426D0(descriptor.mo24198e(i10));
        c19009o.m25239e(':');
        c19009o.mo25245k();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: P */
    public final <T> void mo24454P(InterfaceC10098j<? super T> serializer, T t9) {
        String strM25186c;
        C19981l.m26525g(serializer, "serializer");
        AbstractC18808c abstractC18808c = this.f60879c;
        C18814i c18814i = abstractC18808c.f60460a;
        boolean z10 = serializer instanceof AbstractC18539b;
        if (!z10) {
            int i10 = C18985S.a.f60863a[c18814i.f60490j.ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new C8537n();
                }
                AbstractC18181i kind = serializer.getDescriptor().getKind();
                strM25186c = (C19981l.m26521c(kind, AbstractC18182j.a.f58488a) || C19981l.m26521c(kind, AbstractC18182j.d.f58491a)) ? C18985S.m25186c(serializer.getDescriptor(), abstractC18808c) : null;
            }
        } else if (c18814i.f60490j != EnumC18806a.NONE) {
        }
        if (z10) {
            AbstractC18539b abstractC18539b = (AbstractC18539b) serializer;
            if (t9 == 0) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC18539b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            InterfaceC10098j<? super T> interfaceC10098jM1354e = C0744n.m1354e(abstractC18539b, this, t9);
            if (strM25186c != null) {
                C18985S.m25184a(serializer, interfaceC10098jM1354e, strM25186c);
                C18985S.m25185b(interfaceC10098jM1354e.getDescriptor().getKind());
            }
            serializer = interfaceC10098jM1354e;
        }
        if (strM25186c != null) {
            String strMo24201h = serializer.getDescriptor().mo24201h();
            this.f60885j = strM25186c;
            this.f60886k = strMo24201h;
        }
        serializer.serialize(this, t9);
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: T */
    public final void mo3432T(long j10) {
        if (this.f60884h) {
            mo3426D0(String.valueOf(j10));
        } else {
            this.f60878b.mo25241g(j10);
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: Z */
    public final <T> void mo3434Z(InterfaceC18177e descriptor, int i10, InterfaceC10098j<? super T> serializer, T t9) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(serializer, "serializer");
        if (t9 != null || this.f60883g.f60485e) {
            super.mo3434Z(descriptor, i10, serializer, t9);
        }
    }

    @Override // p627ek.InterfaceC18340c, p627ek.InterfaceC18338a, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60882f;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: b0 */
    public final void mo24116b0() {
        this.f60878b.m25242h("null");
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18338a, p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: c */
    public final void mo3436c(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        EnumC18994a0 enumC18994a0 = this.f60880d;
        if (enumC18994a0.end != 0) {
            C19009o c19009o = this.f60878b;
            c19009o.mo25246l();
            c19009o.mo25237c();
            c19009o.m25239e(enumC18994a0.end);
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: e */
    public final InterfaceC18339b mo24118e(InterfaceC18177e descriptor) {
        InterfaceC18821p interfaceC18821p;
        C19981l.m26525g(descriptor, "descriptor");
        AbstractC18808c abstractC18808c = this.f60879c;
        EnumC18994a0 enumC18994a0M25229b = C18996b0.m25229b(descriptor, abstractC18808c);
        char c10 = enumC18994a0M25229b.begin;
        C19009o c19009o = this.f60878b;
        if (c10 != 0) {
            c19009o.m25239e(c10);
            c19009o.mo25235a();
        }
        String str = this.f60885j;
        if (str != null) {
            String strMo24201h = this.f60886k;
            if (strMo24201h == null) {
                strMo24201h = descriptor.mo24201h();
            }
            c19009o.mo25236b();
            mo3426D0(str);
            c19009o.m25239e(':');
            c19009o.mo25245k();
            mo3426D0(strMo24201h);
            this.f60885j = null;
            this.f60886k = null;
        }
        if (this.f60880d == enumC18994a0M25229b) {
            return this;
        }
        InterfaceC18821p[] interfaceC18821pArr = this.f60881e;
        return (interfaceC18821pArr == null || (interfaceC18821p = interfaceC18821pArr[enumC18994a0M25229b.ordinal()]) == null) ? new C18988V(c19009o, abstractC18808c, enumC18994a0M25229b, interfaceC18821pArr) : interfaceC18821p;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: f0 */
    public final void mo3439f0(short s10) {
        if (this.f60884h) {
            mo3426D0(String.valueOf((int) s10));
        } else {
            this.f60878b.mo25243i(s10);
        }
    }

    @Override // p660gk.InterfaceC18821p
    /* JADX INFO: renamed from: g */
    public final AbstractC18808c mo25076g() {
        return this.f60879c;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: h0 */
    public final void mo3441h0(boolean z10) {
        if (this.f60884h) {
            mo3426D0(String.valueOf(z10));
        } else {
            this.f60878b.f60927a.m25177b(String.valueOf(z10));
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: k0 */
    public final void mo3446k0(float f10) {
        boolean z10 = this.f60884h;
        C19009o c19009o = this.f60878b;
        if (z10) {
            mo3426D0(String.valueOf(f10));
        } else {
            c19009o.f60927a.m25177b(String.valueOf(f10));
        }
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            throw C4303q.m6503b(c19009o.f60927a.toString(), Float.valueOf(f10));
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: l0 */
    public final void mo3448l0(char c10) {
        mo3426D0(String.valueOf(c10));
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: r */
    public final void mo3455r(double d10) {
        boolean z10 = this.f60884h;
        C19009o c19009o = this.f60878b;
        if (z10) {
            mo3426D0(String.valueOf(d10));
        } else {
            c19009o.f60927a.m25177b(String.valueOf(d10));
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw C4303q.m6503b(c19009o.f60927a.toString(), Double.valueOf(d10));
        }
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: u0 */
    public final boolean mo24452u0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return this.f60883g.f60481a;
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: w */
    public final void mo3459w(byte b10) {
        if (this.f60884h) {
            mo3426D0(String.valueOf((int) b10));
        } else {
            this.f60878b.mo25238d(b10);
        }
    }

    @Override // de.AbstractC18125f, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: x0 */
    public final void mo3461x0(int i10) {
        if (this.f60884h) {
            mo3426D0(String.valueOf(i10));
        } else {
            this.f60878b.mo25240f(i10);
        }
    }
}

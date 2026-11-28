package p168Hi;

import dj.C18167f;
import java.util.Collections;
import java.util.List;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p150H.C1808h0;
import p659gj.C18789h;
import p738kj.C19955d;
import p782nj.C20904s;
import p782nj.InterfaceC20897l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23578g0;
import p903uj.C23586k0;
import p918vj.AbstractC23843g;
import tj.C23360c;
import tj.InterfaceC23366i;

/* JADX INFO: renamed from: Hi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2008d extends AbstractC1986J {

    /* JADX INFO: renamed from: a */
    public final C18167f f6545a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23366i<AbstractC23547H> f6546b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23366i<InterfaceC20897l> f6547c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i<InterfaceC1127X> f6548d;

    public AbstractC2008d(C23360c c23360c, C18167f c18167f) {
        if (c23360c == null) {
            m3330u(0);
            throw null;
        }
        if (c18167f == null) {
            m3330u(1);
            throw null;
        }
        this.f6545a = c18167f;
        this.f6546b = new C23360c.h(c23360c, new C1808h0(this, 1));
        this.f6547c = new C23360c.h(c23360c, new C2004b(this, 0));
        this.f6548d = new C23360c.h(c23360c, new C2006c(this, 0));
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3330u(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1891b(this, d10);
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: H0 */
    public final InterfaceC1127X mo1867H0() {
        InterfaceC1127X interfaceC1127XInvoke = this.f6548d.invoke();
        if (interfaceC1127XInvoke != null) {
            return interfaceC1127XInvoke;
        }
        m3330u(5);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: K */
    public final InterfaceC20897l mo1868K(AbstractC23578g0 abstractC23578g0) {
        InterfaceC20897l interfaceC20897lMo3287o = mo3287o(abstractC23578g0, C19955d.m26455i(C18789h.m24928d(this)));
        if (interfaceC20897lMo3287o != null) {
            return interfaceC20897lMo3287o;
        }
        m3330u(16);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: S */
    public InterfaceC20897l mo1869S() {
        InterfaceC20897l interfaceC20897lInvoke = this.f6547c.invoke();
        if (interfaceC20897lInvoke != null) {
            return interfaceC20897lInvoke;
        }
        m3330u(4);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: W */
    public InterfaceC20897l mo1870W() {
        InterfaceC20897l interfaceC20897lMo1233t = mo1233t(C19955d.m26455i(C18789h.m24928d(this)));
        if (interfaceC20897lMo1233t != null) {
            return interfaceC20897lMo1233t;
        }
        m3330u(17);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e
    /* JADX INFO: renamed from: Y */
    public List<InterfaceC1127X> mo1871Y() {
        List<InterfaceC1127X> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3330u(6);
        throw null;
    }

    @Override // p168Hi.AbstractC1986J, p106Ei.InterfaceC1138e, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1144h mo1846a() {
        return this;
    }

    @Override // p106Ei.InterfaceC1150k
    public final C18167f getName() {
        C18167f c18167f = this.f6545a;
        if (c18167f != null) {
            return c18167f;
        }
        m3330u(2);
        throw null;
    }

    @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: m */
    public final AbstractC23547H mo1865m() {
        AbstractC23547H abstractC23547HInvoke = this.f6546b.invoke();
        if (abstractC23547HInvoke != null) {
            return abstractC23547HInvoke;
        }
        m3330u(20);
        throw null;
    }

    @Override // p168Hi.AbstractC1986J
    /* JADX INFO: renamed from: o */
    public InterfaceC20897l mo3287o(AbstractC23578g0 abstractC23578g0, AbstractC23843g abstractC23843g) {
        if (abstractC23843g == null) {
            m3330u(11);
            throw null;
        }
        if (!abstractC23578g0.mo25163e()) {
            return new C20904s(mo1233t(abstractC23843g), C23586k0.m29936e(abstractC23578g0));
        }
        InterfaceC20897l interfaceC20897lMo1233t = mo1233t(abstractC23843g);
        if (interfaceC20897lMo1233t != null) {
            return interfaceC20897lMo1233t;
        }
        m3330u(12);
        throw null;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC1138e mo1847b(C23586k0 c23586k0) {
        if (c23586k0 != null) {
            return c23586k0.f78818a.mo25163e() ? this : new C1985I(this, c23586k0);
        }
        m3330u(18);
        throw null;
    }

    @Override // p168Hi.AbstractC1986J, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1150k mo1846a() {
        return this;
    }

    @Override // p168Hi.AbstractC1986J, p106Ei.InterfaceC1138e, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1138e mo1846a() {
        return this;
    }
}

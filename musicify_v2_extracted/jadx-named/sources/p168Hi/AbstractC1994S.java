package p168Hi;

import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1123T;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Hi.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1994S extends AbstractC2028t implements InterfaceC1123T {

    /* JADX INFO: renamed from: e */
    public boolean f6483e;

    /* JADX INFO: renamed from: f */
    public final boolean f6484f;

    /* JADX INFO: renamed from: g */
    public final EnumC1106B f6485g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1124U f6486h;

    /* JADX INFO: renamed from: j */
    public final boolean f6487j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC1132b.a f6488k;

    /* JADX INFO: renamed from: l */
    public AbstractC1164r f6489l;

    /* JADX INFO: renamed from: x */
    public InterfaceC1168v f6490x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1994S(EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g, C18167f c18167f, boolean z10, boolean z11, boolean z12, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        super(interfaceC1124U.mo1223d(), interfaceC1441g, c18167f, interfaceC1133b0);
        if (enumC1106B == null) {
            m3293I0(0);
            throw null;
        }
        if (abstractC1164r == null) {
            m3293I0(1);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3293I0(3);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3293I0(5);
            throw null;
        }
        this.f6490x = null;
        this.f6485g = enumC1106B;
        this.f6489l = abstractC1164r;
        this.f6486h = interfaceC1124U;
        this.f6483e = z10;
        this.f6484f = z11;
        this.f6487j = z12;
        this.f6488k = aVar;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3293I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: B0 */
    public final boolean mo1967B0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: C0 */
    public final void mo1859C0(Collection<? extends InterfaceC1132b> collection) {
        if (collection != null) {
            return;
        }
        m3293I0(16);
        throw null;
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: D */
    public final boolean mo1241D() {
        return false;
    }

    @Override // p106Ei.InterfaceC1132b
    /* JADX INFO: renamed from: E */
    public final InterfaceC1132b mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, InterfaceC1132b.a aVar) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: E0 */
    public final boolean mo1968E0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: L */
    public final InterfaceC1127X mo1852L() {
        return mo1843V().mo1852L();
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: M0 */
    public abstract InterfaceC1123T mo1846a();

    /* JADX INFO: renamed from: N0 */
    public final ArrayList m3295N0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        Iterator<? extends InterfaceC1132b> it = mo1843V().mo1857k().iterator();
        while (it.hasNext()) {
            InterfaceC1124U interfaceC1124U = (InterfaceC1124U) it.next();
            InterfaceC1150k getter = z10 ? interfaceC1124U.getGetter() : interfaceC1124U.mo1848e();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: O */
    public final InterfaceC1127X mo1853O() {
        return mo1843V().mo1853O();
    }

    @Override // p106Ei.InterfaceC1123T
    /* JADX INFO: renamed from: V */
    public final InterfaceC1124U mo1843V() {
        InterfaceC1124U interfaceC1124U = this.f6486h;
        if (interfaceC1124U != null) {
            return interfaceC1124U;
        }
        m3293I0(13);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return false;
    }

    @Override // p106Ei.InterfaceC1168v, p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final InterfaceC1168v mo1847b(C23586k0 c23586k0) {
        if (c23586k0 != null) {
            return this;
        }
        m3293I0(7);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1854e0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g0 */
    public final <V> V mo1856g0(InterfaceC1130a.a<V> aVar) {
        return null;
    }

    @Override // p106Ei.InterfaceC1132b
    public final InterfaceC1132b.a getKind() {
        InterfaceC1132b.a aVar = this.f6488k;
        if (aVar != null) {
            return aVar;
        }
        m3293I0(6);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    public final List<InterfaceC1143g0> getTypeParameters() {
        List<InterfaceC1143g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3293I0(9);
        throw null;
    }

    @Override // p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        AbstractC1164r abstractC1164r = this.f6489l;
        if (abstractC1164r != null) {
            return abstractC1164r;
        }
        m3293I0(11);
        throw null;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return this.f6484f;
    }

    @Override // p106Ei.InterfaceC1168v
    public final boolean isInfix() {
        return false;
    }

    @Override // p106Ei.InterfaceC1168v
    public final boolean isInline() {
        return this.f6487j;
    }

    @Override // p106Ei.InterfaceC1168v
    public final boolean isOperator() {
        return false;
    }

    @Override // p106Ei.InterfaceC1168v
    public final boolean isSuspend() {
        return false;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: p */
    public final EnumC1106B mo1231p() {
        EnumC1106B enumC1106B = this.f6485g;
        if (enumC1106B != null) {
            return enumC1106B;
        }
        m3293I0(10);
        throw null;
    }

    @Override // p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: q0 */
    public final InterfaceC1168v mo1970q0() {
        return this.f6490x;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: w0 */
    public final List<InterfaceC1127X> mo1858w0() {
        List<InterfaceC1127X> listMo1858w0 = mo1843V().mo1858w0();
        if (listMo1858w0 != null) {
            return listMo1858w0;
        }
        m3293I0(14);
        throw null;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC1152l mo1847b(C23586k0 c23586k0) {
        mo1847b(c23586k0);
        return this;
    }
}

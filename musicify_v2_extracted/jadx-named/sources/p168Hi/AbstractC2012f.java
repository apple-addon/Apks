package p168Hi;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p804oj.C21253i;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: Hi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2012f extends AbstractC2027s implements InterfaceC1127X {
    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3333I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1896h(this, d10);
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: L */
    public final InterfaceC1127X mo1852L() {
        return null;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: O */
    public final InterfaceC1127X mo1853O() {
        return null;
    }

    @Override // p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1130a mo1846a() {
        return this;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1854e0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1157n0> mo1855g() {
        List<InterfaceC1157n0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3333I0(7);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    public final AbstractC23607z getReturnType() {
        return getType();
    }

    @Override // p106Ei.InterfaceC1155m0
    public final AbstractC23607z getType() {
        AbstractC23607z type = getValue().getType();
        if (type != null) {
            return type;
        }
        m3333I0(6);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    public final List<InterfaceC1143g0> getTypeParameters() {
        List<InterfaceC1143g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3333I0(5);
        throw null;
    }

    @Override // p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        C1162q.i iVar = C1162q.f3465f;
        if (iVar != null) {
            return iVar;
        }
        m3333I0(9);
        throw null;
    }

    @Override // p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        return InterfaceC1133b0.f3439a;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<? extends InterfaceC1130a> mo1857k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m3333I0(8);
        throw null;
    }

    @Override // p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1150k mo1846a() {
        return this;
    }

    @Override // p106Ei.InterfaceC1137d0
    /* JADX INFO: renamed from: b */
    public final AbstractC2012f mo1847b(C23586k0 c23586k0) {
        if (c23586k0 == null) {
            m3333I0(3);
            throw null;
        }
        if (!c23586k0.f78818a.mo25163e()) {
            AbstractC23607z abstractC23607zM29941j = mo1223d() instanceof InterfaceC1138e ? c23586k0.m29941j(getType(), EnumC23596p0.OUT_VARIANCE) : c23586k0.m29941j(getType(), EnumC23596p0.INVARIANT);
            if (abstractC23607zM29941j == null) {
                return null;
            }
            if (abstractC23607zM29941j != getType()) {
                return new C1998W(mo1223d(), new C21253i(abstractC23607zM29941j, null), getAnnotations());
            }
        }
        return this;
    }
}

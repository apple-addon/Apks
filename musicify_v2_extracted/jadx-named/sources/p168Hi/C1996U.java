package p168Hi;

import dj.C18167f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1125V;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Hi.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1996U extends AbstractC1994S implements InterfaceC1125V {

    /* JADX INFO: renamed from: H */
    public final InterfaceC1125V f6520H;

    /* JADX INFO: renamed from: y */
    public AbstractC23607z f6521y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1996U(InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, boolean z10, boolean z11, boolean z12, InterfaceC1132b.a aVar, InterfaceC1125V interfaceC1125V, InterfaceC1133b0 interfaceC1133b0) {
        super(enumC1106B, abstractC1164r, interfaceC1124U, interfaceC1441g, C18167f.m24184q("<get-" + interfaceC1124U.getName() + ">"), z10, z11, z12, aVar, interfaceC1133b0);
        if (interfaceC1441g == null) {
            m3305I0(1);
            throw null;
        }
        if (enumC1106B == null) {
            m3305I0(2);
            throw null;
        }
        if (abstractC1164r == null) {
            m3305I0(3);
            throw null;
        }
        if (aVar == null) {
            m3305I0(4);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3305I0(5);
            throw null;
        }
        this.f6520H = interfaceC1125V != null ? interfaceC1125V : this;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3305I0(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1898j(this, d10);
    }

    @Override // p168Hi.AbstractC1994S, p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final InterfaceC1125V mo1846a() {
        InterfaceC1125V interfaceC1125V = this.f6520H;
        if (interfaceC1125V != null) {
            return interfaceC1125V;
        }
        m3305I0(8);
        throw null;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m3307P0(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            abstractC23607z = mo1843V().getType();
        }
        this.f6521y = abstractC23607z;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1157n0> mo1855g() {
        List<InterfaceC1157n0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m3305I0(7);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    public final AbstractC23607z getReturnType() {
        return this.f6521y;
    }

    @Override // p106Ei.InterfaceC1132b, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<? extends InterfaceC1125V> mo1857k() {
        return m3295N0(true);
    }
}

package p168Hi;

import dj.C18167f;
import dj.C18169h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p738kj.C19955d;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Hi.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1997V extends AbstractC1994S implements InterfaceC1126W {

    /* JADX INFO: renamed from: H */
    public final InterfaceC1126W f6522H;

    /* JADX INFO: renamed from: y */
    public InterfaceC1157n0 f6523y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1997V(InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, boolean z10, boolean z11, boolean z12, InterfaceC1132b.a aVar, InterfaceC1126W interfaceC1126W, InterfaceC1133b0 interfaceC1133b0) {
        super(enumC1106B, abstractC1164r, interfaceC1124U, interfaceC1441g, C18167f.m24184q("<set-" + interfaceC1124U.getName() + ">"), z10, z11, z12, aVar, interfaceC1133b0);
        if (interfaceC1441g == null) {
            m3308I0(1);
            throw null;
        }
        if (enumC1106B == null) {
            m3308I0(2);
            throw null;
        }
        if (abstractC1164r == null) {
            m3308I0(3);
            throw null;
        }
        if (aVar == null) {
            m3308I0(4);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3308I0(5);
            throw null;
        }
        this.f6522H = interfaceC1126W != null ? interfaceC1126W : this;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3308I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: O0 */
    public static C2011e0 m3309O0(C1997V c1997v, AbstractC23607z abstractC23607z, InterfaceC1441g interfaceC1441g) {
        if (abstractC23607z == null) {
            m3308I0(8);
            throw null;
        }
        if (interfaceC1441g != null) {
            return new C2011e0(c1997v, null, 0, interfaceC1441g, C18169h.f58424g, abstractC23607z, false, false, false, null, InterfaceC1133b0.f3439a);
        }
        m3308I0(9);
        throw null;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1903o(this, d10);
    }

    @Override // p168Hi.AbstractC1994S, p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final InterfaceC1126W mo1846a() {
        InterfaceC1126W interfaceC1126W = this.f6522H;
        if (interfaceC1126W != null) {
            return interfaceC1126W;
        }
        m3308I0(13);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1157n0> mo1855g() {
        InterfaceC1157n0 interfaceC1157n0 = this.f6523y;
        if (interfaceC1157n0 == null) {
            throw new IllegalStateException();
        }
        List<InterfaceC1157n0> listSingletonList = Collections.singletonList(interfaceC1157n0);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        m3308I0(11);
        throw null;
    }

    @Override // p106Ei.InterfaceC1130a
    public final AbstractC23607z getReturnType() {
        return C19955d.m26451e(this).m790x();
    }

    @Override // p106Ei.InterfaceC1132b, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    public final Collection<? extends InterfaceC1126W> mo1857k() {
        return m3295N0(false);
    }
}

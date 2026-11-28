package p168Hi;

import dj.C18167f;
import dj.C18169h;
import p019Aj.AbstractC0144C;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p804oj.InterfaceC21250f;

/* JADX INFO: renamed from: Hi.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1998W extends AbstractC2012f {

    /* JADX INFO: renamed from: c */
    public final InterfaceC1150k f6524c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0144C f6525d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1998W(InterfaceC1150k interfaceC1150k, AbstractC0144C abstractC0144C, InterfaceC1441g interfaceC1441g) {
        this(interfaceC1150k, abstractC0144C, interfaceC1441g, C18169h.f58421d);
        if (interfaceC1150k == null) {
            m3311I0(0);
            throw null;
        }
        if (interfaceC1441g != null) {
        } else {
            m3311I0(2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m3311I0(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        InterfaceC1150k interfaceC1150k = this.f6524c;
        if (interfaceC1150k != null) {
            return interfaceC1150k;
        }
        m3311I0(8);
        throw null;
    }

    @Override // p106Ei.InterfaceC1127X
    public final InterfaceC21250f getValue() {
        AbstractC0144C abstractC0144C = this.f6525d;
        if (abstractC0144C != null) {
            return abstractC0144C;
        }
        m3311I0(7);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1998W(InterfaceC1150k interfaceC1150k, AbstractC0144C abstractC0144C, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        super(interfaceC1441g, c18167f);
        if (interfaceC1150k == null) {
            m3311I0(3);
            throw null;
        }
        if (interfaceC1441g == null) {
            m3311I0(5);
            throw null;
        }
        if (c18167f != null) {
            this.f6524c = interfaceC1150k;
            this.f6525d = abstractC0144C;
            return;
        }
        m3311I0(6);
        throw null;
    }
}

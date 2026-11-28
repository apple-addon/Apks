package p168Hi;

import dj.C18167f;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2024p extends AbstractC2008d {

    /* JADX INFO: renamed from: e */
    public final InterfaceC1150k f6588e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1133b0 f6589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2024p(C23360c c23360c, InterfaceC1150k interfaceC1150k, C18167f c18167f, InterfaceC1133b0 interfaceC1133b0) {
        super(c23360c, c18167f);
        if (c23360c == null) {
            m3352u(0);
            throw null;
        }
        if (interfaceC1150k == null) {
            m3352u(1);
            throw null;
        }
        if (c18167f == null) {
            m3352u(2);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m3352u(3);
            throw null;
        }
        this.f6588e = interfaceC1150k;
        this.f6589f = interfaceC1133b0;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m3352u(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        InterfaceC1150k interfaceC1150k = this.f6588e;
        if (interfaceC1150k != null) {
            return interfaceC1150k;
        }
        m3352u(4);
        throw null;
    }

    @Override // p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        InterfaceC1133b0 interfaceC1133b0 = this.f6589f;
        if (interfaceC1133b0 != null) {
            return interfaceC1133b0;
        }
        m3352u(5);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }
}

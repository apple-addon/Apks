package p127Fi;

import dj.C18164c;
import dj.C18167f;
import fj.AbstractC18496n;
import java.util.Map;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p699ij.AbstractC19227g;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p938wj.C24724l;

/* JADX INFO: renamed from: Fi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1437c implements InterfaceC1436b {

    /* JADX INFO: renamed from: a */
    public final AbstractC23547H f4458a;

    /* JADX INFO: renamed from: b */
    public final Map<C18167f, AbstractC19227g<?>> f4459b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1133b0 f4460c;

    public C1437c(AbstractC23547H abstractC23547H, Map map, InterfaceC1133b0 interfaceC1133b0) {
        if (abstractC23547H == null) {
            m2475d(0);
            throw null;
        }
        if (map == null) {
            m2475d(1);
            throw null;
        }
        this.f4458a = abstractC23547H;
        this.f4459b = map;
        this.f4460c = interfaceC1133b0;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m2475d(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: a */
    public final Map<C18167f, AbstractC19227g<?>> mo2472a() {
        Map<C18167f, AbstractC19227g<?>> map = this.f4459b;
        if (map != null) {
            return map;
        }
        m2475d(4);
        throw null;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: c */
    public final C18164c mo2473c() {
        InterfaceC1138e interfaceC1138eM26450d = C19955d.m26450d(this);
        if (interfaceC1138eM26450d != null) {
            if (C24724l.m30719f(interfaceC1138eM26450d)) {
                interfaceC1138eM26450d = null;
            }
            if (interfaceC1138eM26450d != null) {
                return C19955d.m26449c(interfaceC1138eM26450d);
            }
        }
        return null;
    }

    @Override // p127Fi.InterfaceC1436b
    public final AbstractC23607z getType() {
        AbstractC23547H abstractC23547H = this.f4458a;
        if (abstractC23547H != null) {
            return abstractC23547H;
        }
        m2475d(3);
        throw null;
    }

    @Override // p127Fi.InterfaceC1436b
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo2474h() {
        InterfaceC1133b0 interfaceC1133b0 = this.f4460c;
        if (interfaceC1133b0 != null) {
            return interfaceC1133b0;
        }
        m2475d(5);
        throw null;
    }

    public final String toString() {
        return AbstractC18496n.f59737a.m24698x(this, null);
    }
}

package p903uj;

import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23576f0 extends AbstractC23574e0 {

    /* JADX INFO: renamed from: a */
    public final EnumC23596p0 f78806a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23607z f78807b;

    public C23576f0(AbstractC23607z abstractC23607z, EnumC23596p0 enumC23596p0) {
        if (enumC23596p0 == null) {
            m29924d(0);
            throw null;
        }
        if (abstractC23607z == null) {
            m29924d(1);
            throw null;
        }
        this.f78806a = enumC23596p0;
        this.f78807b = abstractC23607z;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m29924d(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p903uj.InterfaceC23572d0
    /* JADX INFO: renamed from: a */
    public final InterfaceC23572d0 mo29881a(AbstractC23843g abstractC23843g) {
        if (abstractC23843g != null) {
            return new C23576f0(abstractC23843g.mo29925c(this.f78807b), this.f78806a);
        }
        m29924d(6);
        throw null;
    }

    @Override // p903uj.InterfaceC23572d0
    /* JADX INFO: renamed from: b */
    public final boolean mo29882b() {
        return false;
    }

    @Override // p903uj.InterfaceC23572d0
    /* JADX INFO: renamed from: c */
    public final EnumC23596p0 mo29883c() {
        EnumC23596p0 enumC23596p0 = this.f78806a;
        if (enumC23596p0 != null) {
            return enumC23596p0;
        }
        m29924d(4);
        throw null;
    }

    @Override // p903uj.InterfaceC23572d0
    public final AbstractC23607z getType() {
        AbstractC23607z abstractC23607z = this.f78807b;
        if (abstractC23607z != null) {
            return abstractC23607z;
        }
        m29924d(5);
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23576f0(AbstractC23607z abstractC23607z) {
        this(abstractC23607z, EnumC23596p0.INVARIANT);
        if (abstractC23607z != null) {
        } else {
            m29924d(2);
            throw null;
        }
    }
}

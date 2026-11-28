package Ad;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends p303od.g implements p303od.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f433k = m.f439g;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p303od.g f434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p303od.g[] f435h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f436j;

    public l(Class<?> cls, m mVar, p303od.g gVar, p303od.g[] gVarArr, int i10, Object obj, Object obj2, boolean z10) {
        super(cls, i10, obj, obj2, z10);
        this.f436j = mVar == null ? f433k : mVar;
        this.f434g = gVar;
        this.f435h = gVarArr;
    }

    public static void H1(Class cls, StringBuilder sb2) {
        if (!cls.isPrimitive()) {
            sb2.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = name.charAt(i10);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb2.append(cCharAt);
            }
            return;
        }
        if (cls == Boolean.TYPE) {
            sb2.append('Z');
            return;
        }
        if (cls == Byte.TYPE) {
            sb2.append('B');
            return;
        }
        if (cls == Short.TYPE) {
            sb2.append('S');
            return;
        }
        if (cls == Character.TYPE) {
            sb2.append('C');
            return;
        }
        if (cls == Integer.TYPE) {
            sb2.append('I');
            return;
        }
        if (cls == Long.TYPE) {
            sb2.append('J');
            return;
        }
        if (cls == Float.TYPE) {
            sb2.append('F');
        } else if (cls == Double.TYPE) {
            sb2.append('D');
        } else {
            if (cls != Void.TYPE) {
                throw new IllegalStateException("Unrecognized primitive type: ".concat(cls.getName()));
            }
            sb2.append('V');
        }
    }

    @Override // p303od.k
    public final void F(com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
        fVar.o0(I1());
    }

    public String I1() {
        return this.f67370b.getName();
    }

    @Override // p082de.AbstractC4927f
    public final String f1() {
        return I1();
    }

    @Override // p303od.g
    public final p303od.g h1(int i10) {
        m mVar = this.f436j;
        if (i10 < 0) {
            mVar.getClass();
            return null;
        }
        p303od.g[] gVarArr = mVar.f441b;
        if (i10 >= gVarArr.length) {
            return null;
        }
        return gVarArr[i10];
    }

    @Override // p303od.g
    public final int i1() {
        return this.f436j.f441b.length;
    }

    @Override // p303od.g
    public final p303od.g j1(Class<?> cls) {
        p303od.g gVarJ1;
        p303od.g[] gVarArr;
        if (cls == this.f67370b) {
            return this;
        }
        if (cls.isInterface() && (gVarArr = this.f435h) != null) {
            for (p303od.g gVar : gVarArr) {
                p303od.g gVarJ2 = gVar.j1(cls);
                if (gVarJ2 != null) {
                    return gVarJ2;
                }
            }
        }
        p303od.g gVar2 = this.f434g;
        if (gVar2 == null || (gVarJ1 = gVar2.j1(cls)) == null) {
            return null;
        }
        return gVarJ1;
    }

    @Override // p303od.g
    public m k1() {
        return this.f436j;
    }

    @Override // p303od.g
    public final List<p303od.g> n1() {
        p303od.g[] gVarArr = this.f435h;
        if (gVarArr == null) {
            return Collections.EMPTY_LIST;
        }
        int length = gVarArr.length;
        if (length != 0) {
            return length != 1 ? Arrays.asList(gVarArr) : Collections.singletonList(gVarArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    @Override // p303od.k
    public final void q0(com.fasterxml.jackson.core.f fVar, w wVar, p440vd.d dVar) throws IOException {
        p264md.a aVar = new p264md.a(this, com.fasterxml.jackson.core.k.VALUE_STRING);
        dVar.e(fVar, aVar);
        F(fVar, wVar);
        dVar.f(fVar, aVar);
    }

    @Override // p303od.g
    public p303od.g r1() {
        return this.f434g;
    }
}

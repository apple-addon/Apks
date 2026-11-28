package p035Bd;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import p715jd.C19501e;
import p832qd.AbstractC22801f;

/* JADX INFO: renamed from: Bd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0360i implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final Class<Enum<?>> f1236a;

    /* JADX INFO: renamed from: b */
    public final C19501e[] f1237b;

    public C0360i(Class<Enum<?>> cls, C19501e[] c19501eArr) {
        this.f1236a = cls;
        cls.getEnumConstants();
        this.f1237b = c19501eArr;
    }

    /* JADX INFO: renamed from: a */
    public static C0360i m598a(AbstractC22801f<?> abstractC22801f, Class<Enum<?>> cls) {
        Annotation[] annotationArr = C0358g.f1227a;
        Class<Enum<?>> superclass = cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
        Enum<?>[] enumConstants = superclass.getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class ".concat(cls.getName()));
        }
        String[] strArrMo27910f = abstractC22801f.m29121c().mo27910f(superclass, enumConstants, new String[enumConstants.length]);
        C19501e[] c19501eArr = new C19501e[enumConstants.length];
        int length = enumConstants.length;
        for (int i10 = 0; i10 < length; i10++) {
            Enum<?> r10 = enumConstants[i10];
            String strName = strArrMo27910f[i10];
            if (strName == null) {
                strName = r10.name();
            }
            c19501eArr[r10.ordinal()] = new C19501e(strName);
        }
        return new C0360i(cls, c19501eArr);
    }
}

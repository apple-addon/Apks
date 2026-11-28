package Bd;

import java.io.Serializable;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<Enum<?>> f1254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p205jd.e[] f1255b;

    public i(Class<Enum<?>> cls, p205jd.e[] eVarArr) {
        this.f1254a = cls;
        cls.getEnumConstants();
        this.f1255b = eVarArr;
    }

    public static i a(p342qd.f<?> fVar, Class<Enum<?>> cls) {
        Annotation[] annotationArr = g.f1245a;
        Class<Enum<?>> superclass = cls.getSuperclass() != Enum.class ? cls.getSuperclass() : cls;
        Enum<?>[] enumConstants = superclass.getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class ".concat(cls.getName()));
        }
        String[] strArrF = fVar.c().f(superclass, enumConstants, new String[enumConstants.length]);
        p205jd.e[] eVarArr = new p205jd.e[enumConstants.length];
        int length = enumConstants.length;
        for (int i10 = 0; i10 < length; i10++) {
            Enum<?> r10 = enumConstants[i10];
            String strName = strArrF[i10];
            if (strName == null) {
                strName = r10.name();
            }
            eVarArr[r10.ordinal()] = new p205jd.e(strName);
        }
        return new i(cls, eVarArr);
    }
}

package p459wd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p164hd.A;
import p303od.g;
import p303od.u;
import p440vd.b;
import p440vd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements c<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A.b f82311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A.a f82312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f82313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f82314d;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82316b;

        static {
            int[] iArr = new int[A.b.values().length];
            f82316b = iArr;
            try {
                iArr[A.b.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82316b[A.b.MINIMAL_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82316b[A.b.NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f82316b[A.b.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f82316b[A.b.CUSTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[A.a.values().length];
            f82315a = iArr2;
            try {
                iArr2[A.a.WRAPPER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f82315a[A.a.PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f82315a[A.a.WRAPPER_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f82315a[A.a.EXTERNAL_PROPERTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f82315a[A.a.EXISTING_PROPERTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // p440vd.c
    public final l a(u uVar, g gVar, ArrayList arrayList) {
        int iLastIndexOf;
        if (this.f82311a == A.b.NONE || gVar.f67370b.isPrimitive()) {
            return null;
        }
        b fVar = this.f82314d;
        if (fVar == null) {
            A.b bVar = this.f82311a;
            if (bVar == null) {
                throw new IllegalStateException("Cannot build, 'init()' not yet called");
            }
            int i10 = a.f82316b[bVar.ordinal()];
            if (i10 == 1) {
                fVar = new f(gVar, uVar.f74283b.f74271c);
            } else if (i10 == 2) {
                fVar = new g(gVar, uVar.f74283b.f74271c);
            } else if (i10 == 3) {
                HashMap map = new HashMap();
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        p440vd.a aVar = (p440vd.a) it.next();
                        Class<?> cls = aVar.f77660a;
                        String name = aVar.f77662c;
                        if (name == null && (iLastIndexOf = (name = cls.getName()).lastIndexOf(46)) >= 0) {
                            name = name.substring(iLastIndexOf + 1);
                        }
                        map.put(cls.getName(), name);
                    }
                }
                fVar = new k(uVar, gVar, map, null);
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f82311a);
                }
                fVar = null;
            }
        }
        int i11 = a.f82315a[this.f82312b.ordinal()];
        if (i11 == 1) {
            return new p459wd.a(fVar, null);
        }
        if (i11 == 2) {
            return new d(fVar, null, this.f82313c);
        }
        if (i11 == 3) {
            return new e(fVar, null);
        }
        if (i11 == 4) {
            return new c(fVar, null, this.f82313c);
        }
        if (i11 == 5) {
            return new b(fVar, null, this.f82313c);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f82312b);
    }

    @Override // p440vd.c
    public final i b(A.b bVar, b bVar2) {
        if (bVar == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this.f82311a = bVar;
        this.f82314d = bVar2;
        this.f82313c = bVar.a();
        return this;
    }
}

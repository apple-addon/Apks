package p933wd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p674hd.InterfaceC18919A;
import p798od.AbstractC21189g;
import p798od.C21203u;
import p915vd.C23739a;
import p915vd.InterfaceC23740b;
import p915vd.InterfaceC23741c;

/* JADX INFO: renamed from: wd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24686i implements InterfaceC23741c<C24686i> {

    /* JADX INFO: renamed from: a */
    public InterfaceC18919A.b f84155a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18919A.a f84156b;

    /* JADX INFO: renamed from: c */
    public String f84157c;

    /* JADX INFO: renamed from: d */
    public InterfaceC23740b f84158d;

    /* JADX INFO: renamed from: wd.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f84159a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f84160b;

        static {
            int[] iArr = new int[InterfaceC18919A.b.values().length];
            f84160b = iArr;
            try {
                iArr[InterfaceC18919A.b.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84160b[InterfaceC18919A.b.MINIMAL_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84160b[InterfaceC18919A.b.NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84160b[InterfaceC18919A.b.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84160b[InterfaceC18919A.b.CUSTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[InterfaceC18919A.a.values().length];
            f84159a = iArr2;
            try {
                iArr2[InterfaceC18919A.a.WRAPPER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f84159a[InterfaceC18919A.a.PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f84159a[InterfaceC18919A.a.WRAPPER_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f84159a[InterfaceC18919A.a.EXTERNAL_PROPERTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f84159a[InterfaceC18919A.a.EXISTING_PROPERTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // p915vd.InterfaceC23741c
    /* JADX INFO: renamed from: a */
    public final AbstractC24689l mo30089a(C21203u c21203u, AbstractC21189g abstractC21189g, ArrayList arrayList) {
        int iLastIndexOf;
        if (this.f84155a == InterfaceC18919A.b.NONE || abstractC21189g.f69047b.isPrimitive()) {
            return null;
        }
        InterfaceC23740b c24683f = this.f84158d;
        if (c24683f == null) {
            InterfaceC18919A.b bVar = this.f84155a;
            if (bVar == null) {
                throw new IllegalStateException("Cannot build, 'init()' not yet called");
            }
            int i10 = a.f84160b[bVar.ordinal()];
            if (i10 == 1) {
                c24683f = new C24683f(abstractC21189g, c21203u.f75995b.f75983c);
            } else if (i10 == 2) {
                c24683f = new C24684g(abstractC21189g, c21203u.f75995b.f75983c);
            } else if (i10 == 3) {
                HashMap map = new HashMap();
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C23739a c23739a = (C23739a) it.next();
                        Class<?> cls = c23739a.f79419a;
                        String name = c23739a.f79421c;
                        if (name == null && (iLastIndexOf = (name = cls.getName()).lastIndexOf(46)) >= 0) {
                            name = name.substring(iLastIndexOf + 1);
                        }
                        map.put(cls.getName(), name);
                    }
                }
                c24683f = new C24688k(c21203u, abstractC21189g, map, null);
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f84155a);
                }
                c24683f = null;
            }
        }
        int i11 = a.f84159a[this.f84156b.ordinal()];
        if (i11 == 1) {
            return new C24678a(c24683f, null);
        }
        if (i11 == 2) {
            return new C24681d(c24683f, null, this.f84157c);
        }
        if (i11 == 3) {
            return new C24682e(c24683f, null);
        }
        if (i11 == 4) {
            return new C24680c(c24683f, null, this.f84157c);
        }
        if (i11 == 5) {
            return new C24679b(c24683f, null, this.f84157c);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f84156b);
    }

    @Override // p915vd.InterfaceC23741c
    /* JADX INFO: renamed from: b */
    public final C24686i mo30090b(InterfaceC18919A.b bVar, InterfaceC23740b interfaceC23740b) {
        if (bVar == null) {
            throw new IllegalArgumentException("idType cannot be null");
        }
        this.f84155a = bVar;
        this.f84158d = interfaceC23740b;
        this.f84157c = bVar.m25132a();
        return this;
    }
}

package p976yd;

import java.util.Arrays;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;

/* JADX INFO: renamed from: yd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25386l {

    /* JADX INFO: renamed from: yd.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25386l {

        /* JADX INFO: renamed from: a */
        public final Class<?> f87125a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f87126b;

        /* JADX INFO: renamed from: c */
        public final AbstractC21194l<Object> f87127c;

        /* JADX INFO: renamed from: d */
        public final AbstractC21194l<Object> f87128d;

        public a(e eVar, Class cls, AbstractC21194l abstractC21194l, Class cls2, AbstractC21194l abstractC21194l2) {
            this.f87125a = cls;
            this.f87127c = abstractC21194l;
            this.f87126b = cls2;
            this.f87128d = abstractC21194l2;
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: b */
        public final AbstractC25386l mo31402b(Class<?> cls, AbstractC21194l<Object> abstractC21194l) {
            return new c(this, new f[]{new f(this.f87125a, this.f87127c), new f(this.f87126b, this.f87128d), new f(cls, abstractC21194l)});
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: c */
        public final AbstractC21194l<Object> mo31403c(Class<?> cls) {
            if (cls == this.f87125a) {
                return this.f87127c;
            }
            if (cls == this.f87126b) {
                return this.f87128d;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: yd.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25386l {

        /* JADX INFO: renamed from: a */
        public static final b f87129a = new b();

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: b */
        public final AbstractC25386l mo31402b(Class<?> cls, AbstractC21194l<Object> abstractC21194l) {
            return new e(this, cls, abstractC21194l);
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: c */
        public final AbstractC21194l<Object> mo31403c(Class<?> cls) {
            return null;
        }
    }

    /* JADX INFO: renamed from: yd.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25386l {

        /* JADX INFO: renamed from: a */
        public final f[] f87130a;

        public c(AbstractC25386l abstractC25386l, f[] fVarArr) {
            this.f87130a = fVarArr;
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: b */
        public final AbstractC25386l mo31402b(Class<?> cls, AbstractC21194l<Object> abstractC21194l) {
            f[] fVarArr = this.f87130a;
            int length = fVarArr.length;
            if (length == 8) {
                return this;
            }
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, length + 1);
            fVarArr2[length] = new f(cls, abstractC21194l);
            return new c(this, fVarArr2);
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: c */
        public final AbstractC21194l<Object> mo31403c(Class<?> cls) {
            for (f fVar : this.f87130a) {
                if (fVar.f87135a == cls) {
                    return fVar.f87136b;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: yd.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final AbstractC21194l<Object> f87131a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25386l f87132b;

        public d(AbstractC21194l<Object> abstractC21194l, AbstractC25386l abstractC25386l) {
            this.f87131a = abstractC21194l;
            this.f87132b = abstractC25386l;
        }
    }

    /* JADX INFO: renamed from: yd.l$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC25386l {

        /* JADX INFO: renamed from: a */
        public final Class<?> f87133a;

        /* JADX INFO: renamed from: b */
        public final AbstractC21194l<Object> f87134b;

        public e(AbstractC25386l abstractC25386l, Class<?> cls, AbstractC21194l<Object> abstractC21194l) {
            this.f87133a = cls;
            this.f87134b = abstractC21194l;
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: b */
        public final AbstractC25386l mo31402b(Class<?> cls, AbstractC21194l<Object> abstractC21194l) {
            return new a(this, this.f87133a, this.f87134b, cls, abstractC21194l);
        }

        @Override // p976yd.AbstractC25386l
        /* JADX INFO: renamed from: c */
        public final AbstractC21194l<Object> mo31403c(Class<?> cls) {
            if (cls == this.f87133a) {
                return this.f87134b;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: yd.l$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final Class<?> f87135a;

        /* JADX INFO: renamed from: b */
        public final AbstractC21194l<Object> f87136b;

        public f(Class<?> cls, AbstractC21194l<Object> abstractC21194l) {
            this.f87135a = cls;
            this.f87136b = abstractC21194l;
        }
    }

    /* JADX INFO: renamed from: a */
    public final d m31401a(AbstractC21189g abstractC21189g, AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194lM27974n = abstractC21205w.m27974n(abstractC21189g, interfaceC21185c);
        return new d(abstractC21194lM27974n, mo31402b(abstractC21189g.f69047b, abstractC21194lM27974n));
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC25386l mo31402b(Class<?> cls, AbstractC21194l<Object> abstractC21194l);

    /* JADX INFO: renamed from: c */
    public abstract AbstractC21194l<Object> mo31403c(Class<?> cls);
}

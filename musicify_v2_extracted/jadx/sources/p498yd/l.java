package p498yd;

import java.util.Arrays;
import p303od.g;
import p303od.i;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f85231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<?> f85232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p303od.l<Object> f85233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p303od.l<Object> f85234d;

        public a(e eVar, Class cls, p303od.l lVar, Class cls2, p303od.l lVar2) {
            this.f85231a = cls;
            this.f85233c = lVar;
            this.f85232b = cls2;
            this.f85234d = lVar2;
        }

        @Override // p498yd.l
        public final l b(Class<?> cls, p303od.l<Object> lVar) {
            return new c(this, new f[]{new f(this.f85231a, this.f85233c), new f(this.f85232b, this.f85234d), new f(cls, lVar)});
        }

        @Override // p498yd.l
        public final p303od.l<Object> c(Class<?> cls) {
            if (cls == this.f85231a) {
                return this.f85233c;
            }
            if (cls == this.f85232b) {
                return this.f85234d;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f85235a = new b();

        @Override // p498yd.l
        public final l b(Class<?> cls, p303od.l<Object> lVar) {
            return new e(this, cls, lVar);
        }

        @Override // p498yd.l
        public final p303od.l<Object> c(Class<?> cls) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f[] f85236a;

        public c(l lVar, f[] fVarArr) {
            this.f85236a = fVarArr;
        }

        @Override // p498yd.l
        public final l b(Class<?> cls, p303od.l<Object> lVar) {
            f[] fVarArr = this.f85236a;
            int length = fVarArr.length;
            if (length == 8) {
                return this;
            }
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, length + 1);
            fVarArr2[length] = new f(cls, lVar);
            return new c(this, fVarArr2);
        }

        @Override // p498yd.l
        public final p303od.l<Object> c(Class<?> cls) {
            for (f fVar : this.f85236a) {
                if (fVar.f85241a == cls) {
                    return fVar.f85242b;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p303od.l<Object> f85237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f85238b;

        public d(p303od.l<Object> lVar, l lVar2) {
            this.f85237a = lVar;
            this.f85238b = lVar2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f85239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p303od.l<Object> f85240b;

        public e(l lVar, Class<?> cls, p303od.l<Object> lVar2) {
            this.f85239a = cls;
            this.f85240b = lVar2;
        }

        @Override // p498yd.l
        public final l b(Class<?> cls, p303od.l<Object> lVar) {
            return new a(this, this.f85239a, this.f85240b, cls, lVar);
        }

        @Override // p498yd.l
        public final p303od.l<Object> c(Class<?> cls) {
            if (cls == this.f85239a) {
                return this.f85240b;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f85241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p303od.l<Object> f85242b;

        public f(Class<?> cls, p303od.l<Object> lVar) {
            this.f85241a = cls;
            this.f85242b = lVar;
        }
    }

    public final d a(g gVar, w wVar, p303od.c cVar) throws i {
        p303od.l<Object> lVarN = wVar.n(gVar, cVar);
        return new d(lVarN, b(gVar.f67370b, lVarN));
    }

    public abstract l b(Class<?> cls, p303od.l<Object> lVar);

    public abstract p303od.l<Object> c(Class<?> cls);
}

package Xi;

import Ni.B;
import Wi.u;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements u.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f26441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap f26442j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f26443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f26446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f26447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f26448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Xi.a.EnumC0281a f26449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f26450h;

    static {
        try {
            f26441i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f26441i = false;
        }
        HashMap map = new HashMap();
        f26442j = map;
        map.put(dj.b.a.b(new p087dj.c("kotlin.jvm.internal.KotlinClass")), Xi.a.EnumC0281a.CLASS);
        map.put(dj.b.a.b(new p087dj.c("kotlin.jvm.internal.KotlinFileFacade")), Xi.a.EnumC0281a.FILE_FACADE);
        map.put(dj.b.a.b(new p087dj.c("kotlin.jvm.internal.KotlinMultifileClass")), Xi.a.EnumC0281a.MULTIFILE_CLASS);
        map.put(dj.b.a.b(new p087dj.c("kotlin.jvm.internal.KotlinMultifileClassPart")), Xi.a.EnumC0281a.MULTIFILE_CLASS_PART);
        map.put(dj.b.a.b(new p087dj.c("kotlin.jvm.internal.KotlinSyntheticClass")), Xi.a.EnumC0281a.SYNTHETIC_CLASS);
    }

    @Override // Wi.u.c
    public final u.a b(p087dj.b bVar, Ji.b bVar2) {
        Xi.a.EnumC0281a enumC0281a;
        p087dj.c cVarA = bVar.a();
        if (cVarA.equals(B.f13453a)) {
            return new C0283b();
        }
        if (cVarA.equals(B.f13466o)) {
            return new c();
        }
        if (f26441i || this.f26449g != null || (enumC0281a = (Xi.a.EnumC0281a) f26442j.get(bVar)) == null) {
            return null;
        }
        this.f26449g = enumC0281a;
        return new d();
    }

    /* JADX INFO: renamed from: Xi.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0283b implements u.a {
        public C0283b() {
        }

        @Override // Wi.u.a
        public final void c(p087dj.f fVar, Object obj) {
            String strE = fVar.e();
            boolean zEquals = "k".equals(strE);
            b bVar = b.this;
            if (zEquals) {
                if (obj instanceof Integer) {
                    Xi.a.EnumC0281a.Companion.getClass();
                    Xi.a.EnumC0281a enumC0281a = (Xi.a.EnumC0281a) Xi.a.EnumC0281a.entryById.get((Integer) obj);
                    if (enumC0281a == null) {
                        enumC0281a = Xi.a.EnumC0281a.UNKNOWN;
                    }
                    bVar.f26449g = enumC0281a;
                    return;
                }
                return;
            }
            if ("mv".equals(strE)) {
                if (obj instanceof int[]) {
                    bVar.f26443a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strE)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    bVar.f26444b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strE)) {
                if (obj instanceof Integer) {
                    bVar.f26445c = ((Integer) obj).intValue();
                }
            } else if ("pn".equals(strE) && (obj instanceof String) && !((String) obj).isEmpty()) {
                bVar.getClass();
            }
        }

        @Override // Wi.u.a
        public final u.a e(p087dj.b bVar, p087dj.f fVar) {
            return null;
        }

        @Override // Wi.u.a
        public final u.b f(p087dj.f fVar) {
            String strE = fVar.e();
            if ("d1".equals(strE)) {
                return new Xi.c(this);
            }
            if ("d2".equals(strE)) {
                return new Xi.d(this);
            }
            return null;
        }

        @Override // Wi.u.a
        public final void a() {
        }

        @Override // Wi.u.a
        public final void b(p087dj.f fVar, p190ij.f fVar2) {
        }

        @Override // Wi.u.a
        public final void d(p087dj.f fVar, p087dj.b bVar, p087dj.f fVar2) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements u.a {
        public c() {
        }

        @Override // Wi.u.a
        public final u.a e(p087dj.b bVar, p087dj.f fVar) {
            return null;
        }

        @Override // Wi.u.a
        public final u.b f(p087dj.f fVar) {
            if ("b".equals(fVar.e())) {
                return new e(this);
            }
            return null;
        }

        @Override // Wi.u.a
        public final void a() {
        }

        @Override // Wi.u.a
        public final void b(p087dj.f fVar, p190ij.f fVar2) {
        }

        @Override // Wi.u.a
        public final void c(p087dj.f fVar, Object obj) {
        }

        @Override // Wi.u.a
        public final void d(p087dj.f fVar, p087dj.b bVar, p087dj.f fVar2) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements u.a {
        public d() {
        }

        @Override // Wi.u.a
        public final void c(p087dj.f fVar, Object obj) {
            String strE = fVar.e();
            boolean zEquals = "version".equals(strE);
            b bVar = b.this;
            if (zEquals) {
                if (obj instanceof int[]) {
                    bVar.f26443a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strE)) {
                bVar.f26444b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // Wi.u.a
        public final u.a e(p087dj.b bVar, p087dj.f fVar) {
            return null;
        }

        @Override // Wi.u.a
        public final u.b f(p087dj.f fVar) {
            String strE = fVar.e();
            if ("data".equals(strE) || "filePartClassNames".equals(strE)) {
                return new f(this);
            }
            if ("strings".equals(strE)) {
                return new g(this);
            }
            return null;
        }

        @Override // Wi.u.a
        public final void a() {
        }

        @Override // Wi.u.a
        public final void b(p087dj.f fVar, p190ij.f fVar2) {
        }

        @Override // Wi.u.a
        public final void d(p087dj.f fVar, p087dj.b bVar, p087dj.f fVar2) {
        }
    }

    @Override // Wi.u.c
    public final void a() {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements u.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f26451a = new ArrayList();

        @Override // Wi.u.b
        public final void a() {
            f((String[]) this.f26451a.toArray(new String[0]));
        }

        @Override // Wi.u.b
        public final u.a c(p087dj.b bVar) {
            return null;
        }

        @Override // Wi.u.b
        public final void d(Object obj) {
            if (obj instanceof String) {
                this.f26451a.add((String) obj);
            }
        }

        public abstract void f(String[] strArr);

        @Override // Wi.u.b
        public final void b(p190ij.f fVar) {
        }

        @Override // Wi.u.b
        public final void e(p087dj.b bVar, p087dj.f fVar) {
        }
    }
}

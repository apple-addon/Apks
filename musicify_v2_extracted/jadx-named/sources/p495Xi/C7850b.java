package p495Xi;

import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import p210Ji.C2930b;
import p291Ni.C4003B;
import p476Wi.InterfaceC7507u;
import p699ij.C19226f;

/* JADX INFO: renamed from: Xi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7850b implements InterfaceC7507u.c {

    /* JADX INFO: renamed from: i */
    public static final boolean f26794i;

    /* JADX INFO: renamed from: j */
    public static final HashMap f26795j;

    /* JADX INFO: renamed from: a */
    public int[] f26796a;

    /* JADX INFO: renamed from: b */
    public String f26797b;

    /* JADX INFO: renamed from: c */
    public int f26798c;

    /* JADX INFO: renamed from: d */
    public String[] f26799d;

    /* JADX INFO: renamed from: e */
    public String[] f26800e;

    /* JADX INFO: renamed from: f */
    public String[] f26801f;

    /* JADX INFO: renamed from: g */
    public C7849a.a f26802g;

    /* JADX INFO: renamed from: h */
    public String[] f26803h;

    static {
        try {
            f26794i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f26794i = false;
        }
        HashMap map = new HashMap();
        f26795j = map;
        map.put(C18163b.a.m24167b(new C18164c("kotlin.jvm.internal.KotlinClass")), C7849a.a.CLASS);
        map.put(C18163b.a.m24167b(new C18164c("kotlin.jvm.internal.KotlinFileFacade")), C7849a.a.FILE_FACADE);
        map.put(C18163b.a.m24167b(new C18164c("kotlin.jvm.internal.KotlinMultifileClass")), C7849a.a.MULTIFILE_CLASS);
        map.put(C18163b.a.m24167b(new C18164c("kotlin.jvm.internal.KotlinMultifileClassPart")), C7849a.a.MULTIFILE_CLASS_PART);
        map.put(C18163b.a.m24167b(new C18164c("kotlin.jvm.internal.KotlinSyntheticClass")), C7849a.a.SYNTHETIC_CLASS);
    }

    @Override // p476Wi.InterfaceC7507u.c
    /* JADX INFO: renamed from: b */
    public final InterfaceC7507u.a mo321b(C18163b c18163b, C2930b c2930b) {
        C7849a.a aVar;
        C18164c c18164cM24160a = c18163b.m24160a();
        if (c18164cM24160a.equals(C4003B.f13623a)) {
            return new b();
        }
        if (c18164cM24160a.equals(C4003B.f13637o)) {
            return new c();
        }
        if (f26794i || this.f26802g != null || (aVar = (C7849a.a) f26795j.get(c18163b)) == null) {
            return null;
        }
        this.f26802g = aVar;
        return new d();
    }

    /* JADX INFO: renamed from: Xi.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC7507u.a {
        public b() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: c */
        public final void mo9936c(C18167f c18167f, Object obj) {
            String strM24185e = c18167f.m24185e();
            boolean zEquals = "k".equals(strM24185e);
            C7850b c7850b = C7850b.this;
            if (zEquals) {
                if (obj instanceof Integer) {
                    C7849a.a.Companion.getClass();
                    C7849a.a aVar = (C7849a.a) C7849a.a.entryById.get((Integer) obj);
                    if (aVar == null) {
                        aVar = C7849a.a.UNKNOWN;
                    }
                    c7850b.f26802g = aVar;
                    return;
                }
                return;
            }
            if ("mv".equals(strM24185e)) {
                if (obj instanceof int[]) {
                    c7850b.f26796a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM24185e)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    c7850b.f26797b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM24185e)) {
                if (obj instanceof Integer) {
                    c7850b.f26798c = ((Integer) obj).intValue();
                }
            } else if ("pn".equals(strM24185e) && (obj instanceof String) && !((String) obj).isEmpty()) {
                c7850b.getClass();
            }
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: e */
        public final InterfaceC7507u.a mo9938e(C18163b c18163b, C18167f c18167f) {
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: f */
        public final InterfaceC7507u.b mo9939f(C18167f c18167f) {
            String strM24185e = c18167f.m24185e();
            if ("d1".equals(strM24185e)) {
                return new C7851c(this);
            }
            if ("d2".equals(strM24185e)) {
                return new C7852d(this);
            }
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: a */
        public final void mo9940a() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: b */
        public final void mo9935b(C18167f c18167f, C19226f c19226f) {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: d */
        public final void mo9937d(C18167f c18167f, C18163b c18163b, C18167f c18167f2) {
        }
    }

    /* JADX INFO: renamed from: Xi.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC7507u.a {
        public c() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: e */
        public final InterfaceC7507u.a mo9938e(C18163b c18163b, C18167f c18167f) {
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: f */
        public final InterfaceC7507u.b mo9939f(C18167f c18167f) {
            if ("b".equals(c18167f.m24185e())) {
                return new C7853e(this);
            }
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: a */
        public final void mo9940a() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: b */
        public final void mo9935b(C18167f c18167f, C19226f c19226f) {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: c */
        public final void mo9936c(C18167f c18167f, Object obj) {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: d */
        public final void mo9937d(C18167f c18167f, C18163b c18163b, C18167f c18167f2) {
        }
    }

    /* JADX INFO: renamed from: Xi.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements InterfaceC7507u.a {
        public d() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: c */
        public final void mo9936c(C18167f c18167f, Object obj) {
            String strM24185e = c18167f.m24185e();
            boolean zEquals = "version".equals(strM24185e);
            C7850b c7850b = C7850b.this;
            if (zEquals) {
                if (obj instanceof int[]) {
                    c7850b.f26796a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM24185e)) {
                c7850b.f26797b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: e */
        public final InterfaceC7507u.a mo9938e(C18163b c18163b, C18167f c18167f) {
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: f */
        public final InterfaceC7507u.b mo9939f(C18167f c18167f) {
            String strM24185e = c18167f.m24185e();
            if ("data".equals(strM24185e) || "filePartClassNames".equals(strM24185e)) {
                return new C7854f(this);
            }
            if ("strings".equals(strM24185e)) {
                return new C7855g(this);
            }
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: a */
        public final void mo9940a() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: b */
        public final void mo9935b(C18167f c18167f, C19226f c19226f) {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: d */
        public final void mo9937d(C18167f c18167f, C18163b c18163b, C18167f c18167f2) {
        }
    }

    @Override // p476Wi.InterfaceC7507u.c
    /* JADX INFO: renamed from: a */
    public final void mo320a() {
    }

    /* JADX INFO: renamed from: Xi.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements InterfaceC7507u.b {

        /* JADX INFO: renamed from: a */
        public final ArrayList f26804a = new ArrayList();

        @Override // p476Wi.InterfaceC7507u.b
        /* JADX INFO: renamed from: a */
        public final void mo9941a() {
            mo10296f((String[]) this.f26804a.toArray(new String[0]));
        }

        @Override // p476Wi.InterfaceC7507u.b
        /* JADX INFO: renamed from: c */
        public final InterfaceC7507u.a mo9943c(C18163b c18163b) {
            return null;
        }

        @Override // p476Wi.InterfaceC7507u.b
        /* JADX INFO: renamed from: d */
        public final void mo9944d(Object obj) {
            if (obj instanceof String) {
                this.f26804a.add((String) obj);
            }
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo10296f(String[] strArr);

        @Override // p476Wi.InterfaceC7507u.b
        /* JADX INFO: renamed from: b */
        public final void mo9942b(C19226f c19226f) {
        }

        @Override // p476Wi.InterfaceC7507u.b
        /* JADX INFO: renamed from: e */
        public final void mo9945e(C18163b c18163b, C18167f c18167f) {
        }
    }
}

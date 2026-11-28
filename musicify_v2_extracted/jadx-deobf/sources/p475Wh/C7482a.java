package p475Wh;

import java.util.Objects;
import p311Oh.C4505b;
import p311Oh.C4509f;
import p311Oh.C4510g;
import p311Oh.C4518o;
import p311Oh.C4519p;
import p374Rh.C5434f;

/* JADX INFO: renamed from: Wh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7482a {

    /* JADX INFO: renamed from: a */
    public static final C4518o f25397a;

    /* JADX INFO: renamed from: b */
    public static final C4505b f25398b;

    /* JADX INFO: renamed from: c */
    public static final C4509f f25399c;

    /* JADX INFO: renamed from: d */
    public static final C4510g f25400d;

    /* JADX INFO: renamed from: Wh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C4505b f25401a = new C4505b();
    }

    /* JADX INFO: renamed from: Wh.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C4509f f25402a = new C4509f();
    }

    /* JADX INFO: renamed from: Wh.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final C4510g f25403a = new C4510g();
    }

    /* JADX INFO: renamed from: Wh.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final C4518o f25404a = new C4518o();
    }

    static {
        try {
            C4518o c4518o = d.f25404a;
            Objects.requireNonNull(c4518o, "Scheduler Supplier result can't be null");
            f25397a = c4518o;
            try {
                C4505b c4505b = a.f25401a;
                Objects.requireNonNull(c4505b, "Scheduler Supplier result can't be null");
                f25398b = c4505b;
                try {
                    C4509f c4509f = b.f25402a;
                    Objects.requireNonNull(c4509f, "Scheduler Supplier result can't be null");
                    f25399c = c4509f;
                    int i10 = C4519p.f15333c;
                    try {
                        C4510g c4510g = c.f25403a;
                        Objects.requireNonNull(c4510g, "Scheduler Supplier result can't be null");
                        f25400d = c4510g;
                    } catch (Throwable th2) {
                        throw C5434f.m8062c(th2);
                    }
                } catch (Throwable th3) {
                    throw C5434f.m8062c(th3);
                }
            } catch (Throwable th4) {
                throw C5434f.m8062c(th4);
            }
        } catch (Throwable th5) {
            throw C5434f.m8062c(th5);
        }
    }
}

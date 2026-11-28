package Wh;

import Oh.f;
import Oh.g;
import Oh.o;
import Oh.p;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f25060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Oh.b f25061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f25062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f25063d;

    /* JADX INFO: renamed from: Wh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0262a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Oh.b f25064a = new Oh.b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f25065a = new f();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f25066a = new g();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f25067a = new o();
    }

    static {
        try {
            o oVar = d.f25067a;
            Objects.requireNonNull(oVar, "Scheduler Supplier result can't be null");
            f25060a = oVar;
            try {
                Oh.b bVar = C0262a.f25064a;
                Objects.requireNonNull(bVar, "Scheduler Supplier result can't be null");
                f25061b = bVar;
                try {
                    f fVar = b.f25065a;
                    Objects.requireNonNull(fVar, "Scheduler Supplier result can't be null");
                    f25062c = fVar;
                    int i10 = p.f15144c;
                    try {
                        g gVar = c.f25066a;
                        Objects.requireNonNull(gVar, "Scheduler Supplier result can't be null");
                        f25063d = gVar;
                    } catch (Throwable th2) {
                        throw Rh.f.c(th2);
                    }
                } catch (Throwable th3) {
                    throw Rh.f.c(th3);
                }
            } catch (Throwable th4) {
                throw Rh.f.c(th4);
            }
        } catch (Throwable th5) {
            throw Rh.f.c(th5);
        }
    }
}

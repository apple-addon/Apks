package p210ji;

import java.util.List;
import kotlin.jvm.internal.l;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends p189ii.a {

    /* JADX INFO: renamed from: ji.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0730a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Integer f61276a;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f61276a = num2;
        }
    }

    @Override // p189ii.a
    public final void a(Throwable cause, Throwable exception) {
        l.g(cause, "cause");
        l.g(exception, "exception");
        Integer num = C0730a.f61276a;
        if (num == null || num.intValue() >= 19) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }

    @Override // p189ii.a
    public final List<Throwable> b(Throwable exception) {
        l.g(exception, "exception");
        Integer num = C0730a.f61276a;
        if (num != null && num.intValue() < 19) {
            return super.b(exception);
        }
        Throwable[] suppressed = exception.getSuppressed();
        l.f(suppressed, "getSuppressed(...)");
        return C5335f0.d(suppressed);
    }
}

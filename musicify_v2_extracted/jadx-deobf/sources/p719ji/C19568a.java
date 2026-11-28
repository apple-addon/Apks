package p719ji;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p698ii.C19216a;

/* JADX INFO: renamed from: ji.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19568a extends C19216a {

    /* JADX INFO: renamed from: ji.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final Integer f62865a;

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
            f62865a = num2;
        }
    }

    @Override // p698ii.C19216a
    /* JADX INFO: renamed from: a */
    public final void mo25597a(Throwable cause, Throwable exception) {
        C19981l.m26525g(cause, "cause");
        C19981l.m26525g(exception, "exception");
        Integer num = a.f62865a;
        if (num == null || num.intValue() >= 19) {
            cause.addSuppressed(exception);
        } else {
            super.mo25597a(cause, exception);
        }
    }

    @Override // p698ii.C19216a
    /* JADX INFO: renamed from: b */
    public final List<Throwable> mo25598b(Throwable exception) {
        C19981l.m26525g(exception, "exception");
        Integer num = a.f62865a;
        if (num != null && num.intValue() < 19) {
            return super.mo25598b(exception);
        }
        Throwable[] suppressed = exception.getSuppressed();
        C19981l.m26524f(suppressed, "getSuppressed(...)");
        return C20236f0.m26722d(suppressed);
    }
}

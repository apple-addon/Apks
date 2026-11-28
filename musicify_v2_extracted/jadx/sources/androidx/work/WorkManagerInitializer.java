package androidx.work;

import M5.D;
import M5.r;
import N5.Z;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements p376s5.b<D> {
    static {
        r.b("WrkMgrInitializer");
    }

    @Override // p376s5.b
    public final List<Class<? extends p376s5.b<?>>> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p376s5.b
    public final D b(Context context) {
        r.a().getClass();
        a aVar = new a(new a.C0406a());
        l.g(context, "context");
        Z.g(context, aVar);
        Z zF = Z.f(context);
        l.f(zF, "getInstance(...)");
        return zF;
    }
}

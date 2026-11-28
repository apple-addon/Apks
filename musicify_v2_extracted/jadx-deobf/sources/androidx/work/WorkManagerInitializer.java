package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3616D;
import p258M5.AbstractC3639r;
import p279N5.C3870Z;
import p867s5.InterfaceC23029b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC23029b<AbstractC3616D> {
    static {
        AbstractC3639r.m5644b("WrkMgrInitializer");
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: a */
    public final List<Class<? extends InterfaceC23029b<?>>> mo12115a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: b */
    public final AbstractC3616D mo12116b(Context context) {
        AbstractC3639r.m5643a().getClass();
        C9552a c9552a = new C9552a(new C9552a.a());
        C19981l.m26525g(context, "context");
        C3870Z.m5950g(context, c9552a);
        C3870Z c3870zM5949f = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        return c3870zM5949f;
    }
}

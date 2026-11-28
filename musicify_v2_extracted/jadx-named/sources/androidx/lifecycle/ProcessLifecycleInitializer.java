package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import bi.C10085x;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p867s5.C23028a;
import p867s5.InterfaceC23029b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Ls5/b;", "Landroidx/lifecycle/C;", "<init>", "()V", "lifecycle-process"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class ProcessLifecycleInitializer implements InterfaceC23029b<InterfaceC9131C> {
    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: a */
    public final List<Class<? extends InterfaceC23029b<?>>> mo12115a() {
        return C10085x.f36819a;
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: b */
    public final InterfaceC9131C mo12116b(Context context) {
        C19981l.m26525g(context, "context");
        C23028a c23028aM29357c = C23028a.m29357c(context);
        C19981l.m26524f(c23028aM29357c, "getInstance(...)");
        if (!c23028aM29357c.f76958b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!C9192z.f32064a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            C19981l.m26523e(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C9192z.a());
        }
        C9144N c9144n = C9144N.f31920h;
        c9144n.getClass();
        c9144n.f31925e = new Handler();
        c9144n.f31926f.m12775g(AbstractC9187u.a.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        C19981l.m26523e(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C9143M(c9144n));
        return c9144n;
    }
}

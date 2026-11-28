package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.lifecycle.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m26487d2 = {"Landroidx/lifecycle/M;", "Landroidx/lifecycle/l;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityCreated", "onActivityPaused", "(Landroid/app/Activity;)V", "onActivityStopped", "lifecycle-process"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C9143M extends C9178l {
    final /* synthetic */ C9144N this$0;

    /* JADX INFO: renamed from: androidx.lifecycle.M$a */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m26487d2 = {"androidx/lifecycle/M$a", "Landroidx/lifecycle/l;", "Landroid/app/Activity;", "activity", "", "onActivityPostStarted", "(Landroid/app/Activity;)V", "onActivityPostResumed", "lifecycle-process"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class a extends C9178l {
        final /* synthetic */ C9144N this$0;

        public a(C9144N c9144n) {
            this.this$0 = c9144n;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            C19981l.m26525g(activity, "activity");
            C9144N c9144n = this.this$0;
            int i10 = c9144n.f31922b + 1;
            c9144n.f31922b = i10;
            if (i10 == 1) {
                if (c9144n.f31923c) {
                    c9144n.f31926f.m12775g(AbstractC9187u.a.ON_RESUME);
                    c9144n.f31923c = false;
                } else {
                    Handler handler = c9144n.f31925e;
                    C19981l.m26522d(handler);
                    handler.removeCallbacks(c9144n.f31927g);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            C19981l.m26525g(activity, "activity");
            C9144N c9144n = this.this$0;
            int i10 = c9144n.f31921a + 1;
            c9144n.f31921a = i10;
            if (i10 == 1 && c9144n.f31924d) {
                c9144n.f31926f.m12775g(AbstractC9187u.a.ON_START);
                c9144n.f31924d = false;
            }
        }
    }

    public C9143M(C9144N c9144n) {
        this.this$0 = c9144n;
    }

    @Override // androidx.lifecycle.C9178l, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // androidx.lifecycle.C9178l, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C19981l.m26525g(activity, "activity");
        C9144N c9144n = this.this$0;
        int i10 = c9144n.f31922b - 1;
        c9144n.f31922b = i10;
        if (i10 == 0) {
            Handler handler = c9144n.f31925e;
            C19981l.m26522d(handler);
            handler.postDelayed(c9144n.f31927g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle savedInstanceState) {
        C19981l.m26525g(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new a(this.this$0));
    }

    @Override // androidx.lifecycle.C9178l, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C19981l.m26525g(activity, "activity");
        C9144N c9144n = this.this$0;
        int i10 = c9144n.f31921a - 1;
        c9144n.f31921a = i10;
        if (i10 == 0 && c9144n.f31923c) {
            c9144n.f31926f.m12775g(AbstractC9187u.a.ON_STOP);
            c9144n.f31924d = true;
        }
    }
}

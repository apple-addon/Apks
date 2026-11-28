package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.lifecycle.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m26487d2 = {"Landroidx/lifecycle/Q;", "Landroid/app/Fragment;", "<init>", "()V", "b", CarrierLinkQueryParameters.ADAM_ID, "lifecycle-runtime"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class FragmentC9147Q extends Fragment {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f31958a = 0;

    /* JADX INFO: renamed from: androidx.lifecycle.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static void m12788a(Activity activity, AbstractC9187u.a event) {
            C19981l.m26525g(event, "event");
            if (activity instanceof InterfaceC9135E) {
                ((InterfaceC9135E) activity).getLifecycle().m12775g(event);
            } else if (activity instanceof InterfaceC9131C) {
                AbstractC9187u lifecycle = ((InterfaceC9131C) activity).getLifecycle();
                if (lifecycle instanceof C9134D) {
                    ((C9134D) lifecycle).m12775g(event);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m12789b(Activity activity) {
            b.INSTANCE.getClass();
            activity.registerActivityLifecycleCallbacks(new b());
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new FragmentC9147Q(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.Q$b */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u000e¨\u0006\u001b"}, m26487d2 = {"Landroidx/lifecycle/Q$b;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "bundle", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "savedInstanceState", "onActivityPostCreated", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityPostStarted", "onActivityResumed", "onActivityPostResumed", "onActivityPrePaused", "onActivityPaused", "onActivityPreStopped", "onActivityStopped", "onActivitySaveInstanceState", "onActivityPreDestroyed", "onActivityDestroyed", "Companion", CarrierLinkQueryParameters.ADAM_ID, "lifecycle-runtime"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class b implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion();

        /* JADX INFO: renamed from: androidx.lifecycle.Q$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MusicApp */
        public static final class Companion {
        }

        public static final void registerIn(Activity activity) {
            INSTANCE.getClass();
            C19981l.m26525g(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new b());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            C19981l.m26525g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            C19981l.m26525g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C19981l.m26525g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle savedInstanceState) {
            C19981l.m26525g(activity, "activity");
            int i10 = FragmentC9147Q.f31958a;
            a.m12788a(activity, AbstractC9187u.a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            C19981l.m26525g(activity, "activity");
            int i10 = FragmentC9147Q.f31958a;
            a.m12788a(activity, AbstractC9187u.a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            C19981l.m26525g(activity, "activity");
            int i10 = FragmentC9147Q.f31958a;
            a.m12788a(activity, AbstractC9187u.a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            C19981l.m26525g(activity, "activity");
            int i10 = FragmentC9147Q.f31958a;
            a.m12788a(activity, AbstractC9187u.a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            C19981l.m26525g(activity, "activity");
            int i10 = FragmentC9147Q.f31958a;
            a.m12788a(activity, AbstractC9187u.a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            C19981l.m26525g(activity, "activity");
            int i10 = FragmentC9147Q.f31958a;
            a.m12788a(activity, AbstractC9187u.a.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            C19981l.m26525g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            C19981l.m26525g(activity, "activity");
            C19981l.m26525g(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C19981l.m26525g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            C19981l.m26525g(activity, "activity");
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
    }
}

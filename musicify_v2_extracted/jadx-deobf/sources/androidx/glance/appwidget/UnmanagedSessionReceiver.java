package androidx.glance.appwidget;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Landroidx/glance/appwidget/UnmanagedSessionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class UnmanagedSessionReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final C9044a f31642a = new C9044a();

    /* JADX INFO: renamed from: b */
    @SuppressLint({"PrimitiveInCollection"})
    public static final LinkedHashMap f31643b = new LinkedHashMap();

    /* JADX INFO: renamed from: androidx.glance.appwidget.UnmanagedSessionReceiver$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9044a {

        /* JADX INFO: renamed from: androidx.glance.appwidget.UnmanagedSessionReceiver$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
        }

        /* JADX INFO: renamed from: a */
        public static void m12360a(int i10) {
            synchronized (UnmanagedSessionReceiver.f31642a) {
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || !C19981l.m26521c(intent.getAction(), "ACTION_TRIGGER_LAMBDA")) {
            return;
        }
        if (intent.getStringExtra("EXTRA_ACTION_KEY") == null) {
            throw new IllegalStateException("Intent is missing ActionKey extra");
        }
        int intExtra = intent.getIntExtra("EXTRA_APPWIDGET_ID", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("Intent is missing AppWidgetId extra");
        }
        C9044a.m12360a(intExtra);
    }
}

package p005a3;

import O1.h;
import Z2.o1;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import kotlin.Unit;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28746a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BROADCAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.SERVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.FOREGROUND_SERVICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f28746a = iArr;
        }
    }

    public static Intent a(Intent intent, o1 o1Var, int i10, d dVar) {
        Intent intent2 = new Intent();
        intent2.setComponent(dVar == d.ACTIVITY ? o1Var.f27854o.f27906a : o1Var.f27854o.f27907b);
        intent2.setData(b(o1Var, i10, dVar, ""));
        intent2.putExtra("ACTION_TYPE", dVar.name());
        intent2.putExtra("ACTION_INTENT", intent);
        return intent2;
    }

    public static final Uri b(o1 o1Var, int i10, d dVar, String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("glance-action");
        builder.path(dVar.name());
        builder.appendQueryParameter("appWidgetId", String.valueOf(o1Var.f27842b));
        builder.appendQueryParameter("viewId", String.valueOf(i10));
        builder.appendQueryParameter("viewSize", h.d(o1Var.f27850j));
        builder.appendQueryParameter("extraData", str);
        if (o1Var.f27846f) {
            builder.appendQueryParameter("lazyCollection", String.valueOf(o1Var.f27851k));
            builder.appendQueryParameter("lazeViewItem", String.valueOf(-1));
        }
        return builder.build();
    }

    public static final void c(Activity activity, Intent intent) {
        Parcelable parcelableExtra = intent.getParcelableExtra("ACTION_INTENT");
        if (parcelableExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without specifying target intent.");
        }
        Intent intent2 = (Intent) parcelableExtra;
        if (intent.hasExtra("android.widget.extra.CHECKED")) {
            intent2.putExtra("android.widget.extra.CHECKED", intent.getBooleanExtra("android.widget.extra.CHECKED", false));
        }
        String stringExtra = intent.getStringExtra("ACTION_TYPE");
        if (stringExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without trampoline type");
        }
        Bundle bundleExtra = intent.getBundleExtra("ACTIVITY_OPTIONS");
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(Build.VERSION.SDK_INT >= 31 ? s.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build() : new StrictMode.VmPolicy.Builder().build());
        int i10 = a.f28746a[d.valueOf(stringExtra).ordinal()];
        if (i10 == 1) {
            activity.startActivity(intent2, bundleExtra);
        } else if (i10 == 2 || i10 == 3) {
            activity.sendBroadcast(intent2);
        } else if (i10 == 4) {
            activity.startService(intent2);
        } else {
            if (i10 != 5) {
                throw new n();
            }
            activity.startForegroundService(intent2);
        }
        Unit unit = Unit.f62964a;
        StrictMode.setVmPolicy(vmPolicy);
        activity.finish();
    }
}

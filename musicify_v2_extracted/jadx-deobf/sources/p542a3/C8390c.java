package p542a3;

import ai.C8537n;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import kotlin.Unit;
import p295O1.C4294h;
import p520Z2.C8144o1;

/* JADX INFO: renamed from: a3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8390c {

    /* JADX INFO: renamed from: a3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29154a;

        static {
            int[] iArr = new int[EnumC8391d.values().length];
            try {
                iArr[EnumC8391d.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8391d.BROADCAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8391d.CALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC8391d.SERVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC8391d.FOREGROUND_SERVICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f29154a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m10901a(Intent intent, C8144o1 c8144o1, int i10, EnumC8391d enumC8391d) {
        Intent intent2 = new Intent();
        intent2.setComponent(enumC8391d == EnumC8391d.ACTIVITY ? c8144o1.f28248o.f28300a : c8144o1.f28248o.f28301b);
        intent2.setData(m10902b(c8144o1, i10, enumC8391d, ""));
        intent2.putExtra("ACTION_TYPE", enumC8391d.name());
        intent2.putExtra("ACTION_INTENT", intent);
        return intent2;
    }

    /* JADX INFO: renamed from: b */
    public static final Uri m10902b(C8144o1 c8144o1, int i10, EnumC8391d enumC8391d, String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("glance-action");
        builder.path(enumC8391d.name());
        builder.appendQueryParameter("appWidgetId", String.valueOf(c8144o1.f28235b));
        builder.appendQueryParameter("viewId", String.valueOf(i10));
        builder.appendQueryParameter("viewSize", C4294h.m6478d(c8144o1.f28243j));
        builder.appendQueryParameter("extraData", str);
        if (c8144o1.f28239f) {
            builder.appendQueryParameter("lazyCollection", String.valueOf(c8144o1.f28244k));
            builder.appendQueryParameter("lazeViewItem", String.valueOf(-1));
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: c */
    public static final void m10903c(Activity activity, Intent intent) {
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
        StrictMode.setVmPolicy(Build.VERSION.SDK_INT >= 31 ? C8406s.m10908a(new StrictMode.VmPolicy.Builder(vmPolicy)).build() : new StrictMode.VmPolicy.Builder().build());
        int i10 = a.f29154a[EnumC8391d.valueOf(stringExtra).ordinal()];
        if (i10 == 1) {
            activity.startActivity(intent2, bundleExtra);
        } else if (i10 == 2 || i10 == 3) {
            activity.sendBroadcast(intent2);
        } else if (i10 == 4) {
            activity.startService(intent2);
        } else {
            if (i10 != 5) {
                throw new C8537n();
            }
            activity.startForegroundService(intent2);
        }
        Unit unit = Unit.f64582a;
        StrictMode.setVmPolicy(vmPolicy);
        activity.finish();
    }
}

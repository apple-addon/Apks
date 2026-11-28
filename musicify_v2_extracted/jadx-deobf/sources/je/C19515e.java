package je;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import com.google.android.gms.common.api.GoogleApiActivity;
import ne.AbstractDialogInterfaceOnClickListenerC20867x;
import ne.C20856m;
import ne.C20864u;
import ne.C20865v;
import ne.C20866w;
import p725k2.C19650j;
import p725k2.C19652l;
import p725k2.C19653m;
import p750le.InterfaceC20364g;
import se.C23188b;

/* JADX INFO: renamed from: je.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19515e extends C19516f {

    /* JADX INFO: renamed from: c */
    public static final Object f62741c = new Object();

    /* JADX INFO: renamed from: d */
    public static final C19515e f62742d = new C19515e();

    /* JADX INFO: renamed from: d */
    public static AlertDialog m25884d(Activity activity, int i10, AbstractDialogInterfaceOnClickListenerC20867x abstractDialogInterfaceOnClickListenerC20867x, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(C20864u.m27432b(activity, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i10 == 1) {
            string = resources.getString(com.apple.android.music.R.string.common_google_play_services_install_button);
        } else if (i10 != 2) {
            string = i10 != 3 ? resources.getString(R.string.ok) : resources.getString(com.apple.android.music.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.apple.android.music.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, abstractDialogInterfaceOnClickListenerC20867x);
        }
        String strM27431a = C20864u.m27431a(activity, i10);
        if (strM27431a != null) {
            builder.setTitle(strM27431a);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    /* JADX INFO: renamed from: g */
    public static void m25885g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ActivityC9033t) {
                C8990H c8990hM12337M = ((ActivityC9033t) activity).m12337M();
                C19521k c19521k = new C19521k();
                C20856m.m27428i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                c19521k.f62753a = alertDialog;
                if (onCancelListener != null) {
                    c19521k.f62754b = onCancelListener;
                }
                c19521k.show(c8990hM12337M, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC19513c dialogFragmentC19513c = new DialogFragmentC19513c();
        C20856m.m27428i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC19513c.f62734a = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC19513c.f62735b = onCancelListener;
        }
        dialogFragmentC19513c.show(fragmentManager, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m25886c(GoogleApiActivity googleApiActivity, int i10, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM25884d = m25884d(googleApiActivity, i10, new C20865v(super.m25889a(i10, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (alertDialogM25884d == null) {
            return;
        }
        m25885g(googleApiActivity, alertDialogM25884d, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: e */
    public final void m25887e(Activity activity, InterfaceC20364g interfaceC20364g, int i10, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM25884d = m25884d(activity, i10, new C20866w(super.m25889a(i10, activity, "d"), interfaceC20364g), onCancelListener);
        if (alertDialogM25884d == null) {
            return;
        }
        m25885g(activity, alertDialogM25884d, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    @TargetApi(20)
    /* JADX INFO: renamed from: f */
    public final void m25888f(Context context, int i10, PendingIntent pendingIntent) {
        int i11;
        new IllegalArgumentException();
        if (i10 == 18) {
            new HandlerC19522l(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strM27435e = i10 == 6 ? C20864u.m27435e(context, "common_google_play_services_resolution_required_title") : C20864u.m27431a(context, i10);
        if (strM27435e == null) {
            strM27435e = context.getResources().getString(com.apple.android.music.R.string.common_google_play_services_notification_ticker);
        }
        String strM27434d = (i10 == 6 || i10 == 19) ? C20864u.m27434d(context, "common_google_play_services_resolution_required_text", C20864u.m27433c(context)) : C20864u.m27432b(context, i10);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        C20856m.m27427h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C19653m c19653m = new C19653m(context, null);
        c19653m.f63402p = true;
        c19653m.m26228d(16, true);
        c19653m.f63391e = C19653m.m26225b(strM27435e);
        C19652l c19652l = new C19652l();
        c19652l.f63386b = C19653m.m26225b(strM27434d);
        c19653m.m26230f(c19652l);
        PackageManager packageManager = context.getPackageManager();
        if (C23188b.f77410a == null) {
            C23188b.f77410a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = C23188b.f77410a.booleanValue();
        int i12 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i13 = context.getApplicationInfo().icon;
            if (i13 != 0) {
                i12 = i13;
            }
            c19653m.f63409w.icon = i12;
            c19653m.f63396j = 2;
            if (C23188b.m29487a(context)) {
                c19653m.f63388b.add(new C19650j(com.apple.android.music.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(com.apple.android.music.R.string.common_open_on_phone)));
            } else {
                c19653m.f63393g = pendingIntent;
            }
        } else {
            c19653m.f63409w.icon = R.drawable.stat_sys_warning;
            c19653m.f63409w.tickerText = C19653m.m26225b(resources.getString(com.apple.android.music.R.string.common_google_play_services_notification_ticker));
            c19653m.f63409w.when = System.currentTimeMillis();
            c19653m.f63393g = pendingIntent;
            c19653m.m26227c(strM27434d);
        }
        synchronized (f62741c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.apple.android.music.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        c19653m.f63406t = "com.google.android.gms.availability";
        Notification notificationM26226a = c19653m.m26226a();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            C19519i.f62746a.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationM26226a);
    }
}

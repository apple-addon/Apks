package p206je;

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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.H;
import com.google.android.gms.common.api.GoogleApiActivity;
import p215k2.j;
import p215k2.l;
import p215k2.m;
import p245le.InterfaceC5402g;
import p283ne.AbstractDialogInterfaceOnClickListenerC5548x;
import p283ne.C5538m;
import p283ne.C5545u;
import p283ne.C5546v;
import p283ne.C5547w;
import p384se.b;

/* JADX INFO: renamed from: je.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5158e extends C5159f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f61152c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C5158e f61153d = new C5158e();

    public static AlertDialog d(Activity activity, int i10, AbstractDialogInterfaceOnClickListenerC5548x abstractDialogInterfaceOnClickListenerC5548x, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(C5545u.b(activity, i10));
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
            builder.setPositiveButton(string, abstractDialogInterfaceOnClickListenerC5548x);
        }
        String strA = C5545u.a(activity, i10);
        if (strA != null) {
            builder.setTitle(strA);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    public static void g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ActivityC2871t) {
                H hM = ((ActivityC2871t) activity).M();
                k kVar = new k();
                C5538m.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                kVar.f61164a = alertDialog;
                if (onCancelListener != null) {
                    kVar.f61165b = onCancelListener;
                }
                kVar.show(hM, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC5156c dialogFragmentC5156c = new DialogFragmentC5156c();
        C5538m.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC5156c.f61145a = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC5156c.f61146b = onCancelListener;
        }
        dialogFragmentC5156c.show(fragmentManager, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i10, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogD = d(googleApiActivity, i10, new C5546v(super.a(i10, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (alertDialogD == null) {
            return;
        }
        g(googleApiActivity, alertDialogD, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void e(Activity activity, InterfaceC5402g interfaceC5402g, int i10, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i10, new C5547w(super.a(i10, activity, "d"), interfaceC5402g), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        g(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    @TargetApi(20)
    public final void f(Context context, int i10, PendingIntent pendingIntent) {
        int i11;
        new IllegalArgumentException();
        if (i10 == 18) {
            new l(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strE = i10 == 6 ? C5545u.e(context, "common_google_play_services_resolution_required_title") : C5545u.a(context, i10);
        if (strE == null) {
            strE = context.getResources().getString(com.apple.android.music.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i10 == 6 || i10 == 19) ? C5545u.d(context, "common_google_play_services_resolution_required_text", C5545u.c(context)) : C5545u.b(context, i10);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        C5538m.h(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        m mVar = new m(context, null);
        mVar.f61799p = true;
        mVar.d(16, true);
        mVar.f61789e = m.b(strE);
        l lVar = new l();
        lVar.f61784b = m.b(strD);
        mVar.f(lVar);
        PackageManager packageManager = context.getPackageManager();
        if (b.f75676a == null) {
            b.f75676a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        boolean zBooleanValue = b.f75676a.booleanValue();
        int i12 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i13 = context.getApplicationInfo().icon;
            if (i13 != 0) {
                i12 = i13;
            }
            mVar.w.icon = i12;
            mVar.f61794j = 2;
            if (b.a(context)) {
                mVar.f61786b.add(new j(com.apple.android.music.R.drawable.common_full_open_on_phone, pendingIntent, resources.getString(com.apple.android.music.R.string.common_open_on_phone)));
            } else {
                mVar.f61791g = pendingIntent;
            }
        } else {
            mVar.w.icon = R.drawable.stat_sys_warning;
            mVar.w.tickerText = m.b(resources.getString(com.apple.android.music.R.string.common_google_play_services_notification_ticker));
            mVar.w.when = System.currentTimeMillis();
            mVar.f61791g = pendingIntent;
            mVar.c(strD);
        }
        synchronized (f61152c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.apple.android.music.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        mVar.f61803t = "com.google.android.gms.availability";
        Notification notificationA = mVar.a();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            i.f61157a.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationA);
    }
}

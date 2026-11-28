package com.apple.android.music.pushnotifications;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.NotificationsEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.model.notifications.ServerAction;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.google.gson.Gson;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p195J3.C2495e;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p282N8.C3938j;
import p475Wh.C7482a;
import p725k2.C19657q;
import p734kb.C19891e;
import p734kb.C19892f;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public static final int CANCEL_ALL_DOWNLOADS_ID = 100;
    public static String NOTIFICATIONS_BUTTON = "NOTIFICATIONS_BUTTON";
    public static String NOTIFICATION_ID = "NOTIFICATION_ID";
    private static final String TAG = "NotificationBroadcastReceiver";
    Handler handler = new Handler();

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.NotificationBroadcastReceiver$1 */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C141561 {

        /* JADX INFO: renamed from: $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes */
        static final /* synthetic */ int[] f49253xefa10ba9;

        /* JADX INFO: renamed from: $SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod */
        static final /* synthetic */ int[] f49254x62f2e0d;

        static {
            int[] iArr = new int[Button.NotificationClicksTypes.values().length];
            f49253xefa10ba9 = iArr;
            try {
                iArr[Button.NotificationClicksTypes.TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49253xefa10ba9[Button.NotificationClicksTypes.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49253xefa10ba9[Button.NotificationClicksTypes.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ServerAction.ServerActionMethod.values().length];
            f49254x62f2e0d = iArr2;
            try {
                iArr2[ServerAction.ServerActionMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49254x62f2e0d[ServerAction.ServerActionMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private Uri adjustDeepLink(String str) {
        Uri uri = Uri.parse(str);
        return uri.getQueryParameter("ls") != null ? uri : uri.buildUpon().appendQueryParameter("ls", "true").build();
    }

    private void cancelAllDownloads() {
        this.handler.post(new RunnableC14161a());
    }

    private void checkActiveNotifications(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            new C19657q(context).f63420a.cancel(null, 0);
            return;
        }
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        if (activeNotifications != null) {
            int i10 = 0;
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                Notification notification = statusBarNotification.getNotification();
                if (notification != null && PushNotificationsService.NOTIFICATIONS_GROUP.equals(notification.getGroup())) {
                    i10++;
                }
            }
            if (i10 <= 1) {
                new C19657q(context).f63420a.cancel(null, 0);
            }
        }
    }

    private void openDeeplink(Context context, String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 31 && str != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.addFlags(131072);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (str.startsWith("musics://")) {
                str = str.replace("musics://", "https://");
            }
            if (str != null) {
                intent.setData(adjustDeepLink(str));
                context.startActivity(intent);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String url;
        C3759m c3759mM26350a;
        int intExtra = 0;
        if (intent != null) {
            Button button = (Button) intent.getParcelableExtra(NOTIFICATIONS_BUTTON);
            intExtra = intent.getIntExtra(NOTIFICATION_ID, 0);
            if (button != null) {
                String string = button.getMetrics().toString();
                ServerAction serverAction = button.getServerAction();
                Objects.toString(serverAction);
                if (serverAction != null) {
                    ServerAction.ServerActionMethod method = serverAction.getMethod();
                    String body = serverAction.getBody();
                    url = serverAction.getUrl();
                    Map<String, String> headers = serverAction.getHeaders();
                    if (method == null) {
                        c3759mM26350a = null;
                        url = null;
                    } else {
                        int i10 = C141561.f49254x62f2e0d[method.ordinal()];
                        if (i10 == 1) {
                            c3759mM26350a = C19892f.m26350a(url, null, headers, BaseResponse.class);
                        } else if (i10 != 2) {
                            c3759mM26350a = null;
                            url = null;
                        } else {
                            Gson gson = C19892f.f64339a;
                            C19981l.m26525g(url, "url");
                            c3759mM26350a = new C3747a(new C19891e(url, body, headers)).m32294i(C25431a.m31570a());
                            url = null;
                        }
                    }
                    if (c3759mM26350a != null) {
                        c3759mM26350a.m32296l(C7482a.f25399c).m32295j(new C2495e(), new C11497D0().m15767a());
                    }
                } else {
                    url = null;
                }
                Button.NotificationClicksTypes type = button.getType();
                if (type != null) {
                    int i11 = C141561.f49253xefa10ba9[type.ordinal()];
                    if (i11 == 1) {
                        if (string != null) {
                            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                            C3938j.m6044c().m6046d(new NotificationsEvent(Event.EventType.notificationAction, NotificationsEvent.TargetType.notification, string));
                        }
                        openDeeplink(context, button.getClientActionDeepLink(), intent.getExtras());
                    } else if (i11 == 2) {
                        if (serverAction == null) {
                            url = button.getClientActionDeepLink();
                        }
                        if (url != null) {
                            openDeeplink(context, url);
                        }
                        if (string != null) {
                            EnumC13331b enumC13331b2 = EnumC13331b.INSTANCE;
                            C3938j.m6044c().m6046d(new NotificationsEvent(Event.EventType.notificationAction, NotificationsEvent.TargetType.button, string));
                        }
                    }
                }
            }
        }
        if (intExtra == 100) {
            cancelAllDownloads();
        }
        new C19657q(context).f63420a.cancel(null, intExtra);
        checkActiveNotifications(context);
        if (Build.VERSION.SDK_INT <= 30) {
            context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
    }

    private void openDeeplink(Context context, String str) {
        openDeeplink(context, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReceive$0(BaseResponse baseResponse) throws Throwable {
    }
}

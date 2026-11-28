package com.apple.android.music.pushnotifications;

import J3.C1334e;
import Mh.m;
import N8.j;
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
import com.apple.android.music.common.D0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.NotificationsEvent;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.model.notifications.ServerAction;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.google.gson.Gson;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p215k2.q;
import p224kb.C5251e;
import p224kb.C5252f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class NotificationBroadcastReceiver extends BroadcastReceiver {
    public static final int CANCEL_ALL_DOWNLOADS_ID = 100;
    public static String NOTIFICATIONS_BUTTON = "NOTIFICATIONS_BUTTON";
    public static String NOTIFICATION_ID = "NOTIFICATION_ID";
    private static final String TAG = "NotificationBroadcastReceiver";
    Handler handler = new Handler();

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.NotificationBroadcastReceiver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod;

        static {
            int[] iArr = new int[Button.NotificationClicksTypes.values().length];
            $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes = iArr;
            try {
                iArr[Button.NotificationClicksTypes.TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes[Button.NotificationClicksTypes.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes[Button.NotificationClicksTypes.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ServerAction.ServerActionMethod.values().length];
            $SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod = iArr2;
            try {
                iArr2[ServerAction.ServerActionMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod[ServerAction.ServerActionMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private Uri adjustDeepLink(String str) {
        Uri uri = Uri.parse(str);
        return uri.getQueryParameter("ls") != null ? uri : uri.buildUpon().appendQueryParameter("ls", "true").build();
    }

    private void cancelAllDownloads() {
        this.handler.post(new a());
    }

    private void checkActiveNotifications(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            new q(context).f61816a.cancel(null, 0);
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
                new q(context).f61816a.cancel(null, 0);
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
        m mVarA;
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
                        mVarA = null;
                        url = null;
                    } else {
                        int i10 = AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod[method.ordinal()];
                        if (i10 == 1) {
                            mVarA = C5252f.a(url, null, headers, BaseResponse.class);
                        } else if (i10 != 2) {
                            mVarA = null;
                            url = null;
                        } else {
                            Gson gson = C5252f.f62724a;
                            l.g(url, "url");
                            mVarA = new Mh.a(new C5251e(url, body, headers)).i(p502yh.a.a());
                            url = null;
                        }
                    }
                    if (mVarA != null) {
                        mVarA.l(Wh.a.f25062c).j(new C1334e(), new D0().a());
                    }
                } else {
                    url = null;
                }
                Button.NotificationClicksTypes type = button.getType();
                if (type != null) {
                    int i11 = AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes[type.ordinal()];
                    if (i11 == 1) {
                        if (string != null) {
                            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                            j.c().d(new NotificationsEvent(Event.EventType.notificationAction, NotificationsEvent.TargetType.notification, string));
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
                            com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
                            j.c().d(new NotificationsEvent(Event.EventType.notificationAction, NotificationsEvent.TargetType.button, string));
                        }
                    }
                }
            }
        }
        if (intExtra == 100) {
            cancelAllDownloads();
        }
        new q(context).f61816a.cancel(null, intExtra);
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

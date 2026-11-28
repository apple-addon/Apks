package com.apple.android.music.pushnotifications.controllers;

import D1.v;
import F9.o;
import G6.g;
import I3.C1283d;
import J3.C1350m;
import J4.C1480w1;
import J4.C1483x;
import M6.d;
import Nj.C1699g;
import Nj.Y;
import Uj.q;
import Xa.h;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AMApplicationObserver;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent;
import com.apple.android.music.common.D0;
import com.apple.android.music.events.FuseCancelSubscriptionEvent;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.events.FuseEvictionAlertEvent;
import com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.NotificationsEvent;
import com.apple.android.music.metrics.b;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.notifications.AccountFlags;
import com.apple.android.music.model.notifications.ApsPayload;
import com.apple.android.music.model.notifications.BookkeeperPayload;
import com.apple.android.music.model.notifications.Button;
import com.apple.android.music.model.notifications.CloudPayload;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.model.notifications.InappPayloadAps;
import com.apple.android.music.model.notifications.Message;
import com.apple.android.music.model.notifications.NotificationSerializer;
import com.apple.android.music.model.notifications.PUPayload;
import com.apple.android.music.model.notifications.Payload;
import com.apple.android.music.model.notifications.PushType;
import com.apple.android.music.model.notifications.SilentPayload;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.pushnotifications.CompressionUtil;
import com.apple.android.music.pushnotifications.ConcertPostNotificationEventData;
import com.apple.android.music.pushnotifications.NotificationBroadcastReceiver;
import com.apple.android.music.pushnotifications.NotificationChannelType;
import com.apple.android.music.pushnotifications.PendingDialog;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.utils.B0;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.bumptech.glide.k;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import gk.B;
import gk.l;
import gk.r;
import gk.w;
import gk.y;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import p015ad.f;
import p080dc.c;
import p108ei.e;
import p182ia.a;
import p200j8.J;
import p202ja.C5107c;
import p202ja.C5121j;
import p202ja.C5141t0;
import p202ja.C5142u;
import p202ja.I0;
import p202ja.L0;
import p202ja.a1;
import p215k2.j;
import p215k2.m;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PushNotificationsService extends FirebaseMessagingService implements a.InterfaceC0705a {
    private static final String KEY_CONTENT_TYPE_GZIP = "application/gzip";
    private static final String KEY_MESSAGE = "message";
    private static final int MAX_VERSION_SUPPORTED = 6;
    public static final String NOTIFICATIONS_CHANNEL_SOCIAL = "SOCIAL";
    public static final String NOTIFICATIONS_GROUP = "NOTIFICATIONS_GROUP";
    public static final int NOTIFICATIONS_GROUP_ID = 0;
    private static final String TAG = "PushNotificationsService";
    private Payload fuseEvictionAlertPayload;
    private PushType pushType;

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.controllers.PushNotificationsService$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$PushType;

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
            int[] iArr2 = new int[Payload.NotificationType.values().length];
            $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType = iArr2;
            try {
                iArr2[Payload.NotificationType.SOCIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType[Payload.NotificationType.CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType[Payload.NotificationType.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[PushType.values().length];
            $SwitchMap$com$apple$android$music$model$notifications$PushType = iArr3;
            try {
                iArr3[PushType.LoudNotification.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FuseSlotEvictionAlertCustomMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FuseSlotEvictionAlert.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.SagaUpdate.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.SubscribedPlaylistUpdate.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FuseStatusUpdate.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.BookkeeperUpdate.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.ForYouUpdated.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.RadioRecentlyPlayedUpdated.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FamilyPermissionRequested.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FamilyPermissionUpdated.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FamilyLeaveEvent.ordinal()] = 12;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.StoreCreditUpdate.ordinal()] = 13;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.GoToStoreUrl.ordinal()] = 14;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.GoToNonStoreUrl.ordinal()] = 15;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.ContentAvailable.ordinal()] = 16;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.DelayedGotoCompleteEvent.ordinal()] = 17;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.RefreshFusePreferences.ordinal()] = 18;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.OttStatusUpdate.ordinal()] = 19;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.NewInAppSubscriptionPurchase.ordinal()] = 20;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.IgnoreSubPriceIncrease.ordinal()] = 21;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.SubscriptionPriceIncrease.ordinal()] = 22;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.WatchListUpdated.ordinal()] = 23;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.RichNotificationWithResponse.ordinal()] = 24;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.InAppLockerUpdated.ordinal()] = 25;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.PanamaPIC.ordinal()] = 26;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FuseCancelSub.ordinal()] = 27;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.InappMessage.ordinal()] = 28;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.UpdateExplicitVerificationPreference.ordinal()] = 29;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.MusicConcertsUpdate.ordinal()] = 30;
            } catch (NoSuchFieldError unused36) {
            }
            int[] iArr4 = new int[Payload.PayloadType.values().length];
            $SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType = iArr4;
            try {
                iArr4[Payload.PayloadType.ProfileStatusChange.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
        }
    }

    private Uri adjustDeepLink(String str) {
        if (str == null) {
            return null;
        }
        Uri uri = Uri.parse(str);
        return uri.getQueryParameter("ls") != null ? uri : uri.buildUpon().appendQueryParameter("ls", "true").build();
    }

    private String getAps(Message message) {
        l aps = message.getAps();
        if (aps == null) {
            return null;
        }
        String string = aps.toString();
        if (!KEY_CONTENT_TYPE_GZIP.equals(message.getContentType())) {
            return string;
        }
        try {
            return CompressionUtil.decompressGzipBase64(string);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private PendingIntent getButtonPendingIntent(Context context, Button button, int i10, Payload payload) {
        button.getTitle();
        Uri uriAdjustDeepLink = adjustDeepLink(button.getClientActionDeepLink());
        Bundle bundle = null;
        if (Build.VERSION.SDK_INT < 31) {
            if (button.getType() == Button.NotificationClicksTypes.TAP && button.getMetrics() != null && button.getMetrics().toString().contains("\"playlistCollaborationRequest\"")) {
                bundle = new Bundle();
                bundle.putString("notificationTitle", payload.getTitle());
                bundle.putString("notificationText", payload.getText());
                bundle.putString("notificationUrl", uriAdjustDeepLink != null ? uriAdjustDeepLink.toString() : "");
            }
            return getButtonPendingIntentWithBroadcast(button, i10, bundle);
        }
        Objects.toString(uriAdjustDeepLink);
        if (button.getServerAction() != null) {
            Objects.toString(button.getServerAction());
            return getButtonPendingIntentWithBroadcast(button, i10, null);
        }
        if (uriAdjustDeepLink == null) {
            Intent intent = new Intent();
            C4153i c4153i = C4153i.f51285a;
            return PendingIntent.getActivity(context, i10, intent, 201326592);
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", uriAdjustDeepLink);
        if (button.getType() == Button.NotificationClicksTypes.TAP && button.getMetrics() != null && button.getMetrics().toString().contains("\"playlistCollaborationRequest\"")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("notificationTitle", payload.getTitle());
            bundle2.putString("notificationText", payload.getText());
            bundle2.putString("notificationUrl", uriAdjustDeepLink.toString());
            intent2.putExtras(bundle2);
        }
        uriAdjustDeepLink.toString();
        C4153i c4153i2 = C4153i.f51285a;
        return PendingIntent.getActivity(context, i10, intent2, 201326592);
    }

    private PendingIntent getButtonPendingIntentWithBroadcast(Button button, int i10, Bundle bundle) {
        button.getTitle();
        Intent intent = new Intent(b.ACTION_CONTEXT_BUTTON + button.getType() + button.getTitle(), null, this, NotificationBroadcastReceiver.class);
        intent.putExtra(NotificationBroadcastReceiver.NOTIFICATIONS_BUTTON, button);
        intent.putExtra(NotificationBroadcastReceiver.NOTIFICATION_ID, i10);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        C4153i c4153i = C4153i.f51285a;
        return PendingIntent.getBroadcast(this, i10, intent, 201326592);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMessageReceived$0(SVMediaError sVMediaError) throws Throwable {
        sVMediaError.code().name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMessageReceived$1(CloudPayload cloudPayload) {
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            return;
        }
        String revisionId = cloudPayload.getRevisionId();
        if (((TextUtils.isEmpty(revisionId) || !TextUtils.isDigitsOnly(revisionId)) ? 0L : Long.parseLong(revisionId)) <= ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q0() || com.apple.android.medialibrary.library.a.d0() == null || !((g) com.apple.android.medialibrary.library.a.d0()).J()) {
            return;
        }
        ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).v0(MediaLibrary.g.Push).j(new C1283d(), o.e());
    }

    private Payload parseNotification(Message message, boolean z10) {
        Payload payload = null;
        if (message == null) {
            return null;
        }
        String aps = getAps(message);
        if (z10) {
            r rVar = B0.f51059a;
            SilentPayload silentPayload = NotificationSerializer.INSTANCE.parseSilentPayload(aps);
            if (silentPayload != null) {
                payload = silentPayload.getPayload();
            }
        } else {
            r rVar2 = B0.f51059a;
            payload = NotificationSerializer.INSTANCE.parsePayload(aps);
        }
        if (payload != null && payload.getVersion() <= 6 && (!payload.getIsExplicit() || L0.d())) {
            int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType[payload.getCategory().ordinal()];
            if (i10 == 1) {
                I0.a(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS.getValue());
                return payload;
            }
            if (i10 == 2) {
                I0.a(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue());
                return payload;
            }
        }
        return payload;
    }

    public static void saveFuseDialogEvent(PushType pushType, Payload payload) {
        Objects.toString(pushType);
        Objects.toString(payload);
        String strV = B0.v(new PendingDialog(pushType.getIndex(), payload));
        int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType[pushType.ordinal()];
        if (i10 != 2 && i10 != 3) {
            if (i10 == 26) {
                a1.f60659a.getClass();
                a1.j().h(a1.f60670m, strV);
                return;
            } else if (i10 != 27) {
                pushType.toString();
                return;
            }
        }
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60709E, strV);
    }

    private m setupInboxSummaryBundleNotification() {
        m mVar = new m(this, NOTIFICATIONS_CHANNEL_SOCIAL);
        mVar.w.icon = R.drawable.app_icon_music_note_cropped_tight;
        mVar.f61798o = true;
        mVar.d(16, true);
        mVar.f61794j = 2;
        mVar.f61797n = NOTIFICATIONS_GROUP;
        return mVar;
    }

    private void updateSubscribedPlaylist(List<String> list) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (aVar.isReady()) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (TextUtils.isDigitsOnly(strTrim)) {
                        arrayList.add(new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_SAGA_ID, Long.parseLong(strTrim)));
                    }
                }
                if (arrayList.size() > 0) {
                    aVar.w0(arrayList, MediaLibrary.g.SubscribedPlaylistManual).j(new C1350m(3), new D0().a());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:2:0x0000, B:4:0x0007, B:7:0x0010, B:10:0x0018, B:19:0x0041, B:21:0x0045, B:23:0x004b, B:15:0x002e, B:17:0x0037), top: B:26:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0045 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:2:0x0000, B:4:0x0007, B:7:0x0010, B:10:0x0018, B:19:0x0041, B:21:0x0045, B:23:0x004b, B:15:0x002e, B:17:0x0037), top: B:26:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:2:0x0000, B:4:0x0007, B:7:0x0010, B:10:0x0018, B:19:0x0041, B:21:0x0045, B:23:0x004b, B:15:0x002e, B:17:0x0037), top: B:26:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // p182ia.a.InterfaceC0705a
    public void onBrowserConnected(C1483x c1483x) {
        Payload payload;
        Object fuseEvictionAlertCustomMessageEvent;
        Object obj;
        Payload payload2;
        try {
            Bundle bundleG = c1483x.g();
            boolean z10 = false;
            if (bundleG != null && bundleG.getBoolean(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK, false)) {
                z10 = true;
            }
            boolean zIsPlaying = c1483x.isPlaying();
            if (z10 || !zIsPlaying) {
                return;
            }
            c1483x.stop();
            int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType[this.pushType.ordinal()];
            if (i10 != 2) {
                payload = null;
                obj = null;
                if (i10 != 3) {
                    payload2 = null;
                } else {
                    fuseEvictionAlertCustomMessageEvent = new FuseEvictionAlertEvent();
                }
                if (obj != null) {
                    if (AMApplicationObserver.f37857h) {
                        saveFuseDialogEvent(this.pushType, payload2);
                    } else {
                        p248lh.b.b().f(obj);
                    }
                }
            }
            payload = this.fuseEvictionAlertPayload;
            fuseEvictionAlertCustomMessageEvent = new FuseEvictionAlertCustomMessageEvent(payload);
            Payload payload3 = payload;
            obj = fuseEvictionAlertCustomMessageEvent;
            payload2 = payload3;
            if (obj != null) {
                if (AMApplicationObserver.f37857h) {
                    saveFuseDialogEvent(this.pushType, payload2);
                } else {
                    p248lh.b.b().f(obj);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        toString();
        a.f(this);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x028a  */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        String string;
        ApsPayload apsPayload;
        BookkeeperPayload bookkeeperPayload;
        int i10 = 4;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c();
        if (AppleMusicApplication.f()) {
            return;
        }
        boolean zIsLoggedIn = v.e().a().isLoggedIn();
        remoteMessage.getFrom();
        if (zIsLoggedIn) {
            remoteMessage.getFrom();
            C5141t0 c5141t0 = C5141t0.f60939a;
            if (((Boolean) C5141t0.a().d(C5141t0.f60942d, Boolean.TRUE)).booleanValue()) {
                if (remoteMessage.getNotification() != null) {
                    remoteMessage.getNotification().getBody();
                }
                Map<String, String> data = remoteMessage.getData();
                if (data.isEmpty()) {
                    c.c(new Exception("onMessageReceived() Empty message, returning early"));
                    return;
                }
                String str = data.get(KEY_MESSAGE);
                Objects.toString(remoteMessage.getData());
                if (str == null) {
                    return;
                }
                r rVar = B0.f51059a;
                NotificationSerializer notificationSerializer = NotificationSerializer.INSTANCE;
                Message message = notificationSerializer.parseMessage(str);
                Objects.toString(message);
                if (message == null) {
                    c.c(new Exception("onMessageReceived() Failed to parse message from messageString: ".concat(str)));
                    return;
                }
                l aps = message.getAps();
                PushType pushType = message.getPushType();
                String str2 = null;
                if (aps != null) {
                    try {
                        string = aps.toString();
                    } catch (Exception unused) {
                        apsPayload = null;
                    }
                } else {
                    string = null;
                }
                apsPayload = notificationSerializer.parseApsPayload(string);
                if (apsPayload != null) {
                    pushType = apsPayload.getPushType();
                }
                Objects.toString(pushType);
                this.pushType = pushType;
                int i11 = AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$PushType[pushType.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                switch (i11) {
                                    case 6:
                                        Qb.a aVar = Qb.a.f15781a;
                                        Continuation<SubscriptionStatus> continuation = new Continuation<SubscriptionStatus>() { // from class: com.apple.android.music.pushnotifications.controllers.PushNotificationsService.2
                                            @Override // kotlin.coroutines.Continuation
                                            public e getContext() {
                                                Xj.c cVar = Y.f13596a;
                                                return q.f22955a;
                                            }

                                            @Override // kotlin.coroutines.Continuation
                                            public void resumeWith(Object obj) {
                                            }
                                        };
                                        aVar.getClass();
                                        Qb.a.c(true, true, continuation);
                                        break;
                                    case 7:
                                        if (aps != null) {
                                            String string2 = aps.toString();
                                            if (string2 == null || string2.length() == 0) {
                                                bookkeeperPayload = null;
                                            } else {
                                                try {
                                                    l lVarE = B0.f51059a.e(string2);
                                                    if (lVarE instanceof y) {
                                                        Constructor declaredConstructor = BookkeeperPayload.class.getDeclaredConstructor(new Class[0]);
                                                        declaredConstructor.setAccessible(true);
                                                        bookkeeperPayload = (BookkeeperPayload) declaredConstructor.newInstance(new Object[0]);
                                                        l lVar = (l) ((y) lVarE).get(AccountProperties.DSID);
                                                        if (lVar != null) {
                                                            B bL = gk.m.l(lVar);
                                                            String strD = bL instanceof w ? null : bL.d();
                                                            if (strD != null) {
                                                                kotlin.jvm.internal.l.d(bookkeeperPayload);
                                                                B0.u(bookkeeperPayload, AccountProperties.DSID, strD);
                                                            }
                                                        }
                                                        l lVar2 = (l) ((y) lVarE).get("domain");
                                                        if (lVar2 != null) {
                                                            B bL2 = gk.m.l(lVar2);
                                                            String strD2 = bL2 instanceof w ? null : bL2.d();
                                                            if (strD2 != null) {
                                                                kotlin.jvm.internal.l.d(bookkeeperPayload);
                                                                B0.u(bookkeeperPayload, "domain", strD2);
                                                            }
                                                        }
                                                        l lVar3 = (l) ((y) lVarE).get("version");
                                                        if (lVar3 != null) {
                                                            B bL3 = gk.m.l(lVar3);
                                                            String strD3 = bL3 instanceof w ? null : bL3.d();
                                                            if (strD3 != null) {
                                                                kotlin.jvm.internal.l.d(bookkeeperPayload);
                                                                B0.u(bookkeeperPayload, "version", strD3);
                                                            }
                                                        }
                                                    } else {
                                                        bookkeeperPayload = null;
                                                    }
                                                    break;
                                                } catch (Exception unused2) {
                                                }
                                            }
                                            if (bookkeeperPayload != null && TextUtils.isDigitsOnly(bookkeeperPayload.getVersion())) {
                                                U9.d.b();
                                                bookkeeperPayload.getVersion();
                                            } else {
                                                str2 = "BookkeeperUpdate: bookkeeperPayload is null or invalid, ignoring sync";
                                            }
                                        } else {
                                            str2 = "BookkeeperUpdate: messageAps is null, skipping";
                                        }
                                        break;
                                    case 8:
                                        p248lh.b.b().f(new RecentlyPlayedUpdateEvent());
                                        break;
                                    case 9:
                                        p248lh.b.b().f(new RadioRecentlyPlayedUpdateEvent());
                                        break;
                                    default:
                                        switch (i11) {
                                            case 26:
                                                if (aps != null) {
                                                    String input = aps.toString();
                                                    kotlin.jvm.internal.l.g(input, "input");
                                                    r rVar2 = B0.f51059a;
                                                    rVar2.getClass();
                                                    PUPayload pUPayload = (PUPayload) rVar2.b(PUPayload.INSTANCE.serializer(), input);
                                                    (pUPayload != null ? Boolean.valueOf(pUPayload.shouldInvokePriceChangeFlow()) : "null").toString();
                                                    if (pUPayload == null) {
                                                        str2 = "PanamaPIC: priceUpdatePayload is null, skipping";
                                                    } else if (!pUPayload.shouldInvokePriceChangeFlow()) {
                                                        a1.f60659a.getClass();
                                                        a1.j().h(a1.f60670m, null);
                                                    } else {
                                                        saveFuseDialogEvent(this.pushType, pUPayload);
                                                    }
                                                } else {
                                                    str2 = "PanamaPIC: messageAps is null, skipping";
                                                }
                                                break;
                                            case 27:
                                                if (!AMApplicationObserver.f37857h) {
                                                    p248lh.b.b().f(new FuseCancelSubscriptionEvent());
                                                } else {
                                                    saveFuseDialogEvent(this.pushType, null);
                                                }
                                                break;
                                            case 28:
                                                InappPayloadAps inappPayloadApsO = B0.o(getAps(message));
                                                if (inappPayloadApsO != null) {
                                                    InappPayload payload = inappPayloadApsO.getPayload();
                                                    if (payload != null) {
                                                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                                                        InappNotificationsDB.getInstance(AppleMusicApplication.a.a()).handleInappNotification(payload);
                                                        C5141t0.a().h(C5141t0.f60940b, Long.valueOf(payload.getSerialNumber()));
                                                    } else {
                                                        str2 = "InappMessage: null InappMessage payload!";
                                                    }
                                                } else {
                                                    str2 = "InappMessage: inappPayloadAps is null, skipping";
                                                }
                                                break;
                                            case 29:
                                                Objects.toString(message.getAccountFlags());
                                                AccountFlags accountFlags = NotificationSerializer.INSTANCE.parseAccountFlags(getAps(message));
                                                if (accountFlags != null) {
                                                    p248lh.b bVarB = p248lh.b.b();
                                                    accountFlags.getVerifiedExpirationDate();
                                                    bVarB.f(new ExplicitTimeStampUpdatedEvent());
                                                } else {
                                                    str2 = "UpdateExplicitVerificationPreference: accountFlags is null, skipping";
                                                }
                                                break;
                                            case 30:
                                                if (apsPayload != null) {
                                                    String aps2 = apsPayload.getAps();
                                                    p202ja.r rVar3 = p202ja.r.f60901a;
                                                    Xj.c cVar = Y.f13596a;
                                                    p200j8.B b10 = (p200j8.B) C1699g.d(Xj.b.f26480b, new C5142u(2, null));
                                                    if (b10 != null) {
                                                        String strF = J.f(b10);
                                                        String strA = C5335f0.z().a().a();
                                                        if (aps2 != null && strF != null && strA != null) {
                                                            PushNotificationsHandler.postNotification(new ConcertPostNotificationEventData(aps2, strF, strA));
                                                        }
                                                    }
                                                } else {
                                                    str2 = "MusicConcertsUpdate: apsPayload is null, skipping";
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else if (com.apple.android.medialibrary.library.a.d0() == null || aps == null) {
                                str2 = "SagaUpdate: library not ready or messageAps is null, skipping";
                            } else {
                                CloudPayload cloudPayload = NotificationSerializer.INSTANCE.parseCloudPayload(aps.toString());
                                if (cloudPayload == null) {
                                    str2 = "SagaUpdate: cloudPayload is null!";
                                } else {
                                    String cloudIds = cloudPayload.getCloudIds();
                                    if (TextUtils.isEmpty(cloudIds) || cloudIds.length() <= 2) {
                                        new Handler(Looper.getMainLooper()).post(new R1.a(cloudPayload, i10));
                                    } else {
                                        updateSubscribedPlaylist(new ArrayList(Arrays.asList(cloudIds.substring(1, cloudIds.length() - 1).split(","))));
                                    }
                                }
                            }
                        }
                    } else if (aps != null) {
                        this.fuseEvictionAlertPayload = parseNotification(message, true);
                    } else {
                        str2 = "FuseSlotEvictionAlertCustomMessage: messageAps is null, skipping";
                    }
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apple.android.music.pushnotifications.controllers.PushNotificationsService.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a.a(PushNotificationsService.this);
                            a.b();
                        }
                    });
                } else if (aps == null) {
                    str2 = "LoudNotification: messageAps is null, skipping";
                } else {
                    Payload notification = parseNotification(message, false);
                    if (notification == null) {
                        str2 = "LoudNotification: loudPayload is null, skipping";
                    } else {
                        Payload.PayloadType payloadType = notification.getPayloadType();
                        Objects.toString(payloadType);
                        if (payloadType == null) {
                            showNotification(notification);
                        } else if (AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType[payloadType.ordinal()] == 1) {
                            h.a aVar2 = h.f26124a;
                            h.a.c();
                        }
                    }
                }
                if (str2 != null) {
                    c.c(new Exception(C1480w1.d("PushNotificationsService::onMessageReceived() ", str2, ", message: ", str)));
                }
            }
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c();
        if (!AppleMusicApplication.f() && A.b.g()) {
            PushNotificationsHandler.sendRegistrationToServer(AppleMusicApplication.a.a(), str);
        }
    }

    public void showNotification(Payload payload) {
        String str;
        Bitmap bitmapCreateNotificationMonogram;
        new p215k2.q(getBaseContext()).f61816a.areNotificationsEnabled();
        String notAfter = payload.getNotAfter();
        if (!TextUtils.isEmpty(notAfter) && TextUtils.isDigitsOnly(notAfter)) {
            if (System.currentTimeMillis() > Long.parseLong(notAfter)) {
                return;
            }
        }
        if (TextUtils.isEmpty(payload.getTitle()) && TextUtils.isEmpty(payload.getText())) {
            return;
        }
        NotificationChannelType notificationChannelType = NotificationChannelType.ARTIST_AND_SHOWS;
        String value = notificationChannelType.getNotificationType().getValue();
        if (payload.getCategory() == Payload.NotificationType.SOCIAL) {
            value = NotificationChannelType.FRIENDS.getNotificationType().getValue();
        } else if (payload.getCategory() == Payload.NotificationType.CONTENT) {
            value = notificationChannelType.getNotificationType().getValue();
        } else {
            Objects.toString(payload.getCategory());
        }
        Objects.toString(payload.getCategory());
        PushNotificationsHandler.setNotificationChannel(value, true);
        C5107c c5107c = C5107c.f60731a;
        Xj.c cVar = Y.f13596a;
        int iIntValue = ((Number) C1699g.d(Xj.b.f26480b, new C5121j(2, null))).intValue();
        m mVar = new m(this, value);
        Notification notification = mVar.w;
        mVar.f61789e = m.b(payload.getTitle());
        mVar.f61794j = 2;
        mVar.f61790f = m.b(payload.getText());
        notification.icon = R.drawable.app_icon_music_note_cropped_tight;
        mVar.d(16, true);
        mVar.f61797n = NOTIFICATIONS_GROUP;
        p215k2.l lVar = new p215k2.l();
        lVar.f61784b = m.b(payload.getText());
        mVar.f(lVar);
        notification.sound = Settings.System.DEFAULT_NOTIFICATION_URI;
        notification.audioStreamType = -1;
        notification.audioAttributes = m.a.a(m.a.d(m.a.c(m.a.b(), 4), 5));
        mVar.f61802s = 1;
        HashMap<String, String> additionalProperties = payload.getAdditionalProperties();
        if (payload.getButtons() != null) {
            for (Button button : payload.getButtons()) {
                if (button != null) {
                    button.getTitle();
                    Objects.toString(button.getType());
                    button.getTargetId();
                    PendingIntent buttonPendingIntent = getButtonPendingIntent(this, button, iIntValue, payload);
                    int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes[button.getType().ordinal()];
                    if (i10 == 1) {
                        mVar.f61791g = buttonPendingIntent;
                    } else if (i10 == 2 || i10 == 3) {
                        mVar.f61786b.add(new j(0, buttonPendingIntent, button.getTitle()));
                    }
                }
            }
        }
        if (payload.getNotificationMetrics() != null) {
            String string = payload.getNotificationMetrics().toString();
            b bVar = b.INSTANCE;
            N8.j.c().d(new NotificationsEvent(Event.EventType.notificationRequest, NotificationsEvent.TargetType.notification, string));
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        m mVar2 = setupInboxSummaryBundleNotification();
        if (mVar2 != null && notificationManager != null) {
            notificationManager.notify(0, mVar2.a());
        }
        String artworkUrl = payload.getArtworkUrl();
        if (!TextUtils.isEmpty(artworkUrl)) {
            artworkUrl = artworkUrl.replace("isq08", "is3");
        }
        try {
            k kVarP = com.bumptech.glide.c.d(getApplicationContext()).p(artworkUrl);
            f fVar = new f();
            kVarP.P(fVar, fVar, kVarP, p103ed.e.f57229b);
            mVar.e(BitmapFactory.decodeFile(((File) fVar.get()).getPath()));
            if (TextUtils.isEmpty(artworkUrl)) {
                if (payload.getCategory() == Payload.NotificationType.SOCIAL && additionalProperties != null && (str = additionalProperties.get("followerName")) != null && (bitmapCreateNotificationMonogram = PushNotificationsHandler.createNotificationMonogram(getBaseContext(), str)) != null) {
                    mVar.e(bitmapCreateNotificationMonogram);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (notificationManager != null) {
            notificationManager.notify(iIntValue, mVar.a());
        }
    }

    @Override // p182ia.a.InterfaceC0705a
    public /* bridge */ /* synthetic */ void onConnectionFailed() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateSubscribedPlaylist$2(com.apple.android.medialibrary.results.j jVar) throws Throwable {
    }
}

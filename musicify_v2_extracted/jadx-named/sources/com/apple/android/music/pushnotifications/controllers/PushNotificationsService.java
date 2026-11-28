package com.apple.android.music.pushnotifications.controllers;

import ad.FutureC8486f;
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
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10523j;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AMApplicationObserver;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.events.FuseCancelSubscriptionEvent;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.events.FuseEvictionAlertEvent;
import com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.NotificationsEvent;
import com.apple.android.music.metrics.EnumC13331b;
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
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.bumptech.glide.C16277k;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p000A.C0001b;
import p067D1.C0767v;
import p118F9.C1369o;
import p136G6.InterfaceC1568g;
import p174I3.C2212d;
import p195J3.C2511m;
import p196J4.C2802w1;
import p196J4.C2806x;
import p259M6.C3651d;
import p282N8.C3938j;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p358R1.RunnableC4922a;
import p428U9.C6675d;
import p436Uj.C6890q;
import p487Xa.C7759h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18088c;
import p622ed.C18272e;
import p625ei.InterfaceC18310e;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18823r;
import p660gk.C18828w;
import p660gk.C18830y;
import p692ia.C19132a;
import p710j8.C19328B;
import p710j8.C19336J;
import p712ja.C19382I0;
import p712ja.C19388L0;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19442j;
import p712ja.C19458r;
import p712ja.C19463t0;
import p712ja.C19464u;
import p725k2.C19650j;
import p725k2.C19652l;
import p725k2.C19653m;
import p725k2.C19657q;
import p753lh.C20390b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PushNotificationsService extends FirebaseMessagingService implements C19132a.a {
    private static final String KEY_CONTENT_TYPE_GZIP = "application/gzip";
    private static final String KEY_MESSAGE = "message";
    private static final int MAX_VERSION_SUPPORTED = 6;
    public static final String NOTIFICATIONS_CHANNEL_SOCIAL = "SOCIAL";
    public static final String NOTIFICATIONS_GROUP = "NOTIFICATIONS_GROUP";
    public static final int NOTIFICATIONS_GROUP_ID = 0;
    private static final String TAG = "PushNotificationsService";
    private Payload fuseEvictionAlertPayload;
    private PushType pushType;

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.controllers.PushNotificationsService$3 */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C141663 {

        /* JADX INFO: renamed from: $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes */
        static final /* synthetic */ int[] f49258xefa10ba9;

        /* JADX INFO: renamed from: $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType */
        static final /* synthetic */ int[] f49259xdc124f13;

        /* JADX INFO: renamed from: $SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType */
        static final /* synthetic */ int[] f49260xd1b2c4da;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$PushType;

        static {
            int[] iArr = new int[Button.NotificationClicksTypes.values().length];
            f49258xefa10ba9 = iArr;
            try {
                iArr[Button.NotificationClicksTypes.TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49258xefa10ba9[Button.NotificationClicksTypes.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49258xefa10ba9[Button.NotificationClicksTypes.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Payload.NotificationType.values().length];
            f49259xdc124f13 = iArr2;
            try {
                iArr2[Payload.NotificationType.SOCIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49259xdc124f13[Payload.NotificationType.CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f49259xdc124f13[Payload.NotificationType.OTHER.ordinal()] = 3;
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
            f49260xd1b2c4da = iArr4;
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
        AbstractC18817l aps = message.getAps();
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
            C15564i c15564i = C15564i.f52666a;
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
        C15564i c15564i2 = C15564i.f52666a;
        return PendingIntent.getActivity(context, i10, intent2, 201326592);
    }

    private PendingIntent getButtonPendingIntentWithBroadcast(Button button, int i10, Bundle bundle) {
        button.getTitle();
        Intent intent = new Intent(EnumC13331b.ACTION_CONTEXT_BUTTON + button.getType() + button.getTitle(), null, this, NotificationBroadcastReceiver.class);
        intent.putExtra(NotificationBroadcastReceiver.NOTIFICATIONS_BUTTON, button);
        intent.putExtra(NotificationBroadcastReceiver.NOTIFICATION_ID, i10);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        C15564i c15564i = C15564i.f52666a;
        return PendingIntent.getBroadcast(this, i10, intent, 201326592);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMessageReceived$0(SVMediaError sVMediaError) throws Throwable {
        sVMediaError.code().name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMessageReceived$1(CloudPayload cloudPayload) {
        if (C10503a.m15114d0() == null) {
            return;
        }
        String revisionId = cloudPayload.getRevisionId();
        if (((TextUtils.isEmpty(revisionId) || !TextUtils.isDigitsOnly(revisionId)) ? 0L : Long.parseLong(revisionId)) <= ((C10503a) C10503a.m15114d0()).m15135q0() || C10503a.m15114d0() == null || !((InterfaceC1568g) C10503a.m15114d0()).mo2671J()) {
            return;
        }
        ((C10503a) C10503a.m15114d0()).m15140v0(MediaLibrary.EnumC10502g.Push).m32295j(new C2212d(), C1369o.m2308e());
    }

    private Payload parseNotification(Message message, boolean z10) {
        Payload payload = null;
        if (message == null) {
            return null;
        }
        String aps = getAps(message);
        if (z10) {
            C18823r c18823r = C15483B0.f52437a;
            SilentPayload silentPayload = NotificationSerializer.INSTANCE.parseSilentPayload(aps);
            if (silentPayload != null) {
                payload = silentPayload.getPayload();
            }
        } else {
            C18823r c18823r2 = C15483B0.f52437a;
            payload = NotificationSerializer.INSTANCE.parsePayload(aps);
        }
        if (payload != null && payload.getVersion() <= 6 && (!payload.getIsExplicit() || C19388L0.m25697d())) {
            int i10 = C141663.f49259xdc124f13[payload.getCategory().ordinal()];
            if (i10 == 1) {
                C19382I0.m25684a(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS.getValue());
                return payload;
            }
            if (i10 == 2) {
                C19382I0.m25684a(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue());
                return payload;
            }
        }
        return payload;
    }

    public static void saveFuseDialogEvent(PushType pushType, Payload payload) {
        Objects.toString(pushType);
        Objects.toString(payload);
        String strM19291v = C15483B0.m19291v(new PendingDialog(pushType.getIndex(), payload));
        int i10 = C141663.$SwitchMap$com$apple$android$music$model$notifications$PushType[pushType.ordinal()];
        if (i10 != 2 && i10 != 3) {
            if (i10 == 26) {
                C19418a1.f62237a.getClass();
                C19418a1.m25769j().m25683h(C19418a1.f62249m, strM19291v);
                return;
            } else if (i10 != 27) {
                pushType.toString();
                return;
            }
        }
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62289E, strM19291v);
    }

    private C19653m setupInboxSummaryBundleNotification() {
        C19653m c19653m = new C19653m(this, NOTIFICATIONS_CHANNEL_SOCIAL);
        c19653m.f63409w.icon = R.drawable.app_icon_music_note_cropped_tight;
        c19653m.f63401o = true;
        c19653m.m26228d(16, true);
        c19653m.f63396j = 2;
        c19653m.f63400n = NOTIFICATIONS_GROUP;
        return c19653m;
    }

    private void updateSubscribedPlaylist(List<String> list) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            C10503a c10503a = (C10503a) mediaLibraryM15114d0;
            if (c10503a.isReady()) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (TextUtils.isDigitsOnly(strTrim)) {
                        arrayList.add(new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_SAGA_ID, Long.parseLong(strTrim)));
                    }
                }
                if (arrayList.size() > 0) {
                    c10503a.m15141w0(arrayList, MediaLibrary.EnumC10502g.SubscribedPlaylistManual).m32295j(new C2511m(3), new C11497D0().m15767a());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:2:0x0000, B:4:0x0007, B:7:0x0010, B:10:0x0018, B:19:0x0041, B:21:0x0045, B:23:0x004b, B:15:0x002e, B:17:0x0037), top: B:26:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0045 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:2:0x0000, B:4:0x0007, B:7:0x0010, B:10:0x0018, B:19:0x0041, B:21:0x0045, B:23:0x004b, B:15:0x002e, B:17:0x0037), top: B:26:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:2:0x0000, B:4:0x0007, B:7:0x0010, B:10:0x0018, B:19:0x0041, B:21:0x0045, B:23:0x004b, B:15:0x002e, B:17:0x0037), top: B:26:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // p692ia.C19132a.a
    public void onBrowserConnected(C2806x c2806x) {
        Payload payload;
        Object fuseEvictionAlertCustomMessageEvent;
        Object obj;
        Payload payload2;
        try {
            Bundle bundleM4108g = c2806x.m4108g();
            boolean z10 = false;
            if (bundleM4108g != null && bundleM4108g.getBoolean(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK, false)) {
                z10 = true;
            }
            boolean zIsPlaying = c2806x.isPlaying();
            if (z10 || !zIsPlaying) {
                return;
            }
            c2806x.stop();
            int i10 = C141663.$SwitchMap$com$apple$android$music$model$notifications$PushType[this.pushType.ordinal()];
            if (i10 != 2) {
                payload = null;
                obj = null;
                if (i10 != 3) {
                    payload2 = null;
                } else {
                    fuseEvictionAlertCustomMessageEvent = new FuseEvictionAlertEvent();
                }
                if (obj != null) {
                    if (AMApplicationObserver.f38454h) {
                        saveFuseDialogEvent(this.pushType, payload2);
                    } else {
                        C20390b.m26863b().m26867f(obj);
                    }
                }
            }
            payload = this.fuseEvictionAlertPayload;
            fuseEvictionAlertCustomMessageEvent = new FuseEvictionAlertCustomMessageEvent(payload);
            Payload payload3 = payload;
            obj = fuseEvictionAlertCustomMessageEvent;
            payload2 = payload3;
            if (obj != null) {
                if (AMApplicationObserver.f38454h) {
                    saveFuseDialogEvent(this.pushType, payload2);
                } else {
                    C20390b.m26863b().m26867f(obj);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        toString();
        C19132a.m25377f(this);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x028a  */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        String string;
        ApsPayload apsPayload;
        BookkeeperPayload bookkeeperPayload;
        int i10 = 4;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c();
        if (AppleMusicApplication.m15183f()) {
            return;
        }
        boolean zIsLoggedIn = C0767v.m1394e().m26791a().isLoggedIn();
        remoteMessage.getFrom();
        if (zIsLoggedIn) {
            remoteMessage.getFrom();
            C19463t0 c19463t0 = C19463t0.f62524a;
            if (((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62527d, Boolean.TRUE)).booleanValue()) {
                if (remoteMessage.getNotification() != null) {
                    remoteMessage.getNotification().getBody();
                }
                Map<String, String> data = remoteMessage.getData();
                if (data.isEmpty()) {
                    C18088c.m24076c(new Exception("onMessageReceived() Empty message, returning early"));
                    return;
                }
                String str = data.get(KEY_MESSAGE);
                Objects.toString(remoteMessage.getData());
                if (str == null) {
                    return;
                }
                C18823r c18823r = C15483B0.f52437a;
                NotificationSerializer notificationSerializer = NotificationSerializer.INSTANCE;
                Message message = notificationSerializer.parseMessage(str);
                Objects.toString(message);
                if (message == null) {
                    C18088c.m24076c(new Exception("onMessageReceived() Failed to parse message from messageString: ".concat(str)));
                    return;
                }
                AbstractC18817l aps = message.getAps();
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
                int i11 = C141663.$SwitchMap$com$apple$android$music$model$notifications$PushType[pushType.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                switch (i11) {
                                    case 6:
                                        C4777a c4777a = C4777a.f15977a;
                                        Continuation<SubscriptionStatus> continuation = new Continuation<SubscriptionStatus>() { // from class: com.apple.android.music.pushnotifications.controllers.PushNotificationsService.2
                                            @Override // kotlin.coroutines.Continuation
                                            public InterfaceC18310e getContext() {
                                                C7858c c7858c = C4087Y.f13770a;
                                                return C6890q.f23247a;
                                            }

                                            @Override // kotlin.coroutines.Continuation
                                            public void resumeWith(Object obj) {
                                            }
                                        };
                                        c4777a.getClass();
                                        C4777a.m7049c(true, true, continuation);
                                        break;
                                    case 7:
                                        if (aps != null) {
                                            String string2 = aps.toString();
                                            if (string2 == null || string2.length() == 0) {
                                                bookkeeperPayload = null;
                                            } else {
                                                try {
                                                    AbstractC18817l abstractC18817lM25054e = C15483B0.f52437a.m25054e(string2);
                                                    if (abstractC18817lM25054e instanceof C18830y) {
                                                        Constructor declaredConstructor = BookkeeperPayload.class.getDeclaredConstructor(new Class[0]);
                                                        declaredConstructor.setAccessible(true);
                                                        bookkeeperPayload = (BookkeeperPayload) declaredConstructor.newInstance(new Object[0]);
                                                        AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get(AccountProperties.DSID);
                                                        if (abstractC18817l != null) {
                                                            AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                                                            String strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                                                            if (strMo25048d != null) {
                                                                C19981l.m26522d(bookkeeperPayload);
                                                                C15483B0.m19290u(bookkeeperPayload, AccountProperties.DSID, strMo25048d);
                                                            }
                                                        }
                                                        AbstractC18817l abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("domain");
                                                        if (abstractC18817l2 != null) {
                                                            AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l2);
                                                            String strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                                                            if (strMo25048d2 != null) {
                                                                C19981l.m26522d(bookkeeperPayload);
                                                                C15483B0.m19290u(bookkeeperPayload, "domain", strMo25048d2);
                                                            }
                                                        }
                                                        AbstractC18817l abstractC18817l3 = (AbstractC18817l) ((C18830y) abstractC18817lM25054e).get("version");
                                                        if (abstractC18817l3 != null) {
                                                            AbstractC18803B abstractC18803BM25070l3 = C18818m.m25070l(abstractC18817l3);
                                                            String strMo25048d3 = abstractC18803BM25070l3 instanceof C18828w ? null : abstractC18803BM25070l3.mo25048d();
                                                            if (strMo25048d3 != null) {
                                                                C19981l.m26522d(bookkeeperPayload);
                                                                C15483B0.m19290u(bookkeeperPayload, "version", strMo25048d3);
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
                                                C6675d.m9037b();
                                                bookkeeperPayload.getVersion();
                                            } else {
                                                str2 = "BookkeeperUpdate: bookkeeperPayload is null or invalid, ignoring sync";
                                            }
                                        } else {
                                            str2 = "BookkeeperUpdate: messageAps is null, skipping";
                                        }
                                        break;
                                    case 8:
                                        C20390b.m26863b().m26867f(new RecentlyPlayedUpdateEvent());
                                        break;
                                    case 9:
                                        C20390b.m26863b().m26867f(new RadioRecentlyPlayedUpdateEvent());
                                        break;
                                    default:
                                        switch (i11) {
                                            case 26:
                                                if (aps != null) {
                                                    String input = aps.toString();
                                                    C19981l.m26525g(input, "input");
                                                    C18823r c18823r2 = C15483B0.f52437a;
                                                    c18823r2.getClass();
                                                    PUPayload pUPayload = (PUPayload) c18823r2.m25051b(PUPayload.INSTANCE.serializer(), input);
                                                    (pUPayload != null ? Boolean.valueOf(pUPayload.shouldInvokePriceChangeFlow()) : "null").toString();
                                                    if (pUPayload == null) {
                                                        str2 = "PanamaPIC: priceUpdatePayload is null, skipping";
                                                    } else if (!pUPayload.shouldInvokePriceChangeFlow()) {
                                                        C19418a1.f62237a.getClass();
                                                        C19418a1.m25769j().m25683h(C19418a1.f62249m, null);
                                                    } else {
                                                        saveFuseDialogEvent(this.pushType, pUPayload);
                                                    }
                                                } else {
                                                    str2 = "PanamaPIC: messageAps is null, skipping";
                                                }
                                                break;
                                            case 27:
                                                if (!AMApplicationObserver.f38454h) {
                                                    C20390b.m26863b().m26867f(new FuseCancelSubscriptionEvent());
                                                } else {
                                                    saveFuseDialogEvent(this.pushType, null);
                                                }
                                                break;
                                            case 28:
                                                InappPayloadAps inappPayloadApsM19284o = C15483B0.m19284o(getAps(message));
                                                if (inappPayloadApsM19284o != null) {
                                                    InappPayload payload = inappPayloadApsM19284o.getPayload();
                                                    if (payload != null) {
                                                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                                                        InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a()).handleInappNotification(payload);
                                                        C19463t0.m25817a().m25683h(C19463t0.f62525b, Long.valueOf(payload.getSerialNumber()));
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
                                                    C20390b c20390bM26863b = C20390b.m26863b();
                                                    accountFlags.getVerifiedExpirationDate();
                                                    c20390bM26863b.m26867f(new ExplicitTimeStampUpdatedEvent());
                                                } else {
                                                    str2 = "UpdateExplicitVerificationPreference: accountFlags is null, skipping";
                                                }
                                                break;
                                            case 30:
                                                if (apsPayload != null) {
                                                    String aps2 = apsPayload.getAps();
                                                    C19458r c19458r = C19458r.f62485a;
                                                    C7858c c7858c = C4087Y.f13770a;
                                                    C19328B c19328b = (C19328B) C4101g.m6222d(ExecutorC7857b.f26834b, new C19464u(2, null));
                                                    if (c19328b != null) {
                                                        String strM25651f = C19336J.m25651f(c19328b);
                                                        String strM16345a = C20236f0.m26744z().m6894a().m16345a();
                                                        if (aps2 != null && strM25651f != null && strM16345a != null) {
                                                            PushNotificationsHandler.postNotification(new ConcertPostNotificationEventData(aps2, strM25651f, strM16345a));
                                                        }
                                                    }
                                                } else {
                                                    str2 = "MusicConcertsUpdate: apsPayload is null, skipping";
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else if (C10503a.m15114d0() == null || aps == null) {
                                str2 = "SagaUpdate: library not ready or messageAps is null, skipping";
                            } else {
                                CloudPayload cloudPayload = NotificationSerializer.INSTANCE.parseCloudPayload(aps.toString());
                                if (cloudPayload == null) {
                                    str2 = "SagaUpdate: cloudPayload is null!";
                                } else {
                                    String cloudIds = cloudPayload.getCloudIds();
                                    if (TextUtils.isEmpty(cloudIds) || cloudIds.length() <= 2) {
                                        new Handler(Looper.getMainLooper()).post(new RunnableC4922a(cloudPayload, i10));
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
                            C19132a.m25372a(PushNotificationsService.this);
                            C19132a.m25373b();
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
                        } else if (C141663.f49260xd1b2c4da[payloadType.ordinal()] == 1) {
                            C7759h.a aVar = C7759h.f26473a;
                            C7759h.a.m10240c();
                        }
                    }
                }
                if (str2 != null) {
                    C18088c.m24076c(new Exception(C2802w1.m4655d("PushNotificationsService::onMessageReceived() ", str2, ", message: ", str)));
                }
            }
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c();
        if (!AppleMusicApplication.m15183f() && C0001b.m7g()) {
            PushNotificationsHandler.sendRegistrationToServer(AppleMusicApplication.C10541a.m15193a(), str);
        }
    }

    public void showNotification(Payload payload) {
        String str;
        Bitmap bitmapCreateNotificationMonogram;
        new C19657q(getBaseContext()).f63420a.areNotificationsEnabled();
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
        C19422c c19422c = C19422c.f62311a;
        C7858c c7858c = C4087Y.f13770a;
        int iIntValue = ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new C19442j(2, null))).intValue();
        C19653m c19653m = new C19653m(this, value);
        Notification notification = c19653m.f63409w;
        c19653m.f63391e = C19653m.m26225b(payload.getTitle());
        c19653m.f63396j = 2;
        c19653m.f63392f = C19653m.m26225b(payload.getText());
        notification.icon = R.drawable.app_icon_music_note_cropped_tight;
        c19653m.m26228d(16, true);
        c19653m.f63400n = NOTIFICATIONS_GROUP;
        C19652l c19652l = new C19652l();
        c19652l.f63386b = C19653m.m26225b(payload.getText());
        c19653m.m26230f(c19652l);
        notification.sound = Settings.System.DEFAULT_NOTIFICATION_URI;
        notification.audioStreamType = -1;
        notification.audioAttributes = C19653m.a.m26231a(C19653m.a.m26234d(C19653m.a.m26233c(C19653m.a.m26232b(), 4), 5));
        c19653m.f63405s = 1;
        HashMap<String, String> additionalProperties = payload.getAdditionalProperties();
        if (payload.getButtons() != null) {
            for (Button button : payload.getButtons()) {
                if (button != null) {
                    button.getTitle();
                    Objects.toString(button.getType());
                    button.getTargetId();
                    PendingIntent buttonPendingIntent = getButtonPendingIntent(this, button, iIntValue, payload);
                    int i10 = C141663.f49258xefa10ba9[button.getType().ordinal()];
                    if (i10 == 1) {
                        c19653m.f63393g = buttonPendingIntent;
                    } else if (i10 == 2 || i10 == 3) {
                        c19653m.f63388b.add(new C19650j(0, buttonPendingIntent, button.getTitle()));
                    }
                }
            }
        }
        if (payload.getNotificationMetrics() != null) {
            String string = payload.getNotificationMetrics().toString();
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C3938j.m6044c().m6046d(new NotificationsEvent(Event.EventType.notificationRequest, NotificationsEvent.TargetType.notification, string));
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        C19653m c19653m2 = setupInboxSummaryBundleNotification();
        if (c19653m2 != null && notificationManager != null) {
            notificationManager.notify(0, c19653m2.m26226a());
        }
        String artworkUrl = payload.getArtworkUrl();
        if (!TextUtils.isEmpty(artworkUrl)) {
            artworkUrl = artworkUrl.replace("isq08", "is3");
        }
        try {
            C16277k c16277kMo9594p = ComponentCallbacks2C16267c.m20094d(getApplicationContext()).mo9594p(artworkUrl);
            FutureC8486f futureC8486f = new FutureC8486f();
            c16277kMo9594p.m20110P(futureC8486f, futureC8486f, c16277kMo9594p, C18272e.f58746b);
            c19653m.m26229e(BitmapFactory.decodeFile(((File) futureC8486f.get()).getPath()));
            if (TextUtils.isEmpty(artworkUrl)) {
                if (payload.getCategory() == Payload.NotificationType.SOCIAL && additionalProperties != null && (str = additionalProperties.get("followerName")) != null && (bitmapCreateNotificationMonogram = PushNotificationsHandler.createNotificationMonogram(getBaseContext(), str)) != null) {
                    c19653m.m26229e(bitmapCreateNotificationMonogram);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (notificationManager != null) {
            notificationManager.notify(iIntValue, c19653m.m26226a());
        }
    }

    @Override // p692ia.C19132a.a
    public /* bridge */ /* synthetic */ void onConnectionFailed() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateSubscribedPlaylist$2(C10523j c10523j) throws Throwable {
    }
}

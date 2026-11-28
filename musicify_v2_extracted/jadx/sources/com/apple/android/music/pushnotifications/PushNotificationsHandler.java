package com.apple.android.music.pushnotifications;

import Ck.W;
import D1.v;
import Dh.g;
import H.C1151a;
import J3.B;
import J3.C1342i;
import J3.F;
import J4.K0;
import M5.j;
import M5.u;
import N5.C;
import N5.Z;
import Nj.Y;
import O2.h;
import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.events.FuseCancelSubscriptionEvent;
import com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent;
import com.apple.android.music.events.FuseEvictionAlertEvent;
import com.apple.android.music.events.FusePUEvent;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.model.notifications.InAppSyncResponse;
import com.apple.android.music.model.notifications.PUPayload;
import com.apple.android.music.model.notifications.PushType;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker;
import com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker;
import com.apple.android.music.storeapi.bplist.i;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.utils.B0;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.H;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import gk.r;
import gk.z;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.l;
import p202ja.C5107c;
import p202ja.C5141t0;
import p202ja.E0;
import p202ja.I0;
import p202ja.L0;
import p202ja.T0;
import p202ja.a1;
import p215k2.q;
import p224kb.n;
import p224kb.o;
import p224kb.p;
import p242la.C5335f0;
import p400tb.f;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PushNotificationsHandler {
    private static final String TAG = "PushNotificationsHandler";
    public static final String TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST = "inapp_notification_periodic_sync";
    public static final String TAG_RESTORE_WORK = "single_restore_work";
    public static final String TAG_SINGLE_SYNC_WORK = "single_sync_work";
    private static final Set<String> notificationChannelIds = new HashSet();

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.PushNotificationsHandler$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass3 implements g<AccountNotificationsStateResponse, m<String>> {
        final /* synthetic */ String val$currentDateString;

        public AnonymousClass3(String str) {
            this.val$currentDateString = str;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public m<String> mo3apply(AccountNotificationsStateResponse accountNotificationsStateResponse) throws Exception {
            List<PushNotificationSetting> pushNotificationSettings = accountNotificationsStateResponse.getPushNotificationSettings();
            ArrayList arrayList = new ArrayList();
            if (pushNotificationSettings.size() > 0) {
                for (PushNotificationSetting pushNotificationSetting : pushNotificationSettings) {
                    if (pushNotificationSetting.getName() != null) {
                        Boolean isEnabled = pushNotificationSetting.getIsEnabled();
                        boolean z10 = isEnabled != null && isEnabled.booleanValue();
                        boolean zA = I0.a(pushNotificationSetting.getName());
                        if (zA != z10 && !z10) {
                            PushNotificationSetting pushNotificationSetting2 = new PushNotificationSetting();
                            pushNotificationSetting2.setName(pushNotificationSetting.getName());
                            pushNotificationSetting2.setIsEnabled(Boolean.valueOf(zA));
                            arrayList.add(pushNotificationSetting2);
                        }
                    }
                }
            }
            if (arrayList.size() <= 0) {
                return m.g(this.val$currentDateString);
            }
            m<BaseResponse> setNotificationsSettingsRequest = PushNotificationsHandler.getSetNotificationsSettingsRequest(arrayList);
            final String str = this.val$currentDateString;
            return setNotificationsSettingsRequest.h(new g() { // from class: com.apple.android.music.pushnotifications.e
                @Override // Dh.g
                /* JADX INFO: renamed from: apply */
                public final Object mo3apply(Object obj) {
                    return PushNotificationsHandler.AnonymousClass3.lambda$apply$0(str, (BaseResponse) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$apply$0(String str, BaseResponse baseResponse) throws Throwable {
            return str;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.PushNotificationsHandler$4, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$PushType;

        static {
            int[] iArr = new int[PushType.values().length];
            $SwitchMap$com$apple$android$music$model$notifications$PushType = iArr;
            try {
                iArr[PushType.FuseSlotEvictionAlert.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FuseSlotEvictionAlertCustomMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.FuseCancelSub.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$apple$android$music$model$notifications$PushType[PushType.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void checkNotificationsSettingsInSync() {
        int time;
        Thread.currentThread().getName();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        if (isOnBoarded() && A.b.g()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
            C5141t0 c5141t0 = C5141t0.f60939a;
            E0 e0A = C5141t0.a();
            O2.e.a<String> aVar = C5141t0.f60944f;
            String str = C5141t0.f60945g;
            String str2 = (String) e0A.d(aVar, str);
            boolean zEquals = str2.equals(str);
            String str3 = simpleDateFormat.format(Calendar.getInstance().getTime());
            if (str2.equals(str)) {
                time = 0;
            } else {
                try {
                    time = (int) ((simpleDateFormat.parse(str3).getTime() - simpleDateFormat.parse(str2).getTime()) / 86400000);
                } catch (ParseException unused) {
                    time = 0;
                }
            }
            if (zEquals || time > 0) {
                p144gc.d.d().getClass();
                if (p144gc.d.f(contextA)) {
                    getNotificationsSettingsRequest().f(new AnonymousClass3(str3)).i(p502yh.a.a()).j(new C1342i(), new D0().a());
                }
            }
        }
        if (getAllowExplicitNeedSync()) {
            sendNotificationAllowExplicitRequest(contextA, L0.d());
        }
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
        boolean zAreNotificationsEnabled = new q(AppleMusicApplication.a.a()).f61816a.areNotificationsEnabled();
        if (getMusicEnabledNeedSync(zAreNotificationsEnabled)) {
            sendNotificationEnableMusicRequest(AppleMusicApplication.a.a(), zAreNotificationsEnabled);
        }
    }

    @TargetApi(26)
    public static void createNotificationChannel(String str, int i10, int i11) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        NotificationManager notificationManager = (NotificationManager) contextA.getSystemService("notification");
        NotificationChannel notificationChannel = new NotificationChannel(str, contextA.getString(i10), i11);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
            notificationChannelIds.add(str);
        }
    }

    public static Bitmap createNotificationMonogram(Context context, String str) {
        int dimension = (int) context.getResources().getDimension(R.dimen.notification_large_icon_width);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(context.getResources().getDrawable(com.apple.android.music.R.drawable.nav_head_monogram_gradient));
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(dimension, dimension));
        View viewInflate = LayoutInflater.from(context).inflate(com.apple.android.music.R.layout.view_badge_monogram, (ViewGroup) frameLayout, true);
        TextView textView = (TextView) viewInflate.findViewById(com.apple.android.music.R.id.monogram_text);
        int i10 = Monogram.f42389f;
        String strF = C4153i.f(str);
        textView.setText(strF.substring(0, Math.min(strF.length(), 2)));
        textView.setTextSize(24.0f);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(dimension, 0), View.MeasureSpec.makeMeasureSpec(dimension, 0));
        viewInflate.layout(0, 0, dimension, dimension);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimension, dimension, Bitmap.Config.ARGB_8888);
        viewInflate.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    private static p400tb.c createRequestOperation(String str, com.apple.android.music.storeapi.bplist.a aVar) {
        tb.c.a aVar2 = new tb.c.a();
        aVar2.e(Request.Method.POST);
        aVar2.f(str);
        aVar2.c("Content-Type", AppleHeaderName.ContentTypePlist);
        aVar2.b(i.a(aVar).getBytes(StandardCharsets.UTF_8));
        aVar2.f76198j.streamMode();
        return aVar2.a();
    }

    private static AccountNotificationsStateResponse createSettingsListRequestBody(String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        PushNotificationSetting pushNotificationSetting = new PushNotificationSetting();
        pushNotificationSetting.setName(str);
        pushNotificationSetting.setIsEnabled(Boolean.valueOf(z10));
        arrayList.add(pushNotificationSetting);
        AccountNotificationsStateResponse accountNotificationsStateResponse = new AccountNotificationsStateResponse();
        accountNotificationsStateResponse.setPushNotificationSettings(arrayList);
        return accountNotificationsStateResponse;
    }

    @TargetApi(26)
    public static void deleteAllNotificationChannels() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        NotificationManager notificationManager = (NotificationManager) AppleMusicApplication.a.a().getSystemService("notification");
        if (notificationManager != null) {
            Iterator<NotificationChannel> it = notificationManager.getNotificationChannels().iterator();
            while (it.hasNext()) {
                String id2 = it.next().getId();
                Set<String> set = notificationChannelIds;
                if (set.contains(id2)) {
                    notificationManager.deleteNotificationChannel(id2);
                    set.remove(id2);
                }
            }
        }
    }

    @TargetApi(26)
    public static void deleteAllSocialNotificationChannels() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        NotificationManager notificationManager = (NotificationManager) AppleMusicApplication.a.a().getSystemService("notification");
        if (notificationManager != null) {
            for (NotificationChannelType notificationChannelType : NotificationChannelType.values()) {
                String value = notificationChannelType.getNotificationType().getValue();
                Set<String> set = notificationChannelIds;
                if (set.contains(value)) {
                    notificationManager.deleteNotificationChannel(notificationChannelType.getNotificationType().getValue());
                    set.remove(value);
                }
            }
            notificationManager.deleteNotificationChannel(PushNotificationsService.NOTIFICATIONS_CHANNEL_SOCIAL);
        }
    }

    @TargetApi(26)
    public static void deleteNotificationChannelById(String str) {
        Set<String> set = notificationChannelIds;
        if (set.contains(str)) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            NotificationManager notificationManager = (NotificationManager) AppleMusicApplication.a.a().getSystemService("notification");
            if (notificationManager == null || notificationManager.getNotificationChannel(str) == null) {
                return;
            }
            notificationManager.deleteNotificationChannel(str);
            set.remove(str);
        }
    }

    public static void enqueueRestoreInappNotificationsJob() {
        Z zE = Z.e();
        if (zE == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        u.a aVar = new u.a(InappNotificationRestoreWorker.class);
        aVar.f12245c.add(TAG_RESTORE_WORK);
        List listL = Bd.c.l(aVar.a());
        if (listL.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new C(zE, null, j.KEEP, listL).h1();
    }

    public static void forceInappNotificationsSyncJob() {
        Z zE = Z.e();
        if (zE == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        u.a aVar = new u.a(InappNotificationSyncWorker.class);
        aVar.f12245c.add("single_sync_work");
        List listL = Bd.c.l(aVar.a());
        if (listL.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new C(zE, null, j.KEEP, listL).h1();
    }

    private static com.apple.android.music.storeapi.bplist.a getAllowExplicitBPlist(String str, boolean z10) {
        HashMap mapB = B.b("guid", str);
        mapB.put("enabled", z10 ? "true" : "false");
        mapB.put("notification-type", "purchase");
        com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
        aVar.a(mapB);
        return aVar;
    }

    private static boolean getAllowExplicitNeedSync() {
        C5141t0 c5141t0 = C5141t0.f60939a;
        return ((Boolean) C5141t0.a().d(C5141t0.f60943e, Boolean.TRUE)).booleanValue();
    }

    private static com.apple.android.music.storeapi.bplist.a getMusicEnabledBPlist(String str, boolean z10) {
        HashMap mapB = B.b("guid", str);
        mapB.put("enableSocial", z10 ? "1" : "0");
        com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
        aVar.a(mapB);
        return aVar;
    }

    private static boolean getMusicEnabledNeedSync(boolean z10) {
        C5141t0 c5141t0 = C5141t0.f60939a;
        E0 e0A = C5141t0.a();
        Boolean bool = Boolean.TRUE;
        boolean z11 = ((Boolean) e0A.d(C5141t0.f60946h, bool)).booleanValue() != z10;
        if (z11) {
            C5141t0.a().h(C5141t0.f60947i, bool);
        }
        return z11;
    }

    public static m<AccountNotificationsStateResponse> getNotificationSettingsFromServer() {
        return getNotificationsSettingsRequest().h(new g<AccountNotificationsStateResponse, AccountNotificationsStateResponse>() { // from class: com.apple.android.music.pushnotifications.PushNotificationsHandler.2
            @Override // Dh.g
            /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AccountNotificationsStateResponse mo3apply(AccountNotificationsStateResponse accountNotificationsStateResponse) {
                for (PushNotificationSetting pushNotificationSetting : accountNotificationsStateResponse.getPushNotificationSettings()) {
                    Boolean isEnabled = pushNotificationSetting.getIsEnabled();
                    boolean z10 = isEnabled != null && isEnabled.booleanValue();
                    if (pushNotificationSetting.getName() != null) {
                        String name = pushNotificationSetting.getName();
                        I0 i10 = I0.f60480a;
                        l.g(name, "name");
                        O2.e.a<Boolean> aVarA = h.a(name);
                        I0.f60480a.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        AppleMusicApplication.a.c().e().h(aVarA, Boolean.valueOf(z10));
                    }
                    if (T0.h()) {
                        AccountNotificationsStateResponse.PushNotificationType typeBySetting = accountNotificationsStateResponse.getTypeBySetting(pushNotificationSetting);
                        if (typeBySetting != null) {
                            PushNotificationsHandler.setNotificationChannel(typeBySetting.getValue(), z10);
                        } else {
                            String str = PushNotificationsHandler.TAG_SINGLE_SYNC_WORK;
                            pushNotificationSetting.getName();
                        }
                    }
                }
                return accountNotificationsStateResponse;
            }
        });
    }

    public static m<AccountNotificationsStateResponse> getNotificationsSettingsRequest() {
        Gson gson = p224kb.q.f62764a;
        return new Mh.a(new p224kb.m()).i(p502yh.a.a());
    }

    private static com.apple.android.music.storeapi.bplist.a getRegistrationBPlist(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("device-name", Oc.c.h().a().J0());
        map.put("environment", str);
        map.put("guid", str3);
        map.put(MVPDLinkQueryParameters.TOKEN, str2.getBytes());
        com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
        aVar.a(map);
        return aVar;
    }

    public static m<BaseResponse> getSetNotificationsSettingsRequest(List<PushNotificationSetting> list) {
        AccountNotificationsStateResponse accountNotificationsStateResponse = new AccountNotificationsStateResponse();
        accountNotificationsStateResponse.setPushNotificationSettings(list);
        return getSetNotificationsSettingsRequest(accountNotificationsStateResponse);
    }

    private static boolean isOnBoarded() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$checkNotificationsSettingsInSync$4(String value) throws Throwable {
        C5141t0 c5141t0 = C5141t0.f60939a;
        l.g(value, "value");
        C5141t0 c5141t1 = C5141t0.f60939a;
        C5141t0.a().h(C5141t0.f60944f, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendNotificationAllowExplicitRequest$2(boolean z10) {
        Thread.currentThread().getName();
        BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
        Uri pushAllowExplicitUrl = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getPushAllowExplicitUrl() : null;
        if (pushAllowExplicitUrl == null) {
            return;
        }
        try {
            f fVarB = createRequestOperation(pushAllowExplicitUrl.toString(), getAllowExplicitBPlist(C5335f0.z().a().a(), z10)).b(Y.f13597b);
            if (fVarB.f76211b.getError() == null) {
                C5141t0.a().h(C5141t0.f60943e, Boolean.FALSE);
            }
            fVarB.f76211b.bodyAsString();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendNotificationEnableMusicRequest$3(boolean z10) {
        Thread.currentThread().getName();
        BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
        Uri pushMusicEnableUrl = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getPushMusicEnableUrl() : null;
        if (pushMusicEnableUrl == null) {
            return;
        }
        try {
            if (createRequestOperation(pushMusicEnableUrl.toString(), getMusicEnabledBPlist(C5335f0.z().a().a(), z10)).b(Y.f13597b).f76211b.getError() == null) {
                C5141t0.a().h(C5141t0.f60947i, Boolean.FALSE);
                C5141t0 c5141t0 = C5141t0.f60939a;
                C5141t0.a().h(C5141t0.f60946h, Boolean.valueOf(z10));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendRegistrationToServer$1(boolean z10, String value) {
        Thread.currentThread().getName();
        C5141t0 c5141t0 = C5141t0.f60939a;
        E0 e0A = C5141t0.a();
        O2.e.a<String> aVar = C5141t0.f60952o;
        String str = (String) e0A.d(aVar, C5141t0.f60953p);
        if (z10 || str.isEmpty() || !str.equals(value)) {
            BagConfig bagConfigB = C1151a.b();
            Uri pushRegisterUrl = bagConfigB != null ? bagConfigB.getPushRegisterUrl() : null;
            if (pushRegisterUrl == null) {
                C5141t0.a().h(aVar, "");
                return;
            }
            try {
                String pushEnvironment = bagConfigB.getPushEnvironment();
                pushRegisterUrl.toString();
                f fVarB = createRequestOperation(pushRegisterUrl.toString(), getRegistrationBPlist(pushEnvironment, value, C5335f0.z().a().a())).b(Y.f13597b);
                if (fVarB.f76211b.getError() == null) {
                    l.g(value, "value");
                    C5141t0.a().h(aVar, value);
                }
                fVarB.f76211b.bodyAsString();
            } catch (Exception unused) {
            }
        }
    }

    public static void postNotification(ConcertPostNotificationEventData concertPostNotificationEventData) {
        P9.f.a(new P9.d(87, concertPostNotificationEventData));
    }

    public static final m<InAppSyncResponse> restoreInappNotifications(Context context) {
        if (F.b() <= 0) {
            return m.e(new Throwable("PushNotificationsHnalder restoreInappNotifications error no dsid"));
        }
        String guid = C5335f0.z().a().a();
        Gson gson = p224kb.q.f62764a;
        l.g(guid, "guid");
        return new Mh.a(new n(guid)).i(p502yh.a.a());
    }

    public static void sendNotificationAllowExplicitRequest(Context context, final boolean z10) {
        String str = TAG;
        Thread.currentThread().getName();
        C5141t0.a().h(C5141t0.f60943e, Boolean.TRUE);
        H.b(str, new Runnable() { // from class: com.apple.android.music.pushnotifications.d
            @Override // java.lang.Runnable
            public final void run() {
                PushNotificationsHandler.lambda$sendNotificationAllowExplicitRequest$2(z10);
            }
        });
    }

    public static void sendNotificationEnableMusicRequest(Context context, final boolean z10) {
        String str = TAG;
        Thread.currentThread().getName();
        C5141t0.a().h(C5141t0.f60947i, Boolean.TRUE);
        H.b(str, new Runnable() { // from class: com.apple.android.music.pushnotifications.b
            @Override // java.lang.Runnable
            public final void run() {
                PushNotificationsHandler.lambda$sendNotificationEnableMusicRequest$3(z10);
            }
        });
    }

    public static void sendRegistrationToServer(Context context) {
        FirebaseMessaging.getInstance().getToken().f(new K0(context));
    }

    @TargetApi(26)
    public static void setNotificationChannel(String str, boolean z10) {
        if (!z10) {
            deleteNotificationChannelById(str);
            return;
        }
        NotificationChannelType notificationChannelType = NotificationChannelType.getNotificationChannelType(str);
        Objects.toString(notificationChannelType);
        if (notificationChannelType != null) {
            createNotificationChannel(str, notificationChannelType.getTitleResId(), 3);
        }
    }

    public static m<BaseResponse> setNotificationSettingsToServer(final String str, final boolean z10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        sendNotificationEnableMusicRequest(AppleMusicApplication.a.a(), true);
        return getSetNotificationsSettingsRequest(createSettingsListRequestBody(str, z10)).h(new g<BaseResponse, BaseResponse>() { // from class: com.apple.android.music.pushnotifications.PushNotificationsHandler.1
            @Override // Dh.g
            /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public BaseResponse mo3apply(BaseResponse baseResponse) {
                if (baseResponse.isSuccess()) {
                    String name = str;
                    boolean z11 = z10;
                    I0 i10 = I0.f60480a;
                    l.g(name, "name");
                    O2.e.a<Boolean> aVarA = h.a(name);
                    I0.f60480a.getClass();
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                    AppleMusicApplication.a.c().e().h(aVarA, Boolean.valueOf(z11));
                }
                return baseResponse;
            }
        });
    }

    public static void showPendingDialogs() {
        PushType pushType;
        C5107c c5107c = C5107c.f60731a;
        c5107c.getClass();
        E0 e0F = C5107c.f();
        O2.e.a<String> aVar = C5107c.f60709E;
        CharSequence charSequence = (CharSequence) e0F.d(aVar, "");
        Object fuseEvictionAlertEvent = null;
        if (charSequence.length() == 0) {
            charSequence = null;
        }
        String str = (String) charSequence;
        c5107c.getClass();
        C5107c.f().h(aVar, null);
        if (str != null) {
            try {
                PendingDialog pendingDialogH = B0.h(str);
                if (pendingDialogH == null || pendingDialogH.getPushType() <= 0 || (pushType = PushType.getPushType(pendingDialogH.getPushType())) == null) {
                    return;
                }
                int i10 = AnonymousClass4.$SwitchMap$com$apple$android$music$model$notifications$PushType[pushType.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            fuseEvictionAlertEvent = new FuseCancelSubscriptionEvent();
                        }
                    } else if (new Date().getTime() - pendingDialogH.getTimestamp() < 600000) {
                        fuseEvictionAlertEvent = new FuseEvictionAlertCustomMessageEvent(pendingDialogH.getPayload());
                    }
                } else if (new Date().getTime() - pendingDialogH.getTimestamp() < 600000) {
                    fuseEvictionAlertEvent = new FuseEvictionAlertEvent();
                }
                if (fuseEvictionAlertEvent != null) {
                    p248lh.b.b().f(fuseEvictionAlertEvent);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static void showPendingPriceChangeDialog() {
        try {
            a1.f60659a.getClass();
            String str = (String) a1.j().d(a1.f60670m, "");
            if (str != null) {
                PendingDialog pendingDialogH = B0.h(str);
                Objects.toString(pendingDialogH);
                if (pendingDialogH == null || pendingDialogH.getPushType() <= 0 || PushType.getPushType(pendingDialogH.getPushType()) != PushType.PanamaPIC) {
                    return;
                }
                p248lh.b bVarB = p248lh.b.b();
                FusePUEvent fusePUEvent = new FusePUEvent();
                fusePUEvent.f43082a = null;
                if (pendingDialogH.getPayload() instanceof PUPayload) {
                    fusePUEvent.f43082a = (PUPayload) pendingDialogH.getPayload();
                } else {
                    fusePUEvent.f43082a = null;
                }
                bVarB.f(fusePUEvent);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final m<InAppSyncResponse> syncInappNotifications(Context context) {
        if (F.b() <= 0) {
            return m.e(new Throwable("PushNotificationsHnalder syncInappNotifications error no dsid"));
        }
        C5141t0 c5141t0 = C5141t0.f60939a;
        long jLongValue = ((Number) C5141t0.a().d(C5141t0.f60940b, 0L)).longValue();
        String guid = C5335f0.z().a().a();
        Gson gson = p224kb.q.f62764a;
        l.g(guid, "guid");
        return new Mh.a(new p(jLongValue, guid)).i(p502yh.a.a());
    }

    public static void sendRegistrationToServer(Context context, String str) {
        sendRegistrationToServer(context, str, false);
    }

    public static void sendRegistrationToServer(Context context, final String str, final boolean z10) {
        String str2 = TAG;
        Thread.currentThread().getName();
        if (v.e().a().isLoggedIn() && str != null) {
            H.b(str2, new Runnable() { // from class: com.apple.android.music.pushnotifications.c
                @Override // java.lang.Runnable
                public final void run() {
                    PushNotificationsHandler.lambda$sendRegistrationToServer$1(z10, str);
                }
            });
        }
    }

    public static m<BaseResponse> getSetNotificationsSettingsRequest(AccountNotificationsStateResponse response) {
        r rVar = B0.f51059a;
        l.g(response, "response");
        z zVar = new z();
        W w = new W(response, 4);
        gk.e eVar = new gk.e();
        w.invoke(eVar);
        zVar.b(eVar.b(), "pushNotificationSettings");
        String jsonBody = zVar.a().toString();
        Gson gson = p224kb.q.f62764a;
        l.g(jsonBody, "jsonBody");
        return new Mh.a(new o(jsonBody)).i(p502yh.a.a());
    }
}

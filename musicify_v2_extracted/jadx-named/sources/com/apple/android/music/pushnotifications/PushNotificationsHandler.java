package com.apple.android.music.pushnotifications;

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
import com.apple.android.music.common.C11497D0;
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
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.utils.C15497H;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p000A.C0001b;
import p035Bd.C0354c;
import p064Ck.C0674W;
import p067D1.C0767v;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p150H.C1787a;
import p195J3.C2446B;
import p195J3.C2454F;
import p195J3.C2503i;
import p196J4.C2590K0;
import p258M5.C3642u;
import p258M5.EnumC3631j;
import p270Mh.C3747a;
import p279N5.C3848C;
import p279N5.C3870Z;
import p292Nj.C4087Y;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p306Oc.C4446c;
import p324P9.C4592d;
import p324P9.C4594f;
import p658gc.C18715d;
import p660gk.C18810e;
import p660gk.C18823r;
import p660gk.C18831z;
import p712ja.C19374E0;
import p712ja.C19382I0;
import p712ja.C19388L0;
import p712ja.C19403T0;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19463t0;
import p725k2.C19657q;
import p734kb.C19899m;
import p734kb.C19900n;
import p734kb.C19901o;
import p734kb.C19902p;
import p734kb.C19903q;
import p753lh.C20390b;
import p883tb.AbstractC23310c;
import p883tb.C23313f;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class PushNotificationsHandler {
    private static final String TAG = "PushNotificationsHandler";
    public static final String TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST = "inapp_notification_periodic_sync";
    public static final String TAG_RESTORE_WORK = "single_restore_work";
    public static final String TAG_SINGLE_SYNC_WORK = "single_sync_work";
    private static final Set<String> notificationChannelIds = new HashSet();

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.PushNotificationsHandler$3 */
    /* JADX INFO: compiled from: MusicApp */
    public class C141593 implements InterfaceC0875g<AccountNotificationsStateResponse, AbstractC25927m<String>> {
        final /* synthetic */ String val$currentDateString;

        public C141593(String str) {
            this.val$currentDateString = str;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public AbstractC25927m<String> mo32311apply(AccountNotificationsStateResponse accountNotificationsStateResponse) throws Exception {
            List<PushNotificationSetting> pushNotificationSettings = accountNotificationsStateResponse.getPushNotificationSettings();
            ArrayList arrayList = new ArrayList();
            if (pushNotificationSettings.size() > 0) {
                for (PushNotificationSetting pushNotificationSetting : pushNotificationSettings) {
                    if (pushNotificationSetting.getName() != null) {
                        Boolean isEnabled = pushNotificationSetting.getIsEnabled();
                        boolean z10 = isEnabled != null && isEnabled.booleanValue();
                        boolean zM25684a = C19382I0.m25684a(pushNotificationSetting.getName());
                        if (zM25684a != z10 && !z10) {
                            PushNotificationSetting pushNotificationSetting2 = new PushNotificationSetting();
                            pushNotificationSetting2.setName(pushNotificationSetting.getName());
                            pushNotificationSetting2.setIsEnabled(Boolean.valueOf(zM25684a));
                            arrayList.add(pushNotificationSetting2);
                        }
                    }
                }
            }
            if (arrayList.size() <= 0) {
                return AbstractC25927m.m32287g(this.val$currentDateString);
            }
            AbstractC25927m<BaseResponse> setNotificationsSettingsRequest = PushNotificationsHandler.getSetNotificationsSettingsRequest(arrayList);
            final String str = this.val$currentDateString;
            return setNotificationsSettingsRequest.m32293h(new InterfaceC0875g() { // from class: com.apple.android.music.pushnotifications.e
                @Override // p083Dh.InterfaceC0875g
                /* JADX INFO: renamed from: apply */
                public final Object mo32311apply(Object obj) {
                    return PushNotificationsHandler.C141593.lambda$apply$0(str, (BaseResponse) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$apply$0(String str, BaseResponse baseResponse) throws Throwable {
            return str;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.PushNotificationsHandler$4 */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C141604 {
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        if (isOnBoarded() && C0001b.m7g()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
            C19463t0 c19463t0 = C19463t0.f62524a;
            C19374E0 c19374e0M25817a = C19463t0.m25817a();
            AbstractC4310e.a<String> aVar = C19463t0.f62529f;
            String str = C19463t0.f62530g;
            String str2 = (String) c19374e0M25817a.m25679d(aVar, str);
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
                C18715d.m24829d().getClass();
                if (C18715d.m24831f(contextM15193a)) {
                    getNotificationsSettingsRequest().m32292f(new C141593(str3)).m32294i(C25431a.m31570a()).m32295j(new C2503i(), new C11497D0().m15767a());
                }
            }
        }
        if (getAllowExplicitNeedSync()) {
            sendNotificationAllowExplicitRequest(contextM15193a, C19388L0.m25697d());
        }
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
        boolean zAreNotificationsEnabled = new C19657q(AppleMusicApplication.C10541a.m15193a()).f63420a.areNotificationsEnabled();
        if (getMusicEnabledNeedSync(zAreNotificationsEnabled)) {
            sendNotificationEnableMusicRequest(AppleMusicApplication.C10541a.m15193a(), zAreNotificationsEnabled);
        }
    }

    @TargetApi(26)
    public static void createNotificationChannel(String str, int i10, int i11) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        NotificationManager notificationManager = (NotificationManager) contextM15193a.getSystemService("notification");
        NotificationChannel notificationChannel = new NotificationChannel(str, contextM15193a.getString(i10), i11);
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
        int i10 = Monogram.f43588f;
        String strM19423f = C15564i.m19423f(str);
        textView.setText(strM19423f.substring(0, Math.min(strM19423f.length(), 2)));
        textView.setTextSize(24.0f);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(dimension, 0), View.MeasureSpec.makeMeasureSpec(dimension, 0));
        viewInflate.layout(0, 0, dimension, dimension);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimension, dimension, Bitmap.Config.ARGB_8888);
        viewInflate.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    private static AbstractC23310c createRequestOperation(String str, C15325a c15325a) {
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        aVar.m29622e(Request.Method.POST);
        aVar.m29623f(str);
        aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
        aVar.m29619b(C15333i.m19208a(c15325a).getBytes(StandardCharsets.UTF_8));
        aVar.f77943j.streamMode();
        return aVar.m29618a();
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        NotificationManager notificationManager = (NotificationManager) AppleMusicApplication.C10541a.m15193a().getSystemService("notification");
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        NotificationManager notificationManager = (NotificationManager) AppleMusicApplication.C10541a.m15193a().getSystemService("notification");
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
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            NotificationManager notificationManager = (NotificationManager) AppleMusicApplication.C10541a.m15193a().getSystemService("notification");
            if (notificationManager == null || notificationManager.getNotificationChannel(str) == null) {
                return;
            }
            notificationManager.deleteNotificationChannel(str);
            set.remove(str);
        }
    }

    public static void enqueueRestoreInappNotificationsJob() {
        C3870Z c3870zM5948e = C3870Z.m5948e();
        if (c3870zM5948e == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        C3642u.a aVar = new C3642u.a(InappNotificationRestoreWorker.class);
        aVar.f12397c.add(TAG_RESTORE_WORK);
        List listM568l = C0354c.m568l(aVar.m5630a());
        if (listM568l.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new C3848C(c3870zM5948e, null, EnumC3631j.KEEP, listM568l).m5943h1();
    }

    public static void forceInappNotificationsSyncJob() {
        C3870Z c3870zM5948e = C3870Z.m5948e();
        if (c3870zM5948e == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        C3642u.a aVar = new C3642u.a(InappNotificationSyncWorker.class);
        aVar.f12397c.add("single_sync_work");
        List listM568l = C0354c.m568l(aVar.m5630a());
        if (listM568l.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new C3848C(c3870zM5948e, null, EnumC3631j.KEEP, listM568l).m5943h1();
    }

    private static C15325a getAllowExplicitBPlist(String str, boolean z10) {
        HashMap mapM3848b = C2446B.m3848b("guid", str);
        mapM3848b.put("enabled", z10 ? "true" : "false");
        mapM3848b.put("notification-type", "purchase");
        C15325a c15325a = new C15325a();
        c15325a.m19187a(mapM3848b);
        return c15325a;
    }

    private static boolean getAllowExplicitNeedSync() {
        C19463t0 c19463t0 = C19463t0.f62524a;
        return ((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62528e, Boolean.TRUE)).booleanValue();
    }

    private static C15325a getMusicEnabledBPlist(String str, boolean z10) {
        HashMap mapM3848b = C2446B.m3848b("guid", str);
        mapM3848b.put("enableSocial", z10 ? "1" : "0");
        C15325a c15325a = new C15325a();
        c15325a.m19187a(mapM3848b);
        return c15325a;
    }

    private static boolean getMusicEnabledNeedSync(boolean z10) {
        C19463t0 c19463t0 = C19463t0.f62524a;
        C19374E0 c19374e0M25817a = C19463t0.m25817a();
        Boolean bool = Boolean.TRUE;
        boolean z11 = ((Boolean) c19374e0M25817a.m25679d(C19463t0.f62531h, bool)).booleanValue() != z10;
        if (z11) {
            C19463t0.m25817a().m25683h(C19463t0.f62532i, bool);
        }
        return z11;
    }

    public static AbstractC25927m<AccountNotificationsStateResponse> getNotificationSettingsFromServer() {
        return getNotificationsSettingsRequest().m32293h(new InterfaceC0875g<AccountNotificationsStateResponse, AccountNotificationsStateResponse>() { // from class: com.apple.android.music.pushnotifications.PushNotificationsHandler.2
            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AccountNotificationsStateResponse mo32311apply(AccountNotificationsStateResponse accountNotificationsStateResponse) {
                for (PushNotificationSetting pushNotificationSetting : accountNotificationsStateResponse.getPushNotificationSettings()) {
                    Boolean isEnabled = pushNotificationSetting.getIsEnabled();
                    boolean z10 = isEnabled != null && isEnabled.booleanValue();
                    if (pushNotificationSetting.getName() != null) {
                        String name = pushNotificationSetting.getName();
                        C19382I0 c19382i0 = C19382I0.f62053a;
                        C19981l.m26525g(name, "name");
                        AbstractC4310e.a<Boolean> aVarM6542a = C4313h.m6542a(name);
                        C19382I0.f62053a.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        AppleMusicApplication.C10541a.m15195c().m15187e().m25683h(aVarM6542a, Boolean.valueOf(z10));
                    }
                    if (C19403T0.m25720h()) {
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

    public static AbstractC25927m<AccountNotificationsStateResponse> getNotificationsSettingsRequest() {
        Gson gson = C19903q.f64379a;
        return new C3747a(new C19899m()).m32294i(C25431a.m31570a());
    }

    private static C15325a getRegistrationBPlist(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("device-name", C4446c.m6770h().m26776a().m1277J0());
        map.put("environment", str);
        map.put("guid", str3);
        map.put(MVPDLinkQueryParameters.TOKEN, str2.getBytes());
        C15325a c15325a = new C15325a();
        c15325a.m19187a(map);
        return c15325a;
    }

    public static AbstractC25927m<BaseResponse> getSetNotificationsSettingsRequest(List<PushNotificationSetting> list) {
        AccountNotificationsStateResponse accountNotificationsStateResponse = new AccountNotificationsStateResponse();
        accountNotificationsStateResponse.setPushNotificationSettings(list);
        return getSetNotificationsSettingsRequest(accountNotificationsStateResponse);
    }

    private static boolean isOnBoarded() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$checkNotificationsSettingsInSync$4(String value) throws Throwable {
        C19463t0 c19463t0 = C19463t0.f62524a;
        C19981l.m26525g(value, "value");
        C19463t0 c19463t1 = C19463t0.f62524a;
        C19463t0.m25817a().m25683h(C19463t0.f62529f, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendNotificationAllowExplicitRequest$2(boolean z10) {
        Thread.currentThread().getName();
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        Uri pushAllowExplicitUrl = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getPushAllowExplicitUrl() : null;
        if (pushAllowExplicitUrl == null) {
            return;
        }
        try {
            C23313f c23313fM29617b = createRequestOperation(pushAllowExplicitUrl.toString(), getAllowExplicitBPlist(C20236f0.m26744z().m6894a().m16345a(), z10)).m29617b(C4087Y.f13771b);
            if (c23313fM29617b.f77956b.getError() == null) {
                C19463t0.m25817a().m25683h(C19463t0.f62528e, Boolean.FALSE);
            }
            c23313fM29617b.f77956b.bodyAsString();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendNotificationEnableMusicRequest$3(boolean z10) {
        Thread.currentThread().getName();
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        Uri pushMusicEnableUrl = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getPushMusicEnableUrl() : null;
        if (pushMusicEnableUrl == null) {
            return;
        }
        try {
            if (createRequestOperation(pushMusicEnableUrl.toString(), getMusicEnabledBPlist(C20236f0.m26744z().m6894a().m16345a(), z10)).m29617b(C4087Y.f13771b).f77956b.getError() == null) {
                C19463t0.m25817a().m25683h(C19463t0.f62532i, Boolean.FALSE);
                C19463t0 c19463t0 = C19463t0.f62524a;
                C19463t0.m25817a().m25683h(C19463t0.f62531h, Boolean.valueOf(z10));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendRegistrationToServer$1(boolean z10, String value) {
        Thread.currentThread().getName();
        C19463t0 c19463t0 = C19463t0.f62524a;
        C19374E0 c19374e0M25817a = C19463t0.m25817a();
        AbstractC4310e.a<String> aVar = C19463t0.f62538o;
        String str = (String) c19374e0M25817a.m25679d(aVar, C19463t0.f62539p);
        if (z10 || str.isEmpty() || !str.equals(value)) {
            BagConfig bagConfigM3016b = C1787a.m3016b();
            Uri pushRegisterUrl = bagConfigM3016b != null ? bagConfigM3016b.getPushRegisterUrl() : null;
            if (pushRegisterUrl == null) {
                C19463t0.m25817a().m25683h(aVar, "");
                return;
            }
            try {
                String pushEnvironment = bagConfigM3016b.getPushEnvironment();
                pushRegisterUrl.toString();
                C23313f c23313fM29617b = createRequestOperation(pushRegisterUrl.toString(), getRegistrationBPlist(pushEnvironment, value, C20236f0.m26744z().m6894a().m16345a())).m29617b(C4087Y.f13771b);
                if (c23313fM29617b.f77956b.getError() == null) {
                    C19981l.m26525g(value, "value");
                    C19463t0.m25817a().m25683h(aVar, value);
                }
                c23313fM29617b.f77956b.bodyAsString();
            } catch (Exception unused) {
            }
        }
    }

    public static void postNotification(ConcertPostNotificationEventData concertPostNotificationEventData) {
        C4594f.m6896a(new C4592d(87, concertPostNotificationEventData));
    }

    public static final AbstractC25927m<InAppSyncResponse> restoreInappNotifications(Context context) {
        if (C2454F.m3864b() <= 0) {
            return AbstractC25927m.m32286e(new Throwable("PushNotificationsHnalder restoreInappNotifications error no dsid"));
        }
        String guid = C20236f0.m26744z().m6894a().m16345a();
        Gson gson = C19903q.f64379a;
        C19981l.m26525g(guid, "guid");
        return new C3747a(new C19900n(guid)).m32294i(C25431a.m31570a());
    }

    public static void sendNotificationAllowExplicitRequest(Context context, final boolean z10) {
        String str = TAG;
        Thread.currentThread().getName();
        C19463t0.m25817a().m25683h(C19463t0.f62528e, Boolean.TRUE);
        C15497H.m19338b(str, new Runnable() { // from class: com.apple.android.music.pushnotifications.d
            @Override // java.lang.Runnable
            public final void run() {
                PushNotificationsHandler.lambda$sendNotificationAllowExplicitRequest$2(z10);
            }
        });
    }

    public static void sendNotificationEnableMusicRequest(Context context, final boolean z10) {
        String str = TAG;
        Thread.currentThread().getName();
        C19463t0.m25817a().m25683h(C19463t0.f62532i, Boolean.TRUE);
        C15497H.m19338b(str, new Runnable() { // from class: com.apple.android.music.pushnotifications.b
            @Override // java.lang.Runnable
            public final void run() {
                PushNotificationsHandler.lambda$sendNotificationEnableMusicRequest$3(z10);
            }
        });
    }

    public static void sendRegistrationToServer(Context context) {
        FirebaseMessaging.getInstance().getToken().mo9666f(new C2590K0(context));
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

    public static AbstractC25927m<BaseResponse> setNotificationSettingsToServer(final String str, final boolean z10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        sendNotificationEnableMusicRequest(AppleMusicApplication.C10541a.m15193a(), true);
        return getSetNotificationsSettingsRequest(createSettingsListRequestBody(str, z10)).m32293h(new InterfaceC0875g<BaseResponse, BaseResponse>() { // from class: com.apple.android.music.pushnotifications.PushNotificationsHandler.1
            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public BaseResponse mo32311apply(BaseResponse baseResponse) {
                if (baseResponse.isSuccess()) {
                    String name = str;
                    boolean z11 = z10;
                    C19382I0 c19382i0 = C19382I0.f62053a;
                    C19981l.m26525g(name, "name");
                    AbstractC4310e.a<Boolean> aVarM6542a = C4313h.m6542a(name);
                    C19382I0.f62053a.getClass();
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                    AppleMusicApplication.C10541a.m15195c().m15187e().m25683h(aVarM6542a, Boolean.valueOf(z11));
                }
                return baseResponse;
            }
        });
    }

    public static void showPendingDialogs() {
        PushType pushType;
        C19422c c19422c = C19422c.f62311a;
        c19422c.getClass();
        C19374E0 c19374e0M25780f = C19422c.m25780f();
        AbstractC4310e.a<String> aVar = C19422c.f62289E;
        CharSequence charSequence = (CharSequence) c19374e0M25780f.m25679d(aVar, "");
        Object fuseEvictionAlertEvent = null;
        if (charSequence.length() == 0) {
            charSequence = null;
        }
        String str = (String) charSequence;
        c19422c.getClass();
        C19422c.m25780f().m25683h(aVar, null);
        if (str != null) {
            try {
                PendingDialog pendingDialogM19277h = C15483B0.m19277h(str);
                if (pendingDialogM19277h == null || pendingDialogM19277h.getPushType() <= 0 || (pushType = PushType.getPushType(pendingDialogM19277h.getPushType())) == null) {
                    return;
                }
                int i10 = C141604.$SwitchMap$com$apple$android$music$model$notifications$PushType[pushType.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            fuseEvictionAlertEvent = new FuseCancelSubscriptionEvent();
                        }
                    } else if (new Date().getTime() - pendingDialogM19277h.getTimestamp() < 600000) {
                        fuseEvictionAlertEvent = new FuseEvictionAlertCustomMessageEvent(pendingDialogM19277h.getPayload());
                    }
                } else if (new Date().getTime() - pendingDialogM19277h.getTimestamp() < 600000) {
                    fuseEvictionAlertEvent = new FuseEvictionAlertEvent();
                }
                if (fuseEvictionAlertEvent != null) {
                    C20390b.m26863b().m26867f(fuseEvictionAlertEvent);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static void showPendingPriceChangeDialog() {
        try {
            C19418a1.f62237a.getClass();
            String str = (String) C19418a1.m25769j().m25679d(C19418a1.f62249m, "");
            if (str != null) {
                PendingDialog pendingDialogM19277h = C15483B0.m19277h(str);
                Objects.toString(pendingDialogM19277h);
                if (pendingDialogM19277h == null || pendingDialogM19277h.getPushType() <= 0 || PushType.getPushType(pendingDialogM19277h.getPushType()) != PushType.PanamaPIC) {
                    return;
                }
                C20390b c20390bM26863b = C20390b.m26863b();
                FusePUEvent fusePUEvent = new FusePUEvent();
                fusePUEvent.f44294a = null;
                if (pendingDialogM19277h.getPayload() instanceof PUPayload) {
                    fusePUEvent.f44294a = (PUPayload) pendingDialogM19277h.getPayload();
                } else {
                    fusePUEvent.f44294a = null;
                }
                c20390bM26863b.m26867f(fusePUEvent);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final AbstractC25927m<InAppSyncResponse> syncInappNotifications(Context context) {
        if (C2454F.m3864b() <= 0) {
            return AbstractC25927m.m32286e(new Throwable("PushNotificationsHnalder syncInappNotifications error no dsid"));
        }
        C19463t0 c19463t0 = C19463t0.f62524a;
        long jLongValue = ((Number) C19463t0.m25817a().m25679d(C19463t0.f62525b, 0L)).longValue();
        String guid = C20236f0.m26744z().m6894a().m16345a();
        Gson gson = C19903q.f64379a;
        C19981l.m26525g(guid, "guid");
        return new C3747a(new C19902p(jLongValue, guid)).m32294i(C25431a.m31570a());
    }

    public static void sendRegistrationToServer(Context context, String str) {
        sendRegistrationToServer(context, str, false);
    }

    public static void sendRegistrationToServer(Context context, final String str, final boolean z10) {
        String str2 = TAG;
        Thread.currentThread().getName();
        if (C0767v.m1394e().m26791a().isLoggedIn() && str != null) {
            C15497H.m19338b(str2, new Runnable() { // from class: com.apple.android.music.pushnotifications.c
                @Override // java.lang.Runnable
                public final void run() {
                    PushNotificationsHandler.lambda$sendRegistrationToServer$1(z10, str);
                }
            });
        }
    }

    public static AbstractC25927m<BaseResponse> getSetNotificationsSettingsRequest(AccountNotificationsStateResponse response) {
        C18823r c18823r = C15483B0.f52437a;
        C19981l.m26525g(response, "response");
        C18831z c18831z = new C18831z();
        C0674W c0674w = new C0674W(response, 4);
        C18810e c18810e = new C18810e();
        c0674w.invoke(c18810e);
        c18831z.m25080b(c18810e.m25056b(), "pushNotificationSettings");
        String jsonBody = c18831z.m25079a().toString();
        Gson gson = C19903q.f64379a;
        C19981l.m26525g(jsonBody, "jsonBody");
        return new C3747a(new C19901o(jsonBody)).m32294i(C25431a.m31570a());
    }
}

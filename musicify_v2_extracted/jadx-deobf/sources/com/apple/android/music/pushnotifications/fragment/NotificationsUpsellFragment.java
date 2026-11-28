package com.apple.android.music.pushnotifications.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9165e0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10946X;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10955a;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.ViewOnClickListenerC11730B;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.profiles.ArtistViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p196J4.C2605N0;
import p485X8.C7744t;
import p661h.AbstractC18834c;
import p681i.C19025e;
import p694ic.C19139c;
import p829q8.AbstractC22293Z;
import p881t8.C23301b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00190\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Landroidx/lifecycle/e0$c;", "getViewModelFactory", "()Landroidx/lifecycle/e0$c;", "Landroid/os/Bundle;", "arguments", "Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "getNotificationUpsellType", "(Landroid/os/Bundle;)Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "", "setupButtonViews", "launchPushNotificationsSystemPermissionDialog", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "getMetricPageContext", "notificationUpsellType", "Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "Lq8/Z;", "mBinding", "Lq8/Z;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "vm$delegate", "Lai/k;", "getVm", "()Lcom/apple/android/music/profiles/GenericProfileViewModel;", "vm", "Lh/c;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "Lh/c;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationsUpsellFragment extends BaseActivityFragment {
    private AbstractC22293Z mBinding;
    private NotificationUpsellType notificationUpsellType;
    private final AbstractC18834c<String> requestPermissionLauncher;

    /* JADX INFO: renamed from: vm$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k vm;
    public static final int $stable = 8;
    private static final String TAG = "NotificationsUpsellFragment";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NotificationUpsellType.values().length];
            try {
                iArr[NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NotificationsUpsellFragment() {
        C7744t c7744t = new C7744t(this, 3);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14170x87979a8d(new C14169x87979a8c(this)));
        this.vm = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(GenericProfileViewModel.class), new C14171x87979a8e(interfaceC8534kM11030a), new C14172x87979a8f(null, interfaceC8534kM11030a), c7744t);
        AbstractC18834c<String> abstractC18834cRegisterForActivityResult = registerForActivityResult(new C19025e(), new C2605N0(this, 10));
        C19981l.m26524f(abstractC18834cRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = abstractC18834cRegisterForActivityResult;
    }

    private final NotificationUpsellType getNotificationUpsellType(Bundle arguments) {
        NotificationUpsellType notificationUpsellType;
        if (Build.VERSION.SDK_INT > 32) {
            return (arguments == null || (notificationUpsellType = (NotificationUpsellType) arguments.getSerializable("notificationUpsellDialogType", NotificationUpsellType.class)) == null) ? NotificationUpsellType.NOTIFICATION_UPSELL_NONE : notificationUpsellType;
        }
        Object obj = arguments != null ? arguments.get("notificationUpsellDialogType") : null;
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.pushnotifications.fragment.NotificationUpsellType");
        return (NotificationUpsellType) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C9165e0.c getViewModelFactory() {
        return new C19139c(getActivity(), getArguments());
    }

    private final GenericProfileViewModel getVm() {
        return (GenericProfileViewModel) this.vm.getValue();
    }

    private final void launchPushNotificationsSystemPermissionDialog() {
        if (Build.VERSION.SDK_INT > 32) {
            this.requestPermissionLauncher.mo12333a("android.permission.POST_NOTIFICATIONS", null);
        }
    }

    private final void setupButtonViews() {
        AbstractC22293Z abstractC22293Z = this.mBinding;
        if (abstractC22293Z == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22293Z.f73373Z.setOnClickListener(new ViewOnClickListenerC10946X(this, 1));
        AbstractC22293Z abstractC22293Z2 = this.mBinding;
        if (abstractC22293Z2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22293Z2.f73372Y.setOnClickListener(new ViewOnClickListenerC11730B(this, 1));
        AbstractC22293Z abstractC22293Z3 = this.mBinding;
        if (abstractC22293Z3 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22293Z3.f73371X.setOnClickListener(new ViewOnClickListenerC10955a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtonViews$lambda$2(NotificationsUpsellFragment notificationsUpsellFragment, View view) {
        NotificationUpsellType notificationUpsellType = notificationsUpsellFragment.notificationUpsellType;
        int i10 = notificationUpsellType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[notificationUpsellType.ordinal()];
        if (i10 == 1) {
            notificationsUpsellFragment.launchPushNotificationsSystemPermissionDialog();
            notificationsUpsellFragment.finish();
        } else {
            if (i10 != 2) {
                return;
            }
            if (notificationsUpsellFragment.getVm() instanceof ArtistViewModel) {
                GenericProfileViewModel vm = notificationsUpsellFragment.getVm();
                C19981l.m26523e(vm, "null cannot be cast to non-null type com.apple.android.music.profiles.ArtistViewModel");
                String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue();
                C19981l.m26524f(value, "getValue(...)");
                ((ArtistViewModel) vm).enableNewMusicNotifications(value, true);
            }
            notificationsUpsellFragment.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtonViews$lambda$4(NotificationsUpsellFragment notificationsUpsellFragment, View view) {
        ActivityC9033t activity = notificationsUpsellFragment.getActivity();
        if (activity != null) {
            String packageName = activity.getPackageName();
            C19981l.m26524f(packageName, "getPackageName(...)");
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
            activity.startActivity(intent);
        }
        notificationsUpsellFragment.finish();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageContext() {
        return "NotificationOnBoarding";
    }

    public final String getPlayActivityFeatureName() {
        return "notificationUpsell";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.notificationUpsellType = getNotificationUpsellType(getArguments());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        AbstractC22293Z abstractC22293Z = (AbstractC22293Z) C8878g.m11715d(inflater, R.layout.activity_notifications_upsell, container, false, C8878g.f31039b);
        this.mBinding = abstractC22293Z;
        if (abstractC22293Z == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22293Z.f31017d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        setupButtonViews();
        ViewGroup rootView = this.rootView;
        C19981l.m26524f(rootView, "rootView");
        return rootView;
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}

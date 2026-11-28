package com.apple.android.music.pushnotifications.fragment;

import J4.N0;
import X8.C2735t;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.g;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.a0;
import androidx.lifecycle.e0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3264a;
import com.apple.android.music.collection.mediaapi.fragment.X;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.B;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.profiles.ArtistViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p152h.c;
import p171i.e;
import p338q8.Z;
import p398t8.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00190\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Landroidx/lifecycle/e0$c;", "getViewModelFactory", "()Landroidx/lifecycle/e0$c;", "Landroid/os/Bundle;", "arguments", "Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "getNotificationUpsellType", "(Landroid/os/Bundle;)Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "", "setupButtonViews", "launchPushNotificationsSystemPermissionDialog", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "getMetricPageContext", "notificationUpsellType", "Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;", "Lq8/Z;", "mBinding", "Lq8/Z;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "vm$delegate", "Lai/k;", "getVm", "()Lcom/apple/android/music/profiles/GenericProfileViewModel;", "vm", "Lh/c;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "Lh/c;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationsUpsellFragment extends BaseActivityFragment {
    private Z mBinding;
    private NotificationUpsellType notificationUpsellType;
    private final c<String> requestPermissionLauncher;

    /* JADX INFO: renamed from: vm$delegate, reason: from kotlin metadata */
    private final k vm;
    public static final int $stable = 8;
    private static final String TAG = "NotificationsUpsellFragment";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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
        C2735t c2735t = new C2735t(this, 3);
        k kVarA = l.a(m.NONE, new NotificationsUpsellFragment$special$$inlined$viewModels$default$2(new NotificationsUpsellFragment$special$$inlined$viewModels$default$1(this)));
        this.vm = a0.a(this, G.f62970a.b(GenericProfileViewModel.class), new NotificationsUpsellFragment$special$$inlined$viewModels$default$3(kVarA), new NotificationsUpsellFragment$special$$inlined$viewModels$default$4(null, kVarA), c2735t);
        c<String> cVarRegisterForActivityResult = registerForActivityResult(new e(), new N0(this, 10));
        kotlin.jvm.internal.l.f(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = cVarRegisterForActivityResult;
    }

    private final NotificationUpsellType getNotificationUpsellType(Bundle arguments) {
        NotificationUpsellType notificationUpsellType;
        if (Build.VERSION.SDK_INT > 32) {
            return (arguments == null || (notificationUpsellType = (NotificationUpsellType) arguments.getSerializable("notificationUpsellDialogType", NotificationUpsellType.class)) == null) ? NotificationUpsellType.NOTIFICATION_UPSELL_NONE : notificationUpsellType;
        }
        Object obj = arguments != null ? arguments.get("notificationUpsellDialogType") : null;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type com.apple.android.music.pushnotifications.fragment.NotificationUpsellType");
        return (NotificationUpsellType) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e0.c getViewModelFactory() {
        return new p184ic.c(getActivity(), getArguments());
    }

    private final GenericProfileViewModel getVm() {
        return (GenericProfileViewModel) this.vm.getValue();
    }

    private final void launchPushNotificationsSystemPermissionDialog() {
        if (Build.VERSION.SDK_INT > 32) {
            this.requestPermissionLauncher.a("android.permission.POST_NOTIFICATIONS", null);
        }
    }

    private final void setupButtonViews() {
        Z z10 = this.mBinding;
        if (z10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        z10.f71665Z.setOnClickListener(new X(this, 1));
        Z z11 = this.mBinding;
        if (z11 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        z11.f71664Y.setOnClickListener(new B(this, 1));
        Z z12 = this.mBinding;
        if (z12 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        z12.f71663X.setOnClickListener(new ViewOnClickListenerC3264a(this, 2));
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
                kotlin.jvm.internal.l.e(vm, "null cannot be cast to non-null type com.apple.android.music.profiles.ArtistViewModel");
                String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue();
                kotlin.jvm.internal.l.f(value, "getValue(...)");
                ((ArtistViewModel) vm).enableNewMusicNotifications(value, true);
            }
            notificationsUpsellFragment.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtonViews$lambda$4(NotificationsUpsellFragment notificationsUpsellFragment, View view) {
        ActivityC2871t activity = notificationsUpsellFragment.getActivity();
        if (activity != null) {
            String packageName = activity.getPackageName();
            kotlin.jvm.internal.l.f(packageName, "getPackageName(...)");
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
            activity.startActivity(intent);
        }
        notificationsUpsellFragment.finish();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageContext() {
        return "NotificationOnBoarding";
    }

    public final String getPlayActivityFeatureName() {
        return "notificationUpsell";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.notificationUpsellType = getNotificationUpsellType(getArguments());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        Z z10 = (Z) g.d(inflater, R.layout.activity_notifications_upsell, container, false, g.f30585b);
        this.mBinding = z10;
        if (z10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = z10.f30564d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        setupButtonViews();
        ViewGroup rootView = this.rootView;
        kotlin.jvm.internal.l.f(rootView, "rootView");
        return rootView;
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(b bVar, Object obj) {
    }
}

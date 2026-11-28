package com.apple.android.music.settings.fragment;

import J4.L;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.E;
import com.apple.android.music.common.AppSettingsViewModel;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import kotlin.Metadata;
import p200j8.w;
import p202ja.C5141t0;
import p202ja.E0;
import p202ja.T0;
import p338q8.V4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;", "Lcom/apple/android/music/common/fragment/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationsSettingsFragment extends C3464a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f49161d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V4 f49162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f49163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppSettingsViewModel f49164c;

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public final void f1(boolean z10, PushNotificationSetting pushNotificationSetting, PushNotificationSetting pushNotificationSetting2, PushNotificationSetting pushNotificationSetting3) {
        boolean z11;
        V4 v9 = this.f49162a;
        if (v9 != null) {
            v9.v0(z10);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c().e();
        if (((Boolean) T0.e().d(T0.f60561d, Boolean.FALSE)).booleanValue()) {
            z11 = true;
        } else {
            getActivity();
            if (Xa.c.e() && T0.h()) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        V4 v10 = this.f49162a;
        if (v10 != null) {
            v10.w0(!z11);
        }
        V4 v11 = this.f49162a;
        if (v11 != null) {
            v11.u0(pushNotificationSetting);
        }
        V4 v12 = this.f49162a;
        if (v12 != null) {
            v12.o0(pushNotificationSetting2);
        }
        V4 v13 = this.f49162a;
        if (v13 != null) {
            v13.p0(pushNotificationSetting3);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        int i10 = V4.f71304x0;
        V4 v9 = (V4) ViewDataBinding.w(inflater, R.layout.fragment_notifications_settings, null, false, androidx.databinding.g.f30585b);
        this.f49162a = v9;
        this.f49163b = v9 != null ? v9.f71307Z : null;
        if (v9 != null) {
            return v9.f30564d;
        }
        return null;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        CustomTextView customTextView;
        V4 v9;
        boolean z10;
        LinearLayout linearLayout;
        boolean z11;
        int i10 = 1;
        super.onStart();
        if (A.b.g()) {
            ActivityC2871t activity = getActivity();
            NotificationManager notificationManager = (NotificationManager) (activity != null ? activity.getSystemService("notification") : null);
            if (notificationManager != null) {
                if (notificationManager.areNotificationsEnabled()) {
                    z10 = true;
                    for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
                        if (notificationChannel != null) {
                            String id2 = notificationChannel.getId();
                            CharSequence name = notificationChannel.getName();
                            if (TextUtils.isEmpty(id2)) {
                                z11 = false;
                            } else {
                                ActivityC2871t activity2 = getActivity();
                                Object systemService = activity2 != null ? activity2.getSystemService("notification") : null;
                                NotificationManager notificationManager2 = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                                NotificationChannel notificationChannel2 = notificationManager2 != null ? notificationManager2.getNotificationChannel(id2) : null;
                                z11 = !(notificationChannel2 != null && notificationChannel2.getImportance() == 0);
                            }
                            z10 = z10 && z11;
                            Objects.toString(name);
                        }
                    }
                } else {
                    z10 = false;
                }
                if (z10 && (linearLayout = this.f49163b) != null) {
                    linearLayout.setVisibility(8);
                }
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            E0 e0E = AppleMusicApplication.a.c().e();
            V4 v10 = this.f49162a;
            if (v10 != null) {
                v10.t0(((Boolean) C5141t0.a().d(C5141t0.l, Boolean.valueOf(C5141t0.f60950m))).booleanValue());
            }
            V4 v11 = this.f49162a;
            if (v11 != null) {
                v11.r0(((Boolean) C5141t0.a().d(C5141t0.f60948j, Boolean.valueOf(C5141t0.f60949k))).booleanValue());
            }
            if (w.c() && (v9 = this.f49162a) != null) {
                String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS.getValue();
                kotlin.jvm.internal.l.f(value, "getValue(...)");
                v9.s0(((Boolean) e0E.d(O2.h.a(value), Boolean.TRUE)).booleanValue());
            }
            V4 v12 = this.f49162a;
            if (v12 != null) {
                v12.q0(new l(this, getContext()));
            }
            f1(false, null, null, null);
            bindToUIAndSubscribeSingle(PushNotificationsHandler.getNotificationSettingsFromServer(), new m(this), new L(this));
            V4 v13 = this.f49162a;
            if (v13 != null && (customTextView = v13.f71313f0) != null) {
                customTextView.setOnClickListener(new com.apple.android.music.mli.b(this, 2));
            }
            f0 store = getViewModelStore();
            e0.c factory = getDefaultViewModelProviderFactory();
            p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(store, "store");
            kotlin.jvm.internal.l.g(factory, "factory");
            p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            p445vi.d dVarK = p287ni.a.k(AppSettingsViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            AppSettingsViewModel appSettingsViewModel = (AppSettingsViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
            this.f49164c = appSettingsViewModel;
            SingleLiveEventObservable<InvoiceSettingsResponse> invoiceSettingsObservable = appSettingsViewModel.getInvoiceSettingsObservable();
            if (invoiceSettingsObservable != null) {
                invoiceSettingsObservable.observe(getViewLifecycleOwner(), new E(this, i10));
            }
            AppSettingsViewModel appSettingsViewModel2 = this.f49164c;
            if (appSettingsViewModel2 != null) {
                appSettingsViewModel2.getInvoiceSettings();
            }
        }
    }
}

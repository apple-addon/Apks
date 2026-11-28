package com.apple.android.music.settings.fragment;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11319E;
import com.apple.android.music.common.AppSettingsViewModel;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.mli.ViewOnClickListenerC13353b;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p025B3.C0230b;
import p196J4.C2594L;
import p296O2.C4313h;
import p487Xa.C7754c;
import p710j8.C19360w;
import p712ja.C19374E0;
import p712ja.C19403T0;
import p712ja.C19463t0;
import p829q8.AbstractC22230V4;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;", "Lcom/apple/android/music/common/fragment/a;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationsSettingsFragment extends C11883a {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f50528d = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22230V4 f50529a;

    /* JADX INFO: renamed from: b */
    public LinearLayout f50530b;

    /* JADX INFO: renamed from: c */
    public AppSettingsViewModel f50531c;

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX INFO: renamed from: f1 */
    public final void m18965f1(boolean z10, PushNotificationSetting pushNotificationSetting, PushNotificationSetting pushNotificationSetting2, PushNotificationSetting pushNotificationSetting3) {
        boolean z11;
        AbstractC22230V4 abstractC22230V4 = this.f50529a;
        if (abstractC22230V4 != null) {
            abstractC22230V4.mo28806v0(z10);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c().m15187e();
        if (((Boolean) C19403T0.m25717e().m25679d(C19403T0.f62136d, Boolean.FALSE)).booleanValue()) {
            z11 = true;
        } else {
            getActivity();
            if (C7754c.m10237e() && C19403T0.m25720h()) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        AbstractC22230V4 abstractC22230V5 = this.f50529a;
        if (abstractC22230V5 != null) {
            abstractC22230V5.mo28807w0(!z11);
        }
        AbstractC22230V4 abstractC22230V6 = this.f50529a;
        if (abstractC22230V6 != null) {
            abstractC22230V6.mo28805u0(pushNotificationSetting);
        }
        AbstractC22230V4 abstractC22230V7 = this.f50529a;
        if (abstractC22230V7 != null) {
            abstractC22230V7.mo28799o0(pushNotificationSetting2);
        }
        AbstractC22230V4 abstractC22230V8 = this.f50529a;
        if (abstractC22230V8 != null) {
            abstractC22230V8.mo28800p0(pushNotificationSetting3);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        int i10 = AbstractC22230V4.f73012x0;
        AbstractC22230V4 abstractC22230V4 = (AbstractC22230V4) ViewDataBinding.m11680w(inflater, R.layout.fragment_notifications_settings, null, false, C8878g.f31039b);
        this.f50529a = abstractC22230V4;
        this.f50530b = abstractC22230V4 != null ? abstractC22230V4.f73015Z : null;
        if (abstractC22230V4 != null) {
            return abstractC22230V4.f31017d;
        }
        return null;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        CustomTextView customTextView;
        AbstractC22230V4 abstractC22230V4;
        boolean z10;
        LinearLayout linearLayout;
        boolean z11;
        int i10 = 1;
        super.onStart();
        if (C0001b.m7g()) {
            ActivityC9033t activity = getActivity();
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
                                ActivityC9033t activity2 = getActivity();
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
                if (z10 && (linearLayout = this.f50530b) != null) {
                    linearLayout.setVisibility(8);
                }
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            C19374E0 c19374e0M15187e = AppleMusicApplication.C10541a.m15195c().m15187e();
            AbstractC22230V4 abstractC22230V5 = this.f50529a;
            if (abstractC22230V5 != null) {
                abstractC22230V5.mo28804t0(((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62535l, Boolean.valueOf(C19463t0.f62536m))).booleanValue());
            }
            AbstractC22230V4 abstractC22230V6 = this.f50529a;
            if (abstractC22230V6 != null) {
                abstractC22230V6.mo28802r0(((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62533j, Boolean.valueOf(C19463t0.f62534k))).booleanValue());
            }
            if (C19360w.m25663c() && (abstractC22230V4 = this.f50529a) != null) {
                String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS.getValue();
                C19981l.m26524f(value, "getValue(...)");
                abstractC22230V4.mo28803s0(((Boolean) c19374e0M15187e.m25679d(C4313h.m6542a(value), Boolean.TRUE)).booleanValue());
            }
            AbstractC22230V4 abstractC22230V7 = this.f50529a;
            if (abstractC22230V7 != null) {
                abstractC22230V7.mo28801q0(new C14805l(this, getContext()));
            }
            m18965f1(false, null, null, null);
            bindToUIAndSubscribeSingle(PushNotificationsHandler.getNotificationSettingsFromServer(), new C14806m(this), new C2594L(this));
            AbstractC22230V4 abstractC22230V8 = this.f50529a;
            if (abstractC22230V8 != null && (customTextView = abstractC22230V8.f73021f0) != null) {
                customTextView.setOnClickListener(new ViewOnClickListenerC13353b(this, 2));
            }
            C9167f0 store = getViewModelStore();
            C9165e0.c factory = getDefaultViewModelProviderFactory();
            AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
            C19981l.m26525g(store, "store");
            C19981l.m26525g(factory, "factory");
            C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(AppSettingsViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            AppSettingsViewModel appSettingsViewModel = (AppSettingsViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
            this.f50531c = appSettingsViewModel;
            SingleLiveEventObservable<InvoiceSettingsResponse> invoiceSettingsObservable = appSettingsViewModel.getInvoiceSettingsObservable();
            if (invoiceSettingsObservable != null) {
                invoiceSettingsObservable.observe(getViewLifecycleOwner(), new C11319E(this, i10));
            }
            AppSettingsViewModel appSettingsViewModel2 = this.f50531c;
            if (appSettingsViewModel2 != null) {
                appSettingsViewModel2.getInvoiceSettings();
            }
        }
    }
}

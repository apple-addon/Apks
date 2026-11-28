package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;", "Lcom/apple/android/music/common/fragment/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationsSettingsFragment extends com.apple.android.music.common.fragment.C3464a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f49161d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.V4 f49162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.LinearLayout f49163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.AppSettingsViewModel f49164c;

    public NotificationsSettingsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void f1(boolean r3, com.apple.android.music.model.PushNotificationSetting r4, com.apple.android.music.model.PushNotificationSetting r5, com.apple.android.music.model.PushNotificationSetting r6) {
            r2 = this;
            q8.V4 r0 = r2.f49162a
            if (r0 == 0) goto L7
            r0.v0(r3)
        L7:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.a.c()
            r3.e()
            ja.E0 r3 = p202ja.T0.e()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60561d
            java.lang.Object r3 = r3.d(r1, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r0 = 1
            if (r3 != 0) goto L37
            r2.getActivity()
            boolean r3 = Xa.c.e()
            if (r3 == 0) goto L37
            boolean r3 = p202ja.T0.h()
            if (r3 != 0) goto L35
            goto L37
        L35:
            r3 = 0
            goto L38
        L37:
            r3 = r0
        L38:
            q8.V4 r1 = r2.f49162a
            if (r1 == 0) goto L40
            r3 = r3 ^ r0
            r1.w0(r3)
        L40:
            q8.V4 r3 = r2.f49162a
            if (r3 == 0) goto L47
            r3.u0(r4)
        L47:
            q8.V4 r3 = r2.f49162a
            if (r3 == 0) goto L4e
            r3.o0(r5)
        L4e:
            q8.V4 r2 = r2.f49162a
            if (r2 == 0) goto L55
            r2.p0(r6)
        L55:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            int r4 = p338q8.V4.f71304x0
            q8.W2 r4 = androidx.databinding.g.f30585b
            r5 = 2131558989(0x7f0d024d, float:1.874331E38)
            r0 = 0
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.ViewDataBinding.w(r3, r5, r0, r1, r4)
            q8.V4 r3 = (p338q8.V4) r3
            r2.f49162a = r3
            if (r3 == 0) goto L1e
            android.widget.LinearLayout r4 = r3.f71307Z
            goto L1f
        L1e:
            r4 = r0
        L1f:
            r2.f49163b = r4
            if (r3 == 0) goto L26
            android.view.View r2 = r3.f30564d
            return r2
        L26:
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r10 = this;
            r0 = 1
            super.onStart()
            boolean r1 = A.b.g()
            if (r1 == 0) goto L183
            androidx.fragment.app.t r1 = r10.getActivity()
            r2 = 0
            java.lang.String r3 = "notification"
            if (r1 == 0) goto L18
            java.lang.Object r1 = r1.getSystemService(r3)
            goto L19
        L18:
            r1 = r2
        L19:
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            r4 = 0
            if (r1 == 0) goto L8a
            boolean r5 = r1.areNotificationsEnabled()
            if (r5 == 0) goto L7e
            java.util.List r1 = r1.getNotificationChannels()
            java.util.Iterator r1 = r1.iterator()
            r5 = r0
        L2d:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r1.next()
            android.app.NotificationChannel r6 = (android.app.NotificationChannel) r6
            if (r6 == 0) goto L2d
            java.lang.String r7 = r6.getId()
            java.lang.CharSequence r6 = r6.getName()
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L72
            androidx.fragment.app.t r8 = r10.getActivity()
            if (r8 == 0) goto L54
            java.lang.Object r8 = r8.getSystemService(r3)
            goto L55
        L54:
            r8 = r2
        L55:
            boolean r9 = r8 instanceof android.app.NotificationManager
            if (r9 == 0) goto L5c
            android.app.NotificationManager r8 = (android.app.NotificationManager) r8
            goto L5d
        L5c:
            r8 = r2
        L5d:
            if (r8 == 0) goto L64
            android.app.NotificationChannel r7 = r8.getNotificationChannel(r7)
            goto L65
        L64:
            r7 = r2
        L65:
            if (r7 == 0) goto L6f
            int r7 = r7.getImportance()
            if (r7 != 0) goto L6f
            r7 = r0
            goto L70
        L6f:
            r7 = r4
        L70:
            r7 = r7 ^ r0
            goto L73
        L72:
            r7 = r4
        L73:
            if (r5 == 0) goto L79
            if (r7 == 0) goto L79
            r5 = r0
            goto L7a
        L79:
            r5 = r4
        L7a:
            java.util.Objects.toString(r6)
            goto L2d
        L7e:
            r5 = r4
        L7f:
            if (r5 == 0) goto L8a
            android.widget.LinearLayout r1 = r10.f49163b
            if (r1 == 0) goto L8a
            r3 = 8
            r1.setVisibility(r3)
        L8a:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r1 = r1.e()
            q8.V4 r3 = r10.f49162a
            if (r3 == 0) goto Lb1
            ja.E0 r5 = p202ja.C5141t0.a()
            boolean r6 = p202ja.C5141t0.f60950m
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            O2.e$a<java.lang.Boolean> r7 = p202ja.C5141t0.l
            java.lang.Object r5 = r5.d(r7, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r3.t0(r5)
        Lb1:
            q8.V4 r3 = r10.f49162a
            if (r3 == 0) goto Lce
            ja.E0 r5 = p202ja.C5141t0.a()
            boolean r6 = p202ja.C5141t0.f60949k
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            O2.e$a<java.lang.Boolean> r7 = p202ja.C5141t0.f60948j
            java.lang.Object r5 = r5.d(r7, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r3.r0(r5)
        Lce:
            boolean r3 = p200j8.w.c()
            if (r3 == 0) goto Lf6
            q8.V4 r3 = r10.f49162a
            if (r3 == 0) goto Lf6
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r5 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS
            java.lang.String r5 = r5.getValue()
            java.lang.String r6 = "getValue(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            O2.e$a r5 = O2.h.a(r5)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            java.lang.Object r1 = r1.d(r5, r6)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r3.s0(r1)
        Lf6:
            q8.V4 r1 = r10.f49162a
            if (r1 == 0) goto L106
            android.content.Context r3 = r10.getContext()
            com.apple.android.music.settings.fragment.l r5 = new com.apple.android.music.settings.fragment.l
            r5.<init>(r10, r3)
            r1.q0(r5)
        L106:
            r10.f1(r4, r2, r2, r2)
            zh.m r1 = com.apple.android.music.pushnotifications.PushNotificationsHandler.getNotificationSettingsFromServer()
            com.apple.android.music.settings.fragment.m r2 = new com.apple.android.music.settings.fragment.m
            r2.<init>(r10)
            J4.L r3 = new J4.L
            r3.<init>(r10)
            r10.bindToUIAndSubscribeSingle(r1, r2, r3)
            q8.V4 r1 = r10.f49162a
            if (r1 == 0) goto L12b
            com.apple.android.music.common.views.CustomTextView r1 = r1.f71313f0
            if (r1 == 0) goto L12b
            com.apple.android.music.mli.b r2 = new com.apple.android.music.mli.b
            r3 = 2
            r2.<init>(r10, r3)
            r1.setOnClickListener(r2)
        L12b:
            androidx.lifecycle.f0 r1 = r10.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r10.getDefaultViewModelProviderFactory()
            s3.a r3 = r10.getDefaultViewModelCreationExtras()
            java.lang.String r4 = "store"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "factory"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "defaultCreationExtras"
            u3.d r1 = B3.b.b(r3, r4, r1, r2, r3)
            java.lang.Class<com.apple.android.music.common.AppSettingsViewModel> r2 = com.apple.android.music.common.AppSettingsViewModel.class
            vi.d r2 = p287ni.a.k(r2)
            java.lang.String r3 = r2.h()
            if (r3 == 0) goto L17b
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r4.concat(r3)
            androidx.lifecycle.b0 r1 = r1.a(r3, r2)
            com.apple.android.music.common.AppSettingsViewModel r1 = (com.apple.android.music.common.AppSettingsViewModel) r1
            r10.f49164c = r1
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getInvoiceSettingsObservable()
            if (r1 == 0) goto L173
            androidx.lifecycle.C r2 = r10.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.E r3 = new com.apple.android.music.commerce.fragments.E
            r3.<init>(r10, r0)
            r1.observe(r2, r3)
        L173:
            com.apple.android.music.common.AppSettingsViewModel r10 = r10.f49164c
            if (r10 == 0) goto L183
            r10.getInvoiceSettings()
            return
        L17b:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r10.<init>(r0)
            throw r10
        L183:
            return
    }
}

package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.player.H0;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.profiles.GenericProfileViewModel;
import com.apple.android.music.pushnotifications.fragment.NotificationUpsellType;
import com.apple.android.music.utils.C4185y0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40842b;

    public /* synthetic */ Q(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40841a = i10;
        this.f40842b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Ah.b bVar;
        boolean zBooleanValue;
        ActivityC2871t activity;
        switch (this.f40841a) {
            case 0:
                S s10 = (S) this.f40842b;
                Ah.b bVar2 = s10.f40856a;
                if (bVar2 != null) {
                    bVar2.e();
                }
                Ah.b bVar3 = s10.f40856a;
                if (bVar3 != null && !bVar3.e() && (bVar = s10.f40856a) != null) {
                    bVar.dispose();
                }
                s10.f40862g = true;
                ExtensionsKt.w(s10);
                return;
            default:
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) this.f40842b;
                int i10 = GenericProfileFragment.f47608y;
                MediaEntity data = genericProfileFragment.getVm().getData();
                if (data != null) {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 != null && !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                        com.apple.android.music.common.r.u0(genericProfileFragment.getActivity());
                        return;
                    }
                    genericProfileFragment.showLoader(true);
                    if (!C5107c.d()) {
                        genericProfileFragment.s1();
                    }
                    if (genericProfileFragment.getVm().isEntityInFavorites()) {
                        com.apple.android.music.metrics.b.S(view.getContext(), data, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        GenericProfileViewModel vm = genericProfileFragment.getVm();
                        androidx.lifecycle.C viewLifecycleOwner = genericProfileFragment.getViewLifecycleOwner();
                        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        vm.setArtistInFavorites(viewLifecycleOwner, data);
                        return;
                    }
                    com.apple.android.music.metrics.b.A(view.getContext(), data, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    GenericProfileViewModel vm2 = genericProfileFragment.getVm();
                    androidx.lifecycle.C viewLifecycleOwner2 = genericProfileFragment.getViewLifecycleOwner();
                    kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    vm2.setArtistInFavorites(viewLifecycleOwner2, data);
                    Boolean bool = C5107c.f60732a0;
                    if (bool == null) {
                        synchronized (C5107c.f60731a) {
                            Boolean bool2 = C5107c.f60732a0;
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                            } else {
                                Boolean bool3 = (Boolean) C5107c.f().d(C5107c.f60706B, Boolean.TRUE);
                                boolean zBooleanValue2 = bool3.booleanValue();
                                C5107c.f60732a0 = bool3;
                                zBooleanValue = zBooleanValue2;
                            }
                        }
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    if (!zBooleanValue) {
                        ActivityC2871t activity2 = genericProfileFragment.getActivity();
                        BaseActivity baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
                        if (baseActivity != null) {
                            baseActivity.O0();
                            return;
                        }
                        return;
                    }
                    Boolean bool4 = Boolean.FALSE;
                    C5107c.f60732a0 = bool4;
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60706B, bool4);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Context contextA = AppleMusicApplication.a.a();
                    if (C4185y0.a.a(contextA) && C4185y0.a.b(contextA, AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue())) {
                        return;
                    }
                    if (C4185y0.a.a(contextA) && !C4185y0.a.b(contextA, AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue())) {
                        if (genericProfileFragment.getActivity() != null) {
                            genericProfileFragment.z1(NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON);
                            return;
                        }
                        return;
                    }
                    if ((Build.VERSION.SDK_INT > 32) && genericProfileFragment.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS") && !C4185y0.a.a(contextA)) {
                        if (genericProfileFragment.getActivity() != null) {
                            genericProfileFragment.z1(NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST);
                            return;
                        }
                        return;
                    } else {
                        if (C4185y0.a.a(contextA) || (activity = genericProfileFragment.getActivity()) == null) {
                            return;
                        }
                        String string = activity.getResources().getString(R.string.push_notification_title);
                        kotlin.jvm.internal.l.f(string, "getString(...)");
                        String string2 = activity.getResources().getString(R.string.push_notification_msg);
                        kotlin.jvm.internal.l.f(string2, "getString(...)");
                        ArrayList arrayList = new ArrayList();
                        Resources resources = activity.getResources();
                        arrayList.add(new C3368b.d(resources.getString(R.string.button_not_now), new H0(1)));
                        arrayList.add(new C3368b.d(resources.getString(R.string.button_go_to_settings), new com.apple.android.music.collection.mediaapi.fragment.O(activity, 1)));
                        ((BaseActivity) activity).n0(string, arrayList, string2);
                        return;
                    }
                    break;
                }
                return;
        }
    }
}

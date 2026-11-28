package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10862O;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.player.ViewOnClickListenerC13598H0;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.profiles.GenericProfileViewModel;
import com.apple.android.music.pushnotifications.fragment.NotificationUpsellType;
import com.apple.android.music.utils.C15598y0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p712ja.C19422c;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11633Q implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42031a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f42032b;

    public /* synthetic */ ViewOnClickListenerC11633Q(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f42031a = i10;
        this.f42032b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC0136b interfaceC0136b;
        boolean zBooleanValue;
        ActivityC9033t activity;
        switch (this.f42031a) {
            case 0:
                C11639S c11639s = (C11639S) this.f42032b;
                InterfaceC0136b interfaceC0136b2 = c11639s.f42047a;
                if (interfaceC0136b2 != null) {
                    interfaceC0136b2.mo318e();
                }
                InterfaceC0136b interfaceC0136b3 = c11639s.f42047a;
                if (interfaceC0136b3 != null && !interfaceC0136b3.mo318e() && (interfaceC0136b = c11639s.f42047a) != null) {
                    interfaceC0136b.dispose();
                }
                c11639s.f42053g = true;
                ExtensionsKt.m19317w(c11639s);
                return;
            default:
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) this.f42032b;
                int i10 = GenericProfileFragment.f48895y;
                MediaEntity data = genericProfileFragment.getVm().getData();
                if (data != null) {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null && !((C10503a) mediaLibraryM15114d0).isReady()) {
                        C11931r.m16059u0(genericProfileFragment.getActivity());
                        return;
                    }
                    genericProfileFragment.showLoader(true);
                    if (!C19422c.m25778d()) {
                        genericProfileFragment.m17607s1();
                    }
                    if (genericProfileFragment.getVm().isEntityInFavorites()) {
                        EnumC13331b.m16912S(view.getContext(), data, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        GenericProfileViewModel vm = genericProfileFragment.getVm();
                        InterfaceC9131C viewLifecycleOwner = genericProfileFragment.getViewLifecycleOwner();
                        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        vm.setArtistInFavorites(viewLifecycleOwner, data);
                        return;
                    }
                    EnumC13331b.m16894A(view.getContext(), data, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    GenericProfileViewModel vm2 = genericProfileFragment.getVm();
                    InterfaceC9131C viewLifecycleOwner2 = genericProfileFragment.getViewLifecycleOwner();
                    C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                    vm2.setArtistInFavorites(viewLifecycleOwner2, data);
                    Boolean bool = C19422c.f62312a0;
                    if (bool == null) {
                        synchronized (C19422c.f62311a) {
                            Boolean bool2 = C19422c.f62312a0;
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                            } else {
                                Boolean bool3 = (Boolean) C19422c.m25780f().m25679d(C19422c.f62286B, Boolean.TRUE);
                                boolean zBooleanValue2 = bool3.booleanValue();
                                C19422c.f62312a0 = bool3;
                                zBooleanValue = zBooleanValue2;
                            }
                        }
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    if (!zBooleanValue) {
                        ActivityC9033t activity2 = genericProfileFragment.getActivity();
                        BaseActivity baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
                        if (baseActivity != null) {
                            baseActivity.m15969O0();
                            return;
                        }
                        return;
                    }
                    Boolean bool4 = Boolean.FALSE;
                    C19422c.f62312a0 = bool4;
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62286B, bool4);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    if (C15598y0.a.m19497a(contextM15193a) && C15598y0.a.m19498b(contextM15193a, AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue())) {
                        return;
                    }
                    if (C15598y0.a.m19497a(contextM15193a) && !C15598y0.a.m19498b(contextM15193a, AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue())) {
                        if (genericProfileFragment.getActivity() != null) {
                            genericProfileFragment.m17614z1(NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON);
                            return;
                        }
                        return;
                    }
                    if ((Build.VERSION.SDK_INT > 32) && genericProfileFragment.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS") && !C15598y0.a.m19497a(contextM15193a)) {
                        if (genericProfileFragment.getActivity() != null) {
                            genericProfileFragment.m17614z1(NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST);
                            return;
                        }
                        return;
                    } else {
                        if (C15598y0.a.m19497a(contextM15193a) || (activity = genericProfileFragment.getActivity()) == null) {
                            return;
                        }
                        String string = activity.getResources().getString(R.string.push_notification_title);
                        C19981l.m26524f(string, "getString(...)");
                        String string2 = activity.getResources().getString(R.string.push_notification_msg);
                        C19981l.m26524f(string2, "getString(...)");
                        ArrayList arrayList = new ArrayList();
                        Resources resources = activity.getResources();
                        arrayList.add(new C11378b.d(resources.getString(R.string.button_not_now), new ViewOnClickListenerC13598H0(1)));
                        arrayList.add(new C11378b.d(resources.getString(R.string.button_go_to_settings), new ViewOnClickListenerC10862O(activity, 1)));
                        ((BaseActivity) activity).m15648n0(string, arrayList, string2);
                        return;
                    }
                    break;
                }
                return;
        }
    }
}

package com.apple.android.music.settings.fragment;

import android.content.Context;
import android.widget.CompoundButton;
import com.apple.android.music.common.AppSettingsViewModel;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p138G8.C1584e;
import p829q8.AbstractC22230V4;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14805l extends C11931r {

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ NotificationsSettingsFragment f50573T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14805l(NotificationsSettingsFragment notificationsSettingsFragment, Context context) {
        super(context, null);
        this.f50573T = notificationsSettingsFragment;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: e */
    public final void mo2727e(CompoundButton compoundButton, final boolean z10, CollectionItemView collectionItemView, int i10) {
        final String value;
        NotificationsSettingsFragment notificationsSettingsFragment = this.f50573T;
        AbstractC22230V4 abstractC22230V4 = notificationsSettingsFragment.f50529a;
        if (compoundButton == (abstractC22230V4 != null ? abstractC22230V4.f73024i0 : null)) {
            AppSettingsViewModel appSettingsViewModel = notificationsSettingsFragment.f50531c;
            if (appSettingsViewModel != null) {
                Boolean boolValueOf = Boolean.valueOf(z10);
                AppSettingsViewModel appSettingsViewModel2 = notificationsSettingsFragment.f50531c;
                appSettingsViewModel.updateInvoiceSettings(boolValueOf, appSettingsViewModel2 != null ? Boolean.valueOf(appSettingsViewModel2.isInvoiceSeenByUser()) : null);
                return;
            }
            return;
        }
        if (compoundButton == (abstractC22230V4 != null ? abstractC22230V4.f73027l0 : null)) {
            value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS.getValue();
        } else {
            if (compoundButton == (abstractC22230V4 != null ? abstractC22230V4.f73025j0 : null)) {
                value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue();
            } else {
                value = C19981l.m26521c(compoundButton, abstractC22230V4 != null ? abstractC22230V4.f73026k0 : null) ? AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS.getValue() : "";
            }
        }
        PushNotificationsHandler.setNotificationSettingsToServer(value, z10).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.settings.fragment.k
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse == null || !baseResponse.isSuccess()) {
                    return;
                }
                PushNotificationsHandler.setNotificationChannel(value, z10);
            }
        }, new C1584e(notificationsSettingsFragment, 4));
    }
}

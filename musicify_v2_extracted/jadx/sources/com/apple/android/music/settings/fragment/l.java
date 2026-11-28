package com.apple.android.music.settings.fragment;

import android.content.Context;
import android.widget.CompoundButton;
import com.apple.android.music.common.AppSettingsViewModel;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import p338q8.V4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final /* synthetic */ NotificationsSettingsFragment f49205T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(NotificationsSettingsFragment notificationsSettingsFragment, Context context) {
        super(context, null);
        this.f49205T = notificationsSettingsFragment;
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
    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(CompoundButton compoundButton, final boolean z10, CollectionItemView collectionItemView, int i10) {
        final String value;
        NotificationsSettingsFragment notificationsSettingsFragment = this.f49205T;
        V4 v9 = notificationsSettingsFragment.f49162a;
        if (compoundButton == (v9 != null ? v9.f71316i0 : null)) {
            AppSettingsViewModel appSettingsViewModel = notificationsSettingsFragment.f49164c;
            if (appSettingsViewModel != null) {
                Boolean boolValueOf = Boolean.valueOf(z10);
                AppSettingsViewModel appSettingsViewModel2 = notificationsSettingsFragment.f49164c;
                appSettingsViewModel.updateInvoiceSettings(boolValueOf, appSettingsViewModel2 != null ? Boolean.valueOf(appSettingsViewModel2.isInvoiceSeenByUser()) : null);
                return;
            }
            return;
        }
        if (compoundButton == (v9 != null ? v9.f71319l0 : null)) {
            value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS.getValue();
        } else {
            if (compoundButton == (v9 != null ? v9.f71317j0 : null)) {
                value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue();
            } else {
                value = kotlin.jvm.internal.l.c(compoundButton, v9 != null ? v9.f71318k0 : null) ? AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS.getValue() : "";
            }
        }
        PushNotificationsHandler.setNotificationSettingsToServer(value, z10).j(new Dh.e() { // from class: com.apple.android.music.settings.fragment.k
            @Override // Dh.e
            public final void accept(Object obj) {
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse == null || !baseResponse.isSuccess()) {
                    return;
                }
                PushNotificationsHandler.setNotificationChannel(value, z10);
            }
        }, new G8.e(notificationsSettingsFragment, 4));
    }
}

package J4;

import C3.C1004w;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements C1004w.a, W0.i, androidx.fragment.app.M, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8159a;

    public /* synthetic */ K0(Object obj) {
        this.f8159a = obj;
    }

    @Override // androidx.fragment.app.M
    public void b(String str, Bundle bundle) {
        com.apple.android.music.commerce.fragments.C c10 = (com.apple.android.music.commerce.fragments.C) this.f8159a;
        int i10 = bundle.getInt("sdk_auth_result_code");
        Intent intent = (Intent) bundle.getParcelable("sdk_auth_result_data");
        c10.toString();
        if (i10 != 0) {
            Objects.toString(intent);
            if (intent != null) {
                intent.getStringExtra("music_user_token");
                c10.O1(-1, intent);
                if (c10.f40059Q != null) {
                    c10.M1("javascript:" + c10.f40059Q + "('success', '" + c10.f40058M + "');");
                } else if (c10.f40060T != null) {
                    c10.Q1();
                }
                ExtensionsKt.w(c10);
                return;
            }
            return;
        }
        Objects.toString(intent);
        c10.O1(0, intent);
        if (c10.f40059Q != null) {
            c10.M1("javascript:" + c10.f40059Q + "('canceled', '" + c10.f40058M + "');");
        }
        if (intent == null || !intent.hasExtra("music_user_token_error")) {
            return;
        }
        int intExtra = intent.getIntExtra("music_user_token_error", Ca.d.USER_CANCELLED.a());
        if (intExtra != Ca.d.NO_SUBSCRIPTION.a() && intExtra != Ca.d.SUBSCRIPTION_EXPIRED.a()) {
            c10.O1(i10, intent);
            ExtensionsKt.w(c10);
        } else if (c10.f40060T != null) {
            c10.Q1();
        }
    }

    @Override // W0.i
    public double h(double d10) {
        W0.o oVar = (W0.o) this.f8159a;
        return p425ui.j.f(oVar.f24712k.h(d10), oVar.f24706e, oVar.f24707f);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onAudioAttributesChanged(((m4) this.f8159a).f8812q);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        PushNotificationsHandler.sendRegistrationToServer((Context) this.f8159a, (String) obj);
    }
}

package p196J4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.InterfaceC8995M;
import com.apple.android.music.commerce.fragments.C11317C;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import p047C3.C0549w;
import p054Ca.EnumC0614d;
import p452Ve.InterfaceC7197g;
import p458W0.C7380o;
import p458W0.InterfaceC7374i;
import p902ui.C23539j;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2590K0 implements C0549w.a, InterfaceC7374i, InterfaceC8995M, InterfaceC7197g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8252a;

    public /* synthetic */ C2590K0(Object obj) {
        this.f8252a = obj;
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String str, Bundle bundle) {
        C11317C c11317c = (C11317C) this.f8252a;
        int i10 = bundle.getInt("sdk_auth_result_code");
        Intent intent = (Intent) bundle.getParcelable("sdk_auth_result_data");
        c11317c.toString();
        if (i10 != 0) {
            Objects.toString(intent);
            if (intent != null) {
                intent.getStringExtra("music_user_token");
                c11317c.m15709O1(-1, intent);
                if (c11317c.f41239Q != null) {
                    c11317c.m15707M1("javascript:" + c11317c.f41239Q + "('success', '" + c11317c.f41238M + "');");
                } else if (c11317c.f41240T != null) {
                    c11317c.m15676Q1();
                }
                ExtensionsKt.m19317w(c11317c);
                return;
            }
            return;
        }
        Objects.toString(intent);
        c11317c.m15709O1(0, intent);
        if (c11317c.f41239Q != null) {
            c11317c.m15707M1("javascript:" + c11317c.f41239Q + "('canceled', '" + c11317c.f41238M + "');");
        }
        if (intent == null || !intent.hasExtra("music_user_token_error")) {
            return;
        }
        int intExtra = intent.getIntExtra("music_user_token_error", EnumC0614d.USER_CANCELLED.m1174a());
        if (intExtra != EnumC0614d.NO_SUBSCRIPTION.m1174a() && intExtra != EnumC0614d.SUBSCRIPTION_EXPIRED.m1174a()) {
            c11317c.m15709O1(i10, intent);
            ExtensionsKt.m19317w(c11317c);
        } else if (c11317c.f41240T != null) {
            c11317c.m15676Q1();
        }
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        C7380o c7380o = (C7380o) this.f8252a;
        return C23539j.m29858f(c7380o.f25036k.mo8h(d10), c7380o.f25030e, c7380o.f25031f);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onAudioAttributesChanged(((C2745m4) this.f8252a).f8915q);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        PushNotificationsHandler.sendRegistrationToServer((Context) this.f8252a, (String) obj);
    }
}

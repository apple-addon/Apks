package p135G5;

import ai.C8541r;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.player.C13834m0;
import com.apple.android.music.player.C13882s0;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p053C9.C0586b;
import p083Dh.InterfaceC0873e;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p371Re.C5155I1;
import p371Re.C5198R0;
import p371Re.C5315m0;
import p371Re.C5331o4;
import p371Re.C5381x0;
import p371Re.InterfaceC5325n4;
import p371Re.InterfaceC5365u2;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;
import p972y9.C25345k;

/* JADX INFO: renamed from: G5.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1557m implements InterfaceC1553i, InterfaceC5365u2, InterfaceC5325n4, InterfaceC0873e, InterfaceC19585f {

    /* JADX INFO: renamed from: a */
    public Object f5089a;

    public /* synthetic */ C1557m(Object obj) {
        this.f5089a = obj;
    }

    @Override // p371Re.InterfaceC5365u2
    /* JADX INFO: renamed from: a */
    public void mo2664a(int i10, IOException iOException, byte[] bArr) {
        C5315m0 c5315m0;
        C5315m0 c5315m1;
        C5198R0 c5198r0 = (C5198R0) this.f5089a;
        if ((i10 != 200 && i10 != 204 && i10 != 304) || iOException != null) {
            C5315m0 c5315m2 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m2);
            c5315m2.f18227j.m7869c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), iOException);
            return;
        }
        C5381x0 c5381x0 = c5198r0.f17825h;
        C5331o4 c5331o4 = c5198r0.f17831x;
        C5198R0.m7583g(c5381x0);
        c5381x0.f18426W.m7978a(true);
        C5315m0 c5315m3 = c5198r0.f17828j;
        if (bArr == null || bArr.length == 0) {
            C5198R0.m7584h(c5315m3);
            c5315m3.f18231y.m7868b("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            if (TextUtils.isEmpty(strOptString)) {
                C5198R0.m7584h(c5315m3);
                c5315m3.f18231y.m7868b("Deferred Deep Link is empty.");
                return;
            }
            String strOptString2 = jSONObject.optString("gclid", "");
            String strOptString3 = jSONObject.optString("gbraid", "");
            String strOptString4 = jSONObject.optString("gad_source", "");
            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
            Bundle bundle = new Bundle();
            C5198R0.m7583g(c5331o4);
            if (TextUtils.isEmpty(strOptString)) {
                c5315m1 = c5315m3;
            } else {
                try {
                    c5315m1 = c5315m3;
                    try {
                        List<ResolveInfo> listQueryIntentActivities = c5331o4.f18376a.f17811a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                            if (!TextUtils.isEmpty(strOptString3)) {
                                bundle.putString("gbraid", strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                bundle.putString("gad_source", strOptString4);
                            }
                            bundle.putString("gclid", strOptString2);
                            bundle.putString("_cis", "ddp");
                            c5198r0.f17802M.m7469K("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle);
                            c5331o4.m7901L(strOptString, dOptDouble);
                            return;
                        }
                    } catch (JSONException e10) {
                        e = e10;
                        c5315m0 = c5315m1;
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18224f.m7867a(e, "Failed to parse the Deferred Deep Link response. exception");
                    }
                } catch (JSONException e11) {
                    e = e11;
                    c5315m1 = c5315m3;
                }
            }
            C5198R0.m7584h(c5315m1);
            c5315m0 = c5315m1;
            try {
                c5315m0.f18227j.m7870d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
            } catch (JSONException e12) {
                e = e12;
                C5198R0.m7584h(c5315m0);
                c5315m0.f18224f.m7867a(e, "Failed to parse the Deferred Deep Link response. exception");
            }
        } catch (JSONException e13) {
            e = e13;
            c5315m0 = c5315m3;
        }
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        JSONObject bagInfo = (JSONObject) obj;
        C19981l.m26525g(bagInfo, "bagInfo");
        C13834m0 c13834m0 = (C13834m0) this.f5089a;
        C4101g.m6221c(c13834m0.f48283x, null, null, new C13882s0(c13834m0, bagInfo, null), 3);
    }

    @Override // p721jk.InterfaceC19585f
    public void onFailure(InterfaceC19584e call, IOException iOException) {
        C19981l.m26525g(call, "call");
        int i10 = C25345k.f87006c;
        iOException.getMessage();
        ((C4111l) this.f5089a).resumeWith(null);
    }

    @Override // p721jk.InterfaceC19585f
    public void onResponse(InterfaceC19584e call, C19575D c19575d) {
        C19981l.m26525g(call, "call");
        boolean zM25975c = c19575d.m25975c();
        C4111l c4111l = (C4111l) this.f5089a;
        if (zM25975c) {
            c4111l.resumeWith(c19575d);
            return;
        }
        AbstractC19577F abstractC19577F = c19575d.f62888g;
        String strM25981i = abstractC19577F != null ? abstractC19577F.m25981i() : null;
        int i10 = C25345k.f87006c;
        if (strM25981i == null) {
            strM25981i = c19575d.f62884c;
        }
        c4111l.resumeWith(C8541r.m11033a(new C0586b(c19575d.f62885d, strM25981i)));
    }

    @Override // p371Re.InterfaceC5325n4
    /* JADX INFO: renamed from: p */
    public void mo2665p(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C5155I1 c5155i1 = (C5155I1) this.f5089a;
        if (!zIsEmpty) {
            c5155i1.f18376a.getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
        c5155i1.f18376a.f17800H.getClass();
        c5155i1.m7459A("auto", "_err", bundle, true, true, System.currentTimeMillis());
    }
}

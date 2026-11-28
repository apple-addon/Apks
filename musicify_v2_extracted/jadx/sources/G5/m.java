package G5;

import C9.C1009b;
import Nj.C1699g;
import Nj.C1709l;
import Re.C1947m0;
import Re.C2001x0;
import Re.I1;
import Re.InterfaceC1988u2;
import Re.R0;
import Re.n4;
import Re.o4;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.player.C3946m0;
import com.apple.android.music.player.C3965s0;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.List;
import jk.D;
import jk.F;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import org.json.JSONException;
import org.json.JSONObject;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements i, InterfaceC1988u2, n4, Dh.e, InterfaceC5167f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5051a;

    public /* synthetic */ m(Object obj) {
        this.f5051a = obj;
    }

    @Override // Re.InterfaceC1988u2
    public void a(int i10, IOException iOException, byte[] bArr) {
        C1947m0 c1947m0;
        C1947m0 c1947m1;
        R0 r10 = (R0) this.f5051a;
        if ((i10 != 200 && i10 != 204 && i10 != 304) || iOException != null) {
            C1947m0 c1947m2 = r10.f17600j;
            R0.h(c1947m2);
            c1947m2.f17994j.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), iOException);
            return;
        }
        C2001x0 c2001x0 = r10.f17597h;
        o4 o4Var = r10.f17602x;
        R0.g(c2001x0);
        c2001x0.f18191W.a(true);
        C1947m0 c1947m3 = r10.f17600j;
        if (bArr == null || bArr.length == 0) {
            R0.h(c1947m3);
            c1947m3.f17997y.b("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            if (TextUtils.isEmpty(strOptString)) {
                R0.h(c1947m3);
                c1947m3.f17997y.b("Deferred Deep Link is empty.");
                return;
            }
            String strOptString2 = jSONObject.optString("gclid", "");
            String strOptString3 = jSONObject.optString("gbraid", "");
            String strOptString4 = jSONObject.optString("gad_source", "");
            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
            Bundle bundle = new Bundle();
            R0.g(o4Var);
            if (TextUtils.isEmpty(strOptString)) {
                c1947m1 = c1947m3;
            } else {
                try {
                    c1947m1 = c1947m3;
                    try {
                        List<ResolveInfo> listQueryIntentActivities = o4Var.f18141a.f17583a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                            if (!TextUtils.isEmpty(strOptString3)) {
                                bundle.putString("gbraid", strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                bundle.putString("gad_source", strOptString4);
                            }
                            bundle.putString("gclid", strOptString2);
                            bundle.putString("_cis", "ddp");
                            r10.f17574M.K("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundle);
                            o4Var.L(strOptString, dOptDouble);
                            return;
                        }
                    } catch (JSONException e10) {
                        e = e10;
                        c1947m0 = c1947m1;
                        R0.h(c1947m0);
                        c1947m0.f17991f.a(e, "Failed to parse the Deferred Deep Link response. exception");
                    }
                } catch (JSONException e11) {
                    e = e11;
                    c1947m1 = c1947m3;
                }
            }
            R0.h(c1947m1);
            c1947m0 = c1947m1;
            try {
                c1947m0.f17994j.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
            } catch (JSONException e12) {
                e = e12;
                R0.h(c1947m0);
                c1947m0.f17991f.a(e, "Failed to parse the Deferred Deep Link response. exception");
            }
        } catch (JSONException e13) {
            e = e13;
            c1947m0 = c1947m3;
        }
    }

    @Override // Dh.e
    public void accept(Object obj) {
        JSONObject bagInfo = (JSONObject) obj;
        kotlin.jvm.internal.l.g(bagInfo, "bagInfo");
        C3946m0 c3946m0 = (C3946m0) this.f5051a;
        C1699g.c(c3946m0.f47006x, null, null, new C3965s0(c3946m0, bagInfo, null), 3);
    }

    @Override // jk.InterfaceC5167f
    public void onFailure(InterfaceC5166e call, IOException iOException) {
        kotlin.jvm.internal.l.g(call, "call");
        int i10 = p495y9.k.f85114c;
        iOException.getMessage();
        ((C1709l) this.f5051a).resumeWith(null);
    }

    @Override // jk.InterfaceC5167f
    public void onResponse(InterfaceC5166e call, D d10) {
        kotlin.jvm.internal.l.g(call, "call");
        boolean zC = d10.c();
        C1709l c1709l = (C1709l) this.f5051a;
        if (zC) {
            c1709l.resumeWith(d10);
            return;
        }
        F f10 = d10.f61299g;
        String strI = f10 != null ? f10.i() : null;
        int i10 = p495y9.k.f85114c;
        if (strI == null) {
            strI = d10.f61295c;
        }
        c1709l.resumeWith(r.a(new C1009b(d10.f61296d, strI)));
    }

    @Override // Re.n4
    public void p(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        I1 i10 = (I1) this.f5051a;
        if (!zIsEmpty) {
            i10.f18141a.getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
        i10.f18141a.f17572H.getClass();
        i10.A("auto", "_err", bundle, true, true, System.currentTimeMillis());
    }
}

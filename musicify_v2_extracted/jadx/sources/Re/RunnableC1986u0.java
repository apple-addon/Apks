package Re;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.cast.C4395f2;
import com.google.android.gms.internal.cast.C4436k3;
import com.google.android.gms.internal.cast.C4506t2;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: Re.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1986u0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18140b;

    public /* synthetic */ RunnableC1986u0(Object obj, int i10) {
        this.f18139a = i10;
        this.f18140b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18139a) {
            case 0:
                ((C1991v0) this.f18140b).f18156a.K();
                break;
            case 1:
                t4 t4Var = ((I1) this.f18140b).f17419T;
                R0 r10 = t4Var.f18137a;
                O0 o10 = r10.f17601k;
                R0.h(o10);
                o10.g();
                if (t4Var.b()) {
                    boolean zC = t4Var.c();
                    I1 i10 = r10.f17574M;
                    C2001x0 c2001x0 = r10.f17597h;
                    if (zC) {
                        R0.g(c2001x0);
                        c2001x0.f18194Z.b(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString(Constants.ScionAnalytics.PARAM_MEDIUM, "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        R0.e(i10);
                        i10.K("auto", "_cmpx", bundle);
                    } else {
                        R0.g(c2001x0);
                        String strA = c2001x0.f18194Z.a();
                        if (TextUtils.isEmpty(strA)) {
                            C1947m0 c1947m0 = r10.f17600j;
                            R0.h(c1947m0);
                            c1947m0.f17992g.b("Cache still valid but referrer not found");
                        } else {
                            R0.g(c2001x0);
                            long jA = ((c2001x0.f18195a0.a() / 3600000) - 1) * 3600000;
                            Uri uri = Uri.parse(strA);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jA);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            R0.e(i10);
                            i10.K(str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, (Bundle) pair.second);
                        }
                        R0.g(c2001x0);
                        c2001x0.f18194Z.b(null);
                    }
                    R0.g(c2001x0);
                    c2001x0.f18195a0.b(0L);
                    break;
                }
                break;
            default:
                C4395f2 c4395f2 = (C4395f2) this.f18140b;
                C4506t2 c4506t2 = c4395f2.f53131g;
                if (c4506t2 != null) {
                    c4395f2.f53125a.a((C4436k3) c4395f2.f53127c.b(c4506t2).g(), BR.isExplicit);
                }
                c4395f2.c();
                break;
        }
    }

    public RunnableC1986u0(C1991v0 c1991v0, boolean z10) {
        this.f18139a = 0;
        this.f18140b = c1991v0;
    }
}

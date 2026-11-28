package p371Re;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.cast.C16746f2;
import com.google.android.gms.internal.cast.C16792k3;
import com.google.android.gms.internal.cast.C16872t2;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: Re.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5363u0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18374a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18375b;

    public /* synthetic */ RunnableC5363u0(Object obj, int i10) {
        this.f18374a = i10;
        this.f18375b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18374a) {
            case 0:
                ((C5369v0) this.f18375b).f18391a.m7669K();
                break;
            case 1:
                C5361t4 c5361t4 = ((C5155I1) this.f18375b).f17642T;
                C5198R0 c5198r0 = c5361t4.f18372a;
                C5184O0 c5184o0 = c5198r0.f17829k;
                C5198R0.m7584h(c5184o0);
                c5184o0.mo7517g();
                if (c5361t4.m7962b()) {
                    boolean zM7963c = c5361t4.m7963c();
                    C5155I1 c5155i1 = c5198r0.f17802M;
                    C5381x0 c5381x0 = c5198r0.f17825h;
                    if (zM7963c) {
                        C5198R0.m7583g(c5381x0);
                        c5381x0.f18429Z.m7414b(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString(Constants.ScionAnalytics.PARAM_MEDIUM, "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        C5198R0.m7582e(c5155i1);
                        c5155i1.m7469K("auto", "_cmpx", bundle);
                    } else {
                        C5198R0.m7583g(c5381x0);
                        String strM7413a = c5381x0.f18429Z.m7413a();
                        if (TextUtils.isEmpty(strM7413a)) {
                            C5315m0 c5315m0 = c5198r0.f17828j;
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18225g.m7868b("Cache still valid but referrer not found");
                        } else {
                            C5198R0.m7583g(c5381x0);
                            long jM7999a = ((c5381x0.f18430a0.m7999a() / 3600000) - 1) * 3600000;
                            Uri uri = Uri.parse(strM7413a);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jM7999a);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            C5198R0.m7582e(c5155i1);
                            c5155i1.m7469K(str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, (Bundle) pair.second);
                        }
                        C5198R0.m7583g(c5381x0);
                        c5381x0.f18429Z.m7414b(null);
                    }
                    C5198R0.m7583g(c5381x0);
                    c5381x0.f18430a0.m8000b(0L);
                    break;
                }
                break;
            default:
                C16746f2 c16746f2 = (C16746f2) this.f18375b;
                C16872t2 c16872t2 = c16746f2.f54570g;
                if (c16872t2 != null) {
                    c16746f2.f54564a.m20706a((C16792k3) c16746f2.f54566c.m20389b(c16872t2).m20398g(), C13449BR.isExplicit);
                }
                c16746f2.m20537c();
                break;
        }
    }

    public RunnableC5363u0(C5369v0 c5369v0, boolean z10) {
        this.f18374a = 0;
        this.f18375b = c5369v0;
    }
}

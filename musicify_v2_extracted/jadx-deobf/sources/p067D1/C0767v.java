package p067D1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.InterfaceC9169g0;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17109Z4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17102Y4;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p279N5.C3874b0;
import p294O0.InterfaceC4280i;
import p354Qi.C4816f;
import p354Qi.C4819i;
import p368Rb.C5068n;
import p371Re.InterfaceC5193Q;
import p435Ui.InterfaceC6843d;
import p437V.C6935g;
import p568bc.C9916a;
import p568bc.C9922g;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p918vj.InterfaceC23838b;
import p920w0.C23995S5;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25196g;
import p960xj.InterfaceC25199j;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: D1.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0767v implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static C20307b f2526b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2527a;

    public /* synthetic */ C0767v(int i10) {
        this.f2527a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m1391b(String text, InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(119727913);
        int i11 = i10 | (c25613qMo31819i.mo31809O(modifier) ? 4 : 2) | (c25613qMo31819i.mo31809O(text) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(text, modifier, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u.m24823d(c25613qMo31819i), c25613q, ((i11 >> 3) & 14) | ((i11 << 3) & 112), 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6935g(i10, modifier, text);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m1392c(String str, C0761p c0761p, int i10) {
        if (i10 == 0 && C19981l.m26521c(c0761p, C0761p.f2516d) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c0761p.f2520a, i10 == 1);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC9169g0 m1393d(View view) {
        C19981l.m26525g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            InterfaceC9169g0 interfaceC9169g0 = tag instanceof InterfaceC9169g0 ? (InterfaceC9169g0) tag : null;
            if (interfaceC9169g0 != null) {
                return interfaceC9169g0;
            }
            Object objM5961f = C3874b0.m5961f(view);
            view = objM5961f instanceof View ? (View) objM5961f : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final C20307b m1394e() {
        synchronized (C19965G.f64588a.mo26494b(C20307b.class)) {
            try {
                if (f2526b == null) {
                    C20307b c20307b = new C20307b();
                    f2526b = c20307b;
                    c20307b.m26792d();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C20307b c20307b2 = f2526b;
        if (c20307b2 != null) {
            return c20307b2;
        }
        C19981l.m26531m("sStoreApiInstance");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m1395f(InterfaceC23366i interfaceC23366i, InterfaceC23823l p8) {
        C19981l.m26525g(interfaceC23366i, "<this>");
        C19981l.m26525g(p8, "p");
        return interfaceC23366i.invoke();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1396g(Uri uri) {
        return uri != null && GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: i */
    public static final C4816f m1397i(C4819i c4819i, InterfaceC6843d annotationsOwner) {
        C19981l.m26525g(c4819i, "<this>");
        C19981l.m26525g(annotationsOwner, "annotationsOwner");
        return new C4816f(c4819i, annotationsOwner, false);
    }

    /* JADX INFO: renamed from: j */
    public static BaseActivity m1398j(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            if (context instanceof BaseActivity) {
                return (BaseActivity) context;
            }
            return null;
        }
        if (context instanceof ContextWrapper) {
            return m1398j(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final void m1399k(View view, InterfaceC9169g0 interfaceC9169g0) {
        C19981l.m26525g(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, interfaceC9169g0);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1400l(InterfaceC23838b interfaceC23838b, InterfaceC25196g interfaceC25196g, InterfaceC25196g interfaceC25196g2) {
        if (interfaceC23838b.mo24979B(interfaceC25196g) == interfaceC23838b.mo24979B(interfaceC25196g2) && interfaceC23838b.mo25017g0(interfaceC25196g) == interfaceC23838b.mo25017g0(interfaceC25196g2) && interfaceC23838b.mo25005a0(interfaceC25196g) == interfaceC23838b.mo25005a0(interfaceC25196g2) && interfaceC23838b.mo25003Z(interfaceC23838b.mo25045z(interfaceC25196g), interfaceC23838b.mo25045z(interfaceC25196g2))) {
            if (interfaceC23838b.mo25040u(interfaceC25196g, interfaceC25196g2)) {
                return true;
            }
            int iMo24979B = interfaceC23838b.mo24979B(interfaceC25196g);
            for (int i10 = 0; i10 < iMo24979B; i10++) {
                InterfaceC25199j interfaceC25199jMo24995R = interfaceC23838b.mo24995R(interfaceC25196g, i10);
                InterfaceC25199j interfaceC25199jMo24995R2 = interfaceC23838b.mo24995R(interfaceC25196g2, i10);
                if (interfaceC23838b.mo25034p(interfaceC25199jMo24995R) == interfaceC23838b.mo25034p(interfaceC25199jMo24995R2)) {
                    if (!interfaceC23838b.mo25034p(interfaceC25199jMo24995R)) {
                        if (interfaceC23838b.mo24981D(interfaceC25199jMo24995R) == interfaceC23838b.mo24981D(interfaceC25199jMo24995R2)) {
                            AbstractC23594o0 abstractC23594o0Mo24984G = interfaceC23838b.mo24984G(interfaceC25199jMo24995R);
                            C19981l.m26522d(abstractC23594o0Mo24984G);
                            AbstractC23594o0 abstractC23594o0Mo24984G2 = interfaceC23838b.mo24984G(interfaceC25199jMo24995R2);
                            C19981l.m26522d(abstractC23594o0Mo24984G2);
                            if (!m1401m(interfaceC23838b, abstractC23594o0Mo24984G, abstractC23594o0Mo24984G2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1401m(InterfaceC23838b interfaceC23838b, InterfaceC25195f interfaceC25195f, InterfaceC25195f interfaceC25195f2) {
        if (interfaceC25195f == interfaceC25195f2) {
            return true;
        }
        AbstractC23547H abstractC23547HMo24982E = interfaceC23838b.mo24982E(interfaceC25195f);
        AbstractC23547H abstractC23547HMo24982E2 = interfaceC23838b.mo24982E(interfaceC25195f2);
        if (abstractC23547HMo24982E != null && abstractC23547HMo24982E2 != null) {
            return m1400l(interfaceC23838b, abstractC23547HMo24982E, abstractC23547HMo24982E2);
        }
        AbstractC23601t abstractC23601tMo25031n0 = interfaceC23838b.mo25031n0(interfaceC25195f);
        AbstractC23601t abstractC23601tMo25031n1 = interfaceC23838b.mo25031n0(interfaceC25195f2);
        return abstractC23601tMo25031n0 != null && abstractC23601tMo25031n1 != null && m1400l(interfaceC23838b, interfaceC23838b.mo25026l(abstractC23601tMo25031n0), interfaceC23838b.mo25026l(abstractC23601tMo25031n1)) && m1400l(interfaceC23838b, interfaceC23838b.mo25001X(abstractC23601tMo25031n0), interfaceC23838b.mo25001X(abstractC23601tMo25031n1));
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f2527a) {
            case 3:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20947r());
            default:
                return Boolean.valueOf(((InterfaceC17102Y4) C17109Z4.f55115b.get()).mo21388c());
        }
    }

    /* JADX INFO: renamed from: h */
    public void m1402h(String str, int i10, String str2, Throwable th2) {
        if (str2 != null) {
            Log.println(i10, str, str2);
        }
        if (th2 != null) {
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            Log.println(i10, str, stringWriter.toString());
        }
    }
}

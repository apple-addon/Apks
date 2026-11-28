package D1;

import N5.b0;
import Re.Q;
import V.C2516g;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.Y4;
import com.google.android.gms.internal.measurement.Z4;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p426uj.AbstractC6327t;
import p426uj.H;
import p426uj.o0;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p243lb.b f2527b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2528a;

    public /* synthetic */ v(int i10) {
        this.f2528a = i10;
    }

    public static final void b(String text, O0.i modifier, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(119727913);
        int i11 = i10 | (c6994qI.O(modifier) ? 4 : 2) | (c6994qI.O(text) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(text, modifier, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u.d(c6994qI), c6994q, ((i11 >> 3) & 14) | ((i11 << 3) & 112), 0, 131064);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2516g(i10, modifier, text);
        }
    }

    public static Typeface c(String str, p pVar, int i10) {
        if (i10 == 0 && kotlin.jvm.internal.l.c(pVar, p.f2517d) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), pVar.f2521a, i10 == 1);
    }

    public static final g0 d(View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            g0 g0Var = tag instanceof g0 ? (g0) tag : null;
            if (g0Var != null) {
                return g0Var;
            }
            Object objF = b0.f(view);
            view = objF instanceof View ? (View) objF : null;
        }
        return null;
    }

    public static final p243lb.b e() {
        synchronized (G.f62970a.b(p243lb.b.class)) {
            try {
                if (f2527b == null) {
                    p243lb.b bVar = new p243lb.b();
                    f2527b = bVar;
                    bVar.d();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p243lb.b bVar2 = f2527b;
        if (bVar2 != null) {
            return bVar2;
        }
        kotlin.jvm.internal.l.m("sStoreApiInstance");
        throw null;
    }

    public static final Object f(p408tj.i iVar, p445vi.l p8) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(p8, "p");
        return iVar.invoke();
    }

    public static boolean g(Uri uri) {
        return uri != null && GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final Qi.f i(Qi.i iVar, Ui.d annotationsOwner) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(annotationsOwner, "annotationsOwner");
        return new Qi.f(iVar, annotationsOwner, false);
    }

    public static BaseActivity j(Context context) {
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
            return j(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static final void k(View view, g0 g0Var) {
        kotlin.jvm.internal.l.g(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, g0Var);
    }

    public static boolean l(vj.b bVar, p484xj.g gVar, p484xj.g gVar2) {
        if (bVar.B(gVar) == bVar.B(gVar2) && bVar.g0(gVar) == bVar.g0(gVar2) && bVar.a0(gVar) == bVar.a0(gVar2) && bVar.Z(bVar.z(gVar), bVar.z(gVar2))) {
            if (bVar.u(gVar, gVar2)) {
                return true;
            }
            int iB = bVar.B(gVar);
            for (int i10 = 0; i10 < iB; i10++) {
                p484xj.j jVarR = bVar.R(gVar, i10);
                p484xj.j jVarR2 = bVar.R(gVar2, i10);
                if (bVar.p(jVarR) == bVar.p(jVarR2)) {
                    if (!bVar.p(jVarR)) {
                        if (bVar.D(jVarR) == bVar.D(jVarR2)) {
                            o0 o0VarG = bVar.G(jVarR);
                            kotlin.jvm.internal.l.d(o0VarG);
                            o0 o0VarG2 = bVar.G(jVarR2);
                            kotlin.jvm.internal.l.d(o0VarG2);
                            if (!m(bVar, o0VarG, o0VarG2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean m(vj.b bVar, p484xj.f fVar, p484xj.f fVar2) {
        if (fVar == fVar2) {
            return true;
        }
        H hE = bVar.E(fVar);
        H hE2 = bVar.E(fVar2);
        if (hE != null && hE2 != null) {
            return l(bVar, hE, hE2);
        }
        AbstractC6327t abstractC6327tN0 = bVar.n0(fVar);
        AbstractC6327t abstractC6327tN1 = bVar.n0(fVar2);
        return abstractC6327tN0 != null && abstractC6327tN1 != null && l(bVar, bVar.l(abstractC6327tN0), bVar.l(abstractC6327tN1)) && l(bVar, bVar.X(abstractC6327tN0), bVar.X(abstractC6327tN1));
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f2528a) {
            case 3:
                return Long.valueOf(((L4) I4.f53457b.get()).r());
            default:
                return Boolean.valueOf(((Y4) Z4.f53671b.get()).c());
        }
    }

    public void h(String str, int i10, String str2, Throwable th2) {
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

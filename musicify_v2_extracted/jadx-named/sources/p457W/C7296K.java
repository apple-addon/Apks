package p457W;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p112F3.C1255m;
import p151H0.C1853i;
import p234L0.C3411d;
import p234L0.InterfaceC3413f;
import p279N5.C3874b0;
import p628f.C18342a;
import p628f.C18343b;
import p628f.C18344c;
import p628f.C18349h;
import p628f.C18351j;
import p661h.AbstractC18836e;
import p661h.InterfaceC18840i;
import p681i.C19025e;
import p728k5.InterfaceC19679e;
import p803oi.InterfaceC21233l;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import tg.InterfaceC23339a;
import tj.C23360c;

/* JADX INFO: renamed from: W.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7296K implements InterfaceC23339a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f24742a = 0;

    public C7296K(C23360c c23360c) {
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: renamed from: b */
    public static final void m9759b(InterfaceC7298L interfaceC7298L, Object obj, int i10, Object obj2, InterfaceC25604n interfaceC25604n, int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1439843069);
        int i12 = (c25613qMo31819i.mo31809O(interfaceC7298L) ? 4 : 2) | i11 | (c25613qMo31819i.mo31809O(obj) ? 32 : 16) | (c25613qMo31819i.mo31815e(i10) ? 256 : 128) | (c25613qMo31819i.mo31809O(obj2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 1171) != 1170)) {
            ((InterfaceC3413f) obj).mo5326e(obj2, C1853i.m3073c(980966366, true, new C7292I(i10, interfaceC7298L, obj2), c25613qMo31819i), c25613qMo31819i, 48);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7294J(interfaceC7298L, obj, i10, obj2, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte m9760c(long j10) {
        C1255m.m2201o((j10 >> 8) == 0, "out of range: %s", j10);
        return (byte) j10;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC19679e m9761d(View view) {
        C19981l.m26525g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            InterfaceC19679e interfaceC19679e = tag instanceof InterfaceC19679e ? (InterfaceC19679e) tag : null;
            if (interfaceC19679e != null) {
                return interfaceC19679e;
            }
            Object objM5961f = C3874b0.m5961f(view);
            view = objM5961f instanceof View ? (View) objM5961f : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static int m9762e(int i10, Context context, boolean z10) {
        return (z10 && i10 == 2) ? context.getResources().getInteger(R.integer.grid_c_column_count) : C15557f1.m19401e(context);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m9763f(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }

    /* JADX INFO: renamed from: g */
    public static final C18351j m9764g(C19025e c19025e, InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n) {
        C19025e c19025e2;
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(c19025e, interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M1095j2 = C0558f.m1095j(interfaceC21233l, interfaceC25604n);
        String str = (String) C3411d.m5322c(new Object[0], null, C18344c.f58966a, interfaceC25604n, 3072, 6);
        InterfaceC18840i interfaceC18840i = (InterfaceC18840i) interfaceC25604n.mo31835y(C18349h.f58981a);
        if (interfaceC18840i == null) {
            interfaceC25604n.mo31810P(1006590171);
            Object baseContext = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof InterfaceC18840i) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            interfaceC18840i = (InterfaceC18840i) baseContext;
        } else {
            interfaceC25604n.mo31810P(1006589303);
        }
        interfaceC25604n.mo31804J();
        if (interfaceC18840i == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        AbstractC18836e abstractC18836eMo12342e = interfaceC18840i.mo12342e();
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C18342a();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C18342a c18342a = (C18342a) objMo31795A;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = new C18351j(c18342a, interfaceC25623t0M1095j);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C18351j c18351j = (C18351j) objMo31795A2;
        boolean zMo31797C = interfaceC25604n.mo31797C(c18342a) | interfaceC25604n.mo31797C(abstractC18836eMo12342e) | interfaceC25604n.mo31809O(str) | interfaceC25604n.mo31797C(c19025e) | interfaceC25604n.mo31809O(interfaceC25623t0M1095j2);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A3 == obj) {
            c19025e2 = c19025e;
            objMo31795A3 = new C18343b(c18342a, abstractC18836eMo12342e, str, c19025e2, interfaceC25623t0M1095j2);
            interfaceC25604n.mo31830t(objMo31795A3);
        } else {
            c19025e2 = c19025e;
        }
        C25555V.m31749b(abstractC18836eMo12342e, str, c19025e2, (InterfaceC21233l) objMo31795A3, interfaceC25604n);
        return c18351j;
    }

    /* JADX INFO: renamed from: h */
    public static final void m9765h(View view, InterfaceC19679e interfaceC19679e) {
        C19981l.m26525g(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, interfaceC19679e);
    }

    @Override // tg.InterfaceC23339a
    /* JADX INFO: renamed from: a */
    public void mo505a(Bundle bundle) {
        Log.isLoggable("FirebaseCrashlytics", 3);
    }
}

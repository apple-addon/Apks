package W;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;
import java.util.concurrent.ConcurrentHashMap;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24422a = 0;

    public K(p408tj.c cVar) {
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public static final void b(L l, Object obj, int i10, Object obj2, InterfaceC6988n interfaceC6988n, int i11) {
        C6994q c6994qI = interfaceC6988n.i(1439843069);
        int i12 = (c6994qI.O(l) ? 4 : 2) | i11 | (c6994qI.O(obj) ? 32 : 16) | (c6994qI.e(i10) ? 256 : 128) | (c6994qI.O(obj2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c6994qI.s(i12 & 1, (i12 & 1171) != 1170)) {
            ((L0.f) obj).e(obj2, H0.i.c(980966366, true, new I(i10, l, obj2), c6994qI), c6994qI, 48);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new J(l, obj, i10, obj2, i11);
        }
    }

    public static byte c(long j10) {
        F3.m.o((j10 >> 8) == 0, "out of range: %s", j10);
        return (byte) j10;
    }

    public static final p218k5.e d(View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            p218k5.e eVar = tag instanceof p218k5.e ? (p218k5.e) tag : null;
            if (eVar != null) {
                return eVar;
            }
            Object objF = N5.b0.f(view);
            view = objF instanceof View ? (View) objF : null;
        }
        return null;
    }

    public static int e(int i10, Context context, boolean z10) {
        return (z10 && i10 == 2) ? context.getResources().getInteger(R.integer.grid_c_column_count) : f1.e(context);
    }

    public static final boolean f(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }

    public static final p110f.j g(p171i.e eVar, p308oi.l lVar, InterfaceC6988n interfaceC6988n) {
        p171i.e eVar2;
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j(eVar, interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0J2 = C4.f.j(lVar, interfaceC6988n);
        String str = (String) L0.d.c(new Object[0], null, p110f.c.f57445a, interfaceC6988n, 3072, 6);
        p152h.i iVar = (p152h.i) interfaceC6988n.y(p110f.h.f57460a);
        if (iVar == null) {
            interfaceC6988n.P(1006590171);
            Object baseContext = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof p152h.i) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            iVar = (p152h.i) baseContext;
        } else {
            interfaceC6988n.P(1006589303);
        }
        interfaceC6988n.J();
        if (iVar == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        p152h.e eVarE = iVar.e();
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new p110f.a();
            interfaceC6988n.t(objA);
        }
        p110f.a aVar = (p110f.a) objA;
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = new p110f.j(aVar, interfaceC7000t0J);
            interfaceC6988n.t(objA2);
        }
        p110f.j jVar = (p110f.j) objA2;
        boolean zC = interfaceC6988n.C(aVar) | interfaceC6988n.C(eVarE) | interfaceC6988n.O(str) | interfaceC6988n.C(eVar) | interfaceC6988n.O(interfaceC7000t0J2);
        Object objA3 = interfaceC6988n.A();
        if (zC || objA3 == obj) {
            eVar2 = eVar;
            objA3 = new p110f.b(aVar, eVarE, str, eVar2, interfaceC7000t0J2);
            interfaceC6988n.t(objA3);
        } else {
            eVar2 = eVar;
        }
        p506z0.V.b(eVarE, str, eVar2, (p308oi.l) objA3, interfaceC6988n);
        return jVar;
    }

    public static final void h(View view, p218k5.e eVar) {
        kotlin.jvm.internal.l.g(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, eVar);
    }

    @Override // p405tg.a
    public void a(Bundle bundle) {
        Log.isLoggable("FirebaseCrashlytics", 3);
    }
}

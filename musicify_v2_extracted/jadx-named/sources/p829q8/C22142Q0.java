package p829q8;

import android.view.View;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p445V7.C7048a;

/* JADX INFO: renamed from: q8.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22142Q0 {
    /* JADX INFO: renamed from: a */
    public static final void m28708a(View view, int i10) {
        C19981l.m26525g(view, "view");
        if (!(view instanceof LinearProgressIndicator)) {
            view.toString();
            return;
        }
        if (i10 <= 0) {
            ((LinearProgressIndicator) view).setProgress(i10);
            return;
        }
        LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) view;
        int progress = linearProgressIndicator.getProgress();
        boolean z10 = false;
        if (1 <= progress && progress <= i10) {
            z10 = true;
        }
        linearProgressIndicator.mo22450a(i10, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m28709b(View view, float f10, float f11, boolean z10, boolean z11) {
        C19981l.m26525g(view, "view");
        InterfaceC0392n interfaceC0392n = view instanceof InterfaceC0392n ? (InterfaceC0392n) view : null;
        if (interfaceC0392n == null) {
            view.toString();
            return;
        }
        C0388j.a aVarM682g = interfaceC0392n.getShapeAppearanceModel().m682g();
        C7048a c7048a = new C7048a(f10, f11, z11);
        if (z10) {
            aVarM682g.f1353i = c7048a;
        } else {
            aVarM682g.f1355k = c7048a;
        }
        interfaceC0392n.setShapeAppearanceModel(aVarM682g.m684a());
    }
}

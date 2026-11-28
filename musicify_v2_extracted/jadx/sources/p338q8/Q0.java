package p338q8;

import Bf.j;
import Bf.n;
import V7.a;
import android.view.View;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q0 {
    public static final void a(View view, int i10) {
        l.g(view, "view");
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
        linearProgressIndicator.a(i10, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(View view, float f10, float f11, boolean z10, boolean z11) {
        l.g(view, "view");
        n nVar = view instanceof n ? (n) view : null;
        if (nVar == null) {
            view.toString();
            return;
        }
        j.a aVarG = nVar.getShapeAppearanceModel().g();
        a aVar = new a(f10, f11, z11);
        if (z10) {
            aVarG.f1367i = aVar;
        } else {
            aVarG.f1369k = aVar;
        }
        nVar.setShapeAppearanceModel(aVarG.a());
    }
}

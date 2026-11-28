package p740l0;

import ai.C8535l;
import ai.EnumC8536m;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import p032Ba.C0291N;

/* JADX INFO: renamed from: l0.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20102t0 {

    /* JADX INFO: renamed from: a */
    public final View f65000a;

    /* JADX INFO: renamed from: b */
    public final Object f65001b = C8535l.m11030a(EnumC8536m.NONE, new C0291N(this, 8));

    public C20102t0(View view) {
        this.f65000a = view;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public final InputMethodManager m26644a() {
        return (InputMethodManager) this.f65001b.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m26645b(int i10, int i11, int i12, int i13) {
        m26644a().updateSelection(this.f65000a, i10, i11, i12, i13);
    }
}

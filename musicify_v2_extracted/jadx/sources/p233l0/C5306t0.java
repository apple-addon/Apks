package p233l0;

import Ba.N;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import p020ai.l;
import p020ai.m;

/* JADX INFO: renamed from: l0.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5306t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f63377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f63378b = l.a(m.NONE, new N(this, 8));

    public C5306t0(View view) {
        this.f63377a = view;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    public final InputMethodManager a() {
        return (InputMethodManager) this.f63378b.getValue();
    }

    public final void b(int i10, int i11, int i12, int i13) {
        a().updateSelection(this.f63377a, i10, i11, i12, i13);
    }
}

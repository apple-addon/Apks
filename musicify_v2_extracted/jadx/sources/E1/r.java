package E1;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import p020ai.InterfaceC2824d;
import p468x2.C6777v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3155b = p020ai.l.a(p020ai.m.NONE, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6777v f3156c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<InputMethodManager> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final InputMethodManager invoke() {
            Object systemService = r.this.f3154a.getContext().getSystemService("input_method");
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public r(View view) {
        this.f3154a = view;
        this.f3156c = new C6777v(view);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    public final void a(int i10, int i11, int i12, int i13) {
        ((InputMethodManager) this.f3155b.getValue()).updateSelection(this.f3154a, i10, i11, i12, i13);
    }
}

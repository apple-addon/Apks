package p089E1;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p943x2.C24900v;

/* JADX INFO: renamed from: E1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class C0983r {

    /* JADX INFO: renamed from: a */
    public final View f3159a;

    /* JADX INFO: renamed from: b */
    public final Object f3160b = C8535l.m11030a(EnumC8536m.NONE, new a());

    /* JADX INFO: renamed from: c */
    public final C24900v f3161c;

    /* JADX INFO: renamed from: E1.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InputMethodManager> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final InputMethodManager invoke() {
            Object systemService = C0983r.this.f3159a.getContext().getSystemService("input_method");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public C0983r(View view) {
        this.f3159a = view;
        this.f3161c = new C24900v(view);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public final void m1699a(int i10, int i11, int i12, int i13) {
        ((InputMethodManager) this.f3160b.getValue()).updateSelection(this.f3159a, i10, i11, i12, i13);
    }
}

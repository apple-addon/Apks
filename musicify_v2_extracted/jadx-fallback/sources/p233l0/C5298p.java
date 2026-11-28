package p233l0;

/* JADX INFO: renamed from: l0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5298p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f63351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.inputmethod.InputMethodManager f63352b;

    public C5298p(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.f63351a = r1
            return
    }

    public final android.view.inputmethod.InputMethodManager a() {
            r2 = this;
            android.view.inputmethod.InputMethodManager r0 = r2.f63352b
            if (r0 != 0) goto L19
            android.view.View r0 = r2.f63351a
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.l.e(r0, r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r2.f63352b = r0
        L19:
            return r0
    }

    public void b() {
            r0 = this;
            return
    }

    public final void c(android.view.inputmethod.CursorAnchorInfo r2) {
            r1 = this;
            android.view.inputmethod.InputMethodManager r0 = r1.a()
            android.view.View r1 = r1.f63351a
            r0.updateCursorAnchorInfo(r1, r2)
            return
    }
}

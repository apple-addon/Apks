package p233l0;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: l0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5298p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f63351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputMethodManager f63352b;

    public C5298p(View view) {
        this.f63351a = view;
    }

    public final InputMethodManager a() {
        InputMethodManager inputMethodManager = this.f63352b;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        Object systemService = this.f63351a.getContext().getSystemService("input_method");
        l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService;
        this.f63352b = inputMethodManager2;
        return inputMethodManager2;
    }

    public final void c(CursorAnchorInfo cursorAnchorInfo) {
        a().updateCursorAnchorInfo(this.f63351a, cursorAnchorInfo);
    }

    public void b() {
    }
}

package p740l0;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: l0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C20092p {

    /* JADX INFO: renamed from: a */
    public final View f64974a;

    /* JADX INFO: renamed from: b */
    public InputMethodManager f64975b;

    public C20092p(View view) {
        this.f64974a = view;
    }

    /* JADX INFO: renamed from: a */
    public final InputMethodManager m26638a() {
        InputMethodManager inputMethodManager = this.f64975b;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        Object systemService = this.f64974a.getContext().getSystemService("input_method");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService;
        this.f64975b = inputMethodManager2;
        return inputMethodManager2;
    }

    /* JADX INFO: renamed from: c */
    public final void m26640c(CursorAnchorInfo cursorAnchorInfo) {
        m26638a().updateCursorAnchorInfo(this.f64974a, cursorAnchorInfo);
    }

    /* JADX INFO: renamed from: b */
    public void mo26639b() {
    }
}

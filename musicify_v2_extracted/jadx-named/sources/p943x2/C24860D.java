package p943x2;

import android.view.View;

/* JADX INFO: renamed from: x2.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24860D extends C24861E.b<Boolean> {
    @Override // p943x2.C24861E.b
    /* JADX INFO: renamed from: a */
    public final Boolean mo30913a(View view) {
        return Boolean.valueOf(C24861E.h.m30954b(view));
    }

    @Override // p943x2.C24861E.b
    /* JADX INFO: renamed from: b */
    public final void mo30914b(View view, Boolean bool) {
        C24861E.h.m30956d(view, bool.booleanValue());
    }

    @Override // p943x2.C24861E.b
    /* JADX INFO: renamed from: d */
    public final boolean mo30915d(Boolean bool, Boolean bool2) {
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return true ^ ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
    }
}

package p468x2;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends E.b<Boolean> {
    @Override // x2.E.b
    public final Boolean a(View view) {
        return Boolean.valueOf(E.h.b(view));
    }

    @Override // x2.E.b
    public final void b(View view, Boolean bool) {
        E.h.d(view, bool.booleanValue());
    }

    @Override // x2.E.b
    public final boolean d(Boolean bool, Boolean bool2) {
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return true ^ ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
    }
}

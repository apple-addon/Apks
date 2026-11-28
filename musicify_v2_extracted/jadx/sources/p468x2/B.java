package p468x2;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends E.b<CharSequence> {
    @Override // x2.E.b
    public final CharSequence a(View view) {
        return E.h.a(view);
    }

    @Override // x2.E.b
    public final void b(View view, CharSequence charSequence) {
        E.h.e(view, charSequence);
    }

    @Override // x2.E.b
    public final boolean d(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}

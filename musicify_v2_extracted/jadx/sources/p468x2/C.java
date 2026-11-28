package p468x2;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends E.b<CharSequence> {
    @Override // x2.E.b
    public final CharSequence a(View view) {
        return E.j.b(view);
    }

    @Override // x2.E.b
    public final void b(View view, CharSequence charSequence) {
        E.j.d(view, charSequence);
    }

    @Override // x2.E.b
    public final boolean d(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}

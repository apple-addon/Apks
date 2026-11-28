package p297o7;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f66898a;

    public L(N n10) {
        this.f66898a = n10;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String strValueOf = String.valueOf(editable);
        N n10 = this.f66898a;
        n10.f66905e = strValueOf;
        n10.f66904d = System.currentTimeMillis();
        n10.f66902b.postDelayed(n10.f66906f, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        N n10 = this.f66898a;
        n10.f66902b.removeCallbacks(n10.f66906f);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}

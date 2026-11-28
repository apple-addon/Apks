package p792o7;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: renamed from: o7.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21069L implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21071N f68572a;

    public C21069L(C21071N c21071n) {
        this.f68572a = c21071n;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String strValueOf = String.valueOf(editable);
        C21071N c21071n = this.f68572a;
        c21071n.f68579e = strValueOf;
        c21071n.f68578d = System.currentTimeMillis();
        c21071n.f68576b.postDelayed(c21071n.f68580f, 1000L);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        C21071N c21071n = this.f68572a;
        c21071n.f68576b.removeCallbacks(c21071n.f68580f);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}

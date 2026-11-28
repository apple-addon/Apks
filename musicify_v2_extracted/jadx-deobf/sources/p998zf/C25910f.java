package p998zf;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.material.search.SearchView;

/* JADX INFO: renamed from: zf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25910f implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchView f89462a;

    public C25910f(SearchView searchView) {
        this.f89462a = searchView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f89462a.f56435l.setVisibility(charSequence.length() > 0 ? 0 : 8);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}

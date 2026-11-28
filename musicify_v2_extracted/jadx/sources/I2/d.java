package I2;

import android.text.Editable;
import android.text.TextWatcher;
import com.apple.android.music.model.CollectionItemView;
import p338q8.C5861db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5861db.a f6961a;

    public d(C5861db.a aVar) {
        this.f6961a = aVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        C5861db.a aVar = this.f6961a;
        if (aVar != null) {
            C5861db c5861db = C5861db.this;
            String string = c5861db.f72162e0.getText().toString();
            CollectionItemView collectionItemView = (CollectionItemView) c5861db.f72018d0;
            if (collectionItemView != null) {
                collectionItemView.setDescription(string);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}

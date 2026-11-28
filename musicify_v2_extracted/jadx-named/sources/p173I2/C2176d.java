package p173I2;

import android.text.Editable;
import android.text.TextWatcher;
import com.apple.android.music.model.CollectionItemView;
import p829q8.C22376db;

/* JADX INFO: renamed from: I2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2176d implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C22376db.a f7029a;

    public C2176d(C22376db.a aVar) {
        this.f7029a = aVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        C22376db.a aVar = this.f7029a;
        if (aVar != null) {
            C22376db c22376db = C22376db.this;
            String string = c22376db.f73870e0.getText().toString();
            CollectionItemView collectionItemView = (CollectionItemView) c22376db.f73726d0;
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

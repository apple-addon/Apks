package I2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements android.text.TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p338q8.C5861db.a f6961a;

    public d(p338q8.C5861db.a r1) {
            r0 = this;
            r0.<init>()
            r0.f6961a = r1
            return
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(android.text.Editable r1) {
            r0 = this;
            return
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            return
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            q8.db$a r0 = r0.f6961a
            if (r0 == 0) goto L19
            q8.db r0 = r0.f72165a
            com.apple.android.music.common.views.CustomEditText r1 = r0.f72162e0
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.io.Serializable r0 = r0.f72018d0
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L19
            r0.setDescription(r1)
        L19:
            return
    }
}

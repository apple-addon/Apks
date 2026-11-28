package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5493b;

    public /* synthetic */ x(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5492a = r2
            r0.f5493b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f5493b
            int r3 = r3.f5492a
            switch(r3) {
                case 0: goto L3d;
                case 1: goto L37;
                case 2: goto L30;
                default: goto L8;
            }
        L8:
            boolean r3 = r4 instanceof com.apple.android.music.common.SwipingPageHeaderActionButton
            if (r3 == 0) goto L10
            r3 = r4
            com.apple.android.music.common.SwipingPageHeaderActionButton r3 = (com.apple.android.music.common.SwipingPageHeaderActionButton) r3
            goto L11
        L10:
            r3 = r0
        L11:
            if (r3 == 0) goto L18
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getMediaEntity()
            goto L19
        L18:
            r3 = r0
        L19:
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r3.getLibraryAttributes()
            goto L21
        L20:
            r2 = r0
        L21:
            java.util.Objects.toString(r2)
            if (r3 == 0) goto L2a
            com.apple.android.music.model.CollectionItemView r0 = r3.toCollectionItemView(r0)
        L2a:
            com.apple.android.music.common.t0 r1 = (com.apple.android.music.common.C3492t0) r1
            r1.t(r4, r0)
            return
        L30:
            com.apple.android.music.commerce.fragments.p r1 = (com.apple.android.music.commerce.fragments.AbstractC3382p) r1
            r3 = 2
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r1, r3)
            return
        L37:
            androidx.mediarouter.app.d r1 = (androidx.mediarouter.app.d) r1
            r1.dismiss()
            return
        L3d:
            Gf.y r1 = (Gf.y) r1
            android.widget.EditText r3 = r1.f5495f
            if (r3 != 0) goto L44
            goto L6d
        L44:
            int r3 = r3.getSelectionEnd()
            android.widget.EditText r4 = r1.f5495f
            if (r4 == 0) goto L5a
            android.text.method.TransformationMethod r4 = r4.getTransformationMethod()
            boolean r4 = r4 instanceof android.text.method.PasswordTransformationMethod
            if (r4 == 0) goto L5a
            android.widget.EditText r4 = r1.f5495f
            r4.setTransformationMethod(r0)
            goto L63
        L5a:
            android.widget.EditText r4 = r1.f5495f
            android.text.method.PasswordTransformationMethod r0 = android.text.method.PasswordTransformationMethod.getInstance()
            r4.setTransformationMethod(r0)
        L63:
            if (r3 < 0) goto L6a
            android.widget.EditText r4 = r1.f5495f
            r4.setSelection(r3)
        L6a:
            r1.q()
        L6d:
            return
    }
}

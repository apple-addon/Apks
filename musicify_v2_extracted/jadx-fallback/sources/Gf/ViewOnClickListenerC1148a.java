package Gf;

/* JADX INFO: renamed from: Gf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1148a implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5405b;

    public /* synthetic */ ViewOnClickListenerC1148a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5404a = r2
            r0.f5405b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f5404a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f5405b
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r1 = (com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent) r1
            com.apple.android.music.common.BaseActivityFragment.p1(r1, r2)
            return
        Ld:
            java.lang.Object r1 = r1.f5405b
            Gf.g r1 = (Gf.g) r1
            android.widget.EditText r2 = r1.f5416i
            if (r2 != 0) goto L16
            goto L22
        L16:
            android.text.Editable r2 = r2.getText()
            if (r2 == 0) goto L1f
            r2.clear()
        L1f:
            r1.q()
        L22:
            return
    }
}

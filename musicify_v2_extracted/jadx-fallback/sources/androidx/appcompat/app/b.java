package androidx.appcompat.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.widget.AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController f29334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController.b f29335b;

    public b(androidx.appcompat.app.AlertController.b r1, androidx.appcompat.app.AlertController r2) {
            r0 = this;
            r0.<init>()
            r0.f29335b = r1
            r0.f29334a = r2
            return
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            androidx.appcompat.app.AlertController$b r1 = r0.f29335b
            android.content.DialogInterface$OnClickListener r2 = r1.f29324n
            androidx.appcompat.app.AlertController r0 = r0.f29334a
            androidx.appcompat.app.d r4 = r0.f29286b
            r2.onClick(r4, r3)
            boolean r1 = r1.f29328r
            if (r1 != 0) goto L14
            androidx.appcompat.app.d r0 = r0.f29286b
            r0.dismiss()
        L14:
            return
    }
}

package androidx.appcompat.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements android.widget.AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController.RecycleListView f29336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController f29337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController.b f29338c;

    public c(androidx.appcompat.app.AlertController.b r1, androidx.appcompat.app.AlertController.RecycleListView r2, androidx.appcompat.app.AlertController r3) {
            r0 = this;
            r0.<init>()
            r0.f29338c = r1
            r0.f29336a = r2
            r0.f29337b = r3
            return
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            androidx.appcompat.app.AlertController$b r1 = r0.f29338c
            boolean[] r2 = r1.f29326p
            androidx.appcompat.app.AlertController$RecycleListView r4 = r0.f29336a
            if (r2 == 0) goto Le
            boolean r5 = r4.isItemChecked(r3)
            r2[r3] = r5
        Le:
            W4.d$a r1 = r1.f29330t
            androidx.appcompat.app.AlertController r0 = r0.f29337b
            androidx.appcompat.app.d r0 = r0.f29286b
            boolean r2 = r4.isItemChecked(r3)
            r1.onClick(r0, r3, r2)
            return
    }
}

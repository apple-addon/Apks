package androidx.appcompat.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.widget.ArrayAdapter<java.lang.CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController.RecycleListView f29332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.AlertController.b f29333b;

    public a(androidx.appcompat.app.AlertController.b r1, android.view.ContextThemeWrapper r2, int r3, java.lang.CharSequence[] r4, androidx.appcompat.app.AlertController.RecycleListView r5) {
            r0 = this;
            r0.f29333b = r1
            r0.f29332a = r5
            r1 = 16908308(0x1020014, float:2.3877285E-38)
            r0.<init>(r2, r3, r1, r4)
            return
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final android.view.View getView(int r1, android.view.View r2, android.view.ViewGroup r3) {
            r0 = this;
            android.view.View r2 = super.getView(r1, r2, r3)
            androidx.appcompat.app.AlertController$b r3 = r0.f29333b
            boolean[] r3 = r3.f29326p
            if (r3 == 0) goto L14
            boolean r3 = r3[r1]
            if (r3 == 0) goto L14
            androidx.appcompat.app.AlertController$RecycleListView r0 = r0.f29332a
            r3 = 1
            r0.setItemChecked(r1, r3)
        L14:
            return r2
    }
}

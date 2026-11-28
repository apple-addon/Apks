package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: androidx.appcompat.app.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8597c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertController.RecycleListView f29756a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlertController f29757b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AlertController.C8592b f29758c;

    public C8597c(AlertController.C8592b c8592b, AlertController.RecycleListView recycleListView, AlertController alertController) {
        this.f29758c = c8592b;
        this.f29756a = recycleListView;
        this.f29757b = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        AlertController.C8592b c8592b = this.f29758c;
        boolean[] zArr = c8592b.f29746p;
        AlertController.RecycleListView recycleListView = this.f29756a;
        if (zArr != null) {
            zArr[i10] = recycleListView.isItemChecked(i10);
        }
        c8592b.f29750t.onClick(this.f29757b.f29703b, i10, recycleListView.isItemChecked(i10));
    }
}

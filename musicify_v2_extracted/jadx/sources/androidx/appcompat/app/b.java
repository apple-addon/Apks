package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController f29334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f29335b;

    public b(AlertController.b bVar, AlertController alertController) {
        this.f29335b = bVar;
        this.f29334a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        AlertController.b bVar = this.f29335b;
        DialogInterface.OnClickListener onClickListener = bVar.f29324n;
        AlertController alertController = this.f29334a;
        onClickListener.onClick(alertController.f29286b, i10);
        if (bVar.f29328r) {
            return;
        }
        alertController.f29286b.dismiss();
    }
}

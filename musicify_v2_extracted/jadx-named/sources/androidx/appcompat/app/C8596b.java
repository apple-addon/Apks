package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: androidx.appcompat.app.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8596b implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertController f29754a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlertController.C8592b f29755b;

    public C8596b(AlertController.C8592b c8592b, AlertController alertController) {
        this.f29755b = c8592b;
        this.f29754a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        AlertController.C8592b c8592b = this.f29755b;
        DialogInterface.OnClickListener onClickListener = c8592b.f29744n;
        AlertController alertController = this.f29754a;
        onClickListener.onClick(alertController.f29703b, i10);
        if (c8592b.f29748r) {
            return;
        }
        alertController.f29703b.dismiss();
    }
}

package je;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import ne.C20856m;

/* JADX INFO: renamed from: je.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19521k extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public AlertDialog f62753a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f62754b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f62755c;

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f62754b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f62753a;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f62755c == null) {
            Context context = getContext();
            C20856m.m27427h(context);
            this.f62755c = new AlertDialog.Builder(context).create();
        }
        return this.f62755c;
    }
}

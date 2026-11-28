package je;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import ne.C20856m;

/* JADX INFO: renamed from: je.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DialogFragmentC19513c extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public AlertDialog f62734a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f62735b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f62736c;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f62735b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f62734a;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f62736c == null) {
            Activity activity = getActivity();
            C20856m.m27427h(activity);
            this.f62736c = new AlertDialog.Builder(activity).create();
        }
        return this.f62736c;
    }
}

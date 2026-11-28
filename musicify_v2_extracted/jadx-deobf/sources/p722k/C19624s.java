package p722k;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;

/* JADX INFO: renamed from: k.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C19624s extends DialogFragment {
    public C19624s() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC19623r(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setupDialog(Dialog dialog, int i10) {
        if (!(dialog instanceof DialogC19623r)) {
            super.setupDialog(dialog, i10);
            return;
        }
        DialogC19623r dialogC19623r = (DialogC19623r) dialog;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        dialogC19623r.m26168c().mo26115n(1);
    }

    public C19624s(int i10) {
        super(i10);
    }
}

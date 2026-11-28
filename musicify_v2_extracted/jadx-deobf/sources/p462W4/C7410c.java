package p462W4;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a;
import androidx.preference.ListPreference;

/* JADX INFO: renamed from: W4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7410c extends AbstractDialogInterfaceOnClickListenerC9369a {

    /* JADX INFO: renamed from: j */
    public int f25073j;

    /* JADX INFO: renamed from: k */
    public CharSequence[] f25074k;

    /* JADX INFO: renamed from: l */
    public CharSequence[] f25075l;

    /* JADX INFO: renamed from: W4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C7410c c7410c = C7410c.this;
            c7410c.f25073j = i10;
            c7410c.f33497h = -1;
            dialogInterface.dismiss();
        }
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a
    /* JADX INFO: renamed from: f1 */
    public final void mo9845f1(boolean z10) {
        int i10;
        if (!z10 || (i10 = this.f25073j) < 0) {
            return;
        }
        String string = this.f25075l[i10].toString();
        ListPreference listPreference = (ListPreference) m13261d1();
        if (listPreference.m13241a(string)) {
            listPreference.m13235I(string);
        }
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a
    /* JADX INFO: renamed from: g1 */
    public final void mo9848g1(DialogInterfaceC8598d.a aVar) {
        CharSequence[] charSequenceArr = this.f25074k;
        int i10 = this.f25073j;
        a aVar2 = new a();
        AlertController.C8592b c8592b = aVar.f29760a;
        c8592b.f29742l = charSequenceArr;
        c8592b.f29744n = aVar2;
        c8592b.f29749s = i10;
        c8592b.f29748r = true;
        aVar.m11194c(null, null);
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f25073j = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f25074k = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.f25075l = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) m13261d1();
        if (listPreference.f33399v0 == null || (charSequenceArr = listPreference.f33400w0) == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f25073j = listPreference.m13234H(listPreference.f33401x0);
        this.f25074k = listPreference.f33399v0;
        this.f25075l = charSequenceArr;
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f25073j);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f25074k);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f25075l);
    }
}

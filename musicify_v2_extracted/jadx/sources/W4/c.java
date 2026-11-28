package W4;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.preference.ListPreference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.preference.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f24747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence[] f24748k;
    public CharSequence[] l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            c cVar = c.this;
            cVar.f24747j = i10;
            cVar.f32996h = -1;
            dialogInterface.dismiss();
        }
    }

    @Override // androidx.preference.a
    public final void f1(boolean z10) {
        int i10;
        if (!z10 || (i10 = this.f24747j) < 0) {
            return;
        }
        String string = this.l[i10].toString();
        ListPreference listPreference = (ListPreference) d1();
        if (listPreference.a(string)) {
            listPreference.I(string);
        }
    }

    @Override // androidx.preference.a
    public final void g1(androidx.appcompat.app.d.a aVar) {
        CharSequence[] charSequenceArr = this.f24748k;
        int i10 = this.f24747j;
        a aVar2 = new a();
        AlertController.b bVar = aVar.f29340a;
        bVar.l = charSequenceArr;
        bVar.f29324n = aVar2;
        bVar.f29329s = i10;
        bVar.f29328r = true;
        aVar.c(null, null);
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f24747j = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f24748k = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.l = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) d1();
        if (listPreference.f32899v0 == null || (charSequenceArr = listPreference.f32900w0) == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f24747j = listPreference.H(listPreference.f32901x0);
        this.f24748k = listPreference.f32899v0;
        this.l = charSequenceArr;
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f24747j);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f24748k);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.l);
    }
}

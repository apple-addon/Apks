package p462W4;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: W4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7411d extends AbstractDialogInterfaceOnClickListenerC9369a {

    /* JADX INFO: renamed from: j */
    public final HashSet f25077j = new HashSet();

    /* JADX INFO: renamed from: k */
    public boolean f25078k;

    /* JADX INFO: renamed from: l */
    public CharSequence[] f25079l;

    /* JADX INFO: renamed from: x */
    public CharSequence[] f25080x;

    /* JADX INFO: renamed from: W4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements DialogInterface.OnMultiChoiceClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public final void onClick(DialogInterface dialogInterface, int i10, boolean z10) {
            C7411d c7411d = C7411d.this;
            if (z10) {
                c7411d.f25078k |= c7411d.f25077j.add(c7411d.f25080x[i10].toString());
            } else {
                c7411d.f25078k |= c7411d.f25077j.remove(c7411d.f25080x[i10].toString());
            }
        }
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a
    /* JADX INFO: renamed from: f1 */
    public final void mo9845f1(boolean z10) {
        if (z10 && this.f25078k) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) m13261d1();
            HashSet hashSet = this.f25077j;
            if (multiSelectListPreference.m13241a(hashSet)) {
                multiSelectListPreference.m13237H(hashSet);
            }
        }
        this.f25078k = false;
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a
    /* JADX INFO: renamed from: g1 */
    public final void mo9848g1(DialogInterfaceC8598d.a aVar) {
        int length = this.f25080x.length;
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            zArr[i10] = this.f25077j.contains(this.f25080x[i10].toString());
        }
        CharSequence[] charSequenceArr = this.f25079l;
        a aVar2 = new a();
        AlertController.C8592b c8592b = aVar.f29760a;
        c8592b.f29742l = charSequenceArr;
        c8592b.f29750t = aVar2;
        c8592b.f29746p = zArr;
        c8592b.f29747q = true;
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        HashSet hashSet = this.f25077j;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.f25078k = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.f25079l = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.f25080x = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) m13261d1();
        if (multiSelectListPreference.f33406v0 == null || (charSequenceArr = multiSelectListPreference.f33407w0) == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.f33408x0);
        this.f25078k = false;
        this.f25079l = multiSelectListPreference.f33406v0;
        this.f25080x = charSequenceArr;
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f25077j));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f25078k);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.f25079l);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f25080x);
    }
}

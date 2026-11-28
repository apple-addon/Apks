package W4;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.preference.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashSet f24750j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f24751k;
    public CharSequence[] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence[] f24752x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements DialogInterface.OnMultiChoiceClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public final void onClick(DialogInterface dialogInterface, int i10, boolean z10) {
            d dVar = d.this;
            if (z10) {
                dVar.f24751k |= dVar.f24750j.add(dVar.f24752x[i10].toString());
            } else {
                dVar.f24751k |= dVar.f24750j.remove(dVar.f24752x[i10].toString());
            }
        }
    }

    @Override // androidx.preference.a
    public final void f1(boolean z10) {
        if (z10 && this.f24751k) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) d1();
            HashSet hashSet = this.f24750j;
            if (multiSelectListPreference.a(hashSet)) {
                multiSelectListPreference.H(hashSet);
            }
        }
        this.f24751k = false;
    }

    @Override // androidx.preference.a
    public final void g1(androidx.appcompat.app.d.a aVar) {
        int length = this.f24752x.length;
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            zArr[i10] = this.f24750j.contains(this.f24752x[i10].toString());
        }
        CharSequence[] charSequenceArr = this.l;
        a aVar2 = new a();
        AlertController.b bVar = aVar.f29340a;
        bVar.l = charSequenceArr;
        bVar.f29330t = aVar2;
        bVar.f29326p = zArr;
        bVar.f29327q = true;
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        CharSequence[] charSequenceArr;
        super.onCreate(bundle);
        HashSet hashSet = this.f24750j;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.f24751k = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.l = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.f24752x = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) d1();
        if (multiSelectListPreference.f32906v0 == null || (charSequenceArr = multiSelectListPreference.f32907w0) == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.f32908x0);
        this.f24751k = false;
        this.l = multiSelectListPreference.f32906v0;
        this.f24752x = charSequenceArr;
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f24750j));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f24751k);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.l);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f24752x);
    }
}

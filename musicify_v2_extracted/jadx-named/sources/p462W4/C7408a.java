package p462W4;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a;
import androidx.preference.EditTextPreference;

/* JADX INFO: renamed from: W4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7408a extends AbstractDialogInterfaceOnClickListenerC9369a {

    /* JADX INFO: renamed from: j */
    public EditText f25067j;

    /* JADX INFO: renamed from: k */
    public CharSequence f25068k;

    /* JADX INFO: renamed from: l */
    public final a f25069l = new a();

    /* JADX INFO: renamed from: x */
    public long f25070x = -1;

    /* JADX INFO: renamed from: W4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C7408a c7408a = C7408a.this;
            long j10 = c7408a.f25070x;
            if (j10 == -1 || j10 + 1000 <= SystemClock.currentThreadTimeMillis()) {
                return;
            }
            EditText editText = c7408a.f25067j;
            if (editText == null || !editText.isFocused()) {
                c7408a.f25070x = -1L;
                return;
            }
            if (((InputMethodManager) c7408a.f25067j.getContext().getSystemService("input_method")).showSoftInput(c7408a.f25067j, 0)) {
                c7408a.f25070x = -1L;
                return;
            }
            EditText editText2 = c7408a.f25067j;
            a aVar = c7408a.f25069l;
            editText2.removeCallbacks(aVar);
            c7408a.f25067j.postDelayed(aVar, 50L);
        }
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a
    /* JADX INFO: renamed from: e1 */
    public final void mo9844e1(View view) {
        super.mo9844e1(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.f25067j = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.f25067j.setText(this.f25068k);
        EditText editText2 = this.f25067j;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) m13261d1()).getClass();
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a
    /* JADX INFO: renamed from: f1 */
    public final void mo9845f1(boolean z10) {
        if (z10) {
            String string = this.f25067j.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) m13261d1();
            if (editTextPreference.m13241a(string)) {
                editTextPreference.m13230H(string);
            }
        }
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.f25068k = ((EditTextPreference) m13261d1()).f33396v0;
        } else {
            this.f25068k = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.AbstractDialogInterfaceOnClickListenerC9369a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f25068k);
    }
}

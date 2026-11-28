package W4;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.preference.EditTextPreference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class a extends androidx.preference.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EditText f24742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f24743k;
    public final RunnableC0259a l = new RunnableC0259a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f24744x = -1;

    /* JADX INFO: renamed from: W4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0259a implements Runnable {
        public RunnableC0259a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            long j10 = aVar.f24744x;
            if (j10 == -1 || j10 + 1000 <= SystemClock.currentThreadTimeMillis()) {
                return;
            }
            EditText editText = aVar.f24742j;
            if (editText == null || !editText.isFocused()) {
                aVar.f24744x = -1L;
                return;
            }
            if (((InputMethodManager) aVar.f24742j.getContext().getSystemService("input_method")).showSoftInput(aVar.f24742j, 0)) {
                aVar.f24744x = -1L;
                return;
            }
            EditText editText2 = aVar.f24742j;
            RunnableC0259a runnableC0259a = aVar.l;
            editText2.removeCallbacks(runnableC0259a);
            aVar.f24742j.postDelayed(runnableC0259a, 50L);
        }
    }

    @Override // androidx.preference.a
    public final void e1(View view) {
        super.e1(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.f24742j = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.f24742j.setText(this.f24743k);
        EditText editText2 = this.f24742j;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) d1()).getClass();
    }

    @Override // androidx.preference.a
    public final void f1(boolean z10) {
        if (z10) {
            String string = this.f24742j.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) d1();
            if (editTextPreference.a(string)) {
                editTextPreference.H(string);
            }
        }
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.f24743k = ((EditTextPreference) d1()).f32896v0;
        } else {
            this.f24743k = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f24743k);
    }
}

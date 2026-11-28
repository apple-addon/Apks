package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class a extends androidx.preference.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.widget.EditText f24742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.CharSequence f24743k;
    public final W4.a.RunnableC0259a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f24744x;

    /* JADX INFO: renamed from: W4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0259a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W4.a f24745a;

        public RunnableC0259a(W4.a r1) {
                r0 = this;
                r0.<init>()
                r0.f24745a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                W4.a r6 = r6.f24745a
                long r0 = r6.f24744x
                r2 = -1
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 == 0) goto L4b
                r4 = 1000(0x3e8, double:4.94E-321)
                long r0 = r0 + r4
                long r4 = android.os.SystemClock.currentThreadTimeMillis()
                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r0 <= 0) goto L4b
                android.widget.EditText r0 = r6.f24742j
                if (r0 == 0) goto L49
                boolean r0 = r0.isFocused()
                if (r0 != 0) goto L20
                goto L49
            L20:
                android.widget.EditText r0 = r6.f24742j
                android.content.Context r0 = r0.getContext()
                java.lang.String r1 = "input_method"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
                android.widget.EditText r1 = r6.f24742j
                r4 = 0
                boolean r0 = r0.showSoftInput(r1, r4)
                if (r0 == 0) goto L3a
                r6.f24744x = r2
                return
            L3a:
                android.widget.EditText r0 = r6.f24742j
                W4.a$a r1 = r6.l
                r0.removeCallbacks(r1)
                android.widget.EditText r6 = r6.f24742j
                r2 = 50
                r6.postDelayed(r1, r2)
                return
            L49:
                r6.f24744x = r2
            L4b:
                return
        }
    }

    public a() {
            r2 = this;
            r2.<init>()
            W4.a$a r0 = new W4.a$a
            r0.<init>(r2)
            r2.l = r0
            r0 = -1
            r2.f24744x = r0
            return
    }

    @Override // androidx.preference.a
    public final void e1(android.view.View r2) {
            r1 = this;
            super.e1(r2)
            r0 = 16908291(0x1020003, float:2.3877237E-38)
            android.view.View r2 = r2.findViewById(r0)
            android.widget.EditText r2 = (android.widget.EditText) r2
            r1.f24742j = r2
            if (r2 == 0) goto L31
            r2.requestFocus()
            android.widget.EditText r2 = r1.f24742j
            java.lang.CharSequence r0 = r1.f24743k
            r2.setText(r0)
            android.widget.EditText r2 = r1.f24742j
            android.text.Editable r0 = r2.getText()
            int r0 = r0.length()
            r2.setSelection(r0)
            androidx.preference.DialogPreference r1 = r1.d1()
            androidx.preference.EditTextPreference r1 = (androidx.preference.EditTextPreference) r1
            r1.getClass()
            return
        L31:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Dialog view must contain an EditText with id @android:id/edit"
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.preference.a
    public final void f1(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L1b
            android.widget.EditText r2 = r1.f24742j
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            androidx.preference.DialogPreference r1 = r1.d1()
            androidx.preference.EditTextPreference r1 = (androidx.preference.EditTextPreference) r1
            boolean r0 = r1.a(r2)
            if (r0 == 0) goto L1b
            r1.H(r2)
        L1b:
            return
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            if (r2 != 0) goto L10
            androidx.preference.DialogPreference r2 = r1.d1()
            androidx.preference.EditTextPreference r2 = (androidx.preference.EditTextPreference) r2
            java.lang.String r2 = r2.f32896v0
            r1.f24743k = r2
            return
        L10:
            java.lang.String r0 = "EditTextPreferenceDialogFragment.text"
            java.lang.CharSequence r2 = r2.getCharSequence(r0)
            r1.f24743k = r2
            return
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            java.lang.String r0 = "EditTextPreferenceDialogFragment.text"
            java.lang.CharSequence r1 = r1.f24743k
            r2.putCharSequence(r0, r1)
            return
    }
}

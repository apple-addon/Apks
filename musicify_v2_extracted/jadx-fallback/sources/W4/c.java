package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.preference.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f24747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.CharSequence[] f24748k;
    public java.lang.CharSequence[] l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.content.DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W4.c f24749a;

        public a(W4.c r1) {
                r0 = this;
                r0.<init>()
                r0.f24749a = r1
                return
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(android.content.DialogInterface r1, int r2) {
                r0 = this;
                W4.c r0 = r0.f24749a
                r0.f24747j = r2
                r2 = -1
                r0.f32996h = r2
                r1.dismiss()
                return
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.preference.a
    public final void f1(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L1d
            int r2 = r1.f24747j
            if (r2 < 0) goto L1d
            java.lang.CharSequence[] r0 = r1.l
            r2 = r0[r2]
            java.lang.String r2 = r2.toString()
            androidx.preference.DialogPreference r1 = r1.d1()
            androidx.preference.ListPreference r1 = (androidx.preference.ListPreference) r1
            boolean r0 = r1.a(r2)
            if (r0 == 0) goto L1d
            r1.I(r2)
        L1d:
            return
    }

    @Override // androidx.preference.a
    public final void g1(androidx.appcompat.app.d.a r4) {
            r3 = this;
            java.lang.CharSequence[] r0 = r3.f24748k
            int r1 = r3.f24747j
            W4.c$a r2 = new W4.c$a
            r2.<init>(r3)
            androidx.appcompat.app.AlertController$b r3 = r4.f29340a
            r3.l = r0
            r3.f29324n = r2
            r3.f29329s = r1
            r0 = 1
            r3.f29328r = r0
            r3 = 0
            r4.c(r3, r3)
            return
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            if (r3 != 0) goto L2a
            androidx.preference.DialogPreference r3 = r2.d1()
            androidx.preference.ListPreference r3 = (androidx.preference.ListPreference) r3
            java.lang.CharSequence[] r0 = r3.f32899v0
            if (r0 == 0) goto L22
            java.lang.CharSequence[] r0 = r3.f32900w0
            if (r0 == 0) goto L22
            java.lang.String r1 = r3.f32901x0
            int r1 = r3.H(r1)
            r2.f24747j = r1
            java.lang.CharSequence[] r3 = r3.f32899v0
            r2.f24748k = r3
            r2.l = r0
            return
        L22:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "ListPreference requires an entries array and an entryValues array."
            r2.<init>(r3)
            throw r2
        L2a:
            java.lang.String r0 = "ListPreferenceDialogFragment.index"
            r1 = 0
            int r0 = r3.getInt(r0, r1)
            r2.f24747j = r0
            java.lang.String r0 = "ListPreferenceDialogFragment.entries"
            java.lang.CharSequence[] r0 = r3.getCharSequenceArray(r0)
            r2.f24748k = r0
            java.lang.String r0 = "ListPreferenceDialogFragment.entryValues"
            java.lang.CharSequence[] r3 = r3.getCharSequenceArray(r0)
            r2.l = r3
            return
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "ListPreferenceDialogFragment.index"
            int r1 = r2.f24747j
            r3.putInt(r0, r1)
            java.lang.String r0 = "ListPreferenceDialogFragment.entries"
            java.lang.CharSequence[] r1 = r2.f24748k
            r3.putCharSequenceArray(r0, r1)
            java.lang.String r0 = "ListPreferenceDialogFragment.entryValues"
            java.lang.CharSequence[] r2 = r2.l
            r3.putCharSequenceArray(r0, r2)
            return
    }
}

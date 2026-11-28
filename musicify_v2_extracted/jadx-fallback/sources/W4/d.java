package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.preference.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.HashSet f24750j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f24751k;
    public java.lang.CharSequence[] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.CharSequence[] f24752x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.content.DialogInterface.OnMultiChoiceClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W4.d f24753a;

        public a(W4.d r1) {
                r0 = this;
                r0.<init>()
                r0.f24753a = r1
                return
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public final void onClick(android.content.DialogInterface r2, int r3, boolean r4) {
                r1 = this;
                W4.d r1 = r1.f24753a
                if (r4 == 0) goto L18
                boolean r2 = r1.f24751k
                java.util.HashSet r4 = r1.f24750j
                java.lang.CharSequence[] r0 = r1.f24752x
                r3 = r0[r3]
                java.lang.String r3 = r3.toString()
                boolean r3 = r4.add(r3)
                r2 = r2 | r3
                r1.f24751k = r2
                return
            L18:
                boolean r2 = r1.f24751k
                java.util.HashSet r4 = r1.f24750j
                java.lang.CharSequence[] r0 = r1.f24752x
                r3 = r0[r3]
                java.lang.String r3 = r3.toString()
                boolean r3 = r4.remove(r3)
                r2 = r2 | r3
                r1.f24751k = r2
                return
        }
    }

    public d() {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f24750j = r0
            return
    }

    @Override // androidx.preference.a
    public final void f1(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L17
            boolean r3 = r2.f24751k
            if (r3 == 0) goto L17
            androidx.preference.DialogPreference r3 = r2.d1()
            androidx.preference.MultiSelectListPreference r3 = (androidx.preference.MultiSelectListPreference) r3
            java.util.HashSet r0 = r2.f24750j
            boolean r1 = r3.a(r0)
            if (r1 == 0) goto L17
            r3.H(r0)
        L17:
            r3 = 0
            r2.f24751k = r3
            return
    }

    @Override // androidx.preference.a
    public final void g1(androidx.appcompat.app.d.a r6) {
            r5 = this;
            java.lang.CharSequence[] r0 = r5.f24752x
            int r0 = r0.length
            boolean[] r1 = new boolean[r0]
            r2 = 0
        L6:
            if (r2 >= r0) goto L1b
            java.util.HashSet r3 = r5.f24750j
            java.lang.CharSequence[] r4 = r5.f24752x
            r4 = r4[r2]
            java.lang.String r4 = r4.toString()
            boolean r3 = r3.contains(r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L6
        L1b:
            java.lang.CharSequence[] r0 = r5.l
            W4.d$a r2 = new W4.d$a
            r2.<init>(r5)
            androidx.appcompat.app.AlertController$b r5 = r6.f29340a
            r5.l = r0
            r5.f29330t = r2
            r5.f29326p = r1
            r6 = 1
            r5.f29327q = r6
            return
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r5) {
            r4 = this;
            super.onCreate(r5)
            java.util.HashSet r0 = r4.f24750j
            r1 = 0
            if (r5 != 0) goto L2f
            androidx.preference.DialogPreference r5 = r4.d1()
            androidx.preference.MultiSelectListPreference r5 = (androidx.preference.MultiSelectListPreference) r5
            java.lang.CharSequence[] r2 = r5.f32906v0
            if (r2 == 0) goto L27
            java.lang.CharSequence[] r2 = r5.f32907w0
            if (r2 == 0) goto L27
            r0.clear()
            java.util.HashSet r3 = r5.f32908x0
            r0.addAll(r3)
            r4.f24751k = r1
            java.lang.CharSequence[] r5 = r5.f32906v0
            r4.l = r5
            r4.f24752x = r2
            return
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "MultiSelectListPreference requires an entries array and an entryValues array."
            r4.<init>(r5)
            throw r4
        L2f:
            r0.clear()
            java.lang.String r2 = "MultiSelectListPreferenceDialogFragmentCompat.values"
            java.util.ArrayList r2 = r5.getStringArrayList(r2)
            r0.addAll(r2)
            java.lang.String r0 = "MultiSelectListPreferenceDialogFragmentCompat.changed"
            boolean r0 = r5.getBoolean(r0, r1)
            r4.f24751k = r0
            java.lang.String r0 = "MultiSelectListPreferenceDialogFragmentCompat.entries"
            java.lang.CharSequence[] r0 = r5.getCharSequenceArray(r0)
            r4.l = r0
            java.lang.String r0 = "MultiSelectListPreferenceDialogFragmentCompat.entryValues"
            java.lang.CharSequence[] r5 = r5.getCharSequenceArray(r0)
            r4.f24752x = r5
            return
    }

    @Override // androidx.preference.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.HashSet r1 = r2.f24750j
            r0.<init>(r1)
            java.lang.String r1 = "MultiSelectListPreferenceDialogFragmentCompat.values"
            r3.putStringArrayList(r1, r0)
            java.lang.String r0 = "MultiSelectListPreferenceDialogFragmentCompat.changed"
            boolean r1 = r2.f24751k
            r3.putBoolean(r0, r1)
            java.lang.String r0 = "MultiSelectListPreferenceDialogFragmentCompat.entries"
            java.lang.CharSequence[] r1 = r2.l
            r3.putCharSequenceArray(r0, r1)
            java.lang.String r0 = "MultiSelectListPreferenceDialogFragmentCompat.entryValues"
            java.lang.CharSequence[] r2 = r2.f24752x
            r3.putCharSequenceArray(r0, r2)
            return
    }
}

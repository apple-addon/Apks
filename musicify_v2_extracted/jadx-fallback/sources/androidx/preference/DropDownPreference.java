package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends androidx.preference.ListPreference {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final android.widget.ArrayAdapter f32892A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public android.widget.Spinner f32893B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final androidx.preference.DropDownPreference.a f32894C0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.AdapterView.OnItemSelectedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.DropDownPreference f32895a;

        public a(androidx.preference.DropDownPreference r1) {
                r0 = this;
                r0.<init>()
                r0.f32895a = r1
                return
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
                r0 = this;
                if (r3 < 0) goto L1d
                androidx.preference.DropDownPreference r0 = r0.f32895a
                java.lang.CharSequence[] r1 = r0.f32900w0
                r1 = r1[r3]
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = r0.f32901x0
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L1d
                boolean r2 = r0.a(r1)
                if (r2 == 0) goto L1d
                r0.I(r1)
            L1d:
                return
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(android.widget.AdapterView<?> r1) {
                r0 = this;
                return
        }
    }

    public DropDownPreference(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130969102(0x7f04020e, float:1.7546876E38)
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            androidx.preference.DropDownPreference$a r4 = new androidx.preference.DropDownPreference$a
            r4.<init>(r2)
            r2.f32894C0 = r4
            android.widget.ArrayAdapter r4 = new android.widget.ArrayAdapter
            r0 = 17367049(0x1090009, float:2.516295E-38)
            r4.<init>(r3, r0)
            r2.f32892A0 = r4
            r4.clear()
            java.lang.CharSequence[] r2 = r2.f32899v0
            if (r2 == 0) goto L2e
            int r3 = r2.length
        L20:
            if (r1 >= r3) goto L2e
            r0 = r2[r1]
            java.lang.String r0 = r0.toString()
            r4.add(r0)
            int r1 = r1 + 1
            goto L20
        L2e:
            return
    }

    @Override // androidx.preference.Preference
    public final void r() {
            r0 = this;
            super.r()
            android.widget.ArrayAdapter r0 = r0.f32892A0
            if (r0 == 0) goto La
            r0.notifyDataSetChanged()
        La:
            return
    }

    @Override // androidx.preference.Preference
    public final void v(W4.h r6) {
            r5 = this;
            android.view.View r0 = r6.f33215a
            r1 = 2131364398(0x7f0a0a2e, float:1.8348632E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Spinner r0 = (android.widget.Spinner) r0
            r5.f32893B0 = r0
            android.widget.ArrayAdapter r1 = r5.f32892A0
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r5.f32893B0
            androidx.preference.DropDownPreference$a r1 = r5.f32894C0
            r0.setOnItemSelectedListener(r1)
            android.widget.Spinner r0 = r5.f32893B0
            java.lang.String r1 = r5.f32901x0
            if (r1 == 0) goto L38
            java.lang.CharSequence[] r2 = r5.f32900w0
            if (r2 == 0) goto L38
            int r3 = r2.length
            int r3 = r3 + (-1)
        L26:
            if (r3 < 0) goto L38
            r4 = r2[r3]
            java.lang.String r4 = r4.toString()
            boolean r4 = android.text.TextUtils.equals(r4, r1)
            if (r4 == 0) goto L35
            goto L39
        L35:
            int r3 = r3 + (-1)
            goto L26
        L38:
            r3 = -1
        L39:
            r0.setSelection(r3)
            super.v(r6)
            return
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public final void w() {
            r0 = this;
            android.widget.Spinner r0 = r0.f32893B0
            r0.performClick()
            return
    }
}

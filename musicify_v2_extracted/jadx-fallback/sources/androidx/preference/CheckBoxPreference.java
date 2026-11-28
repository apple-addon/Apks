package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends androidx.preference.TwoStatePreference {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final androidx.preference.CheckBoxPreference.a f32884u0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.CheckBoxPreference f32885a;

        public a(androidx.preference.CheckBoxPreference r1) {
                r0 = this;
                r0.<init>()
                r0.f32885a = r1
                return
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(android.widget.CompoundButton r2, boolean r3) {
                r1 = this;
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                androidx.preference.CheckBoxPreference r1 = r1.f32885a
                boolean r0 = r1.a(r0)
                if (r0 != 0) goto L12
                r1 = r3 ^ 1
                r2.setChecked(r1)
                return
            L12:
                r1.H(r3)
                return
        }
    }

    public CheckBoxPreference(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CheckBoxPreference(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130968835(0x7f040103, float:1.7546335E38)
            r1 = 16842895(0x101008f, float:2.369396E-38)
            int r0 = p253m2.i.a(r3, r0, r1)
            r2.<init>(r3, r4, r0)
            return
    }

    public CheckBoxPreference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public CheckBoxPreference(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
            r1 = this;
            r1.<init>(r2, r3, r4, r5)
            androidx.preference.CheckBoxPreference$a r0 = new androidx.preference.CheckBoxPreference$a
            r0.<init>(r1)
            r1.f32884u0 = r0
            int[] r0 = W4.i.f24779b
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0, r4, r5)
            r3 = 5
            java.lang.String r3 = r2.getString(r3)
            r4 = 0
            if (r3 != 0) goto L1c
            java.lang.String r3 = r2.getString(r4)
        L1c:
            r1.f32984q0 = r3
            boolean r3 = r1.f32983p0
            if (r3 == 0) goto L25
            r1.r()
        L25:
            r3 = 4
            java.lang.String r3 = r2.getString(r3)
            if (r3 != 0) goto L31
            r3 = 1
            java.lang.String r3 = r2.getString(r3)
        L31:
            r1.f32985r0 = r3
            boolean r3 = r1.f32983p0
            if (r3 != 0) goto L3a
            r1.r()
        L3a:
            r3 = 2
            boolean r3 = r2.getBoolean(r3, r4)
            r4 = 3
            boolean r3 = r2.getBoolean(r4, r3)
            r1.f32987t0 = r3
            r2.recycle()
            return
    }

    @Override // androidx.preference.Preference
    public final void C(android.view.View r3) {
            r2 = this;
            super.C(r3)
            java.lang.String r0 = "accessibility"
            android.content.Context r1 = r2.f32921a
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L14
            return
        L14:
            r0 = 16908289(0x1020001, float:2.3877232E-38)
            android.view.View r0 = r3.findViewById(r0)
            r2.J(r0)
            r0 = 16908304(0x1020010, float:2.3877274E-38)
            android.view.View r3 = r3.findViewById(r0)
            r2.I(r3)
            return
    }

    public final void J(android.view.View r4) {
            r3 = this;
            boolean r0 = r4 instanceof android.widget.CompoundButton
            if (r0 == 0) goto Lb
            r1 = r4
            android.widget.CompoundButton r1 = (android.widget.CompoundButton) r1
            r2 = 0
            r1.setOnCheckedChangeListener(r2)
        Lb:
            boolean r1 = r4 instanceof android.widget.Checkable
            if (r1 == 0) goto L17
            r1 = r4
            android.widget.Checkable r1 = (android.widget.Checkable) r1
            boolean r2 = r3.f32983p0
            r1.setChecked(r2)
        L17:
            if (r0 == 0) goto L20
            android.widget.CompoundButton r4 = (android.widget.CompoundButton) r4
            androidx.preference.CheckBoxPreference$a r3 = r3.f32884u0
            r4.setOnCheckedChangeListener(r3)
        L20:
            return
    }

    @Override // androidx.preference.Preference
    public void v(W4.h r2) {
            r1 = this;
            super.v(r2)
            r0 = 16908289(0x1020001, float:2.3877232E-38)
            android.view.View r0 = r2.s(r0)
            r1.J(r0)
            r0 = 16908304(0x1020010, float:2.3877274E-38)
            android.view.View r2 = r2.s(r0)
            r1.I(r2)
            return
    }
}

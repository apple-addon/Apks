package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends androidx.preference.TwoStatePreference {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final androidx.preference.SwitchPreferenceCompat.a f32979u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final java.lang.String f32980v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final java.lang.String f32981w0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.SwitchPreferenceCompat f32982a;

        public a(androidx.preference.SwitchPreferenceCompat r1) {
                r0 = this;
                r0.<init>()
                r0.f32982a = r1
                return
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(android.widget.CompoundButton r2, boolean r3) {
                r1 = this;
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                androidx.preference.SwitchPreferenceCompat r1 = r1.f32982a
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

    public SwitchPreferenceCompat(android.content.Context r4, android.util.AttributeSet r5) {
            r3 = this;
            r0 = 2130969943(0x7f040557, float:1.7548582E38)
            r1 = 0
            r3.<init>(r4, r5, r0, r1)
            androidx.preference.SwitchPreferenceCompat$a r2 = new androidx.preference.SwitchPreferenceCompat$a
            r2.<init>(r3)
            r3.f32979u0 = r2
            int[] r2 = W4.i.f24789m
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r2, r0, r1)
            r5 = 7
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L1f
            java.lang.String r5 = r4.getString(r1)
        L1f:
            r3.f32984q0 = r5
            boolean r5 = r3.f32983p0
            if (r5 == 0) goto L28
            r3.r()
        L28:
            r5 = 6
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L34
            r5 = 1
            java.lang.String r5 = r4.getString(r5)
        L34:
            r3.f32985r0 = r5
            boolean r5 = r3.f32983p0
            if (r5 != 0) goto L3d
            r3.r()
        L3d:
            r5 = 9
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L4a
            r5 = 3
            java.lang.String r5 = r4.getString(r5)
        L4a:
            r3.f32980v0 = r5
            r3.r()
            r5 = 8
            java.lang.String r5 = r4.getString(r5)
            if (r5 != 0) goto L5c
            r5 = 4
            java.lang.String r5 = r4.getString(r5)
        L5c:
            r3.f32981w0 = r5
            r3.r()
            r5 = 2
            boolean r5 = r4.getBoolean(r5, r1)
            r0 = 5
            boolean r5 = r4.getBoolean(r0, r5)
            r3.f32987t0 = r5
            r4.recycle()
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
            r0 = 2131364493(0x7f0a0a8d, float:1.8348825E38)
            android.view.View r0 = r3.findViewById(r0)
            r2.J(r0)
            r0 = 16908304(0x1020010, float:2.3877274E-38)
            android.view.View r3 = r3.findViewById(r0)
            r2.I(r3)
            return
    }

    public final void J(android.view.View r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.appcompat.widget.SwitchCompat
            if (r0 == 0) goto Lb
            r1 = r4
            androidx.appcompat.widget.SwitchCompat r1 = (androidx.appcompat.widget.SwitchCompat) r1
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
            if (r0 == 0) goto L2a
            androidx.appcompat.widget.SwitchCompat r4 = (androidx.appcompat.widget.SwitchCompat) r4
            java.lang.String r0 = r3.f32980v0
            r4.setTextOn(r0)
            java.lang.String r0 = r3.f32981w0
            r4.setTextOff(r0)
            androidx.preference.SwitchPreferenceCompat$a r3 = r3.f32979u0
            r4.setOnCheckedChangeListener(r3)
        L2a:
            return
    }

    @Override // androidx.preference.Preference
    public final void v(W4.h r2) {
            r1 = this;
            super.v(r2)
            r0 = 2131364493(0x7f0a0a8d, float:1.8348825E38)
            android.view.View r0 = r2.s(r0)
            r1.J(r0)
            r0 = 16908304(0x1020010, float:2.3877274E-38)
            android.view.View r2 = r2.s(r0)
            r1.I(r2)
            return
    }
}

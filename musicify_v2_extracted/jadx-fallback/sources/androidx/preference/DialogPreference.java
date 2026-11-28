package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends androidx.preference.Preference {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final java.lang.CharSequence f32886p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final java.lang.String f32887q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f32888r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final java.lang.String f32889s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final java.lang.String f32890t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int f32891u0;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        androidx.preference.Preference r0(java.lang.String r1);
    }

    public DialogPreference(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public DialogPreference(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130969063(0x7f0401e7, float:1.7546797E38)
            r1 = 16842897(0x1010091, float:2.3693964E-38)
            int r0 = p253m2.i.a(r3, r0, r1)
            r2.<init>(r3, r4, r0)
            return
    }

    public DialogPreference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public DialogPreference(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
            r1 = this;
            r1.<init>(r2, r3, r4, r5)
            int[] r0 = W4.i.f24780c
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0, r4, r5)
            r3 = 9
            java.lang.String r3 = r2.getString(r3)
            r4 = 0
            if (r3 != 0) goto L16
            java.lang.String r3 = r2.getString(r4)
        L16:
            r1.f32886p0 = r3
            if (r3 != 0) goto L1e
            java.lang.CharSequence r3 = r1.f32935h
            r1.f32886p0 = r3
        L1e:
            r3 = 8
            java.lang.String r3 = r2.getString(r3)
            if (r3 != 0) goto L2b
            r3 = 1
            java.lang.String r3 = r2.getString(r3)
        L2b:
            r1.f32887q0 = r3
            r3 = 6
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            if (r3 != 0) goto L39
            r3 = 2
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
        L39:
            r1.f32888r0 = r3
            r3 = 11
            java.lang.String r3 = r2.getString(r3)
            if (r3 != 0) goto L48
            r3 = 3
            java.lang.String r3 = r2.getString(r3)
        L48:
            r1.f32889s0 = r3
            r3 = 10
            java.lang.String r3 = r2.getString(r3)
            if (r3 != 0) goto L57
            r3 = 4
            java.lang.String r3 = r2.getString(r3)
        L57:
            r1.f32890t0 = r3
            r3 = 5
            int r3 = r2.getResourceId(r3, r4)
            r4 = 7
            int r3 = r2.getResourceId(r4, r3)
            r1.f32891u0 = r3
            r2.recycle()
            return
    }

    @Override // androidx.preference.Preference
    public void w() {
            r7 = this;
            W4.f r0 = r7.f32923b
            androidx.preference.b r0 = r0.f24768i
            if (r0 == 0) goto Lc9
            r1 = 0
            r3 = r0
            r2 = r1
        L9:
            if (r2 != 0) goto L1d
            if (r3 == 0) goto L1d
            boolean r4 = r3 instanceof androidx.preference.b.d
            if (r4 == 0) goto L18
            r2 = r3
            androidx.preference.b$d r2 = (androidx.preference.b.d) r2
            boolean r2 = r2.a()
        L18:
            androidx.fragment.app.o r3 = r3.getParentFragment()
            goto L9
        L1d:
            if (r2 != 0) goto L31
            android.content.Context r3 = r0.getContext()
            boolean r3 = r3 instanceof androidx.preference.b.d
            if (r3 == 0) goto L31
            android.content.Context r2 = r0.getContext()
            androidx.preference.b$d r2 = (androidx.preference.b.d) r2
            boolean r2 = r2.a()
        L31:
            if (r2 != 0) goto L45
            androidx.fragment.app.t r3 = r0.getActivity()
            boolean r3 = r3 instanceof androidx.preference.b.d
            if (r3 == 0) goto L45
            androidx.fragment.app.t r2 = r0.getActivity()
            androidx.preference.b$d r2 = (androidx.preference.b.d) r2
            boolean r2 = r2.a()
        L45:
            if (r2 == 0) goto L49
            goto Lc9
        L49:
            androidx.fragment.app.G r2 = r0.getParentFragmentManager()
            java.lang.String r3 = "androidx.preference.PreferenceFragment.DIALOG"
            androidx.fragment.app.o r2 = r2.E(r3)
            if (r2 == 0) goto L56
            goto Lc9
        L56:
            boolean r2 = r7 instanceof androidx.preference.EditTextPreference
            java.lang.String r4 = "key"
            r5 = 1
            if (r2 == 0) goto L70
            W4.a r2 = new W4.a
            r2.<init>()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r5)
            java.lang.String r7 = r7.f32946x
            r6.putString(r4, r7)
            r2.setArguments(r6)
            goto L9d
        L70:
            boolean r2 = r7 instanceof androidx.preference.ListPreference
            if (r2 == 0) goto L87
            W4.c r2 = new W4.c
            r2.<init>()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r5)
            java.lang.String r7 = r7.f32946x
            r6.putString(r4, r7)
            r2.setArguments(r6)
            goto L9d
        L87:
            boolean r2 = r7 instanceof androidx.preference.MultiSelectListPreference
            if (r2 == 0) goto La8
            W4.d r2 = new W4.d
            r2.<init>()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r5)
            java.lang.String r7 = r7.f32946x
            r6.putString(r4, r7)
            r2.setArguments(r6)
        L9d:
            r2.setTargetFragment(r0, r1)
            androidx.fragment.app.G r7 = r0.getParentFragmentManager()
            r2.show(r7, r3)
            return
        La8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot display dialog for an unknown Preference type: "
            r1.<init>(r2)
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getSimpleName()
            r1.append(r7)
            java.lang.String r7 = ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference."
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        Lc9:
            return
    }
}

package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends androidx.preference.PreferenceGroup {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final boolean f32957v0;

    public PreferenceScreen(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130969731(0x7f040483, float:1.7548152E38)
            r1 = 16842891(0x101008b, float:2.3693948E-38)
            int r0 = p253m2.i.a(r3, r0, r1)
            r2.<init>(r3, r4, r0)
            r3 = 1
            r2.f32957v0 = r3
            return
    }

    @Override // androidx.preference.Preference
    public final void w() {
            r3 = this;
            android.content.Intent r0 = r3.f32947y
            if (r0 != 0) goto L54
            java.lang.String r0 = r3.f32910H
            if (r0 != 0) goto L54
            java.util.ArrayList r0 = r3.f32951q0
            int r0 = r0.size()
            if (r0 != 0) goto L11
            goto L54
        L11:
            W4.f r3 = r3.f32923b
            androidx.preference.b r3 = r3.f24769j
            if (r3 == 0) goto L54
            r0 = 0
            r1 = r3
        L19:
            if (r0 != 0) goto L2d
            if (r1 == 0) goto L2d
            boolean r2 = r1 instanceof androidx.preference.b.f
            if (r2 == 0) goto L28
            r0 = r1
            androidx.preference.b$f r0 = (androidx.preference.b.f) r0
            boolean r0 = r0.a()
        L28:
            androidx.fragment.app.o r1 = r1.getParentFragment()
            goto L19
        L2d:
            if (r0 != 0) goto L41
            android.content.Context r1 = r3.getContext()
            boolean r1 = r1 instanceof androidx.preference.b.f
            if (r1 == 0) goto L41
            android.content.Context r0 = r3.getContext()
            androidx.preference.b$f r0 = (androidx.preference.b.f) r0
            boolean r0 = r0.a()
        L41:
            if (r0 != 0) goto L54
            androidx.fragment.app.t r0 = r3.getActivity()
            boolean r0 = r0 instanceof androidx.preference.b.f
            if (r0 == 0) goto L54
            androidx.fragment.app.t r3 = r3.getActivity()
            androidx.preference.b$f r3 = (androidx.preference.b.f) r3
            r3.a()
        L54:
            return
    }
}

package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class PreferenceCategory extends androidx.preference.PreferenceGroup {
    public PreferenceCategory(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130969724(0x7f04047c, float:1.7548138E38)
            r1 = 16842892(0x101008c, float:2.369395E-38)
            int r0 = p253m2.i.a(r3, r0, r1)
            r2.<init>(r3, r4, r0)
            return
    }

    @Override // androidx.preference.Preference
    public final boolean F() {
            r0 = this;
            boolean r0 = super.q()
            r0 = r0 ^ 1
            return r0
    }

    @Override // androidx.preference.Preference
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.preference.Preference
    public final void v(W4.h r1) {
            r0 = this;
            super.v(r1)
            android.view.View r0 = r1.f33215a
            r1 = 1
            r0.setAccessibilityHeading(r1)
            return
    }
}

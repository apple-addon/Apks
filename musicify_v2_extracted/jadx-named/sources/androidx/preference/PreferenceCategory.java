package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.apple.android.music.R;
import p462W4.C7415h;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C20567i.m27117a(context, R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: F */
    public final boolean mo13229F() {
        return !super.mo13245q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: q */
    public final boolean mo13245q() {
        return false;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
        c7415h.f33718a.setAccessibilityHeading(true);
    }
}

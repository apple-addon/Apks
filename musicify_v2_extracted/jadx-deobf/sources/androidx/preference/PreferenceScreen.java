package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import p758m2.C20567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: v0 */
    public final boolean f33458v0;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C20567i.m27117a(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle));
        this.f33458v0 = true;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public final void mo13224w() {
        AbstractC9370b abstractC9370b;
        if (this.f33448y != null || this.f33410H != null || this.f33452q0.size() == 0 || (abstractC9370b = this.f33423b.f25097j) == null) {
            return;
        }
        boolean zM13269a = false;
        for (ComponentCallbacksC9028o parentFragment = abstractC9370b; !zM13269a && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof AbstractC9370b.f) {
                zM13269a = ((AbstractC9370b.f) parentFragment).m13269a();
            }
        }
        if (!zM13269a && (abstractC9370b.getContext() instanceof AbstractC9370b.f)) {
            zM13269a = ((AbstractC9370b.f) abstractC9370b.getContext()).m13269a();
        }
        if (zM13269a || !(abstractC9370b.getActivity() instanceof AbstractC9370b.f)) {
            return;
        }
        ((AbstractC9370b.f) abstractC9370b.getActivity()).m13269a();
    }
}

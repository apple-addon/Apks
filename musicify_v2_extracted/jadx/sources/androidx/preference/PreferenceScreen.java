package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final boolean f32957v0;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, i.a(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle));
        this.f32957v0 = true;
    }

    @Override // androidx.preference.Preference
    public final void w() {
        b bVar;
        if (this.f32947y != null || this.f32910H != null || this.f32951q0.size() == 0 || (bVar = this.f32923b.f24769j) == null) {
            return;
        }
        boolean zA = false;
        for (ComponentCallbacksC2867o parentFragment = bVar; !zA && parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof b.f) {
                zA = ((b.f) parentFragment).a();
            }
        }
        if (!zA && (bVar.getContext() instanceof b.f)) {
            zA = ((b.f) bVar.getContext()).a();
        }
        if (zA || !(bVar.getActivity() instanceof b.f)) {
            return;
        }
        ((b.f) bVar.getActivity()).a();
    }
}

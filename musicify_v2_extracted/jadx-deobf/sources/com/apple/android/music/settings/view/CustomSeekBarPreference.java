package com.apple.android.music.settings.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.SeekBarPreference;
import com.apple.android.music.R;
import java.text.NumberFormat;
import java.util.Locale;
import p462W4.C7415h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class CustomSeekBarPreference extends SeekBarPreference {

    /* JADX INFO: renamed from: B0 */
    public final Context f50595B0;

    public CustomSeekBarPreference(Context context) {
        this(context, null, 0, 0);
    }

    @Override // androidx.preference.SeekBarPreference
    /* JADX INFO: renamed from: H */
    public final void mo13254H(int i10) {
        m13255I(i10, true);
        this.f50595B0.getResources().getQuantityString(R.plurals.time_since_seconds, i10, Integer.valueOf(i10)).replace(String.valueOf(i10), NumberFormat.getInstance(Locale.getDefault()).format(i10));
    }

    @Override // androidx.preference.SeekBarPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
    }

    public CustomSeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public CustomSeekBarPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public CustomSeekBarPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f50595B0 = context;
        this.f33434g0 = R.layout.preference_widget_vertical_aligned;
    }
}

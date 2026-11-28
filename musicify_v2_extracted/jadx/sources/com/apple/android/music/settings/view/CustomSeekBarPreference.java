package com.apple.android.music.settings.view;

import W4.h;
import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.SeekBarPreference;
import com.apple.android.music.R;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class CustomSeekBarPreference extends SeekBarPreference {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final Context f49227B0;

    public CustomSeekBarPreference(Context context) {
        this(context, null, 0, 0);
    }

    @Override // androidx.preference.SeekBarPreference
    public final void H(int i10) {
        I(i10, true);
        this.f49227B0.getResources().getQuantityString(R.plurals.time_since_seconds, i10, Integer.valueOf(i10)).replace(String.valueOf(i10), NumberFormat.getInstance(Locale.getDefault()).format(i10));
    }

    @Override // androidx.preference.SeekBarPreference, androidx.preference.Preference
    public final void v(h hVar) {
        super.v(hVar);
    }

    public CustomSeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public CustomSeekBarPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public CustomSeekBarPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f49227B0 = context;
        this.f32934g0 = R.layout.preference_widget_vertical_aligned;
    }
}

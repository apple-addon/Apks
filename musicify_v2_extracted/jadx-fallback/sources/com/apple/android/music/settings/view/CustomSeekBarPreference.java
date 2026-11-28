package com.apple.android.music.settings.view;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class CustomSeekBarPreference extends androidx.preference.SeekBarPreference {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final android.content.Context f49227B0;

    public CustomSeekBarPreference(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1, r1)
            return
    }

    public CustomSeekBarPreference(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0, r0)
            return
    }

    public CustomSeekBarPreference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public CustomSeekBarPreference(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            r0.f49227B0 = r1
            r1 = 2131559626(0x7f0d04ca, float:1.8744601E38)
            r0.f32934g0 = r1
            return
    }

    @Override // androidx.preference.SeekBarPreference
    public final void H(int r5) {
            r4 = this;
            r0 = 1
            r4.I(r5, r0)
            java.lang.String r0 = java.lang.String.valueOf(r5)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.text.NumberFormat r1 = java.text.NumberFormat.getInstance(r1)
            long r2 = (long) r5
            java.lang.String r1 = r1.format(r2)
            android.content.Context r4 = r4.f49227B0
            android.content.res.Resources r4 = r4.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886137(0x7f120039, float:1.9406844E38)
            java.lang.String r4 = r4.getQuantityString(r3, r5, r2)
            r4.replace(r0, r1)
            return
    }

    @Override // androidx.preference.SeekBarPreference, androidx.preference.Preference
    public final void v(W4.h r1) {
            r0 = this;
            super.v(r1)
            r0 = 2131364261(0x7f0a09a5, float:1.8348354E38)
            android.view.View r0 = r1.s(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 2131364262(0x7f0a09a6, float:1.8348356E38)
            android.view.View r0 = r1.s(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            return
    }
}

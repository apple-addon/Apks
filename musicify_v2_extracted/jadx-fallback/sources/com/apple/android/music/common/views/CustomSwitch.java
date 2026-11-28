package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomSwitch extends androidx.appcompat.widget.SwitchCompat {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f42232y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public android.widget.CompoundButton.OnCheckedChangeListener f42233z0;

    public CustomSwitch(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.f42232y0 = r1
            return
    }

    public CustomSwitch(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f42232y0 = r1
            return
    }

    public CustomSwitch(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f42232y0 = r1
            com.apple.android.music.utils.i1.p(r0, r2)
            return
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final boolean performClick() {
            r2 = this;
            r0 = 1
            r2.f42232y0 = r0
            boolean r0 = super.performClick()
            r1 = 0
            r2.f42232y0 = r1
            return r0
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean r2) {
            r1 = this;
            boolean r0 = r1.f42232y0
            if (r0 == 0) goto La
            android.widget.CompoundButton$OnCheckedChangeListener r0 = r1.f42233z0
            super.setOnCheckedChangeListener(r0)
            goto Le
        La:
            r0 = 0
            super.setOnCheckedChangeListener(r0)
        Le:
            super.setChecked(r2)
            return
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(android.widget.CompoundButton.OnCheckedChangeListener r1) {
            r0 = this;
            r0.f42233z0 = r1
            super.setOnCheckedChangeListener(r1)
            return
    }
}

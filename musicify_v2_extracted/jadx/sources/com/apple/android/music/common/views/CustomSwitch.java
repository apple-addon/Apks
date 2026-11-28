package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.apple.android.music.utils.i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f42232y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f42233z0;

    public CustomSwitch(Context context) {
        super(context);
        this.f42232y0 = false;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final boolean performClick() {
        this.f42232y0 = true;
        boolean zPerformClick = super.performClick();
        this.f42232y0 = false;
        return zPerformClick;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f42232y0) {
            super.setOnCheckedChangeListener(this.f42233z0);
        } else {
            super.setOnCheckedChangeListener(null);
        }
        super.setChecked(z10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f42233z0 = onCheckedChangeListener;
        super.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public CustomSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42232y0 = false;
    }

    public CustomSwitch(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42232y0 = false;
        i1.p(this, attributeSet);
    }
}

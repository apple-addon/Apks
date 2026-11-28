package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.apple.android.music.utils.C15566i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: y0 */
    public boolean f43429y0;

    /* JADX INFO: renamed from: z0 */
    public CompoundButton.OnCheckedChangeListener f43430z0;

    public CustomSwitch(Context context) {
        super(context);
        this.f43429y0 = false;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final boolean performClick() {
        this.f43429y0 = true;
        boolean zPerformClick = super.performClick();
        this.f43429y0 = false;
        return zPerformClick;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f43429y0) {
            super.setOnCheckedChangeListener(this.f43430z0);
        } else {
            super.setOnCheckedChangeListener(null);
        }
        super.setChecked(z10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f43430z0 = onCheckedChangeListener;
        super.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public CustomSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43429y0 = false;
    }

    public CustomSwitch(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43429y0 = false;
        C15566i1.m19448p(this, attributeSet);
    }
}

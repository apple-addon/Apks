package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.apple.android.music.utils.C15566i1;
import p821q.C21708f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomCheckBox extends C21708f {

    /* JADX INFO: renamed from: e */
    public boolean f43426e;

    /* JADX INFO: renamed from: f */
    public CompoundButton.OnCheckedChangeListener f43427f;

    public CustomCheckBox(Context context) {
        super(context);
        this.f43426e = false;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final boolean performClick() {
        this.f43426e = true;
        boolean zPerformClick = super.performClick();
        this.f43426e = false;
        return zPerformClick;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f43426e) {
            super.setOnCheckedChangeListener(this.f43427f);
        } else {
            super.setOnCheckedChangeListener(null);
        }
        super.setChecked(z10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f43427f = onCheckedChangeListener;
        super.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public CustomCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43426e = false;
    }

    public CustomCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43426e = false;
        C15566i1.m19448p(this, attributeSet);
    }
}

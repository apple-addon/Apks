package com.apple.android.music.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.apple.android.music.utils.i1;
import p330q.C5727f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomCheckBox extends C5727f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f42230f;

    public CustomCheckBox(Context context) {
        super(context);
        this.f42229e = false;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public final boolean performClick() {
        this.f42229e = true;
        boolean zPerformClick = super.performClick();
        this.f42229e = false;
        return zPerformClick;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f42229e) {
            super.setOnCheckedChangeListener(this.f42230f);
        } else {
            super.setOnCheckedChangeListener(null);
        }
        super.setChecked(z10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f42230f = onCheckedChangeListener;
        super.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public CustomCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42229e = false;
    }

    public CustomCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42229e = false;
        i1.p(this, attributeSet);
    }
}

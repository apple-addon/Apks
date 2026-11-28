package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import p207Jf.C2916a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: b */
    public AnimatorSet f56824b;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: x */
    public void mo22588x(View view, View view2, boolean z10, boolean z11) {
        AnimatorSet animatorSet = this.f56824b;
        boolean z12 = animatorSet != null;
        if (z12) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo22589y = mo22589y(view, view2, z10, z12);
        this.f56824b = animatorSetMo22589y;
        animatorSetMo22589y.addListener(new C2916a(this));
        this.f56824b.start();
        if (z11) {
            return;
        }
        this.f56824b.end();
    }

    /* JADX INFO: renamed from: y */
    public abstract AnimatorSet mo22589y(View view, View view2, boolean z10, boolean z11);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

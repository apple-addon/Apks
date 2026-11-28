package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public abstract class ExpandableTransformationBehavior extends com.google.android.material.transformation.ExpandableBehavior {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.animation.AnimatorSet f55351b;

    public ExpandableTransformationBehavior() {
            r0 = this;
            r0.<init>()
            return
    }

    public ExpandableTransformationBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public void x(android.view.View r3, android.view.View r4, boolean r5, boolean r6) {
            r2 = this;
            android.animation.AnimatorSet r0 = r2.f55351b
            if (r0 == 0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto Lc
            r0.cancel()
        Lc:
            android.animation.AnimatorSet r3 = r2.y(r3, r4, r5, r1)
            r2.f55351b = r3
            Jf.a r4 = new Jf.a
            r4.<init>(r2)
            r3.addListener(r4)
            android.animation.AnimatorSet r3 = r2.f55351b
            r3.start()
            if (r6 != 0) goto L26
            android.animation.AnimatorSet r2 = r2.f55351b
            r2.end()
        L26:
            return
    }

    public abstract android.animation.AnimatorSet y(android.view.View r1, android.view.View r2, boolean r3, boolean r4);
}

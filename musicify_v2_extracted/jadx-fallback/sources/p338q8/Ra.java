package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ra extends androidx.databinding.ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.common.views.ExpandCollapseTextView f71017X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f71018Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.lang.String f71019Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f71020a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public java.lang.Boolean f71021b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.view.View.OnClickListener f71022c0;

    public Ra(androidx.databinding.f r2, android.view.View r3, com.apple.android.music.common.views.ExpandCollapseTextView r4, androidx.constraintlayout.widget.ConstraintLayout r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            r1.f71017X = r4
            r1.f71018Y = r5
            return
    }

    public abstract void o0(android.view.View.OnClickListener r1);

    public abstract void p0(boolean r1);

    public abstract void q0(java.lang.Boolean r1);

    public abstract void setText(java.lang.String r1);
}

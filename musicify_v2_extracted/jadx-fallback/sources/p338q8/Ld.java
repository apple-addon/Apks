package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Ld extends androidx.databinding.ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final android.widget.LinearLayout f70448X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.common.views.TintableImageView f70449Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.common.views.AutosizeTextView f70450Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f70451a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public com.apple.android.music.common.R0 f70452b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f70453c0;

    public Ld(androidx.databinding.f r2, android.view.View r3, android.widget.LinearLayout r4, com.apple.android.music.common.views.TintableImageView r5, com.apple.android.music.common.views.AutosizeTextView r6) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r3, r0)
            r1.f70448X = r4
            r1.f70449Y = r5
            r1.f70450Z = r6
            return
    }

    public abstract void o0(com.apple.android.music.model.CollectionItemView r1);

    public abstract void p0(com.apple.android.music.common.R0 r1);

    public abstract void setPosition(int r1);
}

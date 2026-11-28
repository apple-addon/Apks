package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class U7 extends androidx.databinding.ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final android.view.View f71243X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71244Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f71245Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.apple.android.music.common.R0 f71246a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f71247b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f71248c0;

    public U7(android.view.View r2, android.view.View r3, androidx.databinding.f r4, com.apple.android.music.common.CustomImageView r5) {
            r1 = this;
            r0 = 1
            r1.<init>(r4, r2, r0)
            r1.f71243X = r3
            r1.f71244Y = r5
            return
    }

    public abstract void o0(com.apple.android.music.model.CollectionItemView r1);

    public abstract void p0(com.apple.android.music.common.R0 r1);

    public abstract void q0(boolean r1);

    public abstract void setPosition(int r1);
}

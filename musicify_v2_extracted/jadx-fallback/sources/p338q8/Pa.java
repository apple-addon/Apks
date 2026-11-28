package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pa extends androidx.databinding.ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70836X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f70837Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.io.Serializable f70838Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public java.lang.Object f70839a0;

    public Pa(androidx.databinding.f r1, android.view.View r2, com.apple.android.music.common.views.CustomTextView r3, int r4) {
            r0 = this;
            switch(r4) {
                case 1: goto La;
                default: goto L3;
            }
        L3:
            r4 = 0
            r0.<init>(r1, r2, r4)
            r0.f70836X = r3
            return
        La:
            r4 = 1
            r0.<init>(r1, r2, r4)
            r0.f70836X = r3
            return
    }
}

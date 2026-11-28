package p338q8;

/* JADX INFO: renamed from: q8.d8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5858d8 extends androidx.databinding.ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final android.widget.ImageView f72147X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final android.widget.ImageView f72148Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72149Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72150a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.google.android.material.card.MaterialCardView f72151b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f72152c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.player.PlayerTransitionImageView f72153d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.view.TextureView f72154e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public com.apple.android.music.player.e1 f72155f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.model.PlaybackItem f72156g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f72157h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public java.lang.String f72158i0;

    public AbstractC5858d8(androidx.databinding.f r2, android.view.View r3, android.widget.ImageView r4, android.widget.ImageView r5, com.apple.android.music.common.views.CustomTextView r6, com.apple.android.music.common.views.CustomTextView r7, com.google.android.material.card.MaterialCardView r8, android.widget.LinearLayout r9, com.apple.android.music.player.PlayerTransitionImageView r10, android.view.TextureView r11) {
            r1 = this;
            r0 = 2
            r1.<init>(r2, r3, r0)
            r1.f72147X = r4
            r1.f72148Y = r5
            r1.f72149Z = r6
            r1.f72150a0 = r7
            r1.f72151b0 = r8
            r1.f72152c0 = r9
            r1.f72153d0 = r10
            r1.f72154e0 = r11
            return
    }

    public abstract void o0(com.apple.android.music.model.CollectionItemView r1);

    public abstract void p0(com.apple.android.music.model.PlaybackItem r1);

    public abstract void q0(com.apple.android.music.player.e1 r1);

    public abstract void setArtistId(java.lang.String r1);
}

package com.apple.android.music.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.CustomImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerTransitionImageView extends CustomImageView {

    /* JADX INFO: renamed from: f0 */
    public InterfaceC13620b f47367f0;

    /* JADX INFO: renamed from: g0 */
    public InterfaceC13619a f47368g0;

    /* JADX INFO: renamed from: h0 */
    public final MutableLiveData<Boolean> f47369h0;

    /* JADX INFO: renamed from: com.apple.android.music.player.PlayerTransitionImageView$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC13619a {
        void run();
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.PlayerTransitionImageView$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC13620b {
        /* JADX INFO: renamed from: f */
        void mo2618f(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.PlayerTransitionImageView$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C13621c extends CustomImageView.C11494c {
        public C13621c(PlayerTransitionImageView playerTransitionImageView) {
            super(playerTransitionImageView);
        }

        @Override // com.apple.android.music.common.CustomImageView.C11494c, bd.AbstractC9947f, bd.AbstractC9942a, bd.InterfaceC9950i
        /* JADX INFO: renamed from: i */
        public final void mo11001i(Drawable drawable) {
            super.mo11001i(drawable);
            InterfaceC13619a interfaceC13619a = PlayerTransitionImageView.this.f47368g0;
            if (interfaceC13619a != null) {
                interfaceC13619a.run();
            }
        }

        @Override // com.apple.android.music.common.CustomImageView.C11494c, bd.C9943b, bd.AbstractC9947f
        /* JADX INFO: renamed from: l */
        public final void mo14198j(Bitmap bitmap) {
            super.mo14198j(bitmap);
            InterfaceC13620b interfaceC13620b = PlayerTransitionImageView.this.f47367f0;
            if (interfaceC13620b != null) {
                interfaceC13620b.mo2618f(bitmap);
            }
        }
    }

    public PlayerTransitionImageView(Context context) {
        super(context);
        this.f47369h0 = new MutableLiveData<>();
    }

    @Override // com.apple.android.music.common.CustomImageView
    public CustomImageView.C11494c getImageViewTarget() {
        return new C13621c(this);
    }

    public void setOnLoadFailedAction(InterfaceC13619a interfaceC13619a) {
        this.f47368g0 = interfaceC13619a;
    }

    public void setOnResourceAction(InterfaceC13620b interfaceC13620b) {
        this.f47367f0 = interfaceC13620b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        this.f47369h0.setValue(Boolean.valueOf(i10 == 0));
    }

    public PlayerTransitionImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f47369h0 = new MutableLiveData<>();
    }

    public PlayerTransitionImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f47369h0 = new MutableLiveData<>();
    }
}

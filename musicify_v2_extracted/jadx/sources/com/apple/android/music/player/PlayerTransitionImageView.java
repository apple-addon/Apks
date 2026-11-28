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

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public b f46099f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public a f46100g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final MutableLiveData<Boolean> f46101h0;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void run();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void f(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends CustomImageView.c {
        public c(PlayerTransitionImageView playerTransitionImageView) {
            super(playerTransitionImageView);
        }

        @Override // com.apple.android.music.common.CustomImageView.c, p037bd.f, p037bd.a, p037bd.i
        public final void i(Drawable drawable) {
            super.i(drawable);
            a aVar = PlayerTransitionImageView.this.f46100g0;
            if (aVar != null) {
                aVar.run();
            }
        }

        @Override // com.apple.android.music.common.CustomImageView.c, p037bd.b, p037bd.f
        /* JADX INFO: renamed from: l */
        public final void j(Bitmap bitmap) {
            super.j(bitmap);
            b bVar = PlayerTransitionImageView.this.f46099f0;
            if (bVar != null) {
                bVar.f(bitmap);
            }
        }
    }

    public PlayerTransitionImageView(Context context) {
        super(context);
        this.f46101h0 = new MutableLiveData<>();
    }

    @Override // com.apple.android.music.common.CustomImageView
    public CustomImageView.c getImageViewTarget() {
        return new c(this);
    }

    public void setOnLoadFailedAction(a aVar) {
        this.f46100g0 = aVar;
    }

    public void setOnResourceAction(b bVar) {
        this.f46099f0 = bVar;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        this.f46101h0.setValue(Boolean.valueOf(i10 == 0));
    }

    public PlayerTransitionImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f46101h0 = new MutableLiveData<>();
    }

    public PlayerTransitionImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f46101h0 = new MutableLiveData<>();
    }
}

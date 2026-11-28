package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import p821q.C21715m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaRouteExpandCollapseButton extends C21715m {

    /* JADX INFO: renamed from: d */
    public final AnimationDrawable f32614d;

    /* JADX INFO: renamed from: e */
    public final AnimationDrawable f32615e;

    /* JADX INFO: renamed from: f */
    public final String f32616f;

    /* JADX INFO: renamed from: g */
    public final String f32617g;

    /* JADX INFO: renamed from: h */
    public boolean f32618h;

    /* JADX INFO: renamed from: j */
    public View.OnClickListener f32619j;

    /* JADX INFO: renamed from: androidx.mediarouter.app.MediaRouteExpandCollapseButton$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class ViewOnClickListenerC9244a implements View.OnClickListener {
        public ViewOnClickListenerC9244a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = MediaRouteExpandCollapseButton.this;
            boolean z10 = mediaRouteExpandCollapseButton.f32618h;
            mediaRouteExpandCollapseButton.f32618h = !z10;
            if (z10) {
                mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.f32615e);
                mediaRouteExpandCollapseButton.f32615e.start();
                mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f32616f);
            } else {
                mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.f32614d);
                mediaRouteExpandCollapseButton.f32614d.start();
                mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f32617g);
            }
            View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.f32619j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public MediaRouteExpandCollapseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AnimationDrawable animationDrawable = (AnimationDrawable) context.getDrawable(R.drawable.mr_group_expand);
        this.f32614d = animationDrawable;
        AnimationDrawable animationDrawable2 = (AnimationDrawable) context.getDrawable(R.drawable.mr_group_collapse);
        this.f32615e = animationDrawable2;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(C9264s.m13096b(context), PorterDuff.Mode.SRC_IN);
        animationDrawable.setColorFilter(porterDuffColorFilter);
        animationDrawable2.setColorFilter(porterDuffColorFilter);
        String string = context.getString(R.string.mr_controller_expand_group);
        this.f32616f = string;
        this.f32617g = context.getString(R.string.mr_controller_collapse_group);
        setImageDrawable(animationDrawable.getFrame(0));
        setContentDescription(string);
        super.setOnClickListener(new ViewOnClickListenerC9244a());
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f32619j = onClickListener;
    }
}

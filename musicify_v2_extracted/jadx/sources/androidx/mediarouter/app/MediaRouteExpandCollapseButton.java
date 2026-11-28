package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.R;
import p330q.C5734m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaRouteExpandCollapseButton extends C5734m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnimationDrawable f32130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnimationDrawable f32131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f32132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f32133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32134h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View.OnClickListener f32135j;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = MediaRouteExpandCollapseButton.this;
            boolean z10 = mediaRouteExpandCollapseButton.f32134h;
            mediaRouteExpandCollapseButton.f32134h = !z10;
            if (z10) {
                mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.f32131e);
                mediaRouteExpandCollapseButton.f32131e.start();
                mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f32132f);
            } else {
                mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.f32130d);
                mediaRouteExpandCollapseButton.f32130d.start();
                mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f32133g);
            }
            View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.f32135j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public MediaRouteExpandCollapseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        AnimationDrawable animationDrawable = (AnimationDrawable) context.getDrawable(R.drawable.mr_group_expand);
        this.f32130d = animationDrawable;
        AnimationDrawable animationDrawable2 = (AnimationDrawable) context.getDrawable(R.drawable.mr_group_collapse);
        this.f32131e = animationDrawable2;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(s.b(context), PorterDuff.Mode.SRC_IN);
        animationDrawable.setColorFilter(porterDuffColorFilter);
        animationDrawable2.setColorFilter(porterDuffColorFilter);
        String string = context.getString(R.string.mr_controller_expand_group);
        this.f32132f = string;
        this.f32133g = context.getString(R.string.mr_controller_collapse_group);
        setImageDrawable(animationDrawable.getFrame(0));
        setContentDescription(string);
        super.setOnClickListener(new a());
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f32135j = onClickListener;
    }
}

package p763m7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: m7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20583b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f66764a;

    public C20583b(View view) {
        this.f66764a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        C19981l.m26525g(animation, "animation");
        this.f66764a.setTag(R.id.background_color_animator_tag, null);
    }
}

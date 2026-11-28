package p451w5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends android.graphics.drawable.Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p451w5.c f80259a;

    public b(p451w5.c r1) {
            r0 = this;
            r0.f80259a = r1
            r0.<init>()
            return
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(android.graphics.drawable.Drawable r1) {
            r0 = this;
            w5.c r0 = r0.f80259a
            r0.a(r1)
            return
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(android.graphics.drawable.Drawable r1) {
            r0 = this;
            w5.c r0 = r0.f80259a
            r0.b(r1)
            return
    }
}

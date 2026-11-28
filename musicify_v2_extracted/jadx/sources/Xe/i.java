package Xe;

import G8.m;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26369a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f26371c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26372d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26373e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26370b = 150;

    public i(long j10) {
        this.f26369a = j10;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f26369a);
        animator.setDuration(this.f26370b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f26372d);
            valueAnimator.setRepeatMode(this.f26373e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f26371c;
        return timeInterpolator != null ? timeInterpolator : b.f26356b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f26369a == iVar.f26369a && this.f26370b == iVar.f26370b && this.f26372d == iVar.f26372d && this.f26373e == iVar.f26373e) {
            return b().getClass().equals(iVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f26369a;
        long j11 = this.f26370b;
        return ((((b().getClass().hashCode() + (((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) ((j11 >>> 32) ^ j11))) * 31)) * 31) + this.f26372d) * 31) + this.f26373e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(i.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f26369a);
        sb2.append(" duration: ");
        sb2.append(this.f26370b);
        sb2.append(" interpolator: ");
        sb2.append(b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f26372d);
        sb2.append(" repeatMode: ");
        return m.b(this.f26373e, "}\n", sb2);
    }
}

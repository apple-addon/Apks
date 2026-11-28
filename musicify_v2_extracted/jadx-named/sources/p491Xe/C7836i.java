package p491Xe;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import p138G8.C1592m;

/* JADX INFO: renamed from: Xe.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7836i {

    /* JADX INFO: renamed from: a */
    public long f26722a;

    /* JADX INFO: renamed from: c */
    public TimeInterpolator f26724c = null;

    /* JADX INFO: renamed from: d */
    public int f26725d = 0;

    /* JADX INFO: renamed from: e */
    public int f26726e = 1;

    /* JADX INFO: renamed from: b */
    public long f26723b = 150;

    public C7836i(long j10) {
        this.f26722a = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m10276a(Animator animator) {
        animator.setStartDelay(this.f26722a);
        animator.setDuration(this.f26723b);
        animator.setInterpolator(m10277b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f26725d);
            valueAnimator.setRepeatMode(this.f26726e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final TimeInterpolator m10277b() {
        TimeInterpolator timeInterpolator = this.f26724c;
        return timeInterpolator != null ? timeInterpolator : C7829b.f26709b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7836i)) {
            return false;
        }
        C7836i c7836i = (C7836i) obj;
        if (this.f26722a == c7836i.f26722a && this.f26723b == c7836i.f26723b && this.f26725d == c7836i.f26725d && this.f26726e == c7836i.f26726e) {
            return m10277b().getClass().equals(c7836i.m10277b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f26722a;
        long j11 = this.f26723b;
        return ((((m10277b().getClass().hashCode() + (((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) ((j11 >>> 32) ^ j11))) * 31)) * 31) + this.f26725d) * 31) + this.f26726e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(C7836i.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f26722a);
        sb2.append(" duration: ");
        sb2.append(this.f26723b);
        sb2.append(" interpolator: ");
        sb2.append(m10277b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f26725d);
        sb2.append(" repeatMode: ");
        return C1592m.m2677b(this.f26726e, "}\n", sb2);
    }
}

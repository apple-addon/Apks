package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends java.util.TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p082de.C4925d f56759a;

    public O(p082de.C4925d r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f56759a = r1
            r0.<init>()
            return
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
            r5 = this;
            de.d r5 = r5.f56759a
            java.util.ArrayDeque r0 = r5.f56786h
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            goto L46
        Lb:
            com.google.android.gms.common.api.internal.BasePendingResult r1 = r5.l
            if (r1 != 0) goto L46
            long r1 = r5.f56780b
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L46
            int[] r1 = p146ge.C4992a.e(r0)
            de.h r2 = r5.f56781c
            r2.getClass()
            java.lang.String r3 = "Must be called from the main thread."
            p283ne.C5538m.d(r3)
            boolean r3 = r2.B()
            if (r3 != 0) goto L30
            de.z r1 = p082de.C4929h.A()
            goto L39
        L30:
            de.q r3 = new de.q
            r3.<init>(r2, r1)
            p082de.C4929h.D(r3)
            r1 = r3
        L39:
            r5.l = r1
            de.Q r2 = new de.Q
            r2.<init>(r5)
            r1.h(r2)
            r0.clear()
        L46:
            return
    }
}

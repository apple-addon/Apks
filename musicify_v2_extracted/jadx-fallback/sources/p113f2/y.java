package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p113f2.q f57839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<p113f2.x> f57840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.HashSet<android.view.View> f57841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList<f2.x.a> f57842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList<f2.x.a> f57843e;

    public y(p113f2.q r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f57840b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f57843e = r0
            r1.f57839a = r2
            return
    }

    public static void a(p113f2.x r3) {
            g2.e r0 = androidx.constraintlayout.widget.ConstraintLayout.getSharedValues()
            int r3 = r3.f57826u
            Bi.e r1 = new Bi.e
            r2 = 8
            r1.<init>(r2)
            java.util.HashMap<java.lang.Integer, java.util.HashSet<java.lang.ref.WeakReference<java.lang.Object>>> r0 = r0.f58530a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r0.get(r2)
            java.util.HashSet r2 = (java.util.HashSet) r2
            if (r2 != 0) goto L27
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.put(r3, r2)
        L27:
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r1)
            r2.add(r3)
            return
    }
}

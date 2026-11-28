package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17284b;

    public /* synthetic */ G2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f17283a = r2
            r0.f17284b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f17283a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f17284b
            com.google.android.gms.internal.cast.U r2 = (com.google.android.gms.internal.cast.U) r2
            com.google.android.gms.internal.cast.a0 r0 = r2.f53005e
            N4.m r1 = r0.f53057b
            if (r1 != 0) goto L17
            android.content.Context r1 = r0.f53056a
            N4.m r1 = N4.m.d(r1)
            r0.f53057b = r1
        L17:
            N4.m r0 = r0.f53057b
            if (r0 == 0) goto L1e
            r0.j(r2)
        L1e:
            return
        L1f:
            java.lang.Object r2 = r2.f17284b
            Re.F2 r2 = (Re.F2) r2
            Re.D2 r0 = r2.f17254k
            r2.f17249e = r0
            return
    }
}

package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34337b;

    public /* synthetic */ P(int r1, java.util.ArrayList r2) {
            r0 = this;
            r1 = 2
            r0.f34336a = r1
            r0.<init>()
            r0.f34337b = r2
            return
    }

    public /* synthetic */ P(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f34336a = r2
            r0.f34337b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Object r0 = r1.f34337b
            int r1 = r1.f34336a
            switch(r1) {
                case 0: goto L37;
                case 1: goto L1b;
                default: goto L7;
            }
        L7:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r1 = 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            p439vc.k.c(r0, r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1b:
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            java.util.List r3 = (java.util.List) r3
            int r2 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            java.lang.String r2 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r3, r2)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.radio3.RadioScheduleFragment r0 = (com.apple.android.music.radio3.RadioScheduleFragment) r0
            r0.onLockupLongClicked(r1, r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L37:
            L0.w r2 = (L0.w) r2
            java.lang.Long r3 = (java.lang.Long) r3
            long r1 = r3.longValue()
            p0.Z r0 = (p311p0.Z) r0
            boolean r1 = p311p0.C5617a0.a(r0, r1)
            if (r1 == 0) goto L48
            goto L49
        L48:
            r3 = 0
        L49:
            return r3
    }
}

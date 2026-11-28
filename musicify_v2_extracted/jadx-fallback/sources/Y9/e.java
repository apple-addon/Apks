package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26819a;

    public /* synthetic */ e(int r1) {
            r0 = this;
            r0.f26819a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r7 = r7.f26819a
            switch(r7) {
                case 0: goto L42;
                case 1: goto L39;
                case 2: goto L32;
                case 3: goto L2f;
                default: goto L5;
            }
        L5:
            float r7 = p268mh.C5512i.f65561a
            long r1 = V0.C2558y.f23311i
            mh.z r3 = new mh.z
            r4 = 16
            int r7 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r7 == 0) goto L1e
            float r7 = V0.C2558y.d(r1)
            r0 = 1060320051(0x3f333333, float:0.7)
            float r7 = r7 * r0
            long r4 = V0.C2558y.b(r1, r7)
            goto L1f
        L1e:
            r4 = r1
        L1f:
            r3.<init>(r4)
            float r4 = p268mh.C5512i.f65561a
            mh.x r0 = new mh.x
            r6 = 16
            r5 = 1041865114(0x3e19999a, float:0.15)
            r0.<init>(r1, r3, r4, r5, r6)
            return r0
        L2f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L32:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            z0.C0 r7 = C4.f.h(r7)
            return r7
        L39:
            int r7 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            z0.C0 r7 = C4.f.h(r7)
            return r7
        L42:
            boolean r7 = A.b.g()
            if (r7 != 0) goto L56
            Qb.a r7 = Qb.a.f15781a
            r7.getClass()
            boolean r7 = Qb.a.h()
            if (r7 == 0) goto L54
            goto L56
        L54:
            r7 = 0
            goto L57
        L56:
            r7 = 1
        L57:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
    }
}

package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends p422ud.g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L4.h[] f76786d;

    public l(p422ud.D r1, L4.h r2, L4.h[] r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f76786d = r3
            return
    }

    public final p422ud.k o1(int r7) {
            r6 = this;
            ud.k r0 = new ud.k
            od.g r2 = r6.q1(r7)
            L4.h[] r1 = r6.f76786d
            if (r1 == 0) goto L13
            if (r7 < 0) goto L13
            int r3 = r1.length
            if (r7 >= r3) goto L13
            r1 = r1[r7]
        L11:
            r4 = r1
            goto L15
        L13:
            r1 = 0
            goto L11
        L15:
            ud.D r3 = r6.f76770b
            r1 = r6
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public abstract p303od.g q1(int r1);
}

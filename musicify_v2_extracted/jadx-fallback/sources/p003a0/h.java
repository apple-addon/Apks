package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p003a0.g f28635a = null;

    static {
            a0.e r0 = new a0.e
            r1 = 50
            float r1 = (float) r1
            r0.<init>(r1)
            a0.g r1 = new a0.g
            r1.<init>(r0, r0, r0, r0)
            p003a0.h.f28635a = r1
            return
    }

    public static final p003a0.g a(float r1) {
            a0.c r0 = new a0.c
            r0.<init>(r1)
            a0.g r1 = new a0.g
            r1.<init>(r0, r0, r0, r0)
            return r1
    }

    public static p003a0.g b(float r2, float r3, float r4, float r5, int r6) {
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r2 = (float) r1
        L6:
            r0 = r6 & 2
            if (r0 == 0) goto Lb
            float r3 = (float) r1
        Lb:
            r0 = r6 & 4
            if (r0 == 0) goto L10
            float r4 = (float) r1
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            float r5 = (float) r1
        L15:
            a0.g r6 = new a0.g
            a0.c r0 = new a0.c
            r0.<init>(r2)
            a0.c r2 = new a0.c
            r2.<init>(r3)
            a0.c r3 = new a0.c
            r3.<init>(r4)
            a0.c r4 = new a0.c
            r4.<init>(r5)
            r6.<init>(r0, r2, r3, r4)
            return r6
    }
}

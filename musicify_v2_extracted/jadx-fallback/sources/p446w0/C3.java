package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f78021a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p446w0.D3 f78022b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p446w0.D3 f78023c = null;

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.d r0 = new com.apple.android.music.collection.mediaapi.viewmodel.d
            r1 = 1
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            p446w0.C3.f78021a = r1
            w0.D3 r0 = new w0.D3
            long r1 = V0.C2558y.f23311i
            r3 = 1
            r4 = 2143289344(0x7fc00000, float:NaN)
            r0.<init>(r1, r4, r3)
            p446w0.C3.f78022b = r0
            w0.D3 r0 = new w0.D3
            r3 = 0
            r0.<init>(r1, r4, r3)
            p446w0.C3.f78023c = r0
            return
    }

    public static p446w0.D3 a(float r2, int r3, long r4, boolean r6) {
            r0 = r3 & 1
            if (r0 == 0) goto L5
            r6 = 1
        L5:
            r0 = r3 & 2
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto Lc
            r2 = r1
        Lc:
            r3 = r3 & 4
            if (r3 == 0) goto L12
            long r4 = V0.C2558y.f23311i
        L12:
            boolean r3 = O1.f.e(r2, r1)
            if (r3 == 0) goto L28
            long r0 = V0.C2558y.f23311i
            boolean r3 = V0.C2558y.c(r4, r0)
            if (r3 == 0) goto L28
            if (r6 == 0) goto L25
            w0.D3 r2 = p446w0.C3.f78022b
            return r2
        L25:
            w0.D3 r2 = p446w0.C3.f78023c
            return r2
        L28:
            w0.D3 r3 = new w0.D3
            r3.<init>(r4, r2, r6)
            return r3
    }
}

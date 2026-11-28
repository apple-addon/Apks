package p406th;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f76283d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f76284e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f76285f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f76286g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f76287h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p406th.a f76288i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p406th.a f76289j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f76291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f76292c;

    static {
            java.lang.String r0 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
            char[] r0 = r0.toCharArray()
            p406th.a.f76283d = r0
            java.lang.String r1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_"
            char[] r1 = r1.toCharArray()
            p406th.a.f76284e = r1
            r1 = 256(0x100, float:3.59E-43)
            int[] r2 = new int[r1]
            p406th.a.f76285f = r2
            int[] r1 = new int[r1]
            p406th.a.f76286g = r1
            int r3 = r2.length
            r4 = 1
            int r3 = r3 - r4
            p406th.a.f76287h = r3
            r3 = -1
            java.util.Arrays.fill(r2, r3)
            int r3 = r2.length
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r1, r5, r3)
            int r0 = r0.length
            r1 = r5
        L2a:
            if (r1 >= r0) goto L3f
            int[] r2 = p406th.a.f76285f
            char[] r3 = p406th.a.f76283d
            char r3 = r3[r1]
            r2[r3] = r1
            int[] r2 = p406th.a.f76286g
            char[] r3 = p406th.a.f76284e
            char r3 = r3[r1]
            r2[r3] = r1
            int r1 = r1 + 1
            goto L2a
        L3f:
            int[] r0 = p406th.a.f76285f
            r1 = 61
            r0[r1] = r5
            int[] r0 = p406th.a.f76286g
            r0[r1] = r5
            th.a r0 = new th.a
            r0.<init>(r5)
            p406th.a.f76288i = r0
            th.a r0 = new th.a
            r0.<init>(r4)
            p406th.a.f76289j = r0
            return
    }

    public a(boolean r2) {
            r1 = this;
            r1.<init>()
            r1.f76290a = r2
            if (r2 == 0) goto La
            char[] r0 = p406th.a.f76284e
            goto Lc
        La:
            char[] r0 = p406th.a.f76283d
        Lc:
            r1.f76291b = r0
            if (r2 == 0) goto L13
            int[] r2 = p406th.a.f76286g
            goto L15
        L13:
            int[] r2 = p406th.a.f76285f
        L15:
            r1.f76292c = r2
            return
    }

    public final int a(char r3) {
            r2 = this;
            int r0 = p406th.a.f76287h
            if (r3 <= r0) goto L6
            r0 = -1
            goto La
        L6:
            int[] r0 = r2.f76292c
            r0 = r0[r3]
        La:
            if (r0 >= 0) goto L36
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Illegal "
            r0.<init>(r1)
            boolean r2 = r2.f76290a
            if (r2 == 0) goto L1a
            java.lang.String r2 = "base64url"
            goto L1c
        L1a:
            java.lang.String r2 = "base64"
        L1c:
            r0.append(r2)
            java.lang.String r2 = " character: '"
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = "'"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            th.f r3 = new th.f
            r3.<init>(r2)
            throw r3
        L36:
            return r0
    }
}

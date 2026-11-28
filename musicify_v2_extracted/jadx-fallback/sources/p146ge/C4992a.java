package p146ge;

/* JADX INFO: renamed from: ge.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4992a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.regex.Pattern f58768a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Random f58769b = null;

    static {
            java.lang.String r0 = "urn:x-cast:[-A-Za-z0-9_]+(\\.[-A-Za-z0-9_]+)*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p146ge.C4992a.f58768a = r0
            java.util.Random r0 = new java.util.Random
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.<init>(r1)
            p146ge.C4992a.f58769b = r0
            return
    }

    public static org.json.JSONObject a(java.lang.String r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> La
            r1.<init>(r2)     // Catch: org.json.JSONException -> La
            return r1
        La:
            return r0
    }

    public static java.lang.String b(org.json.JSONObject r1, java.lang.String r2) {
            if (r1 == 0) goto Ld
            boolean r0 = r1.has(r2)
            if (r0 == 0) goto Ld
            java.lang.String r1 = r1.optString(r2)
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public static void c(java.lang.String r2) throws java.lang.IllegalArgumentException {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L37
            int r0 = r2.length()
            r1 = 128(0x80, float:1.8E-43)
            if (r0 > r1) goto L2f
            java.lang.String r0 = "urn:x-cast:"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L27
            int r2 = r2.length()
            r0 = 11
            if (r2 == r0) goto L1f
            return
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Namespace must begin with the prefix \"urn:x-cast:\" and have non-empty suffix"
            r2.<init>(r0)
            throw r2
        L27:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Namespace must begin with the prefix \"urn:x-cast:\""
            r2.<init>(r0)
            throw r2
        L2f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid namespace length"
            r2.<init>(r0)
            throw r2
        L37:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Namespace cannot be null or empty"
            r2.<init>(r0)
            throw r2
    }

    public static boolean d(java.lang.Object r2, java.lang.Object r3) {
            r0 = 1
            if (r2 != 0) goto L7
            if (r3 == 0) goto L6
            goto L7
        L6:
            return r0
        L7:
            r1 = 0
            if (r2 == 0) goto L13
            if (r3 == 0) goto L13
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L13
            return r0
        L13:
            return r1
    }

    public static int[] e(java.util.Collection r4) {
            int r0 = r4.size()
            int[] r0 = new int[r0]
            java.util.Iterator r4 = r4.iterator()
            r1 = 0
        Lb:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r4.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r3 = r1 + 1
            int r2 = r2.intValue()
            r0[r1] = r2
            r1 = r3
            goto Lb
        L21:
            return r0
    }

    public static java.util.ArrayList f(int[] r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r4.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L15
            r3 = r4[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto L7
        L15:
            return r0
    }
}

package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.z f67447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f67449c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static ok.i a(java.lang.String r8) throws java.io.IOException {
                java.lang.String r0 = "statusLine"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "HTTP/1."
                r1 = 0
                boolean r0 = Gj.w.E(r8, r0, r1)
                r2 = 4
                r3 = 32
                java.lang.String r4 = "Unexpected status line: "
                if (r0 == 0) goto L49
                int r0 = r8.length()
                r1 = 9
                if (r0 < r1) goto L3f
                r0 = 8
                char r0 = r8.charAt(r0)
                if (r0 != r3) goto L3f
                r0 = 7
                char r0 = r8.charAt(r0)
                int r0 = r0 + (-48)
                if (r0 == 0) goto L3c
                r5 = 1
                if (r0 != r5) goto L32
                jk.z r0 = jk.z.HTTP_1_1
                goto L54
            L32:
                java.net.ProtocolException r0 = new java.net.ProtocolException
                java.lang.String r8 = r4.concat(r8)
                r0.<init>(r8)
                throw r0
            L3c:
                jk.z r0 = jk.z.HTTP_1_0
                goto L54
            L3f:
                java.net.ProtocolException r0 = new java.net.ProtocolException
                java.lang.String r8 = r4.concat(r8)
                r0.<init>(r8)
                throw r0
            L49:
                java.lang.String r0 = "ICY "
                boolean r0 = Gj.w.E(r8, r0, r1)
                if (r0 == 0) goto La6
                jk.z r0 = jk.z.HTTP_1_0
                r1 = r2
            L54:
                int r5 = r8.length()
                int r6 = r1 + 3
                if (r5 < r6) goto L9c
                java.lang.String r5 = r8.substring(r1, r6)     // Catch: java.lang.NumberFormatException -> L92
                java.lang.String r7 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.NumberFormatException -> L92
                int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.NumberFormatException -> L92
                int r7 = r8.length()
                if (r7 <= r6) goto L8a
                char r6 = r8.charAt(r6)
                if (r6 != r3) goto L80
                int r1 = r1 + r2
                java.lang.String r8 = r8.substring(r1)
                java.lang.String r1 = "this as java.lang.String).substring(startIndex)"
                kotlin.jvm.internal.l.f(r8, r1)
                goto L8c
            L80:
                java.net.ProtocolException r0 = new java.net.ProtocolException
                java.lang.String r8 = r4.concat(r8)
                r0.<init>(r8)
                throw r0
            L8a:
                java.lang.String r8 = ""
            L8c:
                ok.i r1 = new ok.i
                r1.<init>(r0, r5, r8)
                return r1
            L92:
                java.net.ProtocolException r0 = new java.net.ProtocolException
                java.lang.String r8 = r4.concat(r8)
                r0.<init>(r8)
                throw r0
            L9c:
                java.net.ProtocolException r0 = new java.net.ProtocolException
                java.lang.String r8 = r4.concat(r8)
                r0.<init>(r8)
                throw r0
            La6:
                java.net.ProtocolException r0 = new java.net.ProtocolException
                java.lang.String r8 = r4.concat(r8)
                r0.<init>(r8)
                throw r0
        }
    }

    public i(jk.z r2, int r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "protocol"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f67447a = r2
            r1.f67448b = r3
            r1.f67449c = r4
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            jk.z r1 = r3.f67447a
            jk.z r2 = jk.z.HTTP_1_0
            if (r1 != r2) goto L11
            java.lang.String r1 = "HTTP/1.0"
            r0.append(r1)
            goto L16
        L11:
            java.lang.String r1 = "HTTP/1.1"
            r0.append(r1)
        L16:
            r1 = 32
            r0.append(r1)
            int r2 = r3.f67448b
            r0.append(r2)
            r0.append(r1)
            java.lang.String r3 = r3.f67449c
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }
}

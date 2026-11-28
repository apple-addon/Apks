package p255m4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f65084d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.nio.charset.CharsetDecoder f65085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.nio.charset.CharsetDecoder f65086c;

    static {
            java.lang.String r0 = "(.+?)='(.*?)';"
            r1 = 32
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            p255m4.a.f65084d = r0
            return
    }

    public a() {
            r1 = this;
            r0 = 19
            r1.<init>(r0)
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.nio.charset.CharsetDecoder r0 = r0.newDecoder()
            r1.f65085b = r0
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.ISO_8859_1
            java.nio.charset.CharsetDecoder r0 = r0.newDecoder()
            r1.f65086c = r0
            return
    }

    @Override // p082de.AbstractC4927f
    public final p509z3.z K0(p176i4.a r7, java.nio.ByteBuffer r8) {
            r6 = this;
            r7 = 0
            r0 = 1
            java.nio.charset.CharsetDecoder r1 = r6.f65086c
            java.nio.charset.CharsetDecoder r6 = r6.f65085b
            r2 = 0
            java.nio.CharBuffer r3 = r6.decode(r8)     // Catch: java.lang.Throwable -> L16 java.nio.charset.CharacterCodingException -> L1e
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L16 java.nio.charset.CharacterCodingException -> L1e
            r6.reset()
            r8.rewind()
            goto L43
        L16:
            r7 = move-exception
            r6.reset()
            r8.rewind()
            throw r7
        L1e:
            r6.reset()
            r8.rewind()
            java.nio.CharBuffer r6 = r1.decode(r8)     // Catch: java.lang.Throwable -> L34 java.nio.charset.CharacterCodingException -> L3c
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L34 java.nio.charset.CharacterCodingException -> L3c
            r1.reset()
            r8.rewind()
            r1 = r6
            goto L43
        L34:
            r6 = move-exception
            r1.reset()
            r8.rewind()
            throw r6
        L3c:
            r1.reset()
            r8.rewind()
            r1 = r2
        L43:
            int r6 = r8.limit()
            byte[] r6 = new byte[r6]
            r8.get(r6)
            if (r1 != 0) goto L5d
            z3.z r8 = new z3.z
            m4.c r1 = new m4.c
            r1.<init>(r6, r2, r2)
            z3.z$a[] r6 = new z3.z.a[r0]
            r6[r7] = r1
            r8.<init>(r6)
            return r8
        L5d:
            java.util.regex.Pattern r8 = p255m4.a.f65084d
            java.util.regex.Matcher r8 = r8.matcher(r1)
            r3 = r7
            r1 = r2
        L65:
            boolean r3 = r8.find(r3)
            if (r3 == 0) goto L96
            java.lang.String r3 = r8.group(r0)
            r4 = 2
            java.lang.String r4 = r8.group(r4)
            if (r3 == 0) goto L91
            java.lang.String r3 = Fi.i.l(r3)
            r3.getClass()
            java.lang.String r5 = "streamurl"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L90
            java.lang.String r5 = "streamtitle"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L8e
            goto L91
        L8e:
            r2 = r4
            goto L91
        L90:
            r1 = r4
        L91:
            int r3 = r8.end()
            goto L65
        L96:
            z3.z r8 = new z3.z
            m4.c r3 = new m4.c
            r3.<init>(r6, r2, r1)
            z3.z$a[] r6 = new z3.z.a[r0]
            r6[r7] = r3
            r8.<init>(r6)
            return r8
    }
}

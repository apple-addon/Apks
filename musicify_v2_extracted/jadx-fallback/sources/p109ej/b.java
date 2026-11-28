package p109ej;

import p109ej.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<MessageType extends p109ej.p> implements p109ej.r<MessageType> {
    static {
            int r0 = p109ej.f.f57370b
            return
    }

    public static void b(p109ej.p r2) throws p109ej.j {
            if (r2 == 0) goto L26
            boolean r0 = r2.isInitialized()
            if (r0 != 0) goto L26
            boolean r0 = r2 instanceof p109ej.a
            if (r0 == 0) goto L15
            r0 = r2
            ej.a r0 = (p109ej.a) r0
            ej.v r0 = new ej.v
            r0.<init>()
            goto L1a
        L15:
            ej.v r0 = new ej.v
            r0.<init>()
        L1a:
            ej.j r1 = new ej.j
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            r1.f57396a = r2
            throw r1
        L26:
            return
    }

    public final p109ej.p c(java.io.ByteArrayInputStream r6, p109ej.f r7) throws p109ej.j {
            r5 = this;
            int r0 = r6.read()     // Catch: java.io.IOException -> L66
            r1 = -1
            if (r0 != r1) goto L9
            r5 = 0
            goto L4e
        L9:
            r2 = r0 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto Le
            goto L3a
        Le:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            r2 = 7
        L11:
            r3 = 32
            if (r2 >= r3) goto L2c
            int r3 = r6.read()     // Catch: java.io.IOException -> L66
            if (r3 == r1) goto L27
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r4 = r4 << r2
            r0 = r0 | r4
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L24
            goto L3a
        L24:
            int r2 = r2 + 7
            goto L11
        L27:
            ej.j r5 = p109ej.j.a()     // Catch: java.io.IOException -> L66
            throw r5     // Catch: java.io.IOException -> L66
        L2c:
            r3 = 64
            if (r2 >= r3) goto L5e
            int r3 = r6.read()     // Catch: java.io.IOException -> L66
            if (r3 == r1) goto L59
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L56
        L3a:
            ej.a$a$a r1 = new ej.a$a$a
            r1.<init>(r6, r0)
            ej.d r6 = new ej.d
            r6.<init>(r1)
            java.lang.Object r5 = r5.a(r6, r7)
            ej.p r5 = (p109ej.p) r5
            r7 = 0
            r6.a(r7)     // Catch: p109ej.j -> L52
        L4e:
            b(r5)
            return r5
        L52:
            r6 = move-exception
            r6.f57396a = r5
            throw r6
        L56:
            int r2 = r2 + 7
            goto L2c
        L59:
            ej.j r5 = p109ej.j.a()     // Catch: java.io.IOException -> L66
            throw r5     // Catch: java.io.IOException -> L66
        L5e:
            ej.j r5 = new ej.j     // Catch: java.io.IOException -> L66
            java.lang.String r6 = "CodedInputStream encountered a malformed varint."
            r5.<init>(r6)     // Catch: java.io.IOException -> L66
            throw r5     // Catch: java.io.IOException -> L66
        L66:
            r5 = move-exception
            ej.j r6 = new ej.j
            java.lang.String r5 = r5.getMessage()
            r6.<init>(r5)
            throw r6
    }
}

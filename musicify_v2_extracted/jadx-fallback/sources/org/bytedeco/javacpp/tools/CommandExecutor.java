package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CommandExecutor {
    final org.bytedeco.javacpp.tools.Logger logger;

    public CommandExecutor(org.bytedeco.javacpp.tools.Logger r1) {
            r0 = this;
            r0.<init>()
            r0.logger = r1
            return
    }

    public int executeCommand(java.util.List<java.lang.String> r11, java.io.File r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            java.lang.String r0 = org.bytedeco.javacpp.Loader.getPlatform()
            java.lang.String r1 = "windows"
            boolean r0 = r0.startsWith(r1)
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r11.size()
            java.lang.String r4 = ""
            if (r2 >= r3) goto L32
            java.lang.Object r3 = r11.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L1d
            goto L1e
        L1d:
            r4 = r3
        L1e:
            java.lang.String r3 = r4.trim()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L2c
            if (r0 == 0) goto L2c
            java.lang.String r4 = "\"\""
        L2c:
            r11.set(r2, r4)
            int r2 = r2 + 1
            goto Lc
        L32:
            java.util.Iterator r2 = r11.iterator()
        L36:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L83
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r5 = " "
            int r6 = r3.indexOf(r5)
            if (r6 > 0) goto L53
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L51
            goto L53
        L51:
            r6 = r1
            goto L54
        L53:
            r6 = 1
        L54:
            java.lang.String r7 = "'"
            java.lang.String r8 = "\""
            if (r6 == 0) goto L6a
            java.lang.StringBuilder r4 = G3.f.c(r4)
            if (r0 == 0) goto L62
            r9 = r8
            goto L63
        L62:
            r9 = r7
        L63:
            r4.append(r9)
            java.lang.String r4 = r4.toString()
        L6a:
            java.lang.String r3 = A.c.d(r4, r3)
            if (r6 == 0) goto L7e
            java.lang.StringBuilder r3 = G3.f.c(r3)
            if (r0 == 0) goto L77
            r7 = r8
        L77:
            r3.append(r7)
            java.lang.String r3 = r3.toString()
        L7e:
            java.lang.String r4 = A.c.d(r3, r5)
            goto L36
        L83:
            org.bytedeco.javacpp.tools.Logger r10 = r10.logger
            r10.info(r4)
            java.lang.ProcessBuilder r10 = new java.lang.ProcessBuilder
            r10.<init>(r11)
            if (r12 == 0) goto L92
            r10.directory(r12)
        L92:
            if (r13 == 0) goto Lc4
            java.util.Set r11 = r13.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L9c:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lc4
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getKey()
            if (r13 == 0) goto L9c
            java.lang.Object r13 = r12.getValue()
            if (r13 == 0) goto L9c
            java.util.Map r13 = r10.environment()
            java.lang.Object r0 = r12.getKey()
            java.lang.Object r12 = r12.getValue()
            r13.put(r0, r12)
            goto L9c
        Lc4:
            java.lang.ProcessBuilder r10 = r10.inheritIO()
            java.lang.Process r10 = r10.start()
            int r10 = r10.waitFor()
            return r10
    }
}

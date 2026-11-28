package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.a.c f10930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<? extends Kc.k<Data, ResourceType, Transcode>> f10931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f10932c;

    public t(java.lang.Class r1, java.lang.Class r2, java.lang.Class r3, java.util.List r4, fd.a.c r5) {
            r0 = this;
            r0.<init>()
            r0.f10930a = r5
            r5 = r4
            java.util.List r5 = (java.util.List) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L42
            java.util.List r4 = (java.util.List) r4
            r0.f10931b = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed LoadPath{"
            r4.<init>(r5)
            java.lang.String r1 = r1.getSimpleName()
            r4.append(r1)
            java.lang.String r1 = "->"
            r4.append(r1)
            java.lang.String r2 = r2.getSimpleName()
            r4.append(r2)
            r4.append(r1)
            java.lang.String r1 = r3.getSimpleName()
            r4.append(r1)
            java.lang.String r1 = "}"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r0.f10932c = r1
            return
        L42:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Must not be empty."
            r0.<init>(r1)
            throw r0
    }

    public final Kc.v a(int r14, int r15, Ic.i r16, Kc.j.b r17, com.bumptech.glide.load.data.e r18) throws Kc.q {
            r13 = this;
            fd.a$c r1 = r13.f10930a
            java.lang.Object r0 = r1.a()
            r2 = r0
            java.util.List r2 = (java.util.List) r2
            java.util.List<? extends Kc.k<Data, ResourceType, Transcode>> r3 = r13.f10931b     // Catch: java.lang.Throwable -> L47
            int r4 = r3.size()     // Catch: java.lang.Throwable -> L47
            r0 = 0
            r5 = 0
            r6 = r5
            r5 = r0
        L13:
            if (r6 >= r4) goto L34
            java.lang.Object r0 = r3.get(r6)     // Catch: java.lang.Throwable -> L47
            r7 = r0
            Kc.k r7 = (Kc.k) r7     // Catch: java.lang.Throwable -> L47
            r8 = r14
            r9 = r15
            r10 = r16
            r11 = r17
            r12 = r18
            Kc.v r0 = r7.a(r8, r9, r10, r11, r12)     // Catch: Kc.q -> L2a java.lang.Throwable -> L47
            r5 = r0
            goto L2e
        L2a:
            r0 = move-exception
            r2.add(r0)     // Catch: java.lang.Throwable -> L47
        L2e:
            if (r5 == 0) goto L31
            goto L34
        L31:
            int r6 = r6 + 1
            goto L13
        L34:
            if (r5 == 0) goto L3a
            r1.b(r2)
            return r5
        L3a:
            Kc.q r14 = new Kc.q     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L47
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L47
            java.lang.String r13 = r13.f10932c     // Catch: java.lang.Throwable -> L47
            r14.<init>(r13, r0)     // Catch: java.lang.Throwable -> L47
            throw r14     // Catch: java.lang.Throwable -> L47
        L47:
            r0 = move-exception
            r13 = r0
            r1.b(r2)
            throw r13
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LoadPath{decodePaths="
            r0.<init>(r1)
            java.util.List<? extends Kc.k<Data, ResourceType, Transcode>> r2 = r2.f10931b
            java.lang.Object[] r2 = r2.toArray()
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<DataType> f10841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<? extends Ic.k<DataType, ResourceType>> f10842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Wc.c<ResourceType, Transcode> f10843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.a.c f10844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f10845e;

    public k(java.lang.Class r1, java.lang.Class r2, java.lang.Class r3, java.util.List r4, Wc.c r5, fd.a.c r6) {
            r0 = this;
            r0.<init>()
            r0.f10841a = r1
            r0.f10842b = r4
            r0.f10843c = r5
            r0.f10844d = r6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed DecodePath{"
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
            r0.f10845e = r1
            return
    }

    public final Kc.v a(int r17, int r18, Ic.i r19, Kc.j.b r20, com.bumptech.glide.load.data.e r21) throws Kc.q {
            r16 = this;
            r0 = r16
            r6 = r20
            fd.a$c r7 = r0.f10844d
            java.lang.Object r1 = r7.a()
            r5 = r1
            java.util.List r5 = (java.util.List) r5
            r2 = r17
            r3 = r18
            r4 = r19
            r1 = r21
            Kc.v r1 = r0.b(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L125
            r7.b(r5)
            Kc.j r2 = r6.f10834b
            r2.getClass()
            java.lang.Object r3 = r1.get()
            java.lang.Class r11 = r3.getClass()
            Ic.a r3 = Ic.a.RESOURCE_DISK_CACHE
            Ic.a r4 = r6.f10833a
            Kc.i<R> r5 = r2.f10811a
            r6 = 0
            if (r4 == r3) goto L43
            Ic.m r3 = r5.e(r11)
            com.bumptech.glide.e r7 = r2.f10825h
            int r8 = r2.f10828x
            int r9 = r2.f10829y
            Kc.v r7 = r3.a(r7, r1, r8, r9)
            r10 = r3
            r3 = r7
            goto L45
        L43:
            r3 = r1
            r10 = r6
        L45:
            boolean r7 = r1.equals(r3)
            if (r7 != 0) goto L4e
            r1.b()
        L4e:
            com.bumptech.glide.e r1 = r5.f10785c
            com.bumptech.glide.h r1 = r1.a()
            Zc.e r1 = r1.f52382d
            java.lang.Class r7 = r3.c()
            Ic.l r1 = r1.a(r7)
            if (r1 == 0) goto L87
            com.bumptech.glide.e r1 = r5.f10785c
            com.bumptech.glide.h r1 = r1.a()
            r1.getClass()
            java.lang.Class r6 = r3.c()
            Zc.e r1 = r1.f52382d
            Ic.l r6 = r1.a(r6)
            if (r6 == 0) goto L7d
            Ic.i r1 = r2.f10801L
            Ic.c r1 = r6.b(r1)
        L7b:
            r13 = r6
            goto L8a
        L7d:
            com.bumptech.glide.h$d r0 = new com.bumptech.glide.h$d
            java.lang.Class r1 = r3.c()
            r0.<init>(r1)
            throw r0
        L87:
            Ic.c r1 = Ic.c.NONE
            goto L7b
        L8a:
            Ic.f r6 = r2.f10809Y
            java.util.ArrayList r7 = r5.b()
            int r8 = r7.size()
            r14 = 0
            r9 = r14
        L96:
            r15 = 1
            if (r9 >= r8) goto Lac
            java.lang.Object r12 = r7.get(r9)
            Oc.r$a r12 = (Oc.r.a) r12
            Ic.f r12 = r12.f14973a
            boolean r12 = r12.equals(r6)
            if (r12 == 0) goto La9
            r6 = r15
            goto Lad
        La9:
            int r9 = r9 + 1
            goto L96
        Lac:
            r6 = r14
        Lad:
            r6 = r6 ^ r15
            Kc.l r7 = r2.f10800H
            boolean r4 = r7.d(r6, r4, r1)
            if (r4 == 0) goto L11c
            if (r13 == 0) goto L10e
            int[] r4 = Kc.j.a.f10832c
            int r6 = r1.ordinal()
            r4 = r4[r6]
            if (r4 == r15) goto Led
            r6 = 2
            if (r4 != r6) goto Ld9
            Kc.x r4 = new Kc.x
            com.bumptech.glide.e r1 = r5.f10785c
            Lc.g r5 = r1.f52367a
            Ic.f r6 = r2.f10809Y
            Ic.f r7 = r2.f10826j
            int r8 = r2.f10828x
            int r9 = r2.f10829y
            Ic.i r12 = r2.f10801L
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            goto Lf6
        Ld9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown strategy: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        Led:
            Kc.f r4 = new Kc.f
            Ic.f r1 = r2.f10809Y
            Ic.f r5 = r2.f10826j
            r4.<init>(r1, r5)
        Lf6:
            fd.a$c r1 = Kc.u.f10933e
            java.lang.Object r1 = r1.a()
            Kc.u r1 = (Kc.u) r1
            r1.f10937d = r14
            r1.f10936c = r15
            r1.f10935b = r3
            Kc.j$c<?> r2 = r2.f10821f
            r2.f10835a = r4
            r2.f10836b = r13
            r2.f10837c = r1
            r3 = r1
            goto L11c
        L10e:
            com.bumptech.glide.h$d r0 = new com.bumptech.glide.h$d
            java.lang.Object r1 = r3.get()
            java.lang.Class r1 = r1.getClass()
            r0.<init>(r1)
            throw r0
        L11c:
            Wc.c<ResourceType, Transcode> r0 = r0.f10843c
            r4 = r19
            Kc.v r0 = r0.b(r3, r4)
            return r0
        L125:
            r0 = move-exception
            r7.b(r5)
            throw r0
    }

    public final Kc.v<ResourceType> b(com.bumptech.glide.load.data.e<DataType> r9, int r10, int r11, Ic.i r12, java.util.List<java.lang.Throwable> r13) throws Kc.q {
            r8 = this;
            java.util.List<? extends Ic.k<DataType, ResourceType>> r0 = r8.f10842b
            int r1 = r0.size()
            r2 = 0
            r3 = 0
        L8:
            if (r3 >= r1) goto L39
            java.lang.Object r4 = r0.get(r3)
            Ic.k r4 = (Ic.k) r4
            java.lang.Object r5 = r9.a()     // Catch: java.lang.Throwable -> L23
            boolean r5 = r4.a(r5, r12)     // Catch: java.lang.Throwable -> L23
            if (r5 == 0) goto L33
            java.lang.Object r5 = r9.a()     // Catch: java.lang.Throwable -> L23
            Kc.v r2 = r4.b(r5, r10, r11, r12)     // Catch: java.lang.Throwable -> L23
            goto L33
        L23:
            r5 = move-exception
            java.lang.String r6 = "DecodePath"
            r7 = 2
            boolean r6 = android.util.Log.isLoggable(r6, r7)
            if (r6 == 0) goto L30
            java.util.Objects.toString(r4)
        L30:
            r13.add(r5)
        L33:
            if (r2 == 0) goto L36
            goto L39
        L36:
            int r3 = r3 + 1
            goto L8
        L39:
            if (r2 == 0) goto L3c
            return r2
        L3c:
            Kc.q r9 = new Kc.q
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r13)
            java.lang.String r8 = r8.f10845e
            r9.<init>(r8, r10)
            throw r9
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DecodePath{ dataClass="
            r0.<init>(r1)
            java.lang.Class<DataType> r1 = r2.f10841a
            r0.append(r1)
            java.lang.String r1 = ", decoders="
            r0.append(r1)
            java.util.List<? extends Ic.k<DataType, ResourceType>> r1 = r2.f10842b
            r0.append(r1)
            java.lang.String r1 = ", transcoder="
            r0.append(r1)
            Wc.c<ResourceType, Transcode> r2 = r2.f10843c
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Dh.g, p326pg.d, C3.C1004w.a, C3.InterfaceC0997o, Tf.e, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4121a;

    public /* synthetic */ h(int r1) {
            r0 = this;
            r0.f4121a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ h(J3.InterfaceC1328b.a r1, java.lang.String r2, long r3, long r5) {
            r0 = this;
            r1 = 3
            r0.f4121a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ h(J4.C1488y r1, java.lang.String r2, int r3, J4.A1.a r4) {
            r0 = this;
            r1 = 4
            r0.f4121a = r1
            r0.<init>()
            return
    }

    public static int b(int r0, int r1, long r2) {
            int r2 = java.lang.Long.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    @Override // p521zg.a.InterfaceC0924a
    public java.lang.Object a(android.util.JsonReader r6) {
            r5 = this;
            r5 = 1
            yg.w$a r0 = new yg.w$a
            r0.<init>()
            r6.beginObject()
        L9:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lf6
            java.lang.String r1 = r6.nextName()
            r1.getClass()
            r2 = -1
            int r3 = r1.hashCode()
            switch(r3) {
                case -1536268810: goto L40;
                case -1027290370: goto L35;
                case 1098747284: goto L2a;
                case 1124454216: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L4a
        L1f:
            java.lang.String r3 = "parameterValue"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L28
            goto L4a
        L28:
            r2 = 3
            goto L4a
        L2a:
            java.lang.String r3 = "rolloutVariant"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L33
            goto L4a
        L33:
            r2 = 2
            goto L4a
        L35:
            java.lang.String r3 = "templateVersion"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3e
            goto L4a
        L3e:
            r2 = r5
            goto L4a
        L40:
            java.lang.String r3 = "parameterKey"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            goto L4a
        L49:
            r2 = 0
        L4a:
            switch(r2) {
                case 0: goto Le4;
                case 1: goto Ld6;
                case 2: goto L62;
                case 3: goto L51;
                default: goto L4d;
            }
        L4d:
            r6.skipValue()
            goto L9
        L51:
            java.lang.String r1 = r6.nextString()
            if (r1 == 0) goto L5a
            r0.f85620c = r1
            goto L9
        L5a:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null parameterValue"
            r5.<init>(r6)
            throw r5
        L62:
            r6.beginObject()
            r1 = 0
            r2 = r1
        L67:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto La6
            java.lang.String r3 = r6.nextName()
            r3.getClass()
            java.lang.String r4 = "variantId"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L97
            java.lang.String r4 = "rolloutId"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L88
            r6.skipValue()
            goto L67
        L88:
            java.lang.String r1 = r6.nextString()
            if (r1 == 0) goto L8f
            goto L67
        L8f:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null rolloutId"
            r5.<init>(r6)
            throw r5
        L97:
            java.lang.String r2 = r6.nextString()
            if (r2 == 0) goto L9e
            goto L67
        L9e:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null variantId"
            r5.<init>(r6)
            throw r5
        La6:
            r6.endObject()
            if (r1 == 0) goto Lb7
            if (r2 != 0) goto Lae
            goto Lb7
        Lae:
            yg.x r3 = new yg.x
            r3.<init>(r1, r2)
            r0.f85618a = r3
            goto L9
        Lb7:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r1 != 0) goto Lc3
            java.lang.String r6 = " rolloutId"
            r5.append(r6)
        Lc3:
            if (r2 != 0) goto Lca
            java.lang.String r6 = " variantId"
            r5.append(r6)
        Lca:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r5 = A3.f.d(r0, r5)
            r6.<init>(r5)
            throw r6
        Ld6:
            long r1 = r6.nextLong()
            r0.f85621d = r1
            byte r1 = r0.f85622e
            r1 = r1 | r5
            byte r1 = (byte) r1
            r0.f85622e = r1
            goto L9
        Le4:
            java.lang.String r1 = r6.nextString()
            if (r1 == 0) goto Lee
            r0.f85619b = r1
            goto L9
        Lee:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null parameterKey"
            r5.<init>(r6)
            throw r5
        Lf6:
            r6.endObject()
            yg.w r5 = r0.a()
            return r5
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.x$a r1 = (J4.C1483x.a) r1
            r1.getClass()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f4121a
            switch(r2) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            w4.c r3 = (p450w4.c) r3
            long r2 = r3.f80211b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r2 = 0
        L14:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L19:
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            com.apple.android.mediaservices.utils.b r2 = new com.apple.android.mediaservices.utils.b
            r2.<init>(r3)
            return r2
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Ed.i r0 = com.google.firebase.datatransport.TransportRegistrar.b(r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}

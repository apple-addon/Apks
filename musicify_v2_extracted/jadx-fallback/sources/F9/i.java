package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Dh.g, p326pg.d, C3.C1004w.a, p412u2.f, p521zg.a.InterfaceC0924a {
    public static int d(int r0, int r1, java.util.List r2) {
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    public static Zf.o e(int r1) {
            J4.v4 r0 = new J4.v4
            r0.<init>(r1)
            Zf.o r1 = Zf.m.j1(r0)
            return r1
    }

    @Override // p521zg.a.InterfaceC0924a
    public java.lang.Object a(android.util.JsonReader r9) {
            r8 = this;
            r8 = 0
            r0 = 1
            r9.beginObject()
            r1 = 0
            r3 = r8
            r4 = r3
            r2 = r1
        L9:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L72
            java.lang.String r5 = r9.nextName()
            r5.getClass()
            r6 = -1
            int r7 = r5.hashCode()
            switch(r7) {
                case -1266514778: goto L35;
                case 3373707: goto L2a;
                case 2125650548: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L3f
        L1f:
            java.lang.String r7 = "importance"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L28
            goto L3f
        L28:
            r6 = 2
            goto L3f
        L2a:
            java.lang.String r7 = "name"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L33
            goto L3f
        L33:
            r6 = r0
            goto L3f
        L35:
            java.lang.String r7 = "frames"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L3e
            goto L3f
        L3e:
            r6 = r8
        L3f:
            switch(r6) {
                case 0: goto L5c;
                case 1: goto L4d;
                case 2: goto L46;
                default: goto L42;
            }
        L42:
            r9.skipValue()
            goto L9
        L46:
            int r4 = r9.nextInt()
            r3 = r3 | r0
            byte r3 = (byte) r3
            goto L9
        L4d:
            java.lang.String r1 = r9.nextString()
            if (r1 == 0) goto L54
            goto L9
        L54:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "Null name"
            r8.<init>(r9)
            throw r8
        L5c:
            F9.k r2 = new F9.k
            r5 = 10
            r2.<init>(r5)
            java.util.List r2 = p521zg.a.d(r9, r2)
            if (r2 == 0) goto L6a
            goto L9
        L6a:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "Null frames"
            r8.<init>(r9)
            throw r8
        L72:
            r9.endObject()
            if (r3 != r0) goto L82
            if (r1 == 0) goto L82
            if (r2 != 0) goto L7c
            goto L82
        L7c:
            yg.r r8 = new yg.r
            r8.<init>(r4, r1, r2)
            return r8
        L82:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            if (r1 != 0) goto L8e
            java.lang.String r9 = " name"
            r8.append(r9)
        L8e:
            r9 = r3 & 1
            if (r9 != 0) goto L97
            java.lang.String r9 = " importance"
            r8.append(r9)
        L97:
            if (r2 != 0) goto L9e
            java.lang.String r9 = " frames"
            r8.append(r9)
        L9e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r8 = A3.f.d(r0, r8)
            r9.<init>(r8)
            throw r9
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L15
            int r0 = r1.getItemCount()
            if (r0 <= 0) goto L15
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r0)
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
            r1.release()
            goto L16
        L15:
            r0 = 0
        L16:
            com.apple.android.mediaservices.utils.b r1 = new com.apple.android.mediaservices.utils.b
            r1.<init>(r0)
            return r1
    }

    @Override // p412u2.f
    public boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Ed.i r0 = com.google.firebase.datatransport.TransportRegistrar.a(r1)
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

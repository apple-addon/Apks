package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Dh.g, p326pg.d, C3.C1004w.a, C3.InterfaceC0997o, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4120a;

    public /* synthetic */ g(int r1) {
            r0 = this;
            r0.f4120a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ g(J3.InterfaceC1328b.a r1, androidx.media3.exoplayer.drm.v r2) {
            r0 = this;
            r1 = 3
            r0.f4120a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ g(J4.C1488y r1, java.lang.String r2, int r3, J4.A1.a r4) {
            r0 = this;
            r1 = 4
            r0.f4120a = r1
            r0.<init>()
            return
    }

    public static int b(float r0, int r1, int r2) {
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 + r1
            int r0 = r0 * r2
            return r0
    }

    public static android.os.Bundle d(java.lang.String r1, java.lang.String r2) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r0.putString(r1, r2)
            return r0
    }

    @Override // p521zg.a.InterfaceC0924a
    public java.lang.Object a(android.util.JsonReader r4) {
            r3 = this;
            r4.beginObject()
            r3 = 0
            r0 = r3
        L5:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L49
            java.lang.String r1 = r4.nextName()
            r1.getClass()
            java.lang.String r2 = "filename"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L3a
            java.lang.String r2 = "contents"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L26
            r4.skipValue()
            goto L5
        L26:
            java.lang.String r0 = r4.nextString()
            r1 = 2
            byte[] r0 = android.util.Base64.decode(r0, r1)
            if (r0 == 0) goto L32
            goto L5
        L32:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Null contents"
            r3.<init>(r4)
            throw r3
        L3a:
            java.lang.String r3 = r4.nextString()
            if (r3 == 0) goto L41
            goto L5
        L41:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Null filename"
            r3.<init>(r4)
            throw r3
        L49:
            r4.endObject()
            if (r3 == 0) goto L57
            if (r0 != 0) goto L51
            goto L57
        L51:
            yg.g r4 = new yg.g
            r4.<init>(r3, r0)
            return r4
        L57:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            if (r3 != 0) goto L63
            java.lang.String r3 = " filename"
            r4.append(r3)
        L63:
            if (r0 != 0) goto L6a
            java.lang.String r3 = " contents"
            r4.append(r3)
        L6a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r4 = A3.f.d(r0, r4)
            r3.<init>(r4)
            throw r3
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4120a
            switch(r0) {
                case 4: goto Lb;
                default: goto L5;
            }
        L5:
            J4.n4 r1 = (J4.n4) r1
            r1.l()
            return
        Lb:
            J4.x$a r1 = (J4.C1483x.a) r1
            r1.getClass()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r1)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            int r0 = r0.f4120a
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            Zg.I r0 = com.google.firebase.sessions.FirebaseSessionsRegistrar.b(r1)
            return r0
        La:
            Ed.i r0 = com.google.firebase.datatransport.TransportRegistrar.c(r1)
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

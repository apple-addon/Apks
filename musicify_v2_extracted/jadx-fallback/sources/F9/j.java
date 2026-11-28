package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Dh.g, C3.C1004w.a, Dh.e, Ed.g, p521zg.a.InterfaceC0924a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4122a;

    public /* synthetic */ j(int r1) {
            r0 = this;
            r0.f4122a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ j(J3.InterfaceC1328b.a r1, java.lang.String r2) {
            r0 = this;
            r1 = 2
            r0.f4122a = r1
            r0.<init>()
            return
    }

    public static int b(int r0, int r1, boolean r2) {
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * r1
            return r2
    }

    public static java.lang.String c(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // p521zg.a.InterfaceC0924a
    public java.lang.Object a(android.util.JsonReader r14) {
            r13 = this;
            r13 = 3
            r0 = 0
            r1 = 1
            r2 = 2
            r14.beginObject()
            r3 = 0
            r5 = 0
            r8 = r3
            r10 = r8
            r7 = r5
            r12 = r7
            r3 = r0
        Lf:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto L88
            java.lang.String r4 = r14.nextName()
            r4.getClass()
            r5 = -1
            int r6 = r4.hashCode()
            switch(r6) {
                case 3373707: goto L46;
                case 3530753: goto L3b;
                case 3601339: goto L30;
                case 1153765347: goto L25;
                default: goto L24;
            }
        L24:
            goto L50
        L25:
            java.lang.String r6 = "baseAddress"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L2e
            goto L50
        L2e:
            r5 = r13
            goto L50
        L30:
            java.lang.String r6 = "uuid"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L39
            goto L50
        L39:
            r5 = r2
            goto L50
        L3b:
            java.lang.String r6 = "size"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L44
            goto L50
        L44:
            r5 = r1
            goto L50
        L46:
            java.lang.String r6 = "name"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L4f
            goto L50
        L4f:
            r5 = r0
        L50:
            switch(r5) {
                case 0: goto L78;
                case 1: goto L70;
                case 2: goto L5f;
                case 3: goto L57;
                default: goto L53;
            }
        L53:
            r14.skipValue()
            goto Lf
        L57:
            long r4 = r14.nextLong()
            r3 = r3 | r1
            byte r3 = (byte) r3
            r8 = r4
            goto Lf
        L5f:
            java.lang.String r4 = r14.nextString()
            byte[] r4 = android.util.Base64.decode(r4, r2)
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r6 = p501yg.F.f85287a
            r5.<init>(r4, r6)
            r12 = r5
            goto Lf
        L70:
            long r4 = r14.nextLong()
            r3 = r3 | r2
            byte r3 = (byte) r3
            r10 = r4
            goto Lf
        L78:
            java.lang.String r4 = r14.nextString()
            if (r4 == 0) goto L80
            r7 = r4
            goto Lf
        L80:
            java.lang.NullPointerException r13 = new java.lang.NullPointerException
            java.lang.String r14 = "Null name"
            r13.<init>(r14)
            throw r13
        L88:
            r14.endObject()
            if (r3 != r13) goto L96
            if (r7 != 0) goto L90
            goto L96
        L90:
            yg.o r6 = new yg.o
            r6.<init>(r7, r8, r10, r12)
            return r6
        L96:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r14 = r3 & 1
            if (r14 != 0) goto La4
            java.lang.String r14 = " baseAddress"
            r13.append(r14)
        La4:
            r14 = r3 & 2
            if (r14 != 0) goto Lad
            java.lang.String r14 = " size"
            r13.append(r14)
        Lad:
            if (r7 != 0) goto Lb4
            java.lang.String r14 = " name"
            r13.append(r14)
        Lb4:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r13 = A3.f.d(r0, r13)
            r14.<init>(r13)
            throw r14
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.b(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4122a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            com.google.firebase.messaging.reporting.MessagingClientEventExtension r1 = (com.google.firebase.messaging.reporting.MessagingClientEventExtension) r1
            byte[] r0 = r1.toByteArray()
            return r0
        Lc:
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r1)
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

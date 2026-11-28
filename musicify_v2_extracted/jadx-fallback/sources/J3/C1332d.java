package J3;

/* JADX INFO: renamed from: J3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1332d implements C3.C1004w.b, J4.i4.f, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7963b;

    public /* synthetic */ C1332d(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f7962a = r1
            r0.f7963b = r2
            r0.<init>()
            return
    }

    @Override // C3.C1004w.b
    public void a(java.lang.Object r3, p509z3.C7054q r4) {
            r2 = this;
            J3.b r3 = (J3.InterfaceC1328b) r3
            J3.b$b r0 = new J3.b$b
            java.lang.Object r1 = r2.f7962a
            J3.K r1 = (J3.K) r1
            android.util.SparseArray<J3.b$a> r1 = r1.f7875e
            r0.<init>(r4, r1)
            java.lang.Object r2 = r2.f7963b
            androidx.media3.exoplayer.c r2 = (androidx.media3.exoplayer.c) r2
            r3.e(r2, r0)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r7) {
            r6 = this;
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
            com.apple.android.music.download.g r0 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            if (r7 == 0) goto L7c
            int r0 = r7.getItemCount()
            if (r0 <= 0) goto L7c
            int r0 = r7.getItemCount()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>(r0)
            r2 = 0
        L16:
            if (r2 >= r0) goto L33
            B6.f r3 = r7.a(r2)
            if (r3 == 0) goto L30
            B6.i r3 = (B6.i) r3
            long r4 = r3.f904a
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = r3.f905b
            r1.put(r4, r5)
            B6.i$a r3 = r3.f906c
            java.util.Objects.toString(r3)
        L30:
            int r2 = r2 + 1
            goto L16
        L33:
            r7.getItemCount()
            r1.size()
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L41:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L79
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r3 = r6.f7962a
            F.b r3 = (F.C1094b) r3
            boolean r2 = r3.contains(r2)
            if (r2 == 0) goto L41
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r0 = M6.d.b.ID_TYPE_PID
            java.lang.Object r1 = r1.getKey()
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            M6.d r3 = new M6.d
            r3.<init>(r7, r0, r1)
            com.apple.android.medialibrary.library.MediaLibrary$d r7 = com.apple.android.medialibrary.library.MediaLibrary.d.SourceNone
            java.lang.Object r6 = r6.f7963b
            com.apple.android.medialibrary.library.MediaLibrary r6 = (com.apple.android.medialibrary.library.MediaLibrary) r6
            zh.m r6 = r6.u(r3, r7)
            return r6
        L79:
            r7.release()
        L7c:
            com.apple.android.medialibrary.results.SVMediaError r6 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r7 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r6.<init>(r7)
            Mh.k r6 = p522zh.m.g(r6)
            return r6
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            J4.b2 r1 = (J4.C1377b2) r1
            java.lang.Object r3 = r0.f7962a
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r0.f7963b
            J4.A1$a r0 = (J4.A1.a) r0
            Zf.q r0 = r1.H(r2, r3, r0)
            return r0
    }
}

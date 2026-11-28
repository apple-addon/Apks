package p339q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f74157a;

    public l() {
            r1 = this;
            r1.<init>()
            java.lang.Class<q9.l> r0 = p339q9.l.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f74157a = r0
            return
    }

    public static p359r9.b f(com.apple.android.music.mediaapi.repository.MediaApiResponse r12) {
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L12
            r0.getStatus()
        L12:
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            if (r0 == 0) goto L23
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L23
            r0.getCode()
        L23:
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            if (r0 == 0) goto L34
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L34
            r0.getTitle()
        L34:
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L4b
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r0.getMeta()
            if (r0 == 0) goto L4b
            r0.getReason()
        L4b:
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            r2 = 0
            if (r0 == 0) goto L5f
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L5f
            java.lang.Integer r0 = r0.getStatus()
            goto L60
        L5f:
            r0 = r2
        L60:
            if (r0 != 0) goto L63
            goto L8b
        L63:
            int r3 = r0.intValue()
            r4 = 400(0x190, float:5.6E-43)
            if (r3 != r4) goto L8b
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getCode()
            goto L7f
        L7e:
            r0 = r2
        L7f:
            java.lang.String r3 = "40017"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto Ld8
            java.lang.String r0 = "CAN_JOIN_COLLABORATION_INVITE_EXPIRED"
        L89:
            r6 = r0
            goto Ldb
        L8b:
            if (r0 != 0) goto L8e
            goto Ld8
        L8e:
            int r0 = r0.intValue()
            r3 = 409(0x199, float:5.73E-43)
            if (r0 != r3) goto Ld8
            com.apple.android.music.mediaapi.models.Error[] r0 = r12.getErrors()
            if (r0 == 0) goto Laf
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.Error r0 = (com.apple.android.music.mediaapi.models.Error) r0
            if (r0 == 0) goto Laf
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r0.getMeta()
            if (r0 == 0) goto Laf
            java.lang.String r0 = r0.getReason()
            goto Lb0
        Laf:
            r0 = r2
        Lb0:
            if (r0 == 0) goto Lc4
            int r3 = r0.length()
            if (r3 != 0) goto Lb9
            goto Lc4
        Lb9:
            java.lang.String r3 = "max-collaborators-reached"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto Lc4
            java.lang.String r0 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
            goto L89
        Lc4:
            if (r0 == 0) goto Ld8
            int r3 = r0.length()
            if (r3 != 0) goto Lcd
            goto Ld8
        Lcd:
            java.lang.String r3 = "max-pending-collaborators-reached"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Ld8
            java.lang.String r0 = "COLLABORATION_MAX_PENDING_REQUEST"
            goto L89
        Ld8:
            java.lang.String r0 = "CAN_JOIN_COLLABORATION_ERROR"
            goto L89
        Ldb:
            r9.b r0 = new r9.b
            com.apple.android.music.mediaapi.models.Error r3 = new com.apple.android.music.mediaapi.models.Error
            com.apple.android.music.mediaapi.models.Error[] r4 = r12.getErrors()
            if (r4 == 0) goto Lf3
            java.lang.Object r4 = p042bi.n.W(r1, r4)
            com.apple.android.music.mediaapi.models.Error r4 = (com.apple.android.music.mediaapi.models.Error) r4
            if (r4 == 0) goto Lf3
            java.lang.Integer r4 = r4.getStatus()
            r5 = r4
            goto Lf4
        Lf3:
            r5 = r2
        Lf4:
            com.apple.android.music.mediaapi.models.Error[] r4 = r12.getErrors()
            if (r4 == 0) goto L108
            java.lang.Object r4 = p042bi.n.W(r1, r4)
            com.apple.android.music.mediaapi.models.Error r4 = (com.apple.android.music.mediaapi.models.Error) r4
            if (r4 == 0) goto L108
            java.lang.String r4 = r4.getTitle()
            r7 = r4
            goto L109
        L108:
            r7 = r2
        L109:
            com.apple.android.music.mediaapi.models.Error[] r12 = r12.getErrors()
            if (r12 == 0) goto L11d
            java.lang.Object r12 = p042bi.n.W(r1, r12)
            com.apple.android.music.mediaapi.models.Error r12 = (com.apple.android.music.mediaapi.models.Error) r12
            if (r12 == 0) goto L11d
            java.lang.String r12 = r12.getDetail()
            r8 = r12
            goto L11e
        L11d:
            r8 = r2
        L11e:
            r4 = 0
            r9 = 0
            r10 = 33
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = 6
            r0.<init>(r3, r2, r2, r12)
            return r0
    }

    public final java.lang.Object a(long r10, kotlin.Pair[] r12, p150gi.c r13) {
            r9 = this;
            java.lang.String r0 = " : approveCollaboration: MediaLibrary is null"
            boolean r1 = r13 instanceof p339q9.b
            if (r1 == 0) goto L15
            r1 = r13
            q9.b r1 = (p339q9.b) r1
            int r2 = r1.f74114d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f74114d = r2
            goto L1a
        L15:
            q9.b r1 = new q9.b
            r1.<init>(r9, r13)
        L1a:
            java.lang.Object r13 = r1.f74112b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f74114d
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            q9.l r9 = r1.f74111a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> Lf4
            goto L62
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            p020ai.r.b(r13)
            java.lang.String r13 = java.util.Arrays.toString(r12)
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r13, r3)
            int r13 = r12.length
            if (r13 == 0) goto L10e
            com.apple.android.medialibrary.library.MediaLibrary$e r13 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r5 = new M6.d
            r5.<init>(r13, r3, r10)
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> Lf4
            if (r10 == 0) goto Le4
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10     // Catch: java.lang.Exception -> Lf4
            zh.m r10 = r10.U(r5, r12)     // Catch: java.lang.Exception -> Lf4
            r1.f74111a = r9     // Catch: java.lang.Exception -> Lf4
            r1.f74114d = r4     // Catch: java.lang.Exception -> Lf4
            java.lang.Object r13 = com.apple.android.music.utils.P0.a(r10, r1)     // Catch: java.lang.Exception -> Lf4
            if (r13 != r2) goto L62
            return r2
        L62:
            java.lang.String r10 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r13, r10)     // Catch: java.lang.Exception -> Lf4
            x6.a r13 = (p472x6.a) r13     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError r10 = r13.f83000a     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lf4
            if (r11 == 0) goto Ldd
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r12 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> Lf4
            if (r11 != r12) goto L7a
            goto Ldd
        L7a:
            java.lang.String r9 = r9.f74157a     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r9 = r10.code()     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lf4
            r11.getClass()     // Catch: java.lang.Exception -> Lf4
            java.util.Objects.toString(r9)     // Catch: java.lang.Exception -> Lf4
            int r9 = r13.f83005f     // Catch: java.lang.Exception -> Lf4
            if (r9 != 0) goto Lb6
            r9.a r9 = new r9.a     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lf4
            int r11 = r11.a()     // Catch: java.lang.Exception -> Lf4
            com.apple.android.medialibrary.results.SVMediaError$a r10 = r10.code()     // Catch: java.lang.Exception -> Lf4
            java.lang.String r5 = r10.name()     // Catch: java.lang.Exception -> Lf4
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> Lf4
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> Lf4
            r2.<init>(r11)     // Catch: java.lang.Exception -> Lf4
            java.lang.String r3 = "APPROVE_COLLABORATION_ERROR"
            r4 = 0
            r6 = 0
            r7 = 41
            r8 = 0
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lf4
            r9.<init>(r0)     // Catch: java.lang.Exception -> Lf4
            return r9
        Lb6:
            if (r9 == r4) goto Lc2
            r10 = 2
            if (r9 == r10) goto Lbf
            java.lang.String r9 = "UNKNOWN_ERROR"
        Lbd:
            r3 = r9
            goto Lc5
        Lbf:
            java.lang.String r9 = "COLLABORATION_MAX_PENDING_REQUEST"
            goto Lbd
        Lc2:
            java.lang.String r9 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
            goto Lbd
        Lc5:
            r9.a r9 = new r9.a     // Catch: java.lang.Exception -> Lf4
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> Lf4
            r10 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Lf4
            java.lang.String r5 = ""
            r1 = 0
            r4 = 0
            r6 = 0
            r7 = 41
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lf4
            r9.<init>(r0)     // Catch: java.lang.Exception -> Lf4
            return r9
        Ldd:
            r9.a r9 = new r9.a     // Catch: java.lang.Exception -> Lf4
            r10 = 0
            r9.<init>(r10)     // Catch: java.lang.Exception -> Lf4
            return r9
        Le4:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Lf4
            java.lang.String r9 = r9.f74157a     // Catch: java.lang.Exception -> Lf4
            java.lang.String r9 = r9.concat(r0)     // Catch: java.lang.Exception -> Lf4
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Lf4
            r10.<init>(r9)     // Catch: java.lang.Exception -> Lf4
            throw r10     // Catch: java.lang.Exception -> Lf4
        Lf4:
            r0 = move-exception
            r9 = r0
            r9.a r10 = new r9.a
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r5 = r9.getMessage()
            r4 = 0
            r6 = 0
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MEDIA_LIBRARY_ERROR"
            r7 = 43
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.<init>(r0)
            return r10
        L10e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "No profile to approve or deny"
            r9.<init>(r10)
            throw r9
    }

    public final java.lang.Object b(java.lang.String r17, java.lang.String r18, p150gi.c r19) {
            r16 = this;
            r1 = r16
            r0 = r19
            boolean r2 = r0 instanceof p339q9.c
            if (r2 == 0) goto L17
            r2 = r0
            q9.c r2 = (p339q9.c) r2
            int r3 = r2.f74118d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f74118d = r3
            goto L1c
        L17:
            q9.c r2 = new q9.c
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.f74116b
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f74118d
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L39
            if (r4 != r5) goto L31
            q9.l r1 = r2.f74115a
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L2e
            goto L57
        L2e:
            r0 = move-exception
            goto Lcd
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            p020ai.r.b(r0)
            int r0 = r17.length()
            if (r0 == 0) goto Leb
            w9.a r0 = E.a.h()     // Catch: java.lang.Exception -> L2e
            r2.f74115a = r1     // Catch: java.lang.Exception -> L2e
            r2.f74118d = r5     // Catch: java.lang.Exception -> L2e
            w9.Q r0 = (p455w9.Q) r0     // Catch: java.lang.Exception -> L2e
            r4 = r17
            r7 = r18
            java.lang.Object r0 = r0.r0(r4, r7, r2)     // Catch: java.lang.Exception -> L2e
            if (r0 != r3) goto L57
            return r3
        L57:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto Lc7
            com.apple.android.music.mediaapi.models.Error[] r2 = r0.getErrors()     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L74
            com.apple.android.music.mediaapi.models.Error[] r2 = r0.getErrors()     // Catch: java.lang.Exception -> L2e
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> L2e
            int r2 = r2.length     // Catch: java.lang.Exception -> L2e
            if (r2 != 0) goto L6c
            goto L74
        L6c:
            r1.getClass()     // Catch: java.lang.Exception -> L2e
            r9.b r0 = f(r0)     // Catch: java.lang.Exception -> L2e
            return r0
        L74:
            java.lang.String r2 = r1.f74157a     // Catch: java.lang.Exception -> L2e
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r0.getData()     // Catch: java.lang.Exception -> L2e
            r3 = 0
            if (r2 == 0) goto L8c
            r2 = r2[r3]     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L8c
            java.lang.String r2 = r2.getJoinedStatus()     // Catch: java.lang.Exception -> L2e
            goto L8d
        L8c:
            r2 = r6
        L8d:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto La2
            r0 = r0[r3]     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto La2
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto La2
            java.lang.Boolean r0 = r0.getOpenInvitation()     // Catch: java.lang.Exception -> L2e
            goto La3
        La2:
            r0 = r6
        La3:
            x6.b[] r4 = p472x6.b.values()     // Catch: java.lang.Exception -> L2e
            int r7 = r4.length     // Catch: java.lang.Exception -> L2e
        La8:
            if (r3 >= r7) goto Lbf
            r8 = r4[r3]     // Catch: java.lang.Exception -> L2e
            java.lang.String r9 = r8.a()     // Catch: java.lang.Exception -> L2e
            boolean r9 = kotlin.jvm.internal.l.c(r9, r2)     // Catch: java.lang.Exception -> L2e
            if (r9 == 0) goto Lbc
            r9.b r2 = new r9.b     // Catch: java.lang.Exception -> L2e
            r2.<init>(r6, r0, r8, r5)     // Catch: java.lang.Exception -> L2e
            return r2
        Lbc:
            int r3 = r3 + 1
            goto La8
        Lbf:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch: java.lang.Exception -> L2e
            java.lang.String r2 = "Array contains no element matching the predicate."
            r0.<init>(r2)     // Catch: java.lang.Exception -> L2e
            throw r0     // Catch: java.lang.Exception -> L2e
        Lc7:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Exception -> L2e
            r0.<init>()     // Catch: java.lang.Exception -> L2e
            throw r0     // Catch: java.lang.Exception -> L2e
        Lcd:
            java.lang.String r1 = r1.f74157a
            r0.getMessage()
            r9.b r1 = new r9.b
            com.apple.android.music.mediaapi.models.Error r7 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r12 = r0.getMessage()
            r11 = 0
            r13 = 0
            r8 = 0
            r9 = 0
            java.lang.String r10 = "MEDIA_LIBRARY_ERROR"
            r14 = 43
            r15 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = 6
            r1.<init>(r7, r6, r6, r0)
            return r1
        Leb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "playlist global id is empty"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object c(long r10, boolean r12, p150gi.c r13) {
            r9 = this;
            java.lang.String r0 = " : changeCollaborationInviteType: MediaLibrary is null"
            boolean r1 = r13 instanceof p339q9.d
            if (r1 == 0) goto L15
            r1 = r13
            q9.d r1 = (p339q9.d) r1
            int r2 = r1.f74122d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f74122d = r2
            goto L1a
        L15:
            q9.d r1 = new q9.d
            r1.<init>(r9, r13)
        L1a:
            java.lang.Object r13 = r1.f74120b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f74122d
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            q9.l r9 = r1.f74119a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L2b
            goto L5a
        L2b:
            r0 = move-exception
            r10 = r0
            goto Lec
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            p020ai.r.b(r13)
            com.apple.android.medialibrary.library.MediaLibrary$e r13 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r5 = new M6.d
            r5.<init>(r13, r3, r10)
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L2b
            if (r10 == 0) goto Ldc
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10     // Catch: java.lang.Exception -> L2b
            zh.m r10 = r10.V(r5, r12)     // Catch: java.lang.Exception -> L2b
            r1.f74119a = r9     // Catch: java.lang.Exception -> L2b
            r1.f74122d = r4     // Catch: java.lang.Exception -> L2b
            java.lang.Object r13 = com.apple.android.music.utils.P0.a(r10, r1)     // Catch: java.lang.Exception -> L2b
            if (r13 != r2) goto L5a
            return r2
        L5a:
            java.lang.String r10 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r13, r10)     // Catch: java.lang.Exception -> L2b
            x6.a r13 = (p472x6.a) r13     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError r10 = r13.f83000a     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> L2b
            if (r11 == 0) goto Ld5
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r12 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> L2b
            if (r11 != r12) goto L72
            goto Ld5
        L72:
            java.lang.String r11 = r9.f74157a     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r10.code()     // Catch: java.lang.Exception -> L2b
            r12.getClass()     // Catch: java.lang.Exception -> L2b
            java.util.Objects.toString(r11)     // Catch: java.lang.Exception -> L2b
            int r11 = r13.f83005f     // Catch: java.lang.Exception -> L2b
            if (r11 != 0) goto Lae
            r9.e r11 = new r9.e     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r10.code()     // Catch: java.lang.Exception -> L2b
            int r12 = r12.a()     // Catch: java.lang.Exception -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r10 = r10.code()     // Catch: java.lang.Exception -> L2b
            java.lang.String r5 = r10.name()     // Catch: java.lang.Exception -> L2b
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> L2b
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> L2b
            r2.<init>(r12)     // Catch: java.lang.Exception -> L2b
            java.lang.String r3 = "CHANGE_INVITE_COLLABORATION_ERROR"
            r4 = 0
            r6 = 0
            r7 = 41
            r8 = 0
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L2b
            r11.<init>(r0)     // Catch: java.lang.Exception -> L2b
            return r11
        Lae:
            if (r11 == r4) goto Lba
            r10 = 2
            if (r11 == r10) goto Lb7
            java.lang.String r10 = "UNKNOWN_ERROR"
        Lb5:
            r3 = r10
            goto Lbd
        Lb7:
            java.lang.String r10 = "COLLABORATION_MAX_PENDING_REQUEST"
            goto Lb5
        Lba:
            java.lang.String r10 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
            goto Lb5
        Lbd:
            r9.e r10 = new r9.e     // Catch: java.lang.Exception -> L2b
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> L2b
            r11 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> L2b
            java.lang.String r5 = ""
            r1 = 0
            r4 = 0
            r6 = 0
            r7 = 41
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L2b
            r10.<init>(r0)     // Catch: java.lang.Exception -> L2b
            return r10
        Ld5:
            r9.e r10 = new r9.e     // Catch: java.lang.Exception -> L2b
            r11 = 0
            r10.<init>(r11)     // Catch: java.lang.Exception -> L2b
            return r10
        Ldc:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L2b
            java.lang.String r11 = r9.f74157a     // Catch: java.lang.Exception -> L2b
            java.lang.String r11 = r11.concat(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Exception -> L2b
            r10.<init>(r11)     // Catch: java.lang.Exception -> L2b
            throw r10     // Catch: java.lang.Exception -> L2b
        Lec:
            java.lang.String r9 = r9.f74157a
            r10.getMessage()
            r9.e r9 = new r9.e
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r5 = r10.getMessage()
            r4 = 0
            r6 = 0
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MEDIA_LIBRARY_ERROR"
            r7 = 43
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.<init>(r0)
            return r9
    }

    public final java.lang.Object d(long r29, p150gi.c r31) {
            r28 = this;
            r0 = r28
            r1 = r29
            r3 = r31
            r4 = 1
            boolean r5 = r3 instanceof p339q9.e
            if (r5 == 0) goto L1a
            r5 = r3
            q9.e r5 = (p339q9.e) r5
            int r6 = r5.f74132k
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1a
            int r6 = r6 - r7
            r5.f74132k = r6
            goto L1f
        L1a:
            q9.e r5 = new q9.e
            r5.<init>(r0, r3)
        L1f:
            java.lang.Object r3 = r5.f74130h
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r7 = r5.f74132k
            r8 = 5
            r9 = 4
            r11 = 3
            r12 = 2
            r13 = 0
            if (r7 == 0) goto Lb3
            if (r7 == r4) goto La1
            if (r7 == r12) goto L83
            if (r7 == r11) goto L6a
            if (r7 == r9) goto L4b
            if (r7 != r8) goto L43
            long r0 = r5.f74129g
            java.lang.Object r2 = r5.f74124b
            I9.d r2 = (I9.d) r2
            q9.l r4 = r5.f74123a
            p020ai.r.b(r3)
            goto L2b5
        L43:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4b:
            long r0 = r5.f74128f
            I9.d r2 = r5.f74127e
            java.lang.Object r7 = r5.f74126d
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r7
            java.lang.Object r9 = r5.f74125c
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            java.lang.Object r12 = r5.f74124b
            com.apple.android.medialibrary.library.MediaLibrary r12 = (com.apple.android.medialibrary.library.MediaLibrary) r12
            q9.l r14 = r5.f74123a
            p020ai.r.b(r3)
            r21 = r9
            r26 = r12
            r31 = 0
        L66:
            r22 = r0
            goto L1f4
        L6a:
            long r0 = r5.f74128f
            I9.d r2 = r5.f74127e
            java.lang.Object r7 = r5.f74126d
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r7
            java.lang.Object r12 = r5.f74125c
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            java.lang.Object r14 = r5.f74124b
            com.apple.android.medialibrary.library.MediaLibrary r14 = (com.apple.android.medialibrary.library.MediaLibrary) r14
            q9.l r15 = r5.f74123a
            p020ai.r.b(r3)
            r31 = 0
            goto L1c4
        L83:
            long r0 = r5.f74128f
            java.lang.Object r2 = r5.f74126d
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            java.lang.Object r7 = r5.f74125c
            Nj.G r7 = (Nj.G) r7
            java.lang.Object r14 = r5.f74124b
            com.apple.android.medialibrary.library.MediaLibrary r14 = (com.apple.android.medialibrary.library.MediaLibrary) r14
            q9.l r15 = r5.f74123a
            p020ai.r.b(r3)
            r31 = r14
            r14 = r2
            r2 = r15
            r15 = r7
            r7 = r31
            r31 = 0
            goto L10f
        La1:
            long r0 = r5.f74128f
            java.lang.Object r2 = r5.f74125c
            Nj.G r2 = (Nj.G) r2
            java.lang.Object r7 = r5.f74124b
            com.apple.android.medialibrary.library.MediaLibrary r7 = (com.apple.android.medialibrary.library.MediaLibrary) r7
            q9.l r14 = r5.f74123a
            p020ai.r.b(r3)
            r31 = 0
            goto L10a
        Lb3:
            p020ai.r.b(r3)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 == 0) goto L2c0
            Xj.c r3 = Nj.Y.f13596a
            Uj.d r3 = Nj.H.a(r3)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r14 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r14 = r14.getInstance()
            com.apple.android.music.mediaapi.models.Playlist r15 = new com.apple.android.music.mediaapi.models.Playlist
            r31 = 0
            java.lang.String r10 = java.lang.String.valueOf(r1)
            r15.<init>(r10)
            r15.setPersistentId(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r10.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = r10.forEntity(r15)
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r12)
            java.util.Set r15 = G.b.m(r15)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = r10.withSources(r15)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r10 = r10.build()
            androidx.lifecycle.H r10 = r14.queryEntity(r10)
            r5.f74123a = r0
            r5.f74124b = r7
            r5.f74125c = r3
            r5.f74128f = r1
            r5.f74132k = r4
            java.lang.Object r10 = com.apple.android.music.common.views.G.g(r10, r13, r5)
            if (r10 != r6) goto L106
            goto L2b3
        L106:
            r14 = r0
            r0 = r1
            r2 = r3
            r3 = r10
        L10a:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            r15 = r2
            r2 = r14
            r14 = r3
        L10f:
            if (r14 == 0) goto L139
            boolean r3 = r14.hasAdditionalPages()
            if (r3 != r4) goto L139
            r5.f74123a = r2
            r5.f74124b = r7
            r5.f74125c = r15
            r5.f74126d = r14
            r5.f74128f = r0
            r5.f74132k = r12
            r18 = 2
            r19 = 0
            r16 = 0
            r17 = r5
            java.lang.Object r3 = com.apple.android.music.mediaapi.repository.MediaApiResponse.loadNextPage$default(r14, r15, r16, r17, r18, r19)
            r5 = r14
            r10 = r17
            if (r3 != r6) goto L136
            goto L2b3
        L136:
            r14 = r5
            r5 = r10
            goto L10f
        L139:
            r10 = r5
            r5 = r14
            if (r5 == 0) goto L146
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r5.getData()
            if (r3 == 0) goto L146
            r3 = r3[r31]
            goto L147
        L146:
            r3 = r13
        L147:
            java.lang.String r12 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.LibraryPlaylist"
            kotlin.jvm.internal.l.e(r3, r12)
            com.apple.android.music.mediaapi.models.LibraryPlaylist r3 = (com.apple.android.music.mediaapi.models.LibraryPlaylist) r3
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r3.getPlaylistItems()
            java.lang.String r3 = r3.getTitle()
            I9.d r14 = new I9.d
            r16 = r15
            J9.a$b r15 = J9.a.b.NEW
            r20 = 0
            r21 = 0
            r17 = 0
            r18 = 0
            r23 = 60
            r22 = r7
            r14.<init>(r15, r16, r17, r18, r20, r21, r22, r23)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r3)
            java.lang.String r3 = " Copy"
            r15.append(r3)
            java.lang.String r3 = r15.toString()
            r14.F(r3)
            r14.A(r5)
            int r3 = r12.length
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r15 = r14.f7400e
            q9.a r8 = new q9.a
            r8.<init>(r2, r14, r3)
            r10.f74123a = r2
            r10.f74124b = r7
            r10.f74125c = r5
            r10.f74126d = r12
            r10.f74127e = r14
            r10.f74128f = r0
            r10.f74132k = r11
            Nj.l r3 = new Nj.l
            kotlin.coroutines.Continuation r13 = com.apple.android.music.library3.W.c(r10)
            r3.<init>(r4, r13)
            r3.s()
            com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1 r13 = new com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1
            r13.<init>(r8, r15, r3)
            r15.observeForever(r13)
            com.apple.android.music.common.views.C r8 = new com.apple.android.music.common.views.C
            r8.<init>(r15, r13)
            r3.u(r8)
            java.lang.Object r3 = r3.r()
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r6) goto L1be
            goto L2b3
        L1be:
            r15 = r2
            r2 = r14
            r14 = r7
            r7 = r12
            r12 = r5
            r5 = r10
        L1c4:
            java.lang.String r3 = r15.f74157a
            K9.j r3 = r2.f7404i
            K9.i r3 = r3.b()
            r3.a()
            I9.y r3 = r2.f7403h
            r3.g()
            r2.a()
            r5.f74123a = r15
            r5.f74124b = r14
            r5.f74125c = r12
            r5.f74126d = r7
            r5.f74127e = r2
            r5.f74128f = r0
            r5.f74132k = r9
            java.lang.Object r3 = r2.x(r5)
            if (r3 != r6) goto L1ed
            goto L2b3
        L1ed:
            r21 = r12
            r26 = r14
            r14 = r15
            goto L66
        L1f4:
            r2.release()
            long r0 = r2.playlistPersistentID()
            java.lang.String r2 = r14.f74157a
            Xj.c r2 = Nj.Y.f13596a
            Uj.d r20 = Nj.H.a(r2)
            I9.d r18 = new I9.d
            J9.a$b r19 = J9.a.b.EXISTING
            r24 = 0
            r25 = 0
            r27 = 32
            r18.<init>(r19, r20, r21, r22, r24, r25, r26, r27)
            r2 = r18
            r8 = r22
            I9.y r3 = r2.f7403h
            kotlin.jvm.internal.D r10 = new kotlin.jvm.internal.D
            r10.<init>()
            int r12 = r7.length
            r13 = r31
            r15 = r13
        L21f:
            if (r13 >= r12) goto L28c
            r18 = r7[r13]
            int r19 = r15 + 1
            r20 = r4
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r18.getLibraryAttributes()
            boolean r11 = r4 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r11 == 0) goto L232
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r4
            goto L233
        L232:
            r4 = 0
        L233:
            if (r4 == 0) goto L23a
            java.lang.Integer r4 = r4.getEndPointType()
            goto L23b
        L23a:
            r4 = 0
        L23b:
            if (r4 != 0) goto L23e
            goto L272
        L23e:
            int r4 = r4.intValue()
            r11 = 3
            if (r4 != r11) goto L272
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r18.getLibraryAttributes()
            boolean r11 = r4 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r11 == 0) goto L250
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r4
            goto L251
        L250:
            r4 = 0
        L251:
            if (r4 == 0) goto L284
            long r21 = r4.getAssetAdamId()
            r23 = 0
            int r4 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r4 != 0) goto L284
            java.lang.String r4 = r18.getId()
            if (r4 == 0) goto L284
            java.lang.Long r4 = Gj.v.r(r4)
            if (r4 != 0) goto L26a
            goto L284
        L26a:
            long r21 = r4.longValue()
            int r4 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r4 != 0) goto L284
        L272:
            int r4 = r10.f62967a
            int r15 = r15 - r4
            r2.removeItemAtIdx(r15)
            r18.getTitle()
            r3.g()
            int r4 = r10.f62967a
            int r4 = r4 + 1
            r10.f62967a = r4
        L284:
            int r13 = r13 + 1
            r15 = r19
            r4 = r20
            r11 = 3
            goto L21f
        L28c:
            K9.j r4 = r2.f7404i
            K9.i r4 = r4.b()
            r4.a()
            r3.g()
            r2.a()
            r5.f74123a = r14
            r5.f74124b = r2
            r3 = 0
            r5.f74125c = r3
            r5.f74126d = r3
            r5.f74127e = r3
            r5.f74128f = r8
            r5.f74129g = r0
            r3 = 5
            r5.f74132k = r3
            java.lang.Object r3 = r2.x(r5)
            if (r3 != r6) goto L2b4
        L2b3:
            return r6
        L2b4:
            r4 = r14
        L2b5:
            r2.release()
            java.lang.String r2 = r4.f74157a
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            return r2
        L2c0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.f74157a
            java.lang.String r2 = " : convertToCatalogPlaylist: MediaLibrary is null"
            java.lang.String r0 = r0.concat(r2)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final java.lang.Object e(long r19, p150gi.c r21) {
            r18 = this;
            r0 = r18
            r1 = r21
            java.lang.String r2 = " : endCollaboration: MediaLibrary is null"
            boolean r3 = r1 instanceof p339q9.f
            if (r3 == 0) goto L19
            r3 = r1
            q9.f r3 = (p339q9.f) r3
            int r4 = r3.f74136d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f74136d = r4
            goto L1e
        L19:
            q9.f r3 = new q9.f
            r3.<init>(r0, r1)
        L1e:
            java.lang.Object r1 = r3.f74134b
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f74136d
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L3c
            if (r5 != r7) goto L34
            q9.l r0 = r3.f74133a
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L31
            goto L61
        L31:
            r0 = move-exception
            goto Lcf
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            p020ai.r.b(r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            M6.d r9 = new M6.d
            r10 = r19
            r9.<init>(r1, r5, r10)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L31
            if (r1 == 0) goto Lbf
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1     // Catch: java.lang.Exception -> L31
            zh.m r1 = r1.b0(r9)     // Catch: java.lang.Exception -> L31
            r3.f74133a = r0     // Catch: java.lang.Exception -> L31
            r3.f74136d = r7     // Catch: java.lang.Exception -> L31
            java.lang.Object r1 = com.apple.android.music.utils.P0.a(r1, r3)     // Catch: java.lang.Exception -> L31
            if (r1 != r4) goto L61
            return r4
        L61:
            java.lang.String r2 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Exception -> L31
            x6.a r1 = (p472x6.a) r1     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError r2 = r1.f83000a     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            if (r3 == 0) goto Lb2
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> L31
            if (r3 != r4) goto L79
            goto Lb2
        L79:
            java.lang.String r0 = r0.f74157a     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r2.code()     // Catch: java.lang.Exception -> L31
            r1.getClass()     // Catch: java.lang.Exception -> L31
            java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L31
            r9.d r0 = new r9.d     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r2.code()     // Catch: java.lang.Exception -> L31
            int r1 = r1.a()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()     // Catch: java.lang.Exception -> L31
            java.lang.String r14 = r2.name()     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> L31
            java.lang.Integer r11 = new java.lang.Integer     // Catch: java.lang.Exception -> L31
            r11.<init>(r1)     // Catch: java.lang.Exception -> L31
            java.lang.String r12 = "END_COLLABORATION_ERROR"
            r13 = 0
            r15 = 0
            r16 = 41
            r17 = 0
            r10 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L31
            r0.<init>(r9, r8, r6)     // Catch: java.lang.Exception -> L31
            return r0
        Lb2:
            r9.d r0 = new r9.d     // Catch: java.lang.Exception -> L31
            long r1 = r1.f83003d     // Catch: java.lang.Exception -> L31
            java.lang.Long r3 = new java.lang.Long     // Catch: java.lang.Exception -> L31
            r3.<init>(r1)     // Catch: java.lang.Exception -> L31
            r0.<init>(r8, r3, r7)     // Catch: java.lang.Exception -> L31
            return r0
        Lbf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = r0.f74157a     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L31
            r1.<init>(r0)     // Catch: java.lang.Exception -> L31
            throw r1     // Catch: java.lang.Exception -> L31
        Lcf:
            r9.d r1 = new r9.d
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r14 = r0.getMessage()
            r13 = 0
            r15 = 0
            r10 = 0
            r11 = 0
            java.lang.String r12 = "MEDIA_LIBRARY_ERROR"
            r16 = 43
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r1.<init>(r9, r8, r6)
            return r1
    }

    public final java.lang.Object g(java.lang.String r19, java.lang.String r20, p150gi.c r21) {
            r18 = this;
            r1 = r18
            r0 = r21
            java.lang.String r2 = " : joinCollaboration: MediaLibrary is null"
            boolean r3 = r0 instanceof p339q9.g
            if (r3 == 0) goto L19
            r3 = r0
            q9.g r3 = (p339q9.g) r3
            int r4 = r3.f74140d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f74140d = r4
            goto L1e
        L19:
            q9.g r3 = new q9.g
            r3.<init>(r1, r0)
        L1e:
            java.lang.Object r0 = r3.f74138b
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f74140d
            r6 = 1
            r7 = 6
            r8 = 0
            if (r5 == 0) goto L3c
            if (r5 != r6) goto L34
            q9.l r1 = r3.f74137a
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L31
            goto L60
        L31:
            r0 = move-exception
            goto Lfc
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            p020ai.r.b(r0)
            int r0 = r19.length()
            if (r0 == 0) goto L11a
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto Lec
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0     // Catch: java.lang.Exception -> L31
            r2 = r19
            r5 = r20
            zh.m r0 = r0.g0(r2, r5)     // Catch: java.lang.Exception -> L31
            r3.f74137a = r1     // Catch: java.lang.Exception -> L31
            r3.f74140d = r6     // Catch: java.lang.Exception -> L31
            java.lang.Object r0 = com.apple.android.music.utils.P0.a(r0, r3)     // Catch: java.lang.Exception -> L31
            if (r0 != r4) goto L60
            return r4
        L60:
            java.lang.String r2 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r0, r2)     // Catch: java.lang.Exception -> L31
            x6.a r0 = (p472x6.a) r0     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError r2 = r0.f83000a     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            if (r3 == 0) goto Ldd
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> L31
            if (r3 != r4) goto L78
            goto Ldd
        L78:
            java.lang.String r3 = r1.f74157a     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r4 = r2.code()     // Catch: java.lang.Exception -> L31
            r4.getClass()     // Catch: java.lang.Exception -> L31
            java.util.Objects.toString(r3)     // Catch: java.lang.Exception -> L31
            int r0 = r0.f83005f     // Catch: java.lang.Exception -> L31
            if (r0 != 0) goto Lb5
            r9.f r0 = new r9.f     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            int r3 = r3.a()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()     // Catch: java.lang.Exception -> L31
            java.lang.String r14 = r2.name()     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> L31
            java.lang.Integer r11 = new java.lang.Integer     // Catch: java.lang.Exception -> L31
            r11.<init>(r3)     // Catch: java.lang.Exception -> L31
            java.lang.String r12 = "JOIN_COLLABORATION_ERROR_CLOSED_INVITE_LINK"
            r13 = 0
            r15 = 0
            r16 = 41
            r17 = 0
            r10 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L31
            r0.<init>(r9, r8, r8, r7)     // Catch: java.lang.Exception -> L31
            return r0
        Lb5:
            if (r0 == r6) goto Lc1
            r2 = 2
            if (r0 == r2) goto Lbe
            java.lang.String r0 = "UNKNOWN_ERROR"
        Lbc:
            r12 = r0
            goto Lc4
        Lbe:
            java.lang.String r0 = "COLLABORATION_MAX_PENDING_REQUEST"
            goto Lbc
        Lc1:
            java.lang.String r0 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
            goto Lbc
        Lc4:
            r9.f r0 = new r9.f     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> L31
            r2 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L31
            java.lang.String r14 = ""
            r10 = 0
            r13 = 0
            r15 = 0
            r16 = 41
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L31
            r0.<init>(r9, r8, r8, r7)     // Catch: java.lang.Exception -> L31
            return r0
        Ldd:
            r9.f r2 = new r9.f     // Catch: java.lang.Exception -> L31
            x6.b r3 = r0.f83004e     // Catch: java.lang.Exception -> L31
            long r4 = r0.f83003d     // Catch: java.lang.Exception -> L31
            java.lang.Long r0 = new java.lang.Long     // Catch: java.lang.Exception -> L31
            r0.<init>(r4)     // Catch: java.lang.Exception -> L31
            r2.<init>(r8, r3, r0, r6)     // Catch: java.lang.Exception -> L31
            return r2
        Lec:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L31
            java.lang.String r3 = r1.f74157a     // Catch: java.lang.Exception -> L31
            java.lang.String r2 = r3.concat(r2)     // Catch: java.lang.Exception -> L31
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L31
            r0.<init>(r2)     // Catch: java.lang.Exception -> L31
            throw r0     // Catch: java.lang.Exception -> L31
        Lfc:
            java.lang.String r1 = r1.f74157a
            r0.getMessage()
            r9.f r1 = new r9.f
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r14 = r0.getMessage()
            r13 = 0
            r15 = 0
            r10 = 0
            r11 = 0
            java.lang.String r12 = "MEDIA_LIBRARY_ERROR"
            r16 = 43
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r1.<init>(r9, r8, r8, r7)
            return r1
        L11a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "playlist global id is empty"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object h(long r10, p150gi.c r12) {
            r9 = this;
            java.lang.String r0 = " : leaveCollaboration: MediaLibrary is null"
            boolean r1 = r12 instanceof p339q9.h
            if (r1 == 0) goto L15
            r1 = r12
            q9.h r1 = (p339q9.h) r1
            int r2 = r1.f74144d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f74144d = r2
            goto L1a
        L15:
            q9.h r1 = new q9.h
            r1.<init>(r9, r12)
        L1a:
            java.lang.Object r12 = r1.f74142b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f74144d
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            q9.l r9 = r1.f74141a
            p020ai.r.b(r12)     // Catch: java.lang.Exception -> Lbd
            goto L56
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            p020ai.r.b(r12)
            com.apple.android.medialibrary.library.MediaLibrary$e r12 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r5 = new M6.d
            r5.<init>(r12, r3, r10)
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> Lbd
            if (r10 == 0) goto Lad
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10     // Catch: java.lang.Exception -> Lbd
            zh.m r10 = r10.i0(r5)     // Catch: java.lang.Exception -> Lbd
            r1.f74141a = r9     // Catch: java.lang.Exception -> Lbd
            r1.f74144d = r4     // Catch: java.lang.Exception -> Lbd
            java.lang.Object r12 = com.apple.android.music.utils.P0.a(r10, r1)     // Catch: java.lang.Exception -> Lbd
            if (r12 != r2) goto L56
            return r2
        L56:
            java.lang.String r10 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r12, r10)     // Catch: java.lang.Exception -> Lbd
            x6.a r12 = (p472x6.a) r12     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError r10 = r12.f83000a     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lbd
            if (r11 == 0) goto La6
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError$a r12 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> Lbd
            if (r11 != r12) goto L6e
            goto La6
        L6e:
            java.lang.String r9 = r9.f74157a     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError$a r9 = r10.code()     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lbd
            r11.getClass()     // Catch: java.lang.Exception -> Lbd
            java.util.Objects.toString(r9)     // Catch: java.lang.Exception -> Lbd
            r9.g r9 = new r9.g     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lbd
            int r11 = r11.a()     // Catch: java.lang.Exception -> Lbd
            com.apple.android.medialibrary.results.SVMediaError$a r10 = r10.code()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r5 = r10.name()     // Catch: java.lang.Exception -> Lbd
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> Lbd
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> Lbd
            r2.<init>(r11)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r3 = "LEAVE_COLLABORATION_ERROR"
            r4 = 0
            r6 = 0
            r7 = 41
            r8 = 0
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lbd
            r9.<init>(r0)     // Catch: java.lang.Exception -> Lbd
            return r9
        La6:
            r9.g r9 = new r9.g     // Catch: java.lang.Exception -> Lbd
            r10 = 0
            r9.<init>(r10)     // Catch: java.lang.Exception -> Lbd
            return r9
        Lad:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Lbd
            java.lang.String r9 = r9.f74157a     // Catch: java.lang.Exception -> Lbd
            java.lang.String r9 = r9.concat(r0)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Lbd
            r10.<init>(r9)     // Catch: java.lang.Exception -> Lbd
            throw r10     // Catch: java.lang.Exception -> Lbd
        Lbd:
            r0 = move-exception
            r9 = r0
            r9.g r10 = new r9.g
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r5 = r9.getMessage()
            r4 = 0
            r6 = 0
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MEDIA_LIBRARY_ERROR"
            r7 = 43
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.<init>(r0)
            return r10
    }

    public final java.lang.Object i(long r10, p150gi.c r12, java.lang.String r13) {
            r9 = this;
            java.lang.String r0 = " : removeCollaboration: MediaLibrary is null"
            boolean r1 = r12 instanceof p339q9.i
            if (r1 == 0) goto L15
            r1 = r12
            q9.i r1 = (p339q9.i) r1
            int r2 = r1.f74148d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f74148d = r2
            goto L1a
        L15:
            q9.i r1 = new q9.i
            r1.<init>(r9, r12)
        L1a:
            java.lang.Object r12 = r1.f74146b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f74148d
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            q9.l r9 = r1.f74145a
            p020ai.r.b(r12)     // Catch: java.lang.Exception -> Lc3
            goto L5c
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            p020ai.r.b(r12)
            int r12 = r13.length()
            if (r12 == 0) goto Ldd
            com.apple.android.medialibrary.library.MediaLibrary$e r12 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r5 = new M6.d
            r5.<init>(r12, r3, r10)
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> Lc3
            if (r10 == 0) goto Lb3
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10     // Catch: java.lang.Exception -> Lc3
            zh.m r10 = r10.n0(r5, r13)     // Catch: java.lang.Exception -> Lc3
            r1.f74145a = r9     // Catch: java.lang.Exception -> Lc3
            r1.f74148d = r4     // Catch: java.lang.Exception -> Lc3
            java.lang.Object r12 = com.apple.android.music.utils.P0.a(r10, r1)     // Catch: java.lang.Exception -> Lc3
            if (r12 != r2) goto L5c
            return r2
        L5c:
            java.lang.String r10 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r12, r10)     // Catch: java.lang.Exception -> Lc3
            x6.a r12 = (p472x6.a) r12     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError r10 = r12.f83000a     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lc3
            if (r11 == 0) goto Lac
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError$a r12 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> Lc3
            if (r11 != r12) goto L74
            goto Lac
        L74:
            java.lang.String r9 = r9.f74157a     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError$a r9 = r10.code()     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lc3
            r11.getClass()     // Catch: java.lang.Exception -> Lc3
            java.util.Objects.toString(r9)     // Catch: java.lang.Exception -> Lc3
            r9.h r9 = new r9.h     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r10.code()     // Catch: java.lang.Exception -> Lc3
            int r11 = r11.a()     // Catch: java.lang.Exception -> Lc3
            com.apple.android.medialibrary.results.SVMediaError$a r10 = r10.code()     // Catch: java.lang.Exception -> Lc3
            java.lang.String r5 = r10.name()     // Catch: java.lang.Exception -> Lc3
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> Lc3
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> Lc3
            r2.<init>(r11)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r3 = "REMOVE_COLLABORATION_ERROR"
            r4 = 0
            r6 = 0
            r7 = 41
            r8 = 0
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lc3
            r9.<init>(r0)     // Catch: java.lang.Exception -> Lc3
            return r9
        Lac:
            r9.h r9 = new r9.h     // Catch: java.lang.Exception -> Lc3
            r10 = 0
            r9.<init>(r10)     // Catch: java.lang.Exception -> Lc3
            return r9
        Lb3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Lc3
            java.lang.String r9 = r9.f74157a     // Catch: java.lang.Exception -> Lc3
            java.lang.String r9 = r9.concat(r0)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> Lc3
            r10.<init>(r9)     // Catch: java.lang.Exception -> Lc3
            throw r10     // Catch: java.lang.Exception -> Lc3
        Lc3:
            r0 = move-exception
            r9 = r0
            r9.h r10 = new r9.h
            com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r5 = r9.getMessage()
            r4 = 0
            r6 = 0
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MEDIA_LIBRARY_ERROR"
            r7 = 43
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.<init>(r0)
            return r10
        Ldd:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "social profile id is empty"
            r9.<init>(r10)
            throw r9
    }

    public final java.lang.Object j(long r19, p150gi.c r21) {
            r18 = this;
            r0 = r18
            r1 = r21
            java.lang.String r2 = " : resetPlaylistCollaborationInviteUrl: MediaLibrary is null"
            boolean r3 = r1 instanceof p339q9.j
            if (r3 == 0) goto L19
            r3 = r1
            q9.j r3 = (p339q9.j) r3
            int r4 = r3.f74152d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f74152d = r4
            goto L1e
        L19:
            q9.j r3 = new q9.j
            r3.<init>(r0, r1)
        L1e:
            java.lang.Object r1 = r3.f74150b
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f74152d
            r6 = 6
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L3c
            if (r5 != r7) goto L34
            q9.l r0 = r3.f74149a
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L31
            goto L61
        L31:
            r0 = move-exception
            goto Ld1
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            p020ai.r.b(r1)
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            M6.d r9 = new M6.d
            r10 = r19
            r9.<init>(r1, r5, r10)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L31
            if (r1 == 0) goto Lc1
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1     // Catch: java.lang.Exception -> L31
            zh.m r1 = r1.p0(r9)     // Catch: java.lang.Exception -> L31
            r3.f74149a = r0     // Catch: java.lang.Exception -> L31
            r3.f74152d = r7     // Catch: java.lang.Exception -> L31
            java.lang.Object r1 = com.apple.android.music.utils.P0.a(r1, r3)     // Catch: java.lang.Exception -> L31
            if (r1 != r4) goto L61
            return r4
        L61:
            java.lang.String r2 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Exception -> L31
            x6.a r1 = (p472x6.a) r1     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError r2 = r1.f83000a     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            if (r3 == 0) goto Lb2
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r2.code()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> L31
            if (r3 != r4) goto L79
            goto Lb2
        L79:
            java.lang.String r0 = r0.f74157a     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r2.code()     // Catch: java.lang.Exception -> L31
            r1.getClass()     // Catch: java.lang.Exception -> L31
            java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L31
            r9.i r0 = new r9.i     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r2.code()     // Catch: java.lang.Exception -> L31
            int r1 = r1.a()     // Catch: java.lang.Exception -> L31
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()     // Catch: java.lang.Exception -> L31
            java.lang.String r14 = r2.name()     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Exception -> L31
            java.lang.Integer r11 = new java.lang.Integer     // Catch: java.lang.Exception -> L31
            r11.<init>(r1)     // Catch: java.lang.Exception -> L31
            java.lang.String r12 = "RESET_INVITE_LINK_COLLABORATION_ERROR"
            r13 = 0
            r15 = 0
            r16 = 41
            r17 = 0
            r10 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L31
            r0.<init>(r9, r8, r8, r6)     // Catch: java.lang.Exception -> L31
            return r0
        Lb2:
            r9.i r0 = new r9.i     // Catch: java.lang.Exception -> L31
            java.lang.String r2 = r1.f83001b     // Catch: java.lang.Exception -> L31
            long r3 = r1.f83002c     // Catch: java.lang.Exception -> L31
            java.lang.Long r1 = new java.lang.Long     // Catch: java.lang.Exception -> L31
            r1.<init>(r3)     // Catch: java.lang.Exception -> L31
            r0.<init>(r8, r2, r1, r7)     // Catch: java.lang.Exception -> L31
            return r0
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = r0.f74157a     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L31
            r1.<init>(r0)     // Catch: java.lang.Exception -> L31
            throw r1     // Catch: java.lang.Exception -> L31
        Ld1:
            r9.i r1 = new r9.i
            com.apple.android.music.mediaapi.models.Error r9 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r14 = r0.getMessage()
            r13 = 0
            r15 = 0
            r10 = 0
            r11 = 0
            java.lang.String r12 = "MEDIA_LIBRARY_ERROR"
            r16 = 43
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r1.<init>(r9, r8, r8, r6)
            return r1
    }

    public final java.lang.Object k(long r11, boolean r13, p150gi.c r14) {
            r10 = this;
            java.lang.String r0 = " : startCollaboration: MediaLibrary is null"
            boolean r1 = r14 instanceof p339q9.k
            if (r1 == 0) goto L15
            r1 = r14
            q9.k r1 = (p339q9.k) r1
            int r2 = r1.f74156d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f74156d = r2
            goto L1a
        L15:
            q9.k r1 = new q9.k
            r1.<init>(r10, r14)
        L1a:
            java.lang.Object r14 = r1.f74154b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f74156d
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            q9.l r10 = r1.f74153a
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L2b
            goto L5a
        L2b:
            r0 = move-exception
            r11 = r0
            goto Ld7
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            p020ai.r.b(r14)
            com.apple.android.medialibrary.library.MediaLibrary$e r14 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r5 = new M6.d
            r5.<init>(r14, r3, r11)
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> L2b
            if (r11 == 0) goto Lc7
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11     // Catch: java.lang.Throwable -> L2b
            zh.m r11 = r11.t0(r5, r13)     // Catch: java.lang.Throwable -> L2b
            r1.f74153a = r10     // Catch: java.lang.Throwable -> L2b
            r1.f74156d = r4     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r14 = com.apple.android.music.utils.P0.a(r11, r1)     // Catch: java.lang.Throwable -> L2b
            if (r14 != r2) goto L5a
            return r2
        L5a:
            java.lang.String r11 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r14, r11)     // Catch: java.lang.Throwable -> L2b
            x6.a r14 = (p472x6.a) r14     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError r11 = r14.f83000a     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r11.code()     // Catch: java.lang.Throwable -> L2b
            if (r12 == 0) goto Laf
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r11.code()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r13 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Throwable -> L2b
            if (r12 != r13) goto L72
            goto Laf
        L72:
            java.lang.String r12 = r10.f74157a     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r11.code()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r13 = r11.code()     // Catch: java.lang.Throwable -> L2b
            r13.getClass()     // Catch: java.lang.Throwable -> L2b
            java.util.Objects.toString(r12)     // Catch: java.lang.Throwable -> L2b
            r9.j r0 = new r9.j     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r12 = r11.code()     // Catch: java.lang.Throwable -> L2b
            int r12 = r12.a()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.medialibrary.results.SVMediaError$a r11 = r11.code()     // Catch: java.lang.Throwable -> L2b
            java.lang.String r6 = r11.name()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.music.mediaapi.models.Error r1 = new com.apple.android.music.mediaapi.models.Error     // Catch: java.lang.Throwable -> L2b
            java.lang.Integer r3 = new java.lang.Integer     // Catch: java.lang.Throwable -> L2b
            r3.<init>(r12)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r4 = "START_COLLABORATION_ERROR"
            r5 = 0
            r7 = 0
            r8 = 41
            r9 = 0
            r2 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L2b
            r3 = 0
            r4 = 0
            r5 = 30
            r2 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L2b
            return r0
        Laf:
            r9.j r0 = new r9.j     // Catch: java.lang.Throwable -> L2b
            java.lang.String r2 = r14.f83001b     // Catch: java.lang.Throwable -> L2b
            long r11 = r14.f83002c     // Catch: java.lang.Throwable -> L2b
            java.lang.Long r3 = new java.lang.Long     // Catch: java.lang.Throwable -> L2b
            r3.<init>(r11)     // Catch: java.lang.Throwable -> L2b
            long r11 = r14.f83003d     // Catch: java.lang.Throwable -> L2b
            java.lang.Long r4 = new java.lang.Long     // Catch: java.lang.Throwable -> L2b
            r4.<init>(r11)     // Catch: java.lang.Throwable -> L2b
            r5 = 1
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L2b
            return r0
        Lc7:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2b
            java.lang.String r12 = r10.f74157a     // Catch: java.lang.Throwable -> L2b
            java.lang.String r12 = r12.concat(r0)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L2b
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L2b
            throw r11     // Catch: java.lang.Throwable -> L2b
        Ld7:
            java.lang.String r10 = r10.f74157a
            r11.getMessage()
            r9.j r0 = new r9.j
            com.apple.android.music.mediaapi.models.Error r1 = new com.apple.android.music.mediaapi.models.Error
            java.lang.String r6 = r11.getMessage()
            r5 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            java.lang.String r4 = "MEDIA_LIBRARY_ERROR"
            r8 = 43
            r9 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = 0
            r5 = 30
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}

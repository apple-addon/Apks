package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f5159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f5160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G9.s f5161d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5162a = null;

        static {
                K9.a[] r0 = K9.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                K9.a r1 = K9.a.QUERY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                K9.a r1 = K9.a.ADD     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                K9.a r1 = K9.a.REFRESH     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                K9.a r1 = K9.a.REORDER     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                K9.a r1 = K9.a.TITLE     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                K9.a r1 = K9.a.INIT     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                G9.g.a.f5162a = r0
                return
        }
    }

    public g() {
            r1 = this;
            r1.<init>()
            java.lang.Class<G9.g> r0 = G9.g.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f5158a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f5159b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f5160c = r0
            G9.s r0 = new G9.s
            r0.<init>()
            r1.f5161d = r0
            return
    }

    public static G9.f b(com.apple.android.music.mediaapi.models.anthem.AnthemResponse r5) {
            if (r5 == 0) goto L49
            com.apple.android.music.mediaapi.models.anthem.Results r5 = r5.getResults()
            if (r5 == 0) goto L49
            com.apple.android.music.mediaapi.models.anthem.Safety r5 = r5.getSafety()
            if (r5 == 0) goto L49
            G9.f r0 = new G9.f
            java.lang.String r1 = r5.getText()
            java.lang.String r2 = ""
            if (r1 != 0) goto L19
            r1 = r2
        L19:
            java.util.ArrayList r3 = r5.getLinks()
            r4 = 0
            if (r3 == 0) goto L2e
            java.lang.Object r3 = p042bi.v.e0(r4, r3)
            com.apple.android.music.mediaapi.models.anthem.Link r3 = (com.apple.android.music.mediaapi.models.anthem.Link) r3
            if (r3 == 0) goto L2e
            java.lang.String r3 = r3.getLabel()
            if (r3 != 0) goto L2f
        L2e:
            r3 = r2
        L2f:
            java.util.ArrayList r5 = r5.getLinks()
            if (r5 == 0) goto L45
            java.lang.Object r5 = p042bi.v.e0(r4, r5)
            com.apple.android.music.mediaapi.models.anthem.Link r5 = (com.apple.android.music.mediaapi.models.anthem.Link) r5
            if (r5 == 0) goto L45
            java.lang.String r5 = r5.getUrl()
            if (r5 != 0) goto L44
            goto L45
        L44:
            r2 = r5
        L45:
            r0.<init>(r1, r3, r2)
            return r0
        L49:
            r5 = 0
            return r5
    }

    public static G9.b c(K9.a r4, com.apple.android.music.mediaapi.models.anthem.AnthemResponse r5) {
            if (r5 != 0) goto Lc
            G9.b r4 = new G9.b
            K6.a r5 = K6.a.ANTHEM_NETWORK
            java.lang.String r0 = "Timeout"
            r4.<init>(r5, r0)
            return r4
        Lc:
            int[] r0 = G9.g.a.f5162a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L2c;
                case 2: goto L29;
                case 3: goto L26;
                case 4: goto L23;
                case 5: goto L20;
                case 6: goto L1d;
                default: goto L17;
            }
        L17:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L1d:
            K6.a r0 = K6.a.ANTHEM_INIT
            goto L2e
        L20:
            K6.a r0 = K6.a.ANTHEM_QUICK_ACTION_TITLE
            goto L2e
        L23:
            K6.a r0 = K6.a.ANTHEM_QUICK_ACTION_REORDER
            goto L2e
        L26:
            K6.a r0 = K6.a.ANTHEM_QUICK_ACTION_REFRESH
            goto L2e
        L29:
            K6.a r0 = K6.a.ANTHEM_QUICK_ACTION_ADD
            goto L2e
        L2c:
            K6.a r0 = K6.a.ANTHEM_QUERY
        L2e:
            com.apple.android.music.mediaapi.models.Error[] r5 = r5.getErrors()
            if (r5 == 0) goto L70
            r1 = 0
            java.lang.Object r5 = p042bi.n.W(r1, r5)
            com.apple.android.music.mediaapi.models.Error r5 = (com.apple.android.music.mediaapi.models.Error) r5
            if (r5 == 0) goto L70
            r5.toString()
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ErrorType:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = " , action = "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r4 = " ,  Message="
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            p080dc.c.c(r1)
            G9.b r4 = new G9.b
            java.lang.String r5 = r5.toString()
            r4.<init>(r0, r5)
            return r4
        L70:
            r4 = 0
            return r4
    }

    public final java.lang.Object a(com.apple.android.music.mediaapi.models.anthem.AnthemResponse r14, p150gi.c r15) {
            r13 = this;
            boolean r0 = r15 instanceof G9.h
            if (r0 == 0) goto L13
            r0 = r15
            G9.h r0 = (G9.h) r0
            int r1 = r0.f5167e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5167e = r1
            goto L18
        L13:
            G9.h r0 = new G9.h
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f5165c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5167e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            com.apple.android.music.mediaapi.models.anthem.Revision r13 = r0.f5164b
            G9.g r14 = r0.f5163a
            p020ai.r.b(r15)
            r12 = r14
            r14 = r13
            r13 = r12
            goto L5b
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            p020ai.r.b(r15)
            if (r14 == 0) goto L189
            com.apple.android.music.mediaapi.models.anthem.Results r14 = r14.getResults()
            if (r14 == 0) goto L189
            com.apple.android.music.mediaapi.models.anthem.Edit r14 = r14.getEdit()
            if (r14 == 0) goto L189
            com.apple.android.music.mediaapi.models.anthem.Revision r14 = r14.getRevision()
            if (r14 == 0) goto L189
            r0.f5163a = r13
            r0.f5164b = r14
            r0.f5167e = r4
            java.lang.Object r15 = r13.i(r14, r0)
            if (r15 != r1) goto L5b
            return r1
        L5b:
            java.util.Map r15 = (java.util.Map) r15
            r13.getClass()
            r14.getId()
            java.util.ArrayList r0 = r14.getOperations()
            r0.size()
            F7.e r0 = new F7.e
            r0.<init>(r13, r15)
            java.util.ArrayList r1 = r14.getOperations()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L7c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L175
            java.lang.Object r4 = r1.next()
            com.apple.android.music.mediaapi.models.anthem.Operation r4 = (com.apple.android.music.mediaapi.models.anthem.Operation) r4
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.anthem.AddOperation
            if (r5 == 0) goto L97
            java.lang.Object r5 = r0.invoke(r4)
            if (r5 != 0) goto L95
            r6 = r3
            goto L168
        L95:
            r9 = r5
            goto L98
        L97:
            r9 = r3
        L98:
            java.lang.String r5 = "anthemOp"
            kotlin.jvm.internal.l.g(r4, r5)
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.anthem.AddOperation
            if (r5 == 0) goto Ldd
            if (r9 == 0) goto Ld5
            com.apple.android.music.mediaapi.models.anthem.AddOperation r4 = (com.apple.android.music.mediaapi.models.anthem.AddOperation) r4
            o8.a$a r6 = new o8.a$a
            java.lang.String r7 = r4.getItemUUID()
            if (r7 == 0) goto Lcd
            java.lang.String r8 = r4.getPositionUUID()
            if (r8 == 0) goto Lc5
            int r5 = r4.getPositionType()
            java.lang.String r4 = r4.getInsertUUID()
            o8.f r10 = G9.d.a(r5, r4)
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            goto L168
        Lc5:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "AddOperation.positionUUID must not be null"
            r13.<init>(r14)
            throw r13
        Lcd:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "AddOperation.itemUUID must not be null"
            r13.<init>(r14)
            throw r13
        Ld5:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "value must be provided for AddOperation"
            r13.<init>(r14)
            throw r13
        Ldd:
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.anthem.RemoveOperation
            r6 = 14
            if (r5 == 0) goto Lf1
            com.apple.android.music.mediaapi.models.anthem.RemoveOperation r4 = (com.apple.android.music.mediaapi.models.anthem.RemoveOperation) r4
            o8.a$d r5 = new o8.a$d
            java.lang.String r4 = r4.getItemUUID()
            r5.<init>(r6, r3, r4, r3)
        Lee:
            r6 = r5
            goto L168
        Lf1:
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.anthem.MoveOperation
            if (r5 == 0) goto L113
            com.apple.android.music.mediaapi.models.anthem.MoveOperation r4 = (com.apple.android.music.mediaapi.models.anthem.MoveOperation) r4
            o8.a$c r5 = new o8.a$c
            java.lang.String r6 = r4.getItemUUID()
            java.lang.String r7 = r4.getPositionUUID()
            int r8 = r4.getPositionType()
            java.lang.String r4 = r4.getInsertUUID()
            o8.f r8 = G9.d.a(r8, r4)
            r9 = 0
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            goto Lee
        L113:
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation
            if (r5 == 0) goto L149
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation r4 = (com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation) r4
            java.util.List r4 = r4.getIdsList()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r4, r7)
            r5.<init>(r7)
            java.util.Iterator r4 = r4.iterator()
        L12e:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L143
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            o8.a$d r8 = new o8.a$d
            r8.<init>(r6, r3, r7, r3)
            r5.add(r8)
            goto L12e
        L143:
            o8.a$e r6 = new o8.a$e
            r6.<init>(r5)
            goto L168
        L149:
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.anthem.UpdateOperation
            if (r5 == 0) goto L16f
            com.apple.android.music.mediaapi.models.anthem.UpdateOperation r4 = (com.apple.android.music.mediaapi.models.anthem.UpdateOperation) r4
            ci.c r5 = new ci.c
            r5.<init>()
            java.lang.String r4 = r4.getName()
            if (r4 == 0) goto L15f
            java.lang.String r6 = "playlist_name_key"
            r5.put(r6, r4)
        L15f:
            ci.c r4 = r5.b()
            o8.a$f r6 = new o8.a$f
            r6.<init>(r4)
        L168:
            if (r6 == 0) goto L7c
            r2.add(r6)
            goto L7c
        L16f:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L175:
            o8.h r0 = new o8.h
            java.lang.String r14 = r14.getId()
            r0.<init>(r14, r2)
            java.util.LinkedHashMap r13 = r13.f5159b
            r13.put(r14, r0)
            G9.e r13 = new G9.e
            r13.<init>(r0, r15)
            return r13
        L189:
            return r3
    }

    public final java.io.Serializable d(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof G9.i
            if (r0 == 0) goto L13
            r0 = r5
            G9.i r0 = (G9.i) r0
            int r1 = r0.f5170c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5170c = r1
            goto L18
        L13:
            G9.i r0 = new G9.i
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f5168a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5170c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            r0.f5170c = r3
            G9.s r4 = r4.f5161d
            java.lang.Object r5 = r4.b(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r5 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r5
            if (r5 == 0) goto L74
            java.util.ArrayList r4 = r5.getPlaylistIdeas()
            if (r4 == 0) goto L74
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r4, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L56:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r4.next()
            com.apple.android.music.mediaapi.models.anthem.Idea r0 = (com.apple.android.music.mediaapi.models.anthem.Idea) r0
            G9.c r1 = new G9.c
            java.lang.String r2 = r0.getDisplayText()
            java.lang.String r0 = r0.getQueryText()
            r1.<init>(r2, r0)
            r5.add(r1)
            goto L56
        L73:
            return r5
        L74:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    public final java.lang.Object e(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.List r20, p150gi.c r21) {
            r16 = this;
            r0 = r16
            r1 = r21
            boolean r2 = r1 instanceof G9.j
            if (r2 == 0) goto L18
            r2 = r1
            G9.j r2 = (G9.j) r2
            int r3 = r2.f5174d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f5174d = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            G9.j r2 = new G9.j
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.f5172b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r8.f5174d
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            G9.g r0 = r8.f5171a
            p020ai.r.b(r1)
            goto L92
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            p020ai.r.b(r1)
            if (r20 == 0) goto L7d
            r1 = r20
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r1, r5)
            r3.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L4f:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L7b
            java.lang.Object r5 = r1.next()
            K9.g r5 = (K9.g) r5
            java.lang.String r6 = "playlistEditItem"
            kotlin.jvm.internal.l.g(r5, r6)
            com.apple.android.music.mediaapi.models.anthem.AnthemTrack r9 = new com.apple.android.music.mediaapi.models.anthem.AnthemTrack
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r5.f10721e
            java.lang.String r6 = r6.catalogId()
            if (r6 != 0) goto L6c
            java.lang.String r6 = ""
        L6c:
            r10 = r6
            java.lang.String r12 = r5.f10717a
            java.lang.String r13 = r5.f10718b
            r14 = 2
            r15 = 0
            r11 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r3.add(r9)
            goto L4f
        L7b:
            r7 = r3
            goto L7f
        L7d:
            r3 = 0
            goto L7b
        L7f:
            r8.f5171a = r0
            r8.f5174d = r4
            G9.s r3 = r0.f5161d
            r4 = r17
            r5 = r18
            r6 = r19
            java.lang.Object r1 = r3.c(r4, r5, r6, r7, r8)
            if (r1 != r2) goto L92
            return r2
        L92:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r1 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r1
            if (r1 == 0) goto Lad
            com.apple.android.music.mediaapi.models.anthem.Results r2 = r1.getResults()
            if (r2 == 0) goto Lad
            com.apple.android.music.mediaapi.models.anthem.Edit r2 = r2.getEdit()
            if (r2 == 0) goto Lad
            java.lang.String r2 = r2.getRationale()
            if (r2 == 0) goto Lad
            java.util.ArrayList r3 = r0.f5160c
            r3.add(r2)
        Lad:
            K9.a r2 = K9.a.INIT
            r0.getClass()
            G9.b r0 = c(r2, r1)
            G9.f r1 = b(r1)
            G9.a r2 = new G9.a
            r3 = 4
            r2.<init>(r0, r1, r3)
            return r2
    }

    public final java.lang.Object f(K9.a r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.util.List r43, java.lang.String r44, java.util.List r45, p150gi.c r46) {
            r36 = this;
            r0 = r36
            r1 = r46
            boolean r2 = r1 instanceof G9.k
            if (r2 == 0) goto L18
            r2 = r1
            G9.k r2 = (G9.k) r2
            int r3 = r2.f5182h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f5182h = r3
        L16:
            r13 = r2
            goto L1e
        L18:
            G9.k r2 = new G9.k
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r13.f5180f
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r13.f5182h
            java.lang.String r15 = ""
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L58
            if (r3 == r5) goto L45
            if (r3 != r4) goto L3d
            G9.f r0 = r13.f5179e
            G9.b r2 = r13.f5178d
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r3 = r13.f5177c
            K9.a r4 = r13.f5176b
            G9.g r5 = r13.f5175a
            p020ai.r.b(r1)
            goto L2ad
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            K9.a r0 = r13.f5176b
            G9.g r3 = r13.f5175a
            p020ai.r.b(r1)
            r35 = r3
            r3 = r0
            r0 = r35
            r35 = r4
            r4 = r1
            r1 = r35
            goto L26e
        L58:
            p020ai.r.b(r1)
            r13.f5175a = r0
            r1 = r37
            r13.f5176b = r1
            r13.f5182h = r5
            r3 = 10
            if (r43 == 0) goto Lb1
            r5 = r43
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = p042bi.p.A(r5, r3)
            r6.<init>(r7)
            java.util.Iterator r5 = r5.iterator()
        L78:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Laf
            java.lang.Object r7 = r5.next()
            K9.g r7 = (K9.g) r7
            java.lang.String r8 = "playlistEditItem"
            kotlin.jvm.internal.l.g(r7, r8)
            com.apple.android.music.mediaapi.models.anthem.AnthemTrack r16 = new com.apple.android.music.mediaapi.models.anthem.AnthemTrack
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.f10721e
            java.lang.String r8 = r8.catalogId()
            if (r8 != 0) goto L96
            r17 = r15
            goto L98
        L96:
            r17 = r8
        L98:
            java.lang.String r8 = r7.f10717a
            java.lang.String r7 = r7.f10718b
            r18 = 0
            r21 = 2
            r22 = 0
            r20 = r7
            r19 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r7 = r16
            r6.add(r7)
            goto L78
        Laf:
            r8 = r6
            goto Lb2
        Lb1:
            r8 = 0
        Lb2:
            if (r45 == 0) goto L252
            r5 = r45
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        Lc1:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L250
            java.lang.Object r7 = r5.next()
            o8.h r7 = (p298o8.h) r7
            java.lang.String r9 = "crdtRevision"
            kotlin.jvm.internal.l.g(r7, r9)
            java.util.List<o8.a<T>> r9 = r7.f67094b
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        Ldf:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L218
            java.lang.Object r11 = r9.next()
            o8.a r11 = (p298o8.a) r11
            boolean r12 = r11 instanceof o8.a.b
            java.lang.String r4 = "op"
            if (r12 == 0) goto L14d
            o8.a$b r11 = (o8.a.b) r11
            kotlin.jvm.internal.l.g(r11, r4)
            java.util.List<o8.a$d<T>> r4 = r11.f67063a
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r4 = r4.iterator()
        L103:
            boolean r12 = r4.hasNext()
            if (r12 == 0) goto L14a
            java.lang.Object r12 = r4.next()
            o8.a$d r12 = (o8.a.d) r12
            java.lang.String r14 = r12.f67071c
            if (r14 != 0) goto L115
        L113:
            r1 = 0
            goto L140
        L115:
            T r3 = r12.f67070b
            r16 = r3
            K9.g r16 = (K9.g) r16
            if (r16 != 0) goto L11e
            goto L113
        L11e:
            java.lang.String r1 = r12.f67072d
            r19 = r3
            if (r1 == 0) goto L12c
            o8.f$a r3 = new o8.f$a
            r3.<init>(r1)
        L129:
            r20 = r3
            goto L12f
        L12c:
            o8.f$c r3 = o8.f.c.f67086a
            goto L129
        L12f:
            o8.a$a r16 = new o8.a$a
            r21 = 0
            java.lang.String r1 = r12.f67069a
            r17 = r1
            r18 = r14
            r16.<init>(r17, r18, r19, r20, r21)
            com.apple.android.music.mediaapi.models.anthem.AddOperation r1 = G9.d.b(r16)
        L140:
            if (r1 == 0) goto L145
            r11.add(r1)
        L145:
            r1 = r37
            r3 = 10
            goto L103
        L14a:
            r4 = r3
            goto L205
        L14d:
            kotlin.jvm.internal.l.g(r11, r4)
            boolean r1 = r11 instanceof p298o8.a.C0786a
            if (r1 == 0) goto L15e
            o8.a$a r11 = (p298o8.a.C0786a) r11
            com.apple.android.music.mediaapi.models.anthem.AddOperation r1 = G9.d.b(r11)
        L15a:
            r4 = 10
            goto L201
        L15e:
            boolean r1 = r11 instanceof o8.a.d
            if (r1 == 0) goto L178
            o8.a$d r11 = (o8.a.d) r11
            com.apple.android.music.mediaapi.models.anthem.RemoveOperation r16 = new com.apple.android.music.mediaapi.models.anthem.RemoveOperation
            r18 = 0
            r19 = 0
            java.lang.String r1 = r11.f67069a
            r20 = 6
            r21 = 0
            r17 = r1
            r16.<init>(r17, r18, r19, r20, r21)
            r1 = r16
            goto L15a
        L178:
            boolean r1 = r11 instanceof o8.a.c
            if (r1 == 0) goto L19f
            o8.a$c r11 = (o8.a.c) r11
            o8.f r1 = r11.f67066c
            kotlin.Pair r1 = G9.d.c(r1)
            java.lang.Object r3 = r1.component1()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.component2()
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.mediaapi.models.anthem.MoveOperation r4 = new com.apple.android.music.mediaapi.models.anthem.MoveOperation
            java.lang.String r12 = r11.f67064a
            java.lang.String r11 = r11.f67065b
            r4.<init>(r12, r11, r3, r1)
            r1 = r4
            goto L15a
        L19f:
            boolean r1 = r11 instanceof o8.a.e
            if (r1 == 0) goto L1d0
            o8.a$e r11 = (o8.a.e) r11
            java.util.List<o8.a$d<T>> r1 = r11.f67073a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r11 = p042bi.p.A(r1, r4)
            r3.<init>(r11)
            java.util.Iterator r1 = r1.iterator()
        L1b8:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L1ca
            java.lang.Object r11 = r1.next()
            o8.a$d r11 = (o8.a.d) r11
            java.lang.String r11 = r11.f67069a
            r3.add(r11)
            goto L1b8
        L1ca:
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation r1 = new com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation
            r1.<init>(r3)
            goto L201
        L1d0:
            r4 = 10
            boolean r1 = r11 instanceof o8.a.f
            if (r1 == 0) goto L210
            o8.a$f r11 = (o8.a.f) r11
            java.lang.String r1 = "playlist_name_key"
            ci.c r3 = r11.f67074a
            java.lang.Object r1 = r3.get(r1)
            r24 = r1
            java.lang.String r24 = (java.lang.String) r24
            if (r24 != 0) goto L1e8
            r1 = 0
            goto L201
        L1e8:
            com.apple.android.music.mediaapi.models.anthem.UpdateOperation r23 = new com.apple.android.music.mediaapi.models.anthem.UpdateOperation
            r30 = 0
            r31 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r32 = 254(0xfe, float:3.56E-43)
            r33 = 0
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r1 = r23
        L201:
            java.util.List r11 = p042bi.o.u(r1)
        L205:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            p042bi.s.D(r11, r10)
            r1 = r37
            r3 = r4
            r4 = 2
            goto Ldf
        L210:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported Operation"
            r0.<init>(r1)
            throw r0
        L218:
            r4 = r3
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r10)
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L226
            r1 = 0
            goto L245
        L226:
            com.apple.android.music.mediaapi.models.anthem.Revision r23 = new com.apple.android.music.mediaapi.models.anthem.Revision
            r31 = 0
            r32 = 0
            java.lang.String r3 = r7.f67093a
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 508(0x1fc, float:7.12E-43)
            r34 = 0
            r25 = r1
            r24 = r3
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r1 = r23
        L245:
            if (r1 == 0) goto L24a
            r6.add(r1)
        L24a:
            r1 = r37
            r3 = r4
            r4 = 2
            goto Lc1
        L250:
            r11 = r6
            goto L253
        L252:
            r11 = 0
        L253:
            G9.s r3 = r0.f5161d
            r5 = r37
            r9 = r38
            r10 = r39
            r4 = r40
            r6 = r41
            r7 = r42
            r12 = r44
            r1 = 2
            java.lang.Object r3 = r3.e(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r3 != r2) goto L26b
            goto L2a6
        L26b:
            r4 = r3
            r3 = r37
        L26e:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r4 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r4
            if (r4 == 0) goto L289
            com.apple.android.music.mediaapi.models.anthem.Results r5 = r4.getResults()
            if (r5 == 0) goto L289
            com.apple.android.music.mediaapi.models.anthem.Edit r5 = r5.getEdit()
            if (r5 == 0) goto L289
            java.lang.String r5 = r5.getRationale()
            if (r5 == 0) goto L289
            java.util.ArrayList r6 = r0.f5160c
            r6.add(r5)
        L289:
            r0.getClass()
            G9.b r5 = c(r3, r4)
            G9.f r6 = b(r4)
            r13.f5175a = r0
            r13.f5176b = r3
            r13.f5177c = r4
            r13.f5178d = r5
            r13.f5179e = r6
            r13.f5182h = r1
            java.lang.Object r1 = r0.a(r4, r13)
            if (r1 != r2) goto L2a7
        L2a6:
            return r2
        L2a7:
            r2 = r4
            r4 = r3
            r3 = r2
            r2 = r5
            r5 = r0
            r0 = r6
        L2ad:
            G9.e r1 = (G9.e) r1
            if (r2 != 0) goto L2f5
            if (r0 != 0) goto L2f5
            if (r1 != 0) goto L2f5
            G9.a r0 = new G9.a
            r5.getClass()
            if (r3 == 0) goto L2c1
            com.apple.android.music.mediaapi.models.anthem.Results r1 = r3.getResults()
            goto L2c2
        L2c1:
            r1 = 0
        L2c2:
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r1)
            G9.b r1 = new G9.b
            int[] r2 = G9.g.a.f5162a
            int r3 = r4.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L2ea;
                case 2: goto L2e7;
                case 3: goto L2e4;
                case 4: goto L2e1;
                case 5: goto L2de;
                case 6: goto L2db;
                default: goto L2d5;
            }
        L2d5:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2db:
            K6.a r2 = K6.a.ANTHEM_INIT
            goto L2ec
        L2de:
            K6.a r2 = K6.a.ANTHEM_QUICK_ACTION_TITLE
            goto L2ec
        L2e1:
            K6.a r2 = K6.a.ANTHEM_QUICK_ACTION_REORDER
            goto L2ec
        L2e4:
            K6.a r2 = K6.a.ANTHEM_QUICK_ACTION_REFRESH
            goto L2ec
        L2e7:
            K6.a r2 = K6.a.ANTHEM_QUICK_ACTION_ADD
            goto L2ec
        L2ea:
            K6.a r2 = K6.a.ANTHEM_QUERY
        L2ec:
            r1.<init>(r2, r15)
            r2 = 6
            r3 = 0
            r0.<init>(r1, r3, r2)
            return r0
        L2f5:
            G9.a r3 = new G9.a
            r3.<init>(r2, r0, r1)
            return r3
    }

    public final java.io.Serializable g(java.util.ArrayList r11, java.util.ArrayList r12, p150gi.c r13) {
            r10 = this;
            boolean r0 = r13 instanceof G9.l
            if (r0 == 0) goto L13
            r0 = r13
            G9.l r0 = (G9.l) r0
            int r1 = r0.f5187e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5187e = r1
            goto L18
        L13:
            G9.l r0 = new G9.l
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f5185c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5187e
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.util.List r10 = r0.f5184b
            r11 = r10
            java.util.List r11 = (java.util.List) r11
            G9.g r10 = r0.f5183a
            p020ai.r.b(r13)
            goto Lc1
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            p020ai.r.b(r13)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            r4 = 0
            r2.f13181f = r4
            N6.g$c r4 = N6.g.c.MediaTypeSong
            r2.b(r4)
            N6.g$c r4 = N6.g.c.MediaTypeMusicVideo
            r2.b(r4)
            if (r11 == 0) goto L7a
            java.util.Iterator r4 = r11.iterator()
        L57:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L7a
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Long r5 = Gj.v.r(r5)
            if (r5 == 0) goto L57
            long r5 = r5.longValue()
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r8 = M6.d.b.ID_TYPE_STORE_ID
            M6.d r9 = new M6.d
            r9.<init>(r7, r8, r5)
            r13.add(r9)
            goto L57
        L7a:
            if (r12 == 0) goto La3
            java.util.Iterator r12 = r12.iterator()
        L80:
            boolean r4 = r12.hasNext()
            if (r4 == 0) goto La3
            java.lang.Object r4 = r12.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Long r4 = Gj.v.r(r4)
            if (r4 == 0) goto L80
            long r4 = r4.longValue()
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r7 = M6.d.b.ID_TYPE_SAGA_ID
            M6.d r8 = new M6.d
            r8.<init>(r6, r7, r4)
            r13.add(r8)
            goto L80
        La3:
            com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
            if (r12 == 0) goto Ldc
            N6.f r4 = new N6.f
            r4.<init>(r2)
            com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12
            zh.m r12 = r12.j0(r13, r4)
            r0.f5183a = r10
            r0.f5184b = r11
            r0.f5187e = r3
            java.lang.Object r13 = com.apple.android.music.utils.P0.a(r12, r0)
            if (r13 != r1) goto Lc1
            return r1
        Lc1:
            java.lang.String r12 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r13, r12)
            com.apple.android.medialibrary.results.l r13 = (com.apple.android.medialibrary.results.l) r13
            java.lang.String r10 = r10.f5158a
            r13.getItemCount()
            if (r11 == 0) goto Ld8
            int r10 = r11.size()
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r10)
        Ld8:
            r13.j()
            return r13
        Ldc:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r10 = r10.f5158a
            java.lang.String r12 = " : queryIds: MediaLibrary is null"
            java.lang.String r10 = r10.concat(r12)
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    public final java.io.Serializable h(java.util.ArrayList r6, java.util.ArrayList r7, java.util.LinkedHashMap r8, p150gi.c r9) {
            r5 = this;
            boolean r0 = r9 instanceof G9.m
            if (r0 == 0) goto L13
            r0 = r9
            G9.m r0 = (G9.m) r0
            int r1 = r0.f5195h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5195h = r1
            goto L18
        L13:
            G9.m r0 = new G9.m
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f5193f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5195h
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.util.HashSet r5 = r0.f5192e
            java.util.Map r6 = r0.f5191d
            r8 = r6
            java.util.Map r8 = (java.util.Map) r8
            java.util.List r6 = r0.f5190c
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.util.List r6 = r0.f5189b
            java.util.List r6 = (java.util.List) r6
            G9.g r0 = r0.f5188a
            p020ai.r.b(r9)
            r4 = r9
            r9 = r5
            r5 = r0
            r0 = r4
            goto L60
        L3d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L45:
            p020ai.r.b(r9)
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            r0.f5188a = r5
            r0.f5189b = r6
            r0.f5190c = r7
            r0.f5191d = r8
            r0.f5192e = r9
            r0.f5195h = r3
            java.io.Serializable r0 = r5.g(r6, r7, r0)
            if (r0 != r1) goto L60
            return r1
        L60:
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0
            java.lang.String r5 = r5.f5158a
            r6.size()
            r7.size()
            r0.getItemCount()
            int r5 = r0.getItemCount()
            if (r5 <= 0) goto L9d
            com.apple.android.music.mediaapi.repository.MediaApiPage r5 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            int r6 = r0.getItemCount()
            r7 = 0
            r5.<init>(r7, r6)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.o(r0, r3, r5)
            if (r5 == 0) goto L9d
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            if (r5 == 0) goto L9d
            int r6 = r5.length
        L8a:
            if (r7 >= r6) goto L9d
            r0 = r5[r7]
            java.lang.String r1 = r0.getId()
            if (r1 == 0) goto L9a
            r8.put(r1, r0)
            r9.add(r1)
        L9a:
            int r7 = r7 + 1
            goto L8a
        L9d:
            return r9
    }

    public final java.lang.Object i(com.apple.android.music.mediaapi.models.anthem.Revision r11, p150gi.c r12) {
            r10 = this;
            boolean r0 = r12 instanceof G9.n
            if (r0 == 0) goto L13
            r0 = r12
            G9.n r0 = (G9.n) r0
            int r1 = r0.f5204j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5204j = r1
            goto L18
        L13:
            G9.n r0 = new G9.n
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f5202g
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5204j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L59
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r10 = r0.f5199d
            java.util.Map r10 = (java.util.Map) r10
            java.util.List r11 = r0.f5198c
            java.util.List r11 = (java.util.List) r11
            com.apple.android.music.mediaapi.models.anthem.Revision r1 = r0.f5197b
            G9.g r0 = r0.f5196a
            p020ai.r.b(r12)
            goto L113
        L37:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3f:
            java.util.LinkedHashMap r10 = r0.f5201f
            java.util.ArrayList r11 = r0.f5200e
            java.lang.Object r2 = r0.f5199d
            java.util.List r2 = (java.util.List) r2
            java.util.List r4 = r0.f5198c
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.mediaapi.models.anthem.Revision r5 = r0.f5197b
            G9.g r6 = r0.f5196a
            p020ai.r.b(r12)
            r9 = r5
            r5 = r10
            r10 = r6
            r6 = r11
            r11 = r9
            goto Lcb
        L59:
            p020ai.r.b(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r5 = r11.getOperations()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L73:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L85
            java.lang.Object r7 = r5.next()
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.anthem.AddOperation
            if (r8 == 0) goto L73
            r6.add(r7)
            goto L73
        L85:
            java.util.Iterator r5 = r6.iterator()
        L89:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto La8
            java.lang.Object r7 = r5.next()
            com.apple.android.music.mediaapi.models.anthem.AddOperation r7 = (com.apple.android.music.mediaapi.models.anthem.AddOperation) r7
            java.lang.String r8 = r7.getCatalogId()
            if (r8 == 0) goto L9e
            r12.add(r8)
        L9e:
            java.lang.String r7 = r7.getCloudID()
            if (r7 == 0) goto L89
            r2.add(r7)
            goto L89
        La8:
            r11.getId()
            r6.size()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r0.f5196a = r10
            r0.f5197b = r11
            r0.f5198c = r12
            r0.f5199d = r2
            r0.f5200e = r6
            r0.f5201f = r5
            r0.f5204j = r4
            java.io.Serializable r4 = r10.h(r12, r2, r5, r0)
            if (r4 != r1) goto Lc8
            goto L10e
        Lc8:
            r9 = r4
            r4 = r12
            r12 = r9
        Lcb:
            java.util.Set r12 = (java.util.Set) r12
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r7 = r12
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r4 = p042bi.v.r0(r4, r7)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.r0(r2, r7)
            java.lang.String r7 = r10.f5158a
            r11.getId()
            r6.size()
            r12.size()
            r5.size()
            r4.toString()
            r2.toString()
            boolean r12 = r4.isEmpty()
            if (r12 == 0) goto Lf7
            return r5
        Lf7:
            r0.f5196a = r10
            r0.f5197b = r11
            r0.f5198c = r6
            r0.f5199d = r5
            r12 = 0
            r0.f5200e = r12
            r0.f5201f = r12
            r0.f5204j = r3
            G9.s r12 = r10.f5161d
            java.io.Serializable r12 = r12.a(r4, r0)
            if (r12 != r1) goto L10f
        L10e:
            return r1
        L10f:
            r0 = r10
            r1 = r11
            r10 = r5
            r11 = r6
        L113:
            java.util.Map r12 = (java.util.Map) r12
            r10.putAll(r12)
            java.lang.String r12 = r0.f5158a
            r1.getId()
            r11.size()
            r10.size()
            return r10
    }
}

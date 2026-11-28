package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.String> f5221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.String> f5222c;

    public s() {
            r1 = this;
            r1.<init>()
            java.lang.Class<G9.s> r0 = G9.s.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f5220a = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f5221b = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f5222c = r0
            return
    }

    public static void d(com.apple.android.music.mediaapi.models.anthem.AnthemResponse r5) {
            r0 = 0
            if (r5 == 0) goto L14
            com.apple.android.music.mediaapi.models.anthem.Results r1 = r5.getResults()
            if (r1 == 0) goto L14
            com.apple.android.music.mediaapi.models.anthem.Edit r1 = r1.getEdit()
            if (r1 == 0) goto L14
            com.apple.android.music.mediaapi.models.anthem.Revision r1 = r1.getRevision()
            goto L15
        L14:
            r1 = r0
        L15:
            r2 = 0
            if (r5 == 0) goto L3b
            com.apple.android.music.mediaapi.models.anthem.Results r3 = r5.getResults()
            if (r3 == 0) goto L3b
            com.apple.android.music.mediaapi.models.anthem.Edit r3 = r3.getEdit()
            if (r3 == 0) goto L3b
            com.apple.android.music.mediaapi.models.anthem.Revision r3 = r3.getRevision()
            if (r3 == 0) goto L3b
            java.util.ArrayList r3 = r3.getOperations()
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.mediaapi.models.anthem.Operation r3 = (com.apple.android.music.mediaapi.models.anthem.Operation) r3
            if (r3 == 0) goto L3b
            r3.getAction()
        L3b:
            if (r5 == 0) goto L48
            com.apple.android.music.mediaapi.models.anthem.Results r3 = r5.getResults()
            if (r3 == 0) goto L48
            com.apple.android.music.mediaapi.models.anthem.Session r3 = r3.getSession()
            goto L49
        L48:
            r3 = r0
        L49:
            if (r5 == 0) goto L6a
            com.apple.android.music.mediaapi.models.anthem.Results r4 = r5.getResults()
            if (r4 == 0) goto L6a
            com.apple.android.music.mediaapi.models.anthem.With r4 = r4.getWith()
            if (r4 == 0) goto L6a
            com.apple.android.music.mediaapi.models.anthem.SuggestedEdits r4 = r4.getSuggestedEdits()
            if (r4 == 0) goto L6a
            java.util.ArrayList r4 = r4.getEdits()
            if (r4 == 0) goto L6a
            java.lang.Object r4 = r4.get(r2)
            com.apple.android.music.mediaapi.models.anthem.Edits r4 = (com.apple.android.music.mediaapi.models.anthem.Edits) r4
            goto L6b
        L6a:
            r4 = r0
        L6b:
            java.util.Objects.toString(r5)
            if (r5 == 0) goto L74
            com.apple.android.music.mediaapi.models.anthem.Results r0 = r5.getResults()
        L74:
            java.util.Objects.toString(r0)
            if (r1 == 0) goto L7c
            r1.getId()
        L7c:
            if (r1 == 0) goto L87
            java.util.ArrayList r0 = r1.getOperations()
            if (r0 == 0) goto L87
            r0.size()
        L87:
            if (r3 == 0) goto L8c
            r3.getId()
        L8c:
            if (r4 == 0) goto L91
            r4.getDisplayText()
        L91:
            if (r5 == 0) goto La2
            com.apple.android.music.mediaapi.models.anthem.Results r0 = r5.getResults()
            if (r0 == 0) goto La2
            com.apple.android.music.mediaapi.models.anthem.Edit r0 = r0.getEdit()
            if (r0 == 0) goto La2
            r0.getRationale()
        La2:
            if (r5 == 0) goto La8
            com.apple.android.music.mediaapi.models.Error[] r0 = r5.getErrors()
        La8:
            if (r5 == 0) goto Lb9
            com.apple.android.music.mediaapi.models.anthem.Results r0 = r5.getResults()
            if (r0 == 0) goto Lb9
            com.apple.android.music.mediaapi.models.anthem.Safety r0 = r0.getSafety()
            if (r0 == 0) goto Lb9
            r0.getText()
        Lb9:
            if (r5 == 0) goto Ld8
            com.apple.android.music.mediaapi.models.anthem.Results r0 = r5.getResults()
            if (r0 == 0) goto Ld8
            com.apple.android.music.mediaapi.models.anthem.Safety r0 = r0.getSafety()
            if (r0 == 0) goto Ld8
            java.util.ArrayList r0 = r0.getLinks()
            if (r0 == 0) goto Ld8
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.anthem.Link r0 = (com.apple.android.music.mediaapi.models.anthem.Link) r0
            if (r0 == 0) goto Ld8
            r0.getText()
        Ld8:
            if (r5 == 0) goto Lf4
            com.apple.android.music.mediaapi.models.Error[] r5 = r5.getErrors()
            if (r5 == 0) goto Lf4
            int r0 = r5.length
        Le1:
            if (r2 >= r0) goto Lf4
            r1 = r5[r2]
            r1.getStatus()
            r1.getCode()
            r1.getTitle()
            r1.getDetail()
            int r2 = r2 + 1
            goto Le1
        Lf4:
            return
    }

    public final java.io.Serializable a(java.util.List r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof G9.o
            if (r0 == 0) goto L13
            r0 = r7
            G9.o r0 = (G9.o) r0
            int r1 = r0.f5208d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5208d = r1
            goto L18
        L13:
            G9.o r0 = new G9.o
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f5206b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f5208d
            bi.y r3 = p042bi.y.f36259a
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            G9.s r5 = r0.f5205a
            p020ai.r.b(r7)
            goto L53
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r7)
            r6.size()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            r7.getName()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r7 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r7 = r7.getMediaApi()
            r0.f5205a = r5
            r0.f5208d = r4
            java.lang.String r2 = "songs"
            java.lang.Object r7 = r7.H(r2, r6, r3, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            java.lang.String r5 = r5.f5220a
            if (r7 == 0) goto L65
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r7.getData()
            if (r5 == 0) goto L65
            int r5 = r5.length
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
        L65:
            r5 = 0
            if (r7 == 0) goto L6e
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r7.getData()
            if (r6 != 0) goto L70
        L6e:
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
        L70:
            if (r7 == 0) goto L77
            java.util.Map r7 = r7.getIdsToIndex()
            goto L78
        L77:
            r7 = 0
        L78:
            if (r7 == 0) goto L83
            int r7 = r7.size()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r7)
        L83:
            int r7 = r6.length
            if (r7 != 0) goto L87
            return r3
        L87:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r0 = r6.length
        L8d:
            if (r5 >= r0) goto L9d
            r1 = r6[r5]
            java.lang.String r2 = r1.getId()
            if (r2 == 0) goto L9a
            r7.add(r1)
        L9a:
            int r5 = r5 + 1
            goto L8d
        L9d:
            r5 = 10
            int r5 = p042bi.p.A(r7, r5)
            int r5 = p042bi.G.n(r5)
            r6 = 16
            if (r5 >= r6) goto Lac
            r5 = r6
        Lac:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r5)
            java.util.Iterator r5 = r7.iterator()
        Lb5:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Lcd
            java.lang.Object r7 = r5.next()
            r0 = r7
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r0 = r0.getId()
            kotlin.jvm.internal.l.d(r0)
            r6.put(r0, r7)
            goto Lb5
        Lcd:
            return r6
    }

    public final java.lang.Object b(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof G9.p
            if (r0 == 0) goto L13
            r0 = r5
            G9.p r0 = (G9.p) r0
            int r1 = r0.f5211c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5211c = r1
            goto L18
        L13:
            G9.p r0 = new G9.p
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f5209a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f5211c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            w9.a r4 = E.a.h()
            r0.f5211c = r2
            bi.y r1 = p042bi.y.f36259a
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.A0(r1, r0)
            if (r4 != r5) goto L43
            return r5
        L43:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r4 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r4
            return r4
    }

    public final java.lang.Object c(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.ArrayList r14, p150gi.c r15) {
            r10 = this;
            boolean r11 = r15 instanceof G9.q
            if (r11 == 0) goto L13
            r11 = r15
            G9.q r11 = (G9.q) r11
            int r0 = r11.f5215d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r11.f5215d = r0
            goto L18
        L13:
            G9.q r11 = new G9.q
            r11.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r11.f5213b
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f5215d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            G9.s r10 = r11.f5212a
            p020ai.r.b(r15)
            goto L82
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            p020ai.r.b(r15)
            java.lang.Thread r15 = java.lang.Thread.currentThread()
            r15.getName()
            w9.a r15 = E.a.h()
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r4 = new com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem
            java.util.ArrayList r1 = new java.util.ArrayList
            if (r14 != 0) goto L47
            bi.x r14 = p042bi.x.f36258a
        L47:
            java.util.Collection r14 = (java.util.Collection) r14
            r1.<init>(r14)
            r4.<init>(r12, r1, r13)
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest r3 = new com.apple.android.music.mediaapi.models.anthem.AnthemRequest
            r6 = 0
            r7 = 0
            r5 = 0
            r8 = 14
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            gk.c$a r12 = gk.AbstractC5005c.f58899d
            r12.getClass()
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest$Companion r13 = com.apple.android.music.mediaapi.models.anthem.AnthemRequest.Companion
            bk.c r13 = r13.serializer()
            java.lang.String r12 = r12.d(r13, r3)
            java.util.regex.Pattern r13 = jk.w.f61470e
            java.lang.String r13 = "application/json"
            jk.w r13 = jk.w.a.b(r13)
            jk.B r12 = jk.C.a.b(r12, r13)
            r11.f5212a = r10
            r11.f5215d = r2
            w9.Q r15 = (p455w9.Q) r15
            java.lang.Object r15 = r15.H0(r12, r11)
            if (r15 != r0) goto L82
            return r0
        L82:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r15 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r15
            if (r15 == 0) goto L89
            r10.f(r15)
        L89:
            r10.getClass()
            d(r15)
            return r15
    }

    public final java.lang.Object e(java.lang.String r13, K9.a r14, java.lang.String r15, java.lang.String r16, java.util.ArrayList r17, java.lang.String r18, java.lang.String r19, java.util.ArrayList r20, java.lang.String r21, p150gi.c r22) {
            r12 = this;
            r13 = r21
            r0 = r22
            boolean r1 = r0 instanceof G9.r
            if (r1 == 0) goto L17
            r1 = r0
            G9.r r1 = (G9.r) r1
            int r2 = r1.f5219d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f5219d = r2
            goto L1c
        L17:
            G9.r r1 = new G9.r
            r1.<init>(r12, r0)
        L1c:
            java.lang.Object r0 = r1.f5217b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f5219d
            r4 = 1
            if (r3 == 0) goto L36
            if (r3 != r4) goto L2e
            G9.s r12 = r1.f5216a
            p020ai.r.b(r0)
            goto Lbb
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            p020ai.r.b(r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            w9.a r0 = E.a.h()
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r6 = new com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem
            java.util.ArrayList r3 = new java.util.ArrayList
            if (r17 != 0) goto L4d
            bi.x r5 = p042bi.x.f36258a
            goto L4f
        L4d:
            r5 = r17
        L4f:
            java.util.Collection r5 = (java.util.Collection) r5
            r3.<init>(r5)
            r7 = r16
            r6.<init>(r15, r3, r7)
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest r5 = new com.apple.android.music.mediaapi.models.anthem.AnthemRequest
            com.apple.android.music.mediaapi.models.anthem.Form r7 = new com.apple.android.music.mediaapi.models.anthem.Form
            r3 = r18
            r8 = r19
            r7.<init>(r3, r8)
            r11 = 0
            r9 = 0
            r10 = 8
            r8 = r20
            r5.<init>(r6, r7, r8, r9, r10, r11)
            gk.c$a r3 = gk.AbstractC5005c.f58899d
            r3.getClass()
            com.apple.android.music.mediaapi.models.anthem.AnthemRequest$Companion r6 = com.apple.android.music.mediaapi.models.anthem.AnthemRequest.Companion
            bk.c r6 = r6.serializer()
            java.lang.String r3 = r3.d(r6, r5)
            java.util.regex.Pattern r5 = jk.w.f61470e
            java.lang.String r5 = "application/json"
            jk.w r5 = jk.w.a.b(r5)
            jk.B r3 = jk.C.a.b(r3, r5)
            ci.c r5 = new ci.c
            r5.<init>()
            if (r13 == 0) goto L97
            java.lang.String r6 = "revision"
            java.lang.Object r13 = r5.put(r6, r13)
            java.lang.String r13 = (java.lang.String) r13
        L97:
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r13 = r12.f5221b
            java.lang.Object r13 = r13.get()
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto La6
            java.lang.String r6 = "session"
            r5.put(r6, r13)
        La6:
            ci.c r13 = r5.b()
            java.lang.String r5 = r14.getTitle()
            r1.f5216a = r12
            r1.f5219d = r4
            w9.Q r0 = (p455w9.Q) r0
            java.lang.Object r0 = r0.J0(r5, r13, r3, r1)
            if (r0 != r2) goto Lbb
            return r2
        Lbb:
            com.apple.android.music.mediaapi.models.anthem.AnthemResponse r0 = (com.apple.android.music.mediaapi.models.anthem.AnthemResponse) r0
            java.lang.String r13 = r12.f5220a
            java.lang.Thread r13 = java.lang.Thread.currentThread()
            r13.getName()
            if (r0 == 0) goto L108
            java.lang.Thread r13 = java.lang.Thread.currentThread()
            r13.getName()
            r12.f(r0)
            com.apple.android.music.mediaapi.models.anthem.Results r13 = r0.getResults()
            if (r13 == 0) goto Le9
            com.apple.android.music.mediaapi.models.anthem.Edit r13 = r13.getEdit()
            if (r13 == 0) goto Le9
            com.apple.android.music.mediaapi.models.anthem.Revision r13 = r13.getRevision()
            if (r13 == 0) goto Le9
            java.lang.String r13 = r13.getId()
            goto Lea
        Le9:
            r13 = 0
        Lea:
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r1 = r12.f5222c
            if (r13 == 0) goto Lf8
            boolean r2 = Gj.A.Q(r13)
            if (r2 == 0) goto Lf5
            goto Lf8
        Lf5:
            r1.set(r13)
        Lf8:
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r12 = r12.f5221b
            java.lang.Object r12 = r12.get()
            java.lang.Object r13 = r1.get()
            java.util.Objects.toString(r12)
            java.util.Objects.toString(r13)
        L108:
            d(r0)
            return r0
    }

    public final void f(com.apple.android.music.mediaapi.models.anthem.AnthemResponse r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.anthem.Results r3 = r3.getResults()
            r0 = 0
            if (r3 == 0) goto L12
            com.apple.android.music.mediaapi.models.anthem.Session r3 = r3.getSession()
            if (r3 == 0) goto L12
            java.lang.String r3 = r3.getId()
            goto L13
        L12:
            r3 = r0
        L13:
            if (r3 == 0) goto L47
            boolean r1 = Gj.A.Q(r3)
            if (r1 == 0) goto L1c
            goto L47
        L1c:
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r2 = r2.f5221b
        L1e:
            boolean r1 = r2.compareAndSet(r0, r3)
            if (r1 == 0) goto L25
            goto L47
        L25:
            java.lang.Object r1 = r2.get()
            if (r1 == 0) goto L1e
            java.lang.Object r0 = r2.get()
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L3a
            boolean r0 = Gj.A.Q(r1)
            if (r0 == 0) goto L47
        L3a:
            boolean r0 = r2.compareAndSet(r1, r3)
            if (r0 == 0) goto L41
            goto L47
        L41:
            java.lang.Object r0 = r2.get()
            if (r0 == r1) goto L3a
        L47:
            return
    }
}

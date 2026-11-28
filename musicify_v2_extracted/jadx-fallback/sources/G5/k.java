package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5046c;

    public /* synthetic */ k(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f5044a = r2
            r0.f5045b = r1
            r0.f5046c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            int r0 = r13.f5044a
            switch(r0) {
                case 0: goto L190;
                case 1: goto L135;
                case 2: goto L127;
                case 3: goto L10b;
                case 4: goto Lf1;
                case 5: goto L23;
                case 6: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r13.f5045b
            la.d r0 = (p242la.C5328d) r0
            U5.V r0 = r0.f63897f
            java.lang.Object r13 = r13.f5046c
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            r0.invoke(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L15:
            java.lang.Object r0 = r13.f5045b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r13 = r13.f5046c
            com.apple.android.music.mediaapi.models.Ticket r13 = (com.apple.android.music.mediaapi.models.Ticket) r13
            r0.invoke(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L23:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.Object r1 = r13.f5046c
            gk.c r1 = (gk.AbstractC5005c) r1
            gk.i r2 = r1.f58900a
            java.lang.Object r13 = r13.f5045b
            dk.e r13 = (p088dk.e) r13
            hk.B.d(r13, r1)
            int r1 = r13.d()
            r2 = 0
            r3 = r2
        L3b:
            if (r3 >= r1) goto Le8
            java.util.List r4 = r13.f(r3)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L4c:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L5e
            java.lang.Object r6 = r4.next()
            boolean r7 = r6 instanceof gk.v
            if (r7 == 0) goto L4c
            r5.add(r6)
            goto L4c
        L5e:
            java.lang.Object r4 = p042bi.v.B0(r5)
            gk.v r4 = (gk.v) r4
            if (r4 == 0) goto Le4
            java.lang.String[] r4 = r4.names()
            if (r4 == 0) goto Le4
            int r5 = r4.length
            r6 = r2
        L6e:
            if (r6 >= r5) goto Le4
            r7 = r4[r6]
            dk.i r8 = r13.getKind()
            dk.i$b r9 = dk.i.b.f56975a
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L81
            java.lang.String r8 = "enum value"
            goto L83
        L81:
            java.lang.String r8 = "property"
        L83:
            boolean r9 = r0.containsKey(r7)
            if (r9 != 0) goto L93
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            r0.put(r7, r8)
            int r6 = r6 + 1
            goto L6e
        L93:
            hk.x r1 = new hk.x
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "The suggested name '"
            r2.<init>(r4)
            r2.append(r7)
            java.lang.String r4 = "' for "
            r2.append(r4)
            r2.append(r8)
            r4 = 32
            r2.append(r4)
            java.lang.String r3 = r13.e(r3)
            r2.append(r3)
            java.lang.String r3 = " is already one of the names for "
            r2.append(r3)
            r2.append(r8)
            r2.append(r4)
            java.lang.Object r0 = p042bi.H.q(r7, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.String r0 = r13.e(r0)
            r2.append(r0)
            java.lang.String r0 = " in "
            r2.append(r0)
            r2.append(r13)
            java.lang.String r13 = r2.toString()
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r13, r0)
            r1.<init>(r13)
            throw r1
        Le4:
            int r3 = r3 + 1
            goto L3b
        Le8:
            boolean r13 = r0.isEmpty()
            if (r13 == 0) goto Lf0
            bi.y r0 = p042bi.y.f36259a
        Lf0:
            return r0
        Lf1:
            java.lang.Object r0 = r13.f5046c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 != 0) goto L108
            java.lang.Object r13 = r13.f5045b
            oi.a r13 = (p308oi.a) r13
            r13.invoke()
        L108:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L10b:
            java.lang.Object r0 = r13.f5046c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.CharSequence r0 = Gj.A.k0(r0)
            java.lang.String r0 = r0.toString()
            java.lang.Object r13 = r13.f5045b
            oi.l r13 = (p308oi.l) r13
            r13.invoke(r0)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L127:
            java.lang.Object r0 = r13.f5045b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r13 = r13.f5046c
            yb.b r13 = (p496yb.b) r13
            r0.invoke(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L135:
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60610g
            r0.h(r2, r1)
            Sb.T4 r0 = Sb.T4.NONE
            java.lang.Object r1 = r13.f5046c
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            java.lang.Object r13 = r13.f5045b
            r2 = r13
            N8.q r2 = (N8.q) r2
            if (r2 == 0) goto L18d
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            java.lang.String r0 = "id"
            java.lang.String r1 = "PinYourGoToMusic"
            r13.put(r0, r1)
            java.lang.String r0 = "locationType"
            r13.put(r0, r3)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r5 = "locationPosition"
            r13.put(r5, r0)
            java.lang.String r0 = "name"
            r13.put(r0, r1)
            r7.add(r13)
            r10 = 0
            r11 = 0
            java.lang.String r5 = "Close"
            r6 = 0
            r8 = 0
            r9 = 0
            r12 = 512(0x200, float:7.17E-43)
            com.apple.android.music.metrics.c.h(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L18d:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L190:
            java.lang.Object r0 = r13.f5045b
            G5.m r0 = (G5.m) r0
            java.lang.Object r0 = r0.f5051a
            H5.a r0 = (H5.a) r0
            java.lang.Object r13 = r13.f5046c
            G5.j r13 = (G5.j) r13
            r0.b(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}

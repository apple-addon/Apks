package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p496yb.c f82210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82211b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r13) {
                r12 = this;
                java.util.Map r12 = p476xb.e.a(r13)
                r13 = 0
                if (r12 == 0) goto L15
                java.lang.String r0 = "dialog"
                java.lang.Object r0 = r12.get(r0)
                boolean r1 = r0 instanceof java.util.Map
                if (r1 != 0) goto L12
                r0 = r13
            L12:
                java.util.Map r0 = (java.util.Map) r0
                goto L16
            L15:
                r0 = r13
            L16:
                java.lang.String r1 = "failureType"
                if (r12 == 0) goto L2d
                java.lang.Object r2 = r12.get(r1)
                boolean r3 = r2 instanceof java.lang.String
                if (r3 != 0) goto L23
                r2 = r13
            L23:
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L2d
                java.lang.Long r2 = Gj.v.r(r2)
                if (r2 != 0) goto L3d
            L2d:
                if (r12 == 0) goto L3c
                java.lang.Object r12 = r12.get(r1)
                boolean r1 = r12 instanceof java.lang.Long
                if (r1 != 0) goto L38
                r12 = r13
            L38:
                r2 = r12
                java.lang.Long r2 = (java.lang.Long) r2
                goto L3d
            L3c:
                r2 = r13
            L3d:
                r12 = 0
                if (r2 == 0) goto L66
                long r1 = r2.longValue()
                yb.c$a$a r3 = yb.c.a.Companion
                r3.getClass()
                yb.c$a[] r3 = yb.c.a.values()
                int r4 = r3.length
                r5 = r12
            L4f:
                if (r5 >= r4) goto L5f
                r6 = r3[r5]
                long r7 = r6.a()
                int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r7 != 0) goto L5c
                goto L60
            L5c:
                int r5 = r5 + 1
                goto L4f
            L5f:
                r6 = r13
            L60:
                if (r6 != 0) goto L64
                yb.c$a r6 = yb.c.a.Unset
            L64:
                if (r6 != 0) goto L68
            L66:
                yb.c$a r6 = yb.c.a.Unset
            L68:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.lang.String r2 = "failure"
                r3 = 1
                java.lang.String r4 = "kind"
                if (r0 == 0) goto L1a0
                yb.c r5 = new yb.c
                r5.<init>()
                java.lang.Object r7 = r0.get(r4)
                boolean r8 = r7 instanceof java.lang.String
                if (r8 != 0) goto L82
                r7 = r13
            L82:
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto Lac
                yb.c$b$a r8 = yb.c.b.Companion
                r8.getClass()
                yb.c$b r8 = yb.c.b.Authentication
                kotlin.Pair r9 = new kotlin.Pair
                java.lang.String r10 = "authorization"
                r9.<init>(r10, r8)
                java.util.Map r8 = p042bi.G.o(r9)
                r8.containsKey(r7)
                java.lang.Object r7 = r8.get(r7)
                boolean r8 = r7 instanceof yb.c.b
                if (r8 != 0) goto La4
                r7 = r13
            La4:
                yb.c$b r7 = (yb.c.b) r7
                if (r7 != 0) goto Laa
                yb.c$b r7 = yb.c.b.Unknown
            Laa:
                if (r7 != 0) goto Lae
            Lac:
                yb.c$b r7 = yb.c.b.Unknown
            Lae:
                r5.f85191a = r7
                yb.c$b r8 = yb.c.b.Authentication
                if (r7 != r8) goto Lcd
                java.lang.String r7 = "m-allowed"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.Boolean
                if (r9 != 0) goto Lbf
                r7 = r13
            Lbf:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                if (r7 == 0) goto Lc8
                boolean r7 = r7.booleanValue()
                goto Lc9
            Lc8:
                r7 = r12
            Lc9:
                if (r7 == 0) goto Lcd
                r7 = r3
                goto Lce
            Lcd:
                r7 = r12
            Lce:
                r5.f85194d = r7
                yb.c$b r7 = r5.f85191a
                if (r7 == r8) goto Ld8
                yb.c$b r7 = yb.c.b.Default
                r5.f85191a = r7
            Ld8:
                java.lang.String r7 = "explanation"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto Le3
                r7 = r13
            Le3:
                java.lang.String r7 = (java.lang.String) r7
                r5.f85195e = r7
                java.lang.String r7 = "message"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto Lf2
                r7 = r13
            Lf2:
                java.lang.String r7 = (java.lang.String) r7
                r5.f85196f = r7
                java.lang.String r7 = "cancelButtonString"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto L101
                r7 = r13
            L101:
                java.lang.String r7 = (java.lang.String) r7
                if (r7 != 0) goto L112
                java.lang.String r7 = "cancelButton"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto L110
                r7 = r13
            L110:
                java.lang.String r7 = (java.lang.String) r7
            L112:
                java.lang.String r9 = "cancelButtonAction"
                java.lang.Object r9 = r0.get(r9)
                boolean r10 = r9 instanceof java.util.Map
                if (r10 != 0) goto L11d
                r9 = r13
            L11d:
                java.util.Map r9 = (java.util.Map) r9
                java.util.ArrayList r10 = r5.f85192b
                if (r7 == 0) goto L12a
                yb.b r7 = yb.b.a.a(r7, r9)
                r10.add(r7)
            L12a:
                java.lang.String r7 = "otherButtonString"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto L135
                r7 = r13
            L135:
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r9 = "otherButtonAction"
                java.lang.Object r9 = r0.get(r9)
                boolean r11 = r9 instanceof java.util.Map
                if (r11 != 0) goto L142
                r9 = r13
            L142:
                java.util.Map r9 = (java.util.Map) r9
                if (r7 == 0) goto L14d
                yb.b r7 = yb.b.a.a(r7, r9)
                r10.add(r7)
            L14d:
                java.lang.String r7 = "okButtonString"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto L158
                r7 = r13
            L158:
                java.lang.String r7 = (java.lang.String) r7
                if (r7 != 0) goto L169
                java.lang.String r7 = "okButton"
                java.lang.Object r7 = r0.get(r7)
                boolean r9 = r7 instanceof java.lang.String
                if (r9 != 0) goto L167
                r7 = r13
            L167:
                java.lang.String r7 = (java.lang.String) r7
            L169:
                java.lang.String r9 = "okButtonAction"
                java.lang.Object r0 = r0.get(r9)
                boolean r9 = r0 instanceof java.util.Map
                if (r9 != 0) goto L174
                goto L175
            L174:
                r13 = r0
            L175:
                java.util.Map r13 = (java.util.Map) r13
                if (r7 == 0) goto L180
                yb.b r13 = yb.b.a.a(r7, r13)
                r10.add(r13)
            L180:
                kotlin.jvm.internal.l.g(r6, r2)
                r5.f85197g = r6
                yb.c$b r13 = r5.f85191a
                if (r13 != 0) goto L18b
                yb.c$b r13 = yb.c.b.Unknown
            L18b:
                if (r13 != r8) goto L196
                wb.h r13 = new wb.h
                r13.<init>(r5)
                r1.add(r13)
                goto L19f
            L196:
                wb.A r12 = new wb.A
                r12.<init>(r5)
                r1.add(r12)
                r12 = r3
            L19f:
                r3 = r12
            L1a0:
                if (r3 == 0) goto L1f3
                yb.c r12 = new yb.c
                r12.<init>()
                kotlin.jvm.internal.l.g(r6, r2)
                r12.f85197g = r6
                yb.c$a r13 = yb.c.a.BagSyncDataMissing
                yb.c$a r0 = yb.c.a.UnknownErrorHasOccurred
                yb.c$a[] r13 = new yb.c.a[]{r13, r0}
                java.util.List r13 = p042bi.o.t(r13)
                boolean r13 = r13.contains(r6)
                if (r13 == 0) goto L1ce
                yb.c$b r13 = yb.c.b.Default
                kotlin.jvm.internal.l.g(r13, r4)
                r12.f85191a = r13
                wb.A r13 = new wb.A
                r13.<init>(r12)
                r1.add(r13)
                return r1
            L1ce:
                yb.c$a r13 = yb.c.a.AccountMissing
                yb.c$a r0 = yb.c.a.WeakTokenMissing
                yb.c$a r2 = yb.c.a.XTokenMissing
                yb.c$a r3 = yb.c.a.WeakTokenExpired
                yb.c$a[] r13 = new yb.c.a[]{r13, r0, r2, r3}
                java.util.List r13 = p042bi.o.t(r13)
                boolean r13 = r13.contains(r6)
                if (r13 == 0) goto L1f3
                yb.c$b r13 = yb.c.b.Authentication
                kotlin.jvm.internal.l.g(r13, r4)
                r12.f85191a = r13
                wb.h r13 = new wb.h
                r13.<init>(r12)
                r1.add(r13)
            L1f3:
                return r1
        }
    }

    public A(p496yb.c r1) {
            r0 = this;
            r0.<init>()
            r0.f82210a = r1
            java.lang.Class<wb.A> r1 = p457wb.A.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f82211b = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r6, p150gi.c r7) {
            r5 = this;
            yb.c r0 = r5.f82210a
            lb.a r1 = Oc.c.h()
            nb.a r1 = r1.e()
            ei.e r2 = r7.getContext()
            Nj.r0$a r3 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r2 = r2.get(r3)
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            Nj.l r3 = new Nj.l
            kotlin.coroutines.Continuation r7 = com.apple.android.music.library3.W.c(r7)
            r4 = 1
            r3.<init>(r4, r7)
            r3.s()
            yb.c$b r7 = r0.f85191a
            if (r7 != 0) goto L29
            yb.c$b r7 = yb.c.b.Unknown
        L29:
            java.util.Objects.toString(r7)
            wb.C r7 = new wb.C
            r7.<init>(r5, r2, r6, r3)
            r1.d(r0, r7)
            java.lang.Object r5 = r3.r()
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            return r5
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.ShowDialog
            return r0
    }
}

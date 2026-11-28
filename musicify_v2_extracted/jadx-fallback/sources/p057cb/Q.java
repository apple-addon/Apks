package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36782a;

    public /* synthetic */ Q(int r1) {
            r0 = this;
            r0.f36782a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f36782a
            L0.w r3 = (L0.w) r3
            switch(r2) {
                case 0: goto Lc8;
                default: goto L7;
            }
        L7:
            z1.c$d r4 = (p507z1.C7015c.d) r4
            T r2 = r4.f86357a
            boolean r0 = r2 instanceof p507z1.C7036y
            if (r0 == 0) goto L12
            z1.h r2 = p507z1.EnumC7020h.Paragraph
            goto L3b
        L12:
            boolean r0 = r2 instanceof p507z1.L
            if (r0 == 0) goto L19
            z1.h r2 = p507z1.EnumC7020h.Span
            goto L3b
        L19:
            boolean r0 = r2 instanceof p507z1.b0
            if (r0 == 0) goto L20
            z1.h r2 = p507z1.EnumC7020h.VerbatimTts
            goto L3b
        L20:
            boolean r0 = r2 instanceof p507z1.a0
            if (r0 == 0) goto L27
            z1.h r2 = p507z1.EnumC7020h.Url
            goto L3b
        L27:
            boolean r0 = r2 instanceof p507z1.AbstractC7027o.b
            if (r0 == 0) goto L2e
            z1.h r2 = p507z1.EnumC7020h.Link
            goto L3b
        L2e:
            boolean r0 = r2 instanceof p507z1.AbstractC7027o.a
            if (r0 == 0) goto L35
            z1.h r2 = p507z1.EnumC7020h.Clickable
            goto L3b
        L35:
            boolean r2 = r2 instanceof p507z1.N
            if (r2 == 0) goto Lc2
            z1.h r2 = p507z1.EnumC7020h.String
        L3b:
            int[] r0 = z1.H.c.f86273a
            int r1 = r2.ordinal()
            r0 = r0[r1]
            T r1 = r4.f86357a
            switch(r0) {
                case 1: goto L9e;
                case 2: goto L90;
                case 3: goto L82;
                case 4: goto L74;
                case 5: goto L66;
                case 6: goto L58;
                case 7: goto L4e;
                default: goto L48;
            }
        L48:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L4e:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation"
            kotlin.jvm.internal.l.e(r1, r3)
            z1.N r1 = (p507z1.N) r1
            java.lang.String r3 = r1.f86300a
            goto Lab
        L58:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable"
            kotlin.jvm.internal.l.e(r1, r0)
            z1.o$a r1 = (p507z1.AbstractC7027o.a) r1
            L0.u r0 = p507z1.H.f86253g
            java.lang.Object r3 = p507z1.H.a(r1, r0, r3)
            goto Lab
        L66:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"
            kotlin.jvm.internal.l.e(r1, r0)
            z1.o$b r1 = (p507z1.AbstractC7027o.b) r1
            L0.u r0 = p507z1.H.f86252f
            java.lang.Object r3 = p507z1.H.a(r1, r0, r3)
            goto Lab
        L74:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation"
            kotlin.jvm.internal.l.e(r1, r0)
            z1.a0 r1 = (p507z1.a0) r1
            L0.u r0 = p507z1.H.f86251e
            java.lang.Object r3 = p507z1.H.a(r1, r0, r3)
            goto Lab
        L82:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation"
            kotlin.jvm.internal.l.e(r1, r0)
            z1.b0 r1 = (p507z1.b0) r1
            L0.u r0 = p507z1.H.f86250d
            java.lang.Object r3 = p507z1.H.a(r1, r0, r3)
            goto Lab
        L90:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle"
            kotlin.jvm.internal.l.e(r1, r0)
            z1.L r1 = (p507z1.L) r1
            L0.u r0 = p507z1.H.f86255i
            java.lang.Object r3 = p507z1.H.a(r1, r0, r3)
            goto Lab
        L9e:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle"
            kotlin.jvm.internal.l.e(r1, r0)
            z1.y r1 = (p507z1.C7036y) r1
            L0.u r0 = p507z1.H.f86254h
            java.lang.Object r3 = p507z1.H.a(r1, r0, r3)
        Lab:
            int r0 = r4.f86358b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r4.f86359c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = r4.f86360d
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0, r1, r4}
            java.util.ArrayList r2 = p042bi.o.p(r2)
            return r2
        Lc2:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        Lc8:
            M0.q r4 = (M0.q) r4
            java.lang.String r2 = "$this$listSaver"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r4, r2)
            M0.v r2 = M0.r.c(r4)
            D0.c r2 = r2.f11951c
            return r2
    }
}

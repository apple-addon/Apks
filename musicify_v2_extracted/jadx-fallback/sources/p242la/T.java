package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f63735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f63736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f63738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rb.A f63739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f63740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63741g;

    public T(N8.d r1, int r2, java.lang.String r3, com.apple.android.music.mediaapi.models.internals.Relationship r4, Rb.A r5, p268mh.C5525w r6, p242la.C5328d r7) {
            r0 = this;
            r0.<init>()
            r0.f63735a = r1
            r0.f63736b = r2
            r0.f63737c = r3
            r0.f63738d = r4
            r0.f63739e = r5
            r0.f63740f = r6
            r0.f63741g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            U.d r1 = (U.InterfaceC2404d) r1
            r6 = r19
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L28
            boolean r1 = r6.j()
            if (r1 != 0) goto L24
            goto L28
        L24:
            r6.I()
            goto L9f
        L28:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "featured/FEATURED_CONTENT#"
            r1.<init>(r2)
            int r8 = r0.f63736b
            r1.append(r8)
            java.lang.String r3 = r1.toString()
            N8.d r2 = r0.f63735a
            int r4 = r0.f63736b
            java.lang.String r5 = r0.f63737c
            r7 = 0
            p242la.I.f(r2, r3, r4, r5, r6, r7)
            r1 = -672020445(0xffffffffd7f1c823, float:-5.3168377E14)
            r6.P(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r0.f63738d
            boolean r1 = r6.O(r1)
            boolean r2 = r6.e(r8)
            r1 = r1 | r2
            java.lang.String r2 = r0.f63737c
            boolean r2 = r6.O(r2)
            r1 = r1 | r2
            Rb.A r12 = r0.f63739e
            boolean r2 = r6.O(r12)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L6b
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L94
        L6b:
            la.M1 r9 = new la.M1
            la.S r13 = new la.S
            la.d r1 = r0.f63741g
            java.lang.String r11 = r0.f63737c
            r13.<init>(r1, r11, r8)
            Ta.V r14 = new Ta.V
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = r0.f63738d
            r14.<init>(r1, r8, r10)
            R4.i r15 = new R4.i
            r2 = 11
            r15.<init>(r1, r2)
            G5.f r2 = new G5.f
            r3 = 9
            r2.<init>(r1, r3)
            r16 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r6.t(r9)
            r2 = r9
        L94:
            la.M1 r2 = (p242la.M1) r2
            r6.J()
            mh.w r0 = r0.f63740f
            r1 = 0
            p242la.B1.a(r2, r0, r6, r1)
        L9f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements p308oi.r<Ck.InterfaceC1032q, java.lang.Boolean, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f80430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p337q7.k f80431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p337q7.j f80432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f80433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f80434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<V0.C2558y> f80435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f80436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f80437h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f80438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f80439k;
    public final /* synthetic */ p069d1.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f80440x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f80441y;

    public V(com.apple.android.music.mediaapi.models.MediaEntity r1, p337q7.k r2, p337q7.j r3, int r4, int r5, p308oi.a<V0.C2558y> r6, p308oi.l<? super java.lang.Integer, kotlin.Unit> r7, boolean r8, boolean r9, p308oi.a<kotlin.Unit> r10, p069d1.a r11, p308oi.a<kotlin.Unit> r12, android.content.Context r13) {
            r0 = this;
            r0.<init>()
            r0.f80430a = r1
            r0.f80431b = r2
            r0.f80432c = r3
            r0.f80433d = r4
            r0.f80434e = r5
            r0.f80435f = r6
            r0.f80436g = r7
            r0.f80437h = r8
            r0.f80438j = r9
            r0.f80439k = r10
            r0.l = r11
            r0.f80440x = r12
            r0.f80441y = r13
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(Ck.InterfaceC1032q r17, java.lang.Boolean r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r16 = this;
            r0 = r16
            r3 = r17
            Ck.q r3 = (Ck.InterfaceC1032q) r3
            r1 = r18
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r9 = r1.booleanValue()
            r14 = r19
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r1 = r20
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "$this$ReorderableItem"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = r1 & 6
            if (r2 != 0) goto L2e
            boolean r2 = r14.O(r3)
            if (r2 == 0) goto L2b
            r2 = 4
            goto L2c
        L2b:
            r2 = 2
        L2c:
            r2 = r2 | r1
            goto L2f
        L2e:
            r2 = r1
        L2f:
            r1 = r1 & 48
            if (r1 != 0) goto L3f
            boolean r1 = r14.c(r9)
            if (r1 == 0) goto L3c
            r1 = 32
            goto L3e
        L3c:
            r1 = 16
        L3e:
            r2 = r2 | r1
        L3f:
            r10 = r2
            r1 = r10 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L51
            boolean r1 = r14.j()
            if (r1 != 0) goto L4d
            goto L51
        L4d:
            r14.I()
            goto L86
        L51:
            w7.U r1 = new w7.U
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f80430a
            boolean r2 = r0.f80438j
            r8 = r4
            oi.a<kotlin.Unit> r4 = r0.f80439k
            d1.a r5 = r0.l
            oi.a<kotlin.Unit> r6 = r0.f80440x
            android.content.Context r7 = r0.f80441y
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r2 = -370081314(0xffffffffe9f101de, float:-3.6419993E25)
            r3 = 1
            H0.h r13 = H0.i.c(r2, r3, r1, r14)
            int r1 = r10 << 12
            r2 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r2
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r15 = r1 | r2
            q7.k r5 = r0.f80431b
            oi.a<V0.y> r10 = r0.f80435f
            oi.l<java.lang.Integer, kotlin.Unit> r11 = r0.f80436g
            q7.j r6 = r0.f80432c
            int r7 = r0.f80433d
            r4 = r8
            int r8 = r0.f80434e
            boolean r12 = r0.f80437h
            p453w7.W.b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L86:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

package K;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", l = {1750, 1752, 1759, 1760, 1770}, m = "invokeSuspend", v = 1)
public final class C1532f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.E0 f9661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.k f9663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC1526c f9664g;

    /* JADX INFO: renamed from: K.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", l = {1744, 1747}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Q.m.b f9665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC1526c f9667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f9668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Q.k f9669e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC1526c abstractC1526c, long j10, Q.k kVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9667c = abstractC1526c;
            this.f9668d = j10;
            this.f9669e = kVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9667c, this.f9668d, this.f9669e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Q.m.b bVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9666b;
            AbstractC1526c abstractC1526c = this.f9667c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (abstractC1526c.w2()) {
                    long j10 = W.f9555a;
                    this.f9666b = 1;
                    if (Nj.S.b(j10, this) != aVar) {
                    }
                }
                return aVar;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = this.f9665a;
                p020ai.r.b(obj);
            }
            abstractC1526c.f9594d0 = bVar;
            return Unit.f62964a;
            Q.m.b bVar2 = new Q.m.b(this.f9668d);
            this.f9665a = bVar2;
            this.f9666b = 2;
            if (this.f9669e.b(bVar2, this) != aVar) {
                bVar = bVar2;
                abstractC1526c.f9594d0 = bVar;
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1532f(O.E0 e10, long j10, Q.k kVar, AbstractC1526c abstractC1526c, Continuation<? super C1532f> continuation) {
        super(2, continuation);
        this.f9661d = e10;
        this.f9662e = j10;
        this.f9663f = kVar;
        this.f9664g = abstractC1526c;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1532f c1532f = new C1532f(this.f9661d, this.f9662e, this.f9663f, this.f9664g, continuation);
        c1532f.f9660c = obj;
        return c1532f;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1532f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        if (r10.b(r2, r17) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        if (r10.b(r3, r17) == r1) goto L40;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9659b
            r3 = 3
            r4 = 0
            K.c r5 = r0.f9664g
            r6 = 5
            r7 = 4
            r8 = 2
            r9 = 1
            Q.k r10 = r0.f9663f
            if (r2 == 0) goto L43
            if (r2 == r9) goto L39
            if (r2 == r8) goto L33
            if (r2 == r3) goto L2a
            if (r2 == r7) goto L25
            if (r2 != r6) goto L1d
            goto L25
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L25:
            p020ai.r.b(r18)
            goto Lc3
        L2a:
            java.lang.Object r2 = r0.f9660c
            Q.m$c r2 = (Q.m.c) r2
            p020ai.r.b(r18)
            goto L9c
        L33:
            boolean r2 = r0.f9658a
            p020ai.r.b(r18)
            goto L82
        L39:
            java.lang.Object r2 = r0.f9660c
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            p020ai.r.b(r18)
            r9 = r18
            goto L68
        L43:
            p020ai.r.b(r18)
            java.lang.Object r2 = r0.f9660c
            Nj.G r2 = (Nj.G) r2
            K.f$a r11 = new K.f$a
            K.c r12 = r0.f9664g
            long r13 = r0.f9662e
            Q.k r15 = r0.f9663f
            r16 = 0
            r11.<init>(r12, r13, r15, r16)
            Nj.J0 r2 = Nj.C1699g.c(r2, r4, r4, r11, r3)
            r0.f9660c = r2
            r0.f9659b = r9
            O.E0 r9 = r0.f9661d
            java.lang.Object r9 = r9.m0(r0)
            if (r9 != r1) goto L68
            goto Lc2
        L68:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            boolean r11 = r2.isActive()
            if (r11 == 0) goto La7
            r0.f9660c = r4
            r0.f9658a = r9
            r0.f9659b = r8
            java.lang.Object r2 = Nj.C1727u0.g(r2, r0)
            if (r2 != r1) goto L81
            goto Lc2
        L81:
            r2 = r9
        L82:
            if (r2 == 0) goto Lc3
            Q.m$b r2 = new Q.m$b
            long r8 = r0.f9662e
            r2.<init>(r8)
            Q.m$c r6 = new Q.m$c
            r6.<init>(r2)
            r0.f9660c = r6
            r0.f9659b = r3
            java.lang.Object r2 = r10.b(r2, r0)
            if (r2 != r1) goto L9b
            goto Lc2
        L9b:
            r2 = r6
        L9c:
            r0.f9660c = r4
            r0.f9659b = r7
            java.lang.Object r0 = r10.b(r2, r0)
            if (r0 != r1) goto Lc3
            goto Lc2
        La7:
            Q.m$b r2 = r5.f9594d0
            if (r2 == 0) goto Lc3
            if (r9 == 0) goto Lb3
            Q.m$c r3 = new Q.m$c
            r3.<init>(r2)
            goto Lb8
        Lb3:
            Q.m$a r3 = new Q.m$a
            r3.<init>(r2)
        Lb8:
            r0.f9660c = r4
            r0.f9659b = r6
            java.lang.Object r0 = r10.b(r3, r0)
            if (r0 != r1) goto Lc3
        Lc2:
            return r1
        Lc3:
            r5.f9594d0 = r4
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K.C1532f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package I;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: I.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", l = {BR.statusBarHeight}, m = "invokeSuspend", v = 1)
public final class C1237f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.j f6744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f6746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pj.h<Object> f6747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1231c<Object, Object> f6748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f6749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f6750g;

    /* JADX INFO: renamed from: I.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", l = {BR.subtitleVisibility}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f6752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1231c<Object, Object> f6753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f6754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f6755e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, C1231c c1231c, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
            super(2, continuation);
            this.f6752b = obj;
            this.f6753c = c1231c;
            this.f6754d = interfaceC7000t0;
            this.f6755e = interfaceC7000t1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6752b, this.f6753c, this.f6754d, this.f6755e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f6751a;
            C1231c<Object, Object> c1231c = this.f6753c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (!kotlin.jvm.internal.l.c(this.f6752b, c1231c.f6719e.getValue())) {
                    C1250l0<Float> c1250l0 = C1239g.f6765a;
                    InterfaceC1249l interfaceC1249l = (InterfaceC1249l) this.f6754d.getValue();
                    this.f6751a = 1;
                    aVar = this;
                    if (C1231c.c(this.f6753c, this.f6752b, interfaceC1249l, null, aVar, 12) == aVar2) {
                        return aVar2;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            aVar = this;
            C1250l0<Float> c1250l1 = C1239g.f6765a;
            p308oi.l lVar = (p308oi.l) aVar.f6755e.getValue();
            if (lVar != null) {
                lVar.invoke(c1231c.d());
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1237f(Pj.h hVar, C1231c c1231c, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
        super(2, continuation);
        this.f6747d = hVar;
        this.f6748e = c1231c;
        this.f6749f = interfaceC7000t0;
        this.f6750g = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1237f c1237f = new C1237f(this.f6747d, this.f6748e, this.f6749f, this.f6750g, continuation);
        c1237f.f6746c = obj;
        return c1237f;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1237f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0035
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f6745b
            Pj.h<java.lang.Object> r2 = r12.f6747d
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            Pj.j r1 = r12.f6744a
            java.lang.Object r4 = r12.f6746c
            Nj.G r4 = (Nj.G) r4
            p020ai.r.b(r13)
            goto L36
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1d:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f6746c
            Nj.G r13 = (Nj.G) r13
            Pj.j r1 = r2.iterator()
            r4 = r13
        L29:
            r12.f6746c = r4
            r12.f6744a = r1
            r12.f6745b = r3
            java.lang.Object r13 = r1.a(r12)
            if (r13 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L61
            java.lang.Object r13 = r1.next()
            java.lang.Object r5 = r2.B()
            java.lang.Object r5 = Pj.l.b(r5)
            if (r5 != 0) goto L4e
            r7 = r13
            goto L4f
        L4e:
            r7 = r5
        L4f:
            I.f$a r6 = new I.f$a
            z0.t0 r10 = r12.f6750g
            z0.t0 r9 = r12.f6749f
            I.c<java.lang.Object, java.lang.Object> r8 = r12.f6748e
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r13 = 3
            r5 = 0
            Nj.C1699g.c(r4, r5, r5, r6, r13)
            goto L29
        L61:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: I.C1237f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

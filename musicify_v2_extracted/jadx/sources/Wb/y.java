package Wb;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2", f = "SwipeActionsState.kt", l = {BR.tileTitle}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f24976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f24978e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2$job$1", f = "SwipeActionsState.kt", l = {BR.subtitleResId, BR.symbolImageRes}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A f24980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f24981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f24982d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(A a10, float f10, float f11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24980b = a10;
            this.f24981c = f10;
            this.f24982d = f11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f24980b, this.f24981c, this.f24982d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (I.C1231c.c(r5, r6, r7, r8, r11, 4) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f24979a
                r2 = 2
                r3 = 1
                Wb.A r4 = r11.f24980b
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r12)
                goto L5a
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                goto L37
            L1e:
                p020ai.r.b(r12)
                I.c<java.lang.Float, I.o> r12 = r4.l
                z0.z0 r1 = r4.f24848e
                float r1 = r1.a()
                java.lang.Float r5 = new java.lang.Float
                r5.<init>(r1)
                r11.f24979a = r3
                java.lang.Object r12 = r12.e(r5, r11)
                if (r12 != r0) goto L37
                goto L59
            L37:
                I.c<java.lang.Float, I.o> r5 = r4.l
                java.lang.Float r6 = new java.lang.Float
                float r12 = r11.f24981c
                r6.<init>(r12)
                r12 = 0
                r1 = 0
                float r3 = r11.f24982d
                r7 = 5
                I.l0 r7 = I.C1251m.e(r12, r3, r1, r7)
                G7.f r8 = new G7.f
                r12 = 1
                r8.<init>(r4, r12)
                r11.f24979a = r2
                r10 = 4
                r9 = r11
                java.lang.Object r11 = I.C1231c.c(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L5a
            L59:
                return r0
            L5a:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.y.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(A a10, float f10, float f11, Continuation<? super y> continuation) {
        super(2, continuation);
        this.f24976c = a10;
        this.f24977d = f10;
        this.f24978e = f11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        y yVar = new y(this.f24976c, this.f24977d, this.f24978e, continuation);
        yVar.f24975b = obj;
        return yVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((y) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC1721r0 interfaceC1721r0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f24974a;
        A a10 = this.f24976c;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1721r0 = (InterfaceC1721r0) this.f24975b;
            try {
                p020ai.r.b(obj);
                if (a10.f24855m == interfaceC1721r0) {
                    a10.f24855m = null;
                }
                if (interfaceC1721r0.e0()) {
                    throw new CancellationException("animateTo(): swipe animation interrupted");
                }
                return Unit.f62964a;
            } catch (Throwable th3) {
                th2 = th3;
                if (a10.f24855m == interfaceC1721r0) {
                    a10.f24855m = null;
                }
                throw th2;
            }
        }
        p020ai.r.b(obj);
        J0 j0C = C1699g.c((G) this.f24975b, null, null, new a(a10, this.f24977d, this.f24978e, null), 3);
        a10.f24855m = j0C;
        try {
            this.f24975b = j0C;
            this.f24974a = 1;
            if (j0C.L(this) == aVar) {
                return aVar;
            }
            interfaceC1721r0 = j0C;
            if (a10.f24855m == interfaceC1721r0) {
                a10.f24855m = null;
            }
            if (interfaceC1721r0.e0()) {
                return Unit.f62964a;
            }
            throw new CancellationException("animateTo(): swipe animation interrupted");
        } catch (Throwable th4) {
            th2 = th4;
            interfaceC1721r0 = j0C;
            if (a10.f24855m == interfaceC1721r0) {
                a10.f24855m = null;
            }
            throw th2;
        }
    }
}

package Wb;

import Nj.G;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1", f = "SwipeActionsContainer.kt", l = {88, 88}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f24932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f24934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<C2667a> f24935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<C2667a> f24936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f24938g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1$1$1", f = "SwipeActionsContainer.kt", l = {90}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A f24940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ s f24941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f24942d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, s sVar, A a10, Continuation continuation) {
            super(2, continuation);
            this.f24940b = a10;
            this.f24941c = sVar;
            this.f24942d = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f24942d, this.f24941c, this.f24940b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24939a;
            A a10 = this.f24940b;
            int i11 = this.f24942d;
            s sVar = this.f24941c;
            C0 c10 = a10.f24854k;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f24939a = 1;
                    if (a10.h(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                c10.setValue(null);
                sVar.a(i11);
                return Unit.f62964a;
            } catch (Throwable th2) {
                c10.setValue(null);
                sVar.a(i11);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(A a10, List<C2667a> list, List<C2667a> list2, int i10, s sVar, Continuation<? super o> continuation) {
        super(2, continuation);
        this.f24934c = a10;
        this.f24935d = list;
        this.f24936e = list2;
        this.f24937f = i10;
        this.f24938g = sVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o(this.f24934c, this.f24935d, this.f24936e, this.f24937f, this.f24938g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (Nj.C1699g.f(r1, r2, r9) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f24933b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1b
            if (r1 == r2) goto L14
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L14:
            java.lang.Throwable r9 = r9.f24932a
            p020ai.r.b(r10)
            goto L88
        L1b:
            p020ai.r.b(r10)
            goto L89
        L20:
            p020ai.r.b(r10)
            Wb.A r10 = r9.f24934c
            z0.C0 r1 = r10.f24854k
            java.lang.Object r1 = r1.getValue()
            Wb.C r1 = (Wb.C) r1
            if (r1 == 0) goto L89
            java.lang.String r4 = "startActions"
            java.util.List<Wb.a> r5 = r9.f24935d
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "endActions"
            java.util.List<Wb.a> r6 = r9.f24936e
            kotlin.jvm.internal.l.g(r6, r4)
            Wb.C r4 = Wb.C.Start
            if (r1 != r4) goto L42
            goto L43
        L42:
            r5 = r6
        L43:
            r1.toString()
            int r6 = r9.f24937f
            Wb.s r7 = r9.f24938g
            r8 = 0
            if (r1 != r4) goto L54
            java.lang.Object r1 = p042bi.v.d0(r5)     // Catch: java.lang.Throwable -> L63
        L51:
            Wb.a r1 = (Wb.C2667a) r1     // Catch: java.lang.Throwable -> L63
            goto L59
        L54:
            java.lang.Object r1 = p042bi.v.m0(r5)     // Catch: java.lang.Throwable -> L63
            goto L51
        L59:
            if (r1 == 0) goto L65
            com.apple.android.music.player.j r1 = r1.f24861c     // Catch: java.lang.Throwable -> L63
            if (r1 == 0) goto L65
            r1.invoke()     // Catch: java.lang.Throwable -> L63
            goto L65
        L63:
            r1 = move-exception
            goto L75
        L65:
            Nj.C0 r1 = Nj.C0.f13560a
            Wb.o$a r2 = new Wb.o$a
            r2.<init>(r6, r7, r10, r8)
            r9.f24933b = r3
            java.lang.Object r9 = Nj.C1699g.f(r1, r2, r9)
            if (r9 != r0) goto L89
            goto L86
        L75:
            Nj.C0 r3 = Nj.C0.f13560a
            Wb.o$a r4 = new Wb.o$a
            r4.<init>(r6, r7, r10, r8)
            r9.f24932a = r1
            r9.f24933b = r2
            java.lang.Object r9 = Nj.C1699g.f(r3, r4, r9)
            if (r9 != r0) goto L87
        L86:
            return r0
        L87:
            r9 = r1
        L88:
            throw r9
        L89:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

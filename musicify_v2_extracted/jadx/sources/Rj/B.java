package Rj;

import Qj.InterfaceC1833h;
import Uj.C;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B<T> implements InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f18455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f18457c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {BR.isButtonEnabled}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f18459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<T> f18460c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18460c = interfaceC1833h;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f18460c, continuation);
            aVar.f18459b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create(obj, continuation)).invokeSuspend(Unit.f62964a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to Rj.B$a for r3v4 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f18458a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f18459b
                r3.f18458a = r2
                Qj.h<T> r1 = r3.f18460c
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: Rj.B.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public B(InterfaceC1833h<? super T> interfaceC1833h, p108ei.e eVar) {
        this.f18455a = eVar;
        this.f18456b = C.b(eVar);
        this.f18457c = new a(interfaceC1833h, null);
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objD = E5.c.d(this.f18455a, t9, this.f18456b, this.f18457c, continuation);
        return objD == p129fi.a.COROUTINE_SUSPENDED ? objD : Unit.f62964a;
    }
}

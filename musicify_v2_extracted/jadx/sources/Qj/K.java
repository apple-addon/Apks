package Qj;

import Nj.C1727u0;
import Rj.C2043a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f15983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15984b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {120}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15986b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public L f15988d;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15985a = obj;
            this.f15986b |= Integer.MIN_VALUE;
            return K.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K(InterfaceC1832g interfaceC1832g, p308oi.p pVar) {
        this.f15983a = interfaceC1832g;
        this.f15984b = (p150gi.i) pVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        a aVar;
        L l;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15986b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15986b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f15985a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15986b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            InterfaceC1832g interfaceC1832g = this.f15983a;
            L l10 = new L(interfaceC1833h, this.f15984b);
            try {
                aVar.f15988d = l10;
                aVar.f15986b = 1;
                if (interfaceC1832g.collect(l10, aVar) == aVar2) {
                    return aVar2;
                }
            } catch (C2043a e10) {
                e = e10;
                l = l10;
                if (e.f18461a == l) {
                    throw e;
                }
                C1727u0.i(aVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l = aVar.f15988d;
            try {
                p020ai.r.b(obj);
            } catch (C2043a e11) {
                e = e11;
                if (e.f18461a == l) {
                    throw e;
                }
                C1727u0.i(aVar.getContext());
            }
        }
        return Unit.f62964a;
    }
}

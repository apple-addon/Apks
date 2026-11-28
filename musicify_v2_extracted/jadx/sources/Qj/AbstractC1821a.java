package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1821a<T> implements InterfaceC1832g<T> {

    /* JADX INFO: renamed from: Qj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {BR.isFloatingSearchBarHidden}, m = "collect")
    public static final class C0173a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rj.w f16055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f16056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC1821a<T> f16057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16058d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0173a(AbstractC1821a<T> abstractC1821a, Continuation<? super C0173a> continuation) {
            super(continuation);
            this.f16057c = abstractC1821a;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16056b = obj;
            this.f16058d |= Integer.MIN_VALUE;
            return this.f16057c.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [gi.i, oi.p] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation) throws Throwable {
        C0173a c0173a;
        Rj.w wVar;
        if (continuation instanceof C0173a) {
            c0173a = (C0173a) continuation;
            int i10 = c0173a.f16058d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0173a.f16058d = i10 - Integer.MIN_VALUE;
            } else {
                c0173a = new C0173a(this, continuation);
            }
        } else {
            c0173a = new C0173a(this, continuation);
        }
        Object obj = c0173a.f16056b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c0173a.f16058d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = c0173a.f16055a;
            try {
                p020ai.r.b(obj);
                wVar.releaseIntercepted();
                return Unit.f62964a;
            } catch (Throwable th2) {
                th = th2;
                wVar.releaseIntercepted();
                throw th;
            }
        }
        p020ai.r.b(obj);
        Rj.w wVar2 = new Rj.w(interfaceC1833h, c0173a.getContext());
        try {
            c0173a.f16055a = wVar2;
            c0173a.f16058d = 1;
            try {
                Object objInvoke = ((m0) this).f16139a.invoke(wVar2, c0173a);
                if (objInvoke != obj2) {
                    objInvoke = Unit.f62964a;
                }
                if (objInvoke == obj2) {
                    return obj2;
                }
                wVar = wVar2;
                wVar.releaseIntercepted();
                return Unit.f62964a;
            } catch (Throwable th3) {
                th = th3;
                wVar = wVar2;
                wVar.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}

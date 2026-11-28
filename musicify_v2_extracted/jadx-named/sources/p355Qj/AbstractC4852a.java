package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5508w;

/* JADX INFO: renamed from: Qj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4852a<T> implements InterfaceC4864g<T> {

    /* JADX INFO: renamed from: Qj.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.AbstractFlow", m24904f = "Flow.kt", m24905l = {C13449BR.isFloatingSearchBarHidden}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C5508w f16254a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16255b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC4852a<T> f16256c;

        /* JADX INFO: renamed from: d */
        public int f16257d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4852a<T> abstractC4852a, Continuation<? super a> continuation) {
            super(continuation);
            this.f16256c = abstractC4852a;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16255b = obj;
            this.f16257d |= Integer.MIN_VALUE;
            return this.f16256c.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [gi.i, oi.p] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        C5508w c5508w;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16257d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16257d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16255b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16257d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5508w = aVar.f16254a;
            try {
                C8541r.m11034b(obj);
                c5508w.releaseIntercepted();
                return Unit.f64582a;
            } catch (Throwable th2) {
                th = th2;
                c5508w.releaseIntercepted();
                throw th;
            }
        }
        C8541r.m11034b(obj);
        C5508w c5508w2 = new C5508w(interfaceC4866h, aVar.getContext());
        try {
            aVar.f16254a = c5508w2;
            aVar.f16257d = 1;
            try {
                Object objInvoke = ((C4877m0) this).f16338a.invoke(c5508w2, aVar);
                if (objInvoke != obj2) {
                    objInvoke = Unit.f64582a;
                }
                if (objInvoke == obj2) {
                    return obj2;
                }
                c5508w = c5508w2;
                c5508w.releaseIntercepted();
                return Unit.f64582a;
            } catch (Throwable th3) {
                th = th3;
                c5508w = c5508w2;
                c5508w.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}

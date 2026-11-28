package E7;

import Qj.InterfaceC1833h;
import T4.c0;
import T4.e0;
import T4.l0;
import T4.m0;
import T4.y0;
import androidx.paging.F;
import androidx.paging.W;
import androidx.paging.i0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f3228a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$$inlined$map$1$2", f = "CollectionTrackListHelper.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f3229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3230b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f3229a = obj;
            this.f3230b |= Integer.MIN_VALUE;
            return k.this.emit(null, this);
        }
    }

    public k(InterfaceC1833h interfaceC1833h) {
        this.f3228a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f3230b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f3230b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f3229a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f3230b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            W w = (W) obj;
            n nVar = new n(2, null);
            kotlin.jvm.internal.l.g(w, "<this>");
            e0 e0Var = new e0(w.f32638a, nVar);
            F.c uiReceiver = w.f32639b;
            kotlin.jvm.internal.l.g(uiReceiver, "uiReceiver");
            F.b hintReceiver = w.f32640c;
            kotlin.jvm.internal.l.g(hintReceiver, "hintReceiver");
            c0 cachedPageEvent = c0.f20948a;
            kotlin.jvm.internal.l.g(cachedPageEvent, "cachedPageEvent");
            o oVar = new o(3, null);
            y0 terminalSeparatorType = y0.FULLY_COMPLETE;
            kotlin.jvm.internal.l.g(terminalSeparatorType, "terminalSeparatorType");
            W w10 = new W(new l0(e0Var, new i0(terminalSeparatorType, new m0(oVar, null))), uiReceiver, hintReceiver, cachedPageEvent);
            aVar.f3230b = 1;
            if (this.f3228a.emit(w10, aVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj2);
        }
        return Unit.f62964a;
    }
}

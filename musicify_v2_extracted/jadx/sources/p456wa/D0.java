package p456wa;

import Qj.InterfaceC1833h;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D0<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f81876a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1$invokeSuspend$$inlined$filter$1$2", f = "ReplayUtil.kt", l = {50}, m = "emit")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f81877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f81878b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f81877a = obj;
            this.f81878b |= Integer.MIN_VALUE;
            return D0.this.emit(null, this);
        }
    }

    public D0(InterfaceC1833h interfaceC1833h) {
        this.f81876a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f81878b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f81878b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f81877a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f81878b;
        if (i11 == 0) {
            r.b(obj2);
            if (!Float.isNaN(((Number) ((Pair) obj).component1()).floatValue())) {
                aVar.f81878b = 1;
                if (this.f81876a.emit(obj, aVar) == aVar2) {
                    return aVar2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj2);
        }
        return Unit.f62964a;
    }
}

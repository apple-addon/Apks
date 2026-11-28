package Rb;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f16974a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1$1$invokeSuspend$$inlined$filter$1$2", f = "Utils.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16976b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16975a = obj;
            this.f16976b |= Integer.MIN_VALUE;
            return E.this.emit(null, this);
        }
    }

    public E(InterfaceC1833h interfaceC1833h) {
        this.f16974a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16976b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16976b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f16975a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16976b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED) {
                aVar.f16976b = 1;
                if (this.f16974a.emit(obj, aVar) == aVar2) {
                    return aVar2;
                }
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

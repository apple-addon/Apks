package Xa;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f26175a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$1$invokeSuspend$$inlined$filter$1$2", f = "SocialProfileCache.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f26176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26177b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f26176a = obj;
            this.f26177b |= Integer.MIN_VALUE;
            return r.this.emit(null, this);
        }
    }

    public r(InterfaceC1833h interfaceC1833h) {
        this.f26175a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f26177b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f26177b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f26176a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f26177b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE) {
                aVar.f26177b = 1;
                if (this.f26175a.emit(obj, aVar) == aVar2) {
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

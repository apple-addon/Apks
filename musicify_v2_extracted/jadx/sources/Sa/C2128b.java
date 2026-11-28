package Sa;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sa.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2128b<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f19258a;

    /* JADX INFO: renamed from: Sa.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$3$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f19259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19260b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f19259a = obj;
            this.f19260b |= Integer.MIN_VALUE;
            return C2128b.this.emit(null, this);
        }
    }

    public C2128b(InterfaceC1833h interfaceC1833h) {
        this.f19258a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f19260b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f19260b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f19259a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f19260b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED) {
                aVar.f19260b = 1;
                if (this.f19258a.emit(obj, aVar) == aVar2) {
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

package Sa;

import Qj.InterfaceC1833h;
import com.apple.android.music.model.subscription.MusicStatus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sa.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2127a<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f19251a;

    /* JADX INFO: renamed from: Sa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$1$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {50}, m = "emit")
    public static final class C0199a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f19252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19253b;

        public C0199a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f19252a = obj;
            this.f19253b |= Integer.MIN_VALUE;
            return C2127a.this.emit(null, this);
        }
    }

    public C2127a(InterfaceC1833h interfaceC1833h) {
        this.f19251a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        C0199a c0199a;
        if (continuation instanceof C0199a) {
            c0199a = (C0199a) continuation;
            int i10 = c0199a.f19253b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0199a.f19253b = i10 - Integer.MIN_VALUE;
            } else {
                c0199a = new C0199a(continuation);
            }
        } else {
            c0199a = new C0199a(continuation);
        }
        Object obj2 = c0199a.f19252a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c0199a.f19253b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            if (((MusicStatus) obj) == MusicStatus.DISABLED) {
                c0199a.f19253b = 1;
                if (this.f19251a.emit(obj, c0199a) == aVar) {
                    return aVar;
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

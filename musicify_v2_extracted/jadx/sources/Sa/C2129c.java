package Sa;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sa.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2129c<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f19265a;

    /* JADX INFO: renamed from: Sa.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$3$invokeSuspend$$inlined$filter$2$2", f = "AccountSettingsSubscriptionViewModel.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f19266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f19267b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f19266a = obj;
            this.f19267b |= Integer.MIN_VALUE;
            return C2129c.this.emit(null, this);
        }
    }

    public C2129c(InterfaceC1833h interfaceC1833h) {
        this.f19265a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f19267b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f19267b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f19266a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f19267b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            Object obj3 = ((P9.a) obj).f15328b;
            P9.i iVar = obj3 instanceof P9.i ? (P9.i) obj3 : null;
            if (iVar != null && iVar.f15357b) {
                aVar.f19267b = 1;
                if (this.f19265a.emit(obj, aVar) == aVar2) {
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

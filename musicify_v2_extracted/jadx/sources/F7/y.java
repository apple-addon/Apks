package F7;

import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$attributesRefresher$1", f = "CollectionLibraryStateMachine.kt", l = {115}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.l<Continuation<? super LibraryAttributes>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f4045b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(x xVar, Continuation<? super y> continuation) {
        super(1, continuation);
        this.f4045b = xVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new y(this.f4045b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super LibraryAttributes> continuation) {
        return ((y) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f4044a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        BaseCollectionViewModel baseCollectionViewModel = this.f4045b.f4027b;
        this.f4044a = 1;
        Object objFetchLibraryAttributesFromSource = baseCollectionViewModel.fetchLibraryAttributesFromSource(this);
        return objFetchLibraryAttributesFromSource == aVar ? aVar : objFetchLibraryAttributesFromSource;
    }
}

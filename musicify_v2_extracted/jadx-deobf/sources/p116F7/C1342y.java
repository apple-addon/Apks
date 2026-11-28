package p116F7;

import ai.C8541r;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: F7.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$attributesRefresher$1", m24904f = "CollectionLibraryStateMachine.kt", m24905l = {115}, m24906m = "invokeSuspend")
public final class C1342y extends AbstractC18781i implements InterfaceC21233l<Continuation<? super LibraryAttributes>, Object> {

    /* JADX INFO: renamed from: a */
    public int f4058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1341x f4059b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1342y(C1341x c1341x, Continuation<? super C1342y> continuation) {
        super(1, continuation);
        this.f4059b = c1341x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1342y(this.f4059b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super LibraryAttributes> continuation) {
        return ((C1342y) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f4058a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        BaseCollectionViewModel baseCollectionViewModel = this.f4059b.f4040b;
        this.f4058a = 1;
        Object objFetchLibraryAttributesFromSource = baseCollectionViewModel.fetchLibraryAttributesFromSource(this);
        return objFetchLibraryAttributesFromSource == enumC18475a ? enumC18475a : objFetchLibraryAttributesFromSource;
    }
}

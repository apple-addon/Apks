package p712ja;

import ai.C8541r;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager$getDisplayedLibrarySectionsBlocking$1", m24904f = "LibraryPreferencesManager.kt", m24905l = {697}, m24906m = "invokeSuspend")
public final class C19429e0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends LibrarySections>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62381a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryState f62382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19429e0(LibraryState libraryState, Continuation<? super C19429e0> continuation) {
        super(2, continuation);
        this.f62382b = libraryState;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19429e0(this.f62382b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends LibrarySections>> continuation) {
        return ((C19429e0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62381a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19412Y c19412y = C19412Y.f62180a;
        this.f62381a = 1;
        Object objM25758i = c19412y.m25758i(this.f62382b, this);
        return objM25758i == enumC18475a ? enumC18475a : objM25758i;
    }
}

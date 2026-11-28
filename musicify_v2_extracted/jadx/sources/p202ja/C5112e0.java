package p202ja;

import Nj.G;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$getDisplayedLibrarySectionsBlocking$1", f = "LibraryPreferencesManager.kt", l = {697}, m = "invokeSuspend")
public final class C5112e0 extends i implements p<G, Continuation<? super List<? extends LibrarySections>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryState f60799b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5112e0(LibraryState libraryState, Continuation<? super C5112e0> continuation) {
        super(2, continuation);
        this.f60799b = libraryState;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5112e0(this.f60799b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super List<? extends LibrarySections>> continuation) {
        return ((C5112e0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60798a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        Y y10 = Y.f60604a;
        this.f60798a = 1;
        Object objI = y10.i(this.f60799b, this);
        return objI == aVar ? aVar : objI;
    }
}

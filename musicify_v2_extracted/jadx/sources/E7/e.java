package E7;

import Nj.G;
import Nj.S0;
import Qj.InterfaceC1832g;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver$populateLibraryArtwork$urls$1", f = "CollectionArtworkResolver.kt", l = {BR.showBottomMargin}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<G, Continuation<? super String[]>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MutableLiveData<String[]> f3216b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionArtworkResolver$populateLibraryArtwork$urls$1$1", f = "CollectionArtworkResolver.kt", l = {BR.showButton}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super String[]>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MutableLiveData<String[]> f3218b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MutableLiveData<String[]> mutableLiveData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3218b = mutableLiveData;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f3218b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super String[]> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f3217a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            InterfaceC1832g interfaceC1832gA = C2916n.a(this.f3218b);
            this.f3217a = 1;
            Object objV = Q0.v(interfaceC1832gA, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MutableLiveData<String[]> mutableLiveData, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f3216b = mutableLiveData;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f3216b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String[]> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3215a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        a aVar2 = new a(this.f3216b, null);
        this.f3215a = 1;
        Object objD = S0.d(10000L, aVar2, this);
        return objD == aVar ? aVar : objD;
    }
}

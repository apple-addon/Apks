package T4;

import Qj.C1846v;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import androidx.paging.C2952z;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2356f<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f20981a;

    /* JADX INFO: renamed from: T4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2", f = "CachedPagingData.kt", l = {BR.isExplicit}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f20982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20983b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f20982a = obj;
            this.f20983b |= Integer.MIN_VALUE;
            return C2356f.this.emit(null, this);
        }
    }

    public C2356f(InterfaceC1833h interfaceC1833h) {
        this.f20981a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f20983b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f20983b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f20982a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f20983b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            G g10 = (G) obj;
            C1846v c1846v = new C1846v(new C1849y(g10.f20850b.f32714e, new E(g10, null)), new F(g10, null));
            androidx.paging.W<T> w = g10.f20849a;
            androidx.paging.W w10 = new androidx.paging.W(c1846v, w.f32639b, w.f32640c, new C2952z(g10));
            aVar.f20983b = 1;
            if (this.f20981a.emit(w10, aVar) == aVar2) {
                return aVar2;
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

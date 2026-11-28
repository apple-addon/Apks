package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC1832g<C2374y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.D f20875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20876b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f20877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f20878b;

        /* JADX INFO: renamed from: T4.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$5$$inlined$map$1$2", f = "PageFetcherSnapshot.kt", l = {BR.isExplicit}, m = "emit")
        public static final class C0210a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f20879a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f20880b;

            public C0210a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f20879a = obj;
                this.f20880b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h, int i10) {
            this.f20877a = interfaceC1833h;
            this.f20878b = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0210a c0210a;
            if (continuation instanceof C0210a) {
                c0210a = (C0210a) continuation;
                int i10 = c0210a.f20880b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0210a.f20880b = i10 - Integer.MIN_VALUE;
                } else {
                    c0210a = new C0210a(continuation);
                }
            } else {
                c0210a = new C0210a(continuation);
            }
            Object obj2 = c0210a.f20879a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0210a.f20880b;
            if (i11 == 0) {
                p020ai.r.b(obj2);
                C2374y c2374y = new C2374y(this.f20878b, (androidx.paging.o0) obj);
                c0210a.f20880b = 1;
                if (this.f20877a.emit(c2374y, c0210a) == aVar) {
                    return aVar;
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

    public O(Qj.D d10, int i10) {
        this.f20875a = d10;
        this.f20876b = i10;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super C2374y> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f20875a.collect(new a(interfaceC1833h, this.f20876b), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}

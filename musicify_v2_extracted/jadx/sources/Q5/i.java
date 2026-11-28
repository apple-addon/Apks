package Q5;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rj.n;
import S5.p;
import android.content.Context;
import android.net.ConnectivityManager;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<R5.f> f15682a;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC1832g<Q5.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g[] f15683a;

        /* JADX INFO: renamed from: Q5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0168a implements p308oi.a<Q5.b[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g[] f15684a;

            public C0168a(InterfaceC1832g[] interfaceC1832gArr) {
                this.f15684a = interfaceC1832gArr;
            }

            @Override // p308oi.a
            public final Q5.b[] invoke() {
                return new Q5.b[this.f15684a.length];
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", l = {BR.menuAction}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements q<InterfaceC1833h<? super Q5.b>, Q5.b[], Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ InterfaceC1833h f15686b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object[] f15687c;

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super Q5.b> interfaceC1833h, Q5.b[] bVarArr, Continuation<? super Unit> continuation) {
                b bVar = new b(3, continuation);
                bVar.f15686b = interfaceC1833h;
                bVar.f15687c = bVarArr;
                return bVar.invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Q5.b bVar;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f15685a;
                if (i10 == 0) {
                    r.b(obj);
                    InterfaceC1833h interfaceC1833h = this.f15686b;
                    Q5.b[] bVarArr = (Q5.b[]) this.f15687c;
                    int length = bVarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            bVar = null;
                            break;
                        }
                        bVar = bVarArr[i11];
                        if (!l.c(bVar, Q5.b.a.f15658a)) {
                            break;
                        }
                        i11++;
                    }
                    if (bVar == null) {
                        bVar = Q5.b.a.f15658a;
                    }
                    this.f15685a = 1;
                    if (interfaceC1833h.emit(bVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public a(InterfaceC1832g[] interfaceC1832gArr) {
            this.f15683a = interfaceC1832gArr;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Q5.b> interfaceC1833h, Continuation continuation) {
            InterfaceC1832g[] interfaceC1832gArr = this.f15683a;
            Object objA = n.a(interfaceC1833h, continuation, new C0168a(interfaceC1832gArr), new b(3, null), interfaceC1832gArr);
            return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
        }
    }

    public i(p trackers) {
        l.g(trackers, "trackers");
        R5.d dVar = new R5.d(trackers.f19142b);
        R5.e eVar = new R5.e(trackers.f19143c);
        R5.k kVar = new R5.k(trackers.f19145e);
        S5.i<f> iVar = trackers.f19144d;
        R5.g gVar = new R5.g(iVar);
        R5.j jVar = new R5.j(iVar);
        R5.i iVar2 = new R5.i(iVar);
        R5.h hVar = new R5.h(iVar);
        int i10 = k.f15694a;
        Context context = trackers.f19141a;
        l.g(context, "context");
        Object systemService = context.getSystemService("connectivity");
        l.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f15682a = p042bi.n.P(new R5.f[]{dVar, eVar, kVar, gVar, jVar, iVar2, hVar, new e((ConnectivityManager) systemService)});
    }
}

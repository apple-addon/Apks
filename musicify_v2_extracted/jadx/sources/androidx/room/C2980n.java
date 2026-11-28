package androidx.room;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.o0;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.room.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2980n implements InterfaceC1832g<Set<? extends String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f33768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f33769b;

    /* JADX INFO: renamed from: androidx.room.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f33770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String[] f33771b;

        /* JADX INFO: renamed from: androidx.room.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", f = "MultiInstanceInvalidationClient.android.kt", l = {BR.isMadeForYou}, m = "emit")
        public static final class C0403a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f33772a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33773b;

            public C0403a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f33772a = obj;
                this.f33773b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h, String[] strArr) {
            this.f33770a = interfaceC1833h;
            this.f33771b = strArr;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0403a c0403a;
            if (continuation instanceof C0403a) {
                c0403a = (C0403a) continuation;
                int i10 = c0403a.f33773b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0403a.f33773b = i10 - Integer.MIN_VALUE;
                } else {
                    c0403a = new C0403a(continuation);
                }
            } else {
                c0403a = new C0403a(continuation);
            }
            Object obj2 = c0403a.f33772a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0403a.f33773b;
            if (i11 == 0) {
                p020ai.r.b(obj2);
                Set set = (Set) obj;
                p064ci.i iVar = new p064ci.i();
                for (String str : this.f33771b) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        if (Gj.w.y(str, (String) it.next(), true)) {
                            iVar.add(str);
                        }
                    }
                }
                p064ci.i iVarE = G.b.e(iVar);
                if (iVarE.f37345a.isEmpty()) {
                    iVarE = null;
                }
                if (iVarE != null) {
                    c0403a.f33773b = 1;
                    if (this.f33770a.emit(iVarE, c0403a) == aVar) {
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

    public C2980n(o0 o0Var, String[] strArr) {
        this.f33768a = o0Var;
        this.f33769b = strArr;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Set<? extends String>> interfaceC1833h, Continuation continuation) throws Throwable {
        a aVar = new a(interfaceC1833h, this.f33769b);
        o0 o0Var = this.f33768a;
        o0Var.getClass();
        p129fi.a aVarL = o0.l(o0Var, aVar, continuation);
        return aVarL == p129fi.a.COROUTINE_SUSPENDED ? aVarL : Unit.f62964a;
    }
}

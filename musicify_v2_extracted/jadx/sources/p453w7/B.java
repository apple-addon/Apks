package p453w7;

import Nj.G;
import U.InterfaceC2412l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.v;
import p069d1.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.r;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$MainSheetView$reorderableLazyListState$1$1", f = "PlaylistEditMainSheetView.kt", l = {}, m = "invokeSuspend")
public final class B extends i implements r<G, InterfaceC2412l, InterfaceC2412l, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ InterfaceC2412l f80350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC2412l f80351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<Integer, Integer, Unit> f80352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f80353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<List<Integer>> f80354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public B(p<? super Integer, ? super Integer, Unit> pVar, a aVar, InterfaceC7000t0<List<Integer>> interfaceC7000t0, Continuation<? super B> continuation) {
        super(4, continuation);
        this.f80352c = pVar;
        this.f80353d = aVar;
        this.f80354e = interfaceC7000t0;
    }

    @Override // p308oi.r
    public final Object invoke(G g10, InterfaceC2412l interfaceC2412l, InterfaceC2412l interfaceC2412l2, Continuation<? super Unit> continuation) {
        B b10 = new B(this.f80352c, this.f80353d, this.f80354e, continuation);
        b10.f80350a = interfaceC2412l;
        b10.f80351b = interfaceC2412l2;
        return b10.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC2412l interfaceC2412l = this.f80350a;
        InterfaceC2412l interfaceC2412l2 = this.f80351b;
        int index = interfaceC2412l.getIndex() - 1;
        int index2 = interfaceC2412l2.getIndex() - 1;
        InterfaceC7000t0<List<Integer>> interfaceC7000t0 = this.f80354e;
        ArrayList arrayListO0 = v.O0(interfaceC7000t0.getValue());
        arrayListO0.add(index2, arrayListO0.remove(index));
        interfaceC7000t0.setValue(arrayListO0);
        this.f80352c.invoke(new Integer(index), new Integer(index2));
        this.f80353d.a(27);
        return Unit.f62964a;
    }
}

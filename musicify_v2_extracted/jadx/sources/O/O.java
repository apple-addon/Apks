package O;

import I.C1256o0;
import com.apple.android.music.playback.BR;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", l = {BR.removeThreeDotsIcon, BR.repeatActionAllowed, BR.screenshots}, m = "invokeSuspend", v = 1)
public final class O extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, Unit> f13823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f13824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f13825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, Unit> f13826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public O(p308oi.l<? super U0.c, Unit> lVar, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, p308oi.p<? super p173i1.x, ? super U0.c, Unit> pVar, Continuation<? super O> continuation) {
        super(2, continuation);
        this.f13823c = lVar;
        this.f13824d = aVar;
        this.f13825e = aVar2;
        this.f13826f = pVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        O o10 = new O(this.f13823c, this.f13824d, this.f13825e, this.f13826f, continuation);
        o10.f13822b = obj;
        return o10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((O) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0095 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object, java.util.List] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC5046c interfaceC5046c;
        p173i1.x xVar;
        InterfaceC5046c interfaceC5046c2;
        ?? r10;
        int size;
        int i10;
        p173i1.x xVar2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f13821a;
        p308oi.a<Unit> aVar2 = this.f13825e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                interfaceC5046c = (InterfaceC5046c) this.f13822b;
                this.f13822b = interfaceC5046c;
                this.f13821a = 1;
                obj = n1.c(interfaceC5046c, null, this, 2);
                if (obj == aVar) {
                }
                return aVar;
            }
            if (i11 == 1) {
                interfaceC5046c = (InterfaceC5046c) this.f13822b;
                p020ai.r.b(obj);
            } else {
                if (i11 == 2) {
                    interfaceC5046c = (InterfaceC5046c) this.f13822b;
                    p020ai.r.b(obj);
                    xVar = (p173i1.x) obj;
                    if (xVar != null) {
                        this.f13823c.invoke(new U0.c(xVar.f59533c));
                        long j10 = xVar.f59531a;
                        C1256o0 c1256o0 = new C1256o0(1, this.f13826f);
                        this.f13822b = interfaceC5046c;
                        this.f13821a = 3;
                        obj = S.f(interfaceC5046c, j10, c1256o0, this);
                        if (obj != aVar) {
                            interfaceC5046c2 = interfaceC5046c;
                        }
                        return aVar;
                    }
                    return Unit.f62964a;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5046c2 = (InterfaceC5046c) this.f13822b;
                p020ai.r.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                r10 = interfaceC5046c2.R0().f59518a;
                size = ((Collection) r10).size();
                for (i10 = 0; i10 < size; i10++) {
                    xVar2 = (p173i1.x) r10.get(i10);
                    if (Oc.c.f(xVar2)) {
                        xVar2.a();
                    }
                }
                this.f13824d.invoke();
            } else {
                aVar2.invoke();
            }
            return Unit.f62964a;
            long j11 = ((p173i1.x) obj).f59531a;
            this.f13822b = interfaceC5046c;
            this.f13821a = 2;
            obj = S.c(interfaceC5046c, j11, this);
            if (obj != aVar) {
                xVar = (p173i1.x) obj;
                if (xVar != null) {
                    this.f13823c.invoke(new U0.c(xVar.f59533c));
                    long j12 = xVar.f59531a;
                    C1256o0 c1256o1 = new C1256o0(1, this.f13826f);
                    this.f13822b = interfaceC5046c;
                    this.f13821a = 3;
                    obj = S.f(interfaceC5046c, j12, c1256o1, this);
                    if (obj != aVar) {
                        interfaceC5046c2 = interfaceC5046c;
                        if (((Boolean) obj).booleanValue()) {
                            r10 = interfaceC5046c2.R0().f59518a;
                            size = ((Collection) r10).size();
                            while (i10 < size) {
                                xVar2 = (p173i1.x) r10.get(i10);
                                if (Oc.c.f(xVar2)) {
                                    xVar2.a();
                                }
                            }
                            this.f13824d.invoke();
                        } else {
                            aVar2.invoke();
                        }
                    }
                }
                return Unit.f62964a;
            }
            return aVar;
        } catch (CancellationException e10) {
            aVar2.invoke();
            throw e10;
        }
    }
}

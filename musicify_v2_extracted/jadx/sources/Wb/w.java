package Wb;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2", f = "SwipeActionsGesture.kt", l = {50, 71, 87}, m = "invokeSuspend")
public final class w extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.B f24959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.C f24960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f24963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A f24965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Wi.v f24966h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f24967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2668b f24968k;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2$3", f = "SwipeActionsGesture.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A f24970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f24971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ s f24972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f24973e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(A a10, float f10, s sVar, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24970b = a10;
            this.f24971c = f10;
            this.f24972d = sVar;
            this.f24973e = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f24970b, this.f24971c, this.f24972d, this.f24973e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f24969a;
            A a10 = this.f24970b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f24969a = 1;
                if (a10.g(this.f24971c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            float fA = a10.f24848e.a();
            int i11 = this.f24973e;
            s sVar = this.f24972d;
            if (fA == 0.0f) {
                sVar.a(i11);
            } else {
                sVar.b(Integer.valueOf(i11));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(s sVar, int i10, A a10, Wi.v vVar, G g10, C2668b c2668b, Continuation<? super w> continuation) {
        super(2, continuation);
        this.f24963e = sVar;
        this.f24964f = i10;
        this.f24965g = a10;
        this.f24966h = vVar;
        this.f24967j = g10;
        this.f24968k = c2668b;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        w wVar = new w(this.f24963e, this.f24964f, this.f24965g, this.f24966h, this.f24967j, this.f24968k, continuation);
        wVar.f24962d = obj;
        return wVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((w) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (r14 > (r12 - r13)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        if (r14 < r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c3, code lost:
    
        return kotlin.Unit.f62964a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0123, code lost:
    
        if (O.S.g(r8, r4.f59531a, r2, r17) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2135o0;
import p306Oc.C4446c;
import p419U0.C6543c;
import p683i1.C19081x;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", m24904f = "DragGestureDetector.kt", m24905l = {C13449BR.removeThreeDotsIcon, C13449BR.repeatActionAllowed, C13449BR.screenshots}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4171O extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13997a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13998b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f13999c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f14000d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f14001e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21237p<C19081x, C6543c, Unit> f14002f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4171O(InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC21237p<? super C19081x, ? super C6543c, Unit> interfaceC21237p, Continuation<? super C4171O> continuation) {
        super(2, continuation);
        this.f13999c = interfaceC21233l;
        this.f14000d = interfaceC21222a;
        this.f14001e = interfaceC21222a2;
        this.f14002f = interfaceC21237p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4171O c4171o = new C4171O(this.f13999c, this.f14000d, this.f14001e, this.f14002f, continuation);
        c4171o.f13998b = obj;
        return c4171o;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C4171O) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0095 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:33:0x007d, B:35:0x0085, B:37:0x0095, B:39:0x00a1, B:40:0x00a4, B:41:0x00a7, B:42:0x00ad, B:15:0x0028, B:27:0x0057, B:29:0x005b, B:18:0x0030, B:24:0x0048, B:21:0x003c), top: B:47:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object, java.util.List] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC19060c interfaceC19060c;
        C19081x c19081x;
        InterfaceC19060c interfaceC19060c2;
        ?? r10;
        int size;
        int i10;
        C19081x c19081x2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f13997a;
        InterfaceC21222a<Unit> interfaceC21222a = this.f14001e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC19060c = (InterfaceC19060c) this.f13998b;
                this.f13998b = interfaceC19060c;
                this.f13997a = 1;
                obj = C4235n1.m6397c(interfaceC19060c, null, this, 2);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                interfaceC19060c = (InterfaceC19060c) this.f13998b;
                C8541r.m11034b(obj);
            } else {
                if (i11 == 2) {
                    interfaceC19060c = (InterfaceC19060c) this.f13998b;
                    C8541r.m11034b(obj);
                    c19081x = (C19081x) obj;
                    if (c19081x != null) {
                        this.f13999c.invoke(new C6543c(c19081x.f61095c));
                        long j10 = c19081x.f61093a;
                        C2135o0 c2135o0 = new C2135o0(1, this.f14002f);
                        this.f13998b = interfaceC19060c;
                        this.f13997a = 3;
                        obj = C4178S.m6334f(interfaceC19060c, j10, c2135o0, this);
                        if (obj != enumC18475a) {
                            interfaceC19060c2 = interfaceC19060c;
                        }
                        return enumC18475a;
                    }
                    return Unit.f64582a;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC19060c2 = (InterfaceC19060c) this.f13998b;
                C8541r.m11034b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                r10 = interfaceC19060c2.mo25271R0().f61080a;
                size = ((Collection) r10).size();
                for (i10 = 0; i10 < size; i10++) {
                    c19081x2 = (C19081x) r10.get(i10);
                    if (C4446c.m6768f(c19081x2)) {
                        c19081x2.m25297a();
                    }
                }
                this.f14000d.invoke();
            } else {
                interfaceC21222a.invoke();
            }
            return Unit.f64582a;
            long j11 = ((C19081x) obj).f61093a;
            this.f13998b = interfaceC19060c;
            this.f13997a = 2;
            obj = C4178S.m6331c(interfaceC19060c, j11, this);
            if (obj != enumC18475a) {
                c19081x = (C19081x) obj;
                if (c19081x != null) {
                    this.f13999c.invoke(new C6543c(c19081x.f61095c));
                    long j12 = c19081x.f61093a;
                    C2135o0 c2135o1 = new C2135o0(1, this.f14002f);
                    this.f13998b = interfaceC19060c;
                    this.f13997a = 3;
                    obj = C4178S.m6334f(interfaceC19060c, j12, c2135o1, this);
                    if (obj != enumC18475a) {
                        interfaceC19060c2 = interfaceC19060c;
                        if (((Boolean) obj).booleanValue()) {
                            r10 = interfaceC19060c2.mo25271R0().f61080a;
                            size = ((Collection) r10).size();
                            while (i10 < size) {
                                c19081x2 = (C19081x) r10.get(i10);
                                if (C4446c.m6768f(c19081x2)) {
                                    c19081x2.m25297a();
                                }
                            }
                            this.f14000d.invoke();
                        } else {
                            interfaceC21222a.invoke();
                        }
                    }
                }
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (CancellationException e10) {
            interfaceC21222a.invoke();
            throw e10;
        }
    }
}

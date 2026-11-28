package p457wb;

import Nj.C1709l;
import Nj.C1725t0;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p476xb.a;
import p496yb.b;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.ShowDialogAction$execute$2$1$1$1", f = "ShowDialogAction.kt", l = {84}, m = "invokeSuspend")
public final class B extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f82213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f82214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1709l f82215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f82216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1725t0 f82217f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(d dVar, a aVar, C1709l c1709l, A a10, C1725t0 c1725t0, Continuation continuation) {
        super(2, continuation);
        this.f82213b = dVar;
        this.f82214c = aVar;
        this.f82215d = c1709l;
        this.f82216e = a10;
        this.f82217f = c1725t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1725t0 c1725t0 = this.f82217f;
        return new B(this.f82213b, this.f82214c, this.f82215d, this.f82216e, c1725t0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039 A[Catch: Exception -> 0x0011, TryCatch #0 {Exception -> 0x0011, blocks: (B:5:0x000d, B:20:0x0035, B:22:0x0039, B:23:0x003b, B:25:0x0041, B:26:0x0045, B:12:0x001e, B:14:0x0024, B:17:0x002a), top: B:34:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0041 A[Catch: Exception -> 0x0011, TryCatch #0 {Exception -> 0x0011, blocks: (B:5:0x000d, B:20:0x0035, B:22:0x0039, B:23:0x003b, B:25:0x0041, B:26:0x0045, B:12:0x001e, B:14:0x0024, B:17:0x002a), top: B:34:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[Catch: Exception -> 0x0011, TRY_LEAVE, TryCatch #0 {Exception -> 0x0011, blocks: (B:5:0x000d, B:20:0x0035, B:22:0x0039, B:23:0x003b, B:25:0x0041, B:26:0x0045, B:12:0x001e, B:14:0x0024, B:17:0x002a), top: B:34:0x0009 }] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        xb.d.a aVar;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f82212a;
        C1709l c1709l = this.f82215d;
        A a10 = this.f82216e;
        try {
            if (i10 == 0) {
                r.b(obj);
                b bVar = this.f82213b.f85200a;
                p476xb.d dVar = bVar != null ? bVar.f85188b : null;
                if (dVar != null) {
                    a aVar3 = this.f82214c;
                    this.f82212a = 1;
                    obj = dVar.a(aVar3, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    aVar = xb.d.a.Success;
                }
                if (c1709l.w()) {
                    String str = a10.f82211b;
                    Thread.dumpStack();
                } else {
                    c1709l.resumeWith(aVar);
                }
                this.f82217f.z0();
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            aVar = (xb.d.a) obj;
            if (aVar == null) {
                aVar = xb.d.a.Success;
            }
            if (c1709l.w()) {
                c1709l.resumeWith(aVar);
            } else {
                String str2 = a10.f82211b;
                Thread.dumpStack();
            }
        } catch (Exception e10) {
            String str3 = a10.f82211b;
            e10.toString();
            if (c1709l.w()) {
                Thread.dumpStack();
            } else {
                c1709l.resumeWith(r.a(e10));
            }
        }
        this.f82217f.z0();
        return Unit.f62964a;
    }
}

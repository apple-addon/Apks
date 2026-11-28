package p362rc;

import Gj.A;
import Nj.G;
import Nj.K;
import X2.r;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.x;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1", f = "PinsWidget.kt", l = {53, 59, 62}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f74905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f74907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f74908d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1$3$1", f = "PinsWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f74909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<MediaEntity> f74910b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f74910b = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f74910b, continuation);
            aVar.f74909a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            O2.a aVar2 = (O2.a) this.f74909a;
            k.f74939c.getClass();
            aVar2.h(k.f74941e, a2.e(this.f74910b));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, r rVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f74907c = context;
        this.f74908d = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f74907c, this.f74908d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:8:0x0016, B:40:0x0091, B:12:0x0023, B:32:0x0065, B:34:0x0071, B:39:0x0086, B:29:0x005c), top: B:48:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:8:0x0016, B:40:0x0091, B:12:0x0023, B:32:0x0065, B:34:0x0071, B:39:0x0086, B:29:0x005c), top: B:48:0x000c }] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        List list;
        a aVar;
        Object obj2;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f74906b;
        r rVar = this.f74908d;
        Context context = this.f74907c;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f74906b = 1;
                obj = p287ni.a.g(context, rVar, this);
                if (obj != aVar2) {
                }
                return aVar2;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i10 == 2) {
                    p020ai.r.b(obj);
                    list = (List) obj;
                    if (!list.isEmpty()) {
                        d dVar = d.f74911c;
                        aVar = new a(list, null);
                        this.f74905a = obj;
                        this.f74906b = 3;
                        if (p287ni.a.l(context, rVar, aVar, this) != aVar2) {
                            obj2 = obj;
                        }
                        return aVar2;
                    }
                    K.c(Log.e(d.f74912d, "initialData query failed, no data"));
                    return (List) obj;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f74905a;
                p020ai.r.b(obj);
            }
            obj = obj2;
            return (List) obj;
            k kVar = k.f74939c;
            kVar.getClass();
            String str = (String) ((O2.e) obj).c(k.f74941e);
            if (str != null) {
                if (A.Q(str)) {
                    str = null;
                }
                if (str != null) {
                    d dVar2 = d.f74911c;
                    List<MediaEntity> listC = a2.c(str);
                    if (listC != null) {
                        return listC;
                    }
                }
            }
            this.f74906b = 2;
            obj = kVar.l(this);
            if (obj != aVar2) {
                list = (List) obj;
                if (!list.isEmpty()) {
                    d dVar3 = d.f74911c;
                    aVar = new a(list, null);
                    this.f74905a = obj;
                    this.f74906b = 3;
                    if (p287ni.a.l(context, rVar, aVar, this) != aVar2) {
                        obj2 = obj;
                        obj = obj2;
                    }
                } else {
                    K.c(Log.e(d.f74912d, "initialData query failed, no data"));
                }
                return (List) obj;
            }
            return aVar2;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            d dVar4 = d.f74911c;
            return x.f36258a;
        }
    }
}

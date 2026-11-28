package p477xc;

import Bd.c;
import Nj.G;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p458wc.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifyMessageReceived$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
public final class f extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f83772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f83773b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(byte[] bArr, d dVar, Continuation<? super f> continuation) {
        super(2, continuation);
        this.f83772a = bArr;
        this.f83773b = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f83772a, this.f83773b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        byte[] bArr = this.f83772a;
        d dVar = this.f83773b;
        dVar.f83766n.e(new c(12));
        Iterator it = dVar.f83759f.iterator();
        while (it.hasNext()) {
            ((b.a) it.next()).c(bArr);
        }
        return Unit.f62964a;
    }
}

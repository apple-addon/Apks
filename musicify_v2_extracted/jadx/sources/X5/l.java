package X5;

import Nj.G;
import android.graphics.Bitmap;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader$executeMain$result$1", f = "RealImageLoader.kt", l = {BR.imageHeight}, m = "invokeSuspend")
public final class l extends p150gi.i implements p<G, Continuation<? super p178i6.h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f25828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f25829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p198j6.g f25830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f25831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f25832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p178i6.g gVar, n nVar, p198j6.g gVar2, c cVar, Bitmap bitmap, Continuation<? super l> continuation) {
        super(2, continuation);
        this.f25828b = gVar;
        this.f25829c = nVar;
        this.f25830d = gVar2;
        this.f25831e = cVar;
        this.f25832f = bitmap;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.f25828b, this.f25829c, this.f25830d, this.f25831e, this.f25832f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super p178i6.h> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25827a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        ArrayList arrayList = this.f25829c.f25842i;
        boolean z10 = this.f25832f != null;
        p178i6.g gVar = this.f25828b;
        p074d6.k kVar = new p074d6.k(gVar, arrayList, 0, gVar, this.f25830d, this.f25831e, z10);
        this.f25827a = 1;
        Object objB = kVar.b(gVar, this);
        return objB == aVar ? aVar : objB;
    }
}

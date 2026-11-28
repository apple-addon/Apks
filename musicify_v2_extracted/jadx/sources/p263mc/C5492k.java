package p263mc;

import O2.a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: renamed from: mc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseListWidgetRepository$setDataSource$2", f = "BaseListWidgetRepository.kt", l = {}, m = "invokeSuspend")
public final class C5492k extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f65387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5494m f65388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f65389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5492k(AbstractC5494m abstractC5494m, List<? extends MediaEntity> list, Continuation<? super C5492k> continuation) {
        super(2, continuation);
        this.f65388b = abstractC5494m;
        this.f65389c = list;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5492k c5492k = new C5492k(this.f65388b, this.f65389c, continuation);
        c5492k.f65387a = obj;
        return c5492k;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((C5492k) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        ((a) this.f65387a).h(this.f65388b.a(), a2.e(this.f65389c));
        return Unit.f62964a;
    }
}

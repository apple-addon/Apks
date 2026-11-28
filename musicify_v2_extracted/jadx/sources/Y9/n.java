package Y9;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsAdded$1", f = "WranglerPlayerController.kt", l = {BR.heroBGColor}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContentItemProtobuf f26905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f26906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f26907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26908e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ContentItemProtobuf contentItemProtobuf, f fVar, ArrayList arrayList, int i10, Continuation continuation) {
        super(2, continuation);
        this.f26905b = contentItemProtobuf;
        this.f26906c = fVar;
        this.f26907d = arrayList;
        this.f26908e = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.f26905b, this.f26906c, this.f26907d, this.f26908e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f26904a;
        if (i10 == 0) {
            r.b(obj);
            p381sa.b bVar = p381sa.b.Specified;
            bVar.n(this.f26905b.getIdentifier());
            f fVar = this.f26906c;
            p320pa.e eVar = fVar.f26825f;
            if (eVar != null) {
                Container.ContainerType containerType = Container.ContainerType.UNKNOWN;
                String featureNameAtIndex = fVar.f26824e.getFeatureNameAtIndex(this.f26908e);
                if (featureNameAtIndex == null) {
                    featureNameAtIndex = "";
                }
                this.f26904a = 1;
                if (eVar.g(containerType, this.f26907d, bVar, featureNameAtIndex, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}

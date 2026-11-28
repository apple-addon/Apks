package p312p1;

import Nj.G;
import com.apple.android.music.collection.mediaapi.fragment.A0;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends n implements l<G, F0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P0 f67822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f67823b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(P0 p8, P p10) {
        super(1);
        this.f67822a = p8;
        this.f67823b = p10;
    }

    @Override // p308oi.l
    public final F0 invoke(G g10) {
        return new F0(this.f67822a, new A0(this.f67823b, 1));
    }
}

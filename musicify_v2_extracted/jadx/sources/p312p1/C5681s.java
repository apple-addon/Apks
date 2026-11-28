package p312p1;

import Nj.G;
import androidx.compose.ui.platform.a;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: p1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5681s extends n implements l<G, P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f68028a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5681s(a aVar) {
        super(1);
        this.f68028a = aVar;
    }

    @Override // p308oi.l
    public final P invoke(G g10) {
        a aVar = this.f68028a;
        return new P(aVar, aVar.getTextInputService(), g10);
    }
}

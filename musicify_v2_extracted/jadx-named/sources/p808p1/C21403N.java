package p808p1;

import com.apple.android.music.collection.mediaapi.fragment.C10751A0;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: p1.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21403N extends AbstractC19983n implements InterfaceC21233l<InterfaceC4052G, C21388F0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21408P0 f69506a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21407P f69507b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21403N(InterfaceC21408P0 interfaceC21408P0, C21407P c21407p) {
        super(1);
        this.f69506a = interfaceC21408P0;
        this.f69507b = c21407p;
    }

    @Override // p803oi.InterfaceC21233l
    public final C21388F0 invoke(InterfaceC4052G interfaceC4052G) {
        return new C21388F0(this.f69506a, new C10751A0(this.f69507b, 1));
    }
}

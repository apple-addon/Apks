package p447w1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends n implements l<L, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f80185a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String str) {
        super(1);
        this.f80185a = str;
    }

    @Override // p308oi.l
    public final Unit invoke(L l) {
        H.h(this.f80185a, l);
        return Unit.f62964a;
    }
}

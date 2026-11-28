package p008a6;

import Pj.c;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import p312p1.C5694y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28815b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, int i10) {
        super(1);
        this.f28814a = i10;
        this.f28815b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f28814a) {
            case 0:
                ((b) this.f28815b).l = true;
                break;
            default:
                if (C5694y0.f68059b.compareAndSet(false, true)) {
                    ((c) this.f28815b).e(Unit.f62964a);
                }
                break;
        }
        return Unit.f62964a;
    }
}

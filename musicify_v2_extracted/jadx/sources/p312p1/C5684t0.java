package p312p1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p218k5.c;
import p256m5.b;
import p308oi.a;

/* JADX INFO: renamed from: p1.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5684t0 extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f68037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68038c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5684t0(boolean z10, c cVar, String str) {
        super(0);
        this.f68036a = z10;
        this.f68037b = cVar;
        this.f68038c = str;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        if (this.f68036a) {
            c cVar = this.f68037b;
            String str = this.f68038c;
            b bVar = cVar.f61874a;
            synchronized (bVar.f65099c) {
            }
        }
        return Unit.f62964a;
    }
}

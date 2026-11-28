package p024b0;

import E1.C1053l;
import E1.L;
import E1.X;
import U5.V;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p308oi.l;

/* JADX INFO: renamed from: b0.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3038r1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1053l f34657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f34658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f34659c;

    public /* synthetic */ C3038r1(C1053l c1053l, V v9, F f10) {
        this.f34657a = c1053l;
        this.f34658b = v9;
        this.f34659c = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        X x10 = (X) this.f34659c.f62969a;
        L lA = this.f34657a.a((List) obj);
        if (x10 != null) {
            x10.a(null, lA);
        }
        this.f34658b.invoke(lA);
        return Unit.f62964a;
    }
}

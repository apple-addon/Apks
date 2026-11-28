package p221k8;

import Gj.C1149a;
import U0.d;
import kotlin.Unit;
import p252m1.A;
import p308oi.l;

/* JADX INFO: renamed from: k8.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5175b1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f62317b;

    public /* synthetic */ C5175b1(l lVar, int i10) {
        this.f62316a = i10;
        this.f62317b = lVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        A coordinates = (A) obj;
        switch (this.f62316a) {
            case 0:
                kotlin.jvm.internal.l.g(coordinates, "coordinates");
                d dVarN = C1149a.m(coordinates).N(coordinates, true);
                if (!dVarN.h()) {
                    this.f62317b.invoke(dVarN);
                }
                break;
            default:
                this.f62317b.invoke(coordinates != null ? C1149a.m(coordinates).N(coordinates, true) : null);
                break;
        }
        return Unit.f62964a;
    }
}

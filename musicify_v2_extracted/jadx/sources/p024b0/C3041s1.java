package p024b0;

import Gj.C1149a;
import V0.T;
import kotlin.Unit;
import p252m1.A;
import p308oi.l;
import p515z9.i;

/* JADX INFO: renamed from: b0.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3041s1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34679b;

    public /* synthetic */ C3041s1(Object obj, int i10) {
        this.f34678a = i10;
        this.f34679b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f34678a) {
            case 0:
                float[] fArr = ((T) obj).f23204a;
                A a10 = (A) this.f34679b;
                if (a10.b()) {
                    C1149a.m(a10).G(a10, fArr);
                }
                break;
            default:
                ((i) this.f34679b).dispose();
                break;
        }
        return Unit.f62964a;
    }
}

package p446w0;

import H0.h;
import H0.i;
import kotlin.Unit;
import p308oi.p;
import p486y0.O;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6399e5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f79109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f79111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f79113e;

    public C6399e5(h hVar, h hVar2, h hVar3, long j10, long j11) {
        this.f79109a = hVar;
        this.f79110b = hVar2;
        this.f79111c = hVar3;
        this.f79112d = j10;
        this.f79113e = j11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            F.a(S5.f78580a.b(o6.a(O.f84317h, interfaceC6988n2)), i.c(969655473, true, new C6392d5(this.f79109a, this.f79110b, this.f79111c, o6.a(O.f84311b, interfaceC6988n2), this.f79112d, this.f79113e), interfaceC6988n2), interfaceC6988n2, 56);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}

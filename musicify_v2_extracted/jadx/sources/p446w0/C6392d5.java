package p446w0;

import H0.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: renamed from: w0.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6392d5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f79063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f79065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f79066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f79067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79068f;

    public C6392d5(h hVar, h hVar2, h hVar3, X x10, long j10, long j11) {
        this.f79063a = hVar;
        this.f79064b = hVar2;
        this.f79065c = hVar3;
        this.f79066d = x10;
        this.f79067e = j10;
        this.f79068f = j11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            interfaceC6988n2.P(-168976609);
            C6427i5.a(this.f79064b, this.f79063a, this.f79065c, this.f79066d, this.f79067e, this.f79068f, interfaceC6988n2, 0);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}

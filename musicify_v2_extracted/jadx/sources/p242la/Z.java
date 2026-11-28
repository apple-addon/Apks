package p242la;

import N8.d;
import U.InterfaceC2404d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63837d;

    public Z(int i10, d dVar, String str, String str2) {
        this.f63834a = dVar;
        this.f63835b = str;
        this.f63836c = i10;
        this.f63837d = str2;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            I.f(this.f63834a, this.f63835b, this.f63836c, this.f63837d, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}

package p221k8;

import H0.h;
import S.InterfaceC2052c0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5236w0 implements q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f62542a;

    public C5236w0(h hVar) {
        this.f62542a = hVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2052c0 FlowRow = interfaceC2052c0;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f62542a.invoke(interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}

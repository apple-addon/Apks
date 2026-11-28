package Sb;

import U.InterfaceC2404d;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2232l2 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.model.b.AbstractC0601b f20303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e f20304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p202ja.E0 f20305c;

    public C2232l2(com.apple.android.music.settings2.model.b.AbstractC0601b abstractC0601b, O2.e eVar, p202ja.E0 e10) {
        this.f20303a = abstractC0601b;
        this.f20304b = eVar;
        this.f20305c = e10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C2273r2.a(this.f20303a, this.f20304b, this.f20305c, null, interfaceC6988n2, 0, 8);
        }
        return Unit.f62964a;
    }
}

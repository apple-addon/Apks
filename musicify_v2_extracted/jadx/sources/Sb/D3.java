package Sb;

import V.InterfaceC2530v;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D3 implements p308oi.r<InterfaceC2530v, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f19405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19407d;

    /* JADX WARN: Multi-variable type inference failed */
    public D3(List<? extends MediaEntity> list, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar) {
        this.f19404a = list;
        this.f19405b = str;
        this.f19406c = qVar;
        this.f19407d = pVar;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2530v interfaceC2530v, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        InterfaceC2530v items = interfaceC2530v;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Zb.g gVar = (Zb.g) interfaceC6988n2.y(Rb.n.f17013h);
            O0.i.a aVar = O0.i.a.f14365a;
            W8.d dVar = W8.d.Stacked;
            boolean z10 = iIntValue > 0;
            gVar.a(aVar, iIntValue, this.f19404a, dVar, z10, this.f19405b, this.f19406c, this.f19407d, false, interfaceC6988n2, (iIntValue2 & 112) | 100666374);
        }
        return Unit.f62964a;
    }
}

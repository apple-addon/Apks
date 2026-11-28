package Sb;

import U.InterfaceC2404d;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q3 implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rb.A f19721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f19722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f19723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f19726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19728h;

    /* JADX WARN: Multi-variable type inference failed */
    public Q3(Rb.A a10, O0.i iVar, float f10, int i10, List<? extends MediaEntity> list, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar) {
        this.f19721a = a10;
        this.f19722b = iVar;
        this.f19723c = f10;
        this.f19724d = i10;
        this.f19725e = list;
        this.f19726f = str;
        this.f19727g = qVar;
        this.f19728h = pVar;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        InterfaceC2404d items = interfaceC2404d;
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
            p506z0.F.a(Rb.n.f17019o.b(this.f19721a), H0.i.c(-1449038314, true, new P3(this.f19722b, iIntValue, this.f19723c, this.f19724d, this.f19725e, this.f19726f, this.f19727g, this.f19728h), interfaceC6988n2), interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}

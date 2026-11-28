package Sb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N3 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f19646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f19648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f19649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Integer, List<? extends MediaEntity>, Unit> f19651f;

    /* JADX WARN: Multi-variable type inference failed */
    public N3(O0.i iVar, int i10, List<? extends MediaEntity> list, String str, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> qVar, p308oi.p<? super Integer, ? super List<? extends MediaEntity>, Unit> pVar) {
        this.f19646a = iVar;
        this.f19647b = i10;
        this.f19648c = list;
        this.f19649d = str;
        this.f19650e = qVar;
        this.f19651f = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Zb.g gVar = (Zb.g) interfaceC6988n2.y(Rb.n.f17013h);
            W8.d dVar = W8.d.Stacked;
            int i10 = this.f19647b;
            gVar.a(this.f19646a, i10, this.f19648c, dVar, i10 > 0, this.f19649d, this.f19650e, this.f19651f, false, interfaceC6988n2, 100666368);
        }
        return Unit.f62964a;
    }
}

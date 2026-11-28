package p221k8;

import O0.i;
import Rb.n;
import S.C2062f1;
import U.InterfaceC2404d;
import androidx.navigation.fragment.f;
import com.apple.android.music.concerts.l;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.c;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Unit;
import p308oi.a;
import p308oi.q;
import p308oi.s;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f62069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> f62070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N8.q f62071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f62072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f62073e;

    /* JADX WARN: Multi-variable type inference failed */
    public M(l lVar, s<? super String, ? super LocalDateTime, ? super LocalDateTime, ? super ZoneId, ? super String, Unit> sVar, N8.q qVar, p308oi.l<? super MediaEntity, Unit> lVar2, p308oi.l<? super String, Unit> lVar3) {
        this.f62069a = lVar;
        this.f62070b = sVar;
        this.f62071c = qVar;
        this.f62072d = lVar2;
        this.f62073e = lVar3;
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
            l lVar = this.f62069a;
            l.c cVar = (l.c) lVar;
            LocalDateTime localDateTime = cVar.f42881b;
            MediaEntity mediaEntity = cVar.f42885f;
            interfaceC6988n2.P(798587510);
            s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> sVar = this.f62070b;
            boolean zO = interfaceC6988n2.O(sVar) | interfaceC6988n2.C(lVar);
            final N8.q qVar = this.f62071c;
            boolean zC = zO | interfaceC6988n2.C(qVar);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new f(sVar, lVar, qVar, 2);
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(798617292);
            final p308oi.l<MediaEntity, Unit> lVar2 = this.f62072d;
            boolean zO2 = interfaceC6988n2.O(lVar2) | interfaceC6988n2.C(qVar);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: k8.L
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        MediaEntity location = (MediaEntity) obj;
                        kotlin.jvm.internal.l.g(location, "location");
                        lVar2.invoke(location);
                        c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ConcertVenue", null, null, null, null, null, null, 1008);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            p308oi.l<String, Unit> lVar3 = this.f62073e;
            B.a(null, localDateTime, mediaEntity, cVar.f42889j, aVar, (p308oi.l) objA2, lVar3, interfaceC6988n2, 0);
            E1.M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}

package p221k8;

import S.A;
import com.apple.android.music.concerts.l;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Ticket;
import java.util.List;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Ticket> f61999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f62000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f62001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f62002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N8.q f62003e;

    /* JADX WARN: Multi-variable type inference failed */
    public J(List<Ticket> list, l lVar, p308oi.l<? super String, Unit> lVar2, InterfaceC7000t0<Boolean> interfaceC7000t0, N8.q qVar) {
        this.f61999a = list;
        this.f62000b = lVar;
        this.f62001c = lVar2;
        this.f62002d = interfaceC7000t0;
        this.f62003e = qVar;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A ModalBottomSheet = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            DataProvider dataProvider = ((l.c) this.f62000b).f42889j;
            interfaceC6988n2.P(1129925614);
            p308oi.l<String, Unit> lVar = this.f62001c;
            boolean zO = interfaceC6988n2.O(lVar);
            InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f62002d;
            boolean zO2 = zO | interfaceC6988n2.O(interfaceC7000t0);
            N8.q qVar = this.f62003e;
            boolean zC = zO2 | interfaceC6988n2.C(qVar);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new I(lVar, interfaceC7000t0, qVar, 0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            j2.a(this.f61999a, dataProvider, (p308oi.l) objA, this.f62001c, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}

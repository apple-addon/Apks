package p221k8;

import E1.M;
import H0.i;
import Rb.n;
import S.C2062f1;
import Sb.a6;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3318s0;
import com.apple.android.music.library3.librarypin.c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import java.util.List;
import kotlin.Unit;
import p036bc.a;
import p036bc.g;
import p308oi.l;
import p308oi.q;
import p446w0.N2;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Ticket> f62027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f62028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f62029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.q f62030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f62031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f62032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f62033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.l f62034h;

    /* JADX WARN: Multi-variable type inference failed */
    public K(List<Ticket> list, MediaEntity mediaEntity, InterfaceC7000t0<Boolean> interfaceC7000t0, N8.q qVar, l<? super String, Unit> lVar, l<? super MediaEntity, Unit> lVar2, MediaEntity mediaEntity2, com.apple.android.music.concerts.l lVar3) {
        this.f62027a = list;
        this.f62028b = mediaEntity;
        this.f62029c = interfaceC7000t0;
        this.f62030d = qVar;
        this.f62031e = lVar;
        this.f62032f = lVar2;
        this.f62033g = mediaEntity2;
        this.f62034h = lVar3;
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
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            List<Ticket> list = this.f62027a;
            final MediaEntity mediaEntity = this.f62033g;
            final l<MediaEntity, Unit> lVar = this.f62032f;
            final MediaEntity mediaEntity2 = this.f62028b;
            if (list != null && mediaEntity2 != null) {
                interfaceC6988n2.P(-1019544514);
                long j10 = ((a) interfaceC6988n2.y(n.f17009d)).f35641a0;
                p140g8.a aVar = ((g) interfaceC6988n2.y(n.f17010e)).f35710n;
                String strS = O1.q.s(interfaceC6988n2, R.string.get_tickets);
                String strS2 = O1.q.s(interfaceC6988n2, R.string.play_button);
                interfaceC6988n2.P(798414535);
                boolean zC = interfaceC6988n2.C(list);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f62029c;
                boolean zO = zC | interfaceC6988n2.O(interfaceC7000t0);
                N8.q qVar = this.f62030d;
                boolean zC2 = zO | interfaceC6988n2.C(qVar);
                l<String, Unit> lVar2 = this.f62031e;
                boolean zO2 = zC2 | interfaceC6988n2.O(lVar2);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == c0912a) {
                    objA = new C3318s0(list, interfaceC7000t0, qVar, lVar2);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar2 = (p308oi.a) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(798469316);
                boolean zO3 = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.C(mediaEntity2);
                Object objA2 = interfaceC6988n2.A();
                if (zO3 || objA2 == c0912a) {
                    objA2 = new p308oi.a() { // from class: k8.H
                        @Override // p308oi.a
                        public final Object invoke() {
                            MediaEntity mediaEntity3 = mediaEntity;
                            if (mediaEntity3 == null) {
                                mediaEntity3 = mediaEntity2;
                            }
                            lVar.invoke(mediaEntity3);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                a6.b(null, j10, aVar, strS, strS2, R.drawable.concert_ticket_icon, R.drawable.button_icon_play_no_horizontal_padding, aVar2, (p308oi.a) objA2, interfaceC6988n2, 1769472, 1);
                if (interfaceC7000t0.getValue().booleanValue()) {
                    interfaceC6988n2.P(798480824);
                    boolean zO4 = interfaceC6988n2.O(interfaceC7000t0) | interfaceC6988n2.C(qVar);
                    Object objA3 = interfaceC6988n2.A();
                    if (zO4 || objA3 == c0912a) {
                        objA3 = new Xa.a(interfaceC7000t0, 2, qVar);
                        interfaceC6988n2.t(objA3);
                    }
                    interfaceC6988n2.J();
                    N2.a((p308oi.a) objA3, null, N2.f(true, interfaceC6988n2, 6, 2), 0.0f, false, null, 0L, 0L, 0.0f, 0L, null, null, null, i.c(-554873237, true, new J(this.f62027a, this.f62034h, this.f62031e, this.f62029c, qVar), interfaceC6988n2), interfaceC6988n2, 0, 3072, 8186);
                    interfaceC6988n2 = interfaceC6988n2;
                }
                interfaceC6988n2.J();
            } else if (mediaEntity2 != null) {
                interfaceC6988n2.P(-1014723518);
                long j11 = ((a) interfaceC6988n2.y(n.f17009d)).f35641a0;
                p140g8.a aVar3 = ((g) interfaceC6988n2.y(n.f17010e)).f35710n;
                String strS3 = O1.q.s(interfaceC6988n2, R.string.play_button);
                interfaceC6988n2.P(798565699);
                boolean zO5 = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.C(mediaEntity2);
                Object objA4 = interfaceC6988n2.A();
                if (zO5 || objA4 == c0912a) {
                    objA4 = new c(lVar, mediaEntity, mediaEntity2);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                a6.a(null, j11, aVar3, strS3, R.drawable.button_icon_play, (p308oi.a) objA4, interfaceC6988n2, 24576);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1014080609);
                interfaceC6988n2.J();
            }
            M.c(C2062f1.f(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}

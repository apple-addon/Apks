package p453w7;

import Ck.r0;
import Ki.n;
import O0.i;
import Ri.C2029h;
import Ri.C2031j;
import U.InterfaceC2404d;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p252m1.C5460n0;
import p308oi.a;
import p308oi.l;
import p308oi.r;
import p337q7.j;
import p337q7.k;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f80339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f80340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f80341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f80342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f80343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f80344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f80345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f80346h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f80347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f80348k;
    public final /* synthetic */ l l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6995q0 f80349x;

    public A(List list, PlaylistEditViewModel playlistEditViewModel, k kVar, InterfaceC7000t0 interfaceC7000t0, j jVar, r0 r0Var, a aVar, a aVar2, p069d1.a aVar3, InterfaceC7000t0 interfaceC7000t1, l lVar, InterfaceC6995q0 interfaceC6995q0) {
        this.f80339a = list;
        this.f80340b = playlistEditViewModel;
        this.f80341c = kVar;
        this.f80342d = interfaceC7000t0;
        this.f80343e = jVar;
        this.f80344f = r0Var;
        this.f80345g = aVar;
        this.f80346h = aVar2;
        this.f80347j = aVar3;
        this.f80348k = interfaceC7000t1;
        this.l = lVar;
        this.f80349x = interfaceC6995q0;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
            int i11 = i10 & 126;
            int iIntValue3 = ((Number) this.f80339a.get(iIntValue)).intValue();
            interfaceC6988n2.P(-1327379251);
            J9.a playlistEditSession = this.f80340b.getPlaylistEditSession();
            MediaEntity mediaEntityK = playlistEditSession != null ? playlistEditSession.k(iIntValue3) : null;
            interfaceC6988n2.P(-458456373);
            if (mediaEntityK != null) {
                interfaceC6988n2.P(-458454333);
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                i iVarA = i.a.f14365a;
                if (iIntValue == 0) {
                    interfaceC6988n2.P(-458452073);
                    Object objA = interfaceC6988n2.A();
                    if (objA == c0912a) {
                        objA = new n(this.f80349x, 4);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    iVarA = C5460n0.a(iVarA, (l) objA);
                }
                interfaceC6988n2.J();
                int i12 = i10;
                k kVar = this.f80341c;
                InterfaceC7000t0 interfaceC7000t0 = this.f80342d;
                boolean z10 = kVar.f69510a;
                boolean z11 = z10 || interfaceC7000t0.getValue() == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING;
                boolean z12 = z10 || interfaceC7000t0.getValue() == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING;
                interfaceC6988n2.P(-458430012);
                a aVar = this.f80346h;
                boolean zO = interfaceC6988n2.O(aVar);
                Object objA2 = interfaceC6988n2.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new C2029h(aVar, 1);
                    interfaceC6988n2.t(objA2);
                }
                a aVar2 = (a) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-458424279);
                InterfaceC7000t0 interfaceC7000t1 = this.f80348k;
                boolean zO2 = interfaceC6988n2.O(interfaceC7000t1);
                Object objA3 = interfaceC6988n2.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new C2031j(interfaceC7000t1, 2);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                i iVar = iVarA;
                W.c(interfaceC2404d2, iVar, this.f80343e, kVar, this.f80344f, iIntValue3, iIntValue, mediaEntityK, this.f80345g, aVar2, this.f80347j, (a) objA3, z11, z12, this.l, interfaceC6988n2, (i12 & 14) | ((i11 << 15) & 3670016));
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}

package p453w7;

import Ck.InterfaceC1032q;
import Gj.m;
import O0.i;
import P.e;
import Sa.C2140n;
import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p308oi.q;
import p446w0.N1;
import p446w0.Y1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U implements q<i, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1032q f80424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f80425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f80426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f80427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f80428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f80429g;

    public U(boolean z10, InterfaceC1032q interfaceC1032q, a<Unit> aVar, p069d1.a aVar2, a<Unit> aVar3, Context context, MediaEntity mediaEntity) {
        this.f80423a = z10;
        this.f80424b = interfaceC1032q;
        this.f80425c = aVar;
        this.f80426d = aVar2;
        this.f80427e = aVar3;
        this.f80428f = context;
        this.f80429g = mediaEntity;
    }

    @Override // p308oi.q
    public final Unit invoke(i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        i modifier = iVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(modifier, "modifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(modifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(1786845230);
            interfaceC6988n2.P(1786851439);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (!this.f80423a) {
                interfaceC6988n2.P(24930969);
                a<Unit> aVar = this.f80425c;
                boolean zO = interfaceC6988n2.O(aVar);
                p069d1.a aVar2 = this.f80426d;
                boolean zC = zO | interfaceC6988n2.C(aVar2);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    objA = new e(aVar, 5, aVar2);
                    interfaceC6988n2.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(24938712);
                a<Unit> aVar3 = this.f80427e;
                boolean zO2 = interfaceC6988n2.O(aVar3) | interfaceC6988n2.C(aVar2);
                Object objA2 = interfaceC6988n2.A();
                if (zO2 || objA2 == c0912a) {
                    objA2 = new m(aVar3, 5, aVar2);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                modifier = this.f80424b.b(modifier, lVar, (a) objA2);
            }
            i iVar2 = modifier;
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            interfaceC6988n2.P(1786874652);
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = new C2140n(6);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            N1.b((a) objA3, iVar2, false, null, null, H0.i.c(1760081792, true, new Y1(this.f80428f, 1, this.f80429g), interfaceC6988n2), interfaceC6988n2, 1572870, 60);
        }
        return Unit.f62964a;
    }
}

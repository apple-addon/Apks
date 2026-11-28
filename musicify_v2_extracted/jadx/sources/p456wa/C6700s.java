package p456wa;

import C3.C0993k;
import K.U;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import android.graphics.Bitmap;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.mediaservices.amsuikit.pageview.controls.g;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p411u1.f;
import p446w0.L0;
import p446w0.R1;
import p447w1.v;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: wa.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6700s implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f82157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MusicSummaries f82158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f82159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f82160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f82161f;

    /* JADX WARN: Multi-variable type inference failed */
    public C6700s(int i10, List<Bitmap> list, MusicSummaries musicSummaries, l<? super MediaEntity, Unit> lVar, String str, a<Unit> aVar) {
        this.f82156a = i10;
        this.f82157b = list;
        this.f82158c = musicSummaries;
        this.f82159d = lVar;
        this.f82160e = str;
        this.f82161f = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        String strB;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            i iVarD2 = C2062f1.d(aVar, 1.0f);
            List<Bitmap> list = this.f82157b;
            int i10 = this.f82156a;
            C6694o.a(iVarD2, i10, list, interfaceC6988n2, 6);
            float f10 = C6704w.f82187a;
            C6703v.b(c2086q.a(O0.j(aVar, 0.0f, 0.0f, f10, 0.0f, 11), eVar), this.f82158c, this.f82159d, interfaceC6988n2, 0);
            String type = Type.ARTIST_PERIOD_SUMMARIES.getType();
            String str = this.f82160e;
            if (kotlin.jvm.internal.l.c(str, type)) {
                interfaceC6988n2.P(-2008690907);
                strB = q.r(R.string.replay_share_top_artist_comparison_context_description, new Object[]{String.valueOf(i10)}, interfaceC6988n2);
                interfaceC6988n2.J();
            } else if (kotlin.jvm.internal.l.c(str, Type.SONG_PERIOD_SUMMARIES.getType())) {
                interfaceC6988n2.P(-2008685917);
                strB = q.r(R.string.replay_share_top_song_comparison_context_description, new Object[]{String.valueOf(i10)}, interfaceC6988n2);
                interfaceC6988n2.J();
            } else if (kotlin.jvm.internal.l.c(str, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
                interfaceC6988n2.P(-2008680956);
                strB = q.r(R.string.replay_share_top_album_comparison_context_description, new Object[]{String.valueOf(i10)}, interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                strB = C0993k.b(interfaceC6988n2, -2008676925, R.string.share, interfaceC6988n2);
            }
            float f11 = C6704w.f82188b;
            i iVarA = c2086q.a(C2062f1.n(O0.j(aVar, 0.0f, 0.0f, f11, f11, 3), f10), c.a.f14347i);
            interfaceC6988n2.P(-2008660685);
            a<Unit> aVar3 = this.f82161f;
            boolean zO = interfaceC6988n2.O(aVar3);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new g(2, aVar3);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            i iVarC2 = U.c(iVarA, false, null, null, (a) objA, 15);
            interfaceC6988n2.P(-2008656973);
            boolean zO2 = interfaceC6988n2.O(strB);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new L0(strB, 2);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            R1.c(f.b(R.drawable.ic_actionsheet_share, interfaceC6988n2, 54), null, v.b(iVarC2, false, (l) objA2), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, interfaceC6988n2, 48, 0);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}

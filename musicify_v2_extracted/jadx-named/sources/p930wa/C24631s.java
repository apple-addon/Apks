package p930wa;

import android.graphics.Bitmap;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.mediaservices.amsuikit.pageview.controls.C16017g;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p568bc.C9916a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23942L0;
import p920w0.C23984R1;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24631s implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f84000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<Bitmap> f84001b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MusicSummaries f84002c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f84003d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f84004e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21222a<Unit> f84005f;

    /* JADX WARN: Multi-variable type inference failed */
    public C24631s(int i10, List<Bitmap> list, MusicSummaries musicSummaries, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, String str, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f84000a = i10;
        this.f84001b = list;
        this.f84002c = musicSummaries;
        this.f84003d = interfaceC21233l;
        this.f84004e = str;
        this.f84005f = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        String strM1026b;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
            List<Bitmap> list = this.f84001b;
            int i10 = this.f84000a;
            C24623o.m30669a(interfaceC4280iM8193d2, i10, list, interfaceC25604n2, 6);
            float f10 = C24639w.f84031a;
            C24637v.m30673b(c5620q.mo8226a(C5550O0.m8152j(aVar, 0.0f, 0.0f, f10, 0.0f, 11), c4276e), this.f84002c, this.f84003d, interfaceC25604n2, 0);
            String type = Type.ARTIST_PERIOD_SUMMARIES.getType();
            String str = this.f84004e;
            if (C19981l.m26521c(str, type)) {
                interfaceC25604n2.mo31810P(-2008690907);
                strM1026b = C4303q.m6519r(R.string.replay_share_top_artist_comparison_context_description, new Object[]{String.valueOf(i10)}, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else if (C19981l.m26521c(str, Type.SONG_PERIOD_SUMMARIES.getType())) {
                interfaceC25604n2.mo31810P(-2008685917);
                strM1026b = C4303q.m6519r(R.string.replay_share_top_song_comparison_context_description, new Object[]{String.valueOf(i10)}, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else if (C19981l.m26521c(str, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
                interfaceC25604n2.mo31810P(-2008680956);
                strM1026b = C4303q.m6519r(R.string.replay_share_top_album_comparison_context_description, new Object[]{String.valueOf(i10)}, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                strM1026b = C0532k.m1026b(interfaceC25604n2, -2008676925, R.string.share, interfaceC25604n2);
            }
            float f11 = C24639w.f84032b;
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(C5589f1.m8203n(C5550O0.m8152j(aVar, 0.0f, 0.0f, f11, f11, 3), f10), InterfaceC4274c.a.f14528i);
            interfaceC25604n2.mo31810P(-2008660685);
            InterfaceC21222a<Unit> interfaceC21222a = this.f84005f;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C16017g(2, interfaceC21222a);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iMo8226a, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            interfaceC25604n2.mo31810P(-2008656973);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(strM1026b);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C23942L0(strM1026b, 2);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_actionsheet_share, interfaceC25604n2, 54), null, C24281v.m30493b(interfaceC4280iM4801c, false, (InterfaceC21233l) objMo31795A2), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, interfaceC25604n2, 48, 0);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}

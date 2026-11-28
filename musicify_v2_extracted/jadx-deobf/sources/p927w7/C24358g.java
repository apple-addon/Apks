package p927w7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0302Z;
import p212K.C2980U;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9922g;
import p581cb.C10267s;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24358g {
    /* JADX INFO: renamed from: a */
    public static final void m30549a(InterfaceC21222a<Unit> onClickAddSong, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(onClickAddSong, "onClickAddSong");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1760380883);
        int i11 = (c25613qMo31819i.mo31797C(onClickAddSong) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8195f(aVar, C24354e.f82309a), 1.0f);
            c25613qMo31819i.mo31810P(-699506894);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10267s(1, onClickAddSong);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            float f10 = C15383L.f52095j;
            InterfaceC4280i interfaceC4280iM19315u = ExtensionsKt.m19315u(C5550O0.m8152j(interfaceC4280iM4801c, f10, 0.0f, f10, 0.0f, 10));
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19315u, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.playlist_editing_musicbadgeplus, c25613qMo31819i, 54), null, C5589f1.m8203n(C5589f1.m8212w(aVar, InterfaceC4274c.a.f14524e, 2), 48), C7017y.f23612i, c25613qMo31819i, 3504, 0);
            String string = context.getString(R.string.playlist_add_song);
            C19981l.m26524f(string, "getString(...)");
            C23995S5.m30325b(string, C5550O0.m8149g(C5589f1.m8212w(aVar, InterfaceC4274c.a.f14523d, 2), 12, 0), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36263q.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0302Z(i10, 2, onClickAddSong);
        }
    }
}

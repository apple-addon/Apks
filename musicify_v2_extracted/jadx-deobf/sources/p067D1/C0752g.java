package p067D1;

import androidx.drawerlayout.widget.DrawerLayout;
import bi.C10085x;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.metrics.C13332c;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2046C0;
import p170I.C2072P0;
import p295O1.EnumC4300n;
import p368Rb.C5071q;
import p377S.AbstractC5594h0;
import p377S.InterfaceC5631t1;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p457W.C7317b0;
import p457W.C7321d0;
import p757m1.InterfaceC20549v;
import p785o0.C20936f;
import p785o0.C20947q;
import p786o1.EnumC20969K0;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25672c;
import p985z1.C25688s;
import p985z1.C25689t;

/* JADX INFO: renamed from: D1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0752g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2501b;

    public /* synthetic */ C0752g(Object obj, int i10) {
        this.f2500a = i10;
        this.f2501b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC20549v interfaceC20549v;
        C25659Q c25659q;
        Object[] objArr = 0;
        C25659Q c25659q2 = null;
        Object obj2 = this.f2501b;
        switch (this.f2500a) {
            case 0:
                C0769x c0769x = (C0769x) obj;
                return ((C0754i) obj2).m1388b(new C0769x(null, c0769x.f2529b, c0769x.f2530c, c0769x.f2531d, c0769x.f2532e)).getValue();
            case 1:
                return new C2072P0.a((C2046C0) obj2);
            case 2:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                C19981l.m26523e(interfaceC20971L0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
                AbstractC5594h0 abstractC5594h0 = (AbstractC5594h0) interfaceC20971L0;
                InterfaceC5631t1 interfaceC5631t1 = ((AbstractC5594h0) obj2).f19019M;
                if (!C19981l.m26521c(abstractC5594h0.f19018L, interfaceC5631t1)) {
                    abstractC5594h0.f19018L = interfaceC5631t1;
                    abstractC5594h0.mo8219s2();
                }
                return EnumC20969K0.SkipSubtreeAndContinueTraversal;
            case 3:
                ((InterfaceC25623t0) obj2).setValue((C5071q) obj);
                return Unit.f64582a;
            case 4:
                return new C7321d0((C7317b0) obj2, objArr == true ? 1 : 0);
            case 5:
                C25549S DisposableEffect = (C25549S) obj;
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C13332c.m16938i((PlaylistEditFragment) obj2, null);
                return new PlaylistEditFragment.C10878f();
            case 6:
                DrawerLayout drawerLayoutM15794f1 = ((MainActivity) obj2).m15794f1();
                if (drawerLayoutM15794f1 != null) {
                    drawerLayoutM15794f1.close();
                }
                return Unit.f64582a;
            default:
                List list = (List) obj;
                C20947q c20947q = (C20947q) obj2;
                C20936f c20936fM27541r2 = c20947q.m27541r2();
                C25665X c25665x = c20947q.f68098M;
                InterfaceC6957C interfaceC6957C = c20947q.f68104X;
                C25665X c25665xM31995e = C25665X.m31995e(c25665x, interfaceC6957C != null ? interfaceC6957C.mo9332a() : C7017y.f23612i, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                EnumC4300n enumC4300n = c20936fM27541r2.f68019o;
                if (enumC4300n == null || (interfaceC20549v = c20936fM27541r2.f68013i) == null) {
                    c25659q = null;
                } else {
                    C25672c c25672c = new C25672c(c20936fM27541r2.f68005a);
                    if (c20936fM27541r2.f68014j == null || c20936fM27541r2.f68018n == null) {
                        c25659q = null;
                    } else {
                        long j10 = c20936fM27541r2.f68020p & (-8589934589L);
                        C10085x c10085x = C10085x.f36819a;
                        int i10 = c20936fM27541r2.f68010f;
                        boolean z10 = c20936fM27541r2.f68009e;
                        int i11 = c20936fM27541r2.f68008d;
                        AbstractC0751f.a aVar = c20936fM27541r2.f68007c;
                        c25659q = new C25659Q(new C25658P(c25672c, c25665xM31995e, c10085x, i10, z10, i11, interfaceC20549v, enumC4300n, aVar, j10), new C25688s(new C25689t(c25672c, c25665xM31995e, c10085x, interfaceC20549v, aVar), j10, c20936fM27541r2.f68010f, c20936fM27541r2.f68008d), c20936fM27541r2.f68016l);
                    }
                }
                if (c25659q != null) {
                    list.add(c25659q);
                    c25659q2 = c25659q;
                }
                return Boolean.valueOf(c25659q2 != null);
        }
    }
}

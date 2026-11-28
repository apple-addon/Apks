package p032Ba;

import android.view.View;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.fragment.ViewOnClickListenerC13765Z;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.RunnableC2680c;
import p234L0.C3408a;
import p295O1.C4299m;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22724xb;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0338x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1187a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1188b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1189c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1190d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1191e;

    public /* synthetic */ C0338x(C0280C.d dVar, int i10, InterfaceC20458A interfaceC20458A, InterfaceC25623t0 interfaceC25623t0) {
        this.f1189c = dVar;
        this.f1188b = i10;
        this.f1190d = interfaceC20458A;
        this.f1191e = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC20458A interfaceC20458A;
        switch (this.f1187a) {
            case 0:
                InterfaceC20458A lc2 = (InterfaceC20458A) obj;
                C19981l.m26525g(lc2, "lc");
                InterfaceC21233l<InterfaceC20458A, Unit> interfaceC21233l = ((C0280C.d) this.f1189c).f987d;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(lc2);
                }
                if (this.f1188b == 0 && (interfaceC20458A = (InterfaceC20458A) this.f1190d) != null && interfaceC20458A.mo26998b()) {
                    ((InterfaceC25623t0) this.f1191e).setValue(Boolean.valueOf(C3408a.m5300e(lc2.mo27004y(0L), C4299m.m6495c(lc2.mo26997a())).m8827i(C3408a.m5300e(interfaceC20458A.mo27004y(0L), C4299m.m6495c(interfaceC20458A.mo26997a())))));
                }
                break;
            default:
                PlayerLyricsViewFragment playerLyricsViewFragment = ((ViewOnClickListenerC13765Z) this.f1189c).f47996a;
                playerLyricsViewFragment.f47838l1.dismiss();
                ((RunnableC2680c) this.f1190d).run();
                ((AbstractC22724xb) this.f1191e).f75563X.setVisibility(0);
                playerLyricsViewFragment.f47838l1.showAsDropDown(playerLyricsViewFragment.f47837l0.f73223o0, (-((View) obj).getWidth()) - this.f1188b, 0);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C0338x(ViewOnClickListenerC13765Z viewOnClickListenerC13765Z, RunnableC2680c runnableC2680c, AbstractC22724xb abstractC22724xb, int i10) {
        this.f1189c = viewOnClickListenerC13765Z;
        this.f1190d = runnableC2680c;
        this.f1191e = abstractC22724xb;
        this.f1188b = i10;
    }
}

package Ba;

import J4.RunnableC1379c;
import android.view.View;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import kotlin.Unit;
import p338q8.AbstractC6199xb;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0980x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1205a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1209e;

    public /* synthetic */ C0980x(C.d dVar, int i10, p252m1.A a10, InterfaceC7000t0 interfaceC7000t0) {
        this.f1207c = dVar;
        this.f1206b = i10;
        this.f1208d = a10;
        this.f1209e = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p252m1.A a10;
        switch (this.f1205a) {
            case 0:
                p252m1.A lc2 = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(lc2, "lc");
                p308oi.l<p252m1.A, Unit> lVar = ((C.d) this.f1207c).f1005d;
                if (lVar != null) {
                    lVar.invoke(lc2);
                }
                if (this.f1206b == 0 && (a10 = (p252m1.A) this.f1208d) != null && a10.b()) {
                    ((InterfaceC7000t0) this.f1209e).setValue(Boolean.valueOf(L0.a.e(lc2.y(0L), O1.m.c(lc2.a())).i(L0.a.e(a10.y(0L), O1.m.c(a10.a())))));
                }
                break;
            default:
                PlayerLyricsViewFragment playerLyricsViewFragment = ((com.apple.android.music.player.fragment.Z) this.f1207c).f46724a;
                playerLyricsViewFragment.f46567l1.dismiss();
                ((RunnableC1379c) this.f1208d).run();
                ((AbstractC6199xb) this.f1209e).f73855X.setVisibility(0);
                playerLyricsViewFragment.f46567l1.showAsDropDown(playerLyricsViewFragment.f46566l0.f71515o0, (-((View) obj).getWidth()) - this.f1206b, 0);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C0980x(com.apple.android.music.player.fragment.Z z10, RunnableC1379c runnableC1379c, AbstractC6199xb abstractC6199xb, int i10) {
        this.f1207c = z10;
        this.f1208d = runnableC1379c;
        this.f1209e = abstractC6199xb;
        this.f1206b = i10;
    }
}

package p558b0;

import android.content.Context;
import com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.C15557f1;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p438V0.C6989e0;
import p803oi.InterfaceC21233l;
import p985z1.C25654L;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9682g1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35044a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35045b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35046c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f35047d;

    public /* synthetic */ C9682g1(Object obj, Object obj2, Object obj3, int i10) {
        this.f35044a = i10;
        this.f35045b = obj;
        this.f35046c = obj2;
        this.f35047d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C25672c.d dVar;
        Object obj2 = this.f35047d;
        Object obj3 = this.f35046c;
        Object obj4 = this.f35045b;
        switch (this.f35044a) {
            case 0:
                C25672c.d dVar2 = (C25672c.d) obj;
                C19960B c19960b = (C19960B) obj4;
                C25672c.d dVar3 = (C25672c.d) obj3;
                if (c19960b.f64583a && (dVar2.f88275a instanceof C25654L)) {
                    int i10 = dVar3.f88276b;
                    int i11 = dVar2.f88276b;
                    if (i11 == i10) {
                        int i12 = dVar3.f88277c;
                        int i13 = dVar2.f88277c;
                        if (i13 == i12) {
                            C25654L c25654l = (C25654L) obj2;
                            if (c25654l == null) {
                                c25654l = new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65535);
                            }
                            dVar = new C25672c.d(i11, i13, c25654l);
                        } else {
                            dVar = dVar2;
                        }
                    } else {
                        dVar = dVar2;
                    }
                } else {
                    dVar = dVar2;
                }
                c19960b.f64583a = dVar3.equals(dVar2);
                return dVar;
            default:
                Integer numValueOf = (Integer) obj;
                C14660d c14660d = SearchLandingFragment.f50202l;
                if (((SearchLandingFragment) obj4).isTablet()) {
                    numValueOf = Integer.valueOf(C15557f1.m19400d((Context) obj3) + numValueOf.intValue());
                }
                StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = (StickyHeaderLinearLayoutManager) obj2;
                stickyHeaderLinearLayoutManager.f38129i0 = numValueOf.intValue();
                stickyHeaderLinearLayoutManager.m13577F0();
                return Unit.f64582a;
        }
    }
}

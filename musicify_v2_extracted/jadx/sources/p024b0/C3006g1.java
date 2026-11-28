package p024b0;

import D1.f;
import D1.n;
import D1.o;
import D1.p;
import G1.c;
import K1.a;
import K1.i;
import V0.e0;
import android.content.Context;
import com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager;
import com.apple.android.music.search.d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.f1;
import kotlin.Unit;
import kotlin.jvm.internal.B;
import p308oi.l;
import p507z1.C7015c;
import p507z1.L;

/* JADX INFO: renamed from: b0.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3006g1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34518d;

    public /* synthetic */ C3006g1(Object obj, Object obj2, Object obj3, int i10) {
        this.f34515a = i10;
        this.f34516b = obj;
        this.f34517c = obj2;
        this.f34518d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C7015c.d dVar;
        Object obj2 = this.f34518d;
        Object obj3 = this.f34517c;
        Object obj4 = this.f34516b;
        switch (this.f34515a) {
            case 0:
                C7015c.d dVar2 = (C7015c.d) obj;
                B b10 = (B) obj4;
                C7015c.d dVar3 = (C7015c.d) obj3;
                if (b10.f62965a && (dVar2.f86357a instanceof L)) {
                    int i10 = dVar3.f86358b;
                    int i11 = dVar2.f86358b;
                    if (i11 == i10) {
                        int i12 = dVar3.f86359c;
                        int i13 = dVar2.f86359c;
                        if (i13 == i12) {
                            L l = (L) obj2;
                            if (l == null) {
                                l = new L(0L, 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65535);
                            }
                            dVar = new C7015c.d(i11, i13, l);
                        } else {
                            dVar = dVar2;
                        }
                    } else {
                        dVar = dVar2;
                    }
                } else {
                    dVar = dVar2;
                }
                b10.f62965a = dVar3.equals(dVar2);
                return dVar;
            default:
                Integer numValueOf = (Integer) obj;
                d dVar4 = SearchLandingFragment.l;
                if (((SearchLandingFragment) obj4).isTablet()) {
                    numValueOf = Integer.valueOf(f1.d((Context) obj3) + numValueOf.intValue());
                }
                StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = (StickyHeaderLinearLayoutManager) obj2;
                stickyHeaderLinearLayoutManager.f37540i0 = numValueOf.intValue();
                stickyHeaderLinearLayoutManager.F0();
                return Unit.f62964a;
        }
    }
}

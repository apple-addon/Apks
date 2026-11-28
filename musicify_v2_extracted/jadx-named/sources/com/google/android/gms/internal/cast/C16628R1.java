package com.google.android.gms.internal.cast;

import be.C10007q;
import com.apple.android.music.playback.C13449BR;
import ge.C18732b;
import p582ce.AbstractC10320m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16628R1 extends AbstractC10320m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16746f2 f54411a;

    public C16628R1(C16746f2 c16746f2) {
        this.f54411a = c16746f2;
    }

    @Override // p582ce.AbstractC10320m
    public final void onTransferFailed(int i10, int i11) {
        C18732b c18732b = C16746f2.f54563j;
        C16746f2.f54563j.m24856a("onTransferFailed with type = %d and reason = %d", Integer.valueOf(i10), Integer.valueOf(i11));
        C16746f2 c16746f2 = this.f54411a;
        c16746f2.m20539e();
        C16783j3 c16783j3M20389b = c16746f2.f54566c.m20389b(c16746f2.f54570g);
        C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20514z(i10);
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20505A(i11);
        c16783j3M20389b.m20573i((C16720c3) c16711b3M20503q.m20398g());
        c16746f2.f54564a.m20706a((C16792k3) c16783j3M20389b.m20398g(), C13449BR.isInitialized);
        c16746f2.f54572i = false;
    }

    @Override // p582ce.AbstractC10320m
    public final void onTransferred(int i10, C10007q c10007q) {
        C18732b c18732b = C16746f2.f54563j;
        C16746f2.f54563j.m24856a("onTransferred with type = %d", Integer.valueOf(i10));
        C16746f2 c16746f2 = this.f54411a;
        c16746f2.m20539e();
        C16783j3 c16783j3M20389b = c16746f2.f54566c.m20389b(c16746f2.f54570g);
        C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20514z(i10);
        c16783j3M20389b.m20573i((C16720c3) c16711b3M20503q.m20398g());
        c16746f2.f54564a.m20706a((C16792k3) c16783j3M20389b.m20398g(), C13449BR.isInUberHeader);
        c16746f2.f54572i = false;
        c16746f2.f54570g = null;
    }

    @Override // p582ce.AbstractC10320m
    public final void onTransferring(int i10) {
        C18732b c18732b = C16746f2.f54563j;
        C16746f2.f54563j.m24856a("onTransferring with type = %d", Integer.valueOf(i10));
        C16746f2 c16746f2 = this.f54411a;
        c16746f2.f54572i = true;
        c16746f2.m20539e();
        C16783j3 c16783j3M20389b = c16746f2.f54566c.m20389b(c16746f2.f54570g);
        C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20514z(i10);
        c16783j3M20389b.m20573i((C16720c3) c16711b3M20503q.m20398g());
        c16746f2.f54564a.m20706a((C16792k3) c16783j3M20389b.m20398g(), C13449BR.isHidden);
    }
}

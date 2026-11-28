package p980yi;

import java.util.ArrayList;
import p022B0.C0211b;
import p108F.C1184K;
import p803oi.InterfaceC21222a;
import p984z0.C25530I0;
import p984z0.C25575d0;
import p984z0.C25578e0;

/* JADX INFO: renamed from: yi.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25454W implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f87594a;

    /* JADX INFO: renamed from: b */
    public final Object f87595b;

    public /* synthetic */ C25454W(Object obj, int i10) {
        this.f87594a = i10;
        this.f87595b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f87594a) {
            case 0:
                C25455X c25455x = (C25455X) this.f87595b;
                return c25455x.m31597w(c25455x.m31596v(), null);
            default:
                C25530I0 c25530i0 = (C25530I0) this.f87595b;
                C1184K c1184k = new C1184K(c25530i0.f87794a.size());
                ArrayList arrayList = c25530i0.f87794a;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C25578e0 c25578e0 = (C25578e0) arrayList.get(i10);
                    Object obj = c25578e0.f87924b;
                    int i11 = c25578e0.f87923a;
                    C0211b.m397a(c1184k, obj != null ? new C25575d0(Integer.valueOf(i11), c25578e0.f87924b) : Integer.valueOf(i11), c25578e0);
                }
                return new C0211b(c1184k);
        }
    }
}

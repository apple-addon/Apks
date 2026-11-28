package p477X;

import androidx.room.AbstractC9482a;
import p152H1.C1865a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: X.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7559v implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25697a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25698b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25699c;

    public /* synthetic */ C7559v(Object obj, int i10, Object obj2) {
        this.f25697a = i10;
        this.f25698b = obj;
        this.f25699c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        switch (this.f25697a) {
            case 0:
                C7541d c7541d = (C7541d) this.f25698b;
                if (c7541d.mo4865c()) {
                    C4101g.m6221c((InterfaceC4052G) this.f25699c, null, null, new C7562y(c7541d, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                InterfaceC21050a interfaceC21050aMo1515a = ((AbstractC9482a.a) this.f25698b).mo1515a((String) this.f25699c);
                C1865a.m3094j("PRAGMA query_only = 1", interfaceC21050aMo1515a);
                return interfaceC21050aMo1515a;
        }
    }
}

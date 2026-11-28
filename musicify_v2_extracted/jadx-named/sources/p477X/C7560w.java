package p477X;

import androidx.room.AbstractC9482a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: X.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7560w implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25701b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25702c;

    public /* synthetic */ C7560w(Object obj, int i10, Object obj2) {
        this.f25700a = i10;
        this.f25701b = obj;
        this.f25702c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        switch (this.f25700a) {
            case 0:
                C7541d c7541d = (C7541d) this.f25701b;
                if (c7541d.mo4866d()) {
                    C4101g.m6221c((InterfaceC4052G) this.f25702c, null, null, new C7563z(c7541d, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                return ((AbstractC9482a.a) this.f25701b).mo1515a((String) this.f25702c);
        }
    }
}

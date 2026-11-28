package p918vj;

import java.util.ArrayList;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25437E;
import p980yi.C25475i0;

/* JADX INFO: renamed from: vj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23847k implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f79679a;

    /* JADX INFO: renamed from: b */
    public final Object f79680b;

    public /* synthetic */ C23847k(Object obj, int i10) {
        this.f79679a = i10;
        this.f79680b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f79679a) {
            case 0:
                return (ArrayList) this.f79680b;
            default:
                return C25475i0.m31607a(((AbstractC25437E) this.f79680b).mo26511g());
        }
    }
}

package p712ja;

import bi.C10065d;
import java.util.function.Function;
import p034Bc.C0348a;
import p438V0.C7013u;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: ja.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19408W implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f62159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l f62160b;

    public /* synthetic */ C19408W(InterfaceC21233l interfaceC21233l, int i10) {
        this.f62159a = i10;
        this.f62160b = interfaceC21233l;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f62159a) {
            case 0:
                return (Boolean) ((C10065d) this.f62160b).invoke(obj);
            default:
                return (C7013u) ((C0348a) this.f62160b).invoke(obj);
        }
    }
}

package p202ja;

import Bc.a;
import V0.C2554u;
import java.util.function.Function;
import p042bi.C3140d;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f60584b;

    public /* synthetic */ W(l lVar, int i10) {
        this.f60583a = i10;
        this.f60584b = lVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f60583a) {
            case 0:
                return (Boolean) ((C3140d) this.f60584b).invoke(obj);
            default:
                return (C2554u) ((a) this.f60584b).invoke(obj);
        }
    }
}

package p057cb;

import O.C1744d;
import java.util.ArrayList;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 implements l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1744d f36728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f36729b;

    public J0(C1744d c1744d, ArrayList arrayList) {
        this.f36728a = c1744d;
        this.f36729b = arrayList;
    }

    @Override // p308oi.l
    public final Object invoke(Integer num) {
        return this.f36728a.invoke(this.f36729b.get(num.intValue()));
    }
}

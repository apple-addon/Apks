package p453w7;

import java.util.List;
import p057cb.A0;
import p308oi.l;

/* JADX INFO: renamed from: w7.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6588z implements l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A0 f80569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f80570b;

    public C6588z(A0 a10, List list) {
        this.f80569a = a10;
        this.f80570b = list;
    }

    @Override // p308oi.l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f80569a.invoke(Integer.valueOf(iIntValue), this.f80570b.get(iIntValue));
    }
}

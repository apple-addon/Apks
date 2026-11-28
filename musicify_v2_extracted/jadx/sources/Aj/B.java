package Aj;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f498b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f497a = i10;
        this.f498b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f497a) {
            case 0:
                kotlin.jvm.internal.l.g((String) obj, "it");
                return Integer.valueOf(((AtomicInteger) ((C) this.f498b).f500b).getAndIncrement());
            case 1:
                Ei.D it = (Ei.D) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.j().r((Bi.p) this.f498b);
            default:
                ((ArrayList) this.f498b).get(((Number) obj).intValue());
                return Long.MIN_VALUE;
        }
    }
}

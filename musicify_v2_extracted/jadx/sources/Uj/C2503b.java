package Uj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Uj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2503b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f22920a = new y("CLOSED");

    public static final <S extends v<S>> Object a(S s10, long j10, p308oi.p<? super Long, ? super S, ? extends S> pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (s10.f22962c >= j10 && !s10.d()) {
                return s10;
            }
            Object obj = AbstractC2504c.f22921a.get(s10);
            y yVar = f22920a;
            if (obj == yVar) {
                return yVar;
            }
            S sInvoke = (S) ((AbstractC2504c) obj);
            if (sInvoke == null) {
                sInvoke = pVar.invoke(Long.valueOf(s10.f22962c + 1), s10);
                do {
                    atomicReferenceFieldUpdater = AbstractC2504c.f22921a;
                    if (atomicReferenceFieldUpdater.compareAndSet(s10, null, sInvoke)) {
                        if (s10.d()) {
                            s10.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(s10) == null);
            }
            s10 = (Object) sInvoke;
        }
    }
}

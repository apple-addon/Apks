package p506z0;

import Nj.C1709l;
import kotlin.Unit;
import p020ai.r;
import p308oi.l;

/* JADX INFO: renamed from: z0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6962d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f86004a;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C1709l c1709l;
        Object objA;
        long j10 = this.f86004a;
        C6965e.a aVar = (C6965e.a) obj;
        l<? super Long, ? extends R> lVar = aVar.f86012b;
        if (lVar != 0 && (c1709l = aVar.f86011a) != null) {
            try {
                objA = lVar.invoke(Long.valueOf(j10));
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            c1709l.resumeWith(objA);
        }
        return Unit.f62964a;
    }
}

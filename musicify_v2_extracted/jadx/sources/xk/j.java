package xk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.n;
import p308oi.p;
import wk.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends n implements p<Integer, Long, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f84164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f84165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f84166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f84167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E f84168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E f84169f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(B b10, long j10, E e10, C c10, E e11, E e12) {
        super(2);
        this.f84164a = b10;
        this.f84165b = j10;
        this.f84166c = e10;
        this.f84167d = c10;
        this.f84168e = e11;
        this.f84169f = e12;
    }

    @Override // p308oi.p
    public final Unit invoke(Integer num, Long l) throws IOException {
        int iIntValue = num.intValue();
        long jLongValue = l.longValue();
        if (iIntValue == 1) {
            B b10 = this.f84164a;
            if (b10.f62965a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            b10.f62965a = true;
            if (jLongValue < this.f84165b) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            E e10 = this.f84166c;
            long jK = e10.f62968a;
            C c10 = this.f84167d;
            if (jK == 4294967295L) {
                jK = c10.k();
            }
            e10.f62968a = jK;
            E e11 = this.f84168e;
            e11.f62968a = e11.f62968a == 4294967295L ? c10.k() : 0L;
            E e12 = this.f84169f;
            e12.f62968a = e12.f62968a == 4294967295L ? c10.k() : 0L;
        }
        return Unit.f62964a;
    }
}

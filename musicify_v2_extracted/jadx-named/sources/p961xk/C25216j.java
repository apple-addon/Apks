package p961xk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19963E;
import p803oi.InterfaceC21237p;
import p939wk.C24728C;

/* JADX INFO: renamed from: xk.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25216j extends AbstractC19983n implements InterfaceC21237p<Integer, Long, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19960B f86026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f86027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19963E f86028c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24728C f86029d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19963E f86030e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19963E f86031f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25216j(C19960B c19960b, long j10, C19963E c19963e, C24728C c24728c, C19963E c19963e2, C19963E c19963e3) {
        super(2);
        this.f86026a = c19960b;
        this.f86027b = j10;
        this.f86028c = c19963e;
        this.f86029d = c24728c;
        this.f86030e = c19963e2;
        this.f86031f = c19963e3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(Integer num, Long l) throws IOException {
        int iIntValue = num.intValue();
        long jLongValue = l.longValue();
        if (iIntValue == 1) {
            C19960B c19960b = this.f86026a;
            if (c19960b.f64583a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            c19960b.f64583a = true;
            if (jLongValue < this.f86027b) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            C19963E c19963e = this.f86028c;
            long jM30739k = c19963e.f64586a;
            C24728C c24728c = this.f86029d;
            if (jM30739k == 4294967295L) {
                jM30739k = c24728c.m30739k();
            }
            c19963e.f64586a = jM30739k;
            C19963E c19963e2 = this.f86030e;
            c19963e2.f64586a = c19963e2.f64586a == 4294967295L ? c24728c.m30739k() : 0L;
            C19963E c19963e3 = this.f86031f;
            c19963e3.f64586a = c19963e3.f64586a == 4294967295L ? c24728c.m30739k() : 0L;
        }
        return Unit.f64582a;
    }
}

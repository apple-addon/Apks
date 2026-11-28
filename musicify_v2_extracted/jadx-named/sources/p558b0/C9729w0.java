package p558b0;

import bi.C10056H;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p089E1.InterfaceC0942B;
import p170I.C2094a1;
import p253M0.AbstractC3574g;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p757m1.C20509b;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25688s;
import p985z1.C25689t;

/* JADX INFO: renamed from: b0.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9729w0 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9641U0 f35260a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C25659Q, Unit> f35261b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0952L f35262c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0942B f35263d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4289c f35264e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f35265f;

    /* JADX WARN: Multi-variable type inference failed */
    public C9729w0(C9641U0 c9641u0, InterfaceC21233l<? super C25659Q, Unit> interfaceC21233l, C0952L c0952l, InterfaceC0942B interfaceC0942B, InterfaceC4289c interfaceC4289c, int i10) {
        this.f35260a = c9641u0;
        this.f35261b = interfaceC21233l;
        this.f35262c = c0952l;
        this.f35263d = interfaceC0942B;
        this.f35264e = interfaceC4289c;
        this.f35265f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x013d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0238  */
    /* JADX WARN: Code duplicated, block: B:87:0x023e  */
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        C9625O1 c9625o1;
        int iM6455j;
        int iM6453h;
        int i10;
        C25689t c25689t;
        C25659Q c25659q;
        C25659Q c25659q2;
        C25689t c25689t2;
        C9729w0 c9729w0;
        C9641U0 c9641u0;
        C9641U0 c9641u1 = this.f35260a;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            C9625O1 c9625o1M14004d = c9641u1.m14004d();
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            C25659Q c25659q3 = c9625o1M14004d != null ? c9625o1M14004d.f34860a : null;
            C9694k1 c9694k1 = c9641u1.f34917a;
            EnumC4300n layoutDirection = interfaceC20514d0.getLayoutDirection();
            int i11 = c9694k1.f35101f;
            boolean z10 = c9694k1.f35100e;
            int i12 = c9694k1.f35098c;
            if (c25659q3 != null) {
                C25688s c25688s = c25659q3.f88232b;
                if (c25688s.f88315a.mo3106a()) {
                    c9625o1 = c9625o1M14004d;
                    c9694k1.m14028a(layoutDirection);
                    iM6455j = C4287a.m6455j(j10);
                    iM6453h = ((!z10 || i11 == 2) && C4287a.m6449d(j10)) ? C4287a.m6453h(j10) : Log.LOG_LEVEL_OFF;
                    if (z10 && i11 == 2) {
                        i10 = 1;
                    } else {
                        i10 = i12;
                    }
                    if (iM6455j != iM6453h) {
                        c25689t2 = c9694k1.f35105j;
                        if (c25689t2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iM6453h = C23539j.m29860h(C9697l1.m14029a(c25689t2.mo3107b()), iM6455j, iM6453h);
                    }
                    c25689t = c9694k1.f35105j;
                    if (c25689t == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    C25688s c25688s2 = new C25688s(c25689t, C4287a.a.m6458b(0, iM6453h, 0, C4287a.m6452g(j10)), i10, c9694k1.f35101f);
                    c25659q = c25659q3;
                    c25659q2 = new C25659Q(new C25658P(c9694k1.f35096a, c9694k1.f35097b, c9694k1.f35104i, c9694k1.f35098c, c9694k1.f35100e, c9694k1.f35101f, c9694k1.f35102g, layoutDirection, c9694k1.f35103h, j10), c25688s2, C4288b.m6462d(j10, (((long) C9697l1.m14029a(c25688s2.f88318d)) << 32) | (((long) C9697l1.m14029a(c25688s2.f88319e)) & 4294967295L)));
                } else {
                    C25658P c25658p = c25659q3.f88231a;
                    if (C19981l.m26521c(c25658p.f88221a, c9694k1.f35096a) && c25658p.f88222b.m31997c(c9694k1.f35097b) && C19981l.m26521c(c25658p.f88223c, c9694k1.f35104i) && c25658p.f88224d == i12 && c25658p.f88225e == z10 && c25658p.f88226f == i11 && C19981l.m26521c(c25658p.f88227g, c9694k1.f35102g) && c25658p.f88228h == layoutDirection && C19981l.m26521c(c25658p.f88229i, c9694k1.f35103h)) {
                        int iM6455j2 = C4287a.m6455j(j10);
                        c9625o1 = c9625o1M14004d;
                        long j11 = c25658p.f88230j;
                        if (iM6455j2 == C4287a.m6455j(j11) && ((!z10 && i11 != 2) || (C4287a.m6453h(j10) == C4287a.m6453h(j11) && C4287a.m6452g(j10) == C4287a.m6452g(j11)))) {
                            C25659Q c25659q4 = c25659q3;
                            c25659q2 = new C25659Q(new C25658P(c25658p.f88221a, c9694k1.f35097b, c25658p.f88223c, c25658p.f88224d, c25658p.f88225e, c25658p.f88226f, c25658p.f88227g, c25658p.f88228h, c25658p.f88229i, j10), c25688s, C4288b.m6462d(j10, (((long) C9697l1.m14029a(c25688s.f88319e)) & 4294967295L) | (((long) C9697l1.m14029a(c25688s.f88318d)) << 32)));
                            c25659q = c25659q4;
                        }
                    } else {
                        c9625o1 = c9625o1M14004d;
                    }
                    c9694k1.m14028a(layoutDirection);
                    iM6455j = C4287a.m6455j(j10);
                    if (z10) {
                    }
                    if (z10) {
                        i10 = i12;
                    } else {
                        i10 = i12;
                    }
                    if (iM6455j != iM6453h) {
                        c25689t2 = c9694k1.f35105j;
                        if (c25689t2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iM6453h = C23539j.m29860h(C9697l1.m14029a(c25689t2.mo3107b()), iM6455j, iM6453h);
                    }
                    c25689t = c9694k1.f35105j;
                    if (c25689t == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    C25688s c25688s3 = new C25688s(c25689t, C4287a.a.m6458b(0, iM6453h, 0, C4287a.m6452g(j10)), i10, c9694k1.f35101f);
                    c25659q = c25659q3;
                    c25659q2 = new C25659Q(new C25658P(c9694k1.f35096a, c9694k1.f35097b, c9694k1.f35104i, c9694k1.f35098c, c9694k1.f35100e, c9694k1.f35101f, c9694k1.f35102g, layoutDirection, c9694k1.f35103h, j10), c25688s3, C4288b.m6462d(j10, (((long) C9697l1.m14029a(c25688s3.f88318d)) << 32) | (((long) C9697l1.m14029a(c25688s3.f88319e)) & 4294967295L)));
                }
            } else {
                c9625o1 = c9625o1M14004d;
                c9694k1.m14028a(layoutDirection);
                iM6455j = C4287a.m6455j(j10);
                if (z10) {
                }
                if (z10) {
                    i10 = i12;
                } else {
                    i10 = i12;
                }
                if (iM6455j != iM6453h) {
                    c25689t2 = c9694k1.f35105j;
                    if (c25689t2 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iM6453h = C23539j.m29860h(C9697l1.m14029a(c25689t2.mo3107b()), iM6455j, iM6453h);
                }
                c25689t = c9694k1.f35105j;
                if (c25689t == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                C25688s c25688s4 = new C25688s(c25689t, C4287a.a.m6458b(0, iM6453h, 0, C4287a.m6452g(j10)), i10, c9694k1.f35101f);
                c25659q = c25659q3;
                c25659q2 = new C25659Q(new C25658P(c9694k1.f35096a, c9694k1.f35097b, c9694k1.f35104i, c9694k1.f35098c, c9694k1.f35100e, c9694k1.f35101f, c9694k1.f35102g, layoutDirection, c9694k1.f35103h, j10), c25688s4, C4288b.m6462d(j10, (((long) C9697l1.m14029a(c25688s4.f88318d)) << 32) | (((long) C9697l1.m14029a(c25688s4.f88319e)) & 4294967295L)));
            }
            long j12 = c25659q2.f88233c;
            Integer numValueOf = Integer.valueOf((int) (j12 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j12 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (C19981l.m26521c(c25659q, c25659q2)) {
                c9729w0 = this;
                c9641u0 = c9641u1;
            } else {
                c9641u0 = c9641u1;
                c9641u0.f34925i.setValue(new C9625O1(c9625o1 != null ? c9625o1.f34862c : null, c25659q2));
                c9641u0.f34932p = false;
                c9729w0 = this;
                c9729w0.f35261b.invoke(c25659q2);
                C9585B0.m13965f(c9641u0, c9729w0.f35262c, c9729w0.f35263d);
            }
            c9641u0.f34923g.setValue(new C4292f(c9729w0.f35264e.mo6322q1(c9729w0.f35265f == 1 ? C9697l1.m14029a(c25659q2.f88232b.m32037b(0)) : 0)));
            return interfaceC20514d0.mo9770G0(iIntValue, iIntValue2, C10056H.m14324s(new Pair(C20509b.f66602a, Integer.valueOf(Math.round(c25659q2.f88234d))), new Pair(C20509b.f66603b, Integer.valueOf(Math.round(c25659q2.f88235e)))), new C2094a1(5));
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        C9641U0 c9641u0 = this.f35260a;
        c9641u0.f34917a.m14028a(interfaceC20549v.getLayoutDirection());
        C25689t c25689t = c9641u0.f34917a.f35105j;
        if (c25689t != null) {
            return C9697l1.m14029a(c25689t.mo3107b());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}

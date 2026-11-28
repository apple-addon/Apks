package p920w0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.EnumC4150D0;
import p295O1.C4305s;
import p663h1.InterfaceC18861a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w0.h4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24106h4 implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24154n4 f81009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Float, Unit> f81010b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC4150D0 f81011c;

    /* JADX WARN: Multi-variable type inference failed */
    public C24106h4(C24154n4 c24154n4, InterfaceC21233l<? super Float, Unit> interfaceC21233l, EnumC4150D0 enumC4150D0) {
        this.f81009a = c24154n4;
        this.f81010b = interfaceC21233l;
        this.f81011c = enumC4150D0;
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: F1 */
    public final Object mo25098F1(long j10, Continuation<? super C4305s> continuation) {
        float fM6526b = this.f81011c == EnumC4150D0.Horizontal ? C4305s.m6526b(j10) : C4305s.m6527c(j10);
        C24154n4 c24154n4 = this.f81009a;
        float fM30893g = c24154n4.f81236d.m30893g();
        float fMo30879d = c24154n4.f81236d.m30891e().mo30879d();
        if (fM6526b >= 0.0f || fM30893g <= fMo30879d) {
            j10 = 0;
        } else {
            this.f81010b.invoke(new Float(fM6526b));
        }
        return new C4305s(j10);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f81011c == EnumC4150D0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i10 != 1) {
            return 0L;
        }
        return m30375a(this.f81009a.f81236d.m30890d(fIntBitsToFloat));
    }

    /* JADX INFO: renamed from: a */
    public final long m30375a(float f10) {
        EnumC4150D0 enumC4150D0 = EnumC4150D0.Horizontal;
        EnumC4150D0 enumC4150D1 = this.f81011c;
        float f11 = enumC4150D1 == enumC4150D0 ? f10 : 0.0f;
        if (enumC4150D1 != EnumC4150D0.Vertical) {
            f10 = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        if (i10 == 1) {
            return m30375a(this.f81009a.f81236d.m30890d(Float.intBitsToFloat((int) (this.f81011c == EnumC4150D0.Horizontal ? j11 >> 32 : 4294967295L & j11))));
        }
        return 0L;
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) {
        this.f81010b.invoke(new Float(this.f81011c == EnumC4150D0.Horizontal ? C4305s.m6526b(j11) : C4305s.m6527c(j11)));
        return new C4305s(j11);
    }
}

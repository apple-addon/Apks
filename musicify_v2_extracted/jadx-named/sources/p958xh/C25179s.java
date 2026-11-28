package p958xh;

import kotlin.coroutines.Continuation;
import p293O.EnumC4150D0;
import p295O1.C4305s;
import p663h1.InterfaceC18861a;

/* JADX INFO: renamed from: xh.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25179s implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25175o<Object> f85950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25144J f85951b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC4150D0 f85952c;

    public C25179s(C25175o c25175o, C25144J c25144j, EnumC4150D0 enumC4150D0) {
        this.f85950a = c25175o;
        this.f85951b = c25144j;
        this.f85952c = enumC4150D0;
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: F1 */
    public final Object mo25098F1(long j10, Continuation<? super C4305s> continuation) {
        float fM6526b = this.f85952c == EnumC4150D0.Horizontal ? C4305s.m6526b(j10) : C4305s.m6527c(j10);
        C25175o<Object> c25175o = this.f85950a;
        float fM31303g = c25175o.m31303g();
        float fMo31293d = c25175o.m31301e().mo31293d();
        if (fM6526b >= 0.0f || fM31303g <= fMo31293d) {
            j10 = 0;
        } else {
            this.f85951b.invoke(new Float(fM6526b));
        }
        return new C4305s(j10);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        EnumC4150D0 enumC4150D0 = this.f85952c;
        EnumC4150D0 enumC4150D1 = EnumC4150D0.Horizontal;
        float fIntBitsToFloat = enumC4150D0 == enumC4150D1 ? Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i10 != 1) {
            return 0L;
        }
        float fM31300d = this.f85950a.m31300d(fIntBitsToFloat);
        return (((long) Float.floatToRawIntBits(enumC4150D0 == enumC4150D1 ? fM31300d : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(enumC4150D0 == EnumC4150D0.Vertical ? fM31300d : 0.0f)) & 4294967295L);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        if (i10 != 1) {
            return 0L;
        }
        EnumC4150D0 enumC4150D0 = this.f85952c;
        EnumC4150D0 enumC4150D1 = EnumC4150D0.Horizontal;
        float fM31300d = this.f85950a.m31300d(enumC4150D0 == enumC4150D1 ? Float.intBitsToFloat((int) (j11 >> 32)) : Float.intBitsToFloat((int) (j11 & 4294967295L)));
        float f10 = enumC4150D0 == enumC4150D1 ? fM31300d : 0.0f;
        if (enumC4150D0 != EnumC4150D0.Vertical) {
            fM31300d = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fM31300d)) & 4294967295L);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) {
        this.f85951b.invoke(new Float(this.f85952c == EnumC4150D0.Horizontal ? C4305s.m6526b(j11) : C4305s.m6527c(j11)));
        return new C4305s(j11);
    }
}

package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p295O1.InterfaceC4289c;
import p537Zj.C8348c;

/* JADX INFO: renamed from: O.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4158H0 implements InterfaceC4152E0, InterfaceC4289c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4289c f13928a;

    /* JADX INFO: renamed from: b */
    public boolean f13929b;

    /* JADX INFO: renamed from: c */
    public boolean f13930c;

    /* JADX INFO: renamed from: d */
    public final C8348c f13931d = new C8348c(false);

    public C4158H0(InterfaceC4289c interfaceC4289c) {
        this.f13928a = interfaceC4289c;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: A1 */
    public final float mo6312A1(float f10) {
        return this.f13928a.mo6312A1(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: B */
    public final long mo6313B(float f10) {
        return this.f13928a.mo6313B(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: C */
    public final long mo6314C(long j10) {
        return this.f13928a.mo6314C(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: H0 */
    public final float mo6315H0(long j10) {
        return this.f13928a.mo6315H0(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: K */
    public final float mo6316K(long j10) {
        return this.f13928a.mo6316K(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U */
    public final long mo6317U(float f10) {
        return this.f13928a.mo6317U(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U1 */
    public final long mo6318U1(long j10) {
        return this.f13928a.mo6318U1(j10);
    }

    /* JADX INFO: renamed from: b */
    public final void m6319b() {
        this.f13930c = true;
        C8348c c8348c = this.f13931d;
        if (c8348c.m10875e()) {
            c8348c.mo10874b(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6320d() {
        this.f13929b = true;
        C8348c c8348c = this.f13931d;
        if (c8348c.m10875e()) {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m6321f(AbstractC18775c abstractC18775c) {
        C4154F0 c4154f0;
        if (abstractC18775c instanceof C4154F0) {
            c4154f0 = (C4154F0) abstractC18775c;
            int i10 = c4154f0.f13922c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4154f0.f13922c = i10 - Integer.MIN_VALUE;
            } else {
                c4154f0 = new C4154F0(this, abstractC18775c);
            }
        } else {
            c4154f0 = new C4154F0(this, abstractC18775c);
        }
        Object obj = c4154f0.f13920a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4154f0.f13922c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c4154f0.f13922c = 1;
            if (this.f13931d.mo10873a(c4154f0) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f13929b = false;
        this.f13930c = false;
        return Unit.f64582a;
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f13928a.getDensity();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p293O.InterfaceC4152E0
    /* JADX INFO: renamed from: m0 */
    public final Object mo6311m0(AbstractC18775c abstractC18775c) {
        C4156G0 c4156g0;
        if (abstractC18775c instanceof C4156G0) {
            c4156g0 = (C4156G0) abstractC18775c;
            int i10 = c4156g0.f13926c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4156g0.f13926c = i10 - Integer.MIN_VALUE;
            } else {
                c4156g0 = new C4156G0(this, abstractC18775c);
            }
        } else {
            c4156g0 = new C4156G0(this, abstractC18775c);
        }
        Object obj = c4156g0.f13924a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4156g0.f13926c;
        C8348c c8348c = this.f13931d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (!this.f13929b && !this.f13930c) {
                c4156g0.f13926c = 1;
                if (c8348c.mo10873a(c4156g0) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Boolean.valueOf(this.f13929b);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        c8348c.mo10874b(null);
        return Boolean.valueOf(this.f13929b);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: q1 */
    public final float mo6322q1(int i10) {
        return this.f13928a.mo6322q1(i10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: r1 */
    public final float mo6323r1(float f10) {
        return this.f13928a.mo6323r1(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: x0 */
    public final int mo6324x0(float f10) {
        return this.f13928a.mo6324x0(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f13928a.mo6325y1();
    }
}

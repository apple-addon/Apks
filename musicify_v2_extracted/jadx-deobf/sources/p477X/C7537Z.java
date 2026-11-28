package p477X;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.coroutines.Continuation;
import p032Ba.C0299W;
import p292Nj.C4101g;
import p293O.C4220i1;
import p293O.InterfaceC4210f0;
import p293O.InterfaceC4259v1;

/* JADX INFO: renamed from: X.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7537Z implements InterfaceC4210f0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4259v1 f25613a;

    /* JADX INFO: renamed from: b */
    public final C7541d f25614b;

    public C7537Z(InterfaceC4259v1 interfaceC4259v1, C7541d c7541d) {
        this.f25613a = interfaceC4259v1;
        this.f25614b = c7541d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4210f0
    /* JADX INFO: renamed from: a */
    public final Object mo6309a(C4220i1.a aVar, float f10, Continuation continuation) {
        C7536Y c7536y;
        if (continuation instanceof C7536Y) {
            c7536y = (C7536Y) continuation;
            int i10 = c7536y.f25612c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7536y.f25612c = i10 - Integer.MIN_VALUE;
            } else {
                c7536y = new C7536Y(this, (AbstractC18775c) continuation);
            }
        } else {
            c7536y = new C7536Y(this, (AbstractC18775c) continuation);
        }
        Object objMo6420b = c7536y.f25610a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7536y.f25612c;
        if (i11 == 0) {
            C8541r.m11034b(objMo6420b);
            C0299W c0299w = new C0299W(this, aVar);
            c7536y.f25612c = 1;
            objMo6420b = this.f25613a.mo6420b(aVar, f10, c0299w, c7536y);
            if (objMo6420b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo6420b);
        }
        float fFloatValue = ((Number) objMo6420b).floatValue();
        C7541d c7541d = this.f25614b;
        if (c7541d.m9984m() != 0.0f && Math.abs(c7541d.m9984m()) < 0.001d) {
            int iM9983l = c7541d.m9983l();
            if (c7541d.f25580k.mo4864b()) {
                C4101g.m6221c(((C7522J) c7541d.f25585p.getValue()).f25534s, null, null, new C7531T(c7541d, null), 3);
            }
            c7541d.m9992v(0.0f, iM9983l, false);
        } else {
            new Float(c7541d.m9984m());
        }
        return new Float(fFloatValue);
    }
}

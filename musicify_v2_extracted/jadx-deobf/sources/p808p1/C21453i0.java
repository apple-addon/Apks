package p808p1;

import ai.C8531h;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21453i0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final EnumC18475a m28190a(InterfaceC21021q0 interfaceC21021q0, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C21438d0 c21438d0;
        if (abstractC18775c instanceof C21438d0) {
            c21438d0 = (C21438d0) abstractC18775c;
            int i10 = c21438d0.f69585c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21438d0.f69585c = i10 - Integer.MIN_VALUE;
            } else {
                c21438d0 = new C21438d0(this, abstractC18775c);
            }
        } else {
            c21438d0 = new C21438d0(this, abstractC18775c);
        }
        Object obj = c21438d0.f69583a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21438d0.f69585c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C21450h0 c21450h0 = new C21450h0(interfaceC21237p, this, null);
            c21438d0.f69585c = 1;
            if (C21411R0.m28156b(interfaceC21021q0, null, c21450h0, c21438d0) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}

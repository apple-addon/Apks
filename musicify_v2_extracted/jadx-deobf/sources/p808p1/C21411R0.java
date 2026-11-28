package p808p1;

import ai.C8531h;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.AbstractC19983n;
import p786o1.C21008k;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;

/* JADX INFO: renamed from: p1.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21411R0 {

    /* JADX INFO: renamed from: a */
    public static final C25519E1 f69517a = new C25519E1(a.f69518a);

    /* JADX INFO: renamed from: p1.R0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<C21453i0> {

        /* JADX INFO: renamed from: a */
        public static final a f69518a = new a(0);

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ C21453i0 invoke() {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final EnumC18475a m28155a(InterfaceC21410Q0 interfaceC21410Q0, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C21413S0 c21413s0;
        if (abstractC18775c instanceof C21413S0) {
            c21413s0 = (C21413S0) abstractC18775c;
            int i10 = c21413s0.f69520b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21413s0.f69520b = i10 - Integer.MIN_VALUE;
            } else {
                c21413s0 = new C21413S0(abstractC18775c);
            }
        } else {
            c21413s0 = new C21413S0(abstractC18775c);
        }
        Object obj = c21413s0.f69519a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21413s0.f69520b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (!interfaceC21410Q0.mo6438g().f14548H) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            InterfaceC21021q0 interfaceC21021q0M27771h = C21008k.m27771h(interfaceC21410Q0);
            C21453i0 c21453i0 = (C21453i0) C21008k.m27770g(interfaceC21410Q0).f68156e0.mo3076a(f69517a);
            c21413s0.f69520b = 1;
            if (m28156b(interfaceC21021q0M27771h, c21453i0, interfaceC21237p, c21413s0) == enumC18475a) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r5.mo11474b(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r6.m28190a(r5, r7, r0) == r1) goto L25;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC18475a m28156b(InterfaceC21021q0 interfaceC21021q0, C21453i0 c21453i0, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C21415T0 c21415t0;
        if (abstractC18775c instanceof C21415T0) {
            c21415t0 = (C21415T0) abstractC18775c;
            int i10 = c21415t0.f69536b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21415t0.f69536b = i10 - Integer.MIN_VALUE;
            } else {
                c21415t0 = new C21415T0(abstractC18775c);
            }
        } else {
            c21415t0 = new C21415T0(abstractC18775c);
        }
        Object obj = c21415t0.f69535a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21415t0.f69536b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (c21453i0 == null) {
                c21415t0.f69536b = 1;
            } else {
                c21415t0.f69536b = 2;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(obj);
            throw new C8531h();
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        throw new C8531h();
    }
}

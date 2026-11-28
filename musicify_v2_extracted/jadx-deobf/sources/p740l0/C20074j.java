package p740l0;

import ai.C8531h;
import ai.C8541r;
import android.os.Build;
import android.view.View;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p032Ba.C0319i;
import p089E1.C0982q;
import p252M.AbstractC3563a;
import p292Nj.C4054H;
import p355Qj.InterfaceC4869i0;
import p377S.C5591g0;
import p808p1.InterfaceC21417U0;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: l0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20074j {

    /* JADX INFO: renamed from: a */
    public static final String[] f64924a = {"*/*", "image/*", "video/*"};

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final EnumC18475a m26595a(InterfaceC21417U0 interfaceC21417U0, C20085m1 c20085m1, C20082l1 c20082l1, C0982q c0982q, AbstractC3563a abstractC3563a, C20052b1.e.a.C26239a c26239a, C0319i c0319i, InterfaceC4869i0 interfaceC4869i0, InterfaceC21475p1 interfaceC21475p1, C5591g0 c5591g0, AbstractC18775c abstractC18775c) {
        C20059e c20059e;
        if (abstractC18775c instanceof C20059e) {
            c20059e = (C20059e) abstractC18775c;
            int i10 = c20059e.f64820b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20059e.f64820b = i10 - Integer.MIN_VALUE;
            } else {
                c20059e = new C20059e(abstractC18775c);
            }
        } else {
            c20059e = new C20059e(abstractC18775c);
        }
        C20059e c20059e2 = c20059e;
        Object obj = c20059e2.f64819a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20059e2.f64820b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            View view = interfaceC21417U0.getView();
            C20092p c20095q = Build.VERSION.SDK_INT >= 34 ? new C20095q(view) : new C20092p(view);
            c20059e2.f64820b = 1;
            if (m26596b(interfaceC21417U0, c20085m1, c20082l1, c0982q, abstractC3563a, c26239a, c0319i, c20095q, interfaceC4869i0, interfaceC21475p1, c5591g0, c20059e2) == enumC18475a) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public static final EnumC18475a m26596b(InterfaceC21417U0 interfaceC21417U0, C20085m1 c20085m1, C20082l1 c20082l1, C0982q c0982q, AbstractC3563a abstractC3563a, C20052b1.e.a.C26239a c26239a, C0319i c0319i, C20092p c20092p, InterfaceC4869i0 interfaceC4869i0, InterfaceC21475p1 interfaceC21475p1, C5591g0 c5591g0, AbstractC18775c abstractC18775c) {
        C20062f c20062f;
        if (abstractC18775c instanceof C20062f) {
            c20062f = (C20062f) abstractC18775c;
            int i10 = c20062f.f64838b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20062f.f64838b = i10 - Integer.MIN_VALUE;
            } else {
                c20062f = new C20062f(abstractC18775c);
            }
        } else {
            c20062f = new C20062f(abstractC18775c);
        }
        Object obj = c20062f.f64837a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20062f.f64838b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C20071i c20071i = new C20071i(interfaceC4869i0, c20085m1, c20082l1, c20092p, interfaceC21417U0, c0982q, abstractC3563a, c26239a, c0319i, interfaceC21475p1, c5591g0, null);
            c20062f.f64838b = 1;
            if (C4054H.m6146e(c20071i, c20062f) == enumC18475a) {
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

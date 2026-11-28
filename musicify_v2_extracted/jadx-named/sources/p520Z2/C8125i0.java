package p520Z2;

import ai.C8531h;
import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Iterator;
import kotlin.Unit;
import p151H0.C1852h;
import p480X2.InterfaceC7615r;

/* JADX INFO: renamed from: Z2.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8125i0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final EnumC18475a m10646a(C1852h c1852h, AbstractC18775c abstractC18775c) {
        C8119g0 c8119g0;
        if (abstractC18775c instanceof C8119g0) {
            c8119g0 = (C8119g0) abstractC18775c;
            int i10 = c8119g0.f28149b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8119g0.f28149b = i10 - Integer.MIN_VALUE;
            } else {
                c8119g0 = new C8119g0(abstractC18775c);
            }
        } else {
            c8119g0 = new C8119g0(abstractC18775c);
        }
        Object obj = c8119g0.f28148a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8119g0.f28149b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            InterfaceC8061G interfaceC8061G = (InterfaceC8061G) c8119g0.getContext().get(InterfaceC8061G.a.f28037a);
            if (interfaceC8061G == null) {
                throw new IllegalStateException("provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance");
            }
            c8119g0.f28149b = 1;
            if (interfaceC8061G.mo10615k(c1852h, c8119g0) == enumC18475a) {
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

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x0061->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m10647b(AbstractC8116f0 abstractC8116f0, Context context, AbstractC18775c abstractC18775c) {
        C8122h0 c8122h0;
        AbstractC8116f0 abstractC8116f1;
        Iterator it;
        InterfaceC7615r interfaceC7615r;
        if (abstractC18775c instanceof C8122h0) {
            c8122h0 = (C8122h0) abstractC18775c;
            int i10 = c8122h0.f28158e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8122h0.f28158e = i10 - Integer.MIN_VALUE;
            } else {
                c8122h0 = new C8122h0(abstractC18775c);
            }
        } else {
            c8122h0 = new C8122h0(abstractC18775c);
        }
        Object objM10651d = c8122h0.f28157d;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8122h0.f28158e;
        if (i11 != 0) {
            if (i11 == 1) {
                context = c8122h0.f28155b;
                abstractC8116f0 = c8122h0.f28154a;
                C8541r.m11034b(objM10651d);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c8122h0.f28156c;
                context = c8122h0.f28155b;
                abstractC8116f1 = c8122h0.f28154a;
                C8541r.m11034b(objM10651d);
            }
            while (it.hasNext()) {
                interfaceC7615r = (InterfaceC7615r) it.next();
                c8122h0.f28154a = abstractC8116f1;
                c8122h0.f28155b = context;
                c8122h0.f28156c = it;
                c8122h0.f28158e = 2;
                if (abstractC8116f1.m10644f(context, interfaceC7615r, c8122h0) == obj) {
                    return obj;
                }
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(objM10651d);
        C8128j0 c8128j0 = new C8128j0(context);
        Class<?> cls = abstractC8116f0.getClass();
        c8122h0.f28154a = abstractC8116f0;
        c8122h0.f28155b = context;
        c8122h0.f28158e = 1;
        objM10651d = c8128j0.m10651d(cls, c8122h0);
        abstractC8116f1 = abstractC8116f0;
        it = ((Iterable) objM10651d).iterator();
        while (it.hasNext()) {
            interfaceC7615r = (InterfaceC7615r) it.next();
            c8122h0.f28154a = abstractC8116f1;
            c8122h0.f28155b = context;
            c8122h0.f28156c = it;
            c8122h0.f28158e = 2;
            if (abstractC8116f1.m10644f(context, interfaceC7615r, c8122h0) == obj) {
                return obj;
            }
        }
        return Unit.f64582a;
    }
}

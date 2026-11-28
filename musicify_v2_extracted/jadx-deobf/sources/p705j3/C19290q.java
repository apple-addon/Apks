package p705j3;

import ai.C8541r;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.C9553b;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p258M5.C3626e;
import p258M5.C3642u;
import p258M5.EnumC3631j;
import p258M5.EnumC3640s;
import p334Pj.C4677c;
import p334Pj.C4686l;
import p520Z2.C8133l;

/* JADX INFO: renamed from: j3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19290q implements InterfaceC19293t {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f61674a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19291r f61675b;

    public C19290q(C19291r c19291r) {
        this.f61675b = c19291r;
    }

    @Override // p705j3.InterfaceC19293t
    /* JADX INFO: renamed from: a */
    public final Unit mo25632a(String str) {
        AbstractC19283j abstractC19283j = (AbstractC19283j) this.f61674a.remove(str);
        if (abstractC19283j != null) {
            abstractC19283j.f61655d.mo6941H(null);
            abstractC19283j.f61653b.set(false);
            abstractC19283j.mo10661b();
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (r10 == r1) goto L38;
     */
    @Override // p705j3.InterfaceC19293t
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo25633b(AbstractC19283j abstractC19283j, AbstractC18775c abstractC18775c) {
        C19288o c19288o;
        Object objMo6936B;
        if (abstractC18775c instanceof C19288o) {
            c19288o = (C19288o) abstractC18775c;
            int i10 = c19288o.f61669c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19288o.f61669c = i10 - Integer.MIN_VALUE;
            } else {
                c19288o = new C19288o(this, abstractC18775c);
            }
        } else {
            c19288o = new C19288o(this, abstractC18775c);
        }
        Object objMo10666h = c19288o.f61667a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19288o.f61669c;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(objMo10666h);
                return null;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo10666h);
            AbstractC19283j abstractC19283j2 = (AbstractC19283j) objMo10666h;
            AbstractC19283j abstractC19283j3 = (AbstractC19283j) this.f61674a.put(abstractC19283j2.f61652a, abstractC19283j2);
            if (abstractC19283j3 != null) {
                abstractC19283j3.f61655d.mo6941H(null);
                abstractC19283j3.f61653b.set(false);
                abstractC19283j3.mo10661b();
            }
            return objMo10666h;
        }
        C8541r.m11034b(objMo10666h);
        C4677c c4677c = abstractC19283j.f61655d;
        ArrayList arrayList = new ArrayList();
        do {
            objMo6936B = c4677c.mo6936B();
            Object objM6973b = C4686l.m6973b(objMo6936B);
            if (objM6973b != null) {
                arrayList.add(objM6973b);
            }
        } while (!(objMo6936B instanceof C4686l.b));
        AtomicBoolean atomicBoolean = abstractC19283j.f61653b;
        boolean z10 = atomicBoolean.get();
        AtomicBoolean atomicBoolean2 = abstractC19283j.f61654c;
        if (!z10 || atomicBoolean2.get() || arrayList.isEmpty()) {
            atomicBoolean.get();
            atomicBoolean2.get();
            arrayList.toString();
            c19288o.f61669c = 1;
            if (mo25632a(abstractC19283j.f61652a) != enumC18475a) {
                return null;
            }
        } else {
            c19288o.f61669c = 2;
            objMo10666h = abstractC19283j.mo10666h(arrayList, c19288o);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p705j3.InterfaceC19293t
    @SuppressLint({"ListIterator"})
    /* JADX INFO: renamed from: c */
    public final Object mo25634c(Context context, String str, AbstractC18775c abstractC18775c) throws Throwable {
        C19287n c19287n;
        if (abstractC18775c instanceof C19287n) {
            c19287n = (C19287n) abstractC18775c;
            int i10 = c19287n.f61666d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19287n.f61666d = i10 - Integer.MIN_VALUE;
            } else {
                c19287n = new C19287n(this, abstractC18775c);
            }
        } else {
            c19287n = new C19287n(this, abstractC18775c);
        }
        Object objM25623b = c19287n.f61664b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19287n.f61666d;
        if (i11 == 0) {
            C8541r.m11034b(objM25623b);
            C19273K.a aVar = this.f61675b.f61678c;
            c19287n.f61663a = str;
            c19287n.f61666d = 1;
            objM25623b = aVar.m25623b(context, str, c19287n);
            if (objM25623b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c19287n.f61663a;
            C8541r.m11034b(objM25623b);
        }
        boolean zBooleanValue = ((Boolean) objM25623b).booleanValue();
        AbstractC19283j abstractC19283j = (AbstractC19283j) this.f61674a.get(str);
        return Boolean.valueOf((abstractC19283j != null ? abstractC19283j.f61653b.get() : false) && zBooleanValue);
    }

    @Override // p705j3.InterfaceC19293t
    /* JADX INFO: renamed from: d */
    public final AbstractC19283j mo25635d(String str) {
        return (AbstractC19283j) this.f61674a.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e5, code lost:
    
        if (r0 == r3) goto L29;
     */
    @Override // p705j3.InterfaceC19293t
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo25636e(Context context, C8133l c8133l, AbstractC18775c abstractC18775c) throws Throwable {
        C19289p c19289p;
        Context context2;
        if (abstractC18775c instanceof C19289p) {
            c19289p = (C19289p) abstractC18775c;
            int i10 = c19289p.f61673d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19289p.f61673d = i10 - Integer.MIN_VALUE;
            } else {
                c19289p = new C19289p(this, abstractC18775c);
            }
        } else {
            c19289p = new C19289p(this, abstractC18775c);
        }
        C19289p c19289p2 = c19289p;
        Object obj = c19289p2.f61671b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19289p2.f61673d;
        C19291r c19291r = this.f61675b;
        if (i11 != 0) {
            if (i11 == 1) {
                Context context3 = c19289p2.f61670a;
                C8541r.m11034b(obj);
                context2 = context3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        AbstractC19283j abstractC19283j = (AbstractC19283j) this.f61674a.put(c8133l.f61652a, c8133l);
        if (abstractC19283j != null) {
            abstractC19283j.f61655d.mo6941H(null);
            abstractC19283j.f61653b.set(false);
            abstractC19283j.mo10661b();
        }
        C3642u.a aVar = new C3642u.a(c19291r.f61676a);
        aVar.f12396b.f22456e = (C9553b) c19291r.f61677b.invoke(c19291r, c8133l);
        C3642u c3642uM5630a = aVar.m5630a();
        EnumC3631j enumC3631j = EnumC3631j.REPLACE;
        c19289p2.f61670a = context;
        c19289p2.f61673d = 1;
        if (c19291r.f61678c.m25622a(context, c8133l.f61652a, enumC3631j, c3642uM5630a, c19289p2) != enumC18475a) {
            context2 = context;
        }
        return enumC18475a;
        c19289p2.f61670a = null;
        c19289p2.f61673d = 2;
        c19291r.getClass();
        EnumC3631j enumC3631j2 = EnumC3631j.KEEP;
        C3642u.a aVarM5631d = new C3642u.a(c19291r.f61676a).m5631d(3650L, TimeUnit.DAYS);
        aVarM5631d.f12396b.f22461j = new C3626e(new C9564h(null), EnumC3640s.NOT_REQUIRED, true, false, false, false, -1L, -1L, C10083v.m14433R0(new LinkedHashSet()));
        Object objM25622a = c19291r.f61678c.m25622a(context2, "sessionWorkerKeepEnabled", enumC3631j2, aVarM5631d.m5630a(), c19289p2);
        if (objM25622a != enumC18475a) {
            objM25622a = Unit.f64582a;
        }
    }
}

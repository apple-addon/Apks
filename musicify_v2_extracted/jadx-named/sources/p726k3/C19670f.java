package p726k3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p215K2.InterfaceC3125i;
import p355Qj.InterfaceC4864g;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: k3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19670f implements InterfaceC19665a {

    /* JADX INFO: renamed from: a */
    public static final C19670f f63464a = new C19670f();

    /* JADX INFO: renamed from: b */
    public static final C8348c f63465b = C8349d.m10877a();

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f63466c = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p726k3.InterfaceC19665a
    /* JADX INFO: renamed from: a */
    public final Object mo26248a(Context context, InterfaceC19671g interfaceC19671g, String str, AbstractC18775c abstractC18775c) throws Throwable {
        C19668d c19668d;
        if (abstractC18775c instanceof C19668d) {
            c19668d = (C19668d) abstractC18775c;
            int i10 = c19668d.f63459c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19668d.f63459c = i10 - Integer.MIN_VALUE;
            } else {
                c19668d = new C19668d(this, abstractC18775c);
            }
        } else {
            c19668d = new C19668d(this, abstractC18775c);
        }
        Object objM26250c = c19668d.f63457a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19668d.f63459c;
        if (i11 == 0) {
            C8541r.m11034b(objM26250c);
            c19668d.f63459c = 1;
            objM26250c = m26250c(context, interfaceC19671g, str, c19668d);
            if (objM26250c != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM26250c);
            return objM26250c;
        }
        C8541r.m11034b(objM26250c);
        InterfaceC4864g data = ((InterfaceC3125i) objM26250c).getData();
        c19668d.f63459c = 2;
        Object objM16692v = C12947Q0.m16692v(data, c19668d);
        return objM16692v == obj ? obj : objM16692v;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m26249b(Context context, C19672h c19672h, String str, AbstractC18775c abstractC18775c) {
        C19666b c19666b;
        C8348c c8348c;
        InterfaceC19671g interfaceC19671g;
        if (abstractC18775c instanceof C19666b) {
            c19666b = (C19666b) abstractC18775c;
            int i10 = c19666b.f63449g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19666b.f63449g = i10 - Integer.MIN_VALUE;
            } else {
                c19666b = new C19666b(this, abstractC18775c);
            }
        } else {
            c19666b = new C19666b(this, abstractC18775c);
        }
        Object obj = c19666b.f63447e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19666b.f63449g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c19666b.f63443a = context;
            c19666b.f63444b = c19672h;
            c19666b.f63445c = str;
            c8348c = f63465b;
            c19666b.f63446d = c8348c;
            c19666b.f63449g = 1;
            interfaceC19671g = c19672h;
            if (c8348c.mo10873a(c19666b) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c19666b.f63446d;
            str = c19666b.f63445c;
            InterfaceC19671g interfaceC19671g2 = c19666b.f63444b;
            Context context2 = c19666b.f63443a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            context = context2;
            interfaceC19671g = interfaceC19671g2;
        }
        try {
            f63466c.remove(str);
            interfaceC19671g.mo10613a(context, str).delete();
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m26250c(Context context, InterfaceC19671g interfaceC19671g, String str, AbstractC18775c abstractC18775c) throws Throwable {
        C19667c c19667c;
        C8348c c8348c;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        Object obj;
        String str2;
        Map map;
        if (abstractC18775c instanceof C19667c) {
            c19667c = (C19667c) abstractC18775c;
            int i10 = c19667c.f63456g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19667c.f63456g = i10 - Integer.MIN_VALUE;
            } else {
                c19667c = new C19667c(this, abstractC18775c);
            }
        } else {
            c19667c = new C19667c(this, abstractC18775c);
        }
        Object obj2 = c19667c.f63454e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19667c.f63456g;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                c19667c.f63450a = context;
                c19667c.f63451b = interfaceC19671g;
                c19667c.f63452c = str;
                c8348c = f63465b;
                c19667c.f63453d = c8348c;
                c19667c.f63456g = 1;
                if (c8348c.mo10873a(c19667c) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = c19667c.f63452c;
                map = (Map) c19667c.f63451b;
                interfaceC8346a = (InterfaceC8346a) c19667c.f63450a;
                try {
                    C8541r.m11034b(obj2);
                    obj = (InterfaceC3125i) obj2;
                    map.put(str2, obj);
                    C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore>");
                    InterfaceC3125i interfaceC3125i = (InterfaceC3125i) obj;
                    interfaceC8346a.mo10874b(null);
                    return interfaceC3125i;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            C8348c c8348c2 = c19667c.f63453d;
            str = c19667c.f63452c;
            interfaceC19671g = (InterfaceC19671g) c19667c.f63451b;
            Context context2 = (Context) c19667c.f63450a;
            C8541r.m11034b(obj2);
            c8348c = c8348c2;
            context = context2;
            LinkedHashMap linkedHashMap = f63466c;
            obj = linkedHashMap.get(str);
            if (obj == null) {
                c19667c.f63450a = c8348c;
                c19667c.f63451b = linkedHashMap;
                c19667c.f63452c = str;
                c19667c.f63453d = null;
                c19667c.f63456g = 2;
                Object objMo10614b = interfaceC19671g.mo10614b(context, str);
                if (objMo10614b != enumC18475a) {
                    String str3 = str;
                    interfaceC8346a = c8348c;
                    obj2 = objMo10614b;
                    str2 = str3;
                    map = linkedHashMap;
                    obj = (InterfaceC3125i) obj2;
                    map.put(str2, obj);
                }
                return enumC18475a;
            }
            interfaceC8346a = c8348c;
            C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore>");
            InterfaceC3125i interfaceC3125i2 = (InterfaceC3125i) obj;
            interfaceC8346a.mo10874b(null);
            return interfaceC3125i2;
        } catch (Throwable th4) {
            interfaceC8346a = c8348c;
            th2 = th4;
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m26251d(Context context, InterfaceC19671g interfaceC19671g, String str, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C19669e c19669e;
        if (abstractC18775c instanceof C19669e) {
            c19669e = (C19669e) abstractC18775c;
            int i10 = c19669e.f63463d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19669e.f63463d = i10 - Integer.MIN_VALUE;
            } else {
                c19669e = new C19669e(this, abstractC18775c);
            }
        } else {
            c19669e = new C19669e(this, abstractC18775c);
        }
        Object objM26250c = c19669e.f63461b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19669e.f63463d;
        if (i11 == 0) {
            C8541r.m11034b(objM26250c);
            c19669e.f63460a = interfaceC21237p;
            c19669e.f63463d = 1;
            objM26250c = m26250c(context, interfaceC19671g, str, c19669e);
            if (objM26250c != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM26250c);
            return objM26250c;
        }
        interfaceC21237p = c19669e.f63460a;
        C8541r.m11034b(objM26250c);
        c19669e.f63460a = null;
        c19669e.f63463d = 2;
        Object objMo4920a = ((InterfaceC3125i) objM26250c).mo4920a(interfaceC21237p, c19669e);
        return objMo4920a == obj ? obj : objMo4920a;
    }
}

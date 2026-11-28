package p705j3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.social.fragments.onboarding.C15207v;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p151H0.C1852h;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.C4689o;
import p334Pj.InterfaceC4684j;
import p480X2.AbstractC7613p;
import p520Z2.C8102a1;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: j3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19283j {

    /* JADX INFO: renamed from: a */
    public final String f61652a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f61653b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f61654c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final C4677c f61655d = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);

    public AbstractC19283j(String str) {
        this.f61652a = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract C8102a1 mo10660a();

    /* JADX INFO: renamed from: c */
    public Unit mo10662c(Context context, Throwable th2) {
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo10663d(Context context, AbstractC7613p abstractC7613p, C19297x.a aVar);

    /* JADX INFO: renamed from: e */
    public abstract Object mo10664e(Context context, Object obj, C19282i c19282i);

    /* JADX INFO: renamed from: f */
    public abstract C1852h mo10665f(Context context);

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c A[Catch: o -> 0x0082, TRY_LEAVE, TryCatch #0 {o -> 0x0082, blocks: (B:13:0x002c, B:22:0x0052, B:26:0x0064, B:28:0x006c, B:18:0x0041, B:21:0x0048), top: B:34:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (mo10664e(r2, r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007f -> B:14:0x002f). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25629g(Context context, C15207v c15207v, AbstractC18775c abstractC18775c) {
        C19282i c19282i;
        InterfaceC4684j aVar;
        InterfaceC21233l interfaceC21233l;
        InterfaceC4684j interfaceC4684j;
        Context context2;
        InterfaceC21233l interfaceC21233l2;
        InterfaceC21233l interfaceC21233l3;
        if (abstractC18775c instanceof C19282i) {
            c19282i = (C19282i) abstractC18775c;
            int i10 = c19282i.f61651f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19282i.f61651f = i10 - Integer.MIN_VALUE;
            } else {
                c19282i = new C19282i(this, abstractC18775c);
            }
        } else {
            c19282i = new C19282i(this, abstractC18775c);
        }
        Object objMo6969a = c19282i.f61649d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19282i.f61651f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objMo6969a);
                C4677c c4677c = this.f61655d;
                c4677c.getClass();
                aVar = new C4677c.a();
                interfaceC21233l2 = c15207v;
                c19282i.f61646a = context;
                c19282i.f61647b = interfaceC21233l2;
                c19282i.f61648c = aVar;
                c19282i.f61651f = 1;
                objMo6969a = aVar.mo6969a(c19282i);
                if (objMo6969a == enumC18475a) {
                    InterfaceC4684j interfaceC4684j2 = aVar;
                    context2 = context;
                    interfaceC4684j = interfaceC4684j2;
                    interfaceC21233l = interfaceC21233l2;
                    if (((Boolean) objMo6969a).booleanValue()) {
                        Object next = interfaceC4684j.next();
                        interfaceC21233l.invoke(next);
                        c19282i.f61646a = context2;
                        c19282i.f61647b = interfaceC21233l;
                        c19282i.f61648c = interfaceC4684j;
                        c19282i.f61651f = 2;
                        interfaceC21233l3 = interfaceC21233l;
                    }
                    return Unit.f64582a;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                interfaceC4684j = c19282i.f61648c;
                InterfaceC21233l interfaceC21233l4 = c19282i.f61647b;
                context2 = c19282i.f61646a;
                C8541r.m11034b(objMo6969a);
                interfaceC21233l = interfaceC21233l4;
                if (((Boolean) objMo6969a).booleanValue()) {
                    Object next2 = interfaceC4684j.next();
                    interfaceC21233l.invoke(next2);
                    c19282i.f61646a = context2;
                    c19282i.f61647b = interfaceC21233l;
                    c19282i.f61648c = interfaceC4684j;
                    c19282i.f61651f = 2;
                    interfaceC21233l3 = interfaceC21233l;
                }
                return Unit.f64582a;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4684j = c19282i.f61648c;
            InterfaceC21233l interfaceC21233l5 = c19282i.f61647b;
            context2 = c19282i.f61646a;
            C8541r.m11034b(objMo6969a);
            interfaceC21233l3 = interfaceC21233l5;
            Context context3 = context2;
            aVar = interfaceC4684j;
            context = context3;
            interfaceC21233l2 = interfaceC21233l3;
            c19282i.f61646a = context;
            c19282i.f61647b = interfaceC21233l2;
            c19282i.f61648c = aVar;
            c19282i.f61651f = 1;
            objMo6969a = aVar.mo6969a(c19282i);
            if (objMo6969a == enumC18475a) {
                InterfaceC4684j interfaceC4684j3 = aVar;
                context2 = context;
                interfaceC4684j = interfaceC4684j3;
                interfaceC21233l = interfaceC21233l2;
                if (((Boolean) objMo6969a).booleanValue()) {
                    Object next3 = interfaceC4684j.next();
                    interfaceC21233l.invoke(next3);
                    c19282i.f61646a = context2;
                    c19282i.f61647b = interfaceC21233l;
                    c19282i.f61648c = interfaceC4684j;
                    c19282i.f61651f = 2;
                    interfaceC21233l3 = interfaceC21233l;
                }
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (C4689o unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo10666h(ArrayList arrayList, C19288o c19288o);

    /* JADX INFO: renamed from: i */
    public final Object m25630i(Object obj, AbstractC18775c abstractC18775c) {
        Object objMo6942I = this.f61655d.mo6942I(obj, abstractC18775c);
        return objMo6942I == EnumC18475a.COROUTINE_SUSPENDED ? objMo6942I : Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public void mo10661b() {
    }
}

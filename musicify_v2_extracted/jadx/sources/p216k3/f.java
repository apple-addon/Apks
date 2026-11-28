package p216k3;

import K2.InterfaceC1581i;
import Qj.InterfaceC1832g;
import Zj.c;
import Zj.d;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f61860a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f61861b = d.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f61862c = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p216k3.a
    public final Object a(Context context, g gVar, String str, p150gi.c cVar) throws Throwable {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f61855c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f61855c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objC = dVar.f61853a;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = dVar.f61855c;
        if (i11 == 0) {
            r.b(objC);
            dVar.f61855c = 1;
            objC = c(context, gVar, str, dVar);
            if (objC != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objC);
            return objC;
        }
        r.b(objC);
        InterfaceC1832g data = ((InterfaceC1581i) objC).getData();
        dVar.f61855c = 2;
        Object objV = Q0.v(data, dVar);
        return objV == obj ? obj : objV;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, h hVar, String str, p150gi.c cVar) {
        b bVar;
        c cVar2;
        g gVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f61845g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f61845g = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object obj = bVar.f61843e;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = bVar.f61845g;
        if (i11 == 0) {
            r.b(obj);
            bVar.f61839a = context;
            bVar.f61840b = hVar;
            bVar.f61841c = str;
            cVar2 = f61861b;
            bVar.f61842d = cVar2;
            bVar.f61845g = 1;
            gVar = hVar;
            if (cVar2.a(bVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c cVar3 = bVar.f61842d;
            str = bVar.f61841c;
            g gVar2 = bVar.f61840b;
            Context context2 = bVar.f61839a;
            r.b(obj);
            cVar2 = cVar3;
            context = context2;
            gVar = gVar2;
        }
        try {
            f61862c.remove(str);
            gVar.a(context, str).delete();
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, g gVar, String str, p150gi.c cVar) throws Throwable {
        c cVar2;
        c cVar3;
        Zj.a aVar;
        Throwable th2;
        Object obj;
        String str2;
        Map map;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f61852g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f61852g = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj2 = cVar2.f61850e;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f61852g;
        try {
            if (i11 == 0) {
                r.b(obj2);
                cVar2.f61846a = context;
                cVar2.f61847b = gVar;
                cVar2.f61848c = str;
                cVar3 = f61861b;
                cVar2.f61849d = cVar3;
                cVar2.f61852g = 1;
                if (cVar3.a(cVar2) != aVar2) {
                }
                return aVar2;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = cVar2.f61848c;
                map = (Map) cVar2.f61847b;
                aVar = (Zj.a) cVar2.f61846a;
                try {
                    r.b(obj2);
                    obj = (InterfaceC1581i) obj2;
                    map.put(str2, obj);
                    l.e(obj, "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore>");
                    InterfaceC1581i interfaceC1581i = (InterfaceC1581i) obj;
                    aVar.b(null);
                    return interfaceC1581i;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar.b(null);
                    throw th2;
                }
            }
            c cVar4 = cVar2.f61849d;
            str = cVar2.f61848c;
            gVar = (g) cVar2.f61847b;
            Context context2 = (Context) cVar2.f61846a;
            r.b(obj2);
            cVar3 = cVar4;
            context = context2;
            LinkedHashMap linkedHashMap = f61862c;
            obj = linkedHashMap.get(str);
            if (obj == null) {
                cVar2.f61846a = cVar3;
                cVar2.f61847b = linkedHashMap;
                cVar2.f61848c = str;
                cVar2.f61849d = null;
                cVar2.f61852g = 2;
                Object objB = gVar.b(context, str);
                if (objB != aVar2) {
                    String str3 = str;
                    aVar = cVar3;
                    obj2 = objB;
                    str2 = str3;
                    map = linkedHashMap;
                    obj = (InterfaceC1581i) obj2;
                    map.put(str2, obj);
                }
                return aVar2;
            }
            aVar = cVar3;
            l.e(obj, "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore>");
            InterfaceC1581i interfaceC1581i2 = (InterfaceC1581i) obj;
            aVar.b(null);
            return interfaceC1581i2;
        } catch (Throwable th4) {
            aVar = cVar3;
            th2 = th4;
            aVar.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, g gVar, String str, p pVar, p150gi.c cVar) {
        e eVar;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f61859d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f61859d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objC = eVar.f61857b;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = eVar.f61859d;
        if (i11 == 0) {
            r.b(objC);
            eVar.f61856a = pVar;
            eVar.f61859d = 1;
            objC = c(context, gVar, str, eVar);
            if (objC != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objC);
            return objC;
        }
        pVar = eVar.f61856a;
        r.b(objC);
        eVar.f61856a = null;
        eVar.f61859d = 2;
        Object objA = ((InterfaceC1581i) objC).a(pVar, eVar);
        return objA == obj ? obj : objA;
    }
}

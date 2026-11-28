package L0;

import Gj.C1149a;
import com.apple.android.music.playback.BR;
import java.util.Arrays;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p506z0.InterfaceC6988n;
import p506z0.S;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final String a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object b(Object[] objArr, u uVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        return c(Arrays.copyOf(objArr, objArr.length), uVar, aVar, interfaceC6988n, 384 | ((i10 << 3) & 7168), 0);
    }

    @InterfaceC2824d
    public static final Object c(Object[] objArr, u uVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        Object[] objArr2;
        final Object obj;
        Object objD;
        if ((i11 & 2) != 0) {
            uVar = v.f11358a;
        }
        final u uVar2 = uVar;
        long jM = interfaceC6988n.m();
        C1149a.h(36);
        final String string = Long.toString(jM, 36);
        kotlin.jvm.internal.l.f(string, "toString(...)");
        kotlin.jvm.internal.l.e(uVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final n nVar = (n) interfaceC6988n.y(q.f11351a);
        Object objA = interfaceC6988n.A();
        Object obj2 = InterfaceC6988n.a.f86081a;
        if (objA == obj2) {
            Object objInvoke = (nVar == null || (objD = nVar.d(string)) == null) ? null : ((p308oi.l) uVar2.f11357b).invoke(objD);
            if (objInvoke == null) {
                objInvoke = aVar.invoke();
            }
            objArr2 = objArr;
            Object eVar = new e(uVar2, nVar, string, objInvoke, objArr2);
            interfaceC6988n.t(eVar);
            objA = eVar;
        } else {
            objArr2 = objArr;
        }
        final e eVar2 = (e) objA;
        Object objInvoke2 = Arrays.equals(objArr2, eVar2.f11321e) ? eVar2.f11320d : null;
        if (objInvoke2 == null) {
            objInvoke2 = aVar.invoke();
        }
        boolean zC = interfaceC6988n.C(eVar2) | ((((i10 & 112) ^ 48) > 32 && interfaceC6988n.C(uVar2)) || (i10 & 48) == 32) | interfaceC6988n.C(nVar) | interfaceC6988n.O(string) | interfaceC6988n.C(objInvoke2) | interfaceC6988n.C(objArr2);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj2) {
            Object obj3 = objInvoke2;
            final Object[] objArr3 = objArr2;
            obj = obj3;
            Object obj4 = new p308oi.a() { // from class: L0.b
                /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object] */
                @Override // p308oi.a
                public final Object invoke() {
                    boolean z10;
                    e eVar3 = eVar2;
                    n nVar2 = eVar3.f11318b;
                    n nVar3 = nVar;
                    boolean z11 = true;
                    if (nVar2 != nVar3) {
                        eVar3.f11318b = nVar3;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    String str = eVar3.f11319c;
                    String str2 = string;
                    if (kotlin.jvm.internal.l.c(str, str2)) {
                        z11 = z10;
                    } else {
                        eVar3.f11319c = str2;
                    }
                    eVar3.f11317a = uVar2;
                    eVar3.f11320d = obj;
                    eVar3.f11321e = objArr3;
                    n.a aVar2 = eVar3.f11322f;
                    if (aVar2 != null && z11) {
                        aVar2.a();
                        eVar3.f11322f = null;
                        eVar3.b();
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(obj4);
            objA2 = obj4;
        } else {
            obj = objInvoke2;
        }
        S s10 = V.f85954a;
        interfaceC6988n.D((p308oi.a) objA2);
        return obj;
    }

    public static final <T> T d(Object[] objArr, p308oi.a<? extends T> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        return (T) c(Arrays.copyOf(objArr, objArr.length), v.f11358a, aVar, interfaceC6988n, ((i10 << 6) & 7168) | BR.showDescription, 0);
    }
}

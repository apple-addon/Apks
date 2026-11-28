package p276n6;

import Nj.C1709l;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p020ai.r;
import p129fi.a;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.lifecycle.B, n6.d] */
    public static final Object a(AbstractC2922u abstractC2922u, c cVar) throws Throwable {
        c cVar2;
        AbstractC2922u abstractC2922u2;
        F f10;
        Throwable th2;
        AbstractC2922u abstractC2922u3;
        B b10;
        B b11;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f65737d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f65737d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object obj = cVar2.f65736c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f65737d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = cVar2.f65735b;
            abstractC2922u2 = cVar2.f65734a;
            try {
                r.b(obj);
                abstractC2922u3 = abstractC2922u2;
                b11 = (B) f10.f62969a;
                if (b11 != null) {
                    abstractC2922u3.d(b11);
                }
                return Unit.f62964a;
            } catch (Throwable th3) {
                th2 = th3;
                b10 = (B) f10.f62969a;
                if (b10 != null) {
                    abstractC2922u2.d(b10);
                }
                throw th2;
            }
        }
        r.b(obj);
        if (abstractC2922u.b().a(AbstractC2922u.b.STARTED)) {
            return Unit.f62964a;
        }
        F f11 = new F();
        try {
            cVar2.f65734a = abstractC2922u;
            cVar2.f65735b = f11;
            cVar2.f65737d = 1;
            C1709l c1709l = new C1709l(1, W.c(cVar2));
            c1709l.s();
            ?? dVar = new d(c1709l);
            f11.f62969a = dVar;
            abstractC2922u.a(dVar);
            if (c1709l.r() == aVar) {
                return aVar;
            }
            abstractC2922u3 = abstractC2922u;
            f10 = f11;
            b11 = (B) f10.f62969a;
            if (b11 != null) {
                abstractC2922u3.d(b11);
            }
            return Unit.f62964a;
        } catch (Throwable th4) {
            abstractC2922u2 = abstractC2922u;
            f10 = f11;
            th2 = th4;
            b10 = (B) f10.f62969a;
            if (b10 != null) {
                abstractC2922u2.d(b10);
            }
            throw th2;
        }
    }
}

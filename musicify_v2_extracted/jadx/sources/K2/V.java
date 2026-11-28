package K2;

import java.io.FileOutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> extends M<T> implements r0<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.r0
    public final Object c(Object obj, p150gi.c cVar) {
        U u9;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (cVar instanceof U) {
            u9 = (U) cVar;
            int i10 = u9.f9968e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u9.f9968e = i10 - Integer.MIN_VALUE;
            } else {
                u9 = new U(this, cVar);
            }
        } else {
            u9 = new U(this, cVar);
        }
        Object obj2 = u9.f9966c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = u9.f9968e;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            if (this.f9936c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f9934a);
            try {
                d0<T> d0Var = this.f9935b;
                o0 o0Var = new o0(fileOutputStream3);
                u9.f9964a = fileOutputStream3;
                u9.f9965b = fileOutputStream3;
                u9.f9968e = 1;
                if (d0Var.a(obj, o0Var) == aVar) {
                    return aVar;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream2 = u9.f9965b;
            fileOutputStream = u9.f9964a;
            try {
                p020ai.r.b(obj2);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    Bd.c.g(fileOutputStream, th);
                    throw th4;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        Unit unit = Unit.f62964a;
        Bd.c.g(fileOutputStream, null);
        return Unit.f62964a;
    }
}

package com.google.android.gms.internal.cast;

import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.cast.H6;
import com.google.android.gms.internal.cast.K6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K6<MessageType extends K6<MessageType, BuilderType>, BuilderType extends H6<MessageType, BuilderType>> extends AbstractC4431j6<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected C4376d zzc = C4376d.f53095e;

    public static K6 i(Class cls) {
        Map map = zzd;
        K6 k10 = (K6) map.get(cls);
        if (k10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                k10 = (K6) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (k10 != null) {
            return k10;
        }
        K6 k11 = (K6) ((K6) C4416i.d(cls)).l(6, null);
        if (k11 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, k11);
        return k11;
    }

    public static void j(Class cls, K6 k10) {
        k10.n();
        zzd.put(cls, k10);
    }

    public static Object k(Method method, i7 i7Var, Object... objArr) {
        try {
            return method.invoke(i7Var, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    @Override // com.google.android.gms.internal.cast.i7
    public final int a() {
        if (m()) {
            int iD = o7.f53234c.a(getClass()).d(this);
            if (iD >= 0) {
                return iD;
            }
            throw new IllegalStateException(C1358q.b(String.valueOf(iD).length() + 42, iD, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzb & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iD2 = o7.f53234c.a(getClass()).d(this);
        if (iD2 < 0) {
            throw new IllegalStateException(C1358q.b(String.valueOf(iD2).length() + 42, iD2, "serialized size must be non-negative, was "));
        }
        this.zzb = (this.zzb & Integer.MIN_VALUE) | iD2;
        return iD2;
    }

    @Override // com.google.android.gms.internal.cast.i7
    public final /* synthetic */ H6 b() {
        return (H6) l(5, null);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4431j6
    public final int d(r7 r7Var) {
        if (m()) {
            int iD = r7Var.d(this);
            if (iD >= 0) {
                return iD;
            }
            throw new IllegalStateException(C1358q.b(String.valueOf(iD).length() + 42, iD, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzb & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iD2 = r7Var.d(this);
        if (iD2 < 0) {
            throw new IllegalStateException(C1358q.b(String.valueOf(iD2).length() + 42, iD2, "serialized size must be non-negative, was "));
        }
        this.zzb = (this.zzb & Integer.MIN_VALUE) | iD2;
        return iD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return o7.f53234c.a(getClass()).b(this, (K6) obj);
    }

    public final H6 f() {
        return (H6) l(5, null);
    }

    public final void g() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Log.LOG_LEVEL_OFF;
    }

    public final void h(C4510t6 c4510t6) throws IOException {
        r7 r7VarA = o7.f53234c.a(getClass());
        C4534w6 c4534w6 = c4510t6.f53349c;
        if (c4534w6 == null) {
            c4534w6 = new C4534w6(c4510t6);
        }
        r7VarA.f(this, c4534w6);
    }

    public final int hashCode() {
        if (m()) {
            return o7.f53234c.a(getClass()).e(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iE = o7.f53234c.a(getClass()).e(this);
        this.zza = iE;
        return iE;
    }

    public abstract Object l(int i10, K6 k10);

    public final boolean m() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void n() {
        this.zzb &= Log.LOG_LEVEL_OFF;
    }

    @Override // com.google.android.gms.internal.cast.j7
    public final /* synthetic */ K6 o() {
        return (K6) l(6, null);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = k7.f53184a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        k7.b(this, sb2, 0);
        return sb2.toString();
    }
}

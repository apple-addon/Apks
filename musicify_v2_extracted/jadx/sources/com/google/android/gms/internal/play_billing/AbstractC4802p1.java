package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.play_billing.AbstractC4802p1;
import com.google.android.gms.internal.play_billing.C4786l1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4802p1<MessageType extends AbstractC4802p1<MessageType, BuilderType>, BuilderType extends C4786l1<MessageType, BuilderType>> extends K0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C4763f2 zzc = C4763f2.f54101f;

    public static void e(Class cls, AbstractC4802p1 abstractC4802p1) {
        abstractC4802p1.d();
        zzb.put(cls, abstractC4802p1);
    }

    public static final boolean h(AbstractC4802p1 abstractC4802p1, boolean z10) {
        byte bByteValue = ((Byte) abstractC4802p1.i(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zE = Q1.f54018b.a(abstractC4802p1.getClass()).e(abstractC4802p1);
        if (z10) {
            abstractC4802p1.i(2);
        }
        return zE;
    }

    public static AbstractC4802p1 n(Class cls) {
        Map map = zzb;
        AbstractC4802p1 abstractC4802p1 = (AbstractC4802p1) map.get(cls);
        if (abstractC4802p1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC4802p1 = (AbstractC4802p1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC4802p1 != null) {
            return abstractC4802p1;
        }
        AbstractC4802p1 abstractC4802p2 = (AbstractC4802p1) ((AbstractC4802p1) C4783k2.c(cls)).i(6);
        if (abstractC4802p2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC4802p2);
        return abstractC4802p2;
    }

    public static AbstractC4802p1 q(AbstractC4802p1 abstractC4802p1, byte[] bArr) throws B1 {
        int length = bArr.length;
        C4750c1 c4750c1 = C4750c1.f54086b;
        int i10 = M0.f53976a;
        C4750c1 c4750c2 = C4750c1.f54086b;
        if (length != 0) {
            AbstractC4802p1 abstractC4802p1O = abstractC4802p1.o();
            try {
                T1 t1A = Q1.f54018b.a(abstractC4802p1O.getClass());
                t1A.i(abstractC4802p1O, bArr, 0, length, new N0(c4750c2));
                t1A.a(abstractC4802p1O);
                abstractC4802p1 = abstractC4802p1O;
            } catch (B1 e10) {
                throw e10;
            } catch (C4759e2 e11) {
                throw new B1(e11.getMessage());
            } catch (IOException e12) {
                if (e12.getCause() instanceof B1) {
                    throw ((B1) e12.getCause());
                }
                throw new B1(e12.getMessage(), e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC4802p1 == null || h(abstractC4802p1, true)) {
            return abstractC4802p1;
        }
        throw new B1(new C4759e2().getMessage());
    }

    public static Object r(Method method, L1 l10, Object... objArr) {
        try {
            return method.invoke(l10, objArr);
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

    @Override // com.google.android.gms.internal.play_billing.L1
    public final void a(W0 w10) throws IOException {
        T1 t1A = Q1.f54018b.a(getClass());
        Y0 y10 = w10.f54048a;
        if (y10 == null) {
            y10 = new Y0(w10);
        }
        t1A.f(this, y10);
    }

    @Override // com.google.android.gms.internal.play_billing.K0
    public final int c(T1 t9) {
        if (g()) {
            int iG = t9.g(this);
            if (iG >= 0) {
                return iG;
            }
            throw new IllegalStateException(F9.c.a(iG, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzd & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iG2 = t9.g(this);
        if (iG2 < 0) {
            throw new IllegalStateException(F9.c.a(iG2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iG2;
        return iG2;
    }

    public final void d() {
        this.zzd &= Log.LOG_LEVEL_OFF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Q1.f54018b.a(getClass()).c(this, (AbstractC4802p1) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Log.LOG_LEVEL_OFF;
    }

    public final boolean g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (g()) {
            return Q1.f54018b.a(getClass()).h(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iH = Q1.f54018b.a(getClass()).h(this);
        this.zza = iH;
        return iH;
    }

    public abstract Object i(int i10);

    public final C4786l1 j() {
        return (C4786l1) i(5);
    }

    @Override // com.google.android.gms.internal.play_billing.M1
    public final /* synthetic */ AbstractC4802p1 k() {
        return (AbstractC4802p1) i(6);
    }

    public final C4786l1 l() {
        C4786l1 c4786l1 = (C4786l1) i(5);
        AbstractC4802p1 abstractC4802p1 = c4786l1.f54126a;
        if (!abstractC4802p1.getClass().isInstance(this)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (!abstractC4802p1.equals(this)) {
            if (!c4786l1.f54127b.g()) {
                c4786l1.f();
            }
            AbstractC4802p1 abstractC4802p2 = c4786l1.f54127b;
            Q1.f54018b.a(abstractC4802p2.getClass()).b(abstractC4802p2, this);
        }
        return c4786l1;
    }

    @Override // com.google.android.gms.internal.play_billing.L1
    public final /* synthetic */ C4786l1 m() {
        return (C4786l1) i(5);
    }

    public final AbstractC4802p1 o() {
        return (AbstractC4802p1) i(4);
    }

    @Override // com.google.android.gms.internal.play_billing.L1
    public final int p() {
        if (g()) {
            int iG = Q1.f54018b.a(getClass()).g(this);
            if (iG >= 0) {
                return iG;
            }
            throw new IllegalStateException(F9.c.a(iG, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzd & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iG2 = Q1.f54018b.a(getClass()).g(this);
        if (iG2 < 0) {
            throw new IllegalStateException(F9.c.a(iG2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iG2;
        return iG2;
    }

    public final void s() {
        Q1.f54018b.a(getClass()).a(this);
        d();
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = N1.f53985a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        N1.c(this, sb2, 0);
        return sb2.toString();
    }
}

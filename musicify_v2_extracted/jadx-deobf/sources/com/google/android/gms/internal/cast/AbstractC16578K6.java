package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.cast.AbstractC16578K6;
import com.google.android.gms.internal.cast.C16554H6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p195J3.C2519q;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.K6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16578K6<MessageType extends AbstractC16578K6<MessageType, BuilderType>, BuilderType extends C16554H6<MessageType, BuilderType>> extends AbstractC16786j6<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected C16725d zzc = C16725d.f54534e;

    /* JADX INFO: renamed from: i */
    public static AbstractC16578K6 m20414i(Class cls) {
        Map map = zzd;
        AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) map.get(cls);
        if (abstractC16578K6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC16578K6 = (AbstractC16578K6) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC16578K6 != null) {
            return abstractC16578K6;
        }
        AbstractC16578K6 abstractC16578K7 = (AbstractC16578K6) ((AbstractC16578K6) C16770i.m20556d(cls)).mo20368l(6, null);
        if (abstractC16578K7 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC16578K7);
        return abstractC16578K7;
    }

    /* JADX INFO: renamed from: j */
    public static void m20415j(Class cls, AbstractC16578K6 abstractC16578K6) {
        abstractC16578K6.m20424n();
        zzd.put(cls, abstractC16578K6);
    }

    /* JADX INFO: renamed from: k */
    public static Object m20416k(Method method, InterfaceC16778i7 interfaceC16778i7, Object... objArr) {
        try {
            return method.invoke(interfaceC16778i7, objArr);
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

    @Override // com.google.android.gms.internal.cast.InterfaceC16778i7
    /* JADX INFO: renamed from: a */
    public final int mo20417a() {
        if (m20423m()) {
            int iMo20606d = C16832o7.f54673c.m20632a(getClass()).mo20606d(this);
            if (iMo20606d >= 0) {
                return iMo20606d;
            }
            throw new IllegalStateException(C2519q.m4020b(String.valueOf(iMo20606d).length() + 42, iMo20606d, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzb & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iMo20606d2 = C16832o7.f54673c.m20632a(getClass()).mo20606d(this);
        if (iMo20606d2 < 0) {
            throw new IllegalStateException(C2519q.m4020b(String.valueOf(iMo20606d2).length() + 42, iMo20606d2, "serialized size must be non-negative, was "));
        }
        this.zzb = (this.zzb & Integer.MIN_VALUE) | iMo20606d2;
        return iMo20606d2;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16778i7
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16554H6 mo20418b() {
        return (C16554H6) mo20368l(5, null);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16786j6
    /* JADX INFO: renamed from: d */
    public final int mo20419d(InterfaceC16859r7 interfaceC16859r7) {
        if (m20423m()) {
            int iMo20606d = interfaceC16859r7.mo20606d(this);
            if (iMo20606d >= 0) {
                return iMo20606d;
            }
            throw new IllegalStateException(C2519q.m4020b(String.valueOf(iMo20606d).length() + 42, iMo20606d, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzb & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iMo20606d2 = interfaceC16859r7.mo20606d(this);
        if (iMo20606d2 < 0) {
            throw new IllegalStateException(C2519q.m4020b(String.valueOf(iMo20606d2).length() + 42, iMo20606d2, "serialized size must be non-negative, was "));
        }
        this.zzb = (this.zzb & Integer.MIN_VALUE) | iMo20606d2;
        return iMo20606d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C16832o7.f54673c.m20632a(getClass()).mo20604b(this, (AbstractC16578K6) obj);
    }

    /* JADX INFO: renamed from: f */
    public final C16554H6 m20420f() {
        return (C16554H6) mo20368l(5, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m20421g() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: h */
    public final void m20422h(C16876t6 c16876t6) throws IOException {
        InterfaceC16859r7 interfaceC16859r7M20632a = C16832o7.f54673c.m20632a(getClass());
        C16903w6 c16903w6 = c16876t6.f54790c;
        if (c16903w6 == null) {
            c16903w6 = new C16903w6(c16876t6);
        }
        interfaceC16859r7M20632a.mo20608f(this, c16903w6);
    }

    public final int hashCode() {
        if (m20423m()) {
            return C16832o7.f54673c.m20632a(getClass()).mo20607e(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iMo20607e = C16832o7.f54673c.m20632a(getClass()).mo20607e(this);
        this.zza = iMo20607e;
        return iMo20607e;
    }

    /* JADX INFO: renamed from: l */
    public abstract Object mo20368l(int i10, AbstractC16578K6 abstractC16578K6);

    /* JADX INFO: renamed from: m */
    public final boolean m20423m() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m20424n() {
        this.zzb &= Log.LOG_LEVEL_OFF;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16787j7
    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC16578K6 mo20425o() {
        return (AbstractC16578K6) mo20368l(6, null);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C16796k7.f54623a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C16796k7.m20593b(this, sb2, 0);
        return sb2.toString();
    }
}

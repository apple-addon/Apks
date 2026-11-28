package com.google.android.gms.internal.play_billing;

import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.play_billing.AbstractC17479p1;
import com.google.android.gms.internal.play_billing.C17459l1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17479p1<MessageType extends AbstractC17479p1<MessageType, BuilderType>, BuilderType extends C17459l1<MessageType, BuilderType>> extends AbstractC17340K0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C17430f2 zzc = C17430f2.f55546f;

    /* JADX INFO: renamed from: e */
    public static void m22127e(Class cls, AbstractC17479p1 abstractC17479p1) {
        abstractC17479p1.m22132d();
        zzb.put(cls, abstractC17479p1);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m22128h(AbstractC17479p1 abstractC17479p1, boolean z10) {
        byte bByteValue = ((Byte) abstractC17479p1.mo21773i(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo21903e = C17365Q1.f55463b.m21921a(abstractC17479p1.getClass()).mo21903e(abstractC17479p1);
        if (z10) {
            abstractC17479p1.mo21773i(2);
        }
        return zMo21903e;
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC17479p1 m22129n(Class cls) {
        Map map = zzb;
        AbstractC17479p1 abstractC17479p1 = (AbstractC17479p1) map.get(cls);
        if (abstractC17479p1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC17479p1 = (AbstractC17479p1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC17479p1 != null) {
            return abstractC17479p1;
        }
        AbstractC17479p1 abstractC17479p2 = (AbstractC17479p1) ((AbstractC17479p1) C17455k2.m22091c(cls)).mo21773i(6);
        if (abstractC17479p2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC17479p2);
        return abstractC17479p2;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC17479p1 m22130q(AbstractC17479p1 abstractC17479p1, byte[] bArr) throws C17305B1 {
        int length = bArr.length;
        C17414c1 c17414c1 = C17414c1.f55531b;
        int i10 = C17348M0.f55421a;
        C17414c1 c17414c2 = C17414c1.f55531b;
        if (length != 0) {
            AbstractC17479p1 abstractC17479p1M22137o = abstractC17479p1.m22137o();
            try {
                InterfaceC17376T1 interfaceC17376T1M21921a = C17365Q1.f55463b.m21921a(abstractC17479p1M22137o.getClass());
                interfaceC17376T1M21921a.mo21907i(abstractC17479p1M22137o, bArr, 0, length, new C17352N0(c17414c2));
                interfaceC17376T1M21921a.mo21899a(abstractC17479p1M22137o);
                abstractC17479p1 = abstractC17479p1M22137o;
            } catch (C17305B1 e10) {
                throw e10;
            } catch (C17425e2 e11) {
                throw new C17305B1(e11.getMessage());
            } catch (IOException e12) {
                if (e12.getCause() instanceof C17305B1) {
                    throw ((C17305B1) e12.getCause());
                }
                throw new C17305B1(e12.getMessage(), e12);
            } catch (IndexOutOfBoundsException unused) {
                throw new C17305B1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (abstractC17479p1 == null || m22128h(abstractC17479p1, true)) {
            return abstractC17479p1;
        }
        throw new C17305B1(new C17425e2().getMessage());
    }

    /* JADX INFO: renamed from: r */
    public static Object m22131r(Method method, InterfaceC17345L1 interfaceC17345L1, Object... objArr) {
        try {
            return method.invoke(interfaceC17345L1, objArr);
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

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17345L1
    /* JADX INFO: renamed from: a */
    public final void mo21847a(C17387W0 c17387w0) throws IOException {
        InterfaceC17376T1 interfaceC17376T1M21921a = C17365Q1.f55463b.m21921a(getClass());
        C17395Y0 c17395y0 = c17387w0.f55493a;
        if (c17395y0 == null) {
            c17395y0 = new C17395Y0(c17387w0);
        }
        interfaceC17376T1M21921a.mo21904f(this, c17395y0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17340K0
    /* JADX INFO: renamed from: c */
    public final int mo21834c(InterfaceC17376T1 interfaceC17376T1) {
        if (m22134g()) {
            int iMo21905g = interfaceC17376T1.mo21905g(this);
            if (iMo21905g >= 0) {
                return iMo21905g;
            }
            throw new IllegalStateException(C1357c.m2282a(iMo21905g, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzd & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iMo21905g2 = interfaceC17376T1.mo21905g(this);
        if (iMo21905g2 < 0) {
            throw new IllegalStateException(C1357c.m2282a(iMo21905g2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo21905g2;
        return iMo21905g2;
    }

    /* JADX INFO: renamed from: d */
    public final void m22132d() {
        this.zzd &= Log.LOG_LEVEL_OFF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C17365Q1.f55463b.m21921a(getClass()).mo21901c(this, (AbstractC17479p1) obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m22133f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m22134g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (m22134g()) {
            return C17365Q1.f55463b.m21921a(getClass()).mo21906h(this);
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iMo21906h = C17365Q1.f55463b.m21921a(getClass()).mo21906h(this);
        this.zza = iMo21906h;
        return iMo21906h;
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo21773i(int i10);

    /* JADX INFO: renamed from: j */
    public final C17459l1 m22135j() {
        return (C17459l1) mo21773i(5);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17349M1
    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC17479p1 mo21866k() {
        return (AbstractC17479p1) mo21773i(6);
    }

    /* JADX INFO: renamed from: l */
    public final C17459l1 m22136l() {
        C17459l1 c17459l1 = (C17459l1) mo21773i(5);
        AbstractC17479p1 abstractC17479p1 = c17459l1.f55571a;
        if (!abstractC17479p1.getClass().isInstance(this)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (!abstractC17479p1.equals(this)) {
            if (!c17459l1.f55572b.m22134g()) {
                c17459l1.m22113f();
            }
            AbstractC17479p1 abstractC17479p2 = c17459l1.f55572b;
            C17365Q1.f55463b.m21921a(abstractC17479p2.getClass()).mo21900b(abstractC17479p2, this);
        }
        return c17459l1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17345L1
    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C17459l1 mo21848m() {
        return (C17459l1) mo21773i(5);
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC17479p1 m22137o() {
        return (AbstractC17479p1) mo21773i(4);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17345L1
    /* JADX INFO: renamed from: p */
    public final int mo21849p() {
        if (m22134g()) {
            int iMo21905g = C17365Q1.f55463b.m21921a(getClass()).mo21905g(this);
            if (iMo21905g >= 0) {
                return iMo21905g;
            }
            throw new IllegalStateException(C1357c.m2282a(iMo21905g, "serialized size must be non-negative, was "));
        }
        int i10 = this.zzd & Log.LOG_LEVEL_OFF;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iMo21905g2 = C17365Q1.f55463b.m21921a(getClass()).mo21905g(this);
        if (iMo21905g2 < 0) {
            throw new IllegalStateException(C1357c.m2282a(iMo21905g2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo21905g2;
        return iMo21905g2;
    }

    /* JADX INFO: renamed from: s */
    public final void m22138s() {
        C17365Q1.f55463b.m21921a(getClass()).mo21899a(this);
        m22132d();
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C17353N1.f55430a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C17353N1.m21869c(this, sb2, 0);
        return sb2.toString();
    }
}

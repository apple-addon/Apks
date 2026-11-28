package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.AbstractC17254t3;
import com.google.android.gms.internal.measurement.AbstractC17254t3.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p118F9.C1357c;
import p149Gj.C1725p;
import p315P0.C4569o;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17254t3<MessageType extends AbstractC17254t3<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends AbstractC17045Q2<MessageType, BuilderType> {
    private static Map<Class<?>, AbstractC17254t3<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected C17220o4 zzb = C17220o4.f55276f;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T extends AbstractC17254t3<T, ?>> extends C1725p {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends AbstractC17254t3<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends AbstractC17051R2<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a */
        public final MessageType f55329a;

        /* JADX INFO: renamed from: b */
        public MessageType f55330b;

        public b(MessageType messagetype) {
            this.f55329a = messagetype;
            if (messagetype.m21723s()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f55330b = (MessageType) messagetype.mo20794l(4);
        }

        public final /* synthetic */ Object clone() throws CloneNotSupportedException {
            b bVar = (b) this.f55329a.mo20794l(5);
            bVar.f55330b = (MessageType) m21726j();
            return bVar;
        }

        /* JADX INFO: renamed from: h */
        public final BuilderType m21724h(MessageType messagetype) {
            MessageType messagetype2 = this.f55329a;
            if (messagetype2.equals(messagetype)) {
                return this;
            }
            if (!this.f55330b.m21723s()) {
                MessageType messagetype3 = (MessageType) messagetype2.mo20794l(4);
                MessageType messagetype4 = this.f55330b;
                C17140d4 c17140d4 = C17140d4.f55156c;
                c17140d4.getClass();
                c17140d4.m21408a(messagetype3.getClass()).mo21359i(messagetype3, messagetype4);
                this.f55330b = messagetype3;
            }
            MessageType messagetype5 = this.f55330b;
            C17140d4 c17140d5 = C17140d4.f55156c;
            c17140d5.getClass();
            c17140d5.m21408a(messagetype5.getClass()).mo21359i(messagetype5, messagetype);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final AbstractC17254t3 m21725i() {
            AbstractC17254t3 abstractC17254t3M21726j = m21726j();
            abstractC17254t3M21726j.getClass();
            boolean zMo21352b = true;
            byte bByteValue = ((Byte) abstractC17254t3M21726j.mo20794l(1)).byteValue();
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zMo21352b = false;
                } else {
                    C17140d4 c17140d4 = C17140d4.f55156c;
                    c17140d4.getClass();
                    zMo21352b = c17140d4.m21408a(abstractC17254t3M21726j.getClass()).mo21352b(abstractC17254t3M21726j);
                    abstractC17254t3M21726j.mo20794l(2);
                }
            }
            if (zMo21352b) {
                return abstractC17254t3M21726j;
            }
            throw new C17213n4("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }

        /* JADX INFO: renamed from: j */
        public final AbstractC17254t3 m21726j() {
            if (!this.f55330b.m21723s()) {
                return this.f55330b;
            }
            this.f55330b.m21721q();
            return this.f55330b;
        }

        /* JADX INFO: renamed from: k */
        public final void m21727k() {
            if (this.f55330b.m21723s()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f55329a.mo20794l(4);
            MessageType messagetype2 = this.f55330b;
            C17140d4 c17140d4 = C17140d4.f55156c;
            c17140d4.getClass();
            c17140d4.m21408a(messagetype.getClass()).mo21359i(messagetype, messagetype2);
            this.f55330b = messagetype;
        }

        /* JADX INFO: renamed from: l */
        public final void m21728l(byte[] bArr, int i10, C17170h3 c17170h3) throws C16941B3 {
            if (!this.f55330b.m21723s()) {
                MessageType messagetype = (MessageType) this.f55329a.mo20794l(4);
                MessageType messagetype2 = this.f55330b;
                C17140d4 c17140d4 = C17140d4.f55156c;
                c17140d4.getClass();
                c17140d4.m21408a(messagetype.getClass()).mo21359i(messagetype, messagetype2);
                this.f55330b = messagetype;
            }
            try {
                C17140d4 c17140d5 = C17140d4.f55156c;
                MessageType messagetype3 = this.f55330b;
                c17140d5.getClass();
                c17140d5.m21408a(messagetype3.getClass()).mo21357g(this.f55330b, bArr, 0, i10, new C17086W2(c17170h3));
            } catch (C16941B3 e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw C16941B3.m20742d();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC17219o3<c> {
        @Override // com.google.android.gms.internal.measurement.InterfaceC17219o3
        /* JADX INFO: renamed from: b */
        public final EnumC17269v4 mo21622b() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC17219o3
        /* JADX INFO: renamed from: c */
        public final EnumC16942B4 mo21623c() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC17219o3
        /* JADX INFO: renamed from: d */
        public final boolean mo21624d() {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends d<MessageType, BuilderType>, BuilderType> extends AbstractC17254t3<MessageType, BuilderType> implements InterfaceC17080V3 {
        protected C17205m3<c> zzc = C17205m3.f55264d;

        /* JADX INFO: renamed from: t */
        public final C17205m3<c> m21729t() {
            C17205m3<c> c17205m3 = this.zzc;
            if (c17205m3.f55266b) {
                this.zzc = (C17205m3) c17205m3.clone();
            }
            return this.zzc;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f55331a = {1, 2, 3, 4, 5, 6, 7};
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f<ContainingType extends InterfaceC17066T3, Type> extends C4569o {
    }

    /* JADX INFO: renamed from: k */
    public static <T extends AbstractC17254t3<?, ?>> T m21716k(Class<T> cls) {
        T t9 = (T) zzc.get(cls);
        if (t9 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t9 = (T) zzc.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t9 != null) {
            return t9;
        }
        T t10 = (T) ((AbstractC17254t3) C17234q4.m21646a(cls)).mo20794l(6);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        zzc.put((Class<?>) cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: m */
    public static Object m21717m(Method method, InterfaceC17066T3 interfaceC17066T3, Object... objArr) {
        try {
            return method.invoke(interfaceC17066T3, objArr);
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

    /* JADX INFO: renamed from: n */
    public static <T extends AbstractC17254t3<?, ?>> void m21718n(Class<T> cls, T t9) {
        t9.m21722r();
        zzc.put(cls, t9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17080V3
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17254t3 mo21340a() {
        return (AbstractC17254t3) mo20794l(6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17066T3
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ b mo21325b() {
        return (b) mo20794l(5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17066T3
    /* JADX INFO: renamed from: c */
    public final int mo21326c() {
        return mo21244d(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17045Q2
    /* JADX INFO: renamed from: d */
    public final int mo21244d(InterfaceC17156f4 interfaceC17156f4) {
        int iMo21355e;
        int iMo21355e2;
        if (m21723s()) {
            if (interfaceC17156f4 == null) {
                C17140d4 c17140d4 = C17140d4.f55156c;
                c17140d4.getClass();
                iMo21355e2 = c17140d4.m21408a(getClass()).mo21355e(this);
            } else {
                iMo21355e2 = interfaceC17156f4.mo21355e(this);
            }
            if (iMo21355e2 >= 0) {
                return iMo21355e2;
            }
            throw new IllegalStateException(C1357c.m2282a(iMo21355e2, "serialized size must be non-negative, was "));
        }
        if (mo21247i() != Integer.MAX_VALUE) {
            return mo21247i();
        }
        if (interfaceC17156f4 == null) {
            C17140d4 c17140d5 = C17140d4.f55156c;
            c17140d5.getClass();
            iMo21355e = c17140d5.m21408a(getClass()).mo21355e(this);
        } else {
            iMo21355e = interfaceC17156f4.mo21355e(this);
        }
        mo21246h(iMo21355e);
        return iMo21355e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C17140d4 c17140d4 = C17140d4.f55156c;
        c17140d4.getClass();
        return c17140d4.m21408a(getClass()).mo21358h(this, (AbstractC17254t3) obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17066T3
    /* JADX INFO: renamed from: f */
    public final void mo21327f(AbstractC17147e3.a aVar) throws IOException {
        C17140d4 c17140d4 = C17140d4.f55156c;
        c17140d4.getClass();
        InterfaceC17156f4 interfaceC17156f4M21408a = c17140d4.m21408a(getClass());
        C17163g3 c17163g3 = aVar.f55168b;
        if (c17163g3 == null) {
            c17163g3 = new C17163g3(aVar);
        }
        interfaceC17156f4M21408a.mo21356f(this, c17163g3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17045Q2
    /* JADX INFO: renamed from: h */
    public final void mo21246h(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(C1357c.m2282a(i10, "serialized size must be non-negative, was "));
        }
        this.zzd = (i10 & Log.LOG_LEVEL_OFF) | (this.zzd & Integer.MIN_VALUE);
    }

    public final int hashCode() {
        if (m21723s()) {
            C17140d4 c17140d4 = C17140d4.f55156c;
            c17140d4.getClass();
            return c17140d4.m21408a(getClass()).mo21354d(this);
        }
        if (this.zza == 0) {
            C17140d4 c17140d5 = C17140d4.f55156c;
            c17140d5.getClass();
            this.zza = c17140d5.m21408a(getClass()).mo21354d(this);
        }
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17045Q2
    /* JADX INFO: renamed from: i */
    public final int mo21247i() {
        return this.zzd & Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: l */
    public abstract Object mo20794l(int i10);

    /* JADX INFO: renamed from: o */
    public final <MessageType extends AbstractC17254t3<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType m21719o() {
        return (BuilderType) mo20794l(5);
    }

    /* JADX INFO: renamed from: p */
    public final BuilderType m21720p() {
        BuilderType buildertype = (BuilderType) mo20794l(5);
        buildertype.m21724h(this);
        return buildertype;
    }

    /* JADX INFO: renamed from: q */
    public final void m21721q() {
        C17140d4 c17140d4 = C17140d4.f55156c;
        c17140d4.getClass();
        c17140d4.m21408a(getClass()).mo21353c(this);
        m21722r();
    }

    /* JADX INFO: renamed from: r */
    public final void m21722r() {
        this.zzd &= Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m21723s() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C17073U3.f55058a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C17073U3.m21335c(this, sb2, 0);
        return sb2.toString();
    }
}

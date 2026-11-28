package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.AbstractC4695t3;
import com.google.android.gms.internal.measurement.AbstractC4695t3.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4695t3<MessageType extends AbstractC4695t3<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends Q2<MessageType, BuilderType> {
    private static Map<Class<?>, AbstractC4695t3<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected C4662o4 zzb = C4662o4.f53832f;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T extends AbstractC4695t3<T, ?>> extends Gj.p {
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends AbstractC4695t3<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends R2<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f53884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f53885b;

        public b(MessageType messagetype) {
            this.f53884a = messagetype;
            if (messagetype.s()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f53885b = (MessageType) messagetype.l(4);
        }

        public final /* synthetic */ Object clone() throws CloneNotSupportedException {
            b bVar = (b) this.f53884a.l(5);
            bVar.f53885b = (MessageType) j();
            return bVar;
        }

        public final BuilderType h(MessageType messagetype) {
            MessageType messagetype2 = this.f53884a;
            if (messagetype2.equals(messagetype)) {
                return this;
            }
            if (!this.f53885b.s()) {
                MessageType messagetype3 = (MessageType) messagetype2.l(4);
                MessageType messagetype4 = this.f53885b;
                C4585d4 c4585d4 = C4585d4.f53712c;
                c4585d4.getClass();
                c4585d4.a(messagetype3.getClass()).i(messagetype3, messagetype4);
                this.f53885b = messagetype3;
            }
            MessageType messagetype5 = this.f53885b;
            C4585d4 c4585d5 = C4585d4.f53712c;
            c4585d5.getClass();
            c4585d5.a(messagetype5.getClass()).i(messagetype5, messagetype);
            return this;
        }

        public final AbstractC4695t3 i() {
            AbstractC4695t3 abstractC4695t3J = j();
            abstractC4695t3J.getClass();
            boolean zB = true;
            byte bByteValue = ((Byte) abstractC4695t3J.l(1)).byteValue();
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zB = false;
                } else {
                    C4585d4 c4585d4 = C4585d4.f53712c;
                    c4585d4.getClass();
                    zB = c4585d4.a(abstractC4695t3J.getClass()).b(abstractC4695t3J);
                    abstractC4695t3J.l(2);
                }
            }
            if (zB) {
                return abstractC4695t3J;
            }
            throw new C4655n4("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }

        public final AbstractC4695t3 j() {
            if (!this.f53885b.s()) {
                return this.f53885b;
            }
            this.f53885b.q();
            return this.f53885b;
        }

        public final void k() {
            if (this.f53885b.s()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f53884a.l(4);
            MessageType messagetype2 = this.f53885b;
            C4585d4 c4585d4 = C4585d4.f53712c;
            c4585d4.getClass();
            c4585d4.a(messagetype.getClass()).i(messagetype, messagetype2);
            this.f53885b = messagetype;
        }

        public final void l(byte[] bArr, int i10, C4612h3 c4612h3) throws B3 {
            if (!this.f53885b.s()) {
                MessageType messagetype = (MessageType) this.f53884a.l(4);
                MessageType messagetype2 = this.f53885b;
                C4585d4 c4585d4 = C4585d4.f53712c;
                c4585d4.getClass();
                c4585d4.a(messagetype.getClass()).i(messagetype, messagetype2);
                this.f53885b = messagetype;
            }
            try {
                C4585d4 c4585d5 = C4585d4.f53712c;
                MessageType messagetype3 = this.f53885b;
                c4585d5.getClass();
                c4585d5.a(messagetype3.getClass()).g(this.f53885b, bArr, 0, i10, new W2(c4612h3));
            } catch (B3 e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw B3.d();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4661o3<c> {
        @Override // com.google.android.gms.internal.measurement.InterfaceC4661o3
        public final EnumC4710v4 b() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4661o3
        public final B4 c() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4661o3
        public final boolean d() {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends d<MessageType, BuilderType>, BuilderType> extends AbstractC4695t3<MessageType, BuilderType> implements V3 {
        protected C4647m3<c> zzc = C4647m3.f53820d;

        public final C4647m3<c> t() {
            C4647m3<c> c4647m3 = this.zzc;
            if (c4647m3.f53822b) {
                this.zzc = (C4647m3) c4647m3.clone();
            }
            return this.zzc;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53886a = {1, 2, 3, 4, 5, 6, 7};
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f<ContainingType extends T3, Type> extends P0.o {
    }

    public static <T extends AbstractC4695t3<?, ?>> T k(Class<T> cls) {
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
        T t10 = (T) ((AbstractC4695t3) C4676q4.a(cls)).l(6);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        zzc.put((Class<?>) cls, t10);
        return t10;
    }

    public static Object m(Method method, T3 t9, Object... objArr) {
        try {
            return method.invoke(t9, objArr);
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

    public static <T extends AbstractC4695t3<?, ?>> void n(Class<T> cls, T t9) {
        t9.r();
        zzc.put(cls, t9);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    public final /* synthetic */ AbstractC4695t3 a() {
        return (AbstractC4695t3) l(6);
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final /* synthetic */ b b() {
        return (b) l(5);
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final int c() {
        return d(null);
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final int d(InterfaceC4599f4 interfaceC4599f4) {
        int iE;
        int iE2;
        if (s()) {
            if (interfaceC4599f4 == null) {
                C4585d4 c4585d4 = C4585d4.f53712c;
                c4585d4.getClass();
                iE2 = c4585d4.a(getClass()).e(this);
            } else {
                iE2 = interfaceC4599f4.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            throw new IllegalStateException(F9.c.a(iE2, "serialized size must be non-negative, was "));
        }
        if (i() != Integer.MAX_VALUE) {
            return i();
        }
        if (interfaceC4599f4 == null) {
            C4585d4 c4585d5 = C4585d4.f53712c;
            c4585d5.getClass();
            iE = c4585d5.a(getClass()).e(this);
        } else {
            iE = interfaceC4599f4.e(this);
        }
        h(iE);
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4585d4 c4585d4 = C4585d4.f53712c;
        c4585d4.getClass();
        return c4585d4.a(getClass()).h(this, (AbstractC4695t3) obj);
    }

    @Override // com.google.android.gms.internal.measurement.T3
    public final void f(AbstractC4591e3.a aVar) throws IOException {
        C4585d4 c4585d4 = C4585d4.f53712c;
        c4585d4.getClass();
        InterfaceC4599f4 interfaceC4599f4A = c4585d4.a(getClass());
        C4605g3 c4605g3 = aVar.f53724b;
        if (c4605g3 == null) {
            c4605g3 = new C4605g3(aVar);
        }
        interfaceC4599f4A.f(this, c4605g3);
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final void h(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(F9.c.a(i10, "serialized size must be non-negative, was "));
        }
        this.zzd = (i10 & Log.LOG_LEVEL_OFF) | (this.zzd & Integer.MIN_VALUE);
    }

    public final int hashCode() {
        if (s()) {
            C4585d4 c4585d4 = C4585d4.f53712c;
            c4585d4.getClass();
            return c4585d4.a(getClass()).d(this);
        }
        if (this.zza == 0) {
            C4585d4 c4585d5 = C4585d4.f53712c;
            c4585d5.getClass();
            this.zza = c4585d5.a(getClass()).d(this);
        }
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final int i() {
        return this.zzd & Log.LOG_LEVEL_OFF;
    }

    public abstract Object l(int i10);

    public final <MessageType extends AbstractC4695t3<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType o() {
        return (BuilderType) l(5);
    }

    public final BuilderType p() {
        BuilderType buildertype = (BuilderType) l(5);
        buildertype.h(this);
        return buildertype;
    }

    public final void q() {
        C4585d4 c4585d4 = C4585d4.f53712c;
        c4585d4.getClass();
        c4585d4.a(getClass()).c(this);
        r();
    }

    public final void r() {
        this.zzd &= Log.LOG_LEVEL_OFF;
    }

    public final boolean s() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = U3.f53615a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        U3.c(this, sb2, 0);
        return sb2.toString();
    }
}

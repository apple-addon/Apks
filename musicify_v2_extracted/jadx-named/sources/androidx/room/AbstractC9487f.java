package androidx.room;

import bi.C10083v;
import bi.C10085x;
import ci.C10359b;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p066D0.C0744n;
import p067D1.C0748c;
import p279N5.C3874b0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: androidx.room.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014J'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001eJ/\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 J1\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001f\u0010!J/\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J-\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b#\u0010%¨\u0006&"}, m26487d2 = {"Landroidx/room/f;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lo5/c;", "statement", "entity", "", "bind", "(Lo5/c;Ljava/lang/Object;)V", "Lo5/a;", "connection", "insert", "(Lo5/a;Ljava/lang/Object;)V", "", "entities", "(Lo5/a;[Ljava/lang/Object;)V", "", "(Lo5/a;Ljava/lang/Iterable;)V", "", "insertAndReturnId", "(Lo5/a;Ljava/lang/Object;)J", "", "", "insertAndReturnIdsArray", "(Lo5/a;Ljava/util/Collection;)[J", "(Lo5/a;[Ljava/lang/Object;)[J", "insertAndReturnIdsArrayBox", "(Lo5/a;Ljava/util/Collection;)[Ljava/lang/Long;", "(Lo5/a;[Ljava/lang/Object;)[Ljava/lang/Long;", "", "insertAndReturnIdsList", "(Lo5/a;[Ljava/lang/Object;)Ljava/util/List;", "(Lo5/a;Ljava/util/Collection;)Ljava/util/List;", "room-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class AbstractC9487f<T> {
    public abstract void bind(InterfaceC21052c statement, T entity);

    public abstract String createQuery();

    public final void insert(InterfaceC21050a connection, T entity) throws Exception {
        C19981l.m26525g(connection, "connection");
        if (entity == null) {
            return;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            bind(interfaceC21052cMo24558J0, entity);
            interfaceC21052cMo24558J0.mo13839H0();
            interfaceC21052cMo24558J0.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final long insertAndReturnId(InterfaceC21050a connection, T entity) throws Exception {
        C19981l.m26525g(connection, "connection");
        if (entity == null) {
            return -1L;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            bind(interfaceC21052cMo24558J0, entity);
            interfaceC21052cMo24558J0.mo13839H0();
            interfaceC21052cMo24558J0.close();
            return C0744n.m1355f(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long[] insertAndReturnIdsArray(InterfaceC21050a connection, Collection<? extends T> entities) {
        long jM1355f;
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return new long[0];
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            int size = entities.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objM14442X = C10083v.m14442X(i10, entities);
                if (objM14442X != null) {
                    bind(interfaceC21052cMo24558J0, objM14442X);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    jM1355f = C0744n.m1355f(connection);
                } else {
                    jM1355f = -1;
                }
                jArr[i10] = jM1355f;
            }
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Long[] insertAndReturnIdsArrayBox(InterfaceC21050a connection, Collection<? extends T> entities) {
        long jM1355f;
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return new Long[0];
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objM14442X = C10083v.m14442X(i10, entities);
                if (objM14442X != null) {
                    bind(interfaceC21052cMo24558J0, objM14442X);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    jM1355f = C0744n.m1355f(connection);
                } else {
                    jM1355f = -1;
                }
                lArr[i10] = Long.valueOf(jM1355f);
            }
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(InterfaceC21050a connection, T[] entities) {
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return C10085x.f36819a;
        }
        C10359b c10359bM565i = C0354c.m565i();
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(interfaceC21052cMo24558J0, t9);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    c10359bM565i.add(Long.valueOf(C0744n.m1355f(connection)));
                } else {
                    c10359bM565i.add(-1L);
                }
            }
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return C0354c.m560d(c10359bM565i);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void insert(InterfaceC21050a connection, T[] entities) {
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            C19971b c19971bM1378s = C0748c.m1378s(entities);
            while (c19971bM1378s.hasNext()) {
                Object next = c19971bM1378s.next();
                if (next != null) {
                    bind(interfaceC21052cMo24558J0, next);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                }
            }
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final long[] insertAndReturnIdsArray(InterfaceC21050a connection, T[] entities) {
        long jM1355f;
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return new long[0];
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            int length = entities.length;
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                T t9 = entities[i10];
                if (t9 != null) {
                    bind(interfaceC21052cMo24558J0, t9);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    jM1355f = C0744n.m1355f(connection);
                } else {
                    jM1355f = -1;
                }
                jArr[i10] = jM1355f;
            }
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(InterfaceC21050a connection, T[] entities) {
        long jM1355f;
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return new Long[0];
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                T t9 = entities[i10];
                if (t9 != null) {
                    bind(interfaceC21052cMo24558J0, t9);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    jM1355f = C0744n.m1355f(connection);
                } else {
                    jM1355f = -1;
                }
                lArr[i10] = Long.valueOf(jM1355f);
            }
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final void insert(InterfaceC21050a connection, Iterable<? extends T> entities) {
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(interfaceC21052cMo24558J0, t9);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                }
            }
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(InterfaceC21050a connection, Collection<? extends T> entities) {
        C19981l.m26525g(connection, "connection");
        if (entities == null) {
            return C10085x.f36819a;
        }
        C10359b c10359bM565i = C0354c.m565i();
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(interfaceC21052cMo24558J0, t9);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    c10359bM565i.add(Long.valueOf(C0744n.m1355f(connection)));
                } else {
                    c10359bM565i.add(-1L);
                }
            }
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return C0354c.m560d(c10359bM565i);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }
}

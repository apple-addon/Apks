package androidx.room;

import N5.b0;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5258b;

/* JADX INFO: renamed from: androidx.room.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014J'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001eJ/\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 J1\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001f\u0010!J/\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J-\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b#\u0010%¨\u0006&"}, d2 = {"Landroidx/room/f;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lo5/c;", "statement", "entity", "", "bind", "(Lo5/c;Ljava/lang/Object;)V", "Lo5/a;", "connection", "insert", "(Lo5/a;Ljava/lang/Object;)V", "", "entities", "(Lo5/a;[Ljava/lang/Object;)V", "", "(Lo5/a;Ljava/lang/Iterable;)V", "", "insertAndReturnId", "(Lo5/a;Ljava/lang/Object;)J", "", "", "insertAndReturnIdsArray", "(Lo5/a;Ljava/util/Collection;)[J", "(Lo5/a;[Ljava/lang/Object;)[J", "insertAndReturnIdsArrayBox", "(Lo5/a;Ljava/util/Collection;)[Ljava/lang/Long;", "(Lo5/a;[Ljava/lang/Object;)[Ljava/lang/Long;", "", "insertAndReturnIdsList", "(Lo5/a;[Ljava/lang/Object;)Ljava/util/List;", "(Lo5/a;Ljava/util/Collection;)Ljava/util/List;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC2972f<T> {
    public abstract void bind(p295o5.c statement, T entity);

    public abstract String createQuery();

    public final void insert(p295o5.a connection, T entity) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entity == null) {
            return;
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            bind(cVarJ0, entity);
            cVarJ0.H0();
            cVarJ0.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final long insertAndReturnId(p295o5.a connection, T entity) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entity == null) {
            return -1L;
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            bind(cVarJ0, entity);
            cVarJ0.H0();
            cVarJ0.close();
            return D0.n.f(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long[] insertAndReturnIdsArray(p295o5.a connection, Collection<? extends T> entities) {
        long jF;
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return new long[0];
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            int size = entities.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objX = p042bi.v.X(i10, entities);
                if (objX != null) {
                    bind(cVarJ0, objX);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    jF = D0.n.f(connection);
                } else {
                    jF = -1;
                }
                jArr[i10] = jF;
            }
            b0.b(cVarJ0, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Long[] insertAndReturnIdsArrayBox(p295o5.a connection, Collection<? extends T> entities) {
        long jF;
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return new Long[0];
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objX = p042bi.v.X(i10, entities);
                if (objX != null) {
                    bind(cVarJ0, objX);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    jF = D0.n.f(connection);
                } else {
                    jF = -1;
                }
                lArr[i10] = Long.valueOf(jF);
            }
            b0.b(cVarJ0, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(p295o5.a connection, T[] entities) {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return p042bi.x.f36258a;
        }
        p064ci.b bVarI = Bd.c.i();
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(cVarJ0, t9);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    bVarI.add(Long.valueOf(D0.n.f(connection)));
                } else {
                    bVarI.add(-1L);
                }
            }
            Unit unit = Unit.f62964a;
            b0.b(cVarJ0, null);
            return Bd.c.d(bVarI);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void insert(p295o5.a connection, T[] entities) {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return;
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            C5258b c5258bS = D1.c.s(entities);
            while (c5258bS.hasNext()) {
                Object next = c5258bS.next();
                if (next != null) {
                    bind(cVarJ0, next);
                    cVarJ0.H0();
                    cVarJ0.reset();
                }
            }
            Unit unit = Unit.f62964a;
            b0.b(cVarJ0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final long[] insertAndReturnIdsArray(p295o5.a connection, T[] entities) {
        long jF;
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return new long[0];
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            int length = entities.length;
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                T t9 = entities[i10];
                if (t9 != null) {
                    bind(cVarJ0, t9);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    jF = D0.n.f(connection);
                } else {
                    jF = -1;
                }
                jArr[i10] = jF;
            }
            b0.b(cVarJ0, null);
            return jArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(p295o5.a connection, T[] entities) {
        long jF;
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return new Long[0];
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                T t9 = entities[i10];
                if (t9 != null) {
                    bind(cVarJ0, t9);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    jF = D0.n.f(connection);
                } else {
                    jF = -1;
                }
                lArr[i10] = Long.valueOf(jF);
            }
            b0.b(cVarJ0, null);
            return lArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final void insert(p295o5.a connection, Iterable<? extends T> entities) {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return;
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(cVarJ0, t9);
                    cVarJ0.H0();
                    cVarJ0.reset();
                }
            }
            Unit unit = Unit.f62964a;
            b0.b(cVarJ0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final List<Long> insertAndReturnIdsList(p295o5.a connection, Collection<? extends T> entities) {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entities == null) {
            return p042bi.x.f36258a;
        }
        p064ci.b bVarI = Bd.c.i();
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(cVarJ0, t9);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    bVarI.add(Long.valueOf(D0.n.f(connection)));
                } else {
                    bVarI.add(-1L);
                }
            }
            Unit unit = Unit.f62964a;
            b0.b(cVarJ0, null);
            return Bd.c.d(bVarI);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }
}

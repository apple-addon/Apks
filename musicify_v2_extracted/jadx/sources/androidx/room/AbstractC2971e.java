package androidx.room;

import N5.b0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5258b;

/* JADX INFO: renamed from: androidx.room.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/room/e;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lo5/c;", "statement", "entity", "", "bind", "(Lo5/c;Ljava/lang/Object;)V", "Lo5/a;", "connection", "", PersonalSocialProfile.Attribute.HANDLE, "(Lo5/a;Ljava/lang/Object;)I", "", "entities", "handleMultiple", "(Lo5/a;Ljava/lang/Iterable;)I", "", "(Lo5/a;[Ljava/lang/Object;)I", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC2971e<T> {
    public abstract void bind(p295o5.c statement, T entity);

    public abstract String createQuery();

    public final int handle(p295o5.a connection, T entity) {
        kotlin.jvm.internal.l.g(connection, "connection");
        if (entity == null) {
            return 0;
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            bind(cVarJ0, entity);
            cVarJ0.H0();
            cVarJ0.close();
            return D0.n.g(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(p295o5.a connection, Iterable<? extends T> entities) {
        kotlin.jvm.internal.l.g(connection, "connection");
        int iG = 0;
        if (entities == null) {
            return 0;
        }
        p295o5.c cVarJ0 = connection.J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(cVarJ0, t9);
                    cVarJ0.H0();
                    cVarJ0.reset();
                    iG += D0.n.g(connection);
                }
            }
            Unit unit = Unit.f62964a;
            b0.b(cVarJ0, null);
            return iG;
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
    public final int handleMultiple(p295o5.a connection, T[] entities) {
        kotlin.jvm.internal.l.g(connection, "connection");
        int iG = 0;
        if (entities == null) {
            return 0;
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
                    iG += D0.n.g(connection);
                }
            }
            Unit unit = Unit.f62964a;
            b0.b(cVarJ0, null);
            return iG;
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

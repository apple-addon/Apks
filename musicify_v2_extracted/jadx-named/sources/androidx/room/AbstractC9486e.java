package androidx.room;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p067D1.C0748c;
import p279N5.C3874b0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: androidx.room.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Landroidx/room/e;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lo5/c;", "statement", "entity", "", "bind", "(Lo5/c;Ljava/lang/Object;)V", "Lo5/a;", "connection", "", PersonalSocialProfile.Attribute.HANDLE, "(Lo5/a;Ljava/lang/Object;)I", "", "entities", "handleMultiple", "(Lo5/a;Ljava/lang/Iterable;)I", "", "(Lo5/a;[Ljava/lang/Object;)I", "room-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class AbstractC9486e<T> {
    public abstract void bind(InterfaceC21052c statement, T entity);

    public abstract String createQuery();

    public final int handle(InterfaceC21050a connection, T entity) {
        C19981l.m26525g(connection, "connection");
        if (entity == null) {
            return 0;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            bind(interfaceC21052cMo24558J0, entity);
            interfaceC21052cMo24558J0.mo13839H0();
            interfaceC21052cMo24558J0.close();
            return C0744n.m1356g(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    public final int handleMultiple(InterfaceC21050a connection, Iterable<? extends T> entities) {
        C19981l.m26525g(connection, "connection");
        int iM1356g = 0;
        if (entities == null) {
            return 0;
        }
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0(createQuery());
        try {
            for (T t9 : entities) {
                if (t9 != null) {
                    bind(interfaceC21052cMo24558J0, t9);
                    interfaceC21052cMo24558J0.mo13839H0();
                    interfaceC21052cMo24558J0.reset();
                    iM1356g += C0744n.m1356g(connection);
                }
            }
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return iM1356g;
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
    public final int handleMultiple(InterfaceC21050a connection, T[] entities) {
        C19981l.m26525g(connection, "connection");
        int iM1356g = 0;
        if (entities == null) {
            return 0;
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
                    iM1356g += C0744n.m1356g(connection);
                }
            }
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(interfaceC21052cMo24558J0, null);
            return iM1356g;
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

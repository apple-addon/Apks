package p615e5;

import androidx.room.AbstractC9504w;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: renamed from: e5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18238a {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w.f f58628a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f58629b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f58630c = new AtomicBoolean(false);

    public C18238a(AbstractC9504w.f fVar) {
        this.f58628a = fVar;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m24251a() {
        synchronized (this) {
            if (this.f58630c.get()) {
                return false;
            }
            this.f58629b.incrementAndGet();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24252b() {
        synchronized (this) {
            this.f58629b.decrementAndGet();
            if (this.f58629b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            Unit unit = Unit.f64582a;
        }
    }
}

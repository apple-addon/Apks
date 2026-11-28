package J3;

import C3.C1004w;
import android.database.Cursor;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: J3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1368z implements C1004w.a, Od.m.a, p326pg.d, EventDispatcher.Event, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7976a;

    public /* synthetic */ C1368z(int i10) {
        this.f7976a = i10;
    }

    @Override // Od.m.a
    public Object apply(Object obj) {
        switch (this.f7976a) {
            case 1:
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            default:
                return (Map) obj;
        }
    }

    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        Set setC = vVar.c(p326pg.u.a(Xg.d.class));
        Xg.c cVar = Xg.c.f26388b;
        if (cVar == null) {
            synchronized (Xg.c.class) {
                try {
                    cVar = Xg.c.f26388b;
                    if (cVar == null) {
                        cVar = new Xg.c();
                        Xg.c.f26388b = cVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return new Xg.b(setC, cVar);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionReleased();
    }

    public /* synthetic */ C1368z(InterfaceC1328b.a aVar, C4.f fVar) {
        this.f7976a = 0;
    }
}

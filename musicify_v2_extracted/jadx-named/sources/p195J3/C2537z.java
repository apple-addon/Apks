package p195J3;

import android.database.Cursor;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.util.EventDispatcher;
import java.util.Map;
import java.util.Set;
import p047C3.C0549w;
import p048C4.C0558f;
import p083Dh.InterfaceC0875g;
import p307Od.C4482m;
import p493Xg.AbstractC7841d;
import p493Xg.C7839b;
import p493Xg.C7840c;
import pg.C21659u;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: J3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2537z implements C0549w.a, C4482m.a, InterfaceC21642d, EventDispatcher.Event, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8067a;

    public /* synthetic */ C2537z(int i10) {
        this.f8067a = i10;
    }

    @Override // p307Od.C4482m.a
    public Object apply(Object obj) {
        switch (this.f8067a) {
            case 1:
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            default:
                return (Map) obj;
        }
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        Set setMo28304c = c21660v.mo28304c(C21659u.m28317a(AbstractC7841d.class));
        C7840c c7840c = C7840c.f26741b;
        if (c7840c == null) {
            synchronized (C7840c.class) {
                try {
                    c7840c = C7840c.f26741b;
                    if (c7840c == null) {
                        c7840c = new C7840c();
                        C7840c.f26741b = c7840c;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return new C7839b(setMo28304c, c7840c);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmSessionReleased();
    }

    public /* synthetic */ C2537z(InterfaceC2489b.a aVar, C0558f c0558f) {
        this.f8067a = 0;
    }
}

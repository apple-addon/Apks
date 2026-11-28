package p549aa;

import android.media.AudioManager;
import bi.C10083v;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7955f;
import p507Y9.C7966q;
import p527Z9.InterfaceC8251a;
import p932wc.C24676a;
import pa.C21546a;
import pa.C21550e;
import sa.C23138f;

/* JADX INFO: renamed from: aa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8465a implements InterfaceC8251a {

    /* JADX INFO: renamed from: a */
    public final C7955f f29337a;

    /* JADX INFO: renamed from: b */
    public final C21550e f29338b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f29339c;

    public C8465a(C7955f wranglerPlayerController, C21550e remoteClient, ArrayList listeners) {
        C19981l.m26525g(wranglerPlayerController, "wranglerPlayerController");
        C19981l.m26525g(remoteClient, "remoteClient");
        C19981l.m26525g(listeners, "listeners");
        this.f29337a = wranglerPlayerController;
        this.f29338b = remoteClient;
        this.f29339c = C10083v.m14428O0(listeners);
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: a */
    public final void mo10793a(InterfaceC8251a.a aVar) {
        synchronized (this.f29339c) {
            this.f29339c.add(aVar);
        }
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: b */
    public final void mo10794b() {
        C21550e c21550e = this.f29338b;
        c21550e.f69917e.m29458c();
        if (c21550e.f69919g != -1) {
            Object systemService = c21550e.f69913a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).setStreamVolume(3, c21550e.f69919g, 0);
            c21550e.f69919g = -1;
        }
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: c */
    public final String mo10795c() {
        C21546a c21546a = this.f29338b.f69917e.f77246j;
        if (c21546a != null) {
            return c21546a.f69889h;
        }
        return null;
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: d */
    public final C24676a[] mo10796d() {
        C24676a[] c24676aArr = this.f29338b.f69917e.f77243g;
        ArrayList arrayList = new ArrayList();
        for (C24676a c24676a : c24676aArr) {
            if (!c24676a.f84148g) {
                arrayList.add(c24676a);
            }
        }
        return (C24676a[]) arrayList.toArray(new C24676a[0]);
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: e */
    public final String mo10797e() {
        String str;
        C21546a c21546a = this.f29338b.f69917e.f77246j;
        return (c21546a == null || (str = c21546a.f69890i) == null) ? "" : str;
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: f */
    public final void mo10798f(InterfaceC8251a.a listener) {
        C19981l.m26525g(listener, "listener");
        synchronized (this.f29339c) {
            this.f29339c.remove(listener);
        }
    }

    @Override // p527Z9.InterfaceC8251a
    /* JADX INFO: renamed from: k */
    public final boolean mo10799k() {
        return this.f29338b.f69917e.f77240d == C23138f.a.Connected;
    }

    @Override // p527Z9.InterfaceC8251a
    public final void setVolume(float f10) {
        if (f10 >= -0.1f) {
            C7955f c7955f = this.f29337a;
            c7955f.getClass();
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7966q(c7955f, f10, null), 3);
        }
    }
}

package p146ge;

import Ve.InterfaceC2603f;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p038be.Q;
import p082de.C4944x;
import p146ge.t;
import p227ke.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4993b f58823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4944x f58825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f58826d;

    public v(String str) {
        C4992a.c(str);
        this.f58824b = str;
        this.f58823a = new C4993b("MediaControlChannel", null);
        this.f58826d = Collections.synchronizedList(new ArrayList());
    }

    public final void a(t tVar) {
        this.f58826d.add(tVar);
    }

    public final void b(final long j10, String str) throws IllegalStateException {
        Object[] objArr = {str, null};
        C4993b c4993b = this.f58823a;
        c4993b.getClass();
        if (!Build.TYPE.equals("user") && c4993b.f58771b && Log.isLoggable(c4993b.f58770a, 2)) {
            c4993b.c("Sending text message: %s to: %s", objArr);
        }
        final C4944x c4944x = this.f58825c;
        if (c4944x == null) {
            c4993b.c("Attempt to send text message without a sink", new Object[0]);
            return;
        }
        Q q2 = c4944x.f56865a;
        if (q2 == null) {
            throw new IllegalStateException("Device is not connected");
        }
        q2.l(this.f58824b, str).d(new InterfaceC2603f() { // from class: de.w
            @Override // Ve.InterfaceC2603f
            public final void onFailure(Exception exc) {
                int i10 = exc instanceof b ? ((b) exc).f62858a.f52827a : 13;
                Iterator it = c4944x.f56867c.f56834c.f58826d.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).d(j10, i10, null);
                }
            }
        });
    }

    public final long c() {
        C4944x c4944x = this.f58825c;
        if (c4944x != null) {
            return c4944x.f56866b.getAndIncrement();
        }
        this.f58823a.c("Attempt to generate requestId without a sink", new Object[0]);
        return 0L;
    }
}

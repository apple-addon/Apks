package ge;

import android.os.Build;
import android.util.Log;
import be.C9969Q;
import de.C18143x;
import ge.C18750t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ke.C19921b;
import p452Ve.InterfaceC7196f;

/* JADX INFO: renamed from: ge.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18752v {

    /* JADX INFO: renamed from: a */
    public final C18732b f60383a;

    /* JADX INFO: renamed from: b */
    public final String f60384b;

    /* JADX INFO: renamed from: c */
    public C18143x f60385c;

    /* JADX INFO: renamed from: d */
    public final List f60386d;

    public C18752v(String str) {
        C18731a.m24852c(str);
        this.f60384b = str;
        this.f60383a = new C18732b("MediaControlChannel", null);
        this.f60386d = Collections.synchronizedList(new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    public final void m24878a(C18750t c18750t) {
        this.f60386d.add(c18750t);
    }

    /* JADX INFO: renamed from: b */
    public final void m24879b(final long j10, String str) throws IllegalStateException {
        Object[] objArr = {str, null};
        C18732b c18732b = this.f60383a;
        c18732b.getClass();
        if (!Build.TYPE.equals("user") && c18732b.f60329b && Log.isLoggable(c18732b.f60328a, 2)) {
            c18732b.m24858c("Sending text message: %s to: %s", objArr);
        }
        final C18143x c18143x = this.f60385c;
        if (c18143x == null) {
            c18732b.m24858c("Attempt to send text message without a sink", new Object[0]);
            return;
        }
        C9969Q c9969q = c18143x.f58374a;
        if (c9969q == null) {
            throw new IllegalStateException("Device is not connected");
        }
        c9969q.m14225l(this.f60384b, str).mo9664d(new InterfaceC7196f() { // from class: de.w
            @Override // p452Ve.InterfaceC7196f
            public final void onFailure(Exception exc) {
                int i10 = exc instanceof C19921b ? ((C19921b) exc).f64474a.f54261a : 13;
                Iterator it = c18143x.f58376c.f58342c.f60386d.iterator();
                while (it.hasNext()) {
                    ((C18750t) it.next()).m24875d(j10, i10, null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final long m24880c() {
        C18143x c18143x = this.f60385c;
        if (c18143x != null) {
            return c18143x.f58375b.getAndIncrement();
        }
        this.f60383a.m24858c("Attempt to generate requestId without a sink", new Object[0]);
        return 0L;
    }
}

package p186ie;

import Ve.l;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f59832b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f59834d;

    public w(int i10, int i11, Bundle bundle) {
        this.f59831a = i10;
        this.f59833c = i11;
        this.f59834d = bundle;
    }

    public abstract void a(Bundle bundle);

    public abstract boolean b();

    public final void c(x xVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            xVar.toString();
        }
        this.f59832b.a(xVar);
    }

    public final String toString() {
        return "Request { what=" + this.f59833c + " id=" + this.f59831a + " oneWay=" + b() + "}";
    }
}

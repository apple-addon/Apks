package ie;

import android.os.Bundle;
import android.util.Log;
import p452Ve.C7202l;

/* JADX INFO: renamed from: ie.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19168w {

    /* JADX INFO: renamed from: a */
    public final int f61399a;

    /* JADX INFO: renamed from: b */
    public final C7202l f61400b = new C7202l();

    /* JADX INFO: renamed from: c */
    public final int f61401c;

    /* JADX INFO: renamed from: d */
    public final Bundle f61402d;

    public AbstractC19168w(int i10, int i11, Bundle bundle) {
        this.f61399a = i10;
        this.f61401c = i11;
        this.f61402d = bundle;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo25389a(Bundle bundle);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo25390b();

    /* JADX INFO: renamed from: c */
    public final void m25391c(C19169x c19169x) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            c19169x.toString();
        }
        this.f61400b.m9685a(c19169x);
    }

    public final String toString() {
        return "Request { what=" + this.f61401c + " id=" + this.f61399a + " oneWay=" + mo25390b() + "}";
    }
}

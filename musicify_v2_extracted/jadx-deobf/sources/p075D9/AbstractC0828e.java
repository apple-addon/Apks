package p075D9;

import android.content.Context;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import p083Dh.InterfaceC0873e;
import p324P9.C4592d;
import p324P9.C4594f;

/* JADX INFO: renamed from: D9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0828e {

    /* JADX INFO: renamed from: a */
    public boolean f2807a = false;

    /* JADX INFO: renamed from: b */
    public final Context f2808b;

    public AbstractC0828e() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f2808b = AppleMusicApplication.C10541a.m15193a();
    }

    /* JADX INFO: renamed from: a */
    public void mo1477a() {
        Object objMo1481f = mo1481f();
        if (objMo1481f != null) {
            C4594f.m6896a(new C4592d(mo1484i(), objMo1481f));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1478b() {
        Object objMo1482g = mo1482g();
        if (objMo1482g == null || this.f2807a) {
            return;
        }
        C4594f.m6896a(new C4592d(mo1485j(), objMo1482g));
    }

    /* JADX INFO: renamed from: c */
    public void mo1479c() {
        Object objMo1483h = mo1483h();
        if (objMo1483h == null || this.f2807a) {
            return;
        }
        C4594f.m6896a(new C4592d(mo1486k(), objMo1483h));
    }

    /* JADX INFO: renamed from: d */
    public void mo1470d() {
        try {
            m1478b();
            mo1480e(new C0827d(this));
        } catch (Exception unused) {
            mo1477a();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo1480e(InterfaceC0873e<SVMediaError> interfaceC0873e);

    /* JADX INFO: renamed from: f */
    public abstract Object mo1481f();

    /* JADX INFO: renamed from: g */
    public Object mo1482g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo1483h();

    /* JADX INFO: renamed from: i */
    public abstract int mo1484i();

    /* JADX INFO: renamed from: j */
    public int mo1485j() {
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo1486k();
}

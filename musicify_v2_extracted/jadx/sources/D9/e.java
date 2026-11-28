package D9;

import android.content.Context;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2805a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2806b;

    public e() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f2806b = AppleMusicApplication.a.a();
    }

    public void a() {
        Object objF = f();
        if (objF != null) {
            P9.f.a(new P9.d(i(), objF));
        }
    }

    public final void b() {
        Object objG = g();
        if (objG == null || this.f2805a) {
            return;
        }
        P9.f.a(new P9.d(j(), objG));
    }

    public void c() {
        Object objH = h();
        if (objH == null || this.f2805a) {
            return;
        }
        P9.f.a(new P9.d(k(), objH));
    }

    public void d() {
        try {
            b();
            e(new d(this));
        } catch (Exception unused) {
            a();
        }
    }

    public abstract void e(Dh.e<SVMediaError> eVar);

    public abstract Object f();

    public Object g() {
        return null;
    }

    public abstract Object h();

    public abstract int i();

    public int j() {
        return -1;
    }

    public abstract int k();
}

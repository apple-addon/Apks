package androidx.fragment.app;

import android.os.Handler;
import android.view.LayoutInflater;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.fragment.app.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9038y<E> extends AbstractC9035v {

    /* JADX INFO: renamed from: a */
    public final ActivityC9033t f31622a;

    /* JADX INFO: renamed from: b */
    public final ActivityC9033t f31623b;

    /* JADX INFO: renamed from: c */
    public final Handler f31624c;

    /* JADX INFO: renamed from: d */
    public final C8990H f31625d;

    public AbstractC9038y(ActivityC9033t activityC9033t) {
        Handler handler = new Handler();
        this.f31625d = new C8990H();
        this.f31622a = activityC9033t;
        this.f31623b = activityC9033t;
        this.f31624c = handler;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo12343g(PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: i */
    public abstract ActivityC9033t mo12345i();

    /* JADX INFO: renamed from: j */
    public abstract LayoutInflater mo12346j();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo12347k(String str);

    /* JADX INFO: renamed from: l */
    public abstract void mo12348l();
}

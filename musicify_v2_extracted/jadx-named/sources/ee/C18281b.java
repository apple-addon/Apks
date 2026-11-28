package ee;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import de.C18121b;
import ne.C20856m;

/* JADX INFO: renamed from: ee.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18281b {

    /* JADX INFO: renamed from: a */
    public final Context f58763a;

    /* JADX INFO: renamed from: b */
    public final C18121b f58764b;

    /* JADX INFO: renamed from: c */
    public Uri f58765c;

    /* JADX INFO: renamed from: d */
    public AsyncTaskC18283d f58766d;

    /* JADX INFO: renamed from: e */
    public InterfaceC18280a f58767e;

    public C18281b(Context context) {
        this(context, new C18121b(-1, 0, 0));
    }

    /* JADX INFO: renamed from: a */
    public final void m24297a(Uri uri) {
        int i10;
        if (uri == null) {
            m24298b();
            return;
        }
        if (uri.equals(this.f58765c)) {
            return;
        }
        m24298b();
        this.f58765c = uri;
        C18121b c18121b = this.f58764b;
        int i11 = c18121b.f58283b;
        Context context = this.f58763a;
        if (i11 == 0 || (i10 = c18121b.f58284c) == 0) {
            this.f58766d = new AsyncTaskC18283d(context, 0, 0, this);
        } else {
            this.f58766d = new AsyncTaskC18283d(context, i11, i10, this);
        }
        AsyncTaskC18283d asyncTaskC18283d = this.f58766d;
        C20856m.m27427h(asyncTaskC18283d);
        Uri uri2 = this.f58765c;
        C20856m.m27427h(uri2);
        asyncTaskC18283d.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    /* JADX INFO: renamed from: b */
    public final void m24298b() {
        AsyncTaskC18283d asyncTaskC18283d = this.f58766d;
        if (asyncTaskC18283d != null) {
            asyncTaskC18283d.cancel(true);
            this.f58766d = null;
        }
        this.f58765c = null;
    }

    public C18281b(Context context, C18121b c18121b) {
        this.f58763a = context;
        this.f58764b = c18121b;
        m24298b();
    }
}

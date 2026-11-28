package p104ee;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import p082de.C4923b;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f57246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4923b f57247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f57248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f57249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f57250e;

    public b(Context context) {
        this(context, new C4923b(-1, 0, 0));
    }

    public final void a(Uri uri) {
        int i10;
        if (uri == null) {
            b();
            return;
        }
        if (uri.equals(this.f57248c)) {
            return;
        }
        b();
        this.f57248c = uri;
        C4923b c4923b = this.f57247b;
        int i11 = c4923b.f56777b;
        Context context = this.f57246a;
        if (i11 == 0 || (i10 = c4923b.f56778c) == 0) {
            this.f57249d = new d(context, 0, 0, this);
        } else {
            this.f57249d = new d(context, i11, i10, this);
        }
        d dVar = this.f57249d;
        C5538m.h(dVar);
        Uri uri2 = this.f57248c;
        C5538m.h(uri2);
        dVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void b() {
        d dVar = this.f57249d;
        if (dVar != null) {
            dVar.cancel(true);
            this.f57249d = null;
        }
        this.f57248c = null;
    }

    public b(Context context, C4923b c4923b) {
        this.f57246a = context;
        this.f57247b = c4923b;
        b();
    }
}

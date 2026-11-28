package p104ee;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.G;
import com.google.android.gms.internal.cast.L;
import p060ce.C3206f;
import p146ge.C4993b;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends AsyncTask {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4993b f57252c = new C4993b("FetchBitmapTask", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f57253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f57254b;

    public d(Context context, int i10, int i11, b bVar) {
        g gVarJ0;
        this.f57254b = bVar;
        Context applicationContext = context.getApplicationContext();
        c cVar = new c(this);
        C4993b c4993b = G.f52907a;
        try {
            L lA = G.a(applicationContext.getApplicationContext());
            gVarJ0 = lA.d() >= 233700000 ? lA.J0(new b(applicationContext.getApplicationContext()), new b(this), cVar, i10, i11) : lA.R2(new b(this), cVar, i10, i11);
        } catch (RemoteException | C3206f unused) {
            G.f52907a.b("Unable to call %s on %s.", "newFetchBitmapTaskImpl", L.class.getSimpleName());
            gVarJ0 = null;
        }
        this.f57253a = gVarJ0;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        Uri uri;
        g gVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length != 1 || (uri = uriArr[0]) == null || (gVar = this.f57253a) == null) {
            return null;
        }
        try {
            return gVar.W(uri);
        } catch (RemoteException unused) {
            f57252c.b("Unable to call %s on %s.", "doFetch", g.class.getSimpleName());
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        b bVar = this.f57254b;
        if (bVar != null) {
            a aVar = bVar.f57250e;
            if (aVar != null) {
                aVar.b(bitmap);
            }
            bVar.f57249d = null;
        }
    }
}

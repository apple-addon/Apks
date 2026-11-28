package ee;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16539G;
import com.google.android.gms.internal.cast.InterfaceC16579L;
import ge.C18732b;
import p582ce.C10313f;
import ve.BinderC23744b;

/* JADX INFO: renamed from: ee.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AsyncTaskC18283d extends AsyncTask {

    /* JADX INFO: renamed from: c */
    public static final C18732b f58769c = new C18732b("FetchBitmapTask", null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC18286g f58770a;

    /* JADX INFO: renamed from: b */
    public final C18281b f58771b;

    public AsyncTaskC18283d(Context context, int i10, int i11, C18281b c18281b) {
        InterfaceC18286g interfaceC18286gMo20399J0;
        this.f58771b = c18281b;
        Context applicationContext = context.getApplicationContext();
        BinderC18282c binderC18282c = new BinderC18282c(this);
        C18732b c18732b = C16539G.f54343a;
        try {
            InterfaceC16579L interfaceC16579LM20387a = C16539G.m20387a(applicationContext.getApplicationContext());
            interfaceC18286gMo20399J0 = interfaceC16579LM20387a.mo20404d() >= 233700000 ? interfaceC16579LM20387a.mo20399J0(new BinderC23744b(applicationContext.getApplicationContext()), new BinderC23744b(this), binderC18282c, i10, i11) : interfaceC16579LM20387a.mo20401R2(new BinderC23744b(this), binderC18282c, i10, i11);
        } catch (RemoteException | C10313f unused) {
            C16539G.f54343a.m24857b("Unable to call %s on %s.", "newFetchBitmapTaskImpl", InterfaceC16579L.class.getSimpleName());
            interfaceC18286gMo20399J0 = null;
        }
        this.f58770a = interfaceC18286gMo20399J0;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        Uri uri;
        InterfaceC18286g interfaceC18286g;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length != 1 || (uri = uriArr[0]) == null || (interfaceC18286g = this.f58770a) == null) {
            return null;
        }
        try {
            return interfaceC18286g.mo24300W(uri);
        } catch (RemoteException unused) {
            f58769c.m24857b("Unable to call %s on %s.", "doFetch", InterfaceC18286g.class.getSimpleName());
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C18281b c18281b = this.f58771b;
        if (c18281b != null) {
            InterfaceC18280a interfaceC18280a = c18281b.f58767e;
            if (interfaceC18280a != null) {
                interfaceC18280a.mo1741b(bitmap);
            }
            c18281b.f58766d = null;
        }
    }
}

package p052c6;

import Z5.f;
import Z5.r;
import Z5.t;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import kotlin.coroutines.Continuation;
import p042bi.v;
import p178i6.k;
import p276n6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f36564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36565b;

    /* JADX INFO: renamed from: c6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0446a implements h.a<Uri> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            Uri uri = (Uri) obj;
            if (g.d(uri)) {
                return new a(uri, kVar);
            }
            return null;
        }
    }

    public a(Uri uri, k kVar) {
        this.f36564a = uri;
        this.f36565b = kVar;
    }

    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) {
        String strJ0 = v.j0(v.V(this.f36564a.getPathSegments(), 1), "/", null, null, null, 62);
        k kVar = this.f36565b;
        return new m(new t(wk.v.b(wk.v.f(kVar.f59636a.getAssets().open(strJ0))), new r(kVar.f59636a), new Z5.a()), g.b(MimeTypeMap.getSingleton(), strJ0), f.DISK);
    }
}

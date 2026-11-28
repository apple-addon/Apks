package Pc;

import Ic.i;
import Oc.r;
import Oc.s;
import Oc.v;
import Rc.D;
import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements r<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15376a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15377a;

        public a(Context context) {
            this.f15377a = context;
        }

        @Override // Oc.s
        public final r<Uri, InputStream> c(v vVar) {
            return new d(this.f15377a);
        }
    }

    public d(Context context) {
        this.f15376a = context.getApplicationContext();
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        Uri uri2 = uri;
        return D1.v.g(uri2) && uri2.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }

    @Override // Oc.r
    public final r.a<InputStream> b(Uri uri, int i10, int i11, i iVar) {
        Long l;
        Uri uri2 = uri;
        if (i10 == Integer.MIN_VALUE || i11 == Integer.MIN_VALUE || i10 > 512 || i11 > 384 || (l = (Long) iVar.c(D.f17089d)) == null || l.longValue() != -1) {
            return null;
        }
        p081dd.d dVar = new p081dd.d(uri2);
        Context context = this.f15376a;
        return new r.a<>(dVar, Jc.b.c(context, uri2, new Jc.b.C0079b(context.getContentResolver())));
    }
}

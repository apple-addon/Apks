package Pc;

import Ic.i;
import Oc.r;
import Oc.s;
import Oc.v;
import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements r<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15374a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15375a;

        public a(Context context) {
            this.f15375a = context;
        }

        @Override // Oc.s
        public final r<Uri, InputStream> c(v vVar) {
            return new c(this.f15375a);
        }
    }

    public c(Context context) {
        this.f15374a = context.getApplicationContext();
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        Uri uri2 = uri;
        return D1.v.g(uri2) && !uri2.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }

    @Override // Oc.r
    public final r.a<InputStream> b(Uri uri, int i10, int i11, i iVar) {
        Uri uri2 = uri;
        if (i10 == Integer.MIN_VALUE || i11 == Integer.MIN_VALUE || i10 > 512 || i11 > 384) {
            return null;
        }
        p081dd.d dVar = new p081dd.d(uri2);
        Context context = this.f15374a;
        return new r.a<>(dVar, Jc.b.c(context, uri2, new Jc.b.a(context.getContentResolver())));
    }
}

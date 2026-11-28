package p327Pc;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.InputStream;
import p067D1.C0767v;
import p183Ic.C2364i;
import p204Jc.C2860b;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;
import p369Rc.C5084D;
import p604dd.C18096d;

/* JADX INFO: renamed from: Pc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4608d implements InterfaceC4461r<Uri, InputStream> {

    /* JADX INFO: renamed from: a */
    public final Context f15566a;

    /* JADX INFO: renamed from: Pc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<Uri, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f15567a;

        public a(Context context) {
            this.f15567a = context;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, InputStream> mo6762c(C4465v c4465v) {
            return new C4608d(this.f15567a);
        }
    }

    public C4608d(Context context) {
        this.f15566a = context.getApplicationContext();
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        Uri uri2 = uri;
        return C0767v.m1396g(uri2) && uri2.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<InputStream> mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        Long l;
        Uri uri2 = uri;
        if (i10 == Integer.MIN_VALUE || i11 == Integer.MIN_VALUE || i10 > 512 || i11 > 384 || (l = (Long) c2364i.m3733c(C5084D.f17307d)) == null || l.longValue() != -1) {
            return null;
        }
        C18096d c18096d = new C18096d(uri2);
        Context context = this.f15566a;
        return new InterfaceC4461r.a<>(c18096d, C2860b.m4708c(context, uri2, new C2860b.b(context.getContentResolver())));
    }
}

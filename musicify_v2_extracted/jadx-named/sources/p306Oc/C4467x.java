package p306Oc;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import p183Ic.C2364i;

/* JADX INFO: renamed from: Oc.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4467x<DataT> implements InterfaceC4461r<Uri, DataT> {

    /* JADX INFO: renamed from: a */
    public final Context f15192a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r<Integer, DataT> f15193b;

    /* JADX INFO: renamed from: Oc.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4462s<Uri, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final Context f15194a;

        public a(Context context) {
            this.f15194a = context;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, AssetFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4467x(this.f15194a, c4465v.m6792b(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: Oc.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4462s<Uri, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f15195a;

        public b(Context context) {
            this.f15195a = context;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, InputStream> mo6762c(C4465v c4465v) {
            return new C4467x(this.f15195a, c4465v.m6792b(Integer.class, InputStream.class));
        }
    }

    public C4467x(Context context, InterfaceC4461r<Integer, DataT> interfaceC4461r) {
        this.f15192a = context.getApplicationContext();
        this.f15193b = interfaceC4461r;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        Uri uri2 = uri;
        return "android.resource".equals(uri2.getScheme()) && this.f15192a.getPackageName().equals(uri2.getAuthority());
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        Uri uri2 = uri;
        List<String> pathSegments = uri2.getPathSegments();
        int size = pathSegments.size();
        InterfaceC4461r<Integer, DataT> interfaceC4461r = this.f15193b;
        if (size == 1) {
            try {
                int i12 = Integer.parseInt(uri2.getPathSegments().get(0));
                if (i12 != 0) {
                    return interfaceC4461r.mo6760b(Integer.valueOf(i12), i10, i11, c2364i);
                }
                if (Log.isLoggable("ResourceUriLoader", 5)) {
                    uri2.toString();
                    return null;
                }
            } catch (NumberFormatException unused) {
                if (Log.isLoggable("ResourceUriLoader", 5)) {
                    Objects.toString(uri2);
                }
            }
        } else if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri2.getPathSegments();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            Context context = this.f15192a;
            int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
            if (identifier != 0) {
                return interfaceC4461r.mo6760b(Integer.valueOf(identifier), i10, i11, c2364i);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                uri2.toString();
                return null;
            }
        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
            uri2.toString();
        }
        return null;
    }
}

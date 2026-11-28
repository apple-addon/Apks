package Oc;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x<DataT> implements r<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r<Integer, DataT> f15004b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<Uri, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15005a;

        public a(Context context) {
            this.f15005a = context;
        }

        @Override // Oc.s
        public final r<Uri, AssetFileDescriptor> c(v vVar) {
            return new x(this.f15005a, vVar.b(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements s<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15006a;

        public b(Context context) {
            this.f15006a = context;
        }

        @Override // Oc.s
        public final r<Uri, InputStream> c(v vVar) {
            return new x(this.f15006a, vVar.b(Integer.class, InputStream.class));
        }
    }

    public x(Context context, r<Integer, DataT> rVar) {
        this.f15003a = context.getApplicationContext();
        this.f15004b = rVar;
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        Uri uri2 = uri;
        return "android.resource".equals(uri2.getScheme()) && this.f15003a.getPackageName().equals(uri2.getAuthority());
    }

    @Override // Oc.r
    public final r.a b(Uri uri, int i10, int i11, Ic.i iVar) {
        Uri uri2 = uri;
        List<String> pathSegments = uri2.getPathSegments();
        int size = pathSegments.size();
        r<Integer, DataT> rVar = this.f15004b;
        if (size == 1) {
            try {
                int i12 = Integer.parseInt(uri2.getPathSegments().get(0));
                if (i12 != 0) {
                    return rVar.b(Integer.valueOf(i12), i10, i11, iVar);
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
            Context context = this.f15003a;
            int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
            if (identifier != 0) {
                return rVar.b(Integer.valueOf(identifier), i10, i11, iVar);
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

package Tc;

import Ic.h;
import Ic.i;
import Ic.k;
import J3.C;
import Kc.v;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements k<Uri, Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h<Resources.Theme> f21452b = new h<>("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, h.f7589e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21453a;

    public e(Context context) {
        this.f21453a = context.getApplicationContext();
    }

    @Override // Ic.k
    public final boolean a(Uri uri, i iVar) throws IOException {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ v<Drawable> b(Uri uri, int i10, int i11, i iVar) throws IOException {
        return c(uri, iVar);
    }

    public final v c(Uri uri, i iVar) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
        Context context = this.f21453a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e10) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException(C.e(uri, "Failed to obtain context or unrecognized Uri format for: "), e10);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException(C.e(uri, "Failed to find resource id for: "));
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException(C.e(uri, "Unrecognized Uri format: "));
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e11) {
                throw new IllegalArgumentException(C.e(uri, "Unrecognized Uri format: "), e11);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) iVar.c(f21452b) : null;
        Drawable drawableA = theme == null ? b.a(context, contextCreatePackageContext, identifier, null) : b.a(context, context, identifier, theme);
        if (drawableA != null) {
            return new d(drawableA);
        }
        return null;
    }
}

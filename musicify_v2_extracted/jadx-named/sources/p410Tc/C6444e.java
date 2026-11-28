package p410Tc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p195J3.C2448C;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Tc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6444e implements InterfaceC2366k<Uri, Drawable> {

    /* JADX INFO: renamed from: b */
    public static final C2363h<Resources.Theme> f21718b = new C2363h<>("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, C2363h.f7669e);

    /* JADX INFO: renamed from: a */
    public final Context f21719a;

    public C6444e(Context context) {
        this.f21719a = context.getApplicationContext();
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(Uri uri, C2364i c2364i) throws IOException {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC3281v<Drawable> mo3735b(Uri uri, int i10, int i11, C2364i c2364i) throws IOException {
        return m8688c(uri, c2364i);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC3281v m8688c(Uri uri, C2364i c2364i) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
        Context context = this.f21719a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e10) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException(C2448C.m3856e(uri, "Failed to obtain context or unrecognized Uri format for: "), e10);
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
                throw new IllegalArgumentException(C2448C.m3856e(uri, "Failed to find resource id for: "));
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException(C2448C.m3856e(uri, "Unrecognized Uri format: "));
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e11) {
                throw new IllegalArgumentException(C2448C.m3856e(uri, "Unrecognized Uri format: "), e11);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) c2364i.m3733c(f21718b) : null;
        Drawable drawableM8686a = theme == null ? C6441b.m8686a(context, contextCreatePackageContext, identifier, null) : C6441b.m8686a(context, context, identifier, theme);
        if (drawableM8686a != null) {
            return new C6443d(drawableM8686a);
        }
        return null;
    }
}

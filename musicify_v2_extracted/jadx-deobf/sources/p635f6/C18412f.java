package p635f6;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p195J3.C2448C;
import p688i6.C19106k;

/* JADX INFO: renamed from: f6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18412f implements InterfaceC18410d<Uri, Uri> {
    @Override // p635f6.InterfaceC18410d
    /* JADX INFO: renamed from: a */
    public final Uri mo24569a(Uri uri, C19106k c19106k) throws PackageManager.NameNotFoundException {
        String authority;
        Uri uri2 = uri;
        if (!C19981l.m26521c(uri2.getScheme(), "android.resource") || (authority = uri2.getAuthority()) == null || C1708A.m2860Q(authority) || uri2.getPathSegments().size() != 2) {
            return null;
        }
        String authority2 = uri2.getAuthority();
        if (authority2 == null) {
            authority2 = "";
        }
        Resources resourcesForApplication = c19106k.f61203a.getPackageManager().getResourcesForApplication(authority2);
        List<String> pathSegments = uri2.getPathSegments();
        int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
        if (identifier == 0) {
            throw new IllegalStateException(C2448C.m3856e(uri2, "Invalid android.resource URI: ").toString());
        }
        return Uri.parse("android.resource://" + authority2 + '/' + identifier);
    }
}

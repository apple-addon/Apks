package Rc;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Ic.k<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tc.e f17165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.b f17166b;

    public y(Tc.e eVar, Lc.b bVar) {
        this.f17165a = eVar;
        this.f17166b = bVar;
    }

    @Override // Ic.k
    public final boolean a(Uri uri, Ic.i iVar) throws IOException {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(Uri uri, int i10, int i11, Ic.i iVar) throws IOException {
        Kc.v vVarC = this.f17165a.c(uri, iVar);
        if (vVarC == null) {
            return null;
        }
        return o.a(this.f17166b, (Drawable) ((Tc.c) vVarC).get(), i10, i11);
    }
}

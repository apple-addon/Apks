package Wc;

import Ic.i;
import Kc.v;
import Rc.C1885e;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.apple.android.music.library3.librarypin.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f24990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f24991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f24992c;

    public b(Lc.b bVar, a aVar, j jVar) {
        this.f24990a = bVar;
        this.f24991b = aVar;
        this.f24992c = jVar;
    }

    @Override // Wc.c
    public final v<byte[]> b(v<Drawable> vVar, i iVar) {
        Drawable drawable = vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f24991b.b(C1885e.d(this.f24990a, ((BitmapDrawable) drawable).getBitmap()), iVar);
        }
        if (drawable instanceof Vc.c) {
            return this.f24992c.b(vVar, iVar);
        }
        return null;
    }
}

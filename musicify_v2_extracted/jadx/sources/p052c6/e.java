package p052c6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import kotlin.coroutines.Continuation;
import p178i6.k;
import p276n6.g;
import p276n6.i;
import p451w5.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f36572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36573b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<Drawable> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            return new e((Drawable) obj, kVar);
        }
    }

    public e(Drawable drawable, k kVar) {
        this.f36572a = drawable;
        this.f36573b = kVar;
    }

    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) {
        Drawable bitmapDrawable = this.f36572a;
        Bitmap.Config[] configArr = g.f65741a;
        boolean z10 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof f);
        if (z10) {
            k kVar = this.f36573b;
            bitmapDrawable = new BitmapDrawable(kVar.f59636a.getResources(), i.a(bitmapDrawable, kVar.f59637b, kVar.f59639d, kVar.f59640e, kVar.f59641f));
        }
        return new f(bitmapDrawable, z10, Z5.f.MEMORY);
    }
}

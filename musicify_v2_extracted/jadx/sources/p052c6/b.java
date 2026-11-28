package p052c6;

import Z5.f;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.coroutines.Continuation;
import p178i6.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f36566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36567b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<Bitmap> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            return new b((Bitmap) obj, kVar);
        }
    }

    public b(Bitmap bitmap, k kVar) {
        this.f36566a = bitmap;
        this.f36567b = kVar;
    }

    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) {
        return new f(new BitmapDrawable(this.f36567b.f59636a.getResources(), this.f36566a), false, f.MEMORY);
    }
}

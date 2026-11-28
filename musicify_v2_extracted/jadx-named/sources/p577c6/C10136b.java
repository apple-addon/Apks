package p577c6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.coroutines.Continuation;
import p523Z5.EnumC8219f;
import p688i6.C19106k;

/* JADX INFO: renamed from: c6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10136b implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final Bitmap f37134a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37135b;

    /* JADX INFO: renamed from: c6.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<Bitmap> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            return new C10136b((Bitmap) obj, c19106k);
        }
    }

    public C10136b(Bitmap bitmap, C19106k c19106k) {
        this.f37134a = bitmap;
        this.f37135b = c19106k;
    }

    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) {
        return new C10140f(new BitmapDrawable(this.f37135b.f61203a.getResources(), this.f37134a), false, EnumC8219f.MEMORY);
    }
}

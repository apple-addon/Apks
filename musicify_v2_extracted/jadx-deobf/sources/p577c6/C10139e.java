package p577c6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import kotlin.coroutines.Continuation;
import p523Z5.EnumC8219f;
import p688i6.C19106k;
import p775n6.C20758g;
import p775n6.C20760i;
import p925w5.C24317f;

/* JADX INFO: renamed from: c6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10139e implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final Drawable f37140a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37141b;

    /* JADX INFO: renamed from: c6.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<Drawable> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            return new C10139e((Drawable) obj, c19106k);
        }
    }

    public C10139e(Drawable drawable, C19106k c19106k) {
        this.f37140a = drawable;
        this.f37141b = c19106k;
    }

    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) {
        Drawable bitmapDrawable = this.f37140a;
        Bitmap.Config[] configArr = C20758g.f67397a;
        boolean z10 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof C24317f);
        if (z10) {
            C19106k c19106k = this.f37141b;
            bitmapDrawable = new BitmapDrawable(c19106k.f61203a.getResources(), C20760i.m27354a(bitmapDrawable, c19106k.f61204b, c19106k.f61206d, c19106k.f61207e, c19106k.f61208f));
        }
        return new C10140f(bitmapDrawable, z10, EnumC8219f.MEMORY);
    }
}

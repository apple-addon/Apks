package mc;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p729k6.InterfaceC19681a;

/* JADX INFO: renamed from: mc.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20623U implements InterfaceC19681a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F f66989a;

    public C20623U(C19964F c19964f) {
        this.f66989a = c19964f;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.graphics.Bitmap] */
    @Override // p729k6.InterfaceC19681a
    /* JADX INFO: renamed from: a */
    public final void mo10386a(Drawable drawable) {
        C19981l.m26523e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        this.f66989a.f64587a = ((BitmapDrawable) drawable).getBitmap();
    }

    @Override // p729k6.InterfaceC19681a
    /* JADX INFO: renamed from: b */
    public final void mo10387b(Drawable drawable) {
    }
}

package com.apple.android.music.player.fragment;

import android.graphics.Bitmap;
import com.apple.android.music.player.g1;
import java.util.Objects;
import kotlin.Unit;
import p338q8.Xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I0 implements p015ad.g<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f46457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Xf f46458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f46459c;

    public I0(kotlin.jvm.internal.B b10, Xf xf2, p308oi.a<Unit> aVar) {
        this.f46457a = b10;
        this.f46458b = xf2;
        this.f46459c = aVar;
    }

    @Override // p015ad.g
    public final void c(Object obj, Object model, Ic.a dataSource, boolean z10) {
        Bitmap bitmap = (Bitmap) obj;
        kotlin.jvm.internal.l.g(model, "model");
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        String str = PlayerSongViewFragment.f46687t0;
        bitmap.getWidth();
        bitmap.getHeight();
        model.toString();
        if (z10) {
            Xf xf2 = this.f46458b;
            g1.a(xf2 != null ? xf2.f71592b0 : null, xf2 != null ? xf2.f71588X : null, xf2 != null ? xf2.f71589Y : null, bitmap);
            this.f46459c.invoke();
        }
        this.f46457a.f62965a = !(model instanceof V8.e);
    }

    @Override // p015ad.g
    public final void j(Kc.q qVar, Object obj, p037bd.i target) {
        kotlin.jvm.internal.l.g(target, "target");
        String str = PlayerSongViewFragment.f46687t0;
        Objects.toString(obj);
        this.f46457a.f62965a = true;
    }
}

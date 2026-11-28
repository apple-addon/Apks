package com.apple.android.music.glidecomponents;

import I.k1;
import V8.d;
import V8.e;
import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.h;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import jk.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ImageGlideModule extends Yc.a {
    @Override // Yc.c
    public final void a(Context context, c cVar, h hVar) {
        y.a aVar = new y.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.b(15L, timeUnit);
        aVar.a(15L, timeUnit);
        aVar.f61524b = new k1(15, TimeUnit.MINUTES);
        hVar.j(new com.bumptech.glide.integration.okhttp3.b.a(new y(aVar)));
        hVar.c(d.class, InputStream.class, new a.C0515a());
        hVar.c(e.class, InputStream.class, new b.a());
    }

    @Override // Yc.a
    public final void b(Context context, com.bumptech.glide.d dVar) {
        dVar.f52357g = Nc.a.a();
    }
}

package com.apple.android.music.glidecomponents;

import android.content.Context;
import com.bumptech.glide.C16268d;
import com.bumptech.glide.C16272h;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.integration.okhttp3.C16275b;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import p170I.C2124k1;
import p285Nc.ExecutorServiceC3970a;
import p446V8.C7054d;
import p446V8.C7055e;
import p509Yc.AbstractC7977a;
import p721jk.C19604y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ImageGlideModule extends AbstractC7977a {
    @Override // p509Yc.AbstractC7979c
    /* JADX INFO: renamed from: a */
    public final void mo10425a(Context context, ComponentCallbacks2C16267c componentCallbacks2C16267c, C16272h c16272h) {
        C19604y.a aVar = new C19604y.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.m26067b(15L, timeUnit);
        aVar.m26066a(15L, timeUnit);
        aVar.f63120b = new C2124k1(15, TimeUnit.MINUTES);
        c16272h.m20106j(new C16275b.a(new C19604y(aVar)));
        c16272h.m20099c(C7054d.class, InputStream.class, new C12388a.a());
        c16272h.m20099c(C7055e.class, InputStream.class, new C12389b.a());
    }

    @Override // p509Yc.AbstractC7977a
    /* JADX INFO: renamed from: b */
    public final void mo10422b(Context context, C16268d c16268d) {
        c16268d.f53771g = ExecutorServiceC3970a.m6059a();
    }
}

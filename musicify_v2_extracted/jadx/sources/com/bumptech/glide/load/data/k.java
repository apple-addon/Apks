package com.bumptech.glide.load.data;

import Rc.x;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f52446a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e.a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.g f52447a;

        public a(Lc.g gVar) {
            this.f52447a = gVar;
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f52447a);
        }
    }

    public k(InputStream inputStream, Lc.g gVar) {
        x xVar = new x(inputStream, gVar);
        this.f52446a = xVar;
        xVar.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.e
    public final InputStream a() throws IOException {
        x xVar = this.f52446a;
        xVar.reset();
        return xVar;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        this.f52446a.b();
    }
}

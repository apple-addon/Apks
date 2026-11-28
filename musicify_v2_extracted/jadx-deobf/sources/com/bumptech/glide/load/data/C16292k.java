package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.InputStream;
import p245Lc.C3498g;
import p369Rc.C5109x;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16292k implements InterfaceC16286e<InputStream> {

    /* JADX INFO: renamed from: a */
    public final C5109x f53862a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC16286e.a<InputStream> {

        /* JADX INFO: renamed from: a */
        public final C3498g f53863a;

        public a(C3498g c3498g) {
            this.f53863a = c3498g;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: a */
        public final Class<InputStream> mo8460a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC16286e<InputStream> mo8461b(InputStream inputStream) {
            return new C16292k(inputStream, this.f53863a);
        }
    }

    public C16292k(InputStream inputStream, C3498g c3498g) {
        C5109x c5109x = new C5109x(inputStream, c3498g);
        this.f53862a = c5109x;
        c5109x.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16286e
    /* JADX INFO: renamed from: a */
    public final InputStream mo8458a() throws IOException {
        C5109x c5109x = this.f53862a;
        c5109x.reset();
        return c5109x;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16286e
    /* JADX INFO: renamed from: b */
    public final void mo8459b() {
        this.f53862a.m7407b();
    }
}

package com.bumptech.glide.load.data;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f52434b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f52435a = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements e.a<Object> {
        @Override // com.bumptech.glide.load.data.e.a
        public final Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final e<Object> b(Object obj) {
            return new b(obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f52436a;

        public b(Object obj) {
            this.f52436a = obj;
        }

        @Override // com.bumptech.glide.load.data.e
        public final Object a() {
            return this.f52436a;
        }

        @Override // com.bumptech.glide.load.data.e
        public final void b() {
        }
    }
}

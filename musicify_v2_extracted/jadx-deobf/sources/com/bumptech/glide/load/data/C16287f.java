package com.bumptech.glide.load.data;

import java.util.HashMap;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16287f {

    /* JADX INFO: renamed from: b */
    public static final a f53850b = new a();

    /* JADX INFO: renamed from: a */
    public final HashMap f53851a = new HashMap();

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC16286e.a<Object> {
        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: a */
        public final Class<Object> mo8460a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC16286e<Object> mo8461b(Object obj) {
            return new b(obj);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC16286e<Object> {

        /* JADX INFO: renamed from: a */
        public final Object f53852a;

        public b(Object obj) {
            this.f53852a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e
        /* JADX INFO: renamed from: a */
        public final Object mo8458a() {
            return this.f53852a;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e
        /* JADX INFO: renamed from: b */
        public final void mo8459b() {
        }
    }
}

package com.bumptech.glide.load.data;

import com.bumptech.glide.EnumC16271g;
import p183Ic.EnumC2356a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC16285d<T> {

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        /* JADX INFO: renamed from: c */
        void mo5120c(Exception exc);

        /* JADX INFO: renamed from: f */
        void mo5121f(T t9);
    }

    /* JADX INFO: renamed from: a */
    Class<T> mo3227a();

    /* JADX INFO: renamed from: b */
    void mo3228b();

    void cancel();

    /* JADX INFO: renamed from: d */
    EnumC2356a mo3229d();

    /* JADX INFO: renamed from: e */
    void mo3230e(EnumC16271g enumC16271g, a<? super T> aVar);
}

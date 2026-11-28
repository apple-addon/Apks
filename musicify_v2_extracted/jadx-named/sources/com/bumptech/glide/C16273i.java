package com.bumptech.glide;

import android.os.Trace;
import java.util.List;
import p509Yc.AbstractC7977a;
import p622ed.InterfaceC18274g;
import p892u5.C23421a;

/* JADX INFO: renamed from: com.bumptech.glide.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16273i implements InterfaceC18274g<C16272h> {

    /* JADX INFO: renamed from: a */
    public boolean f53804a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C16267c f53805b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f53806c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC7977a f53807d;

    public C16273i(ComponentCallbacks2C16267c componentCallbacks2C16267c, List list, AbstractC7977a abstractC7977a) {
        this.f53805b = componentCallbacks2C16267c;
        this.f53806c = list;
        this.f53807d = abstractC7977a;
    }

    @Override // p622ed.InterfaceC18274g
    public final C16272h get() {
        if (this.f53804a) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        C23421a.m29714b("Glide registry");
        this.f53804a = true;
        try {
            return C16276j.m20107a(this.f53805b, this.f53806c, this.f53807d);
        } finally {
            this.f53804a = false;
            Trace.endSection();
        }
    }
}

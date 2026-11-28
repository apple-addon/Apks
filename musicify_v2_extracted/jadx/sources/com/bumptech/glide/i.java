package com.bumptech.glide;

import android.os.Trace;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p103ed.g<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f52389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f52390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f52391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Yc.a f52392d;

    public i(c cVar, List list, Yc.a aVar) {
        this.f52390b = cVar;
        this.f52391c = list;
        this.f52392d = aVar;
    }

    @Override // p103ed.g
    public final h get() {
        if (this.f52389a) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        p415u5.a.b("Glide registry");
        this.f52389a = true;
        try {
            return j.a(this.f52390b, this.f52391c, this.f52392d);
        } finally {
            this.f52389a = false;
            Trace.endSection();
        }
    }
}

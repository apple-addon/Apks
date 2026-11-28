package com.bumptech.glide;

import E1.C1059s;
import F.C1093a;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f52366k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.g f52367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p103ed.f f52368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1059s f52369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.a f52370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<p015ad.g<Object>> f52371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1093a f52372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Kc.m f52373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f52374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f52375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p015ad.h f52376j;

    public e(Context context, Lc.g gVar, i iVar, C1059s c1059s, d.a aVar, C1093a c1093a, List list, Kc.m mVar, f fVar, int i10) {
        super(context.getApplicationContext());
        this.f52367a = gVar;
        this.f52369c = c1059s;
        this.f52370d = aVar;
        this.f52371e = list;
        this.f52372f = c1093a;
        this.f52373g = mVar;
        this.f52374h = fVar;
        this.f52375i = i10;
        this.f52368b = new p103ed.f(iVar);
    }

    public final h a() {
        return (h) this.f52368b.get();
    }
}

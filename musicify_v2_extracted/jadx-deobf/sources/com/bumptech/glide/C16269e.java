package com.bumptech.glide;

import ad.C8488h;
import ad.InterfaceC8487g;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import p089E1.C0984s;
import p108F.C1199a;
import p225Kc.C3272m;
import p245Lc.C3498g;
import p622ed.C18273f;

/* JADX INFO: renamed from: com.bumptech.glide.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16269e extends ContextWrapper {

    /* JADX INFO: renamed from: k */
    public static final C16266b f53781k = new C16266b();

    /* JADX INFO: renamed from: a */
    public final C3498g f53782a;

    /* JADX INFO: renamed from: b */
    public final C18273f f53783b;

    /* JADX INFO: renamed from: c */
    public final C0984s f53784c;

    /* JADX INFO: renamed from: d */
    public final C16268d.a f53785d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC8487g<Object>> f53786e;

    /* JADX INFO: renamed from: f */
    public final C1199a f53787f;

    /* JADX INFO: renamed from: g */
    public final C3272m f53788g;

    /* JADX INFO: renamed from: h */
    public final C16270f f53789h;

    /* JADX INFO: renamed from: i */
    public final int f53790i;

    /* JADX INFO: renamed from: j */
    public C8488h f53791j;

    public C16269e(Context context, C3498g c3498g, C16273i c16273i, C0984s c0984s, C16268d.a aVar, C1199a c1199a, List list, C3272m c3272m, C16270f c16270f, int i10) {
        super(context.getApplicationContext());
        this.f53782a = c3498g;
        this.f53784c = c0984s;
        this.f53785d = aVar;
        this.f53786e = list;
        this.f53787f = c1199a;
        this.f53788g = c3272m;
        this.f53789h = c16270f;
        this.f53790i = i10;
        this.f53783b = new C18273f(c16273i);
    }

    /* JADX INFO: renamed from: a */
    public final C16272h m20096a() {
        return (C16272h) this.f53783b.get();
    }
}

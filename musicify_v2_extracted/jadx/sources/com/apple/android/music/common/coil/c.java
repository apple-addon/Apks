package com.apple.android.music.common.coil;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageDownloader", f = "ImageDownloader.kt", l = {43}, m = "downloadImage")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f41366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f41367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f41368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f41369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f41370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f41371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41372g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f41371f = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f41370e = obj;
        this.f41372g |= Integer.MIN_VALUE;
        return this.f41371f.a(null, null, 0, 0, null, null, this);
    }
}

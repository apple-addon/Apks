package com.apple.android.music.library3;

import Nj.C1699g;

/* JADX INFO: renamed from: com.apple.android.music.library3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3723z extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f44819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44820b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3723z(LibraryComposeContentFragment libraryComposeContentFragment, androidx.lifecycle.C c10) {
        Nj.D.a aVar = Nj.D.a.f13561a;
        this.f44819a = c10;
        this.f44820b = libraryComposeContentFragment;
        super(aVar);
    }

    @Override // Nj.D
    public final void handleException(p108ei.e eVar, Throwable th2) {
        C1699g.c(E.a.g(this.f44819a), null, null, new C3719x(this.f44820b, th2, null), 3);
    }
}

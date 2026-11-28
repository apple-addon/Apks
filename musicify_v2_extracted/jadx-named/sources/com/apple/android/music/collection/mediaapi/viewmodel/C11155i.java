package com.apple.android.music.collection.mediaapi.viewmodel;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11155i {

    /* JADX INFO: renamed from: a */
    public final EnumC11154h f40798a;

    /* JADX INFO: renamed from: b */
    public boolean f40799b;

    public C11155i(EnumC11154h error) {
        C19981l.m26525g(error, "error");
        this.f40798a = error;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC11154h m15597a() {
        if (this.f40799b) {
            return null;
        }
        this.f40799b = true;
        return this.f40798a;
    }
}

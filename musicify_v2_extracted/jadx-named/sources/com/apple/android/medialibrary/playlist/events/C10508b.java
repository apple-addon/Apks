package com.apple.android.medialibrary.playlist.events;

import kotlin.jvm.internal.C19981l;
import p219K6.EnumC3240a;

/* JADX INFO: renamed from: com.apple.android.medialibrary.playlist.events.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10508b extends C10512f {

    /* JADX INFO: renamed from: b */
    public final String f38405b;

    /* JADX INFO: renamed from: c */
    public final EnumC3240a f38406c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10508b(EnumC3240a errorType, String str) {
        super(C10512f.a.ERROR);
        C19981l.m26525g(errorType, "errorType");
        this.f38405b = str;
        this.f38406c = errorType;
    }
}

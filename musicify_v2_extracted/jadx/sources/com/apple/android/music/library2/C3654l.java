package com.apple.android.music.library2;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.library2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3654l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3655m f44264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f44266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f44267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f44268e;

    public /* synthetic */ C3654l(C3655m c3655m, MediaEntity mediaEntity, View view, int i10, Bundle bundle) {
        this.f44264a = c3655m;
        this.f44265b = mediaEntity;
        this.f44266c = view;
        this.f44267d = i10;
        this.f44268e = bundle;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        return C3655m.F0(this.f44264a, this.f44265b, this.f44266c, this.f44267d, this.f44268e, zBooleanValue);
    }
}

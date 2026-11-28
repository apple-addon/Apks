package com.apple.android.music.events;

import W7.d;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SnackBarEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d.c f43089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference<View.OnClickListener> f43091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference<Snackbar.a> f43092g;

    public SnackBarEvent(int i10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().getResources().getResourceEntryName(i10);
        this.f43086a = i10;
    }

    public SnackBarEvent(String str) {
        this.f43087b = str;
    }

    public SnackBarEvent(int i10, int i11, View.OnClickListener onClickListener) {
        this(i10);
        this.f43088c = i11;
        if (onClickListener != null) {
            this.f43091f = new WeakReference<>(onClickListener);
        }
    }

    public SnackBarEvent(d.c cVar, int i10) {
        this.f43089d = cVar;
        this.f43090e = i10;
    }

    public SnackBarEvent(d.c cVar, String str) {
        this.f43089d = cVar;
        this.f43087b = cVar.g(0, str);
    }

    public SnackBarEvent(d.c cVar, String str, int i10) {
        this.f43089d = cVar;
        this.f43087b = cVar.g(i10, str);
    }

    public SnackBarEvent(d.c cVar) {
        this.f43089d = cVar;
        this.f43087b = cVar.g(0, null);
    }
}

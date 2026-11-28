package com.apple.android.music.events;

import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;
import p465W7.C7422d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SnackBarEvent {

    /* JADX INFO: renamed from: a */
    public final int f44298a;

    /* JADX INFO: renamed from: b */
    public final String f44299b;

    /* JADX INFO: renamed from: c */
    public final int f44300c;

    /* JADX INFO: renamed from: d */
    public final C7422d.c f44301d;

    /* JADX INFO: renamed from: e */
    public final int f44302e;

    /* JADX INFO: renamed from: f */
    public final WeakReference<View.OnClickListener> f44303f;

    /* JADX INFO: renamed from: g */
    public WeakReference<Snackbar.C17660a> f44304g;

    public SnackBarEvent(int i10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getResources().getResourceEntryName(i10);
        this.f44298a = i10;
    }

    public SnackBarEvent(String str) {
        this.f44299b = str;
    }

    public SnackBarEvent(int i10, int i11, View.OnClickListener onClickListener) {
        this(i10);
        this.f44300c = i11;
        if (onClickListener != null) {
            this.f44303f = new WeakReference<>(onClickListener);
        }
    }

    public SnackBarEvent(C7422d.c cVar, int i10) {
        this.f44301d = cVar;
        this.f44302e = i10;
    }

    public SnackBarEvent(C7422d.c cVar, String str) {
        this.f44301d = cVar;
        this.f44299b = cVar.m9871g(0, str);
    }

    public SnackBarEvent(C7422d.c cVar, String str, int i10) {
        this.f44301d = cVar;
        this.f44299b = cVar.m9871g(i10, str);
    }

    public SnackBarEvent(C7422d.c cVar) {
        this.f44301d = cVar;
        this.f44299b = cVar.m9871g(0, null);
    }
}

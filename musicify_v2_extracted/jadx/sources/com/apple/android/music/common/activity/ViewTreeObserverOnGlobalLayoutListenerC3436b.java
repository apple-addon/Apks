package com.apple.android.music.common.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.WeakHashMap;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC3436b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f41303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3437c f41304b;

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public ViewTreeObserverOnGlobalLayoutListenerC3436b(C3437c c3437c) {
        boolean zQ;
        this.f41304b = c3437c;
        View view = c3437c.f41307c.get();
        if (view != null) {
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            V vA = x2.E.e.a(view);
            if (vA == null) {
                zQ = false;
            } else {
                zQ = vA.f82818a.q(8);
            }
        } else {
            zQ = false;
        }
        this.f41303a = zQ;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C3437c c3437c = this.f41304b;
        View view = c3437c.f41307c.get();
        if (view == null) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        V vA = x2.E.e.a(view);
        boolean zQ = vA == null ? false : vA.f82818a.q(8);
        if (zQ == this.f41303a) {
            return;
        }
        c3437c.f41306b.invoke(Boolean.valueOf(zQ));
        this.f41303a = zQ;
    }
}

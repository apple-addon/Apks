package com.apple.android.music.common;

import androidx.lifecycle.AbstractC2922u;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.common.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3458f implements androidx.lifecycle.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2922u.b f41428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ah.a f41429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41430c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f41431d;

    public C3458f(androidx.lifecycle.C c10, AbstractC2922u.b bVar, Ah.a aVar) {
        this.f41428a = bVar;
        this.f41429b = aVar;
        this.f41431d = c10;
    }

    @androidx.lifecycle.L(AbstractC2922u.a.ON_START)
    private void onStartEvent() {
        this.f41430c = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.C, java.lang.Object] */
    @androidx.lifecycle.L(AbstractC2922u.a.ON_ANY)
    public void onLifecycleEvent() {
        if (this.f41430c) {
            ?? r10 = this.f41431d;
            if (r10.getLifecycle().b().compareTo(this.f41428a) <= 0) {
                Ah.a aVar = this.f41429b;
                Objects.toString(aVar);
                Objects.toString(r10);
                aVar.g();
                aVar.d();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.C, java.lang.Object] */
    @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
    public void removeSelf() {
        this.f41431d.getLifecycle().d(this);
    }
}

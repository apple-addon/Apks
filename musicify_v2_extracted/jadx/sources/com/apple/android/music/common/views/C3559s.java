package com.apple.android.music.common.views;

import Nj.C1709l;
import android.os.Handler;
import android.os.Looper;
import com.airbnb.epoxy.C3238o;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3559s implements com.airbnb.epoxy.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p054c8.j f42660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42661b;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1709l f42662a;

        public a(C1709l c1709l) {
            this.f42662a = c1709l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f42662a.resumeWith(Unit.f62964a);
        }
    }

    public C3559s(p054c8.j jVar, C1709l c1709l) {
        this.f42660a = jVar;
        this.f42661b = c1709l;
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(C3238o result) {
        kotlin.jvm.internal.l.g(result, "result");
        this.f42660a.removeModelBuildListener(this);
        C1709l c1709l = this.f42661b;
        if (c1709l.isActive()) {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            Objects.toString(looperMyLooper);
            Looper looperMyLooper2 = Looper.myLooper();
            if (looperMyLooper2 == null) {
                looperMyLooper2 = Looper.getMainLooper();
            }
            new Handler(looperMyLooper2).post(new a(c1709l));
        }
    }
}

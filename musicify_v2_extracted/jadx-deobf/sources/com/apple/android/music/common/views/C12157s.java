package com.apple.android.music.common.views;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p579c8.InterfaceC10159j;

/* JADX INFO: renamed from: com.apple.android.music.common.views.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12157s implements InterfaceC10413c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC10159j f43866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43867b;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4111l f43868a;

        public a(C4111l c4111l) {
            this.f43868a = c4111l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f43868a.resumeWith(Unit.f64582a);
        }
    }

    public C12157s(InterfaceC10159j interfaceC10159j, C4111l c4111l) {
        this.f43866a = interfaceC10159j;
        this.f43867b = c4111l;
    }

    @Override // com.airbnb.epoxy.InterfaceC10413c0
    /* JADX INFO: renamed from: a */
    public final void mo14940a(C10438o result) {
        C19981l.m26525g(result, "result");
        this.f43866a.removeModelBuildListener(this);
        C4111l c4111l = this.f43867b;
        if (c4111l.isActive()) {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            Objects.toString(looperMyLooper);
            Looper looperMyLooper2 = Looper.myLooper();
            if (looperMyLooper2 == null) {
                looperMyLooper2 = Looper.getMainLooper();
            }
            new Handler(looperMyLooper2).post(new a(c4111l));
        }
    }
}

package com.apple.android.music.player;

import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static X f46288c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<a> f46289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaPlayerController f46290b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(a aVar, MediaPlayerController mediaPlayerController);
    }

    public static synchronized X a() {
        try {
            if (f46288c == null) {
                X x10 = new X();
                x10.f46289a = new ArrayList<>();
                f46288c = x10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f46288c;
    }

    public final Z9.a b() {
        p320pa.e eVar;
        MediaPlayerController mediaPlayerController = this.f46290b;
        if (!(mediaPlayerController instanceof Y9.f)) {
            return new p012aa.b();
        }
        Y9.f fVar = (Y9.f) mediaPlayerController;
        Z9.a aVar = fVar.f26827h;
        if ((aVar instanceof p012aa.b) && (eVar = fVar.f26825f) != null) {
            kotlin.jvm.internal.l.e(aVar, "null cannot be cast to non-null type com.apple.android.music.player.mediaremote.externalimpl.RemotePartyNoOpImpl");
            fVar.f26827h = new p012aa.a(fVar, eVar, ((p012aa.b) aVar).f28929a);
        }
        return fVar.f26827h;
    }

    public final void c(MediaPlayerController mediaPlayerController) {
        this.f46290b = mediaPlayerController;
        for (a aVar : new ArrayList(this.f46289a)) {
            aVar.a(aVar, mediaPlayerController);
        }
    }
}

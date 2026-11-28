package com.apple.android.music.player;

import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p507Y9.C7955f;
import p527Z9.InterfaceC8251a;
import p549aa.C8465a;
import p549aa.C8466b;
import pa.C21550e;

/* JADX INFO: renamed from: com.apple.android.music.player.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13635X {

    /* JADX INFO: renamed from: c */
    public static C13635X f47558c;

    /* JADX INFO: renamed from: a */
    public ArrayList<a> f47559a;

    /* JADX INFO: renamed from: b */
    public MediaPlayerController f47560b;

    /* JADX INFO: renamed from: com.apple.android.music.player.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10416a(a aVar, MediaPlayerController mediaPlayerController);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13635X m17273a() {
        try {
            if (f47558c == null) {
                C13635X c13635x = new C13635X();
                c13635x.f47559a = new ArrayList<>();
                f47558c = c13635x;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f47558c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8251a m17274b() {
        C21550e c21550e;
        MediaPlayerController mediaPlayerController = this.f47560b;
        if (!(mediaPlayerController instanceof C7955f)) {
            return new C8466b();
        }
        C7955f c7955f = (C7955f) mediaPlayerController;
        InterfaceC8251a interfaceC8251a = c7955f.f27192h;
        if ((interfaceC8251a instanceof C8466b) && (c21550e = c7955f.f27190f) != null) {
            C19981l.m26523e(interfaceC8251a, "null cannot be cast to non-null type com.apple.android.music.player.mediaremote.externalimpl.RemotePartyNoOpImpl");
            c7955f.f27192h = new C8465a(c7955f, c21550e, ((C8466b) interfaceC8251a).f29340a);
        }
        return c7955f.f27192h;
    }

    /* JADX INFO: renamed from: c */
    public final void m17275c(MediaPlayerController mediaPlayerController) {
        this.f47560b = mediaPlayerController;
        for (a aVar : new ArrayList(this.f47559a)) {
            aVar.mo10416a(aVar, mediaPlayerController);
        }
    }
}

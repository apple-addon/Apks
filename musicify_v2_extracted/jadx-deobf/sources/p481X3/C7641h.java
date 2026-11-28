package p481X3;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.exoplayer.InterfaceC9234j;
import p987z3.C25721W;

/* JADX INFO: renamed from: X3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7641h implements InterfaceC7633J.a {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7642i f25950b;

    public C7641h(C7642i c7642i) {
        this.f25950b = c7642i;
    }

    @Override // p481X3.InterfaceC7633J.a
    /* JADX INFO: renamed from: a */
    public final void mo10132a() {
        C7642i c7642i = this.f25950b;
        Surface surface = c7642i.f25956C1;
        if (surface != null) {
            C7632I c7632i = c7642i.f25985m1;
            Handler handler = c7632i.f25917a;
            if (handler != null) {
                handler.post(new RunnableC7624A(c7632i, surface, SystemClock.elapsedRealtime()));
            }
            c7642i.f25959F1 = true;
        }
    }

    @Override // p481X3.InterfaceC7633J.a
    /* JADX INFO: renamed from: b */
    public final void mo10133b() {
        InterfaceC9234j.a aVar = this.f25950b.f14739k0;
        if (aVar != null) {
            aVar.mo12957b();
        }
    }

    @Override // p481X3.InterfaceC7633J.a
    /* JADX INFO: renamed from: d */
    public final void mo10134d() {
        C7642i c7642i = this.f25950b;
        if (c7642i.f25956C1 != null) {
            c7642i.m10155O0(0, 1);
        }
    }

    @Override // p481X3.InterfaceC7633J.a
    public final void onVideoSizeChanged(C25721W c25721w) {
    }
}

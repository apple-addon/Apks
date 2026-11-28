package p196J4;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C10557E0;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.settings.fragment.C14798e;
import com.apple.android.music.settings.fragment.C14799f;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p223Ka.C3255b;
import p223Ka.C3256c;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2565F0 implements C0549w.a, InterfaceC0873e, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8142a;

    public /* synthetic */ C2565F0(Object obj) {
        this.f8142a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Long l = (Long) obj;
        int i10 = C14798e.f50542Q;
        C14798e c14798e = (C14798e) this.f8142a;
        c14798e.getClass();
        if (l.longValue() != 0) {
            C3256c c3256c = c14798e.f50552g;
            C14799f c14799f = new C14799f(c14798e, l);
            c3256c.getClass();
            c3256c.f10870f.put(0, new C3255b(c3256c, c14799f, c14799f));
        } else {
            C3256c c3256c2 = c14798e.f50552g;
            c3256c2.getClass();
            c3256c2.f10870f.put(0, new C3255b(c3256c2, null, null));
        }
        c14798e.m18973u1();
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$10$lambda$9((NewPlaylistPageController) this.f8142a, (C10557E0) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlaybackSuppressionReasonChanged(((C2745m4) this.f8142a).f8924z);
    }
}

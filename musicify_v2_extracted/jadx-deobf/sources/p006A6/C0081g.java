package p006A6;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C10552D0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import com.apple.android.music.library.LibraryRecentlyAddedViewModel;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.C0550x;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p174I3.C2243s0;
import p195J3.InterfaceC2489b;
import p196J4.AbstractServiceC2541A1;
import p196J4.C2754o1;
import p196J4.C2787t4;
import p196J4.C2788u;
import p413Tf.InterfaceC6463e;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: A6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0081g implements InterfaceC0875g, C0549w.a, InterfaceC6463e, C17681c.b, DefaultDrmSession.ReleaseCallback, InterfaceC10419e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f297a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f298b;

    public /* synthetic */ C0081g(InterfaceC2489b.a aVar, Object obj, long j10) {
        this.f297a = 2;
        this.f298b = obj;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        switch (this.f297a) {
            case 0:
                SVMediaError sVMediaError = (SVMediaError) obj;
                C10503a c10503a = (C10503a) this.f298b;
                c10503a.getClass();
                return sVMediaError.code() == SVMediaError.EnumC10513a.NoError ? AbstractC25927m.m32288m(c10503a.m15129k0(), AbstractC25927m.m32287g(sVMediaError), new C0077c(c10503a)) : AbstractC25927m.m32287g(sVMediaError);
            case 4:
                C0550x.m1060e("Failed fetching recent media item at boot time.", (Throwable) obj);
                return new C2788u(-1, SystemClock.elapsedRealtime(), (AbstractServiceC2541A1.a) this.f298b, new C2787t4("no error message provided", -1, Bundle.EMPTY), null, 4);
            default:
                return ((LibraryRecentlyAddedViewModel) this.f298b).lambda$onStart$0((Boolean) obj);
        }
    }

    @Override // com.google.android.material.tabs.C17681c.b
    /* JADX INFO: renamed from: b */
    public void mo221b(TabLayout.C17675g c17675g, int i10) {
        EmojiKeyboard emojiKeyboard = (EmojiKeyboard) this.f298b;
        if (i10 == 0) {
            Context context = emojiKeyboard.getContext();
            C19981l.m26522d(context);
            c17675g.m22524a(context.getDrawable(R.drawable.ic_emoji_recent_outline));
            return;
        }
        List<EmojiGroup> emojiGroups = emojiKeyboard.m16126d1().getEmojiGroups();
        EmojiGroup emojiGroup = emojiGroups != null ? emojiGroups.get(i10 - 1) : null;
        Context context2 = emojiKeyboard.getContext();
        C19981l.m26522d(context2);
        Integer numValueOf = emojiGroup != null ? Integer.valueOf(emojiGroup.getIconDrawableID()) : null;
        C19981l.m26522d(numValueOf);
        c17675g.m22524a(context2.getDrawable(numValueOf.intValue()));
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        PlaylistPageController.addModels$lambda$1$lambda$0((PlaylistPageController) this.f298b, (C10552D0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f297a) {
            case 1:
                ((InterfaceC25705F.c) obj).onPlaybackSuppressionReasonChanged(((C2243s0) this.f298b).f7225n);
                break;
            case 2:
                ((InterfaceC2489b) obj).getClass();
                break;
            default:
                ((InterfaceC25705F.c) obj).onAudioSessionIdChanged(((C2754o1.c) this.f298b).f8969a.f8914p);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReleaseCallback
    public void onSessionReleased(DefaultDrmSession defaultDrmSession) {
        ((DefaultDrmSessionManager) this.f298b).onSessionReleased(defaultDrmSession);
    }

    public /* synthetic */ C0081g(Object obj, int i10) {
        this.f297a = i10;
        this.f298b = obj;
    }
}

package A6;

import C3.C1004w;
import C3.C1005x;
import I3.s0;
import J3.InterfaceC1328b;
import J4.A1;
import J4.C1441o1;
import J4.C1468u;
import J4.t4;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.e0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.D0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.library.LibraryRecentlyAddedViewModel;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Dh.g, C1004w.a, Tf.e, com.google.android.material.tabs.c.b, DefaultDrmSession.ReleaseCallback, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f335b;

    public /* synthetic */ g(InterfaceC1328b.a aVar, Object obj, long j10) {
        this.f334a = 2;
        this.f335b = obj;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        switch (this.f334a) {
            case 0:
                SVMediaError sVMediaError = (SVMediaError) obj;
                com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) this.f335b;
                aVar.getClass();
                return sVMediaError.code() == SVMediaError.a.NoError ? p522zh.m.m(aVar.k0(), p522zh.m.g(sVMediaError), new c(aVar)) : p522zh.m.g(sVMediaError);
            case 4:
                C1005x.e("Failed fetching recent media item at boot time.", (Throwable) obj);
                return new C1468u(-1, SystemClock.elapsedRealtime(), (A1.a) this.f335b, new t4("no error message provided", -1, Bundle.EMPTY), null, 4);
            default:
                return ((LibraryRecentlyAddedViewModel) this.f335b).lambda$onStart$0((Boolean) obj);
        }
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(TabLayout.g gVar, int i10) {
        EmojiKeyboard emojiKeyboard = (EmojiKeyboard) this.f335b;
        if (i10 == 0) {
            Context context = emojiKeyboard.getContext();
            kotlin.jvm.internal.l.d(context);
            gVar.a(context.getDrawable(R.drawable.ic_emoji_recent_outline));
            return;
        }
        List<EmojiGroup> emojiGroups = emojiKeyboard.d1().getEmojiGroups();
        EmojiGroup emojiGroup = emojiGroups != null ? emojiGroups.get(i10 - 1) : null;
        Context context2 = emojiKeyboard.getContext();
        kotlin.jvm.internal.l.d(context2);
        Integer numValueOf = emojiGroup != null ? Integer.valueOf(emojiGroup.getIconDrawableID()) : null;
        kotlin.jvm.internal.l.d(numValueOf);
        gVar.a(context2.getDrawable(numValueOf.intValue()));
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        PlaylistPageController.addModels$lambda$1$lambda$0((PlaylistPageController) this.f335b, (D0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f334a) {
            case 1:
                ((F.c) obj).onPlaybackSuppressionReasonChanged(((s0) this.f335b).f7152n);
                break;
            case 2:
                ((InterfaceC1328b) obj).getClass();
                break;
            default:
                ((F.c) obj).onAudioSessionIdChanged(((C1441o1.c) this.f335b).f8863a.f8811p);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.ReleaseCallback
    public void onSessionReleased(DefaultDrmSession defaultDrmSession) {
        ((DefaultDrmSessionManager) this.f335b).onSessionReleased(defaultDrmSession);
    }

    public /* synthetic */ g(Object obj, int i10) {
        this.f334a = i10;
        this.f335b = obj;
    }
}

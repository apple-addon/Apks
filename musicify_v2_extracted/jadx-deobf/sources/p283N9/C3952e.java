package p283N9;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: N9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler", m24904f = "LyricsShareDeepLinkHandler.kt", m24905l = {C13449BR.hideTitle, C13449BR.highlighted}, m24906m = "queueSongPaused")
public final class C3952e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public CollectionItemView f13502a;

    /* JADX INFO: renamed from: b */
    public ActivityC9033t f13503b;

    /* JADX INFO: renamed from: c */
    public int f13504c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f13505d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3955h f13506e;

    /* JADX INFO: renamed from: f */
    public int f13507f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3952e(C3955h c3955h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f13506e = c3955h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13505d = obj;
        this.f13507f |= Integer.MIN_VALUE;
        return C3955h.m6052a(this.f13506e, null, 0, null, this);
    }
}

package p033Bb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Bb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.browse.BrowsePageRequestKt", m24904f = "BrowsePageRequest.kt", m24905l = {C13449BR.outOfSync}, m24906m = "getSocialPlaylists")
public final class C0345e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public SocialPlaylistResponse.Companion f1210a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f1211b;

    /* JADX INFO: renamed from: c */
    public int f1212c;

    public C0345e() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f1211b = obj;
        this.f1212c |= Integer.MIN_VALUE;
        return C0347g.m555e(this);
    }
}

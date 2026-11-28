package G9;

import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {BR.highlighted}, m = "createAnthemRevisionDataIfExists")
public final class h extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Revision f5164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f5166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5167e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5166d = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5165c = obj;
        this.f5167e |= Integer.MIN_VALUE;
        return this.f5166d.a(null, this);
    }
}

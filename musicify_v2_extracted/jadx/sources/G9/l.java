package G9;

import com.apple.android.music.playback.BR;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {BR.secondarySubTitle}, m = "queryIds")
public final class l extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f5184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f5186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5187e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5186d = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5185c = obj;
        this.f5187e |= Integer.MIN_VALUE;
        return this.f5186d.g(null, null, this);
    }
}

package I9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {1455}, m = "selectEntitiesSync")
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f7516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f7517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaEntity f7518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B f7519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7523h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f7524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f7525k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f7525k = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f7524j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.f7525k.m(null, null, false, 0, 0, false, this);
    }
}

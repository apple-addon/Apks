package G9;

import com.apple.android.music.playback.BR;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {BR.maxLevelText}, m = "queryLocalLibrary")
public final class m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f5189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f5190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f5191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f5192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f5194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5195h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5194g = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5193f = obj;
        this.f5195h |= Integer.MIN_VALUE;
        return this.f5194g.h(null, null, null, this);
    }
}

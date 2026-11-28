package G9;

import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {BR.isTitleEditable, BR.labelColor}, m = "resolveMediaEntitiesForRevisionTracks")
public final class n extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Revision f5197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f5198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f5200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMap f5201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f5202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f5203h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5204j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5203h = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5202g = obj;
        this.f5204j |= Integer.MIN_VALUE;
        return this.f5203h.i(null, this);
    }
}

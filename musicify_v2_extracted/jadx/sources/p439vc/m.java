package p439vc;

import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import kotlin.jvm.internal.F;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetRepository", f = "RecommendationsWidgetRepository.kt", l = {BR.hideDescription, BR.hideEllipse}, m = "queryRecommendation")
public final class m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f77638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f77639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaApiQueryCmd.Builder f77640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f77641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f77642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77643f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, c cVar) {
        super(cVar);
        this.f77642e = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f77641d = obj;
        this.f77643f |= Integer.MIN_VALUE;
        return this.f77642e.k(null, this);
    }
}

package p439vc;

import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import kotlin.jvm.internal.F;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetRepository", f = "RecommendationsWidgetRepository.kt", l = {138, 140}, m = "queryRecommendations")
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f77646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f77647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaApiQueryCmd.Builder f77648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f77649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f77650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77651f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, c cVar) {
        super(cVar);
        this.f77650e = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f77649d = obj;
        this.f77651f |= Integer.MIN_VALUE;
        return this.f77650e.l(null, this);
    }
}

package androidx.paging;

import com.apple.android.music.playback.BR;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SeparatorState", f = "Separators.kt", l = {BR.nrPlayShareParticipantsText, BR.secondarySubTitle, 382, 388, BR.sidePadding, BR.sourceData, BR.textColor, BR.timeCaption, BR.transportButtonColorStates, 464}, m = "onInsert")
public final class k0 extends p150gi.c {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f32781H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public /* synthetic */ Object f32782L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ i0<Object, Object> f32783M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f32784Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i0 f32785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C.b f32786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f32787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f32788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f32789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f32790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f32791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f32792h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f32793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f32794k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f32795x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f32796y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(i0 i0Var, p150gi.c cVar) {
        super(cVar);
        this.f32783M = i0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f32782L = obj;
        this.f32784Q |= Integer.MIN_VALUE;
        return this.f32783M.b(null, this);
    }
}

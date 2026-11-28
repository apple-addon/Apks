package vc;

import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.Serializable;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: vc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetRepository", m24904f = "RecommendationsWidgetRepository.kt", m24905l = {C13449BR.hideDescription, C13449BR.hideEllipse}, m24906m = "queryRecommendation")
public final class C23734m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Serializable f79397a;

    /* JADX INFO: renamed from: b */
    public C19964F f79398b;

    /* JADX INFO: renamed from: c */
    public MediaApiQueryCmd.Builder f79399c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f79400d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23738q f79401e;

    /* JADX INFO: renamed from: f */
    public int f79402f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23734m(C23738q c23738q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f79401e = c23738q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f79400d = obj;
        this.f79402f |= Integer.MIN_VALUE;
        return this.f79401e.m30085k(null, this);
    }
}

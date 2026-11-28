package vc;

import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: vc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetRepository", m24904f = "RecommendationsWidgetRepository.kt", m24905l = {138, 140}, m24906m = "queryRecommendations")
public final class C23736o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f79405a;

    /* JADX INFO: renamed from: b */
    public C19964F f79406b;

    /* JADX INFO: renamed from: c */
    public MediaApiQueryCmd.Builder f79407c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f79408d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23738q f79409e;

    /* JADX INFO: renamed from: f */
    public int f79410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23736o(C23738q c23738q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f79409e = c23738q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f79408d = obj;
        this.f79410f |= Integer.MIN_VALUE;
        return this.f79409e.m30086l(null, this);
    }
}

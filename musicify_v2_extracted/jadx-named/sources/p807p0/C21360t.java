package p807p0;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: p0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", m24904f = "PlatformSelectionBehaviors.android.kt", m24905l = {C13449BR.secondaryLabelColor, C13449BR.showBottomMargin}, m24906m = "classifyText-M8tDOmk", m24907v = 1)
public final class C21360t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public CharSequence f69382a;

    /* JADX INFO: renamed from: b */
    public Object f69383b;

    /* JADX INFO: renamed from: c */
    public C8348c f69384c;

    /* JADX INFO: renamed from: d */
    public long f69385d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f69386e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C21368x f69387f;

    /* JADX INFO: renamed from: g */
    public int f69388g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21360t(C21368x c21368x, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69387f = c21368x;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69386e = obj;
        this.f69388g |= Integer.MIN_VALUE;
        return C21368x.m28134d(this.f69387f, null, 0L, null, this);
    }
}

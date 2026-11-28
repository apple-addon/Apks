package p487Xa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Xa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialHelperExt$Companion", m24904f = "SocialHelperExt.kt", m24905l = {C13449BR.footnote}, m24906m = "fetchParticipantProfiles")
public final class C7755d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f26457a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7759h.a f26458b;

    /* JADX INFO: renamed from: c */
    public int f26459c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7755d(C7759h.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26458b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26457a = obj;
        this.f26459c |= Integer.MIN_VALUE;
        return this.f26458b.m10241a(null, this);
    }
}

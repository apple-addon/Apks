package p487Xa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Xa.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialHelperExt$Companion", m24904f = "SocialHelperExt.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "fetchParticipantsArtworkUrls")
public final class C7756e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f26460a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7759h.a f26461b;

    /* JADX INFO: renamed from: c */
    public int f26462c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7756e(C7759h.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26461b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26460a = obj;
        this.f26462c |= Integer.MIN_VALUE;
        return this.f26461b.m10242b(null, this);
    }
}

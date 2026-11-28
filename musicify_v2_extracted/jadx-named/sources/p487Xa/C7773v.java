package p487Xa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Xa.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache", m24904f = "SocialProfileCache.kt", m24905l = {256}, m24906m = "refresh")
public final class C7773v extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C7768q f26537a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f26538b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7768q f26539c;

    /* JADX INFO: renamed from: d */
    public int f26540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7773v(C7768q c7768q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26539c = c7768q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26538b = obj;
        this.f26540d |= Integer.MIN_VALUE;
        return this.f26539c.m10247c(this);
    }
}

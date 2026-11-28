package p487Xa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Xa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileActions", m24904f = "SocialProfileActions.kt", m24905l = {89}, m24906m = "readFollowState$app_fuseRelease")
public final class C7764m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C7767p f26499a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f26500b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7767p f26501c;

    /* JADX INFO: renamed from: d */
    public int f26502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7764m(C7767p c7767p, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26501c = c7767p;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26500b = obj;
        this.f26502d |= Integer.MIN_VALUE;
        return this.f26501c.m10243a(null, this);
    }
}

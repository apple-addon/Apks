package p796ob;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: ob.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {120, C13449BR.elapsedTimeFormatted, C13449BR.extendGradientColor}, m24906m = "establishSession")
public final class C21174g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21172e f68947a;

    /* JADX INFO: renamed from: b */
    public Object f68948b;

    /* JADX INFO: renamed from: c */
    public String f68949c;

    /* JADX INFO: renamed from: d */
    public int f68950d;

    /* JADX INFO: renamed from: e */
    public int f68951e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f68952f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C21172e f68953g;

    /* JADX INFO: renamed from: h */
    public int f68954h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21174g(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68953g = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68952f = obj;
        this.f68954h |= Integer.MIN_VALUE;
        C8348c c8348c = C21172e.f68938d;
        return this.f68953g.m27868b(this);
    }
}

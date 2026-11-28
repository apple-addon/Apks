package p830q9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p180I9.C2322d;

/* JADX INFO: renamed from: q9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", m24904f = "CollaborationImpl.kt", m24905l = {C13449BR.navBarHeight, C13449BR.needsInputCode, C13449BR.outlineResource, 322, C13449BR.querySummarizationLink}, m24906m = "convertToCatalogPlaylist")
public final class C22767e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22774l f75831a;

    /* JADX INFO: renamed from: b */
    public Object f75832b;

    /* JADX INFO: renamed from: c */
    public Object f75833c;

    /* JADX INFO: renamed from: d */
    public Object f75834d;

    /* JADX INFO: renamed from: e */
    public C2322d f75835e;

    /* JADX INFO: renamed from: f */
    public long f75836f;

    /* JADX INFO: renamed from: g */
    public long f75837g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f75838h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C22774l f75839j;

    /* JADX INFO: renamed from: k */
    public int f75840k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22767e(C22774l c22774l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f75839j = c22774l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f75838h = obj;
        this.f75840k |= Integer.MIN_VALUE;
        return this.f75839j.m29107d(0L, this);
    }
}

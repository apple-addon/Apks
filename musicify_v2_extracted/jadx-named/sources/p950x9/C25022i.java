package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p096E8.C1036g;

/* JADX INFO: renamed from: x9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiBrowseImpl", m24904f = "MediaApiBrowseImpl.kt", m24905l = {C13449BR.hasVariation, C13449BR.hideSeparatorItemAtPosition, C13449BR.highlighted, C13449BR.highlighted}, m24906m = "getEditorialGrouping")
public final class C25022i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85304a;

    /* JADX INFO: renamed from: b */
    public String f85305b;

    /* JADX INFO: renamed from: c */
    public Object f85306c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85307d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1036g f85308e;

    /* JADX INFO: renamed from: f */
    public int f85309f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25022i(C1036g c1036g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85308e = c1036g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85307d = obj;
        this.f85309f |= Integer.MIN_VALUE;
        return this.f85308e.m1751b(null, null, null, null, null, null, null, this);
    }
}

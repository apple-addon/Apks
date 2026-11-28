package p732k9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p170I.C2124k1;

/* JADX INFO: renamed from: k9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mapapi.MapApiImpl", m24904f = "MapApiImpl.kt", m24905l = {98, 113, C13449BR.displayTextTitle, C13449BR.displayTextTitle}, m24906m = "getBulkReverseGeocode")
public final class C19865f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f64219a;

    /* JADX INFO: renamed from: b */
    public String f64220b;

    /* JADX INFO: renamed from: c */
    public Object f64221c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f64222d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2124k1 f64223e;

    /* JADX INFO: renamed from: f */
    public int f64224f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19865f(C2124k1 c2124k1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f64223e = c2124k1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f64222d = obj;
        this.f64224f |= Integer.MIN_VALUE;
        return this.f64223e.m3501b(this, null, null, null);
    }
}

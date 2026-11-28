package p732k9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p170I.C2124k1;

/* JADX INFO: renamed from: k9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mapapi.MapApiImpl", m24904f = "MapApiImpl.kt", m24905l = {98, 113, C13449BR.displayTextTitle, C13449BR.displayTextTitle}, m24906m = "getReverseGeocode")
public final class C19867h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f64228a;

    /* JADX INFO: renamed from: b */
    public String f64229b;

    /* JADX INFO: renamed from: c */
    public Object f64230c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f64231d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2124k1 f64232e;

    /* JADX INFO: renamed from: f */
    public int f64233f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19867h(C2124k1 c2124k1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f64232e = c2124k1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f64231d = obj;
        this.f64233f |= Integer.MIN_VALUE;
        return this.f64232e.m3502c(this, null, null, null);
    }
}

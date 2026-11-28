package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", m24904f = "MediaApiCatalogImpl.kt", m24905l = {138, C13449BR.gradientColorOverride, C13449BR.hasNext, C13449BR.hasNext}, m24906m = "getEditorialEntities")
public final class C25058u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85459a;

    /* JADX INFO: renamed from: b */
    public String f85460b;

    /* JADX INFO: renamed from: c */
    public Object f85461c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85462d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24929D f85463e;

    /* JADX INFO: renamed from: f */
    public int f85464f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25058u(C24929D c24929d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85463e = c24929d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85462d = obj;
        this.f85464f |= Integer.MIN_VALUE;
        return this.f85463e.mo31107a(null, null, null, null, null, null, this);
    }
}

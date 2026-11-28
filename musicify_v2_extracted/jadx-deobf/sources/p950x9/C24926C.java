package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", m24904f = "MediaApiCatalogImpl.kt", m24905l = {140, C13449BR.hasCollab, C13449BR.hasPrevious, C13449BR.hasPrevious}, m24906m = "getResourceTypedEntities")
public final class C24926C extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f84899a;

    /* JADX INFO: renamed from: b */
    public String f84900b;

    /* JADX INFO: renamed from: c */
    public Object f84901c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84902d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24929D f84903e;

    /* JADX INFO: renamed from: f */
    public int f84904f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24926C(C24929D c24929d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84903e = c24929d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84902d = obj;
        this.f84904f |= Integer.MIN_VALUE;
        return this.f84903e.mo31111e(null, null, null, null, null, null, this);
    }
}

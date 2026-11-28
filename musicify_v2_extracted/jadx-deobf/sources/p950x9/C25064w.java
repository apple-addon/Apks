package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiCatalogImpl", m24904f = "MediaApiCatalogImpl.kt", m24905l = {C13449BR.explanation, C13449BR.fullName, C13449BR.hasArtistLink, C13449BR.hasArtistLink}, m24906m = "getEntities")
public final class C25064w extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85486a;

    /* JADX INFO: renamed from: b */
    public String f85487b;

    /* JADX INFO: renamed from: c */
    public Object f85488c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85489d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24929D f85490e;

    /* JADX INFO: renamed from: f */
    public int f85491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25064w(C24929D c24929d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85490e = c24929d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85489d = obj;
        this.f85491f |= Integer.MIN_VALUE;
        return this.f85490e.mo31109c(null, null, null, null, null, null, null, this);
    }
}

package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.MediaItemGenerator", m24904f = "MediaItemGenerator.kt", m24905l = {C13449BR.lyricsButtonOnClickListener}, m24906m = "fetchPageData")
public final class C9800E extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9803H f35677a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f35678b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9803H f35679c;

    /* JADX INFO: renamed from: d */
    public int f35680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9800E(C9803H c9803h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35679c = c9803h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35678b = obj;
        this.f35680d |= Integer.MIN_VALUE;
        return this.f35679c.m14138g(null, this);
    }
}

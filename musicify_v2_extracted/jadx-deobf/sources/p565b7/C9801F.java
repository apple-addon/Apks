package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p259M6.C3651d;

/* JADX INFO: renamed from: b7.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.MediaItemGenerator", m24904f = "MediaItemGenerator.kt", m24905l = {74}, m24906m = "getArtworkUrlByCloudId")
public final class C9801F extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3651d f35681a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f35682b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9803H f35683c;

    /* JADX INFO: renamed from: d */
    public int f35684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9801F(C9803H c9803h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35683c = c9803h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35682b = obj;
        this.f35684d |= Integer.MIN_VALUE;
        return this.f35683c.m14139h(null, null, this);
    }
}

package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {484}, m24906m = "fetchAndFilterGroupingResponseByName")
public final class C9807L extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9803H f35711a;

    /* JADX INFO: renamed from: b */
    public String f35712b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35713c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9819Y f35714d;

    /* JADX INFO: renamed from: e */
    public int f35715e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9807L(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35714d = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35713c = obj;
        this.f35715e |= Integer.MIN_VALUE;
        return this.f35714d.m14143d(null, this);
    }
}

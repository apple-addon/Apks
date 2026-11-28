package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", m24904f = "MediaApiDefaultImpl.kt", m24905l = {640, 655, 658, 658}, m24906m = "getCollaboratorsView")
public final class C24985W extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85159a;

    /* JADX INFO: renamed from: b */
    public String f85160b;

    /* JADX INFO: renamed from: c */
    public Object f85161c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85162d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24966P0 f85163e;

    /* JADX INFO: renamed from: f */
    public int f85164f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24985W(C24966P0 c24966p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85163e = c24966p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85162d = obj;
        this.f85164f |= Integer.MIN_VALUE;
        return this.f85163e.mo31141y(null, null, null, null, null, null, this);
    }
}

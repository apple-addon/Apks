package p929w9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Map;
import p972y9.InterfaceC25343i;

/* JADX INFO: renamed from: w9.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1022, 1023, 1019}, m24906m = "getRoomById")
public final class C24457U0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24445Q f82945a;

    /* JADX INFO: renamed from: b */
    public String f82946b;

    /* JADX INFO: renamed from: c */
    public String f82947c;

    /* JADX INFO: renamed from: d */
    public Map f82948d;

    /* JADX INFO: renamed from: e */
    public InterfaceC25343i f82949e;

    /* JADX INFO: renamed from: f */
    public Long f82950f;

    /* JADX INFO: renamed from: g */
    public String f82951g;

    /* JADX INFO: renamed from: h */
    public String f82952h;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f82953j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C24445Q f82954k;

    /* JADX INFO: renamed from: l */
    public int f82955l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24457U0(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82954k = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82953j = obj;
        this.f82955l |= Integer.MIN_VALUE;
        return this.f82954k.mo30589R(null, null, null, this);
    }
}

package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", m24904f = "MediaApiDefaultImpl.kt", m24905l = {640, 655, 658, 658}, m24906m = "getSocialProfiles")
public final class C24921A0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f84878a;

    /* JADX INFO: renamed from: b */
    public String f84879b;

    /* JADX INFO: renamed from: c */
    public Object f84880c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84881d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24966P0 f84882e;

    /* JADX INFO: renamed from: f */
    public int f84883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24921A0(C24966P0 c24966p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84882e = c24966p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84881d = obj;
        this.f84883f |= Integer.MIN_VALUE;
        return this.f84882e.mo31113B(null, null, null, null, null, this);
    }
}

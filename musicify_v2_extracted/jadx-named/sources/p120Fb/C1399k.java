package p120Fb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Map;

/* JADX INFO: renamed from: Fb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.sharedPlaylist, C13449BR.showcaseFootnote}, m24906m = "getCreateChildTermsAndConditions")
public final class C1399k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4287a;

    /* JADX INFO: renamed from: b */
    public String f4288b;

    /* JADX INFO: renamed from: c */
    public String f4289c;

    /* JADX INFO: renamed from: d */
    public Map f4290d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4291e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4292f;

    /* JADX INFO: renamed from: g */
    public int f4293g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1399k(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4292f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4291e = obj;
        this.f4293g |= Integer.MIN_VALUE;
        return this.f4292f.m2400k(null, null, null, null, this);
    }
}

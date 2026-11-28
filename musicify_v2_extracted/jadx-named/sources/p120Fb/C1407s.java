package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.menuAction, C13449BR.moduleFcKind}, m24906m = "updateFamilyMember")
public final class C1407s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4338a;

    /* JADX INFO: renamed from: b */
    public String f4339b;

    /* JADX INFO: renamed from: c */
    public FamilyMemberDetailsResponse.Companion f4340c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4341d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1410v f4342e;

    /* JADX INFO: renamed from: f */
    public int f4343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407s(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4342e = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4341d = obj;
        this.f4343f |= Integer.MIN_VALUE;
        return this.f4342e.m2408t(null, null, this);
    }
}

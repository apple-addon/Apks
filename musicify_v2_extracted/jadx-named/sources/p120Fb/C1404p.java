package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Map;

/* JADX INFO: renamed from: Fb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {338, C13449BR.progressContentItem}, m24906m = "removeFamilyMember")
public final class C1404p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4317a;

    /* JADX INFO: renamed from: b */
    public String f4318b;

    /* JADX INFO: renamed from: c */
    public Map f4319c;

    /* JADX INFO: renamed from: d */
    public FamilyMemberDetailsResponse.Companion f4320d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4321e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4322f;

    /* JADX INFO: renamed from: g */
    public int f4323g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1404p(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4322f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4321e = obj;
        this.f4323g |= Integer.MIN_VALUE;
        return this.f4322f.m2405q(0L, this, null);
    }
}

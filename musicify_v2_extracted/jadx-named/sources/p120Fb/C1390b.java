package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Fb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.isActionDisabled, C13449BR.isButtonEnabled}, m24906m = "addMemberToFamily")
public final class C1390b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4233a;

    /* JADX INFO: renamed from: b */
    public String f4234b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap f4235c;

    /* JADX INFO: renamed from: d */
    public FamilyMemberDetailsResponse.Companion f4236d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4237e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4238f;

    /* JADX INFO: renamed from: g */
    public int f4239g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1390b(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4238f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4237e = obj;
        this.f4239g |= Integer.MIN_VALUE;
        return this.f4238f.m2391b(null, null, null, null, null, null, null, this);
    }
}

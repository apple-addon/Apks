package Xa;

import C3.C0984b;
import Ck.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.SocialProfileStatus;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f26160a = new p();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(String str, p150gi.c cVar) {
        m mVar;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        Attributes attributes;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f26153d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f26153d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object objU = mVar.f26151b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f26153d;
        if (i11 == 0) {
            p020ai.r.b(objU);
            String strStoreFrontLanguageOrDefault = D1.v.e().d().storeFrontLanguageOrDefault();
            InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            mVar.f26150a = this;
            mVar.f26153d = 1;
            objU = mediaApi.u(str, strStoreFrontLanguageOrDefault, mVar);
            if (objU == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = mVar.f26150a;
            p020ai.r.b(objU);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objU;
        String followState = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(data)) == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getFollowState();
        if (followState == null) {
            kotlin.jvm.internal.l.g(this, "<this>");
            return SocialProfileStatus.PROFILE_NONE;
        }
        try {
            SocialProfileStatus socialProfileStatusFromString = SocialProfileStatus.fromString(followState);
            kotlin.jvm.internal.l.d(socialProfileStatusFromString);
            return socialProfileStatusFromString;
        } catch (IllegalArgumentException unused) {
            C0984b.i(this, new G(followState, 3));
            return SocialProfileStatus.PROFILE_NONE;
        }
    }
}

package p487Xa;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.SocialProfileStatus;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p064Ck.C0659G;
import p067D1.C0767v;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7767p {

    /* JADX INFO: renamed from: a */
    public static final C7767p f26509a = new C7767p();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Enum m10243a(String str, AbstractC18775c abstractC18775c) {
        C7764m c7764m;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        Attributes attributes;
        if (abstractC18775c instanceof C7764m) {
            c7764m = (C7764m) abstractC18775c;
            int i10 = c7764m.f26502d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7764m.f26502d = i10 - Integer.MIN_VALUE;
            } else {
                c7764m = new C7764m(this, abstractC18775c);
            }
        } else {
            c7764m = new C7764m(this, abstractC18775c);
        }
        Object objMo30637u = c7764m.f26500b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7764m.f26502d;
        if (i11 == 0) {
            C8541r.m11034b(objMo30637u);
            String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
            InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            c7764m.f26499a = this;
            c7764m.f26502d = 1;
            objMo30637u = mediaApi.mo30637u(str, strStoreFrontLanguageOrDefault, c7764m);
            if (objMo30637u == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c7764m.f26499a;
            C8541r.m11034b(objMo30637u);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30637u;
        String followState = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getFollowState();
        if (followState == null) {
            C19981l.m26525g(this, "<this>");
            return SocialProfileStatus.PROFILE_NONE;
        }
        try {
            SocialProfileStatus socialProfileStatusFromString = SocialProfileStatus.fromString(followState);
            C19981l.m26522d(socialProfileStatusFromString);
            return socialProfileStatusFromString;
        } catch (IllegalArgumentException unused) {
            C0514b.m950i(this, new C0659G(followState, 3));
            return SocialProfileStatus.PROFILE_NONE;
        }
    }
}

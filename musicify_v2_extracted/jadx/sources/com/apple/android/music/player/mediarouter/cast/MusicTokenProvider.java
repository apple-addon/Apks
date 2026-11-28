package com.apple.android.music.player.mediarouter.cast;

import D1.v;
import H.C1151a;
import J4.C1425l0;
import Nj.C1699g;
import Nj.Y;
import com.apple.android.music.collection.mediaapi.viewmodel.w;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import p202ja.B;
import p202ja.K;
import p202ja.O;
import p202ja.T;
import p203jb.s;
import p522zh.m;
import p522zh.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MusicTokenProvider {
    private static final String TAG = "MusicTokenProvider";

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void acceptSafely(Dh.e<T> eVar, T t9) {
        try {
            eVar.accept(t9);
        } catch (Throwable unused) {
        }
    }

    private JSONObject createCastTokensBag(String str, String str2) {
        String strK = v.e().k();
        BagConfig bagConfigB = C1151a.b();
        String countryCode = bagConfigB != null ? bagConfigB.getCountryCode() : null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CastRemoteClient.STOREFRONT_KEY, strK);
            if (countryCode != null) {
                jSONObject.put(CastRemoteClient.COUNTRY_CODE_KEY, countryCode);
            }
            jSONObject.put(CastRemoteClient.DEVELOPER_KEY_KEY, str);
            jSONObject.put("musicUserToken", str2);
            B b10 = B.f60375a;
            jSONObject.put(CastRemoteClient.QA_ENABLED_KEY, ((Boolean) B.b().d(B.f60377c, Boolean.FALSE)).booleanValue());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchCastBag$0(String str, n nVar, String str2) throws Throwable {
        ((Mh.a.C0120a) nVar).a(createCastTokensBag(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchCastBag$1(final n nVar, final String str) throws Throwable {
        if (str != null && !str.isEmpty()) {
            fetchUserToken(str, new Dh.e() { // from class: com.apple.android.music.player.mediarouter.cast.i
                @Override // Dh.e
                public final void accept(Object obj) throws Throwable {
                    this.f47030a.lambda$fetchCastBag$0(str, nVar, (String) obj);
                }
            });
        } else {
            ((Mh.a.C0120a) nVar).a(new JSONObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$fetchCastBag$2(boolean z10, n nVar) throws Throwable {
        if (z10) {
            T t9 = T.f60556a;
            String strConcat = "key_api_token_".concat(AppPermissionsTypeAdapter.CHROMECAST_APP);
            T.f60556a.getClass();
            Xj.c cVar = Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            C1699g.d(bVar, new O(strConcat, null));
            C1699g.d(bVar, new O("key_music_user_token", null));
        }
        fetchApiToken(new w(this, nVar));
    }

    public void fetchApiToken(final Dh.e<String> eVar) throws Throwable {
        T t9 = T.f60556a;
        String strConcat = "key_api_token_".concat(AppPermissionsTypeAdapter.CHROMECAST_APP);
        T.f60556a.getClass();
        Xj.c cVar = Y.f13596a;
        String str = (String) C1699g.d(Xj.b.f26480b, new K(strConcat, null));
        if (str != null && !str.isEmpty()) {
            eVar.accept(str);
            return;
        }
        v.e();
        Pb.e.b(new p516zb.e(1, null), new Continuation<DeveloperToken>() { // from class: com.apple.android.music.player.mediarouter.cast.MusicTokenProvider.1
            @Override // kotlin.coroutines.Continuation
            public p108ei.e getContext() {
                return p108ei.f.f57341a;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
                if (!(obj instanceof DeveloperToken)) {
                    Objects.toString(obj);
                    MusicTokenProvider.acceptSafely(eVar, null);
                    return;
                }
                String token = ((DeveloperToken) obj).getToken();
                if (token.isEmpty()) {
                    MusicTokenProvider.acceptSafely(eVar, null);
                } else {
                    T.f(AppPermissionsTypeAdapter.CHROMECAST_APP, token);
                    MusicTokenProvider.acceptSafely(eVar, token);
                }
            }
        });
    }

    public m<JSONObject> fetchCastBag(boolean z10) {
        return new Mh.a(new C1425l0(this, z10));
    }

    public void fetchUserToken(String str, final Dh.e<String> eVar) throws Throwable {
        ((s) v.e().f64308p.getValue()).d(new Continuation<String>() { // from class: com.apple.android.music.player.mediarouter.cast.MusicTokenProvider.2
            @Override // kotlin.coroutines.Continuation
            public p108ei.e getContext() {
                return p108ei.f.f57341a;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
                if (obj instanceof String) {
                    MusicTokenProvider.acceptSafely(eVar, (String) obj);
                } else {
                    Objects.toString(obj);
                    MusicTokenProvider.acceptSafely(eVar, null);
                }
            }
        });
    }
}

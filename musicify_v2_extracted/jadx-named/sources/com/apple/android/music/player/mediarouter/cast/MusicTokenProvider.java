package com.apple.android.music.player.mediarouter.cast;

import com.apple.android.music.collection.mediaapi.viewmodel.C11169w;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25928n;
import p150H.C1787a;
import p196J4.C2735l0;
import p270Mh.C3747a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p326Pb.C4603e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p712ja.C19367B;
import p712ja.C19385K;
import p712ja.C19393O;
import p712ja.C19402T;
import p713jb.C19494s;
import p994zb.C25777e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MusicTokenProvider {
    private static final String TAG = "MusicTokenProvider";

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void acceptSafely(InterfaceC0873e<T> interfaceC0873e, T t9) {
        try {
            interfaceC0873e.accept(t9);
        } catch (Throwable unused) {
        }
    }

    private JSONObject createCastTokensBag(String str, String str2) {
        String strM26799k = C0767v.m1394e().m26799k();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        String countryCode = bagConfigM3016b != null ? bagConfigM3016b.getCountryCode() : null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CastRemoteClient.STOREFRONT_KEY, strM26799k);
            if (countryCode != null) {
                jSONObject.put(CastRemoteClient.COUNTRY_CODE_KEY, countryCode);
            }
            jSONObject.put(CastRemoteClient.DEVELOPER_KEY_KEY, str);
            jSONObject.put("musicUserToken", str2);
            C19367B c19367b = C19367B.f61946a;
            jSONObject.put(CastRemoteClient.QA_ENABLED_KEY, ((Boolean) C19367B.m25674b().m25679d(C19367B.f61948c, Boolean.FALSE)).booleanValue());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchCastBag$0(String str, InterfaceC25928n interfaceC25928n, String str2) throws Throwable {
        ((C3747a.a) interfaceC25928n).m5758a(createCastTokensBag(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchCastBag$1(final InterfaceC25928n interfaceC25928n, final String str) throws Throwable {
        if (str != null && !str.isEmpty()) {
            fetchUserToken(str, new InterfaceC0873e() { // from class: com.apple.android.music.player.mediarouter.cast.i
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) throws Throwable {
                    this.f48308a.lambda$fetchCastBag$0(str, interfaceC25928n, (String) obj);
                }
            });
        } else {
            ((C3747a.a) interfaceC25928n).m5758a(new JSONObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$fetchCastBag$2(boolean z10, InterfaceC25928n interfaceC25928n) throws Throwable {
        if (z10) {
            C19402T c19402t = C19402T.f62131a;
            String strConcat = "key_api_token_".concat(AppPermissionsTypeAdapter.CHROMECAST_APP);
            C19402T.f62131a.getClass();
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C4101g.m6222d(executorC7857b, new C19393O(strConcat, null));
            C4101g.m6222d(executorC7857b, new C19393O("key_music_user_token", null));
        }
        fetchApiToken(new C11169w(this, interfaceC25928n));
    }

    public void fetchApiToken(final InterfaceC0873e<String> interfaceC0873e) throws Throwable {
        C19402T c19402t = C19402T.f62131a;
        String strConcat = "key_api_token_".concat(AppPermissionsTypeAdapter.CHROMECAST_APP);
        C19402T.f62131a.getClass();
        C7858c c7858c = C4087Y.f13770a;
        String str = (String) C4101g.m6222d(ExecutorC7857b.f26834b, new C19385K(strConcat, null));
        if (str != null && !str.isEmpty()) {
            interfaceC0873e.accept(str);
            return;
        }
        C0767v.m1394e();
        C4603e.m6901b(new C25777e(1, null), new Continuation<DeveloperToken>() { // from class: com.apple.android.music.player.mediarouter.cast.MusicTokenProvider.1
            @Override // kotlin.coroutines.Continuation
            public InterfaceC18310e getContext() {
                return C18311f.f58862a;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
                if (!(obj instanceof DeveloperToken)) {
                    Objects.toString(obj);
                    MusicTokenProvider.acceptSafely(interfaceC0873e, null);
                    return;
                }
                String token = ((DeveloperToken) obj).getToken();
                if (token.isEmpty()) {
                    MusicTokenProvider.acceptSafely(interfaceC0873e, null);
                } else {
                    C19402T.m25709f(AppPermissionsTypeAdapter.CHROMECAST_APP, token);
                    MusicTokenProvider.acceptSafely(interfaceC0873e, token);
                }
            }
        });
    }

    public AbstractC25927m<JSONObject> fetchCastBag(boolean z10) {
        return new C3747a(new C2735l0(this, z10));
    }

    public void fetchUserToken(String str, final InterfaceC0873e<String> interfaceC0873e) throws Throwable {
        ((C19494s) C0767v.m1394e().f65950p.getValue()).m25851d(new Continuation<String>() { // from class: com.apple.android.music.player.mediarouter.cast.MusicTokenProvider.2
            @Override // kotlin.coroutines.Continuation
            public InterfaceC18310e getContext() {
                return C18311f.f58862a;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
                if (obj instanceof String) {
                    MusicTokenProvider.acceptSafely(interfaceC0873e, (String) obj);
                } else {
                    Objects.toString(obj);
                    MusicTokenProvider.acceptSafely(interfaceC0873e, null);
                }
            }
        });
    }
}

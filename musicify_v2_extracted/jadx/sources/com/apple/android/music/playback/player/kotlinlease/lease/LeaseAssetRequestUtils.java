package com.apple.android.music.playback.player.kotlinlease.lease;

import D1.v;
import G4.C1135c;
import Gj.C1150b;
import Gj.w;
import android.util.Base64;
import com.apple.android.music.foothill.impl.e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.H;
import p242la.C5335f0;
import p400tb.c;
import p516zb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;", "", "<init>", "()V", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "response", "", "isRenewAction", "", "importSubKeyBagIfPresent", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V", "importKeyBagIfPresent", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V", "", "itemID", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "action", "Ltb/c;", "createRequestOperation", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;)Ltb/c;", "", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeaseAssetRequestUtils {
    public static final LeaseAssetRequestUtils INSTANCE = new LeaseAssetRequestUtils();
    private static final String TAG = "LeaseAssetRequestUtils";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LeaseAction.values().length];
            try {
                iArr[LeaseAction.Begin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LeaseAction.Renew.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LeaseAction.Download.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private LeaseAssetRequestUtils() {
    }

    public static final void importSubKeyBagIfPresent(LeasePlaybackResponse response, boolean isRenewAction) throws R8.b {
        String subKeyBag;
        l.g(response, "response");
        if (isRenewAction || (subKeyBag = response.getSubKeyBag()) == null || subKeyBag.length() == 0) {
            return;
        }
        byte[] bArrDecode = Base64.decode(subKeyBag, 0);
        int length = bArrDecode.length;
        v.e().h().f64311b.e(bArrDecode).size();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    public final c createRequestOperation(Long itemID, LeaseAction action) throws IOException {
        f fVar;
        S8.a aVarA;
        String strW;
        String str;
        String string;
        long j10;
        l.g(action, "action");
        Account accountActiveAccount = v.e().a().activeAccount();
        if (accountActiveAccount == null) {
            throw new IOException("Cannot retrieve active account");
        }
        long dsid = accountActiveAccount.getDsid();
        int i10 = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i10 == 1) {
            fVar = f.Begin;
        } else if (i10 == 2) {
            fVar = f.Renew;
        } else {
            if (i10 != 3) {
                throw new n();
            }
            fVar = f.Download;
        }
        c.a aVar = new c.a();
        aVar.e(Request.Method.POST);
        aVar.f76189a = "subDownload";
        aVar.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        Request.Builder builder = aVar.f76198j;
        builder.setConnectTimeout(4000);
        builder.setReadTimeout(4000);
        aVar.f76194f = true;
        aVar.f76193e = true;
        if (fVar == null) {
            fVar = f.Begin;
        }
        try {
            com.apple.android.music.foothill.impl.a aVar2 = v.e().h().f64312c;
            ADIInterface.f43113a.getClass();
            aVarA = aVar2.a(ADIInterface.f43118f);
        } catch (Exception unused) {
            aVarA = null;
        }
        Objects.toString(aVarA);
        if (aVarA != null) {
            byte[] bArr = aVarA.f19182a;
            e eVar = v.e().h().f64311b;
            fVar.getClass();
            int i11 = f.a.f87322a[fVar.ordinal()];
            if (i11 == 1 || i11 == 2) {
                ADIInterface.f43113a.getClass();
                j10 = ADIInterface.f43116d;
            } else {
                if (i11 != 3) {
                    throw new n();
                }
                ADIInterface.f43113a.getClass();
                j10 = ADIInterface.f43115c;
            }
            strW = w.w(com.apple.android.music.storeapi.bplist.e.b(eVar.j(dsid, bArr, (int) j10)));
            if (strW.length() == 0) {
                strW = null;
            }
        } else {
            strW = null;
        }
        Pair pair = new Pair("guid", C5335f0.z().a().a());
        String str2 = "";
        if (strW == null) {
            strW = "";
        }
        Pair pair2 = new Pair("sbsync", strW);
        fVar.getClass();
        int i12 = f.a.f87322a[fVar.ordinal()];
        if (i12 == 1) {
            str = "lease-start";
        } else if (i12 == 2) {
            str = "lease-download";
        } else {
            if (i12 != 3) {
                throw new n();
            }
            str = "lease-renew";
        }
        Pair pair3 = new Pair("action", str);
        if (itemID != null && (string = itemID.toString()) != null) {
            str2 = string;
        }
        LinkedHashMap linkedHashMapT = H.t(pair, pair2, pair3, new Pair("salableAdamId", str2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapT.entrySet()) {
            Object value = entry.getValue();
            String str3 = value instanceof String ? (String) value : null;
            if (str3 != null && str3.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String json = new Gson().toJson(linkedHashMap);
        l.d(json);
        return C1135c.d(json, C1150b.f5517b, "getBytes(...)", aVar);
    }

    public final void importKeyBagIfPresent(LeasePlaybackResponse response) {
        l.g(response, "response");
        String keyBag = response.getKeyBag();
        if (keyBag == null || keyBag.length() == 0) {
            return;
        }
        byte[] bArrDecode = Base64.decode(keyBag, 0);
        int length = bArrDecode.length;
        v.e().h().f64311b.d(bArrDecode);
    }
}

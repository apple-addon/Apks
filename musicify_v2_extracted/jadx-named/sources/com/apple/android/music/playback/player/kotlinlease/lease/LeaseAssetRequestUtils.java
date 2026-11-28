package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.C8537n;
import android.util.Base64;
import bi.C10056H;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.C15329e;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p067D1.C0767v;
import p134G4.C1521c;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p365R8.C5043b;
import p386S8.C5752a;
import p883tb.AbstractC23310c;
import p994zb.EnumC25778f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;", "", "<init>", "()V", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "response", "", "isRenewAction", "", "importSubKeyBagIfPresent", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V", "importKeyBagIfPresent", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V", "", "itemID", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "action", "Ltb/c;", "createRequestOperation", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;)Ltb/c;", "", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LeaseAssetRequestUtils {
    public static final LeaseAssetRequestUtils INSTANCE = new LeaseAssetRequestUtils();
    private static final String TAG = "LeaseAssetRequestUtils";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    public static final void importSubKeyBagIfPresent(LeasePlaybackResponse response, boolean isRenewAction) throws C5043b {
        String subKeyBag;
        C19981l.m26525g(response, "response");
        if (isRenewAction || (subKeyBag = response.getSubKeyBag()) == null || subKeyBag.length() == 0) {
            return;
        }
        byte[] bArrDecode = Base64.decode(subKeyBag, 0);
        int length = bArrDecode.length;
        C0767v.m1394e().m26796h().f65953b.m16350e(bArrDecode).size();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    public final AbstractC23310c createRequestOperation(Long itemID, LeaseAction action) throws IOException {
        EnumC25778f enumC25778f;
        C5752a c5752aM16337a;
        String strM2978w;
        String str;
        String string;
        long j10;
        C19981l.m26525g(action, "action");
        Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
        if (accountActiveAccount == null) {
            throw new IOException("Cannot retrieve active account");
        }
        long dsid = accountActiveAccount.getDsid();
        int i10 = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i10 == 1) {
            enumC25778f = EnumC25778f.Begin;
        } else if (i10 == 2) {
            enumC25778f = EnumC25778f.Renew;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            enumC25778f = EnumC25778f.Download;
        }
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        aVar.m29622e(Request.Method.POST);
        aVar.f77934a = "subDownload";
        aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        Request.Builder builder = aVar.f77943j;
        builder.setConnectTimeout(4000);
        builder.setReadTimeout(4000);
        aVar.f77939f = true;
        aVar.f77938e = true;
        if (enumC25778f == null) {
            enumC25778f = EnumC25778f.Begin;
        }
        try {
            C12379a c12379a = C0767v.m1394e().m26796h().f65954c;
            ADIInterface.f44327a.getClass();
            c5752aM16337a = c12379a.m16337a(ADIInterface.f44332f);
        } catch (Exception unused) {
            c5752aM16337a = null;
        }
        Objects.toString(c5752aM16337a);
        if (c5752aM16337a != null) {
            byte[] bArr = c5752aM16337a.f19429a;
            C12383e c12383e = C0767v.m1394e().m26796h().f65953b;
            enumC25778f.getClass();
            int i11 = EnumC25778f.a.f89268a[enumC25778f.ordinal()];
            if (i11 == 1 || i11 == 2) {
                ADIInterface.f44327a.getClass();
                j10 = ADIInterface.f44330d;
            } else {
                if (i11 != 3) {
                    throw new C8537n();
                }
                ADIInterface.f44327a.getClass();
                j10 = ADIInterface.f44329c;
            }
            strM2978w = C1732w.m2978w(C15329e.m19205b(c12383e.m16355j(dsid, bArr, (int) j10)));
            if (strM2978w.length() == 0) {
                strM2978w = null;
            }
        } else {
            strM2978w = null;
        }
        Pair pair = new Pair("guid", C20236f0.m26744z().m6894a().m16345a());
        String str2 = "";
        if (strM2978w == null) {
            strM2978w = "";
        }
        Pair pair2 = new Pair("sbsync", strM2978w);
        enumC25778f.getClass();
        int i12 = EnumC25778f.a.f89268a[enumC25778f.ordinal()];
        if (i12 == 1) {
            str = "lease-start";
        } else if (i12 == 2) {
            str = "lease-download";
        } else {
            if (i12 != 3) {
                throw new C8537n();
            }
            str = "lease-renew";
        }
        Pair pair3 = new Pair("action", str);
        if (itemID != null && (string = itemID.toString()) != null) {
            str2 = string;
        }
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, pair2, pair3, new Pair("salableAdamId", str2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapM14325t.entrySet()) {
            Object value = entry.getValue();
            String str3 = value instanceof String ? (String) value : null;
            if (str3 != null && str3.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String json = new Gson().toJson(linkedHashMap);
        C19981l.m26522d(json);
        return C1521c.m2624d(json, C1711b.f5563b, "getBytes(...)", aVar);
    }

    public final void importKeyBagIfPresent(LeasePlaybackResponse response) {
        C19981l.m26525g(response, "response");
        String keyBag = response.getKeyBag();
        if (keyBag == null || keyBag.length() == 0) {
            return;
        }
        byte[] bArrDecode = Base64.decode(keyBag, 0);
        int length = bArrDecode.length;
        C0767v.m1394e().m26796h().f65953b.m16349d(bArrDecode);
    }
}

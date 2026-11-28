package p992z8;

import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.mediasource.SinfExtractor;
import com.apple.android.music.playback.util.PurchaseAssetFileProcessor;
import com.apple.android.music.playback.util.SubscriptionAssetFileProcessor;
import com.google.android.exoplayer2.appleextersion.AppCryptoInfo;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p008A8.AbstractC0090a;
import p030B8.C0267c;
import p030B8.C0268d;
import p152H1.C1865a;
import p159H8.C1909b;
import p195J3.C2456G;
import p882ta.C23306b;

/* JADX INFO: renamed from: z8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25758d extends AbstractC0090a {

    /* JADX INFO: renamed from: y */
    public final C25755a f89213y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C25758d(C1909b c1909b, C25755a assetData, C25759e c25759e) {
        C19981l.m26525g(assetData, "assetData");
        InterfaceC25760f.e eVar = InterfaceC25760f.e.ASSET;
        String strValueOf = String.valueOf(assetData.f89192a);
        String str = assetData.f89198g;
        String str2 = str == null ? "" : str;
        String str3 = assetData.f89200i;
        String str4 = str3 == null ? "" : str3;
        String str5 = assetData.f89201j;
        super(eVar, c1909b, strValueOf, str2, str4, str5 == null ? "" : str5, c25759e);
        this.f89213y = assetData;
    }

    /* JADX INFO: renamed from: o */
    public static void m32181o(File file, C25755a c25755a) {
        Integer numValueOf;
        int iIntValue;
        byte[] bArr;
        byte[] sinf1;
        if (C19981l.m26521c(c25755a.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
            return;
        }
        int i10 = c25755a.f89194c;
        LinkedHashMap linkedHashMap = c25755a.f89196e;
        LinkedHashMap linkedHashMap2 = c25755a.f89195d;
        if (i10 != 3) {
            LinkedHashMap linkedHashMap3 = c25755a.f89197f;
            if (linkedHashMap3 != null && !linkedHashMap3.isEmpty()) {
                new PurchaseAssetFileProcessor(file).processAsset(linkedHashMap3, linkedHashMap2);
                return;
            } else {
                if (linkedHashMap2.isEmpty() || !linkedHashMap.isEmpty()) {
                    return;
                }
                new SubscriptionAssetFileProcessor(file).processAsset(linkedHashMap2, linkedHashMap);
                return;
            }
        }
        new SubscriptionAssetFileProcessor(file).processAsset(linkedHashMap2, linkedHashMap);
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo();
        new SinfExtractor(file).extractSinfs(mediaAssetInfo);
        Iterator it = linkedHashMap2.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) ((Map.Entry) it2.next()).getKey()).intValue();
                    byte[] bArr2 = (byte[]) linkedHashMap.get(Integer.valueOf(iIntValue2));
                    byte[] sinf2 = mediaAssetInfo.getSinf2(iIntValue2);
                    if (!Arrays.equals(bArr2, sinf2)) {
                        String str = c25755a.f89193b;
                        String str2 = c25755a.f89198g;
                        Integer numValueOf2 = bArr2 != null ? Integer.valueOf(bArr2.length) : null;
                        numValueOf = sinf2 != null ? Integer.valueOf(sinf2.length) : null;
                        StringBuilder sbM226b = C0087m.m226b("adamId: ", str, " url: ", str2, " inSinf2Size: ");
                        sbM226b.append(numValueOf2);
                        sbM226b.append(" outSinf2Size: ");
                        sbM226b.append(numValueOf);
                        throw new C0268d(sbM226b.toString());
                    }
                }
                Iterator it3 = linkedHashMap2.keySet().iterator();
                while (it3.hasNext()) {
                    int iIntValue3 = ((Number) it3.next()).intValue();
                    try {
                        C23306b c23306b = new C23306b(0);
                        AppCryptoInfo appCryptoInfo = new AppCryptoInfo();
                        appCryptoInfo.data1 = mediaAssetInfo.getSinf1(iIntValue3);
                        appCryptoInfo.data2 = mediaAssetInfo.getSinf2(iIntValue3);
                        appCryptoInfo.protectionType = 3;
                        c23306b.createDecryptoProxy(appCryptoInfo);
                        c23306b.destroyDecryptoProxy();
                    } catch (Exception e10) {
                        e10.getMessage();
                        String str3 = c25755a.f89193b;
                        String str4 = c25755a.f89198g;
                        byte[] sinf3 = mediaAssetInfo.getSinf1(iIntValue3);
                        Integer numValueOf3 = sinf3 != null ? Integer.valueOf(sinf3.length) : null;
                        byte[] sinf4 = mediaAssetInfo.getSinf2(iIntValue3);
                        numValueOf = sinf4 != null ? Integer.valueOf(sinf4.length) : null;
                        String message = e10.getMessage();
                        StringBuilder sbM3869c = C2456G.m3869c("adamId: ", iIntValue3, str3, " trackId: ", " url: ");
                        sbM3869c.append(str4);
                        sbM3869c.append(" sinf1: ");
                        sbM3869c.append(numValueOf3);
                        sbM3869c.append(" sinf2: ");
                        sbM3869c.append(numValueOf);
                        sbM3869c.append(" msg: ");
                        sbM3869c.append(message);
                        String msg = sbM3869c.toString();
                        C19981l.m26525g(msg, "msg");
                        throw new C0267c(msg);
                    }
                }
                return;
            }
            iIntValue = ((Number) ((Map.Entry) it.next()).getKey()).intValue();
            bArr = (byte[]) linkedHashMap2.get(Integer.valueOf(iIntValue));
            sinf1 = mediaAssetInfo.getSinf1(iIntValue);
        } while (Arrays.equals(bArr, sinf1));
        String str5 = c25755a.f89193b;
        String str6 = c25755a.f89198g;
        Integer numValueOf4 = bArr != null ? Integer.valueOf(bArr.length) : null;
        numValueOf = sinf1 != null ? Integer.valueOf(sinf1.length) : null;
        StringBuilder sbM3869c2 = C2456G.m3869c("adamId: ", iIntValue, str5, " trackId: ", " url: ");
        sbM3869c2.append(str6);
        sbM3869c2.append(" inSinf1Size: ");
        sbM3869c2.append(numValueOf4);
        sbM3869c2.append(" outSinf1Size: ");
        sbM3869c2.append(numValueOf);
        throw new C0268d(sbM3869c2.toString());
    }

    @Override // p008A8.AbstractC0090a, p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: d */
    public final long mo232d() {
        String str = this.f319b.f6236e;
        C25755a c25755a = this.f89213y;
        long j10 = c25755a.f89199h;
        String str2 = c25755a.f89202k;
        File file = new File(this.f323f + File.separator + this.f322e);
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: e */
    public final long mo32182e() {
        return this.f89213y.f89199h;
    }

    @Override // p992z8.InterfaceC25760f
    /* JADX INFO: renamed from: h */
    public final String mo32183h() {
        return this.f89213y.f89202k;
    }

    @Override // p008A8.AbstractC0090a
    /* JADX INFO: renamed from: j */
    public final void mo237j(File file, String reason) {
        C19981l.m26525g(reason, "reason");
        C25755a c25755a = this.f89213y;
        if (C19981l.m26521c(c25755a.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
            C1865a.m3092h(new File(c25755a.f89201j));
        } else {
            C1865a.m3092h(file);
        }
    }
}

package p514z8;

import A6.m;
import A8.a;
import B8.c;
import H8.b;
import J3.G;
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
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a f87267y;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(b bVar, a assetData, e eVar) {
        l.g(assetData, "assetData");
        f.e eVar2 = f.e.ASSET;
        String strValueOf = String.valueOf(assetData.f87247a);
        String str = assetData.f87253g;
        String str2 = str == null ? "" : str;
        String str3 = assetData.f87255i;
        String str4 = str3 == null ? "" : str3;
        String str5 = assetData.f87256j;
        super(eVar2, bVar, strValueOf, str2, str4, str5 == null ? "" : str5, eVar);
        this.f87267y = assetData;
    }

    public static void o(File file, a aVar) {
        Integer numValueOf;
        int iIntValue;
        byte[] bArr;
        byte[] sinf1;
        if (l.c(aVar.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
            return;
        }
        int i10 = aVar.f87249c;
        LinkedHashMap linkedHashMap = aVar.f87251e;
        LinkedHashMap linkedHashMap2 = aVar.f87250d;
        if (i10 != 3) {
            LinkedHashMap linkedHashMap3 = aVar.f87252f;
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
                        String str = aVar.f87248b;
                        String str2 = aVar.f87253g;
                        Integer numValueOf2 = bArr2 != null ? Integer.valueOf(bArr2.length) : null;
                        numValueOf = sinf2 != null ? Integer.valueOf(sinf2.length) : null;
                        StringBuilder sbB = m.b("adamId: ", str, " url: ", str2, " inSinf2Size: ");
                        sbB.append(numValueOf2);
                        sbB.append(" outSinf2Size: ");
                        sbB.append(numValueOf);
                        throw new B8.d(sbB.toString());
                    }
                }
                Iterator it3 = linkedHashMap2.keySet().iterator();
                while (it3.hasNext()) {
                    int iIntValue3 = ((Number) it3.next()).intValue();
                    try {
                        p399ta.b bVar = new p399ta.b(0);
                        AppCryptoInfo appCryptoInfo = new AppCryptoInfo();
                        appCryptoInfo.data1 = mediaAssetInfo.getSinf1(iIntValue3);
                        appCryptoInfo.data2 = mediaAssetInfo.getSinf2(iIntValue3);
                        appCryptoInfo.protectionType = 3;
                        bVar.createDecryptoProxy(appCryptoInfo);
                        bVar.destroyDecryptoProxy();
                    } catch (Exception e10) {
                        e10.getMessage();
                        String str3 = aVar.f87248b;
                        String str4 = aVar.f87253g;
                        byte[] sinf3 = mediaAssetInfo.getSinf1(iIntValue3);
                        Integer numValueOf3 = sinf3 != null ? Integer.valueOf(sinf3.length) : null;
                        byte[] sinf4 = mediaAssetInfo.getSinf2(iIntValue3);
                        numValueOf = sinf4 != null ? Integer.valueOf(sinf4.length) : null;
                        String message = e10.getMessage();
                        StringBuilder sbC = G.c("adamId: ", iIntValue3, str3, " trackId: ", " url: ");
                        sbC.append(str4);
                        sbC.append(" sinf1: ");
                        sbC.append(numValueOf3);
                        sbC.append(" sinf2: ");
                        sbC.append(numValueOf);
                        sbC.append(" msg: ");
                        sbC.append(message);
                        String msg = sbC.toString();
                        l.g(msg, "msg");
                        throw new c(msg);
                    }
                }
                return;
            }
            iIntValue = ((Number) ((Map.Entry) it.next()).getKey()).intValue();
            bArr = (byte[]) linkedHashMap2.get(Integer.valueOf(iIntValue));
            sinf1 = mediaAssetInfo.getSinf1(iIntValue);
        } while (Arrays.equals(bArr, sinf1));
        String str5 = aVar.f87248b;
        String str6 = aVar.f87253g;
        Integer numValueOf4 = bArr != null ? Integer.valueOf(bArr.length) : null;
        numValueOf = sinf1 != null ? Integer.valueOf(sinf1.length) : null;
        StringBuilder sbC2 = G.c("adamId: ", iIntValue, str5, " trackId: ", " url: ");
        sbC2.append(str6);
        sbC2.append(" inSinf1Size: ");
        sbC2.append(numValueOf4);
        sbC2.append(" outSinf1Size: ");
        sbC2.append(numValueOf);
        throw new B8.d(sbC2.toString());
    }

    @Override // A8.a, p514z8.f
    public final long d() {
        String str = this.f356b.f6183e;
        a aVar = this.f87267y;
        long j10 = aVar.f87254h;
        String str2 = aVar.f87257k;
        File file = new File(this.f360f + File.separator + this.f359e);
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    @Override // p514z8.f
    public final long e() {
        return this.f87267y.f87254h;
    }

    @Override // p514z8.f
    public final String h() {
        return this.f87267y.f87257k;
    }

    @Override // A8.a
    public final void j(File file, String reason) {
        l.g(reason, "reason");
        a aVar = this.f87267y;
        if (l.c(aVar.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
            H1.a.h(new File(aVar.f87256j));
        } else {
            H1.a.h(file);
        }
    }
}

package F8;

import Gj.w;
import H.C1151a;
import J3.B;
import Nj.C0;
import Nj.C1699g;
import Nj.K;
import Nj.Y;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.player.mediasource.PurchaseAsset;
import com.apple.android.music.playback.player.mediasource.PurchaseItem;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.v;
import p202ja.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<z8.f.e, p514z8.e> f4049a = H.t(new Pair(z8.f.e.ARTWORK, new p514z8.e(6)), new Pair(z8.f.e.ASSET, new p514z8.b()));

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4050a;

        static {
            int[] iArr = new int[PurchaseResponse.ErrorCode.values().length];
            try {
                iArr[PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PurchaseResponse.ErrorCode.PLATFORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4050a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0336  */
    /* JADX WARN: Code duplicated, block: B:104:0x033b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x033d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0348  */
    /* JADX WARN: Code duplicated, block: B:110:0x034f  */
    /* JADX WARN: Code duplicated, block: B:114:0x037f  */
    /* JADX WARN: Code duplicated, block: B:120:0x03a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:124:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:128:0x03da  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:136:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:141:0x040a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0411  */
    /* JADX WARN: Code duplicated, block: B:145:0x0437  */
    /* JADX WARN: Code duplicated, block: B:146:0x043f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0447  */
    /* JADX WARN: Code duplicated, block: B:151:0x0462  */
    /* JADX WARN: Code duplicated, block: B:152:0x046c  */
    /* JADX WARN: Code duplicated, block: B:153:0x046d  */
    /* JADX WARN: Code duplicated, block: B:157:0x049d  */
    /* JADX WARN: Code duplicated, block: B:160:0x04be  */
    /* JADX WARN: Code duplicated, block: B:163:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:166:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:168:0x0501 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0503  */
    /* JADX WARN: Code duplicated, block: B:170:0x050b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0521  */
    /* JADX WARN: Code duplicated, block: B:174:0x0537  */
    /* JADX WARN: Code duplicated, block: B:175:0x053d  */
    /* JADX WARN: Code duplicated, block: B:178:0x054c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0557  */
    /* JADX WARN: Code duplicated, block: B:182:0x055a  */
    /* JADX WARN: Code duplicated, block: B:183:0x056e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0580  */
    /* JADX WARN: Code duplicated, block: B:189:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:192:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:194:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:199:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:202:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:205:0x060b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0615  */
    /* JADX WARN: Code duplicated, block: B:208:0x061c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0621  */
    /* JADX WARN: Code duplicated, block: B:214:0x062f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0676  */
    /* JADX WARN: Code duplicated, block: B:221:0x0679  */
    /* JADX WARN: Code duplicated, block: B:223:0x067d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0680  */
    /* JADX WARN: Code duplicated, block: B:227:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x03be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0175  */
    /* JADX WARN: Code duplicated, block: B:41:0x0185  */
    /* JADX WARN: Code duplicated, block: B:43:0x018d  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:61:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x023e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0253  */
    /* JADX WARN: Code duplicated, block: B:67:0x0262  */
    /* JADX WARN: Code duplicated, block: B:69:0x0265  */
    /* JADX WARN: Code duplicated, block: B:70:0x027d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0295  */
    /* JADX WARN: Code duplicated, block: B:73:0x0298  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:76:0x02da  */
    /* JADX WARN: Code duplicated, block: B:78:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0300  */
    /* JADX WARN: Code duplicated, block: B:83:0x0304  */
    /* JADX WARN: Code duplicated, block: B:84:0x0309  */
    /* JADX WARN: Code duplicated, block: B:87:0x0316  */
    /* JADX WARN: Code duplicated, block: B:88:0x0319  */
    /* JADX WARN: Code duplicated, block: B:91:0x031f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0323  */
    /* JADX WARN: Code duplicated, block: B:95:0x0326  */
    /* JADX WARN: Code duplicated, block: B:96:0x0329  */
    /* JADX WARN: Code duplicated, block: B:99:0x0331  */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x049d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:182:0x055a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:183:0x056e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0580, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9, types: [T, java.lang.String] */
    public static final Object a(b bVar, DownloadService downloadService, H8.b bVar2, p379s8.a aVar, p418u8.c cVar, p150gi.c cVar2) throws Throwable {
        d dVar;
        p514z8.a aVar2;
        b bVar3;
        File fileB;
        p418u8.b bVar4;
        Object obj;
        B8.e eVar;
        Context context;
        Context context2;
        b bVar5;
        p514z8.a aVar3;
        H8.b bVar6;
        p418u8.b bVar7;
        B8.e eVar2;
        p514z8.a aVar4;
        b bVar8;
        String path;
        String downloadParams;
        String str;
        b bVar9;
        Object objF;
        H8.b bVar10;
        p418u8.b bVar11;
        String str2;
        String str3;
        B8.e eVar3;
        b bVar12;
        String str4;
        String downloadParams2;
        String str5;
        PurchaseResponse purchaseResponse;
        PurchaseResponse.StoreErrorCondition storeErrorCondition;
        String str6;
        String str7;
        d dVar2;
        Object obj2;
        String str8;
        List<PurchaseItem> listItems;
        PurchaseItem purchaseItem;
        List<PurchaseAsset> listAssets;
        int size;
        p514z8.e eVar4;
        p514z8.b bVar13;
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        int length;
        int i10;
        String[] strArr4;
        int i11;
        String str9;
        String str10;
        String str11;
        String str12;
        int i12;
        List<PurchaseAsset> list;
        p514z8.a aVar5;
        p418u8.a aVarA;
        p418u8.e eVar5;
        F f10;
        ?? D10;
        p102ec.b bVar14;
        String str13;
        String str14;
        String str15;
        p514z8.a aVar6;
        PurchaseAsset purchaseAsset;
        PurchaseAsset purchaseAsset2;
        String str16;
        int i13;
        PurchaseAsset purchaseAsset3;
        boolean zC;
        long j10;
        String str17;
        Object obj3;
        k kVar;
        p514z8.a aVar7;
        p418u8.b bVar15;
        B8.e eVar6;
        H8.b bVar16;
        b bVar17;
        int i14;
        h hVar;
        b bVar18;
        p514z8.a aVar8;
        p418u8.b bVar19;
        B8.e eVar7;
        H8.b bVar20;
        int i15;
        long j11;
        h hVar2;
        com.apple.android.music.download.g gVar;
        boolean zB;
        Object objF2;
        b bVar21;
        int i16;
        p418u8.a aVarA2;
        p418u8.d dVar3;
        Long l;
        p494y8.b bVar22;
        H8.b bVar23 = bVar2;
        if (cVar2 instanceof d) {
            dVar = (d) cVar2;
            int i17 = dVar.f4075y;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                dVar.f4075y = i17 - Integer.MIN_VALUE;
            } else {
                dVar = new d(bVar, cVar2);
            }
        } else {
            dVar = new d(bVar, cVar2);
        }
        Object objB = dVar.l;
        Object obj4 = p129fi.a.COROUTINE_SUSPENDED;
        switch (dVar.f4075y) {
            case 0:
                r.b(objB);
                aVar2 = new p514z8.a();
                long j12 = bVar23.f6179a;
                File fileB2 = com.apple.android.music.download.a.b(downloadService);
                J j13 = J.f60481a;
                dVar.f4064a = bVar;
                dVar.f4065b = downloadService;
                dVar.f4066c = bVar23;
                dVar.f4067d = aVar;
                dVar.f4068e = cVar;
                dVar.f4069f = aVar2;
                dVar.f4070g = fileB2;
                dVar.f4075y = 1;
                Object objB2 = j13.b(dVar);
                if (objB2 != obj4) {
                    bVar3 = bVar;
                    fileB = fileB2;
                    bVar4 = cVar;
                    obj = objB2;
                    eVar = aVar;
                    context = downloadService;
                    com.apple.android.music.download.g gVar2 = (com.apple.android.music.download.g) obj;
                    Objects.toString(fileB);
                    if (fileB == null || gVar2 != com.apple.android.music.download.g.SDCARD || p379s8.j.h()) {
                        context2 = context;
                        bVar5 = bVar3;
                        aVar3 = aVar2;
                        if (fileB == null) {
                            eVar.a(new F8.a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                            aVar3.a(h.STORE_ERROR);
                            return aVar3;
                        }
                        path = fileB.getPath();
                        if (bVar23.f6181c == 1 || (downloadParams2 = bVar23.getDownloadParams()) == null || downloadParams2.length() == 0) {
                            downloadParams = null;
                        } else {
                            downloadParams = bVar23.getDownloadParams();
                        }
                        bVar5.getClass();
                        if (c(bVar23)) {
                            str = "V";
                        } else {
                            str = "S";
                        }
                        String str18 = str;
                        Xj.c cVar3 = Y.f13596a;
                        Xj.b bVar24 = Xj.b.f26480b;
                        e eVar8 = new e(bVar5, bVar23, str18, downloadParams, null);
                        bVar9 = bVar5;
                        dVar.f4064a = bVar9;
                        dVar.f4065b = context2;
                        dVar.f4066c = bVar23;
                        dVar.f4067d = eVar;
                        dVar.f4068e = bVar4;
                        dVar.f4069f = aVar3;
                        dVar.f4070g = path;
                        dVar.f4071h = "";
                        dVar.f4072j = "";
                        dVar.f4073k = "";
                        dVar.f4075y = 3;
                        objF = C1699g.f(bVar24, eVar8, dVar);
                        if (objF != obj4) {
                            bVar10 = bVar23;
                            bVar11 = bVar4;
                            str2 = "";
                            str3 = str2;
                            eVar3 = eVar;
                            bVar12 = bVar9;
                            objB = objF;
                            str4 = str3;
                            str5 = path;
                            purchaseResponse = (PurchaseResponse) objB;
                            storeErrorCondition = purchaseResponse.get_error();
                            if (storeErrorCondition == null) {
                                str6 = str4;
                                str7 = str2;
                                dVar2 = dVar;
                                obj2 = obj4;
                                str8 = str3;
                                listItems = purchaseResponse.items();
                                if (listItems.isEmpty()) {
                                    StringBuilder sbG = C1151a.g(bVar10.f6179a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                                    sbG.append(bVar10.f6180b);
                                    sbG.append(" ");
                                    K.c(Log.e("DownloadFactoryImpl", sbG.toString()));
                                } else {
                                    purchaseItem = (PurchaseItem) v.d0(listItems);
                                    if (purchaseItem != null) {
                                        listAssets = purchaseItem.assets();
                                    } else {
                                        listAssets = null;
                                    }
                                    if (listAssets != null) {
                                        size = listAssets.size();
                                    } else {
                                        size = 0;
                                    }
                                    eVar4 = bVar12.f4049a.get(z8.f.e.ASSET);
                                    if (eVar4 instanceof p514z8.b) {
                                        bVar13 = (p514z8.b) eVar4;
                                    } else {
                                        bVar13 = null;
                                    }
                                    strArr = p514z8.c.f87265b;
                                    if (bVar13 != null || (strArr2 = bVar13.f87263e) == null) {
                                        strArr2 = strArr;
                                    }
                                    if (bVar13 != null) {
                                        strArr3 = bVar13.f87262d;
                                    } else {
                                        strArr3 = p514z8.c.f87266c;
                                    }
                                    if (c(bVar10)) {
                                        strArr2 = strArr3;
                                    }
                                    length = strArr2.length;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 < length) {
                                            str16 = strArr2[i10];
                                            i13 = 0;
                                            while (true) {
                                                if (i13 < size) {
                                                    if (listAssets != null) {
                                                        purchaseAsset3 = listAssets.get(i13);
                                                    } else {
                                                        purchaseAsset3 = null;
                                                    }
                                                    i11 = 0;
                                                    int i18 = length;
                                                    if (purchaseAsset3 != null) {
                                                        strArr4 = strArr;
                                                        if (w.y(str16, purchaseAsset3.flavor(), true)) {
                                                            d(aVar3, purchaseAsset3);
                                                            aVar3.f87257k = purchaseAsset3.flavor();
                                                            aVar3.f87248b = String.valueOf(purchaseAsset3.get_itemId());
                                                            str11 = purchaseAsset3.get_hlsKeyServerProtocolType();
                                                            str10 = purchaseAsset3.get_hlsKeyServerUrl();
                                                            str9 = purchaseAsset3.get_hlsKeyCertUrl();
                                                        }
                                                    } else {
                                                        strArr4 = strArr;
                                                    }
                                                    i13++;
                                                    strArr = strArr4;
                                                    length = i18;
                                                } else {
                                                    i10++;
                                                }
                                            }
                                        } else {
                                            strArr4 = strArr;
                                            i11 = 0;
                                            str9 = str6;
                                            str10 = str7;
                                            str11 = str8;
                                        }
                                    }
                                    str12 = strArr4[i11];
                                    i12 = i11;
                                    while (true) {
                                        if (i12 < size) {
                                            if (listAssets != null) {
                                                purchaseAsset2 = listAssets.get(i12);
                                            } else {
                                                purchaseAsset2 = null;
                                            }
                                            if (purchaseAsset2 != null) {
                                                list = listAssets;
                                                if (w.y(str12, purchaseAsset2.flavor(), true)) {
                                                    aVar5 = new p514z8.a();
                                                    d(aVar5, purchaseAsset2);
                                                    aVar5.f87257k = purchaseAsset2.flavor();
                                                    aVar5.f87248b = String.valueOf(purchaseAsset2.get_itemId());
                                                }
                                            } else {
                                                list = listAssets;
                                            }
                                            i12++;
                                            listAssets = list;
                                        } else {
                                            list = listAssets;
                                            aVar5 = null;
                                        }
                                    }
                                    if (!l.c(aVar3.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) && aVar3.f87253g == null) {
                                        if (list != null) {
                                            purchaseAsset = (PurchaseAsset) v.d0(list);
                                        } else {
                                            purchaseAsset = null;
                                        }
                                        if (purchaseAsset != null) {
                                            d(aVar3, purchaseAsset);
                                            aVar3.f87257k = purchaseAsset.flavor();
                                        }
                                    }
                                    if (bVar11 != null) {
                                        aVarA = bVar11.a(p418u8.a.EnumC0835a.NETWORK);
                                    } else {
                                        aVarA = null;
                                    }
                                    eVar5 = (p418u8.e) aVarA;
                                    f10 = new F();
                                    p144gc.d.d().getClass();
                                    D10 = ((p262mb.b) p262mb.a.f()).d(context2);
                                    f10.f62969a = D10;
                                    if (D10.equalsIgnoreCase("wifi")) {
                                        T element = f10.f62969a;
                                        l.f(element, "element");
                                    } else {
                                        bVar14 = p102ec.b.INSTANCE;
                                        if (bVar14.p()) {
                                            Eh.b.a(bVar14.q().j(new f(f10), Fh.a.f4432e));
                                        }
                                        T element2 = f10.f62969a;
                                        l.f(element2, "element");
                                    }
                                    if (eVar5 != null) {
                                        throw null;
                                    }
                                    Unit unit = Unit.f62964a;
                                    str13 = str9;
                                    str14 = str10;
                                    str15 = str11;
                                    aVar6 = aVar5;
                                }
                                bVar12.getClass();
                                zC = c(bVar10);
                                j10 = bVar10.f6180b;
                                if (zC) {
                                    aVar3.f87255i = j10 + ".m4v";
                                }
                                aVar3.f87247a = String.valueOf(j10);
                                if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                    l.d(str5);
                                    p514z8.a aVar9 = aVar3;
                                    kVar = new k(str5, str14, str13, str15, aVar9);
                                    str17 = str5;
                                    aVar7 = aVar9;
                                    dVar = dVar2;
                                    dVar.f4064a = bVar12;
                                    dVar.f4065b = bVar10;
                                    dVar.f4066c = eVar3;
                                    dVar.f4067d = bVar11;
                                    dVar.f4068e = aVar7;
                                    dVar.f4069f = aVar6;
                                    dVar.f4070g = str17;
                                    dVar.f4071h = kVar;
                                    dVar.f4072j = null;
                                    dVar.f4073k = null;
                                    dVar.f4075y = 4;
                                    obj3 = obj2;
                                    if (kVar.k(dVar) == obj3) {
                                        return obj3;
                                    }
                                    bVar15 = bVar11;
                                    eVar6 = eVar3;
                                    bVar16 = bVar10;
                                    bVar17 = bVar12;
                                    hVar2 = kVar.f4101g;
                                    if (hVar2 == null) {
                                        bVar12 = bVar17;
                                        bVar10 = bVar16;
                                        eVar3 = eVar6;
                                        bVar11 = bVar15;
                                        aVar3 = aVar7;
                                    } else {
                                        if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                            eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                            aVar7.getClass();
                                            aVar7.f87258m = hVar2;
                                            return aVar7;
                                        }
                                        if (aVar6 == null) {
                                            eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                            aVar7.a(h.STORE_ERROR);
                                            return aVar7;
                                        }
                                        long j14 = bVar16.f6179a;
                                        bVar12 = bVar17;
                                        bVar10 = bVar16;
                                        eVar3 = eVar6;
                                        bVar11 = bVar15;
                                        aVar3 = aVar6;
                                    }
                                } else {
                                    str17 = str5;
                                    obj3 = obj2;
                                    dVar = dVar2;
                                }
                                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                    aVar3.f87256j = str17;
                                    i15 = bVar10.f6181c;
                                    j11 = bVar10.f6180b;
                                    if (i15 == 1) {
                                        aVar3.f87255i = j11 + "_HQ.m4a";
                                    } else if (i15 != 2) {
                                        aVar3.f87255i = j11 + "_HQ.m4p";
                                    } else {
                                        aVar3.f87255i = j11 + "_HQ.m4a";
                                    }
                                    aVar3.l = AudioQuality.HIGH_QUALITY;
                                }
                                J j15 = J.f60481a;
                                dVar.f4064a = bVar12;
                                dVar.f4065b = bVar10;
                                dVar.f4066c = eVar3;
                                dVar.f4067d = bVar11;
                                dVar.f4068e = aVar3;
                                dVar.f4069f = null;
                                dVar.f4070g = null;
                                dVar.f4071h = null;
                                dVar.f4072j = null;
                                dVar.f4073k = null;
                                dVar.f4075y = 5;
                                objB = j15.b(dVar);
                                if (objB == obj3) {
                                    return obj3;
                                }
                                bVar18 = bVar12;
                                aVar8 = aVar3;
                                bVar19 = bVar11;
                                eVar7 = eVar3;
                                bVar20 = bVar10;
                                gVar = (com.apple.android.music.download.g) objB;
                                Objects.toString(gVar);
                                long j16 = aVar8.f87254h;
                                bVar18.getClass();
                                zB = b(bVar19, j16);
                                if (!zB) {
                                    Objects.toString(gVar);
                                    p379s8.j.h();
                                    if (gVar == com.apple.android.music.download.g.SDCARD && !p379s8.j.h()) {
                                        dVar.f4064a = bVar18;
                                        dVar.f4065b = bVar20;
                                        dVar.f4066c = eVar7;
                                        dVar.f4067d = bVar19;
                                        dVar.f4068e = aVar8;
                                        dVar.f4075y = 6;
                                        objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                                        if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                            objF2 = Unit.f62964a;
                                        }
                                        if (objF2 == obj3) {
                                            return obj3;
                                        }
                                        bVar21 = bVar18;
                                        long j17 = aVar8.f87254h;
                                        bVar21.getClass();
                                        zB = b(bVar19, j17);
                                    }
                                    if (!zB) {
                                        aVar8.f87253g = null;
                                        aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                                        if (bVar19 != null) {
                                            aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                                        } else {
                                            aVarA2 = null;
                                        }
                                        dVar3 = (p418u8.d) aVarA2;
                                        if (dVar3 != null || (bVar22 = dVar3.f76502b) == null) {
                                            l = null;
                                        } else {
                                            l = new Long(bVar22.a());
                                        }
                                        long j18 = bVar20.f6179a;
                                        eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                                        return aVar8;
                                    }
                                }
                                i16 = bVar20.f6181c;
                                if (i16 == 1) {
                                    aVar8.f87249c = 1;
                                    return aVar8;
                                }
                                if (i16 != 2) {
                                    aVar8.f87249c = 3;
                                    return aVar8;
                                }
                                aVar8.f87249c = 2;
                                return aVar8;
                            }
                            str6 = str4;
                            str7 = str2;
                            PurchaseResponse.ErrorCode code = storeErrorCondition.getCode();
                            obj2 = obj4;
                            str8 = str3;
                            long extErrorCode = storeErrorCondition.getExtErrorCode();
                            String description = storeErrorCondition.getDescription();
                            dVar2 = dVar;
                            StringBuilder sb2 = new StringBuilder("storeErrCode: ");
                            sb2.append(code);
                            sb2.append(" extErrCode: ");
                            sb2.append(extErrorCode);
                            eVar3.a(new F8.a(B.a(sb2, " msg: ", description)));
                            if (purchaseResponse.get_cancelsPurchaseBatch()) {
                                aVar3.a(h.CANCEL_BATCH);
                                long j19 = bVar10.f6179a;
                                PurchaseResponse.ErrorCode code2 = storeErrorCondition.getCode();
                                storeErrorCondition.getExtErrorCode();
                                storeErrorCondition.getDescription();
                                Objects.toString(code2);
                                return aVar3;
                            }
                            i14 = a.f4050a[storeErrorCondition.getCode().ordinal()];
                            if (i14 == 1) {
                                aVar3.a(h.STORE_ERROR);
                                aVar3.f87259n = storeErrorCondition.getCode();
                                long j20 = bVar10.f6179a;
                                String description2 = storeErrorCondition.getDescription();
                                StringBuilder sbG2 = C1151a.g(j20, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                                sbG2.append(bVar10.f6180b);
                                sbG2.append(" name: ");
                                sbG2.append(bVar10.f6183e);
                                sbG2.append(" msg: ");
                                sbG2.append(description2);
                                K.c(Log.e("DownloadFactoryImpl", sbG2.toString()));
                            } else if (i14 != 2) {
                                long j21 = bVar10.f6179a;
                                PurchaseResponse.ErrorCode code3 = storeErrorCondition.getCode();
                                storeErrorCondition.getExtErrorCode();
                                storeErrorCondition.getDescription();
                                Objects.toString(code3);
                                aVar3.a(h.RETRY_ITEM);
                                Unit unit2 = Unit.f62964a;
                            } else {
                                storeErrorCondition.getExtErrorCode();
                                long j22 = bVar10.f6179a;
                                storeErrorCondition.getDescription();
                                bVar12.getClass();
                                p144gc.d.d().getClass();
                                if (p144gc.d.f(context2)) {
                                    hVar = h.RETRY_ITEM;
                                } else {
                                    hVar = h.IGNORE;
                                }
                                aVar3.a(hVar);
                                Unit unit3 = Unit.f62964a;
                            }
                            str13 = str6;
                            str14 = str7;
                            str15 = str8;
                            aVar6 = null;
                            bVar12.getClass();
                            zC = c(bVar10);
                            j10 = bVar10.f6180b;
                            if (zC) {
                                aVar3.f87255i = j10 + ".m4v";
                            }
                            aVar3.f87247a = String.valueOf(j10);
                            if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                l.d(str5);
                                p514z8.a aVar10 = aVar3;
                                kVar = new k(str5, str14, str13, str15, aVar10);
                                str17 = str5;
                                aVar7 = aVar10;
                                dVar = dVar2;
                                dVar.f4064a = bVar12;
                                dVar.f4065b = bVar10;
                                dVar.f4066c = eVar3;
                                dVar.f4067d = bVar11;
                                dVar.f4068e = aVar7;
                                dVar.f4069f = aVar6;
                                dVar.f4070g = str17;
                                dVar.f4071h = kVar;
                                dVar.f4072j = null;
                                dVar.f4073k = null;
                                dVar.f4075y = 4;
                                obj3 = obj2;
                                if (kVar.k(dVar) == obj3) {
                                    return obj3;
                                }
                                bVar15 = bVar11;
                                eVar6 = eVar3;
                                bVar16 = bVar10;
                                bVar17 = bVar12;
                                hVar2 = kVar.f4101g;
                                if (hVar2 == null) {
                                    bVar12 = bVar17;
                                    bVar10 = bVar16;
                                    eVar3 = eVar6;
                                    bVar11 = bVar15;
                                    aVar3 = aVar7;
                                } else {
                                    if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                        eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                        aVar7.getClass();
                                        aVar7.f87258m = hVar2;
                                        return aVar7;
                                    }
                                    if (aVar6 == null) {
                                        eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                        aVar7.a(h.STORE_ERROR);
                                        return aVar7;
                                    }
                                    long j110 = bVar16.f6179a;
                                    bVar12 = bVar17;
                                    bVar10 = bVar16;
                                    eVar3 = eVar6;
                                    bVar11 = bVar15;
                                    aVar3 = aVar6;
                                }
                            } else {
                                str17 = str5;
                                obj3 = obj2;
                                dVar = dVar2;
                            }
                            if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                aVar3.f87256j = str17;
                                i15 = bVar10.f6181c;
                                j11 = bVar10.f6180b;
                                if (i15 == 1) {
                                    aVar3.f87255i = j11 + "_HQ.m4a";
                                } else if (i15 != 2) {
                                    aVar3.f87255i = j11 + "_HQ.m4p";
                                } else {
                                    aVar3.f87255i = j11 + "_HQ.m4a";
                                }
                                aVar3.l = AudioQuality.HIGH_QUALITY;
                            }
                            J j111 = J.f60481a;
                            dVar.f4064a = bVar12;
                            dVar.f4065b = bVar10;
                            dVar.f4066c = eVar3;
                            dVar.f4067d = bVar11;
                            dVar.f4068e = aVar3;
                            dVar.f4069f = null;
                            dVar.f4070g = null;
                            dVar.f4071h = null;
                            dVar.f4072j = null;
                            dVar.f4073k = null;
                            dVar.f4075y = 5;
                            objB = j111.b(dVar);
                            if (objB == obj3) {
                                return obj3;
                            }
                            bVar18 = bVar12;
                            aVar8 = aVar3;
                            bVar19 = bVar11;
                            eVar7 = eVar3;
                            bVar20 = bVar10;
                            gVar = (com.apple.android.music.download.g) objB;
                            Objects.toString(gVar);
                            long j112 = aVar8.f87254h;
                            bVar18.getClass();
                            zB = b(bVar19, j112);
                            if (!zB) {
                                Objects.toString(gVar);
                                p379s8.j.h();
                                if (gVar == com.apple.android.music.download.g.SDCARD) {
                                    dVar.f4064a = bVar18;
                                    dVar.f4065b = bVar20;
                                    dVar.f4066c = eVar7;
                                    dVar.f4067d = bVar19;
                                    dVar.f4068e = aVar8;
                                    dVar.f4075y = 6;
                                    objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                                    if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                        objF2 = Unit.f62964a;
                                    }
                                    if (objF2 == obj3) {
                                        return obj3;
                                    }
                                    bVar21 = bVar18;
                                    long j113 = aVar8.f87254h;
                                    bVar21.getClass();
                                    zB = b(bVar19, j113);
                                }
                                if (!zB) {
                                    aVar8.f87253g = null;
                                    aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                                    if (bVar19 != null) {
                                        aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                                    } else {
                                        aVarA2 = null;
                                    }
                                    dVar3 = (p418u8.d) aVarA2;
                                    if (dVar3 != null) {
                                        l = null;
                                    } else {
                                        l = null;
                                    }
                                    long j114 = bVar20.f6179a;
                                    eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                                    return aVar8;
                                }
                            }
                            i16 = bVar20.f6181c;
                            if (i16 == 1) {
                                aVar8.f87249c = 1;
                                return aVar8;
                            }
                            if (i16 != 2) {
                                aVar8.f87249c = 3;
                                return aVar8;
                            }
                            aVar8.f87249c = 2;
                            return aVar8;
                        }
                    } else {
                        dVar.f4064a = bVar3;
                        dVar.f4065b = context;
                        dVar.f4066c = bVar23;
                        dVar.f4067d = eVar;
                        dVar.f4068e = bVar4;
                        dVar.f4069f = aVar2;
                        dVar.f4070g = null;
                        dVar.f4075y = 2;
                        bVar3.getClass();
                        Object objF3 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                        if (objF3 != obj4) {
                            objF3 = Unit.f62964a;
                        }
                        if (objF3 != obj4) {
                            B8.e eVar9 = eVar;
                            bVar6 = bVar23;
                            bVar7 = bVar4;
                            eVar2 = eVar9;
                            aVar4 = aVar2;
                            context2 = context;
                            bVar8 = bVar3;
                            B8.e eVar10 = eVar2;
                            bVar4 = bVar7;
                            bVar23 = bVar6;
                            eVar = eVar10;
                            aVar3 = aVar4;
                            fileB = com.apple.android.music.download.a.b(context2);
                            bVar5 = bVar8;
                            if (fileB == null) {
                                eVar.a(new F8.a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                                aVar3.a(h.STORE_ERROR);
                                return aVar3;
                            }
                            path = fileB.getPath();
                            if (bVar23.f6181c == 1) {
                                downloadParams = null;
                            } else {
                                downloadParams = null;
                            }
                            bVar5.getClass();
                            if (c(bVar23)) {
                                str = "V";
                            } else {
                                str = "S";
                            }
                            String str19 = str;
                            Xj.c cVar4 = Y.f13596a;
                            Xj.b bVar25 = Xj.b.f26480b;
                            e eVar11 = new e(bVar5, bVar23, str19, downloadParams, null);
                            bVar9 = bVar5;
                            dVar.f4064a = bVar9;
                            dVar.f4065b = context2;
                            dVar.f4066c = bVar23;
                            dVar.f4067d = eVar;
                            dVar.f4068e = bVar4;
                            dVar.f4069f = aVar3;
                            dVar.f4070g = path;
                            dVar.f4071h = "";
                            dVar.f4072j = "";
                            dVar.f4073k = "";
                            dVar.f4075y = 3;
                            objF = C1699g.f(bVar25, eVar11, dVar);
                            if (objF != obj4) {
                                bVar10 = bVar23;
                                bVar11 = bVar4;
                                str2 = "";
                                str3 = str2;
                                eVar3 = eVar;
                                bVar12 = bVar9;
                                objB = objF;
                                str4 = str3;
                                str5 = path;
                                purchaseResponse = (PurchaseResponse) objB;
                                storeErrorCondition = purchaseResponse.get_error();
                                if (storeErrorCondition == null) {
                                    str6 = str4;
                                    str7 = str2;
                                    dVar2 = dVar;
                                    obj2 = obj4;
                                    str8 = str3;
                                    listItems = purchaseResponse.items();
                                    if (listItems.isEmpty()) {
                                        purchaseItem = (PurchaseItem) v.d0(listItems);
                                        if (purchaseItem != null) {
                                            listAssets = purchaseItem.assets();
                                        } else {
                                            listAssets = null;
                                        }
                                        if (listAssets != null) {
                                            size = listAssets.size();
                                        } else {
                                            size = 0;
                                        }
                                        eVar4 = bVar12.f4049a.get(z8.f.e.ASSET);
                                        if (eVar4 instanceof p514z8.b) {
                                            bVar13 = (p514z8.b) eVar4;
                                        } else {
                                            bVar13 = null;
                                        }
                                        strArr = p514z8.c.f87265b;
                                        if (bVar13 != null) {
                                            strArr2 = strArr;
                                        } else {
                                            strArr2 = strArr;
                                        }
                                        if (bVar13 != null) {
                                            strArr3 = bVar13.f87262d;
                                        } else {
                                            strArr3 = p514z8.c.f87266c;
                                        }
                                        if (c(bVar10)) {
                                            strArr2 = strArr3;
                                        }
                                        length = strArr2.length;
                                        i10 = 0;
                                        while (true) {
                                            if (i10 < length) {
                                                str16 = strArr2[i10];
                                                i13 = 0;
                                                while (true) {
                                                    if (i13 < size) {
                                                        if (listAssets != null) {
                                                            purchaseAsset3 = listAssets.get(i13);
                                                        } else {
                                                            purchaseAsset3 = null;
                                                        }
                                                        i11 = 0;
                                                        int i19 = length;
                                                        if (purchaseAsset3 != null) {
                                                            strArr4 = strArr;
                                                            if (w.y(str16, purchaseAsset3.flavor(), true)) {
                                                                d(aVar3, purchaseAsset3);
                                                                aVar3.f87257k = purchaseAsset3.flavor();
                                                                aVar3.f87248b = String.valueOf(purchaseAsset3.get_itemId());
                                                                str11 = purchaseAsset3.get_hlsKeyServerProtocolType();
                                                                str10 = purchaseAsset3.get_hlsKeyServerUrl();
                                                                str9 = purchaseAsset3.get_hlsKeyCertUrl();
                                                            }
                                                        } else {
                                                            strArr4 = strArr;
                                                        }
                                                        i13++;
                                                        strArr = strArr4;
                                                        length = i19;
                                                    } else {
                                                        i10++;
                                                    }
                                                }
                                            } else {
                                                strArr4 = strArr;
                                                i11 = 0;
                                                str9 = str6;
                                                str10 = str7;
                                                str11 = str8;
                                            }
                                        }
                                        str12 = strArr4[i11];
                                        i12 = i11;
                                        while (true) {
                                            if (i12 < size) {
                                                if (listAssets != null) {
                                                    purchaseAsset2 = listAssets.get(i12);
                                                } else {
                                                    purchaseAsset2 = null;
                                                }
                                                if (purchaseAsset2 != null) {
                                                    list = listAssets;
                                                    if (w.y(str12, purchaseAsset2.flavor(), true)) {
                                                        aVar5 = new p514z8.a();
                                                        d(aVar5, purchaseAsset2);
                                                        aVar5.f87257k = purchaseAsset2.flavor();
                                                        aVar5.f87248b = String.valueOf(purchaseAsset2.get_itemId());
                                                    }
                                                } else {
                                                    list = listAssets;
                                                }
                                                i12++;
                                                listAssets = list;
                                            } else {
                                                list = listAssets;
                                                aVar5 = null;
                                            }
                                        }
                                        if (!l.c(aVar3.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                                            if (list != null) {
                                                purchaseAsset = (PurchaseAsset) v.d0(list);
                                            } else {
                                                purchaseAsset = null;
                                            }
                                            if (purchaseAsset != null) {
                                                d(aVar3, purchaseAsset);
                                                aVar3.f87257k = purchaseAsset.flavor();
                                            }
                                        }
                                        if (bVar11 != null) {
                                            aVarA = bVar11.a(p418u8.a.EnumC0835a.NETWORK);
                                        } else {
                                            aVarA = null;
                                        }
                                        eVar5 = (p418u8.e) aVarA;
                                        f10 = new F();
                                        p144gc.d.d().getClass();
                                        D10 = ((p262mb.b) p262mb.a.f()).d(context2);
                                        f10.f62969a = D10;
                                        if (D10.equalsIgnoreCase("wifi")) {
                                            T element3 = f10.f62969a;
                                            l.f(element3, "element");
                                        } else {
                                            bVar14 = p102ec.b.INSTANCE;
                                            if (bVar14.p()) {
                                                Eh.b.a(bVar14.q().j(new f(f10), Fh.a.f4432e));
                                            }
                                            T element4 = f10.f62969a;
                                            l.f(element4, "element");
                                        }
                                        if (eVar5 != null) {
                                            throw null;
                                        }
                                        Unit unit4 = Unit.f62964a;
                                        str13 = str9;
                                        str14 = str10;
                                        str15 = str11;
                                        aVar6 = aVar5;
                                    } else {
                                        StringBuilder sbG3 = C1151a.g(bVar10.f6179a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                                        sbG3.append(bVar10.f6180b);
                                        sbG3.append(" ");
                                        K.c(Log.e("DownloadFactoryImpl", sbG3.toString()));
                                    }
                                    bVar12.getClass();
                                    zC = c(bVar10);
                                    j10 = bVar10.f6180b;
                                    if (zC) {
                                        aVar3.f87255i = j10 + ".m4v";
                                    }
                                    aVar3.f87247a = String.valueOf(j10);
                                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                        l.d(str5);
                                        p514z8.a aVar11 = aVar3;
                                        kVar = new k(str5, str14, str13, str15, aVar11);
                                        str17 = str5;
                                        aVar7 = aVar11;
                                        dVar = dVar2;
                                        dVar.f4064a = bVar12;
                                        dVar.f4065b = bVar10;
                                        dVar.f4066c = eVar3;
                                        dVar.f4067d = bVar11;
                                        dVar.f4068e = aVar7;
                                        dVar.f4069f = aVar6;
                                        dVar.f4070g = str17;
                                        dVar.f4071h = kVar;
                                        dVar.f4072j = null;
                                        dVar.f4073k = null;
                                        dVar.f4075y = 4;
                                        obj3 = obj2;
                                        if (kVar.k(dVar) == obj3) {
                                            return obj3;
                                        }
                                        bVar15 = bVar11;
                                        eVar6 = eVar3;
                                        bVar16 = bVar10;
                                        bVar17 = bVar12;
                                        hVar2 = kVar.f4101g;
                                        if (hVar2 == null) {
                                            bVar12 = bVar17;
                                            bVar10 = bVar16;
                                            eVar3 = eVar6;
                                            bVar11 = bVar15;
                                            aVar3 = aVar7;
                                        } else {
                                            if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                                aVar7.getClass();
                                                aVar7.f87258m = hVar2;
                                                return aVar7;
                                            }
                                            if (aVar6 == null) {
                                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                                aVar7.a(h.STORE_ERROR);
                                                return aVar7;
                                            }
                                            long j115 = bVar16.f6179a;
                                            bVar12 = bVar17;
                                            bVar10 = bVar16;
                                            eVar3 = eVar6;
                                            bVar11 = bVar15;
                                            aVar3 = aVar6;
                                        }
                                    } else {
                                        str17 = str5;
                                        obj3 = obj2;
                                        dVar = dVar2;
                                    }
                                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                        aVar3.f87256j = str17;
                                        i15 = bVar10.f6181c;
                                        j11 = bVar10.f6180b;
                                        if (i15 == 1) {
                                            aVar3.f87255i = j11 + "_HQ.m4a";
                                        } else if (i15 != 2) {
                                            aVar3.f87255i = j11 + "_HQ.m4p";
                                        } else {
                                            aVar3.f87255i = j11 + "_HQ.m4a";
                                        }
                                        aVar3.l = AudioQuality.HIGH_QUALITY;
                                    }
                                    J j116 = J.f60481a;
                                    dVar.f4064a = bVar12;
                                    dVar.f4065b = bVar10;
                                    dVar.f4066c = eVar3;
                                    dVar.f4067d = bVar11;
                                    dVar.f4068e = aVar3;
                                    dVar.f4069f = null;
                                    dVar.f4070g = null;
                                    dVar.f4071h = null;
                                    dVar.f4072j = null;
                                    dVar.f4073k = null;
                                    dVar.f4075y = 5;
                                    objB = j116.b(dVar);
                                    if (objB == obj3) {
                                        return obj3;
                                    }
                                    bVar18 = bVar12;
                                    aVar8 = aVar3;
                                    bVar19 = bVar11;
                                    eVar7 = eVar3;
                                    bVar20 = bVar10;
                                    gVar = (com.apple.android.music.download.g) objB;
                                    Objects.toString(gVar);
                                    long j117 = aVar8.f87254h;
                                    bVar18.getClass();
                                    zB = b(bVar19, j117);
                                    if (!zB) {
                                        Objects.toString(gVar);
                                        p379s8.j.h();
                                        if (gVar == com.apple.android.music.download.g.SDCARD) {
                                            dVar.f4064a = bVar18;
                                            dVar.f4065b = bVar20;
                                            dVar.f4066c = eVar7;
                                            dVar.f4067d = bVar19;
                                            dVar.f4068e = aVar8;
                                            dVar.f4075y = 6;
                                            objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                                            if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                                objF2 = Unit.f62964a;
                                            }
                                            if (objF2 == obj3) {
                                                return obj3;
                                            }
                                            bVar21 = bVar18;
                                            long j118 = aVar8.f87254h;
                                            bVar21.getClass();
                                            zB = b(bVar19, j118);
                                        }
                                        if (!zB) {
                                            aVar8.f87253g = null;
                                            aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                                            if (bVar19 != null) {
                                                aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                                            } else {
                                                aVarA2 = null;
                                            }
                                            dVar3 = (p418u8.d) aVarA2;
                                            if (dVar3 != null) {
                                                l = null;
                                            } else {
                                                l = null;
                                            }
                                            long j119 = bVar20.f6179a;
                                            eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                                            return aVar8;
                                        }
                                    }
                                    i16 = bVar20.f6181c;
                                    if (i16 == 1) {
                                        aVar8.f87249c = 1;
                                        return aVar8;
                                    }
                                    if (i16 != 2) {
                                        aVar8.f87249c = 3;
                                        return aVar8;
                                    }
                                    aVar8.f87249c = 2;
                                    return aVar8;
                                }
                                str6 = str4;
                                str7 = str2;
                                PurchaseResponse.ErrorCode code4 = storeErrorCondition.getCode();
                                obj2 = obj4;
                                str8 = str3;
                                long extErrorCode2 = storeErrorCondition.getExtErrorCode();
                                String description3 = storeErrorCondition.getDescription();
                                dVar2 = dVar;
                                StringBuilder sb3 = new StringBuilder("storeErrCode: ");
                                sb3.append(code4);
                                sb3.append(" extErrCode: ");
                                sb3.append(extErrorCode2);
                                eVar3.a(new F8.a(B.a(sb3, " msg: ", description3)));
                                if (purchaseResponse.get_cancelsPurchaseBatch()) {
                                    aVar3.a(h.CANCEL_BATCH);
                                    long j120 = bVar10.f6179a;
                                    PurchaseResponse.ErrorCode code5 = storeErrorCondition.getCode();
                                    storeErrorCondition.getExtErrorCode();
                                    storeErrorCondition.getDescription();
                                    Objects.toString(code5);
                                    return aVar3;
                                }
                                i14 = a.f4050a[storeErrorCondition.getCode().ordinal()];
                                if (i14 == 1) {
                                    aVar3.a(h.STORE_ERROR);
                                    aVar3.f87259n = storeErrorCondition.getCode();
                                    long j23 = bVar10.f6179a;
                                    String description4 = storeErrorCondition.getDescription();
                                    StringBuilder sbG4 = C1151a.g(j23, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                                    sbG4.append(bVar10.f6180b);
                                    sbG4.append(" name: ");
                                    sbG4.append(bVar10.f6183e);
                                    sbG4.append(" msg: ");
                                    sbG4.append(description4);
                                    K.c(Log.e("DownloadFactoryImpl", sbG4.toString()));
                                } else if (i14 != 2) {
                                    long j24 = bVar10.f6179a;
                                    PurchaseResponse.ErrorCode code6 = storeErrorCondition.getCode();
                                    storeErrorCondition.getExtErrorCode();
                                    storeErrorCondition.getDescription();
                                    Objects.toString(code6);
                                    aVar3.a(h.RETRY_ITEM);
                                    Unit unit5 = Unit.f62964a;
                                } else {
                                    storeErrorCondition.getExtErrorCode();
                                    long j25 = bVar10.f6179a;
                                    storeErrorCondition.getDescription();
                                    bVar12.getClass();
                                    p144gc.d.d().getClass();
                                    if (p144gc.d.f(context2)) {
                                        hVar = h.RETRY_ITEM;
                                    } else {
                                        hVar = h.IGNORE;
                                    }
                                    aVar3.a(hVar);
                                    Unit unit6 = Unit.f62964a;
                                }
                                str13 = str6;
                                str14 = str7;
                                str15 = str8;
                                aVar6 = null;
                                bVar12.getClass();
                                zC = c(bVar10);
                                j10 = bVar10.f6180b;
                                if (zC) {
                                    aVar3.f87255i = j10 + ".m4v";
                                }
                                aVar3.f87247a = String.valueOf(j10);
                                if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                    l.d(str5);
                                    p514z8.a aVar12 = aVar3;
                                    kVar = new k(str5, str14, str13, str15, aVar12);
                                    str17 = str5;
                                    aVar7 = aVar12;
                                    dVar = dVar2;
                                    dVar.f4064a = bVar12;
                                    dVar.f4065b = bVar10;
                                    dVar.f4066c = eVar3;
                                    dVar.f4067d = bVar11;
                                    dVar.f4068e = aVar7;
                                    dVar.f4069f = aVar6;
                                    dVar.f4070g = str17;
                                    dVar.f4071h = kVar;
                                    dVar.f4072j = null;
                                    dVar.f4073k = null;
                                    dVar.f4075y = 4;
                                    obj3 = obj2;
                                    if (kVar.k(dVar) == obj3) {
                                        return obj3;
                                    }
                                    bVar15 = bVar11;
                                    eVar6 = eVar3;
                                    bVar16 = bVar10;
                                    bVar17 = bVar12;
                                    hVar2 = kVar.f4101g;
                                    if (hVar2 == null) {
                                        bVar12 = bVar17;
                                        bVar10 = bVar16;
                                        eVar3 = eVar6;
                                        bVar11 = bVar15;
                                        aVar3 = aVar7;
                                    } else {
                                        if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                            eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                            aVar7.getClass();
                                            aVar7.f87258m = hVar2;
                                            return aVar7;
                                        }
                                        if (aVar6 == null) {
                                            eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                            aVar7.a(h.STORE_ERROR);
                                            return aVar7;
                                        }
                                        long j1110 = bVar16.f6179a;
                                        bVar12 = bVar17;
                                        bVar10 = bVar16;
                                        eVar3 = eVar6;
                                        bVar11 = bVar15;
                                        aVar3 = aVar6;
                                    }
                                } else {
                                    str17 = str5;
                                    obj3 = obj2;
                                    dVar = dVar2;
                                }
                                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                                    aVar3.f87256j = str17;
                                    i15 = bVar10.f6181c;
                                    j11 = bVar10.f6180b;
                                    if (i15 == 1) {
                                        aVar3.f87255i = j11 + "_HQ.m4a";
                                    } else if (i15 != 2) {
                                        aVar3.f87255i = j11 + "_HQ.m4p";
                                    } else {
                                        aVar3.f87255i = j11 + "_HQ.m4a";
                                    }
                                    aVar3.l = AudioQuality.HIGH_QUALITY;
                                }
                                J j1111 = J.f60481a;
                                dVar.f4064a = bVar12;
                                dVar.f4065b = bVar10;
                                dVar.f4066c = eVar3;
                                dVar.f4067d = bVar11;
                                dVar.f4068e = aVar3;
                                dVar.f4069f = null;
                                dVar.f4070g = null;
                                dVar.f4071h = null;
                                dVar.f4072j = null;
                                dVar.f4073k = null;
                                dVar.f4075y = 5;
                                objB = j1111.b(dVar);
                                if (objB == obj3) {
                                    return obj3;
                                }
                                bVar18 = bVar12;
                                aVar8 = aVar3;
                                bVar19 = bVar11;
                                eVar7 = eVar3;
                                bVar20 = bVar10;
                                gVar = (com.apple.android.music.download.g) objB;
                                Objects.toString(gVar);
                                long j1112 = aVar8.f87254h;
                                bVar18.getClass();
                                zB = b(bVar19, j1112);
                                if (!zB) {
                                    Objects.toString(gVar);
                                    p379s8.j.h();
                                    if (gVar == com.apple.android.music.download.g.SDCARD) {
                                        dVar.f4064a = bVar18;
                                        dVar.f4065b = bVar20;
                                        dVar.f4066c = eVar7;
                                        dVar.f4067d = bVar19;
                                        dVar.f4068e = aVar8;
                                        dVar.f4075y = 6;
                                        objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                                        if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                            objF2 = Unit.f62964a;
                                        }
                                        if (objF2 == obj3) {
                                            return obj3;
                                        }
                                        bVar21 = bVar18;
                                        long j1113 = aVar8.f87254h;
                                        bVar21.getClass();
                                        zB = b(bVar19, j1113);
                                    }
                                    if (!zB) {
                                        aVar8.f87253g = null;
                                        aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                                        if (bVar19 != null) {
                                            aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                                        } else {
                                            aVarA2 = null;
                                        }
                                        dVar3 = (p418u8.d) aVarA2;
                                        if (dVar3 != null) {
                                            l = null;
                                        } else {
                                            l = null;
                                        }
                                        long j1114 = bVar20.f6179a;
                                        eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                                        return aVar8;
                                    }
                                }
                                i16 = bVar20.f6181c;
                                if (i16 == 1) {
                                    aVar8.f87249c = 1;
                                    return aVar8;
                                }
                                if (i16 != 2) {
                                    aVar8.f87249c = 3;
                                    return aVar8;
                                }
                                aVar8.f87249c = 2;
                                return aVar8;
                            }
                        }
                    }
                }
                return obj4;
            case 1:
                fileB = (File) dVar.f4070g;
                p514z8.a aVar13 = dVar.f4069f;
                bVar4 = (p418u8.b) dVar.f4068e;
                eVar = (B8.e) dVar.f4067d;
                H8.b bVar26 = (H8.b) dVar.f4066c;
                context = (Context) dVar.f4065b;
                bVar3 = dVar.f4064a;
                r.b(objB);
                aVar2 = aVar13;
                bVar23 = bVar26;
                obj = objB;
                com.apple.android.music.download.g gVar3 = (com.apple.android.music.download.g) obj;
                Objects.toString(fileB);
                if (fileB == null) {
                    break;
                }
                context2 = context;
                bVar5 = bVar3;
                aVar3 = aVar2;
                if (fileB == null) {
                    eVar.a(new F8.a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                    aVar3.a(h.STORE_ERROR);
                    return aVar3;
                }
                path = fileB.getPath();
                if (bVar23.f6181c == 1) {
                    downloadParams = null;
                } else {
                    downloadParams = null;
                }
                bVar5.getClass();
                if (c(bVar23)) {
                    str = "V";
                } else {
                    str = "S";
                }
                String str110 = str;
                Xj.c cVar5 = Y.f13596a;
                Xj.b bVar27 = Xj.b.f26480b;
                e eVar12 = new e(bVar5, bVar23, str110, downloadParams, null);
                bVar9 = bVar5;
                dVar.f4064a = bVar9;
                dVar.f4065b = context2;
                dVar.f4066c = bVar23;
                dVar.f4067d = eVar;
                dVar.f4068e = bVar4;
                dVar.f4069f = aVar3;
                dVar.f4070g = path;
                dVar.f4071h = "";
                dVar.f4072j = "";
                dVar.f4073k = "";
                dVar.f4075y = 3;
                objF = C1699g.f(bVar27, eVar12, dVar);
                if (objF != obj4) {
                    bVar10 = bVar23;
                    bVar11 = bVar4;
                    str2 = "";
                    str3 = str2;
                    eVar3 = eVar;
                    bVar12 = bVar9;
                    objB = objF;
                    str4 = str3;
                    str5 = path;
                    purchaseResponse = (PurchaseResponse) objB;
                    storeErrorCondition = purchaseResponse.get_error();
                    if (storeErrorCondition == null) {
                        str6 = str4;
                        str7 = str2;
                        dVar2 = dVar;
                        obj2 = obj4;
                        str8 = str3;
                        listItems = purchaseResponse.items();
                        if (listItems.isEmpty()) {
                            purchaseItem = (PurchaseItem) v.d0(listItems);
                            if (purchaseItem != null) {
                                listAssets = purchaseItem.assets();
                            } else {
                                listAssets = null;
                            }
                            if (listAssets != null) {
                                size = listAssets.size();
                            } else {
                                size = 0;
                            }
                            eVar4 = bVar12.f4049a.get(z8.f.e.ASSET);
                            if (eVar4 instanceof p514z8.b) {
                                bVar13 = (p514z8.b) eVar4;
                            } else {
                                bVar13 = null;
                            }
                            strArr = p514z8.c.f87265b;
                            if (bVar13 != null) {
                                strArr2 = strArr;
                            } else {
                                strArr2 = strArr;
                            }
                            if (bVar13 != null) {
                                strArr3 = bVar13.f87262d;
                            } else {
                                strArr3 = p514z8.c.f87266c;
                            }
                            if (c(bVar10)) {
                                strArr2 = strArr3;
                            }
                            length = strArr2.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    str16 = strArr2[i10];
                                    i13 = 0;
                                    while (true) {
                                        if (i13 < size) {
                                            if (listAssets != null) {
                                                purchaseAsset3 = listAssets.get(i13);
                                            } else {
                                                purchaseAsset3 = null;
                                            }
                                            i11 = 0;
                                            int i110 = length;
                                            if (purchaseAsset3 != null) {
                                                strArr4 = strArr;
                                                if (w.y(str16, purchaseAsset3.flavor(), true)) {
                                                    d(aVar3, purchaseAsset3);
                                                    aVar3.f87257k = purchaseAsset3.flavor();
                                                    aVar3.f87248b = String.valueOf(purchaseAsset3.get_itemId());
                                                    str11 = purchaseAsset3.get_hlsKeyServerProtocolType();
                                                    str10 = purchaseAsset3.get_hlsKeyServerUrl();
                                                    str9 = purchaseAsset3.get_hlsKeyCertUrl();
                                                }
                                            } else {
                                                strArr4 = strArr;
                                            }
                                            i13++;
                                            strArr = strArr4;
                                            length = i110;
                                        } else {
                                            i10++;
                                        }
                                    }
                                } else {
                                    strArr4 = strArr;
                                    i11 = 0;
                                    str9 = str6;
                                    str10 = str7;
                                    str11 = str8;
                                }
                            }
                            str12 = strArr4[i11];
                            i12 = i11;
                            while (true) {
                                if (i12 < size) {
                                    if (listAssets != null) {
                                        purchaseAsset2 = listAssets.get(i12);
                                    } else {
                                        purchaseAsset2 = null;
                                    }
                                    if (purchaseAsset2 != null) {
                                        list = listAssets;
                                        if (w.y(str12, purchaseAsset2.flavor(), true)) {
                                            aVar5 = new p514z8.a();
                                            d(aVar5, purchaseAsset2);
                                            aVar5.f87257k = purchaseAsset2.flavor();
                                            aVar5.f87248b = String.valueOf(purchaseAsset2.get_itemId());
                                        }
                                    } else {
                                        list = listAssets;
                                    }
                                    i12++;
                                    listAssets = list;
                                } else {
                                    list = listAssets;
                                    aVar5 = null;
                                }
                            }
                            if (!l.c(aVar3.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                                if (list != null) {
                                    purchaseAsset = (PurchaseAsset) v.d0(list);
                                } else {
                                    purchaseAsset = null;
                                }
                                if (purchaseAsset != null) {
                                    d(aVar3, purchaseAsset);
                                    aVar3.f87257k = purchaseAsset.flavor();
                                }
                            }
                            if (bVar11 != null) {
                                aVarA = bVar11.a(p418u8.a.EnumC0835a.NETWORK);
                            } else {
                                aVarA = null;
                            }
                            eVar5 = (p418u8.e) aVarA;
                            f10 = new F();
                            p144gc.d.d().getClass();
                            D10 = ((p262mb.b) p262mb.a.f()).d(context2);
                            f10.f62969a = D10;
                            if (D10.equalsIgnoreCase("wifi")) {
                                T element5 = f10.f62969a;
                                l.f(element5, "element");
                            } else {
                                bVar14 = p102ec.b.INSTANCE;
                                if (bVar14.p()) {
                                    Eh.b.a(bVar14.q().j(new f(f10), Fh.a.f4432e));
                                }
                                T element6 = f10.f62969a;
                                l.f(element6, "element");
                            }
                            if (eVar5 != null) {
                                throw null;
                            }
                            Unit unit7 = Unit.f62964a;
                            str13 = str9;
                            str14 = str10;
                            str15 = str11;
                            aVar6 = aVar5;
                        } else {
                            StringBuilder sbG5 = C1151a.g(bVar10.f6179a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                            sbG5.append(bVar10.f6180b);
                            sbG5.append(" ");
                            K.c(Log.e("DownloadFactoryImpl", sbG5.toString()));
                        }
                        bVar12.getClass();
                        zC = c(bVar10);
                        j10 = bVar10.f6180b;
                        if (zC) {
                            aVar3.f87255i = j10 + ".m4v";
                        }
                        aVar3.f87247a = String.valueOf(j10);
                        if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                            l.d(str5);
                            p514z8.a aVar14 = aVar3;
                            kVar = new k(str5, str14, str13, str15, aVar14);
                            str17 = str5;
                            aVar7 = aVar14;
                            dVar = dVar2;
                            dVar.f4064a = bVar12;
                            dVar.f4065b = bVar10;
                            dVar.f4066c = eVar3;
                            dVar.f4067d = bVar11;
                            dVar.f4068e = aVar7;
                            dVar.f4069f = aVar6;
                            dVar.f4070g = str17;
                            dVar.f4071h = kVar;
                            dVar.f4072j = null;
                            dVar.f4073k = null;
                            dVar.f4075y = 4;
                            obj3 = obj2;
                            if (kVar.k(dVar) == obj3) {
                                return obj3;
                            }
                            bVar15 = bVar11;
                            eVar6 = eVar3;
                            bVar16 = bVar10;
                            bVar17 = bVar12;
                            hVar2 = kVar.f4101g;
                            if (hVar2 == null) {
                                bVar12 = bVar17;
                                bVar10 = bVar16;
                                eVar3 = eVar6;
                                bVar11 = bVar15;
                                aVar3 = aVar7;
                            } else {
                                if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                    eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                    aVar7.getClass();
                                    aVar7.f87258m = hVar2;
                                    return aVar7;
                                }
                                if (aVar6 == null) {
                                    eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                    aVar7.a(h.STORE_ERROR);
                                    return aVar7;
                                }
                                long j1115 = bVar16.f6179a;
                                bVar12 = bVar17;
                                bVar10 = bVar16;
                                eVar3 = eVar6;
                                bVar11 = bVar15;
                                aVar3 = aVar6;
                            }
                        } else {
                            str17 = str5;
                            obj3 = obj2;
                            dVar = dVar2;
                        }
                        if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                            aVar3.f87256j = str17;
                            i15 = bVar10.f6181c;
                            j11 = bVar10.f6180b;
                            if (i15 == 1) {
                                aVar3.f87255i = j11 + "_HQ.m4a";
                            } else if (i15 != 2) {
                                aVar3.f87255i = j11 + "_HQ.m4p";
                            } else {
                                aVar3.f87255i = j11 + "_HQ.m4a";
                            }
                            aVar3.l = AudioQuality.HIGH_QUALITY;
                        }
                        J j1116 = J.f60481a;
                        dVar.f4064a = bVar12;
                        dVar.f4065b = bVar10;
                        dVar.f4066c = eVar3;
                        dVar.f4067d = bVar11;
                        dVar.f4068e = aVar3;
                        dVar.f4069f = null;
                        dVar.f4070g = null;
                        dVar.f4071h = null;
                        dVar.f4072j = null;
                        dVar.f4073k = null;
                        dVar.f4075y = 5;
                        objB = j1116.b(dVar);
                        if (objB == obj3) {
                            return obj3;
                        }
                        bVar18 = bVar12;
                        aVar8 = aVar3;
                        bVar19 = bVar11;
                        eVar7 = eVar3;
                        bVar20 = bVar10;
                        gVar = (com.apple.android.music.download.g) objB;
                        Objects.toString(gVar);
                        long j1117 = aVar8.f87254h;
                        bVar18.getClass();
                        zB = b(bVar19, j1117);
                        if (!zB) {
                            Objects.toString(gVar);
                            p379s8.j.h();
                            if (gVar == com.apple.android.music.download.g.SDCARD) {
                                dVar.f4064a = bVar18;
                                dVar.f4065b = bVar20;
                                dVar.f4066c = eVar7;
                                dVar.f4067d = bVar19;
                                dVar.f4068e = aVar8;
                                dVar.f4075y = 6;
                                objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                                if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                    objF2 = Unit.f62964a;
                                }
                                if (objF2 == obj3) {
                                    return obj3;
                                }
                                bVar21 = bVar18;
                                long j1118 = aVar8.f87254h;
                                bVar21.getClass();
                                zB = b(bVar19, j1118);
                            }
                            if (!zB) {
                                aVar8.f87253g = null;
                                aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                                if (bVar19 != null) {
                                    aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                                } else {
                                    aVarA2 = null;
                                }
                                dVar3 = (p418u8.d) aVarA2;
                                if (dVar3 != null) {
                                    l = null;
                                } else {
                                    l = null;
                                }
                                long j1119 = bVar20.f6179a;
                                eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                                return aVar8;
                            }
                        }
                        i16 = bVar20.f6181c;
                        if (i16 == 1) {
                            aVar8.f87249c = 1;
                            return aVar8;
                        }
                        if (i16 != 2) {
                            aVar8.f87249c = 3;
                            return aVar8;
                        }
                        aVar8.f87249c = 2;
                        return aVar8;
                    }
                    str6 = str4;
                    str7 = str2;
                    PurchaseResponse.ErrorCode code7 = storeErrorCondition.getCode();
                    obj2 = obj4;
                    str8 = str3;
                    long extErrorCode3 = storeErrorCondition.getExtErrorCode();
                    String description5 = storeErrorCondition.getDescription();
                    dVar2 = dVar;
                    StringBuilder sb4 = new StringBuilder("storeErrCode: ");
                    sb4.append(code7);
                    sb4.append(" extErrCode: ");
                    sb4.append(extErrorCode3);
                    eVar3.a(new F8.a(B.a(sb4, " msg: ", description5)));
                    if (purchaseResponse.get_cancelsPurchaseBatch()) {
                        aVar3.a(h.CANCEL_BATCH);
                        long j121 = bVar10.f6179a;
                        PurchaseResponse.ErrorCode code8 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code8);
                        return aVar3;
                    }
                    i14 = a.f4050a[storeErrorCondition.getCode().ordinal()];
                    if (i14 == 1) {
                        aVar3.a(h.STORE_ERROR);
                        aVar3.f87259n = storeErrorCondition.getCode();
                        long j26 = bVar10.f6179a;
                        String description6 = storeErrorCondition.getDescription();
                        StringBuilder sbG6 = C1151a.g(j26, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                        sbG6.append(bVar10.f6180b);
                        sbG6.append(" name: ");
                        sbG6.append(bVar10.f6183e);
                        sbG6.append(" msg: ");
                        sbG6.append(description6);
                        K.c(Log.e("DownloadFactoryImpl", sbG6.toString()));
                    } else if (i14 != 2) {
                        long j27 = bVar10.f6179a;
                        PurchaseResponse.ErrorCode code9 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code9);
                        aVar3.a(h.RETRY_ITEM);
                        Unit unit8 = Unit.f62964a;
                    } else {
                        storeErrorCondition.getExtErrorCode();
                        long j28 = bVar10.f6179a;
                        storeErrorCondition.getDescription();
                        bVar12.getClass();
                        p144gc.d.d().getClass();
                        if (p144gc.d.f(context2)) {
                            hVar = h.RETRY_ITEM;
                        } else {
                            hVar = h.IGNORE;
                        }
                        aVar3.a(hVar);
                        Unit unit9 = Unit.f62964a;
                    }
                    str13 = str6;
                    str14 = str7;
                    str15 = str8;
                    aVar6 = null;
                    bVar12.getClass();
                    zC = c(bVar10);
                    j10 = bVar10.f6180b;
                    if (zC) {
                        aVar3.f87255i = j10 + ".m4v";
                    }
                    aVar3.f87247a = String.valueOf(j10);
                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                        l.d(str5);
                        p514z8.a aVar15 = aVar3;
                        kVar = new k(str5, str14, str13, str15, aVar15);
                        str17 = str5;
                        aVar7 = aVar15;
                        dVar = dVar2;
                        dVar.f4064a = bVar12;
                        dVar.f4065b = bVar10;
                        dVar.f4066c = eVar3;
                        dVar.f4067d = bVar11;
                        dVar.f4068e = aVar7;
                        dVar.f4069f = aVar6;
                        dVar.f4070g = str17;
                        dVar.f4071h = kVar;
                        dVar.f4072j = null;
                        dVar.f4073k = null;
                        dVar.f4075y = 4;
                        obj3 = obj2;
                        if (kVar.k(dVar) == obj3) {
                            return obj3;
                        }
                        bVar15 = bVar11;
                        eVar6 = eVar3;
                        bVar16 = bVar10;
                        bVar17 = bVar12;
                        hVar2 = kVar.f4101g;
                        if (hVar2 == null) {
                            bVar12 = bVar17;
                            bVar10 = bVar16;
                            eVar3 = eVar6;
                            bVar11 = bVar15;
                            aVar3 = aVar7;
                        } else {
                            if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                aVar7.getClass();
                                aVar7.f87258m = hVar2;
                                return aVar7;
                            }
                            if (aVar6 == null) {
                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                aVar7.a(h.STORE_ERROR);
                                return aVar7;
                            }
                            long j11110 = bVar16.f6179a;
                            bVar12 = bVar17;
                            bVar10 = bVar16;
                            eVar3 = eVar6;
                            bVar11 = bVar15;
                            aVar3 = aVar6;
                        }
                    } else {
                        str17 = str5;
                        obj3 = obj2;
                        dVar = dVar2;
                    }
                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                        aVar3.f87256j = str17;
                        i15 = bVar10.f6181c;
                        j11 = bVar10.f6180b;
                        if (i15 == 1) {
                            aVar3.f87255i = j11 + "_HQ.m4a";
                        } else if (i15 != 2) {
                            aVar3.f87255i = j11 + "_HQ.m4p";
                        } else {
                            aVar3.f87255i = j11 + "_HQ.m4a";
                        }
                        aVar3.l = AudioQuality.HIGH_QUALITY;
                    }
                    J j11111 = J.f60481a;
                    dVar.f4064a = bVar12;
                    dVar.f4065b = bVar10;
                    dVar.f4066c = eVar3;
                    dVar.f4067d = bVar11;
                    dVar.f4068e = aVar3;
                    dVar.f4069f = null;
                    dVar.f4070g = null;
                    dVar.f4071h = null;
                    dVar.f4072j = null;
                    dVar.f4073k = null;
                    dVar.f4075y = 5;
                    objB = j11111.b(dVar);
                    if (objB == obj3) {
                        return obj3;
                    }
                    bVar18 = bVar12;
                    aVar8 = aVar3;
                    bVar19 = bVar11;
                    eVar7 = eVar3;
                    bVar20 = bVar10;
                    gVar = (com.apple.android.music.download.g) objB;
                    Objects.toString(gVar);
                    long j11112 = aVar8.f87254h;
                    bVar18.getClass();
                    zB = b(bVar19, j11112);
                    if (!zB) {
                        Objects.toString(gVar);
                        p379s8.j.h();
                        if (gVar == com.apple.android.music.download.g.SDCARD) {
                            dVar.f4064a = bVar18;
                            dVar.f4065b = bVar20;
                            dVar.f4066c = eVar7;
                            dVar.f4067d = bVar19;
                            dVar.f4068e = aVar8;
                            dVar.f4075y = 6;
                            objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                            if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                objF2 = Unit.f62964a;
                            }
                            if (objF2 == obj3) {
                                return obj3;
                            }
                            bVar21 = bVar18;
                            long j11113 = aVar8.f87254h;
                            bVar21.getClass();
                            zB = b(bVar19, j11113);
                        }
                        if (!zB) {
                            aVar8.f87253g = null;
                            aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                            if (bVar19 != null) {
                                aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                            } else {
                                aVarA2 = null;
                            }
                            dVar3 = (p418u8.d) aVarA2;
                            if (dVar3 != null) {
                                l = null;
                            } else {
                                l = null;
                            }
                            long j11114 = bVar20.f6179a;
                            eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                            return aVar8;
                        }
                    }
                    i16 = bVar20.f6181c;
                    if (i16 == 1) {
                        aVar8.f87249c = 1;
                        return aVar8;
                    }
                    if (i16 != 2) {
                        aVar8.f87249c = 3;
                        return aVar8;
                    }
                    aVar8.f87249c = 2;
                    return aVar8;
                }
                return obj4;
            case 2:
                aVar4 = dVar.f4069f;
                bVar7 = (p418u8.b) dVar.f4068e;
                eVar2 = (B8.e) dVar.f4067d;
                bVar6 = (H8.b) dVar.f4066c;
                context2 = (Context) dVar.f4065b;
                bVar8 = dVar.f4064a;
                r.b(objB);
                B8.e eVar13 = eVar2;
                bVar4 = bVar7;
                bVar23 = bVar6;
                eVar = eVar13;
                aVar3 = aVar4;
                fileB = com.apple.android.music.download.a.b(context2);
                bVar5 = bVar8;
                if (fileB == null) {
                    eVar.a(new F8.a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                    aVar3.a(h.STORE_ERROR);
                    return aVar3;
                }
                path = fileB.getPath();
                if (bVar23.f6181c == 1) {
                    downloadParams = null;
                } else {
                    downloadParams = null;
                }
                bVar5.getClass();
                if (c(bVar23)) {
                    str = "V";
                } else {
                    str = "S";
                }
                String str111 = str;
                Xj.c cVar6 = Y.f13596a;
                Xj.b bVar28 = Xj.b.f26480b;
                e eVar14 = new e(bVar5, bVar23, str111, downloadParams, null);
                bVar9 = bVar5;
                dVar.f4064a = bVar9;
                dVar.f4065b = context2;
                dVar.f4066c = bVar23;
                dVar.f4067d = eVar;
                dVar.f4068e = bVar4;
                dVar.f4069f = aVar3;
                dVar.f4070g = path;
                dVar.f4071h = "";
                dVar.f4072j = "";
                dVar.f4073k = "";
                dVar.f4075y = 3;
                objF = C1699g.f(bVar28, eVar14, dVar);
                if (objF != obj4) {
                    bVar10 = bVar23;
                    bVar11 = bVar4;
                    str2 = "";
                    str3 = str2;
                    eVar3 = eVar;
                    bVar12 = bVar9;
                    objB = objF;
                    str4 = str3;
                    str5 = path;
                    purchaseResponse = (PurchaseResponse) objB;
                    storeErrorCondition = purchaseResponse.get_error();
                    if (storeErrorCondition == null) {
                        str6 = str4;
                        str7 = str2;
                        dVar2 = dVar;
                        obj2 = obj4;
                        str8 = str3;
                        listItems = purchaseResponse.items();
                        if (listItems.isEmpty()) {
                            purchaseItem = (PurchaseItem) v.d0(listItems);
                            if (purchaseItem != null) {
                                listAssets = purchaseItem.assets();
                            } else {
                                listAssets = null;
                            }
                            if (listAssets != null) {
                                size = listAssets.size();
                            } else {
                                size = 0;
                            }
                            eVar4 = bVar12.f4049a.get(z8.f.e.ASSET);
                            if (eVar4 instanceof p514z8.b) {
                                bVar13 = (p514z8.b) eVar4;
                            } else {
                                bVar13 = null;
                            }
                            strArr = p514z8.c.f87265b;
                            if (bVar13 != null) {
                                strArr2 = strArr;
                            } else {
                                strArr2 = strArr;
                            }
                            if (bVar13 != null) {
                                strArr3 = bVar13.f87262d;
                            } else {
                                strArr3 = p514z8.c.f87266c;
                            }
                            if (c(bVar10)) {
                                strArr2 = strArr3;
                            }
                            length = strArr2.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    str16 = strArr2[i10];
                                    i13 = 0;
                                    while (true) {
                                        if (i13 < size) {
                                            if (listAssets != null) {
                                                purchaseAsset3 = listAssets.get(i13);
                                            } else {
                                                purchaseAsset3 = null;
                                            }
                                            i11 = 0;
                                            int i111 = length;
                                            if (purchaseAsset3 != null) {
                                                strArr4 = strArr;
                                                if (w.y(str16, purchaseAsset3.flavor(), true)) {
                                                    d(aVar3, purchaseAsset3);
                                                    aVar3.f87257k = purchaseAsset3.flavor();
                                                    aVar3.f87248b = String.valueOf(purchaseAsset3.get_itemId());
                                                    str11 = purchaseAsset3.get_hlsKeyServerProtocolType();
                                                    str10 = purchaseAsset3.get_hlsKeyServerUrl();
                                                    str9 = purchaseAsset3.get_hlsKeyCertUrl();
                                                }
                                            } else {
                                                strArr4 = strArr;
                                            }
                                            i13++;
                                            strArr = strArr4;
                                            length = i111;
                                        } else {
                                            i10++;
                                        }
                                    }
                                } else {
                                    strArr4 = strArr;
                                    i11 = 0;
                                    str9 = str6;
                                    str10 = str7;
                                    str11 = str8;
                                }
                            }
                            str12 = strArr4[i11];
                            i12 = i11;
                            while (true) {
                                if (i12 < size) {
                                    if (listAssets != null) {
                                        purchaseAsset2 = listAssets.get(i12);
                                    } else {
                                        purchaseAsset2 = null;
                                    }
                                    if (purchaseAsset2 != null) {
                                        list = listAssets;
                                        if (w.y(str12, purchaseAsset2.flavor(), true)) {
                                            aVar5 = new p514z8.a();
                                            d(aVar5, purchaseAsset2);
                                            aVar5.f87257k = purchaseAsset2.flavor();
                                            aVar5.f87248b = String.valueOf(purchaseAsset2.get_itemId());
                                        }
                                    } else {
                                        list = listAssets;
                                    }
                                    i12++;
                                    listAssets = list;
                                } else {
                                    list = listAssets;
                                    aVar5 = null;
                                }
                            }
                            if (!l.c(aVar3.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                                if (list != null) {
                                    purchaseAsset = (PurchaseAsset) v.d0(list);
                                } else {
                                    purchaseAsset = null;
                                }
                                if (purchaseAsset != null) {
                                    d(aVar3, purchaseAsset);
                                    aVar3.f87257k = purchaseAsset.flavor();
                                }
                            }
                            if (bVar11 != null) {
                                aVarA = bVar11.a(p418u8.a.EnumC0835a.NETWORK);
                            } else {
                                aVarA = null;
                            }
                            eVar5 = (p418u8.e) aVarA;
                            f10 = new F();
                            p144gc.d.d().getClass();
                            D10 = ((p262mb.b) p262mb.a.f()).d(context2);
                            f10.f62969a = D10;
                            if (D10.equalsIgnoreCase("wifi")) {
                                T element7 = f10.f62969a;
                                l.f(element7, "element");
                            } else {
                                bVar14 = p102ec.b.INSTANCE;
                                if (bVar14.p()) {
                                    Eh.b.a(bVar14.q().j(new f(f10), Fh.a.f4432e));
                                }
                                T element8 = f10.f62969a;
                                l.f(element8, "element");
                            }
                            if (eVar5 != null) {
                                throw null;
                            }
                            Unit unit10 = Unit.f62964a;
                            str13 = str9;
                            str14 = str10;
                            str15 = str11;
                            aVar6 = aVar5;
                        } else {
                            StringBuilder sbG7 = C1151a.g(bVar10.f6179a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                            sbG7.append(bVar10.f6180b);
                            sbG7.append(" ");
                            K.c(Log.e("DownloadFactoryImpl", sbG7.toString()));
                        }
                        bVar12.getClass();
                        zC = c(bVar10);
                        j10 = bVar10.f6180b;
                        if (zC) {
                            aVar3.f87255i = j10 + ".m4v";
                        }
                        aVar3.f87247a = String.valueOf(j10);
                        if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                            l.d(str5);
                            p514z8.a aVar16 = aVar3;
                            kVar = new k(str5, str14, str13, str15, aVar16);
                            str17 = str5;
                            aVar7 = aVar16;
                            dVar = dVar2;
                            dVar.f4064a = bVar12;
                            dVar.f4065b = bVar10;
                            dVar.f4066c = eVar3;
                            dVar.f4067d = bVar11;
                            dVar.f4068e = aVar7;
                            dVar.f4069f = aVar6;
                            dVar.f4070g = str17;
                            dVar.f4071h = kVar;
                            dVar.f4072j = null;
                            dVar.f4073k = null;
                            dVar.f4075y = 4;
                            obj3 = obj2;
                            if (kVar.k(dVar) == obj3) {
                                return obj3;
                            }
                            bVar15 = bVar11;
                            eVar6 = eVar3;
                            bVar16 = bVar10;
                            bVar17 = bVar12;
                            hVar2 = kVar.f4101g;
                            if (hVar2 == null) {
                                bVar12 = bVar17;
                                bVar10 = bVar16;
                                eVar3 = eVar6;
                                bVar11 = bVar15;
                                aVar3 = aVar7;
                            } else {
                                if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                    eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                    aVar7.getClass();
                                    aVar7.f87258m = hVar2;
                                    return aVar7;
                                }
                                if (aVar6 == null) {
                                    eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                    aVar7.a(h.STORE_ERROR);
                                    return aVar7;
                                }
                                long j11115 = bVar16.f6179a;
                                bVar12 = bVar17;
                                bVar10 = bVar16;
                                eVar3 = eVar6;
                                bVar11 = bVar15;
                                aVar3 = aVar6;
                            }
                        } else {
                            str17 = str5;
                            obj3 = obj2;
                            dVar = dVar2;
                        }
                        if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                            aVar3.f87256j = str17;
                            i15 = bVar10.f6181c;
                            j11 = bVar10.f6180b;
                            if (i15 == 1) {
                                aVar3.f87255i = j11 + "_HQ.m4a";
                            } else if (i15 != 2) {
                                aVar3.f87255i = j11 + "_HQ.m4p";
                            } else {
                                aVar3.f87255i = j11 + "_HQ.m4a";
                            }
                            aVar3.l = AudioQuality.HIGH_QUALITY;
                        }
                        J j11116 = J.f60481a;
                        dVar.f4064a = bVar12;
                        dVar.f4065b = bVar10;
                        dVar.f4066c = eVar3;
                        dVar.f4067d = bVar11;
                        dVar.f4068e = aVar3;
                        dVar.f4069f = null;
                        dVar.f4070g = null;
                        dVar.f4071h = null;
                        dVar.f4072j = null;
                        dVar.f4073k = null;
                        dVar.f4075y = 5;
                        objB = j11116.b(dVar);
                        if (objB == obj3) {
                            return obj3;
                        }
                        bVar18 = bVar12;
                        aVar8 = aVar3;
                        bVar19 = bVar11;
                        eVar7 = eVar3;
                        bVar20 = bVar10;
                        gVar = (com.apple.android.music.download.g) objB;
                        Objects.toString(gVar);
                        long j11117 = aVar8.f87254h;
                        bVar18.getClass();
                        zB = b(bVar19, j11117);
                        if (!zB) {
                            Objects.toString(gVar);
                            p379s8.j.h();
                            if (gVar == com.apple.android.music.download.g.SDCARD) {
                                dVar.f4064a = bVar18;
                                dVar.f4065b = bVar20;
                                dVar.f4066c = eVar7;
                                dVar.f4067d = bVar19;
                                dVar.f4068e = aVar8;
                                dVar.f4075y = 6;
                                objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                                if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                    objF2 = Unit.f62964a;
                                }
                                if (objF2 == obj3) {
                                    return obj3;
                                }
                                bVar21 = bVar18;
                                long j11118 = aVar8.f87254h;
                                bVar21.getClass();
                                zB = b(bVar19, j11118);
                            }
                            if (!zB) {
                                aVar8.f87253g = null;
                                aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                                if (bVar19 != null) {
                                    aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                                } else {
                                    aVarA2 = null;
                                }
                                dVar3 = (p418u8.d) aVarA2;
                                if (dVar3 != null) {
                                    l = null;
                                } else {
                                    l = null;
                                }
                                long j11119 = bVar20.f6179a;
                                eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                                return aVar8;
                            }
                        }
                        i16 = bVar20.f6181c;
                        if (i16 == 1) {
                            aVar8.f87249c = 1;
                            return aVar8;
                        }
                        if (i16 != 2) {
                            aVar8.f87249c = 3;
                            return aVar8;
                        }
                        aVar8.f87249c = 2;
                        return aVar8;
                    }
                    str6 = str4;
                    str7 = str2;
                    PurchaseResponse.ErrorCode code10 = storeErrorCondition.getCode();
                    obj2 = obj4;
                    str8 = str3;
                    long extErrorCode4 = storeErrorCondition.getExtErrorCode();
                    String description7 = storeErrorCondition.getDescription();
                    dVar2 = dVar;
                    StringBuilder sb5 = new StringBuilder("storeErrCode: ");
                    sb5.append(code10);
                    sb5.append(" extErrCode: ");
                    sb5.append(extErrorCode4);
                    eVar3.a(new F8.a(B.a(sb5, " msg: ", description7)));
                    if (purchaseResponse.get_cancelsPurchaseBatch()) {
                        aVar3.a(h.CANCEL_BATCH);
                        long j122 = bVar10.f6179a;
                        PurchaseResponse.ErrorCode code11 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code11);
                        return aVar3;
                    }
                    i14 = a.f4050a[storeErrorCondition.getCode().ordinal()];
                    if (i14 == 1) {
                        aVar3.a(h.STORE_ERROR);
                        aVar3.f87259n = storeErrorCondition.getCode();
                        long j29 = bVar10.f6179a;
                        String description8 = storeErrorCondition.getDescription();
                        StringBuilder sbG8 = C1151a.g(j29, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                        sbG8.append(bVar10.f6180b);
                        sbG8.append(" name: ");
                        sbG8.append(bVar10.f6183e);
                        sbG8.append(" msg: ");
                        sbG8.append(description8);
                        K.c(Log.e("DownloadFactoryImpl", sbG8.toString()));
                    } else if (i14 != 2) {
                        long j210 = bVar10.f6179a;
                        PurchaseResponse.ErrorCode code12 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code12);
                        aVar3.a(h.RETRY_ITEM);
                        Unit unit11 = Unit.f62964a;
                    } else {
                        storeErrorCondition.getExtErrorCode();
                        long j211 = bVar10.f6179a;
                        storeErrorCondition.getDescription();
                        bVar12.getClass();
                        p144gc.d.d().getClass();
                        if (p144gc.d.f(context2)) {
                            hVar = h.RETRY_ITEM;
                        } else {
                            hVar = h.IGNORE;
                        }
                        aVar3.a(hVar);
                        Unit unit12 = Unit.f62964a;
                    }
                    str13 = str6;
                    str14 = str7;
                    str15 = str8;
                    aVar6 = null;
                    bVar12.getClass();
                    zC = c(bVar10);
                    j10 = bVar10.f6180b;
                    if (zC) {
                        aVar3.f87255i = j10 + ".m4v";
                    }
                    aVar3.f87247a = String.valueOf(j10);
                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                        l.d(str5);
                        p514z8.a aVar17 = aVar3;
                        kVar = new k(str5, str14, str13, str15, aVar17);
                        str17 = str5;
                        aVar7 = aVar17;
                        dVar = dVar2;
                        dVar.f4064a = bVar12;
                        dVar.f4065b = bVar10;
                        dVar.f4066c = eVar3;
                        dVar.f4067d = bVar11;
                        dVar.f4068e = aVar7;
                        dVar.f4069f = aVar6;
                        dVar.f4070g = str17;
                        dVar.f4071h = kVar;
                        dVar.f4072j = null;
                        dVar.f4073k = null;
                        dVar.f4075y = 4;
                        obj3 = obj2;
                        if (kVar.k(dVar) == obj3) {
                            return obj3;
                        }
                        bVar15 = bVar11;
                        eVar6 = eVar3;
                        bVar16 = bVar10;
                        bVar17 = bVar12;
                        hVar2 = kVar.f4101g;
                        if (hVar2 == null) {
                            bVar12 = bVar17;
                            bVar10 = bVar16;
                            eVar3 = eVar6;
                            bVar11 = bVar15;
                            aVar3 = aVar7;
                        } else {
                            if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                aVar7.getClass();
                                aVar7.f87258m = hVar2;
                                return aVar7;
                            }
                            if (aVar6 == null) {
                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                aVar7.a(h.STORE_ERROR);
                                return aVar7;
                            }
                            long j111110 = bVar16.f6179a;
                            bVar12 = bVar17;
                            bVar10 = bVar16;
                            eVar3 = eVar6;
                            bVar11 = bVar15;
                            aVar3 = aVar6;
                        }
                    } else {
                        str17 = str5;
                        obj3 = obj2;
                        dVar = dVar2;
                    }
                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                        aVar3.f87256j = str17;
                        i15 = bVar10.f6181c;
                        j11 = bVar10.f6180b;
                        if (i15 == 1) {
                            aVar3.f87255i = j11 + "_HQ.m4a";
                        } else if (i15 != 2) {
                            aVar3.f87255i = j11 + "_HQ.m4p";
                        } else {
                            aVar3.f87255i = j11 + "_HQ.m4a";
                        }
                        aVar3.l = AudioQuality.HIGH_QUALITY;
                    }
                    J j111111 = J.f60481a;
                    dVar.f4064a = bVar12;
                    dVar.f4065b = bVar10;
                    dVar.f4066c = eVar3;
                    dVar.f4067d = bVar11;
                    dVar.f4068e = aVar3;
                    dVar.f4069f = null;
                    dVar.f4070g = null;
                    dVar.f4071h = null;
                    dVar.f4072j = null;
                    dVar.f4073k = null;
                    dVar.f4075y = 5;
                    objB = j111111.b(dVar);
                    if (objB == obj3) {
                        return obj3;
                    }
                    bVar18 = bVar12;
                    aVar8 = aVar3;
                    bVar19 = bVar11;
                    eVar7 = eVar3;
                    bVar20 = bVar10;
                    gVar = (com.apple.android.music.download.g) objB;
                    Objects.toString(gVar);
                    long j111112 = aVar8.f87254h;
                    bVar18.getClass();
                    zB = b(bVar19, j111112);
                    if (!zB) {
                        Objects.toString(gVar);
                        p379s8.j.h();
                        if (gVar == com.apple.android.music.download.g.SDCARD) {
                            dVar.f4064a = bVar18;
                            dVar.f4065b = bVar20;
                            dVar.f4066c = eVar7;
                            dVar.f4067d = bVar19;
                            dVar.f4068e = aVar8;
                            dVar.f4075y = 6;
                            objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                            if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                objF2 = Unit.f62964a;
                            }
                            if (objF2 == obj3) {
                                return obj3;
                            }
                            bVar21 = bVar18;
                            long j111113 = aVar8.f87254h;
                            bVar21.getClass();
                            zB = b(bVar19, j111113);
                        }
                        if (!zB) {
                            aVar8.f87253g = null;
                            aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                            if (bVar19 != null) {
                                aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                            } else {
                                aVarA2 = null;
                            }
                            dVar3 = (p418u8.d) aVarA2;
                            if (dVar3 != null) {
                                l = null;
                            } else {
                                l = null;
                            }
                            long j111114 = bVar20.f6179a;
                            eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                            return aVar8;
                        }
                    }
                    i16 = bVar20.f6181c;
                    if (i16 == 1) {
                        aVar8.f87249c = 1;
                        return aVar8;
                    }
                    if (i16 != 2) {
                        aVar8.f87249c = 3;
                        return aVar8;
                    }
                    aVar8.f87249c = 2;
                    return aVar8;
                }
                return obj4;
            case 3:
                str4 = dVar.f4073k;
                str2 = dVar.f4072j;
                str3 = (String) dVar.f4071h;
                path = (String) dVar.f4070g;
                aVar3 = dVar.f4069f;
                bVar11 = (p418u8.b) dVar.f4068e;
                eVar3 = (B8.e) dVar.f4067d;
                bVar10 = (H8.b) dVar.f4066c;
                context2 = (Context) dVar.f4065b;
                bVar12 = dVar.f4064a;
                r.b(objB);
                str5 = path;
                purchaseResponse = (PurchaseResponse) objB;
                storeErrorCondition = purchaseResponse.get_error();
                if (storeErrorCondition == null) {
                    str6 = str4;
                    str7 = str2;
                    dVar2 = dVar;
                    obj2 = obj4;
                    str8 = str3;
                    listItems = purchaseResponse.items();
                    if (listItems.isEmpty()) {
                        purchaseItem = (PurchaseItem) v.d0(listItems);
                        if (purchaseItem != null) {
                            listAssets = purchaseItem.assets();
                        } else {
                            listAssets = null;
                        }
                        if (listAssets != null) {
                            size = listAssets.size();
                        } else {
                            size = 0;
                        }
                        eVar4 = bVar12.f4049a.get(z8.f.e.ASSET);
                        if (eVar4 instanceof p514z8.b) {
                            bVar13 = (p514z8.b) eVar4;
                        } else {
                            bVar13 = null;
                        }
                        strArr = p514z8.c.f87265b;
                        if (bVar13 != null) {
                            strArr2 = strArr;
                        } else {
                            strArr2 = strArr;
                        }
                        if (bVar13 != null) {
                            strArr3 = bVar13.f87262d;
                        } else {
                            strArr3 = p514z8.c.f87266c;
                        }
                        if (c(bVar10)) {
                            strArr2 = strArr3;
                        }
                        length = strArr2.length;
                        i10 = 0;
                        while (true) {
                            if (i10 < length) {
                                str16 = strArr2[i10];
                                i13 = 0;
                                while (true) {
                                    if (i13 < size) {
                                        if (listAssets != null) {
                                            purchaseAsset3 = listAssets.get(i13);
                                        } else {
                                            purchaseAsset3 = null;
                                        }
                                        i11 = 0;
                                        int i112 = length;
                                        if (purchaseAsset3 != null) {
                                            strArr4 = strArr;
                                            if (w.y(str16, purchaseAsset3.flavor(), true)) {
                                                d(aVar3, purchaseAsset3);
                                                aVar3.f87257k = purchaseAsset3.flavor();
                                                aVar3.f87248b = String.valueOf(purchaseAsset3.get_itemId());
                                                str11 = purchaseAsset3.get_hlsKeyServerProtocolType();
                                                str10 = purchaseAsset3.get_hlsKeyServerUrl();
                                                str9 = purchaseAsset3.get_hlsKeyCertUrl();
                                            }
                                        } else {
                                            strArr4 = strArr;
                                        }
                                        i13++;
                                        strArr = strArr4;
                                        length = i112;
                                    } else {
                                        i10++;
                                    }
                                }
                            } else {
                                strArr4 = strArr;
                                i11 = 0;
                                str9 = str6;
                                str10 = str7;
                                str11 = str8;
                            }
                        }
                        str12 = strArr4[i11];
                        i12 = i11;
                        while (true) {
                            if (i12 < size) {
                                if (listAssets != null) {
                                    purchaseAsset2 = listAssets.get(i12);
                                } else {
                                    purchaseAsset2 = null;
                                }
                                if (purchaseAsset2 != null) {
                                    list = listAssets;
                                    if (w.y(str12, purchaseAsset2.flavor(), true)) {
                                        aVar5 = new p514z8.a();
                                        d(aVar5, purchaseAsset2);
                                        aVar5.f87257k = purchaseAsset2.flavor();
                                        aVar5.f87248b = String.valueOf(purchaseAsset2.get_itemId());
                                    }
                                } else {
                                    list = listAssets;
                                }
                                i12++;
                                listAssets = list;
                            } else {
                                list = listAssets;
                                aVar5 = null;
                            }
                        }
                        if (!l.c(aVar3.f87257k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                            if (list != null) {
                                purchaseAsset = (PurchaseAsset) v.d0(list);
                            } else {
                                purchaseAsset = null;
                            }
                            if (purchaseAsset != null) {
                                d(aVar3, purchaseAsset);
                                aVar3.f87257k = purchaseAsset.flavor();
                            }
                        }
                        if (bVar11 != null) {
                            aVarA = bVar11.a(p418u8.a.EnumC0835a.NETWORK);
                        } else {
                            aVarA = null;
                        }
                        eVar5 = (p418u8.e) aVarA;
                        f10 = new F();
                        p144gc.d.d().getClass();
                        D10 = ((p262mb.b) p262mb.a.f()).d(context2);
                        f10.f62969a = D10;
                        if (D10.equalsIgnoreCase("wifi")) {
                            T element9 = f10.f62969a;
                            l.f(element9, "element");
                        } else {
                            bVar14 = p102ec.b.INSTANCE;
                            if (bVar14.p()) {
                                Eh.b.a(bVar14.q().j(new f(f10), Fh.a.f4432e));
                            }
                            T element10 = f10.f62969a;
                            l.f(element10, "element");
                        }
                        if (eVar5 != null) {
                            throw null;
                        }
                        Unit unit13 = Unit.f62964a;
                        str13 = str9;
                        str14 = str10;
                        str15 = str11;
                        aVar6 = aVar5;
                    } else {
                        StringBuilder sbG9 = C1151a.g(bVar10.f6179a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                        sbG9.append(bVar10.f6180b);
                        sbG9.append(" ");
                        K.c(Log.e("DownloadFactoryImpl", sbG9.toString()));
                    }
                    bVar12.getClass();
                    zC = c(bVar10);
                    j10 = bVar10.f6180b;
                    if (zC) {
                        aVar3.f87255i = j10 + ".m4v";
                    }
                    aVar3.f87247a = String.valueOf(j10);
                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                        l.d(str5);
                        p514z8.a aVar18 = aVar3;
                        kVar = new k(str5, str14, str13, str15, aVar18);
                        str17 = str5;
                        aVar7 = aVar18;
                        dVar = dVar2;
                        dVar.f4064a = bVar12;
                        dVar.f4065b = bVar10;
                        dVar.f4066c = eVar3;
                        dVar.f4067d = bVar11;
                        dVar.f4068e = aVar7;
                        dVar.f4069f = aVar6;
                        dVar.f4070g = str17;
                        dVar.f4071h = kVar;
                        dVar.f4072j = null;
                        dVar.f4073k = null;
                        dVar.f4075y = 4;
                        obj3 = obj2;
                        if (kVar.k(dVar) == obj3) {
                            return obj3;
                        }
                        bVar15 = bVar11;
                        eVar6 = eVar3;
                        bVar16 = bVar10;
                        bVar17 = bVar12;
                        hVar2 = kVar.f4101g;
                        if (hVar2 == null) {
                            bVar12 = bVar17;
                            bVar10 = bVar16;
                            eVar3 = eVar6;
                            bVar11 = bVar15;
                            aVar3 = aVar7;
                        } else {
                            if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                aVar7.getClass();
                                aVar7.f87258m = hVar2;
                                return aVar7;
                            }
                            if (aVar6 == null) {
                                eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                                aVar7.a(h.STORE_ERROR);
                                return aVar7;
                            }
                            long j111115 = bVar16.f6179a;
                            bVar12 = bVar17;
                            bVar10 = bVar16;
                            eVar3 = eVar6;
                            bVar11 = bVar15;
                            aVar3 = aVar6;
                        }
                    } else {
                        str17 = str5;
                        obj3 = obj2;
                        dVar = dVar2;
                    }
                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                        aVar3.f87256j = str17;
                        i15 = bVar10.f6181c;
                        j11 = bVar10.f6180b;
                        if (i15 == 1) {
                            aVar3.f87255i = j11 + "_HQ.m4a";
                        } else if (i15 != 2) {
                            aVar3.f87255i = j11 + "_HQ.m4p";
                        } else {
                            aVar3.f87255i = j11 + "_HQ.m4a";
                        }
                        aVar3.l = AudioQuality.HIGH_QUALITY;
                    }
                    J j111116 = J.f60481a;
                    dVar.f4064a = bVar12;
                    dVar.f4065b = bVar10;
                    dVar.f4066c = eVar3;
                    dVar.f4067d = bVar11;
                    dVar.f4068e = aVar3;
                    dVar.f4069f = null;
                    dVar.f4070g = null;
                    dVar.f4071h = null;
                    dVar.f4072j = null;
                    dVar.f4073k = null;
                    dVar.f4075y = 5;
                    objB = j111116.b(dVar);
                    if (objB == obj3) {
                        return obj3;
                    }
                    bVar18 = bVar12;
                    aVar8 = aVar3;
                    bVar19 = bVar11;
                    eVar7 = eVar3;
                    bVar20 = bVar10;
                    gVar = (com.apple.android.music.download.g) objB;
                    Objects.toString(gVar);
                    long j111117 = aVar8.f87254h;
                    bVar18.getClass();
                    zB = b(bVar19, j111117);
                    if (!zB) {
                        Objects.toString(gVar);
                        p379s8.j.h();
                        if (gVar == com.apple.android.music.download.g.SDCARD) {
                            dVar.f4064a = bVar18;
                            dVar.f4065b = bVar20;
                            dVar.f4066c = eVar7;
                            dVar.f4067d = bVar19;
                            dVar.f4068e = aVar8;
                            dVar.f4075y = 6;
                            objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                            if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                                objF2 = Unit.f62964a;
                            }
                            if (objF2 == obj3) {
                                return obj3;
                            }
                            bVar21 = bVar18;
                            long j111118 = aVar8.f87254h;
                            bVar21.getClass();
                            zB = b(bVar19, j111118);
                        }
                        if (!zB) {
                            aVar8.f87253g = null;
                            aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                            if (bVar19 != null) {
                                aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                            } else {
                                aVarA2 = null;
                            }
                            dVar3 = (p418u8.d) aVarA2;
                            if (dVar3 != null) {
                                l = null;
                            } else {
                                l = null;
                            }
                            long j111119 = bVar20.f6179a;
                            eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                            return aVar8;
                        }
                    }
                    i16 = bVar20.f6181c;
                    if (i16 == 1) {
                        aVar8.f87249c = 1;
                        return aVar8;
                    }
                    if (i16 != 2) {
                        aVar8.f87249c = 3;
                        return aVar8;
                    }
                    aVar8.f87249c = 2;
                    return aVar8;
                }
                str6 = str4;
                str7 = str2;
                PurchaseResponse.ErrorCode code13 = storeErrorCondition.getCode();
                obj2 = obj4;
                str8 = str3;
                long extErrorCode5 = storeErrorCondition.getExtErrorCode();
                String description9 = storeErrorCondition.getDescription();
                dVar2 = dVar;
                StringBuilder sb6 = new StringBuilder("storeErrCode: ");
                sb6.append(code13);
                sb6.append(" extErrCode: ");
                sb6.append(extErrorCode5);
                eVar3.a(new F8.a(B.a(sb6, " msg: ", description9)));
                if (purchaseResponse.get_cancelsPurchaseBatch()) {
                    aVar3.a(h.CANCEL_BATCH);
                    long j123 = bVar10.f6179a;
                    PurchaseResponse.ErrorCode code14 = storeErrorCondition.getCode();
                    storeErrorCondition.getExtErrorCode();
                    storeErrorCondition.getDescription();
                    Objects.toString(code14);
                    return aVar3;
                }
                i14 = a.f4050a[storeErrorCondition.getCode().ordinal()];
                if (i14 == 1) {
                    aVar3.a(h.STORE_ERROR);
                    aVar3.f87259n = storeErrorCondition.getCode();
                    long j212 = bVar10.f6179a;
                    String description10 = storeErrorCondition.getDescription();
                    StringBuilder sbG10 = C1151a.g(j212, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                    sbG10.append(bVar10.f6180b);
                    sbG10.append(" name: ");
                    sbG10.append(bVar10.f6183e);
                    sbG10.append(" msg: ");
                    sbG10.append(description10);
                    K.c(Log.e("DownloadFactoryImpl", sbG10.toString()));
                } else if (i14 != 2) {
                    long j213 = bVar10.f6179a;
                    PurchaseResponse.ErrorCode code15 = storeErrorCondition.getCode();
                    storeErrorCondition.getExtErrorCode();
                    storeErrorCondition.getDescription();
                    Objects.toString(code15);
                    aVar3.a(h.RETRY_ITEM);
                    Unit unit14 = Unit.f62964a;
                } else {
                    storeErrorCondition.getExtErrorCode();
                    long j214 = bVar10.f6179a;
                    storeErrorCondition.getDescription();
                    bVar12.getClass();
                    p144gc.d.d().getClass();
                    if (p144gc.d.f(context2)) {
                        hVar = h.RETRY_ITEM;
                    } else {
                        hVar = h.IGNORE;
                    }
                    aVar3.a(hVar);
                    Unit unit15 = Unit.f62964a;
                }
                str13 = str6;
                str14 = str7;
                str15 = str8;
                aVar6 = null;
                bVar12.getClass();
                zC = c(bVar10);
                j10 = bVar10.f6180b;
                if (zC) {
                    aVar3.f87255i = j10 + ".m4v";
                }
                aVar3.f87247a = String.valueOf(j10);
                if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                    l.d(str5);
                    p514z8.a aVar19 = aVar3;
                    kVar = new k(str5, str14, str13, str15, aVar19);
                    str17 = str5;
                    aVar7 = aVar19;
                    dVar = dVar2;
                    dVar.f4064a = bVar12;
                    dVar.f4065b = bVar10;
                    dVar.f4066c = eVar3;
                    dVar.f4067d = bVar11;
                    dVar.f4068e = aVar7;
                    dVar.f4069f = aVar6;
                    dVar.f4070g = str17;
                    dVar.f4071h = kVar;
                    dVar.f4072j = null;
                    dVar.f4073k = null;
                    dVar.f4075y = 4;
                    obj3 = obj2;
                    if (kVar.k(dVar) == obj3) {
                        return obj3;
                    }
                    bVar15 = bVar11;
                    eVar6 = eVar3;
                    bVar16 = bVar10;
                    bVar17 = bVar12;
                    hVar2 = kVar.f4101g;
                    if (hVar2 == null) {
                        bVar12 = bVar17;
                        bVar10 = bVar16;
                        eVar3 = eVar6;
                        bVar11 = bVar15;
                        aVar3 = aVar7;
                    } else {
                        if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                            eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                            aVar7.getClass();
                            aVar7.f87258m = hVar2;
                            return aVar7;
                        }
                        if (aVar6 == null) {
                            eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                            aVar7.a(h.STORE_ERROR);
                            return aVar7;
                        }
                        long j1111110 = bVar16.f6179a;
                        bVar12 = bVar17;
                        bVar10 = bVar16;
                        eVar3 = eVar6;
                        bVar11 = bVar15;
                        aVar3 = aVar6;
                    }
                } else {
                    str17 = str5;
                    obj3 = obj2;
                    dVar = dVar2;
                }
                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                    aVar3.f87256j = str17;
                    i15 = bVar10.f6181c;
                    j11 = bVar10.f6180b;
                    if (i15 == 1) {
                        aVar3.f87255i = j11 + "_HQ.m4a";
                    } else if (i15 != 2) {
                        aVar3.f87255i = j11 + "_HQ.m4p";
                    } else {
                        aVar3.f87255i = j11 + "_HQ.m4a";
                    }
                    aVar3.l = AudioQuality.HIGH_QUALITY;
                }
                J j1111111 = J.f60481a;
                dVar.f4064a = bVar12;
                dVar.f4065b = bVar10;
                dVar.f4066c = eVar3;
                dVar.f4067d = bVar11;
                dVar.f4068e = aVar3;
                dVar.f4069f = null;
                dVar.f4070g = null;
                dVar.f4071h = null;
                dVar.f4072j = null;
                dVar.f4073k = null;
                dVar.f4075y = 5;
                objB = j1111111.b(dVar);
                if (objB == obj3) {
                    return obj3;
                }
                bVar18 = bVar12;
                aVar8 = aVar3;
                bVar19 = bVar11;
                eVar7 = eVar3;
                bVar20 = bVar10;
                gVar = (com.apple.android.music.download.g) objB;
                Objects.toString(gVar);
                long j1111112 = aVar8.f87254h;
                bVar18.getClass();
                zB = b(bVar19, j1111112);
                if (!zB) {
                    Objects.toString(gVar);
                    p379s8.j.h();
                    if (gVar == com.apple.android.music.download.g.SDCARD) {
                        dVar.f4064a = bVar18;
                        dVar.f4065b = bVar20;
                        dVar.f4066c = eVar7;
                        dVar.f4067d = bVar19;
                        dVar.f4068e = aVar8;
                        dVar.f4075y = 6;
                        objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                        if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                            objF2 = Unit.f62964a;
                        }
                        if (objF2 == obj3) {
                            return obj3;
                        }
                        bVar21 = bVar18;
                        long j1111113 = aVar8.f87254h;
                        bVar21.getClass();
                        zB = b(bVar19, j1111113);
                    }
                    if (!zB) {
                        aVar8.f87253g = null;
                        aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                        if (bVar19 != null) {
                            aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                        } else {
                            aVarA2 = null;
                        }
                        dVar3 = (p418u8.d) aVarA2;
                        if (dVar3 != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        long j1111114 = bVar20.f6179a;
                        eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                        return aVar8;
                    }
                }
                i16 = bVar20.f6181c;
                if (i16 == 1) {
                    aVar8.f87249c = 1;
                    return aVar8;
                }
                if (i16 != 2) {
                    aVar8.f87249c = 3;
                    return aVar8;
                }
                aVar8.f87249c = 2;
                return aVar8;
            case 4:
                kVar = (k) dVar.f4071h;
                str17 = (String) dVar.f4070g;
                aVar6 = dVar.f4069f;
                aVar7 = (p514z8.a) dVar.f4068e;
                bVar15 = (p418u8.b) dVar.f4067d;
                eVar6 = (B8.e) dVar.f4066c;
                bVar16 = (H8.b) dVar.f4065b;
                bVar17 = dVar.f4064a;
                r.b(objB);
                obj3 = obj4;
                hVar2 = kVar.f4101g;
                if (hVar2 == null) {
                    bVar12 = bVar17;
                    bVar10 = bVar16;
                    eVar3 = eVar6;
                    bVar11 = bVar15;
                    aVar3 = aVar7;
                } else {
                    if (hVar2 != h.RETRY_DIFFERENT_FLAVOR) {
                        eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                        aVar7.getClass();
                        aVar7.f87258m = hVar2;
                        return aVar7;
                    }
                    if (aVar6 == null) {
                        eVar6.a(new F8.a(A.b.e("fetchAssetData set Asset Data failed: ", hVar2.name())));
                        aVar7.a(h.STORE_ERROR);
                        return aVar7;
                    }
                    long j1111115 = bVar16.f6179a;
                    bVar12 = bVar17;
                    bVar10 = bVar16;
                    eVar3 = eVar6;
                    bVar11 = bVar15;
                    aVar3 = aVar6;
                }
                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(aVar3.f87257k)) {
                    aVar3.f87256j = str17;
                    i15 = bVar10.f6181c;
                    j11 = bVar10.f6180b;
                    if (i15 == 1) {
                        aVar3.f87255i = j11 + "_HQ.m4a";
                    } else if (i15 != 2) {
                        aVar3.f87255i = j11 + "_HQ.m4p";
                    } else {
                        aVar3.f87255i = j11 + "_HQ.m4a";
                    }
                    aVar3.l = AudioQuality.HIGH_QUALITY;
                }
                J j1111116 = J.f60481a;
                dVar.f4064a = bVar12;
                dVar.f4065b = bVar10;
                dVar.f4066c = eVar3;
                dVar.f4067d = bVar11;
                dVar.f4068e = aVar3;
                dVar.f4069f = null;
                dVar.f4070g = null;
                dVar.f4071h = null;
                dVar.f4072j = null;
                dVar.f4073k = null;
                dVar.f4075y = 5;
                objB = j1111116.b(dVar);
                if (objB == obj3) {
                    return obj3;
                }
                bVar18 = bVar12;
                aVar8 = aVar3;
                bVar19 = bVar11;
                eVar7 = eVar3;
                bVar20 = bVar10;
                gVar = (com.apple.android.music.download.g) objB;
                Objects.toString(gVar);
                long j1111117 = aVar8.f87254h;
                bVar18.getClass();
                zB = b(bVar19, j1111117);
                if (!zB) {
                    Objects.toString(gVar);
                    p379s8.j.h();
                    if (gVar == com.apple.android.music.download.g.SDCARD) {
                        dVar.f4064a = bVar18;
                        dVar.f4065b = bVar20;
                        dVar.f4066c = eVar7;
                        dVar.f4067d = bVar19;
                        dVar.f4068e = aVar8;
                        dVar.f4075y = 6;
                        objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                        if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                            objF2 = Unit.f62964a;
                        }
                        if (objF2 == obj3) {
                            return obj3;
                        }
                        bVar21 = bVar18;
                        long j1111118 = aVar8.f87254h;
                        bVar21.getClass();
                        zB = b(bVar19, j1111118);
                    }
                    if (!zB) {
                        aVar8.f87253g = null;
                        aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                        if (bVar19 != null) {
                            aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                        } else {
                            aVarA2 = null;
                        }
                        dVar3 = (p418u8.d) aVarA2;
                        if (dVar3 != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        long j1111119 = bVar20.f6179a;
                        eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                        return aVar8;
                    }
                }
                i16 = bVar20.f6181c;
                if (i16 == 1) {
                    aVar8.f87249c = 1;
                    return aVar8;
                }
                if (i16 != 2) {
                    aVar8.f87249c = 3;
                    return aVar8;
                }
                aVar8.f87249c = 2;
                return aVar8;
            case 5:
                aVar8 = (p514z8.a) dVar.f4068e;
                bVar19 = (p418u8.b) dVar.f4067d;
                B8.e eVar15 = (B8.e) dVar.f4066c;
                H8.b bVar29 = (H8.b) dVar.f4065b;
                bVar18 = dVar.f4064a;
                r.b(objB);
                obj3 = obj4;
                eVar7 = eVar15;
                bVar20 = bVar29;
                gVar = (com.apple.android.music.download.g) objB;
                Objects.toString(gVar);
                long j11111110 = aVar8.f87254h;
                bVar18.getClass();
                zB = b(bVar19, j11111110);
                if (!zB) {
                    Objects.toString(gVar);
                    p379s8.j.h();
                    if (gVar == com.apple.android.music.download.g.SDCARD) {
                        dVar.f4064a = bVar18;
                        dVar.f4065b = bVar20;
                        dVar.f4066c = eVar7;
                        dVar.f4067d = bVar19;
                        dVar.f4068e = aVar8;
                        dVar.f4075y = 6;
                        objF2 = C1699g.f(C0.f13560a, new g(2, null), dVar);
                        if (objF2 != p129fi.a.COROUTINE_SUSPENDED) {
                            objF2 = Unit.f62964a;
                        }
                        if (objF2 == obj3) {
                            return obj3;
                        }
                        bVar21 = bVar18;
                        long j11111111 = aVar8.f87254h;
                        bVar21.getClass();
                        zB = b(bVar19, j11111111);
                    }
                    if (!zB) {
                        aVar8.f87253g = null;
                        aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                        if (bVar19 != null) {
                            aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                        } else {
                            aVarA2 = null;
                        }
                        dVar3 = (p418u8.d) aVarA2;
                        if (dVar3 != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        long j11111112 = bVar20.f6179a;
                        eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                        return aVar8;
                    }
                }
                i16 = bVar20.f6181c;
                if (i16 == 1) {
                    aVar8.f87249c = 1;
                    return aVar8;
                }
                if (i16 != 2) {
                    aVar8.f87249c = 3;
                    return aVar8;
                }
                aVar8.f87249c = 2;
                return aVar8;
            case 6:
                aVar8 = (p514z8.a) dVar.f4068e;
                bVar19 = (p418u8.b) dVar.f4067d;
                eVar7 = (B8.e) dVar.f4066c;
                bVar20 = (H8.b) dVar.f4065b;
                bVar21 = dVar.f4064a;
                r.b(objB);
                long j11111113 = aVar8.f87254h;
                bVar21.getClass();
                zB = b(bVar19, j11111113);
                if (!zB) {
                    aVar8.f87253g = null;
                    aVar8.a(h.FREE_SPACE_CONSTRAINT_ERROR);
                    if (bVar19 != null) {
                        aVarA2 = bVar19.a(p418u8.a.EnumC0835a.FREE_STORAGE);
                    } else {
                        aVarA2 = null;
                    }
                    dVar3 = (p418u8.d) aVarA2;
                    if (dVar3 != null) {
                        l = null;
                    } else {
                        l = null;
                    }
                    long j11111114 = bVar20.f6179a;
                    eVar7.a(new F8.a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + bVar20.f6180b + " endpoint: " + bVar20.f6181c + " type: " + bVar20.f6182d + " size: " + aVar8.f87254h + " freeSpace: " + l));
                    return aVar8;
                }
                i16 = bVar20.f6181c;
                if (i16 == 1) {
                    aVar8.f87249c = 1;
                    return aVar8;
                }
                if (i16 != 2) {
                    aVar8.f87249c = 3;
                    return aVar8;
                }
                aVar8.f87249c = 2;
                return aVar8;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static boolean b(p418u8.b bVar, long j10) {
        p418u8.d dVar = (p418u8.d) (bVar != null ? bVar.a(p418u8.a.EnumC0835a.FREE_STORAGE) : null);
        if (dVar == null) {
            return true;
        }
        p494y8.b bVar2 = dVar.f76502b;
        return (bVar2 != null ? bVar2.a() : Long.MAX_VALUE) > j10;
    }

    public static boolean c(H8.b bVar) {
        int i10 = bVar.f6182d;
        return i10 == 2 || i10 == 30 || i10 == 27;
    }

    public static void d(p514z8.a aVar, PurchaseAsset purchaseAsset) {
        if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(purchaseAsset.flavor())) {
            aVar.f87260o = purchaseAsset.url();
            return;
        }
        aVar.f87254h = purchaseAsset.fileSize();
        purchaseAsset.downloadKey();
        aVar.f87253g = purchaseAsset.url();
        for (Long l : purchaseAsset.sinfIdentifiers()) {
            long jLongValue = l.longValue();
            byte[] bArrSinfById = purchaseAsset.sinfById(jLongValue);
            if (bArrSinfById != null && bArrSinfById.length != 0) {
                aVar.f87250d.put(Integer.valueOf((int) jLongValue), bArrSinfById);
            }
            byte[] bArrSinf2ById = purchaseAsset.sinf2ById(jLongValue);
            if (bArrSinf2ById != null && bArrSinf2ById.length != 0) {
                aVar.f87251e.put(Integer.valueOf((int) jLongValue), bArrSinf2ById);
            }
            byte[] bArrDpInfoById = purchaseAsset.dpInfoById(jLongValue);
            if (bArrDpInfoById != null && bArrDpInfoById.length != 0) {
                aVar.f87252f.put(Integer.valueOf((int) jLongValue), bArrDpInfoById);
            }
        }
        List<String> listHashStrings = purchaseAsset.hashStrings();
        if (listHashStrings.isEmpty()) {
            return;
        }
    }
}

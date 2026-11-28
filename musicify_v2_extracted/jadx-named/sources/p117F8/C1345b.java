package p117F8;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.player.mediasource.PurchaseAsset;
import com.apple.android.music.playback.player.mediasource.PurchaseItem;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import ec.EnumC18267b;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p030B8.InterfaceC0269e;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p149Gj.C1732w;
import p150H.C1787a;
import p159H8.C1909b;
import p195J3.C2446B;
import p292Nj.C4045C0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p658gc.C18715d;
import p712ja.C19383J;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p870s8.C23119a;
import p870s8.C23128j;
import p895u8.C23430a;
import p895u8.C23432c;
import p895u8.C23433d;
import p895u8.C23434e;
import p895u8.InterfaceC23431b;
import p971y8.C25334b;
import p992z8.C25755a;
import p992z8.C25756b;
import p992z8.C25757c;
import p992z8.C25759e;
import p992z8.InterfaceC25760f;

/* JADX INFO: renamed from: F8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1345b {

    /* JADX INFO: renamed from: a */
    public final Map<InterfaceC25760f.e, C25759e> f4063a = C10056H.m14325t(new Pair(InterfaceC25760f.e.ARTWORK, new C25759e(6)), new Pair(InterfaceC25760f.e.ASSET, new C25756b()));

    /* JADX INFO: renamed from: F8.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4064a;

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
            f4064a = iArr;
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
    /* JADX INFO: renamed from: a */
    public static final Object m2265a(C1345b c1345b, DownloadService downloadService, C1909b c1909b, C23119a c23119a, C23432c c23432c, AbstractC18775c abstractC18775c) throws Throwable {
        C1347d c1347d;
        C25755a c25755a;
        C1345b c1345b2;
        File fileM16286b;
        InterfaceC23431b interfaceC23431b;
        Object obj;
        InterfaceC0269e interfaceC0269e;
        Context context;
        Context context2;
        C1345b c1345b3;
        C25755a c25755a2;
        C1909b c1909b2;
        InterfaceC23431b interfaceC23431b2;
        InterfaceC0269e interfaceC0269e2;
        C25755a c25755a3;
        C1345b c1345b4;
        String path;
        String downloadParams;
        String str;
        C1345b c1345b5;
        Object objM6224f;
        C1909b c1909b3;
        InterfaceC23431b interfaceC23431b3;
        String str2;
        String str3;
        InterfaceC0269e interfaceC0269e3;
        C1345b c1345b6;
        String str4;
        String downloadParams2;
        String str5;
        PurchaseResponse purchaseResponse;
        PurchaseResponse.StoreErrorCondition storeErrorCondition;
        String str6;
        String str7;
        C1347d c1347d2;
        Object obj2;
        String str8;
        List<PurchaseItem> listItems;
        PurchaseItem purchaseItem;
        List<PurchaseAsset> listAssets;
        int size;
        C25759e c25759e;
        C25756b c25756b;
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
        C25755a c25755a4;
        C23430a c23430aMo29722a;
        C23434e c23434e;
        C19964F c19964f;
        ?? Mo27162d;
        EnumC18267b enumC18267b;
        String str13;
        String str14;
        String str15;
        C25755a c25755a5;
        PurchaseAsset purchaseAsset;
        PurchaseAsset purchaseAsset2;
        String str16;
        int i13;
        PurchaseAsset purchaseAsset3;
        boolean zM2267c;
        long j10;
        String str17;
        Object obj3;
        C1354k c1354k;
        C25755a c25755a6;
        InterfaceC23431b interfaceC23431b4;
        InterfaceC0269e interfaceC0269e4;
        C1909b c1909b4;
        C1345b c1345b7;
        int i14;
        EnumC1351h enumC1351h;
        C1345b c1345b8;
        C25755a c25755a7;
        InterfaceC23431b interfaceC23431b5;
        InterfaceC0269e interfaceC0269e5;
        C1909b c1909b5;
        int i15;
        long j11;
        EnumC1351h enumC1351h2;
        EnumC12368g enumC12368g;
        boolean zM2266b;
        Object objM6224f2;
        C1345b c1345b9;
        int i16;
        C23430a c23430aMo29722a2;
        C23433d c23433d;
        Long l;
        C25334b c25334b;
        C1909b c1909b6 = c1909b;
        if (abstractC18775c instanceof C1347d) {
            c1347d = (C1347d) abstractC18775c;
            int i17 = c1347d.f4090y;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                c1347d.f4090y = i17 - Integer.MIN_VALUE;
            } else {
                c1347d = new C1347d(c1345b, abstractC18775c);
            }
        } else {
            c1347d = new C1347d(c1345b, abstractC18775c);
        }
        Object objM25695b = c1347d.f4088l;
        Object obj4 = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c1347d.f4090y) {
            case 0:
                C8541r.m11034b(objM25695b);
                c25755a = new C25755a();
                long j12 = c1909b6.f6232a;
                File fileM16286b2 = C12348a.m16286b(downloadService);
                C19383J c19383j = C19383J.f62054a;
                c1347d.f4078a = c1345b;
                c1347d.f4079b = downloadService;
                c1347d.f4080c = c1909b6;
                c1347d.f4081d = c23119a;
                c1347d.f4082e = c23432c;
                c1347d.f4083f = c25755a;
                c1347d.f4084g = fileM16286b2;
                c1347d.f4090y = 1;
                Object objM25695b2 = c19383j.m25695b(c1347d);
                if (objM25695b2 != obj4) {
                    c1345b2 = c1345b;
                    fileM16286b = fileM16286b2;
                    interfaceC23431b = c23432c;
                    obj = objM25695b2;
                    interfaceC0269e = c23119a;
                    context = downloadService;
                    EnumC12368g enumC12368g2 = (EnumC12368g) obj;
                    Objects.toString(fileM16286b);
                    if (fileM16286b == null || enumC12368g2 != EnumC12368g.SDCARD || C23128j.m29427h()) {
                        context2 = context;
                        c1345b3 = c1345b2;
                        c25755a2 = c25755a;
                        if (fileM16286b == null) {
                            interfaceC0269e.mo522a(new C1344a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                            c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                            return c25755a2;
                        }
                        path = fileM16286b.getPath();
                        if (c1909b6.f6234c == 1 || (downloadParams2 = c1909b6.getDownloadParams()) == null || downloadParams2.length() == 0) {
                            downloadParams = null;
                        } else {
                            downloadParams = c1909b6.getDownloadParams();
                        }
                        c1345b3.getClass();
                        if (m2267c(c1909b6)) {
                            str = "V";
                        } else {
                            str = "S";
                        }
                        String str18 = str;
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C1348e c1348e = new C1348e(c1345b3, c1909b6, str18, downloadParams, null);
                        c1345b5 = c1345b3;
                        c1347d.f4078a = c1345b5;
                        c1347d.f4079b = context2;
                        c1347d.f4080c = c1909b6;
                        c1347d.f4081d = interfaceC0269e;
                        c1347d.f4082e = interfaceC23431b;
                        c1347d.f4083f = c25755a2;
                        c1347d.f4084g = path;
                        c1347d.f4085h = "";
                        c1347d.f4086j = "";
                        c1347d.f4087k = "";
                        c1347d.f4090y = 3;
                        objM6224f = C4101g.m6224f(executorC7857b, c1348e, c1347d);
                        if (objM6224f != obj4) {
                            c1909b3 = c1909b6;
                            interfaceC23431b3 = interfaceC23431b;
                            str2 = "";
                            str3 = str2;
                            interfaceC0269e3 = interfaceC0269e;
                            c1345b6 = c1345b5;
                            objM25695b = objM6224f;
                            str4 = str3;
                            str5 = path;
                            purchaseResponse = (PurchaseResponse) objM25695b;
                            storeErrorCondition = purchaseResponse.get_error();
                            if (storeErrorCondition == null) {
                                str6 = str4;
                                str7 = str2;
                                c1347d2 = c1347d;
                                obj2 = obj4;
                                str8 = str3;
                                listItems = purchaseResponse.items();
                                if (listItems.isEmpty()) {
                                    StringBuilder sbM3021g = C1787a.m3021g(c1909b3.f6232a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                                    sbM3021g.append(c1909b3.f6233b);
                                    sbM3021g.append(" ");
                                    C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g.toString()));
                                } else {
                                    purchaseItem = (PurchaseItem) C10083v.m14448d0(listItems);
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
                                    c25759e = c1345b6.f4063a.get(InterfaceC25760f.e.ASSET);
                                    if (c25759e instanceof C25756b) {
                                        c25756b = (C25756b) c25759e;
                                    } else {
                                        c25756b = null;
                                    }
                                    strArr = C25757c.f89211b;
                                    if (c25756b != null || (strArr2 = c25756b.f89209e) == null) {
                                        strArr2 = strArr;
                                    }
                                    if (c25756b != null) {
                                        strArr3 = c25756b.f89208d;
                                    } else {
                                        strArr3 = C25757c.f89212c;
                                    }
                                    if (m2267c(c1909b3)) {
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
                                                        if (C1732w.m2980y(str16, purchaseAsset3.flavor(), true)) {
                                                            m2268d(c25755a2, purchaseAsset3);
                                                            c25755a2.f89202k = purchaseAsset3.flavor();
                                                            c25755a2.f89193b = String.valueOf(purchaseAsset3.get_itemId());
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
                                                if (C1732w.m2980y(str12, purchaseAsset2.flavor(), true)) {
                                                    c25755a4 = new C25755a();
                                                    m2268d(c25755a4, purchaseAsset2);
                                                    c25755a4.f89202k = purchaseAsset2.flavor();
                                                    c25755a4.f89193b = String.valueOf(purchaseAsset2.get_itemId());
                                                }
                                            } else {
                                                list = listAssets;
                                            }
                                            i12++;
                                            listAssets = list;
                                        } else {
                                            list = listAssets;
                                            c25755a4 = null;
                                        }
                                    }
                                    if (!C19981l.m26521c(c25755a2.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) && c25755a2.f89198g == null) {
                                        if (list != null) {
                                            purchaseAsset = (PurchaseAsset) C10083v.m14448d0(list);
                                        } else {
                                            purchaseAsset = null;
                                        }
                                        if (purchaseAsset != null) {
                                            m2268d(c25755a2, purchaseAsset);
                                            c25755a2.f89202k = purchaseAsset.flavor();
                                        }
                                    }
                                    if (interfaceC23431b3 != null) {
                                        c23430aMo29722a = interfaceC23431b3.mo29722a(C23430a.a.NETWORK);
                                    } else {
                                        c23430aMo29722a = null;
                                    }
                                    c23434e = (C23434e) c23430aMo29722a;
                                    c19964f = new C19964F();
                                    C18715d.m24829d().getClass();
                                    Mo27162d = ((C20602b) InterfaceC20601a.m27159f()).mo27162d(context2);
                                    c19964f.f64587a = Mo27162d;
                                    if (Mo27162d.equalsIgnoreCase("wifi")) {
                                        T element = c19964f.f64587a;
                                        C19981l.m26524f(element, "element");
                                    } else {
                                        enumC18267b = EnumC18267b.INSTANCE;
                                        if (enumC18267b.m24273p()) {
                                            EnumC1101b.m1809a(enumC18267b.m24274q().m32279j(new C1349f(c19964f), C1434a.f4452e));
                                        }
                                        T element2 = c19964f.f64587a;
                                        C19981l.m26524f(element2, "element");
                                    }
                                    if (c23434e != null) {
                                        throw null;
                                    }
                                    Unit unit = Unit.f64582a;
                                    str13 = str9;
                                    str14 = str10;
                                    str15 = str11;
                                    c25755a5 = c25755a4;
                                }
                                c1345b6.getClass();
                                zM2267c = m2267c(c1909b3);
                                j10 = c1909b3.f6233b;
                                if (zM2267c) {
                                    c25755a2.f89200i = j10 + ".m4v";
                                }
                                c25755a2.f89192a = String.valueOf(j10);
                                if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                    C19981l.m26522d(str5);
                                    C25755a c25755a8 = c25755a2;
                                    c1354k = new C1354k(str5, str14, str13, str15, c25755a8);
                                    str17 = str5;
                                    c25755a6 = c25755a8;
                                    c1347d = c1347d2;
                                    c1347d.f4078a = c1345b6;
                                    c1347d.f4079b = c1909b3;
                                    c1347d.f4080c = interfaceC0269e3;
                                    c1347d.f4081d = interfaceC23431b3;
                                    c1347d.f4082e = c25755a6;
                                    c1347d.f4083f = c25755a5;
                                    c1347d.f4084g = str17;
                                    c1347d.f4085h = c1354k;
                                    c1347d.f4086j = null;
                                    c1347d.f4087k = null;
                                    c1347d.f4090y = 4;
                                    obj3 = obj2;
                                    if (c1354k.m2279k(c1347d) == obj3) {
                                        return obj3;
                                    }
                                    interfaceC23431b4 = interfaceC23431b3;
                                    interfaceC0269e4 = interfaceC0269e3;
                                    c1909b4 = c1909b3;
                                    c1345b7 = c1345b6;
                                    enumC1351h2 = c1354k.f4116g;
                                    if (enumC1351h2 == null) {
                                        c1345b6 = c1345b7;
                                        c1909b3 = c1909b4;
                                        interfaceC0269e3 = interfaceC0269e4;
                                        interfaceC23431b3 = interfaceC23431b4;
                                        c25755a2 = c25755a6;
                                    } else {
                                        if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                            interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                            c25755a6.getClass();
                                            c25755a6.f89204m = enumC1351h2;
                                            return c25755a6;
                                        }
                                        if (c25755a5 == null) {
                                            interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                            c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                            return c25755a6;
                                        }
                                        long j13 = c1909b4.f6232a;
                                        c1345b6 = c1345b7;
                                        c1909b3 = c1909b4;
                                        interfaceC0269e3 = interfaceC0269e4;
                                        interfaceC23431b3 = interfaceC23431b4;
                                        c25755a2 = c25755a5;
                                    }
                                } else {
                                    str17 = str5;
                                    obj3 = obj2;
                                    c1347d = c1347d2;
                                }
                                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                    c25755a2.f89201j = str17;
                                    i15 = c1909b3.f6234c;
                                    j11 = c1909b3.f6233b;
                                    if (i15 == 1) {
                                        c25755a2.f89200i = j11 + "_HQ.m4a";
                                    } else if (i15 != 2) {
                                        c25755a2.f89200i = j11 + "_HQ.m4p";
                                    } else {
                                        c25755a2.f89200i = j11 + "_HQ.m4a";
                                    }
                                    c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                                }
                                C19383J c19383j2 = C19383J.f62054a;
                                c1347d.f4078a = c1345b6;
                                c1347d.f4079b = c1909b3;
                                c1347d.f4080c = interfaceC0269e3;
                                c1347d.f4081d = interfaceC23431b3;
                                c1347d.f4082e = c25755a2;
                                c1347d.f4083f = null;
                                c1347d.f4084g = null;
                                c1347d.f4085h = null;
                                c1347d.f4086j = null;
                                c1347d.f4087k = null;
                                c1347d.f4090y = 5;
                                objM25695b = c19383j2.m25695b(c1347d);
                                if (objM25695b == obj3) {
                                    return obj3;
                                }
                                c1345b8 = c1345b6;
                                c25755a7 = c25755a2;
                                interfaceC23431b5 = interfaceC23431b3;
                                interfaceC0269e5 = interfaceC0269e3;
                                c1909b5 = c1909b3;
                                enumC12368g = (EnumC12368g) objM25695b;
                                Objects.toString(enumC12368g);
                                long j14 = c25755a7.f89199h;
                                c1345b8.getClass();
                                zM2266b = m2266b(interfaceC23431b5, j14);
                                if (!zM2266b) {
                                    Objects.toString(enumC12368g);
                                    C23128j.m29427h();
                                    if (enumC12368g == EnumC12368g.SDCARD && !C23128j.m29427h()) {
                                        c1347d.f4078a = c1345b8;
                                        c1347d.f4079b = c1909b5;
                                        c1347d.f4080c = interfaceC0269e5;
                                        c1347d.f4081d = interfaceC23431b5;
                                        c1347d.f4082e = c25755a7;
                                        c1347d.f4090y = 6;
                                        objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                                        if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM6224f2 = Unit.f64582a;
                                        }
                                        if (objM6224f2 == obj3) {
                                            return obj3;
                                        }
                                        c1345b9 = c1345b8;
                                        long j15 = c25755a7.f89199h;
                                        c1345b9.getClass();
                                        zM2266b = m2266b(interfaceC23431b5, j15);
                                    }
                                    if (!zM2266b) {
                                        c25755a7.f89198g = null;
                                        c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                                        if (interfaceC23431b5 != null) {
                                            c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                                        } else {
                                            c23430aMo29722a2 = null;
                                        }
                                        c23433d = (C23433d) c23430aMo29722a2;
                                        if (c23433d != null || (c25334b = c23433d.f78250b) == null) {
                                            l = null;
                                        } else {
                                            l = new Long(c25334b.m31379a());
                                        }
                                        long j16 = c1909b5.f6232a;
                                        interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                                        return c25755a7;
                                    }
                                }
                                i16 = c1909b5.f6234c;
                                if (i16 == 1) {
                                    c25755a7.f89194c = 1;
                                    return c25755a7;
                                }
                                if (i16 != 2) {
                                    c25755a7.f89194c = 3;
                                    return c25755a7;
                                }
                                c25755a7.f89194c = 2;
                                return c25755a7;
                            }
                            str6 = str4;
                            str7 = str2;
                            PurchaseResponse.ErrorCode code = storeErrorCondition.getCode();
                            obj2 = obj4;
                            str8 = str3;
                            long extErrorCode = storeErrorCondition.getExtErrorCode();
                            String description = storeErrorCondition.getDescription();
                            c1347d2 = c1347d;
                            StringBuilder sb2 = new StringBuilder("storeErrCode: ");
                            sb2.append(code);
                            sb2.append(" extErrCode: ");
                            sb2.append(extErrorCode);
                            interfaceC0269e3.mo522a(new C1344a(C2446B.m3847a(sb2, " msg: ", description)));
                            if (purchaseResponse.get_cancelsPurchaseBatch()) {
                                c25755a2.m32180a(EnumC1351h.CANCEL_BATCH);
                                long j17 = c1909b3.f6232a;
                                PurchaseResponse.ErrorCode code2 = storeErrorCondition.getCode();
                                storeErrorCondition.getExtErrorCode();
                                storeErrorCondition.getDescription();
                                Objects.toString(code2);
                                return c25755a2;
                            }
                            i14 = a.f4064a[storeErrorCondition.getCode().ordinal()];
                            if (i14 == 1) {
                                c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                                c25755a2.f89205n = storeErrorCondition.getCode();
                                long j18 = c1909b3.f6232a;
                                String description2 = storeErrorCondition.getDescription();
                                StringBuilder sbM3021g2 = C1787a.m3021g(j18, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                                sbM3021g2.append(c1909b3.f6233b);
                                sbM3021g2.append(" name: ");
                                sbM3021g2.append(c1909b3.f6236e);
                                sbM3021g2.append(" msg: ");
                                sbM3021g2.append(description2);
                                C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g2.toString()));
                            } else if (i14 != 2) {
                                long j19 = c1909b3.f6232a;
                                PurchaseResponse.ErrorCode code3 = storeErrorCondition.getCode();
                                storeErrorCondition.getExtErrorCode();
                                storeErrorCondition.getDescription();
                                Objects.toString(code3);
                                c25755a2.m32180a(EnumC1351h.RETRY_ITEM);
                                Unit unit2 = Unit.f64582a;
                            } else {
                                storeErrorCondition.getExtErrorCode();
                                long j20 = c1909b3.f6232a;
                                storeErrorCondition.getDescription();
                                c1345b6.getClass();
                                C18715d.m24829d().getClass();
                                if (C18715d.m24831f(context2)) {
                                    enumC1351h = EnumC1351h.RETRY_ITEM;
                                } else {
                                    enumC1351h = EnumC1351h.IGNORE;
                                }
                                c25755a2.m32180a(enumC1351h);
                                Unit unit3 = Unit.f64582a;
                            }
                            str13 = str6;
                            str14 = str7;
                            str15 = str8;
                            c25755a5 = null;
                            c1345b6.getClass();
                            zM2267c = m2267c(c1909b3);
                            j10 = c1909b3.f6233b;
                            if (zM2267c) {
                                c25755a2.f89200i = j10 + ".m4v";
                            }
                            c25755a2.f89192a = String.valueOf(j10);
                            if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                C19981l.m26522d(str5);
                                C25755a c25755a9 = c25755a2;
                                c1354k = new C1354k(str5, str14, str13, str15, c25755a9);
                                str17 = str5;
                                c25755a6 = c25755a9;
                                c1347d = c1347d2;
                                c1347d.f4078a = c1345b6;
                                c1347d.f4079b = c1909b3;
                                c1347d.f4080c = interfaceC0269e3;
                                c1347d.f4081d = interfaceC23431b3;
                                c1347d.f4082e = c25755a6;
                                c1347d.f4083f = c25755a5;
                                c1347d.f4084g = str17;
                                c1347d.f4085h = c1354k;
                                c1347d.f4086j = null;
                                c1347d.f4087k = null;
                                c1347d.f4090y = 4;
                                obj3 = obj2;
                                if (c1354k.m2279k(c1347d) == obj3) {
                                    return obj3;
                                }
                                interfaceC23431b4 = interfaceC23431b3;
                                interfaceC0269e4 = interfaceC0269e3;
                                c1909b4 = c1909b3;
                                c1345b7 = c1345b6;
                                enumC1351h2 = c1354k.f4116g;
                                if (enumC1351h2 == null) {
                                    c1345b6 = c1345b7;
                                    c1909b3 = c1909b4;
                                    interfaceC0269e3 = interfaceC0269e4;
                                    interfaceC23431b3 = interfaceC23431b4;
                                    c25755a2 = c25755a6;
                                } else {
                                    if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                        interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                        c25755a6.getClass();
                                        c25755a6.f89204m = enumC1351h2;
                                        return c25755a6;
                                    }
                                    if (c25755a5 == null) {
                                        interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                        c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                        return c25755a6;
                                    }
                                    long j110 = c1909b4.f6232a;
                                    c1345b6 = c1345b7;
                                    c1909b3 = c1909b4;
                                    interfaceC0269e3 = interfaceC0269e4;
                                    interfaceC23431b3 = interfaceC23431b4;
                                    c25755a2 = c25755a5;
                                }
                            } else {
                                str17 = str5;
                                obj3 = obj2;
                                c1347d = c1347d2;
                            }
                            if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                c25755a2.f89201j = str17;
                                i15 = c1909b3.f6234c;
                                j11 = c1909b3.f6233b;
                                if (i15 == 1) {
                                    c25755a2.f89200i = j11 + "_HQ.m4a";
                                } else if (i15 != 2) {
                                    c25755a2.f89200i = j11 + "_HQ.m4p";
                                } else {
                                    c25755a2.f89200i = j11 + "_HQ.m4a";
                                }
                                c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                            }
                            C19383J c19383j3 = C19383J.f62054a;
                            c1347d.f4078a = c1345b6;
                            c1347d.f4079b = c1909b3;
                            c1347d.f4080c = interfaceC0269e3;
                            c1347d.f4081d = interfaceC23431b3;
                            c1347d.f4082e = c25755a2;
                            c1347d.f4083f = null;
                            c1347d.f4084g = null;
                            c1347d.f4085h = null;
                            c1347d.f4086j = null;
                            c1347d.f4087k = null;
                            c1347d.f4090y = 5;
                            objM25695b = c19383j3.m25695b(c1347d);
                            if (objM25695b == obj3) {
                                return obj3;
                            }
                            c1345b8 = c1345b6;
                            c25755a7 = c25755a2;
                            interfaceC23431b5 = interfaceC23431b3;
                            interfaceC0269e5 = interfaceC0269e3;
                            c1909b5 = c1909b3;
                            enumC12368g = (EnumC12368g) objM25695b;
                            Objects.toString(enumC12368g);
                            long j111 = c25755a7.f89199h;
                            c1345b8.getClass();
                            zM2266b = m2266b(interfaceC23431b5, j111);
                            if (!zM2266b) {
                                Objects.toString(enumC12368g);
                                C23128j.m29427h();
                                if (enumC12368g == EnumC12368g.SDCARD) {
                                    c1347d.f4078a = c1345b8;
                                    c1347d.f4079b = c1909b5;
                                    c1347d.f4080c = interfaceC0269e5;
                                    c1347d.f4081d = interfaceC23431b5;
                                    c1347d.f4082e = c25755a7;
                                    c1347d.f4090y = 6;
                                    objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                                    if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM6224f2 = Unit.f64582a;
                                    }
                                    if (objM6224f2 == obj3) {
                                        return obj3;
                                    }
                                    c1345b9 = c1345b8;
                                    long j112 = c25755a7.f89199h;
                                    c1345b9.getClass();
                                    zM2266b = m2266b(interfaceC23431b5, j112);
                                }
                                if (!zM2266b) {
                                    c25755a7.f89198g = null;
                                    c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                                    if (interfaceC23431b5 != null) {
                                        c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                                    } else {
                                        c23430aMo29722a2 = null;
                                    }
                                    c23433d = (C23433d) c23430aMo29722a2;
                                    if (c23433d != null) {
                                        l = null;
                                    } else {
                                        l = null;
                                    }
                                    long j113 = c1909b5.f6232a;
                                    interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                                    return c25755a7;
                                }
                            }
                            i16 = c1909b5.f6234c;
                            if (i16 == 1) {
                                c25755a7.f89194c = 1;
                                return c25755a7;
                            }
                            if (i16 != 2) {
                                c25755a7.f89194c = 3;
                                return c25755a7;
                            }
                            c25755a7.f89194c = 2;
                            return c25755a7;
                        }
                    } else {
                        c1347d.f4078a = c1345b2;
                        c1347d.f4079b = context;
                        c1347d.f4080c = c1909b6;
                        c1347d.f4081d = interfaceC0269e;
                        c1347d.f4082e = interfaceC23431b;
                        c1347d.f4083f = c25755a;
                        c1347d.f4084g = null;
                        c1347d.f4090y = 2;
                        c1345b2.getClass();
                        Object objM6224f3 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                        if (objM6224f3 != obj4) {
                            objM6224f3 = Unit.f64582a;
                        }
                        if (objM6224f3 != obj4) {
                            InterfaceC0269e interfaceC0269e6 = interfaceC0269e;
                            c1909b2 = c1909b6;
                            interfaceC23431b2 = interfaceC23431b;
                            interfaceC0269e2 = interfaceC0269e6;
                            c25755a3 = c25755a;
                            context2 = context;
                            c1345b4 = c1345b2;
                            InterfaceC0269e interfaceC0269e7 = interfaceC0269e2;
                            interfaceC23431b = interfaceC23431b2;
                            c1909b6 = c1909b2;
                            interfaceC0269e = interfaceC0269e7;
                            c25755a2 = c25755a3;
                            fileM16286b = C12348a.m16286b(context2);
                            c1345b3 = c1345b4;
                            if (fileM16286b == null) {
                                interfaceC0269e.mo522a(new C1344a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                                c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                                return c25755a2;
                            }
                            path = fileM16286b.getPath();
                            if (c1909b6.f6234c == 1) {
                                downloadParams = null;
                            } else {
                                downloadParams = null;
                            }
                            c1345b3.getClass();
                            if (m2267c(c1909b6)) {
                                str = "V";
                            } else {
                                str = "S";
                            }
                            String str19 = str;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C1348e c1348e2 = new C1348e(c1345b3, c1909b6, str19, downloadParams, null);
                            c1345b5 = c1345b3;
                            c1347d.f4078a = c1345b5;
                            c1347d.f4079b = context2;
                            c1347d.f4080c = c1909b6;
                            c1347d.f4081d = interfaceC0269e;
                            c1347d.f4082e = interfaceC23431b;
                            c1347d.f4083f = c25755a2;
                            c1347d.f4084g = path;
                            c1347d.f4085h = "";
                            c1347d.f4086j = "";
                            c1347d.f4087k = "";
                            c1347d.f4090y = 3;
                            objM6224f = C4101g.m6224f(executorC7857b2, c1348e2, c1347d);
                            if (objM6224f != obj4) {
                                c1909b3 = c1909b6;
                                interfaceC23431b3 = interfaceC23431b;
                                str2 = "";
                                str3 = str2;
                                interfaceC0269e3 = interfaceC0269e;
                                c1345b6 = c1345b5;
                                objM25695b = objM6224f;
                                str4 = str3;
                                str5 = path;
                                purchaseResponse = (PurchaseResponse) objM25695b;
                                storeErrorCondition = purchaseResponse.get_error();
                                if (storeErrorCondition == null) {
                                    str6 = str4;
                                    str7 = str2;
                                    c1347d2 = c1347d;
                                    obj2 = obj4;
                                    str8 = str3;
                                    listItems = purchaseResponse.items();
                                    if (listItems.isEmpty()) {
                                        purchaseItem = (PurchaseItem) C10083v.m14448d0(listItems);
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
                                        c25759e = c1345b6.f4063a.get(InterfaceC25760f.e.ASSET);
                                        if (c25759e instanceof C25756b) {
                                            c25756b = (C25756b) c25759e;
                                        } else {
                                            c25756b = null;
                                        }
                                        strArr = C25757c.f89211b;
                                        if (c25756b != null) {
                                            strArr2 = strArr;
                                        } else {
                                            strArr2 = strArr;
                                        }
                                        if (c25756b != null) {
                                            strArr3 = c25756b.f89208d;
                                        } else {
                                            strArr3 = C25757c.f89212c;
                                        }
                                        if (m2267c(c1909b3)) {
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
                                                            if (C1732w.m2980y(str16, purchaseAsset3.flavor(), true)) {
                                                                m2268d(c25755a2, purchaseAsset3);
                                                                c25755a2.f89202k = purchaseAsset3.flavor();
                                                                c25755a2.f89193b = String.valueOf(purchaseAsset3.get_itemId());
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
                                                    if (C1732w.m2980y(str12, purchaseAsset2.flavor(), true)) {
                                                        c25755a4 = new C25755a();
                                                        m2268d(c25755a4, purchaseAsset2);
                                                        c25755a4.f89202k = purchaseAsset2.flavor();
                                                        c25755a4.f89193b = String.valueOf(purchaseAsset2.get_itemId());
                                                    }
                                                } else {
                                                    list = listAssets;
                                                }
                                                i12++;
                                                listAssets = list;
                                            } else {
                                                list = listAssets;
                                                c25755a4 = null;
                                            }
                                        }
                                        if (!C19981l.m26521c(c25755a2.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                                            if (list != null) {
                                                purchaseAsset = (PurchaseAsset) C10083v.m14448d0(list);
                                            } else {
                                                purchaseAsset = null;
                                            }
                                            if (purchaseAsset != null) {
                                                m2268d(c25755a2, purchaseAsset);
                                                c25755a2.f89202k = purchaseAsset.flavor();
                                            }
                                        }
                                        if (interfaceC23431b3 != null) {
                                            c23430aMo29722a = interfaceC23431b3.mo29722a(C23430a.a.NETWORK);
                                        } else {
                                            c23430aMo29722a = null;
                                        }
                                        c23434e = (C23434e) c23430aMo29722a;
                                        c19964f = new C19964F();
                                        C18715d.m24829d().getClass();
                                        Mo27162d = ((C20602b) InterfaceC20601a.m27159f()).mo27162d(context2);
                                        c19964f.f64587a = Mo27162d;
                                        if (Mo27162d.equalsIgnoreCase("wifi")) {
                                            T element3 = c19964f.f64587a;
                                            C19981l.m26524f(element3, "element");
                                        } else {
                                            enumC18267b = EnumC18267b.INSTANCE;
                                            if (enumC18267b.m24273p()) {
                                                EnumC1101b.m1809a(enumC18267b.m24274q().m32279j(new C1349f(c19964f), C1434a.f4452e));
                                            }
                                            T element4 = c19964f.f64587a;
                                            C19981l.m26524f(element4, "element");
                                        }
                                        if (c23434e != null) {
                                            throw null;
                                        }
                                        Unit unit4 = Unit.f64582a;
                                        str13 = str9;
                                        str14 = str10;
                                        str15 = str11;
                                        c25755a5 = c25755a4;
                                    } else {
                                        StringBuilder sbM3021g3 = C1787a.m3021g(c1909b3.f6232a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                                        sbM3021g3.append(c1909b3.f6233b);
                                        sbM3021g3.append(" ");
                                        C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g3.toString()));
                                    }
                                    c1345b6.getClass();
                                    zM2267c = m2267c(c1909b3);
                                    j10 = c1909b3.f6233b;
                                    if (zM2267c) {
                                        c25755a2.f89200i = j10 + ".m4v";
                                    }
                                    c25755a2.f89192a = String.valueOf(j10);
                                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                        C19981l.m26522d(str5);
                                        C25755a c25755a10 = c25755a2;
                                        c1354k = new C1354k(str5, str14, str13, str15, c25755a10);
                                        str17 = str5;
                                        c25755a6 = c25755a10;
                                        c1347d = c1347d2;
                                        c1347d.f4078a = c1345b6;
                                        c1347d.f4079b = c1909b3;
                                        c1347d.f4080c = interfaceC0269e3;
                                        c1347d.f4081d = interfaceC23431b3;
                                        c1347d.f4082e = c25755a6;
                                        c1347d.f4083f = c25755a5;
                                        c1347d.f4084g = str17;
                                        c1347d.f4085h = c1354k;
                                        c1347d.f4086j = null;
                                        c1347d.f4087k = null;
                                        c1347d.f4090y = 4;
                                        obj3 = obj2;
                                        if (c1354k.m2279k(c1347d) == obj3) {
                                            return obj3;
                                        }
                                        interfaceC23431b4 = interfaceC23431b3;
                                        interfaceC0269e4 = interfaceC0269e3;
                                        c1909b4 = c1909b3;
                                        c1345b7 = c1345b6;
                                        enumC1351h2 = c1354k.f4116g;
                                        if (enumC1351h2 == null) {
                                            c1345b6 = c1345b7;
                                            c1909b3 = c1909b4;
                                            interfaceC0269e3 = interfaceC0269e4;
                                            interfaceC23431b3 = interfaceC23431b4;
                                            c25755a2 = c25755a6;
                                        } else {
                                            if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                                c25755a6.getClass();
                                                c25755a6.f89204m = enumC1351h2;
                                                return c25755a6;
                                            }
                                            if (c25755a5 == null) {
                                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                                c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                                return c25755a6;
                                            }
                                            long j114 = c1909b4.f6232a;
                                            c1345b6 = c1345b7;
                                            c1909b3 = c1909b4;
                                            interfaceC0269e3 = interfaceC0269e4;
                                            interfaceC23431b3 = interfaceC23431b4;
                                            c25755a2 = c25755a5;
                                        }
                                    } else {
                                        str17 = str5;
                                        obj3 = obj2;
                                        c1347d = c1347d2;
                                    }
                                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                        c25755a2.f89201j = str17;
                                        i15 = c1909b3.f6234c;
                                        j11 = c1909b3.f6233b;
                                        if (i15 == 1) {
                                            c25755a2.f89200i = j11 + "_HQ.m4a";
                                        } else if (i15 != 2) {
                                            c25755a2.f89200i = j11 + "_HQ.m4p";
                                        } else {
                                            c25755a2.f89200i = j11 + "_HQ.m4a";
                                        }
                                        c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                                    }
                                    C19383J c19383j4 = C19383J.f62054a;
                                    c1347d.f4078a = c1345b6;
                                    c1347d.f4079b = c1909b3;
                                    c1347d.f4080c = interfaceC0269e3;
                                    c1347d.f4081d = interfaceC23431b3;
                                    c1347d.f4082e = c25755a2;
                                    c1347d.f4083f = null;
                                    c1347d.f4084g = null;
                                    c1347d.f4085h = null;
                                    c1347d.f4086j = null;
                                    c1347d.f4087k = null;
                                    c1347d.f4090y = 5;
                                    objM25695b = c19383j4.m25695b(c1347d);
                                    if (objM25695b == obj3) {
                                        return obj3;
                                    }
                                    c1345b8 = c1345b6;
                                    c25755a7 = c25755a2;
                                    interfaceC23431b5 = interfaceC23431b3;
                                    interfaceC0269e5 = interfaceC0269e3;
                                    c1909b5 = c1909b3;
                                    enumC12368g = (EnumC12368g) objM25695b;
                                    Objects.toString(enumC12368g);
                                    long j115 = c25755a7.f89199h;
                                    c1345b8.getClass();
                                    zM2266b = m2266b(interfaceC23431b5, j115);
                                    if (!zM2266b) {
                                        Objects.toString(enumC12368g);
                                        C23128j.m29427h();
                                        if (enumC12368g == EnumC12368g.SDCARD) {
                                            c1347d.f4078a = c1345b8;
                                            c1347d.f4079b = c1909b5;
                                            c1347d.f4080c = interfaceC0269e5;
                                            c1347d.f4081d = interfaceC23431b5;
                                            c1347d.f4082e = c25755a7;
                                            c1347d.f4090y = 6;
                                            objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                                            if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM6224f2 = Unit.f64582a;
                                            }
                                            if (objM6224f2 == obj3) {
                                                return obj3;
                                            }
                                            c1345b9 = c1345b8;
                                            long j116 = c25755a7.f89199h;
                                            c1345b9.getClass();
                                            zM2266b = m2266b(interfaceC23431b5, j116);
                                        }
                                        if (!zM2266b) {
                                            c25755a7.f89198g = null;
                                            c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                                            if (interfaceC23431b5 != null) {
                                                c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                                            } else {
                                                c23430aMo29722a2 = null;
                                            }
                                            c23433d = (C23433d) c23430aMo29722a2;
                                            if (c23433d != null) {
                                                l = null;
                                            } else {
                                                l = null;
                                            }
                                            long j117 = c1909b5.f6232a;
                                            interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                                            return c25755a7;
                                        }
                                    }
                                    i16 = c1909b5.f6234c;
                                    if (i16 == 1) {
                                        c25755a7.f89194c = 1;
                                        return c25755a7;
                                    }
                                    if (i16 != 2) {
                                        c25755a7.f89194c = 3;
                                        return c25755a7;
                                    }
                                    c25755a7.f89194c = 2;
                                    return c25755a7;
                                }
                                str6 = str4;
                                str7 = str2;
                                PurchaseResponse.ErrorCode code4 = storeErrorCondition.getCode();
                                obj2 = obj4;
                                str8 = str3;
                                long extErrorCode2 = storeErrorCondition.getExtErrorCode();
                                String description3 = storeErrorCondition.getDescription();
                                c1347d2 = c1347d;
                                StringBuilder sb3 = new StringBuilder("storeErrCode: ");
                                sb3.append(code4);
                                sb3.append(" extErrCode: ");
                                sb3.append(extErrorCode2);
                                interfaceC0269e3.mo522a(new C1344a(C2446B.m3847a(sb3, " msg: ", description3)));
                                if (purchaseResponse.get_cancelsPurchaseBatch()) {
                                    c25755a2.m32180a(EnumC1351h.CANCEL_BATCH);
                                    long j118 = c1909b3.f6232a;
                                    PurchaseResponse.ErrorCode code5 = storeErrorCondition.getCode();
                                    storeErrorCondition.getExtErrorCode();
                                    storeErrorCondition.getDescription();
                                    Objects.toString(code5);
                                    return c25755a2;
                                }
                                i14 = a.f4064a[storeErrorCondition.getCode().ordinal()];
                                if (i14 == 1) {
                                    c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                                    c25755a2.f89205n = storeErrorCondition.getCode();
                                    long j119 = c1909b3.f6232a;
                                    String description4 = storeErrorCondition.getDescription();
                                    StringBuilder sbM3021g4 = C1787a.m3021g(j119, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                                    sbM3021g4.append(c1909b3.f6233b);
                                    sbM3021g4.append(" name: ");
                                    sbM3021g4.append(c1909b3.f6236e);
                                    sbM3021g4.append(" msg: ");
                                    sbM3021g4.append(description4);
                                    C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g4.toString()));
                                } else if (i14 != 2) {
                                    long j120 = c1909b3.f6232a;
                                    PurchaseResponse.ErrorCode code6 = storeErrorCondition.getCode();
                                    storeErrorCondition.getExtErrorCode();
                                    storeErrorCondition.getDescription();
                                    Objects.toString(code6);
                                    c25755a2.m32180a(EnumC1351h.RETRY_ITEM);
                                    Unit unit5 = Unit.f64582a;
                                } else {
                                    storeErrorCondition.getExtErrorCode();
                                    long j21 = c1909b3.f6232a;
                                    storeErrorCondition.getDescription();
                                    c1345b6.getClass();
                                    C18715d.m24829d().getClass();
                                    if (C18715d.m24831f(context2)) {
                                        enumC1351h = EnumC1351h.RETRY_ITEM;
                                    } else {
                                        enumC1351h = EnumC1351h.IGNORE;
                                    }
                                    c25755a2.m32180a(enumC1351h);
                                    Unit unit6 = Unit.f64582a;
                                }
                                str13 = str6;
                                str14 = str7;
                                str15 = str8;
                                c25755a5 = null;
                                c1345b6.getClass();
                                zM2267c = m2267c(c1909b3);
                                j10 = c1909b3.f6233b;
                                if (zM2267c) {
                                    c25755a2.f89200i = j10 + ".m4v";
                                }
                                c25755a2.f89192a = String.valueOf(j10);
                                if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                    C19981l.m26522d(str5);
                                    C25755a c25755a11 = c25755a2;
                                    c1354k = new C1354k(str5, str14, str13, str15, c25755a11);
                                    str17 = str5;
                                    c25755a6 = c25755a11;
                                    c1347d = c1347d2;
                                    c1347d.f4078a = c1345b6;
                                    c1347d.f4079b = c1909b3;
                                    c1347d.f4080c = interfaceC0269e3;
                                    c1347d.f4081d = interfaceC23431b3;
                                    c1347d.f4082e = c25755a6;
                                    c1347d.f4083f = c25755a5;
                                    c1347d.f4084g = str17;
                                    c1347d.f4085h = c1354k;
                                    c1347d.f4086j = null;
                                    c1347d.f4087k = null;
                                    c1347d.f4090y = 4;
                                    obj3 = obj2;
                                    if (c1354k.m2279k(c1347d) == obj3) {
                                        return obj3;
                                    }
                                    interfaceC23431b4 = interfaceC23431b3;
                                    interfaceC0269e4 = interfaceC0269e3;
                                    c1909b4 = c1909b3;
                                    c1345b7 = c1345b6;
                                    enumC1351h2 = c1354k.f4116g;
                                    if (enumC1351h2 == null) {
                                        c1345b6 = c1345b7;
                                        c1909b3 = c1909b4;
                                        interfaceC0269e3 = interfaceC0269e4;
                                        interfaceC23431b3 = interfaceC23431b4;
                                        c25755a2 = c25755a6;
                                    } else {
                                        if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                            interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                            c25755a6.getClass();
                                            c25755a6.f89204m = enumC1351h2;
                                            return c25755a6;
                                        }
                                        if (c25755a5 == null) {
                                            interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                            c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                            return c25755a6;
                                        }
                                        long j1110 = c1909b4.f6232a;
                                        c1345b6 = c1345b7;
                                        c1909b3 = c1909b4;
                                        interfaceC0269e3 = interfaceC0269e4;
                                        interfaceC23431b3 = interfaceC23431b4;
                                        c25755a2 = c25755a5;
                                    }
                                } else {
                                    str17 = str5;
                                    obj3 = obj2;
                                    c1347d = c1347d2;
                                }
                                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                                    c25755a2.f89201j = str17;
                                    i15 = c1909b3.f6234c;
                                    j11 = c1909b3.f6233b;
                                    if (i15 == 1) {
                                        c25755a2.f89200i = j11 + "_HQ.m4a";
                                    } else if (i15 != 2) {
                                        c25755a2.f89200i = j11 + "_HQ.m4p";
                                    } else {
                                        c25755a2.f89200i = j11 + "_HQ.m4a";
                                    }
                                    c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                                }
                                C19383J c19383j5 = C19383J.f62054a;
                                c1347d.f4078a = c1345b6;
                                c1347d.f4079b = c1909b3;
                                c1347d.f4080c = interfaceC0269e3;
                                c1347d.f4081d = interfaceC23431b3;
                                c1347d.f4082e = c25755a2;
                                c1347d.f4083f = null;
                                c1347d.f4084g = null;
                                c1347d.f4085h = null;
                                c1347d.f4086j = null;
                                c1347d.f4087k = null;
                                c1347d.f4090y = 5;
                                objM25695b = c19383j5.m25695b(c1347d);
                                if (objM25695b == obj3) {
                                    return obj3;
                                }
                                c1345b8 = c1345b6;
                                c25755a7 = c25755a2;
                                interfaceC23431b5 = interfaceC23431b3;
                                interfaceC0269e5 = interfaceC0269e3;
                                c1909b5 = c1909b3;
                                enumC12368g = (EnumC12368g) objM25695b;
                                Objects.toString(enumC12368g);
                                long j1111 = c25755a7.f89199h;
                                c1345b8.getClass();
                                zM2266b = m2266b(interfaceC23431b5, j1111);
                                if (!zM2266b) {
                                    Objects.toString(enumC12368g);
                                    C23128j.m29427h();
                                    if (enumC12368g == EnumC12368g.SDCARD) {
                                        c1347d.f4078a = c1345b8;
                                        c1347d.f4079b = c1909b5;
                                        c1347d.f4080c = interfaceC0269e5;
                                        c1347d.f4081d = interfaceC23431b5;
                                        c1347d.f4082e = c25755a7;
                                        c1347d.f4090y = 6;
                                        objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                                        if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM6224f2 = Unit.f64582a;
                                        }
                                        if (objM6224f2 == obj3) {
                                            return obj3;
                                        }
                                        c1345b9 = c1345b8;
                                        long j1112 = c25755a7.f89199h;
                                        c1345b9.getClass();
                                        zM2266b = m2266b(interfaceC23431b5, j1112);
                                    }
                                    if (!zM2266b) {
                                        c25755a7.f89198g = null;
                                        c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                                        if (interfaceC23431b5 != null) {
                                            c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                                        } else {
                                            c23430aMo29722a2 = null;
                                        }
                                        c23433d = (C23433d) c23430aMo29722a2;
                                        if (c23433d != null) {
                                            l = null;
                                        } else {
                                            l = null;
                                        }
                                        long j1113 = c1909b5.f6232a;
                                        interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                                        return c25755a7;
                                    }
                                }
                                i16 = c1909b5.f6234c;
                                if (i16 == 1) {
                                    c25755a7.f89194c = 1;
                                    return c25755a7;
                                }
                                if (i16 != 2) {
                                    c25755a7.f89194c = 3;
                                    return c25755a7;
                                }
                                c25755a7.f89194c = 2;
                                return c25755a7;
                            }
                        }
                    }
                }
                return obj4;
            case 1:
                fileM16286b = (File) c1347d.f4084g;
                C25755a c25755a12 = c1347d.f4083f;
                interfaceC23431b = (InterfaceC23431b) c1347d.f4082e;
                interfaceC0269e = (InterfaceC0269e) c1347d.f4081d;
                C1909b c1909b7 = (C1909b) c1347d.f4080c;
                context = (Context) c1347d.f4079b;
                c1345b2 = c1347d.f4078a;
                C8541r.m11034b(objM25695b);
                c25755a = c25755a12;
                c1909b6 = c1909b7;
                obj = objM25695b;
                EnumC12368g enumC12368g3 = (EnumC12368g) obj;
                Objects.toString(fileM16286b);
                if (fileM16286b == null) {
                    break;
                }
                context2 = context;
                c1345b3 = c1345b2;
                c25755a2 = c25755a;
                if (fileM16286b == null) {
                    interfaceC0269e.mo522a(new C1344a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                    c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                    return c25755a2;
                }
                path = fileM16286b.getPath();
                if (c1909b6.f6234c == 1) {
                    downloadParams = null;
                } else {
                    downloadParams = null;
                }
                c1345b3.getClass();
                if (m2267c(c1909b6)) {
                    str = "V";
                } else {
                    str = "S";
                }
                String str110 = str;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C1348e c1348e3 = new C1348e(c1345b3, c1909b6, str110, downloadParams, null);
                c1345b5 = c1345b3;
                c1347d.f4078a = c1345b5;
                c1347d.f4079b = context2;
                c1347d.f4080c = c1909b6;
                c1347d.f4081d = interfaceC0269e;
                c1347d.f4082e = interfaceC23431b;
                c1347d.f4083f = c25755a2;
                c1347d.f4084g = path;
                c1347d.f4085h = "";
                c1347d.f4086j = "";
                c1347d.f4087k = "";
                c1347d.f4090y = 3;
                objM6224f = C4101g.m6224f(executorC7857b3, c1348e3, c1347d);
                if (objM6224f != obj4) {
                    c1909b3 = c1909b6;
                    interfaceC23431b3 = interfaceC23431b;
                    str2 = "";
                    str3 = str2;
                    interfaceC0269e3 = interfaceC0269e;
                    c1345b6 = c1345b5;
                    objM25695b = objM6224f;
                    str4 = str3;
                    str5 = path;
                    purchaseResponse = (PurchaseResponse) objM25695b;
                    storeErrorCondition = purchaseResponse.get_error();
                    if (storeErrorCondition == null) {
                        str6 = str4;
                        str7 = str2;
                        c1347d2 = c1347d;
                        obj2 = obj4;
                        str8 = str3;
                        listItems = purchaseResponse.items();
                        if (listItems.isEmpty()) {
                            purchaseItem = (PurchaseItem) C10083v.m14448d0(listItems);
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
                            c25759e = c1345b6.f4063a.get(InterfaceC25760f.e.ASSET);
                            if (c25759e instanceof C25756b) {
                                c25756b = (C25756b) c25759e;
                            } else {
                                c25756b = null;
                            }
                            strArr = C25757c.f89211b;
                            if (c25756b != null) {
                                strArr2 = strArr;
                            } else {
                                strArr2 = strArr;
                            }
                            if (c25756b != null) {
                                strArr3 = c25756b.f89208d;
                            } else {
                                strArr3 = C25757c.f89212c;
                            }
                            if (m2267c(c1909b3)) {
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
                                                if (C1732w.m2980y(str16, purchaseAsset3.flavor(), true)) {
                                                    m2268d(c25755a2, purchaseAsset3);
                                                    c25755a2.f89202k = purchaseAsset3.flavor();
                                                    c25755a2.f89193b = String.valueOf(purchaseAsset3.get_itemId());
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
                                        if (C1732w.m2980y(str12, purchaseAsset2.flavor(), true)) {
                                            c25755a4 = new C25755a();
                                            m2268d(c25755a4, purchaseAsset2);
                                            c25755a4.f89202k = purchaseAsset2.flavor();
                                            c25755a4.f89193b = String.valueOf(purchaseAsset2.get_itemId());
                                        }
                                    } else {
                                        list = listAssets;
                                    }
                                    i12++;
                                    listAssets = list;
                                } else {
                                    list = listAssets;
                                    c25755a4 = null;
                                }
                            }
                            if (!C19981l.m26521c(c25755a2.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                                if (list != null) {
                                    purchaseAsset = (PurchaseAsset) C10083v.m14448d0(list);
                                } else {
                                    purchaseAsset = null;
                                }
                                if (purchaseAsset != null) {
                                    m2268d(c25755a2, purchaseAsset);
                                    c25755a2.f89202k = purchaseAsset.flavor();
                                }
                            }
                            if (interfaceC23431b3 != null) {
                                c23430aMo29722a = interfaceC23431b3.mo29722a(C23430a.a.NETWORK);
                            } else {
                                c23430aMo29722a = null;
                            }
                            c23434e = (C23434e) c23430aMo29722a;
                            c19964f = new C19964F();
                            C18715d.m24829d().getClass();
                            Mo27162d = ((C20602b) InterfaceC20601a.m27159f()).mo27162d(context2);
                            c19964f.f64587a = Mo27162d;
                            if (Mo27162d.equalsIgnoreCase("wifi")) {
                                T element5 = c19964f.f64587a;
                                C19981l.m26524f(element5, "element");
                            } else {
                                enumC18267b = EnumC18267b.INSTANCE;
                                if (enumC18267b.m24273p()) {
                                    EnumC1101b.m1809a(enumC18267b.m24274q().m32279j(new C1349f(c19964f), C1434a.f4452e));
                                }
                                T element6 = c19964f.f64587a;
                                C19981l.m26524f(element6, "element");
                            }
                            if (c23434e != null) {
                                throw null;
                            }
                            Unit unit7 = Unit.f64582a;
                            str13 = str9;
                            str14 = str10;
                            str15 = str11;
                            c25755a5 = c25755a4;
                        } else {
                            StringBuilder sbM3021g5 = C1787a.m3021g(c1909b3.f6232a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                            sbM3021g5.append(c1909b3.f6233b);
                            sbM3021g5.append(" ");
                            C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g5.toString()));
                        }
                        c1345b6.getClass();
                        zM2267c = m2267c(c1909b3);
                        j10 = c1909b3.f6233b;
                        if (zM2267c) {
                            c25755a2.f89200i = j10 + ".m4v";
                        }
                        c25755a2.f89192a = String.valueOf(j10);
                        if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                            C19981l.m26522d(str5);
                            C25755a c25755a13 = c25755a2;
                            c1354k = new C1354k(str5, str14, str13, str15, c25755a13);
                            str17 = str5;
                            c25755a6 = c25755a13;
                            c1347d = c1347d2;
                            c1347d.f4078a = c1345b6;
                            c1347d.f4079b = c1909b3;
                            c1347d.f4080c = interfaceC0269e3;
                            c1347d.f4081d = interfaceC23431b3;
                            c1347d.f4082e = c25755a6;
                            c1347d.f4083f = c25755a5;
                            c1347d.f4084g = str17;
                            c1347d.f4085h = c1354k;
                            c1347d.f4086j = null;
                            c1347d.f4087k = null;
                            c1347d.f4090y = 4;
                            obj3 = obj2;
                            if (c1354k.m2279k(c1347d) == obj3) {
                                return obj3;
                            }
                            interfaceC23431b4 = interfaceC23431b3;
                            interfaceC0269e4 = interfaceC0269e3;
                            c1909b4 = c1909b3;
                            c1345b7 = c1345b6;
                            enumC1351h2 = c1354k.f4116g;
                            if (enumC1351h2 == null) {
                                c1345b6 = c1345b7;
                                c1909b3 = c1909b4;
                                interfaceC0269e3 = interfaceC0269e4;
                                interfaceC23431b3 = interfaceC23431b4;
                                c25755a2 = c25755a6;
                            } else {
                                if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                    interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                    c25755a6.getClass();
                                    c25755a6.f89204m = enumC1351h2;
                                    return c25755a6;
                                }
                                if (c25755a5 == null) {
                                    interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                    c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                    return c25755a6;
                                }
                                long j1114 = c1909b4.f6232a;
                                c1345b6 = c1345b7;
                                c1909b3 = c1909b4;
                                interfaceC0269e3 = interfaceC0269e4;
                                interfaceC23431b3 = interfaceC23431b4;
                                c25755a2 = c25755a5;
                            }
                        } else {
                            str17 = str5;
                            obj3 = obj2;
                            c1347d = c1347d2;
                        }
                        if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                            c25755a2.f89201j = str17;
                            i15 = c1909b3.f6234c;
                            j11 = c1909b3.f6233b;
                            if (i15 == 1) {
                                c25755a2.f89200i = j11 + "_HQ.m4a";
                            } else if (i15 != 2) {
                                c25755a2.f89200i = j11 + "_HQ.m4p";
                            } else {
                                c25755a2.f89200i = j11 + "_HQ.m4a";
                            }
                            c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                        }
                        C19383J c19383j6 = C19383J.f62054a;
                        c1347d.f4078a = c1345b6;
                        c1347d.f4079b = c1909b3;
                        c1347d.f4080c = interfaceC0269e3;
                        c1347d.f4081d = interfaceC23431b3;
                        c1347d.f4082e = c25755a2;
                        c1347d.f4083f = null;
                        c1347d.f4084g = null;
                        c1347d.f4085h = null;
                        c1347d.f4086j = null;
                        c1347d.f4087k = null;
                        c1347d.f4090y = 5;
                        objM25695b = c19383j6.m25695b(c1347d);
                        if (objM25695b == obj3) {
                            return obj3;
                        }
                        c1345b8 = c1345b6;
                        c25755a7 = c25755a2;
                        interfaceC23431b5 = interfaceC23431b3;
                        interfaceC0269e5 = interfaceC0269e3;
                        c1909b5 = c1909b3;
                        enumC12368g = (EnumC12368g) objM25695b;
                        Objects.toString(enumC12368g);
                        long j1115 = c25755a7.f89199h;
                        c1345b8.getClass();
                        zM2266b = m2266b(interfaceC23431b5, j1115);
                        if (!zM2266b) {
                            Objects.toString(enumC12368g);
                            C23128j.m29427h();
                            if (enumC12368g == EnumC12368g.SDCARD) {
                                c1347d.f4078a = c1345b8;
                                c1347d.f4079b = c1909b5;
                                c1347d.f4080c = interfaceC0269e5;
                                c1347d.f4081d = interfaceC23431b5;
                                c1347d.f4082e = c25755a7;
                                c1347d.f4090y = 6;
                                objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                                if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM6224f2 = Unit.f64582a;
                                }
                                if (objM6224f2 == obj3) {
                                    return obj3;
                                }
                                c1345b9 = c1345b8;
                                long j1116 = c25755a7.f89199h;
                                c1345b9.getClass();
                                zM2266b = m2266b(interfaceC23431b5, j1116);
                            }
                            if (!zM2266b) {
                                c25755a7.f89198g = null;
                                c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                                if (interfaceC23431b5 != null) {
                                    c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                                } else {
                                    c23430aMo29722a2 = null;
                                }
                                c23433d = (C23433d) c23430aMo29722a2;
                                if (c23433d != null) {
                                    l = null;
                                } else {
                                    l = null;
                                }
                                long j1117 = c1909b5.f6232a;
                                interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                                return c25755a7;
                            }
                        }
                        i16 = c1909b5.f6234c;
                        if (i16 == 1) {
                            c25755a7.f89194c = 1;
                            return c25755a7;
                        }
                        if (i16 != 2) {
                            c25755a7.f89194c = 3;
                            return c25755a7;
                        }
                        c25755a7.f89194c = 2;
                        return c25755a7;
                    }
                    str6 = str4;
                    str7 = str2;
                    PurchaseResponse.ErrorCode code7 = storeErrorCondition.getCode();
                    obj2 = obj4;
                    str8 = str3;
                    long extErrorCode3 = storeErrorCondition.getExtErrorCode();
                    String description5 = storeErrorCondition.getDescription();
                    c1347d2 = c1347d;
                    StringBuilder sb4 = new StringBuilder("storeErrCode: ");
                    sb4.append(code7);
                    sb4.append(" extErrCode: ");
                    sb4.append(extErrorCode3);
                    interfaceC0269e3.mo522a(new C1344a(C2446B.m3847a(sb4, " msg: ", description5)));
                    if (purchaseResponse.get_cancelsPurchaseBatch()) {
                        c25755a2.m32180a(EnumC1351h.CANCEL_BATCH);
                        long j1118 = c1909b3.f6232a;
                        PurchaseResponse.ErrorCode code8 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code8);
                        return c25755a2;
                    }
                    i14 = a.f4064a[storeErrorCondition.getCode().ordinal()];
                    if (i14 == 1) {
                        c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                        c25755a2.f89205n = storeErrorCondition.getCode();
                        long j1119 = c1909b3.f6232a;
                        String description6 = storeErrorCondition.getDescription();
                        StringBuilder sbM3021g6 = C1787a.m3021g(j1119, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                        sbM3021g6.append(c1909b3.f6233b);
                        sbM3021g6.append(" name: ");
                        sbM3021g6.append(c1909b3.f6236e);
                        sbM3021g6.append(" msg: ");
                        sbM3021g6.append(description6);
                        C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g6.toString()));
                    } else if (i14 != 2) {
                        long j121 = c1909b3.f6232a;
                        PurchaseResponse.ErrorCode code9 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code9);
                        c25755a2.m32180a(EnumC1351h.RETRY_ITEM);
                        Unit unit8 = Unit.f64582a;
                    } else {
                        storeErrorCondition.getExtErrorCode();
                        long j22 = c1909b3.f6232a;
                        storeErrorCondition.getDescription();
                        c1345b6.getClass();
                        C18715d.m24829d().getClass();
                        if (C18715d.m24831f(context2)) {
                            enumC1351h = EnumC1351h.RETRY_ITEM;
                        } else {
                            enumC1351h = EnumC1351h.IGNORE;
                        }
                        c25755a2.m32180a(enumC1351h);
                        Unit unit9 = Unit.f64582a;
                    }
                    str13 = str6;
                    str14 = str7;
                    str15 = str8;
                    c25755a5 = null;
                    c1345b6.getClass();
                    zM2267c = m2267c(c1909b3);
                    j10 = c1909b3.f6233b;
                    if (zM2267c) {
                        c25755a2.f89200i = j10 + ".m4v";
                    }
                    c25755a2.f89192a = String.valueOf(j10);
                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                        C19981l.m26522d(str5);
                        C25755a c25755a14 = c25755a2;
                        c1354k = new C1354k(str5, str14, str13, str15, c25755a14);
                        str17 = str5;
                        c25755a6 = c25755a14;
                        c1347d = c1347d2;
                        c1347d.f4078a = c1345b6;
                        c1347d.f4079b = c1909b3;
                        c1347d.f4080c = interfaceC0269e3;
                        c1347d.f4081d = interfaceC23431b3;
                        c1347d.f4082e = c25755a6;
                        c1347d.f4083f = c25755a5;
                        c1347d.f4084g = str17;
                        c1347d.f4085h = c1354k;
                        c1347d.f4086j = null;
                        c1347d.f4087k = null;
                        c1347d.f4090y = 4;
                        obj3 = obj2;
                        if (c1354k.m2279k(c1347d) == obj3) {
                            return obj3;
                        }
                        interfaceC23431b4 = interfaceC23431b3;
                        interfaceC0269e4 = interfaceC0269e3;
                        c1909b4 = c1909b3;
                        c1345b7 = c1345b6;
                        enumC1351h2 = c1354k.f4116g;
                        if (enumC1351h2 == null) {
                            c1345b6 = c1345b7;
                            c1909b3 = c1909b4;
                            interfaceC0269e3 = interfaceC0269e4;
                            interfaceC23431b3 = interfaceC23431b4;
                            c25755a2 = c25755a6;
                        } else {
                            if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                c25755a6.getClass();
                                c25755a6.f89204m = enumC1351h2;
                                return c25755a6;
                            }
                            if (c25755a5 == null) {
                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                return c25755a6;
                            }
                            long j11110 = c1909b4.f6232a;
                            c1345b6 = c1345b7;
                            c1909b3 = c1909b4;
                            interfaceC0269e3 = interfaceC0269e4;
                            interfaceC23431b3 = interfaceC23431b4;
                            c25755a2 = c25755a5;
                        }
                    } else {
                        str17 = str5;
                        obj3 = obj2;
                        c1347d = c1347d2;
                    }
                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                        c25755a2.f89201j = str17;
                        i15 = c1909b3.f6234c;
                        j11 = c1909b3.f6233b;
                        if (i15 == 1) {
                            c25755a2.f89200i = j11 + "_HQ.m4a";
                        } else if (i15 != 2) {
                            c25755a2.f89200i = j11 + "_HQ.m4p";
                        } else {
                            c25755a2.f89200i = j11 + "_HQ.m4a";
                        }
                        c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                    }
                    C19383J c19383j7 = C19383J.f62054a;
                    c1347d.f4078a = c1345b6;
                    c1347d.f4079b = c1909b3;
                    c1347d.f4080c = interfaceC0269e3;
                    c1347d.f4081d = interfaceC23431b3;
                    c1347d.f4082e = c25755a2;
                    c1347d.f4083f = null;
                    c1347d.f4084g = null;
                    c1347d.f4085h = null;
                    c1347d.f4086j = null;
                    c1347d.f4087k = null;
                    c1347d.f4090y = 5;
                    objM25695b = c19383j7.m25695b(c1347d);
                    if (objM25695b == obj3) {
                        return obj3;
                    }
                    c1345b8 = c1345b6;
                    c25755a7 = c25755a2;
                    interfaceC23431b5 = interfaceC23431b3;
                    interfaceC0269e5 = interfaceC0269e3;
                    c1909b5 = c1909b3;
                    enumC12368g = (EnumC12368g) objM25695b;
                    Objects.toString(enumC12368g);
                    long j11111 = c25755a7.f89199h;
                    c1345b8.getClass();
                    zM2266b = m2266b(interfaceC23431b5, j11111);
                    if (!zM2266b) {
                        Objects.toString(enumC12368g);
                        C23128j.m29427h();
                        if (enumC12368g == EnumC12368g.SDCARD) {
                            c1347d.f4078a = c1345b8;
                            c1347d.f4079b = c1909b5;
                            c1347d.f4080c = interfaceC0269e5;
                            c1347d.f4081d = interfaceC23431b5;
                            c1347d.f4082e = c25755a7;
                            c1347d.f4090y = 6;
                            objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                            if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM6224f2 = Unit.f64582a;
                            }
                            if (objM6224f2 == obj3) {
                                return obj3;
                            }
                            c1345b9 = c1345b8;
                            long j11112 = c25755a7.f89199h;
                            c1345b9.getClass();
                            zM2266b = m2266b(interfaceC23431b5, j11112);
                        }
                        if (!zM2266b) {
                            c25755a7.f89198g = null;
                            c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                            if (interfaceC23431b5 != null) {
                                c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                            } else {
                                c23430aMo29722a2 = null;
                            }
                            c23433d = (C23433d) c23430aMo29722a2;
                            if (c23433d != null) {
                                l = null;
                            } else {
                                l = null;
                            }
                            long j11113 = c1909b5.f6232a;
                            interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                            return c25755a7;
                        }
                    }
                    i16 = c1909b5.f6234c;
                    if (i16 == 1) {
                        c25755a7.f89194c = 1;
                        return c25755a7;
                    }
                    if (i16 != 2) {
                        c25755a7.f89194c = 3;
                        return c25755a7;
                    }
                    c25755a7.f89194c = 2;
                    return c25755a7;
                }
                return obj4;
            case 2:
                c25755a3 = c1347d.f4083f;
                interfaceC23431b2 = (InterfaceC23431b) c1347d.f4082e;
                interfaceC0269e2 = (InterfaceC0269e) c1347d.f4081d;
                c1909b2 = (C1909b) c1347d.f4080c;
                context2 = (Context) c1347d.f4079b;
                c1345b4 = c1347d.f4078a;
                C8541r.m11034b(objM25695b);
                InterfaceC0269e interfaceC0269e8 = interfaceC0269e2;
                interfaceC23431b = interfaceC23431b2;
                c1909b6 = c1909b2;
                interfaceC0269e = interfaceC0269e8;
                c25755a2 = c25755a3;
                fileM16286b = C12348a.m16286b(context2);
                c1345b3 = c1345b4;
                if (fileM16286b == null) {
                    interfaceC0269e.mo522a(new C1344a("fetchAssetData AssetDirectory is null or empty this should not be happening"));
                    c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                    return c25755a2;
                }
                path = fileM16286b.getPath();
                if (c1909b6.f6234c == 1) {
                    downloadParams = null;
                } else {
                    downloadParams = null;
                }
                c1345b3.getClass();
                if (m2267c(c1909b6)) {
                    str = "V";
                } else {
                    str = "S";
                }
                String str111 = str;
                C7858c c7858c4 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b4 = ExecutorC7857b.f26834b;
                C1348e c1348e4 = new C1348e(c1345b3, c1909b6, str111, downloadParams, null);
                c1345b5 = c1345b3;
                c1347d.f4078a = c1345b5;
                c1347d.f4079b = context2;
                c1347d.f4080c = c1909b6;
                c1347d.f4081d = interfaceC0269e;
                c1347d.f4082e = interfaceC23431b;
                c1347d.f4083f = c25755a2;
                c1347d.f4084g = path;
                c1347d.f4085h = "";
                c1347d.f4086j = "";
                c1347d.f4087k = "";
                c1347d.f4090y = 3;
                objM6224f = C4101g.m6224f(executorC7857b4, c1348e4, c1347d);
                if (objM6224f != obj4) {
                    c1909b3 = c1909b6;
                    interfaceC23431b3 = interfaceC23431b;
                    str2 = "";
                    str3 = str2;
                    interfaceC0269e3 = interfaceC0269e;
                    c1345b6 = c1345b5;
                    objM25695b = objM6224f;
                    str4 = str3;
                    str5 = path;
                    purchaseResponse = (PurchaseResponse) objM25695b;
                    storeErrorCondition = purchaseResponse.get_error();
                    if (storeErrorCondition == null) {
                        str6 = str4;
                        str7 = str2;
                        c1347d2 = c1347d;
                        obj2 = obj4;
                        str8 = str3;
                        listItems = purchaseResponse.items();
                        if (listItems.isEmpty()) {
                            purchaseItem = (PurchaseItem) C10083v.m14448d0(listItems);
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
                            c25759e = c1345b6.f4063a.get(InterfaceC25760f.e.ASSET);
                            if (c25759e instanceof C25756b) {
                                c25756b = (C25756b) c25759e;
                            } else {
                                c25756b = null;
                            }
                            strArr = C25757c.f89211b;
                            if (c25756b != null) {
                                strArr2 = strArr;
                            } else {
                                strArr2 = strArr;
                            }
                            if (c25756b != null) {
                                strArr3 = c25756b.f89208d;
                            } else {
                                strArr3 = C25757c.f89212c;
                            }
                            if (m2267c(c1909b3)) {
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
                                                if (C1732w.m2980y(str16, purchaseAsset3.flavor(), true)) {
                                                    m2268d(c25755a2, purchaseAsset3);
                                                    c25755a2.f89202k = purchaseAsset3.flavor();
                                                    c25755a2.f89193b = String.valueOf(purchaseAsset3.get_itemId());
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
                                        if (C1732w.m2980y(str12, purchaseAsset2.flavor(), true)) {
                                            c25755a4 = new C25755a();
                                            m2268d(c25755a4, purchaseAsset2);
                                            c25755a4.f89202k = purchaseAsset2.flavor();
                                            c25755a4.f89193b = String.valueOf(purchaseAsset2.get_itemId());
                                        }
                                    } else {
                                        list = listAssets;
                                    }
                                    i12++;
                                    listAssets = list;
                                } else {
                                    list = listAssets;
                                    c25755a4 = null;
                                }
                            }
                            if (!C19981l.m26521c(c25755a2.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                                if (list != null) {
                                    purchaseAsset = (PurchaseAsset) C10083v.m14448d0(list);
                                } else {
                                    purchaseAsset = null;
                                }
                                if (purchaseAsset != null) {
                                    m2268d(c25755a2, purchaseAsset);
                                    c25755a2.f89202k = purchaseAsset.flavor();
                                }
                            }
                            if (interfaceC23431b3 != null) {
                                c23430aMo29722a = interfaceC23431b3.mo29722a(C23430a.a.NETWORK);
                            } else {
                                c23430aMo29722a = null;
                            }
                            c23434e = (C23434e) c23430aMo29722a;
                            c19964f = new C19964F();
                            C18715d.m24829d().getClass();
                            Mo27162d = ((C20602b) InterfaceC20601a.m27159f()).mo27162d(context2);
                            c19964f.f64587a = Mo27162d;
                            if (Mo27162d.equalsIgnoreCase("wifi")) {
                                T element7 = c19964f.f64587a;
                                C19981l.m26524f(element7, "element");
                            } else {
                                enumC18267b = EnumC18267b.INSTANCE;
                                if (enumC18267b.m24273p()) {
                                    EnumC1101b.m1809a(enumC18267b.m24274q().m32279j(new C1349f(c19964f), C1434a.f4452e));
                                }
                                T element8 = c19964f.f64587a;
                                C19981l.m26524f(element8, "element");
                            }
                            if (c23434e != null) {
                                throw null;
                            }
                            Unit unit10 = Unit.f64582a;
                            str13 = str9;
                            str14 = str10;
                            str15 = str11;
                            c25755a5 = c25755a4;
                        } else {
                            StringBuilder sbM3021g7 = C1787a.m3021g(c1909b3.f6232a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                            sbM3021g7.append(c1909b3.f6233b);
                            sbM3021g7.append(" ");
                            C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g7.toString()));
                        }
                        c1345b6.getClass();
                        zM2267c = m2267c(c1909b3);
                        j10 = c1909b3.f6233b;
                        if (zM2267c) {
                            c25755a2.f89200i = j10 + ".m4v";
                        }
                        c25755a2.f89192a = String.valueOf(j10);
                        if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                            C19981l.m26522d(str5);
                            C25755a c25755a15 = c25755a2;
                            c1354k = new C1354k(str5, str14, str13, str15, c25755a15);
                            str17 = str5;
                            c25755a6 = c25755a15;
                            c1347d = c1347d2;
                            c1347d.f4078a = c1345b6;
                            c1347d.f4079b = c1909b3;
                            c1347d.f4080c = interfaceC0269e3;
                            c1347d.f4081d = interfaceC23431b3;
                            c1347d.f4082e = c25755a6;
                            c1347d.f4083f = c25755a5;
                            c1347d.f4084g = str17;
                            c1347d.f4085h = c1354k;
                            c1347d.f4086j = null;
                            c1347d.f4087k = null;
                            c1347d.f4090y = 4;
                            obj3 = obj2;
                            if (c1354k.m2279k(c1347d) == obj3) {
                                return obj3;
                            }
                            interfaceC23431b4 = interfaceC23431b3;
                            interfaceC0269e4 = interfaceC0269e3;
                            c1909b4 = c1909b3;
                            c1345b7 = c1345b6;
                            enumC1351h2 = c1354k.f4116g;
                            if (enumC1351h2 == null) {
                                c1345b6 = c1345b7;
                                c1909b3 = c1909b4;
                                interfaceC0269e3 = interfaceC0269e4;
                                interfaceC23431b3 = interfaceC23431b4;
                                c25755a2 = c25755a6;
                            } else {
                                if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                    interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                    c25755a6.getClass();
                                    c25755a6.f89204m = enumC1351h2;
                                    return c25755a6;
                                }
                                if (c25755a5 == null) {
                                    interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                    c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                    return c25755a6;
                                }
                                long j11114 = c1909b4.f6232a;
                                c1345b6 = c1345b7;
                                c1909b3 = c1909b4;
                                interfaceC0269e3 = interfaceC0269e4;
                                interfaceC23431b3 = interfaceC23431b4;
                                c25755a2 = c25755a5;
                            }
                        } else {
                            str17 = str5;
                            obj3 = obj2;
                            c1347d = c1347d2;
                        }
                        if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                            c25755a2.f89201j = str17;
                            i15 = c1909b3.f6234c;
                            j11 = c1909b3.f6233b;
                            if (i15 == 1) {
                                c25755a2.f89200i = j11 + "_HQ.m4a";
                            } else if (i15 != 2) {
                                c25755a2.f89200i = j11 + "_HQ.m4p";
                            } else {
                                c25755a2.f89200i = j11 + "_HQ.m4a";
                            }
                            c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                        }
                        C19383J c19383j8 = C19383J.f62054a;
                        c1347d.f4078a = c1345b6;
                        c1347d.f4079b = c1909b3;
                        c1347d.f4080c = interfaceC0269e3;
                        c1347d.f4081d = interfaceC23431b3;
                        c1347d.f4082e = c25755a2;
                        c1347d.f4083f = null;
                        c1347d.f4084g = null;
                        c1347d.f4085h = null;
                        c1347d.f4086j = null;
                        c1347d.f4087k = null;
                        c1347d.f4090y = 5;
                        objM25695b = c19383j8.m25695b(c1347d);
                        if (objM25695b == obj3) {
                            return obj3;
                        }
                        c1345b8 = c1345b6;
                        c25755a7 = c25755a2;
                        interfaceC23431b5 = interfaceC23431b3;
                        interfaceC0269e5 = interfaceC0269e3;
                        c1909b5 = c1909b3;
                        enumC12368g = (EnumC12368g) objM25695b;
                        Objects.toString(enumC12368g);
                        long j11115 = c25755a7.f89199h;
                        c1345b8.getClass();
                        zM2266b = m2266b(interfaceC23431b5, j11115);
                        if (!zM2266b) {
                            Objects.toString(enumC12368g);
                            C23128j.m29427h();
                            if (enumC12368g == EnumC12368g.SDCARD) {
                                c1347d.f4078a = c1345b8;
                                c1347d.f4079b = c1909b5;
                                c1347d.f4080c = interfaceC0269e5;
                                c1347d.f4081d = interfaceC23431b5;
                                c1347d.f4082e = c25755a7;
                                c1347d.f4090y = 6;
                                objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                                if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM6224f2 = Unit.f64582a;
                                }
                                if (objM6224f2 == obj3) {
                                    return obj3;
                                }
                                c1345b9 = c1345b8;
                                long j11116 = c25755a7.f89199h;
                                c1345b9.getClass();
                                zM2266b = m2266b(interfaceC23431b5, j11116);
                            }
                            if (!zM2266b) {
                                c25755a7.f89198g = null;
                                c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                                if (interfaceC23431b5 != null) {
                                    c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                                } else {
                                    c23430aMo29722a2 = null;
                                }
                                c23433d = (C23433d) c23430aMo29722a2;
                                if (c23433d != null) {
                                    l = null;
                                } else {
                                    l = null;
                                }
                                long j11117 = c1909b5.f6232a;
                                interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                                return c25755a7;
                            }
                        }
                        i16 = c1909b5.f6234c;
                        if (i16 == 1) {
                            c25755a7.f89194c = 1;
                            return c25755a7;
                        }
                        if (i16 != 2) {
                            c25755a7.f89194c = 3;
                            return c25755a7;
                        }
                        c25755a7.f89194c = 2;
                        return c25755a7;
                    }
                    str6 = str4;
                    str7 = str2;
                    PurchaseResponse.ErrorCode code10 = storeErrorCondition.getCode();
                    obj2 = obj4;
                    str8 = str3;
                    long extErrorCode4 = storeErrorCondition.getExtErrorCode();
                    String description7 = storeErrorCondition.getDescription();
                    c1347d2 = c1347d;
                    StringBuilder sb5 = new StringBuilder("storeErrCode: ");
                    sb5.append(code10);
                    sb5.append(" extErrCode: ");
                    sb5.append(extErrorCode4);
                    interfaceC0269e3.mo522a(new C1344a(C2446B.m3847a(sb5, " msg: ", description7)));
                    if (purchaseResponse.get_cancelsPurchaseBatch()) {
                        c25755a2.m32180a(EnumC1351h.CANCEL_BATCH);
                        long j11118 = c1909b3.f6232a;
                        PurchaseResponse.ErrorCode code11 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code11);
                        return c25755a2;
                    }
                    i14 = a.f4064a[storeErrorCondition.getCode().ordinal()];
                    if (i14 == 1) {
                        c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                        c25755a2.f89205n = storeErrorCondition.getCode();
                        long j11119 = c1909b3.f6232a;
                        String description8 = storeErrorCondition.getDescription();
                        StringBuilder sbM3021g8 = C1787a.m3021g(j11119, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                        sbM3021g8.append(c1909b3.f6233b);
                        sbM3021g8.append(" name: ");
                        sbM3021g8.append(c1909b3.f6236e);
                        sbM3021g8.append(" msg: ");
                        sbM3021g8.append(description8);
                        C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g8.toString()));
                    } else if (i14 != 2) {
                        long j122 = c1909b3.f6232a;
                        PurchaseResponse.ErrorCode code12 = storeErrorCondition.getCode();
                        storeErrorCondition.getExtErrorCode();
                        storeErrorCondition.getDescription();
                        Objects.toString(code12);
                        c25755a2.m32180a(EnumC1351h.RETRY_ITEM);
                        Unit unit11 = Unit.f64582a;
                    } else {
                        storeErrorCondition.getExtErrorCode();
                        long j23 = c1909b3.f6232a;
                        storeErrorCondition.getDescription();
                        c1345b6.getClass();
                        C18715d.m24829d().getClass();
                        if (C18715d.m24831f(context2)) {
                            enumC1351h = EnumC1351h.RETRY_ITEM;
                        } else {
                            enumC1351h = EnumC1351h.IGNORE;
                        }
                        c25755a2.m32180a(enumC1351h);
                        Unit unit12 = Unit.f64582a;
                    }
                    str13 = str6;
                    str14 = str7;
                    str15 = str8;
                    c25755a5 = null;
                    c1345b6.getClass();
                    zM2267c = m2267c(c1909b3);
                    j10 = c1909b3.f6233b;
                    if (zM2267c) {
                        c25755a2.f89200i = j10 + ".m4v";
                    }
                    c25755a2.f89192a = String.valueOf(j10);
                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                        C19981l.m26522d(str5);
                        C25755a c25755a16 = c25755a2;
                        c1354k = new C1354k(str5, str14, str13, str15, c25755a16);
                        str17 = str5;
                        c25755a6 = c25755a16;
                        c1347d = c1347d2;
                        c1347d.f4078a = c1345b6;
                        c1347d.f4079b = c1909b3;
                        c1347d.f4080c = interfaceC0269e3;
                        c1347d.f4081d = interfaceC23431b3;
                        c1347d.f4082e = c25755a6;
                        c1347d.f4083f = c25755a5;
                        c1347d.f4084g = str17;
                        c1347d.f4085h = c1354k;
                        c1347d.f4086j = null;
                        c1347d.f4087k = null;
                        c1347d.f4090y = 4;
                        obj3 = obj2;
                        if (c1354k.m2279k(c1347d) == obj3) {
                            return obj3;
                        }
                        interfaceC23431b4 = interfaceC23431b3;
                        interfaceC0269e4 = interfaceC0269e3;
                        c1909b4 = c1909b3;
                        c1345b7 = c1345b6;
                        enumC1351h2 = c1354k.f4116g;
                        if (enumC1351h2 == null) {
                            c1345b6 = c1345b7;
                            c1909b3 = c1909b4;
                            interfaceC0269e3 = interfaceC0269e4;
                            interfaceC23431b3 = interfaceC23431b4;
                            c25755a2 = c25755a6;
                        } else {
                            if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                c25755a6.getClass();
                                c25755a6.f89204m = enumC1351h2;
                                return c25755a6;
                            }
                            if (c25755a5 == null) {
                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                return c25755a6;
                            }
                            long j111110 = c1909b4.f6232a;
                            c1345b6 = c1345b7;
                            c1909b3 = c1909b4;
                            interfaceC0269e3 = interfaceC0269e4;
                            interfaceC23431b3 = interfaceC23431b4;
                            c25755a2 = c25755a5;
                        }
                    } else {
                        str17 = str5;
                        obj3 = obj2;
                        c1347d = c1347d2;
                    }
                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                        c25755a2.f89201j = str17;
                        i15 = c1909b3.f6234c;
                        j11 = c1909b3.f6233b;
                        if (i15 == 1) {
                            c25755a2.f89200i = j11 + "_HQ.m4a";
                        } else if (i15 != 2) {
                            c25755a2.f89200i = j11 + "_HQ.m4p";
                        } else {
                            c25755a2.f89200i = j11 + "_HQ.m4a";
                        }
                        c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                    }
                    C19383J c19383j9 = C19383J.f62054a;
                    c1347d.f4078a = c1345b6;
                    c1347d.f4079b = c1909b3;
                    c1347d.f4080c = interfaceC0269e3;
                    c1347d.f4081d = interfaceC23431b3;
                    c1347d.f4082e = c25755a2;
                    c1347d.f4083f = null;
                    c1347d.f4084g = null;
                    c1347d.f4085h = null;
                    c1347d.f4086j = null;
                    c1347d.f4087k = null;
                    c1347d.f4090y = 5;
                    objM25695b = c19383j9.m25695b(c1347d);
                    if (objM25695b == obj3) {
                        return obj3;
                    }
                    c1345b8 = c1345b6;
                    c25755a7 = c25755a2;
                    interfaceC23431b5 = interfaceC23431b3;
                    interfaceC0269e5 = interfaceC0269e3;
                    c1909b5 = c1909b3;
                    enumC12368g = (EnumC12368g) objM25695b;
                    Objects.toString(enumC12368g);
                    long j111111 = c25755a7.f89199h;
                    c1345b8.getClass();
                    zM2266b = m2266b(interfaceC23431b5, j111111);
                    if (!zM2266b) {
                        Objects.toString(enumC12368g);
                        C23128j.m29427h();
                        if (enumC12368g == EnumC12368g.SDCARD) {
                            c1347d.f4078a = c1345b8;
                            c1347d.f4079b = c1909b5;
                            c1347d.f4080c = interfaceC0269e5;
                            c1347d.f4081d = interfaceC23431b5;
                            c1347d.f4082e = c25755a7;
                            c1347d.f4090y = 6;
                            objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                            if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM6224f2 = Unit.f64582a;
                            }
                            if (objM6224f2 == obj3) {
                                return obj3;
                            }
                            c1345b9 = c1345b8;
                            long j111112 = c25755a7.f89199h;
                            c1345b9.getClass();
                            zM2266b = m2266b(interfaceC23431b5, j111112);
                        }
                        if (!zM2266b) {
                            c25755a7.f89198g = null;
                            c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                            if (interfaceC23431b5 != null) {
                                c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                            } else {
                                c23430aMo29722a2 = null;
                            }
                            c23433d = (C23433d) c23430aMo29722a2;
                            if (c23433d != null) {
                                l = null;
                            } else {
                                l = null;
                            }
                            long j111113 = c1909b5.f6232a;
                            interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                            return c25755a7;
                        }
                    }
                    i16 = c1909b5.f6234c;
                    if (i16 == 1) {
                        c25755a7.f89194c = 1;
                        return c25755a7;
                    }
                    if (i16 != 2) {
                        c25755a7.f89194c = 3;
                        return c25755a7;
                    }
                    c25755a7.f89194c = 2;
                    return c25755a7;
                }
                return obj4;
            case 3:
                str4 = c1347d.f4087k;
                str2 = c1347d.f4086j;
                str3 = (String) c1347d.f4085h;
                path = (String) c1347d.f4084g;
                c25755a2 = c1347d.f4083f;
                interfaceC23431b3 = (InterfaceC23431b) c1347d.f4082e;
                interfaceC0269e3 = (InterfaceC0269e) c1347d.f4081d;
                c1909b3 = (C1909b) c1347d.f4080c;
                context2 = (Context) c1347d.f4079b;
                c1345b6 = c1347d.f4078a;
                C8541r.m11034b(objM25695b);
                str5 = path;
                purchaseResponse = (PurchaseResponse) objM25695b;
                storeErrorCondition = purchaseResponse.get_error();
                if (storeErrorCondition == null) {
                    str6 = str4;
                    str7 = str2;
                    c1347d2 = c1347d;
                    obj2 = obj4;
                    str8 = str3;
                    listItems = purchaseResponse.items();
                    if (listItems.isEmpty()) {
                        purchaseItem = (PurchaseItem) C10083v.m14448d0(listItems);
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
                        c25759e = c1345b6.f4063a.get(InterfaceC25760f.e.ASSET);
                        if (c25759e instanceof C25756b) {
                            c25756b = (C25756b) c25759e;
                        } else {
                            c25756b = null;
                        }
                        strArr = C25757c.f89211b;
                        if (c25756b != null) {
                            strArr2 = strArr;
                        } else {
                            strArr2 = strArr;
                        }
                        if (c25756b != null) {
                            strArr3 = c25756b.f89208d;
                        } else {
                            strArr3 = C25757c.f89212c;
                        }
                        if (m2267c(c1909b3)) {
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
                                            if (C1732w.m2980y(str16, purchaseAsset3.flavor(), true)) {
                                                m2268d(c25755a2, purchaseAsset3);
                                                c25755a2.f89202k = purchaseAsset3.flavor();
                                                c25755a2.f89193b = String.valueOf(purchaseAsset3.get_itemId());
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
                                    if (C1732w.m2980y(str12, purchaseAsset2.flavor(), true)) {
                                        c25755a4 = new C25755a();
                                        m2268d(c25755a4, purchaseAsset2);
                                        c25755a4.f89202k = purchaseAsset2.flavor();
                                        c25755a4.f89193b = String.valueOf(purchaseAsset2.get_itemId());
                                    }
                                } else {
                                    list = listAssets;
                                }
                                i12++;
                                listAssets = list;
                            } else {
                                list = listAssets;
                                c25755a4 = null;
                            }
                        }
                        if (!C19981l.m26521c(c25755a2.f89202k, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                            if (list != null) {
                                purchaseAsset = (PurchaseAsset) C10083v.m14448d0(list);
                            } else {
                                purchaseAsset = null;
                            }
                            if (purchaseAsset != null) {
                                m2268d(c25755a2, purchaseAsset);
                                c25755a2.f89202k = purchaseAsset.flavor();
                            }
                        }
                        if (interfaceC23431b3 != null) {
                            c23430aMo29722a = interfaceC23431b3.mo29722a(C23430a.a.NETWORK);
                        } else {
                            c23430aMo29722a = null;
                        }
                        c23434e = (C23434e) c23430aMo29722a;
                        c19964f = new C19964F();
                        C18715d.m24829d().getClass();
                        Mo27162d = ((C20602b) InterfaceC20601a.m27159f()).mo27162d(context2);
                        c19964f.f64587a = Mo27162d;
                        if (Mo27162d.equalsIgnoreCase("wifi")) {
                            T element9 = c19964f.f64587a;
                            C19981l.m26524f(element9, "element");
                        } else {
                            enumC18267b = EnumC18267b.INSTANCE;
                            if (enumC18267b.m24273p()) {
                                EnumC1101b.m1809a(enumC18267b.m24274q().m32279j(new C1349f(c19964f), C1434a.f4452e));
                            }
                            T element10 = c19964f.f64587a;
                            C19981l.m26524f(element10, "element");
                        }
                        if (c23434e != null) {
                            throw null;
                        }
                        Unit unit13 = Unit.f64582a;
                        str13 = str9;
                        str14 = str10;
                        str15 = str11;
                        c25755a5 = c25755a4;
                    } else {
                        StringBuilder sbM3021g9 = C1787a.m3021g(c1909b3.f6232a, "fetchAssetData() ERROR INVALID NUMBER OF ITEMS for item persistentId: ", " playbackId: ");
                        sbM3021g9.append(c1909b3.f6233b);
                        sbM3021g9.append(" ");
                        C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g9.toString()));
                    }
                    c1345b6.getClass();
                    zM2267c = m2267c(c1909b3);
                    j10 = c1909b3.f6233b;
                    if (zM2267c) {
                        c25755a2.f89200i = j10 + ".m4v";
                    }
                    c25755a2.f89192a = String.valueOf(j10);
                    if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                        C19981l.m26522d(str5);
                        C25755a c25755a17 = c25755a2;
                        c1354k = new C1354k(str5, str14, str13, str15, c25755a17);
                        str17 = str5;
                        c25755a6 = c25755a17;
                        c1347d = c1347d2;
                        c1347d.f4078a = c1345b6;
                        c1347d.f4079b = c1909b3;
                        c1347d.f4080c = interfaceC0269e3;
                        c1347d.f4081d = interfaceC23431b3;
                        c1347d.f4082e = c25755a6;
                        c1347d.f4083f = c25755a5;
                        c1347d.f4084g = str17;
                        c1347d.f4085h = c1354k;
                        c1347d.f4086j = null;
                        c1347d.f4087k = null;
                        c1347d.f4090y = 4;
                        obj3 = obj2;
                        if (c1354k.m2279k(c1347d) == obj3) {
                            return obj3;
                        }
                        interfaceC23431b4 = interfaceC23431b3;
                        interfaceC0269e4 = interfaceC0269e3;
                        c1909b4 = c1909b3;
                        c1345b7 = c1345b6;
                        enumC1351h2 = c1354k.f4116g;
                        if (enumC1351h2 == null) {
                            c1345b6 = c1345b7;
                            c1909b3 = c1909b4;
                            interfaceC0269e3 = interfaceC0269e4;
                            interfaceC23431b3 = interfaceC23431b4;
                            c25755a2 = c25755a6;
                        } else {
                            if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                c25755a6.getClass();
                                c25755a6.f89204m = enumC1351h2;
                                return c25755a6;
                            }
                            if (c25755a5 == null) {
                                interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                                c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                                return c25755a6;
                            }
                            long j111114 = c1909b4.f6232a;
                            c1345b6 = c1345b7;
                            c1909b3 = c1909b4;
                            interfaceC0269e3 = interfaceC0269e4;
                            interfaceC23431b3 = interfaceC23431b4;
                            c25755a2 = c25755a5;
                        }
                    } else {
                        str17 = str5;
                        obj3 = obj2;
                        c1347d = c1347d2;
                    }
                    if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                        c25755a2.f89201j = str17;
                        i15 = c1909b3.f6234c;
                        j11 = c1909b3.f6233b;
                        if (i15 == 1) {
                            c25755a2.f89200i = j11 + "_HQ.m4a";
                        } else if (i15 != 2) {
                            c25755a2.f89200i = j11 + "_HQ.m4p";
                        } else {
                            c25755a2.f89200i = j11 + "_HQ.m4a";
                        }
                        c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                    }
                    C19383J c19383j10 = C19383J.f62054a;
                    c1347d.f4078a = c1345b6;
                    c1347d.f4079b = c1909b3;
                    c1347d.f4080c = interfaceC0269e3;
                    c1347d.f4081d = interfaceC23431b3;
                    c1347d.f4082e = c25755a2;
                    c1347d.f4083f = null;
                    c1347d.f4084g = null;
                    c1347d.f4085h = null;
                    c1347d.f4086j = null;
                    c1347d.f4087k = null;
                    c1347d.f4090y = 5;
                    objM25695b = c19383j10.m25695b(c1347d);
                    if (objM25695b == obj3) {
                        return obj3;
                    }
                    c1345b8 = c1345b6;
                    c25755a7 = c25755a2;
                    interfaceC23431b5 = interfaceC23431b3;
                    interfaceC0269e5 = interfaceC0269e3;
                    c1909b5 = c1909b3;
                    enumC12368g = (EnumC12368g) objM25695b;
                    Objects.toString(enumC12368g);
                    long j111115 = c25755a7.f89199h;
                    c1345b8.getClass();
                    zM2266b = m2266b(interfaceC23431b5, j111115);
                    if (!zM2266b) {
                        Objects.toString(enumC12368g);
                        C23128j.m29427h();
                        if (enumC12368g == EnumC12368g.SDCARD) {
                            c1347d.f4078a = c1345b8;
                            c1347d.f4079b = c1909b5;
                            c1347d.f4080c = interfaceC0269e5;
                            c1347d.f4081d = interfaceC23431b5;
                            c1347d.f4082e = c25755a7;
                            c1347d.f4090y = 6;
                            objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                            if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM6224f2 = Unit.f64582a;
                            }
                            if (objM6224f2 == obj3) {
                                return obj3;
                            }
                            c1345b9 = c1345b8;
                            long j111116 = c25755a7.f89199h;
                            c1345b9.getClass();
                            zM2266b = m2266b(interfaceC23431b5, j111116);
                        }
                        if (!zM2266b) {
                            c25755a7.f89198g = null;
                            c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                            if (interfaceC23431b5 != null) {
                                c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                            } else {
                                c23430aMo29722a2 = null;
                            }
                            c23433d = (C23433d) c23430aMo29722a2;
                            if (c23433d != null) {
                                l = null;
                            } else {
                                l = null;
                            }
                            long j111117 = c1909b5.f6232a;
                            interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                            return c25755a7;
                        }
                    }
                    i16 = c1909b5.f6234c;
                    if (i16 == 1) {
                        c25755a7.f89194c = 1;
                        return c25755a7;
                    }
                    if (i16 != 2) {
                        c25755a7.f89194c = 3;
                        return c25755a7;
                    }
                    c25755a7.f89194c = 2;
                    return c25755a7;
                }
                str6 = str4;
                str7 = str2;
                PurchaseResponse.ErrorCode code13 = storeErrorCondition.getCode();
                obj2 = obj4;
                str8 = str3;
                long extErrorCode5 = storeErrorCondition.getExtErrorCode();
                String description9 = storeErrorCondition.getDescription();
                c1347d2 = c1347d;
                StringBuilder sb6 = new StringBuilder("storeErrCode: ");
                sb6.append(code13);
                sb6.append(" extErrCode: ");
                sb6.append(extErrorCode5);
                interfaceC0269e3.mo522a(new C1344a(C2446B.m3847a(sb6, " msg: ", description9)));
                if (purchaseResponse.get_cancelsPurchaseBatch()) {
                    c25755a2.m32180a(EnumC1351h.CANCEL_BATCH);
                    long j111118 = c1909b3.f6232a;
                    PurchaseResponse.ErrorCode code14 = storeErrorCondition.getCode();
                    storeErrorCondition.getExtErrorCode();
                    storeErrorCondition.getDescription();
                    Objects.toString(code14);
                    return c25755a2;
                }
                i14 = a.f4064a[storeErrorCondition.getCode().ordinal()];
                if (i14 == 1) {
                    c25755a2.m32180a(EnumC1351h.STORE_ERROR);
                    c25755a2.f89205n = storeErrorCondition.getCode();
                    long j111119 = c1909b3.f6232a;
                    String description10 = storeErrorCondition.getDescription();
                    StringBuilder sbM3021g10 = C1787a.m3021g(j111119, "fetchAssetData() iTunes STORE ERROR item persistentId: ", " playbackId: ");
                    sbM3021g10.append(c1909b3.f6233b);
                    sbM3021g10.append(" name: ");
                    sbM3021g10.append(c1909b3.f6236e);
                    sbM3021g10.append(" msg: ");
                    sbM3021g10.append(description10);
                    C4060K.m6151c(Log.e("DownloadFactoryImpl", sbM3021g10.toString()));
                } else if (i14 != 2) {
                    long j123 = c1909b3.f6232a;
                    PurchaseResponse.ErrorCode code15 = storeErrorCondition.getCode();
                    storeErrorCondition.getExtErrorCode();
                    storeErrorCondition.getDescription();
                    Objects.toString(code15);
                    c25755a2.m32180a(EnumC1351h.RETRY_ITEM);
                    Unit unit14 = Unit.f64582a;
                } else {
                    storeErrorCondition.getExtErrorCode();
                    long j24 = c1909b3.f6232a;
                    storeErrorCondition.getDescription();
                    c1345b6.getClass();
                    C18715d.m24829d().getClass();
                    if (C18715d.m24831f(context2)) {
                        enumC1351h = EnumC1351h.RETRY_ITEM;
                    } else {
                        enumC1351h = EnumC1351h.IGNORE;
                    }
                    c25755a2.m32180a(enumC1351h);
                    Unit unit15 = Unit.f64582a;
                }
                str13 = str6;
                str14 = str7;
                str15 = str8;
                c25755a5 = null;
                c1345b6.getClass();
                zM2267c = m2267c(c1909b3);
                j10 = c1909b3.f6233b;
                if (zM2267c) {
                    c25755a2.f89200i = j10 + ".m4v";
                }
                c25755a2.f89192a = String.valueOf(j10);
                if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                    C19981l.m26522d(str5);
                    C25755a c25755a18 = c25755a2;
                    c1354k = new C1354k(str5, str14, str13, str15, c25755a18);
                    str17 = str5;
                    c25755a6 = c25755a18;
                    c1347d = c1347d2;
                    c1347d.f4078a = c1345b6;
                    c1347d.f4079b = c1909b3;
                    c1347d.f4080c = interfaceC0269e3;
                    c1347d.f4081d = interfaceC23431b3;
                    c1347d.f4082e = c25755a6;
                    c1347d.f4083f = c25755a5;
                    c1347d.f4084g = str17;
                    c1347d.f4085h = c1354k;
                    c1347d.f4086j = null;
                    c1347d.f4087k = null;
                    c1347d.f4090y = 4;
                    obj3 = obj2;
                    if (c1354k.m2279k(c1347d) == obj3) {
                        return obj3;
                    }
                    interfaceC23431b4 = interfaceC23431b3;
                    interfaceC0269e4 = interfaceC0269e3;
                    c1909b4 = c1909b3;
                    c1345b7 = c1345b6;
                    enumC1351h2 = c1354k.f4116g;
                    if (enumC1351h2 == null) {
                        c1345b6 = c1345b7;
                        c1909b3 = c1909b4;
                        interfaceC0269e3 = interfaceC0269e4;
                        interfaceC23431b3 = interfaceC23431b4;
                        c25755a2 = c25755a6;
                    } else {
                        if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                            interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                            c25755a6.getClass();
                            c25755a6.f89204m = enumC1351h2;
                            return c25755a6;
                        }
                        if (c25755a5 == null) {
                            interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                            c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                            return c25755a6;
                        }
                        long j1111110 = c1909b4.f6232a;
                        c1345b6 = c1345b7;
                        c1909b3 = c1909b4;
                        interfaceC0269e3 = interfaceC0269e4;
                        interfaceC23431b3 = interfaceC23431b4;
                        c25755a2 = c25755a5;
                    }
                } else {
                    str17 = str5;
                    obj3 = obj2;
                    c1347d = c1347d2;
                }
                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                    c25755a2.f89201j = str17;
                    i15 = c1909b3.f6234c;
                    j11 = c1909b3.f6233b;
                    if (i15 == 1) {
                        c25755a2.f89200i = j11 + "_HQ.m4a";
                    } else if (i15 != 2) {
                        c25755a2.f89200i = j11 + "_HQ.m4p";
                    } else {
                        c25755a2.f89200i = j11 + "_HQ.m4a";
                    }
                    c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                }
                C19383J c19383j11 = C19383J.f62054a;
                c1347d.f4078a = c1345b6;
                c1347d.f4079b = c1909b3;
                c1347d.f4080c = interfaceC0269e3;
                c1347d.f4081d = interfaceC23431b3;
                c1347d.f4082e = c25755a2;
                c1347d.f4083f = null;
                c1347d.f4084g = null;
                c1347d.f4085h = null;
                c1347d.f4086j = null;
                c1347d.f4087k = null;
                c1347d.f4090y = 5;
                objM25695b = c19383j11.m25695b(c1347d);
                if (objM25695b == obj3) {
                    return obj3;
                }
                c1345b8 = c1345b6;
                c25755a7 = c25755a2;
                interfaceC23431b5 = interfaceC23431b3;
                interfaceC0269e5 = interfaceC0269e3;
                c1909b5 = c1909b3;
                enumC12368g = (EnumC12368g) objM25695b;
                Objects.toString(enumC12368g);
                long j1111111 = c25755a7.f89199h;
                c1345b8.getClass();
                zM2266b = m2266b(interfaceC23431b5, j1111111);
                if (!zM2266b) {
                    Objects.toString(enumC12368g);
                    C23128j.m29427h();
                    if (enumC12368g == EnumC12368g.SDCARD) {
                        c1347d.f4078a = c1345b8;
                        c1347d.f4079b = c1909b5;
                        c1347d.f4080c = interfaceC0269e5;
                        c1347d.f4081d = interfaceC23431b5;
                        c1347d.f4082e = c25755a7;
                        c1347d.f4090y = 6;
                        objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                        if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM6224f2 = Unit.f64582a;
                        }
                        if (objM6224f2 == obj3) {
                            return obj3;
                        }
                        c1345b9 = c1345b8;
                        long j1111112 = c25755a7.f89199h;
                        c1345b9.getClass();
                        zM2266b = m2266b(interfaceC23431b5, j1111112);
                    }
                    if (!zM2266b) {
                        c25755a7.f89198g = null;
                        c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                        if (interfaceC23431b5 != null) {
                            c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                        } else {
                            c23430aMo29722a2 = null;
                        }
                        c23433d = (C23433d) c23430aMo29722a2;
                        if (c23433d != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        long j1111113 = c1909b5.f6232a;
                        interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                        return c25755a7;
                    }
                }
                i16 = c1909b5.f6234c;
                if (i16 == 1) {
                    c25755a7.f89194c = 1;
                    return c25755a7;
                }
                if (i16 != 2) {
                    c25755a7.f89194c = 3;
                    return c25755a7;
                }
                c25755a7.f89194c = 2;
                return c25755a7;
            case 4:
                c1354k = (C1354k) c1347d.f4085h;
                str17 = (String) c1347d.f4084g;
                c25755a5 = c1347d.f4083f;
                c25755a6 = (C25755a) c1347d.f4082e;
                interfaceC23431b4 = (InterfaceC23431b) c1347d.f4081d;
                interfaceC0269e4 = (InterfaceC0269e) c1347d.f4080c;
                c1909b4 = (C1909b) c1347d.f4079b;
                c1345b7 = c1347d.f4078a;
                C8541r.m11034b(objM25695b);
                obj3 = obj4;
                enumC1351h2 = c1354k.f4116g;
                if (enumC1351h2 == null) {
                    c1345b6 = c1345b7;
                    c1909b3 = c1909b4;
                    interfaceC0269e3 = interfaceC0269e4;
                    interfaceC23431b3 = interfaceC23431b4;
                    c25755a2 = c25755a6;
                } else {
                    if (enumC1351h2 != EnumC1351h.RETRY_DIFFERENT_FLAVOR) {
                        interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                        c25755a6.getClass();
                        c25755a6.f89204m = enumC1351h2;
                        return c25755a6;
                    }
                    if (c25755a5 == null) {
                        interfaceC0269e4.mo522a(new C1344a(C0001b.m5e("fetchAssetData set Asset Data failed: ", enumC1351h2.name())));
                        c25755a6.m32180a(EnumC1351h.STORE_ERROR);
                        return c25755a6;
                    }
                    long j1111114 = c1909b4.f6232a;
                    c1345b6 = c1345b7;
                    c1909b3 = c1909b4;
                    interfaceC0269e3 = interfaceC0269e4;
                    interfaceC23431b3 = interfaceC23431b4;
                    c25755a2 = c25755a5;
                }
                if (!MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(c25755a2.f89202k)) {
                    c25755a2.f89201j = str17;
                    i15 = c1909b3.f6234c;
                    j11 = c1909b3.f6233b;
                    if (i15 == 1) {
                        c25755a2.f89200i = j11 + "_HQ.m4a";
                    } else if (i15 != 2) {
                        c25755a2.f89200i = j11 + "_HQ.m4p";
                    } else {
                        c25755a2.f89200i = j11 + "_HQ.m4a";
                    }
                    c25755a2.f89203l = AudioQuality.HIGH_QUALITY;
                }
                C19383J c19383j12 = C19383J.f62054a;
                c1347d.f4078a = c1345b6;
                c1347d.f4079b = c1909b3;
                c1347d.f4080c = interfaceC0269e3;
                c1347d.f4081d = interfaceC23431b3;
                c1347d.f4082e = c25755a2;
                c1347d.f4083f = null;
                c1347d.f4084g = null;
                c1347d.f4085h = null;
                c1347d.f4086j = null;
                c1347d.f4087k = null;
                c1347d.f4090y = 5;
                objM25695b = c19383j12.m25695b(c1347d);
                if (objM25695b == obj3) {
                    return obj3;
                }
                c1345b8 = c1345b6;
                c25755a7 = c25755a2;
                interfaceC23431b5 = interfaceC23431b3;
                interfaceC0269e5 = interfaceC0269e3;
                c1909b5 = c1909b3;
                enumC12368g = (EnumC12368g) objM25695b;
                Objects.toString(enumC12368g);
                long j1111115 = c25755a7.f89199h;
                c1345b8.getClass();
                zM2266b = m2266b(interfaceC23431b5, j1111115);
                if (!zM2266b) {
                    Objects.toString(enumC12368g);
                    C23128j.m29427h();
                    if (enumC12368g == EnumC12368g.SDCARD) {
                        c1347d.f4078a = c1345b8;
                        c1347d.f4079b = c1909b5;
                        c1347d.f4080c = interfaceC0269e5;
                        c1347d.f4081d = interfaceC23431b5;
                        c1347d.f4082e = c25755a7;
                        c1347d.f4090y = 6;
                        objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                        if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM6224f2 = Unit.f64582a;
                        }
                        if (objM6224f2 == obj3) {
                            return obj3;
                        }
                        c1345b9 = c1345b8;
                        long j1111116 = c25755a7.f89199h;
                        c1345b9.getClass();
                        zM2266b = m2266b(interfaceC23431b5, j1111116);
                    }
                    if (!zM2266b) {
                        c25755a7.f89198g = null;
                        c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                        if (interfaceC23431b5 != null) {
                            c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                        } else {
                            c23430aMo29722a2 = null;
                        }
                        c23433d = (C23433d) c23430aMo29722a2;
                        if (c23433d != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        long j1111117 = c1909b5.f6232a;
                        interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                        return c25755a7;
                    }
                }
                i16 = c1909b5.f6234c;
                if (i16 == 1) {
                    c25755a7.f89194c = 1;
                    return c25755a7;
                }
                if (i16 != 2) {
                    c25755a7.f89194c = 3;
                    return c25755a7;
                }
                c25755a7.f89194c = 2;
                return c25755a7;
            case 5:
                c25755a7 = (C25755a) c1347d.f4082e;
                interfaceC23431b5 = (InterfaceC23431b) c1347d.f4081d;
                InterfaceC0269e interfaceC0269e9 = (InterfaceC0269e) c1347d.f4080c;
                C1909b c1909b8 = (C1909b) c1347d.f4079b;
                c1345b8 = c1347d.f4078a;
                C8541r.m11034b(objM25695b);
                obj3 = obj4;
                interfaceC0269e5 = interfaceC0269e9;
                c1909b5 = c1909b8;
                enumC12368g = (EnumC12368g) objM25695b;
                Objects.toString(enumC12368g);
                long j1111118 = c25755a7.f89199h;
                c1345b8.getClass();
                zM2266b = m2266b(interfaceC23431b5, j1111118);
                if (!zM2266b) {
                    Objects.toString(enumC12368g);
                    C23128j.m29427h();
                    if (enumC12368g == EnumC12368g.SDCARD) {
                        c1347d.f4078a = c1345b8;
                        c1347d.f4079b = c1909b5;
                        c1347d.f4080c = interfaceC0269e5;
                        c1347d.f4081d = interfaceC23431b5;
                        c1347d.f4082e = c25755a7;
                        c1347d.f4090y = 6;
                        objM6224f2 = C4101g.m6224f(C4045C0.f13734a, new C1350g(2, null), c1347d);
                        if (objM6224f2 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM6224f2 = Unit.f64582a;
                        }
                        if (objM6224f2 == obj3) {
                            return obj3;
                        }
                        c1345b9 = c1345b8;
                        long j1111119 = c25755a7.f89199h;
                        c1345b9.getClass();
                        zM2266b = m2266b(interfaceC23431b5, j1111119);
                    }
                    if (!zM2266b) {
                        c25755a7.f89198g = null;
                        c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                        if (interfaceC23431b5 != null) {
                            c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                        } else {
                            c23430aMo29722a2 = null;
                        }
                        c23433d = (C23433d) c23430aMo29722a2;
                        if (c23433d != null) {
                            l = null;
                        } else {
                            l = null;
                        }
                        long j11111110 = c1909b5.f6232a;
                        interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                        return c25755a7;
                    }
                }
                i16 = c1909b5.f6234c;
                if (i16 == 1) {
                    c25755a7.f89194c = 1;
                    return c25755a7;
                }
                if (i16 != 2) {
                    c25755a7.f89194c = 3;
                    return c25755a7;
                }
                c25755a7.f89194c = 2;
                return c25755a7;
            case 6:
                c25755a7 = (C25755a) c1347d.f4082e;
                interfaceC23431b5 = (InterfaceC23431b) c1347d.f4081d;
                interfaceC0269e5 = (InterfaceC0269e) c1347d.f4080c;
                c1909b5 = (C1909b) c1347d.f4079b;
                c1345b9 = c1347d.f4078a;
                C8541r.m11034b(objM25695b);
                long j11111111 = c25755a7.f89199h;
                c1345b9.getClass();
                zM2266b = m2266b(interfaceC23431b5, j11111111);
                if (!zM2266b) {
                    c25755a7.f89198g = null;
                    c25755a7.m32180a(EnumC1351h.FREE_SPACE_CONSTRAINT_ERROR);
                    if (interfaceC23431b5 != null) {
                        c23430aMo29722a2 = interfaceC23431b5.mo29722a(C23430a.a.FREE_STORAGE);
                    } else {
                        c23430aMo29722a2 = null;
                    }
                    c23433d = (C23433d) c23430aMo29722a2;
                    if (c23433d != null) {
                        l = null;
                    } else {
                        l = null;
                    }
                    long j11111112 = c1909b5.f6232a;
                    interfaceC0269e5.mo522a(new C1344a("DOWNLOAD FREE SPACE CONSTRAINT ERROR id: " + c1909b5.f6233b + " endpoint: " + c1909b5.f6234c + " type: " + c1909b5.f6235d + " size: " + c25755a7.f89199h + " freeSpace: " + l));
                    return c25755a7;
                }
                i16 = c1909b5.f6234c;
                if (i16 == 1) {
                    c25755a7.f89194c = 1;
                    return c25755a7;
                }
                if (i16 != 2) {
                    c25755a7.f89194c = 3;
                    return c25755a7;
                }
                c25755a7.f89194c = 2;
                return c25755a7;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2266b(InterfaceC23431b interfaceC23431b, long j10) {
        C23433d c23433d = (C23433d) (interfaceC23431b != null ? interfaceC23431b.mo29722a(C23430a.a.FREE_STORAGE) : null);
        if (c23433d == null) {
            return true;
        }
        C25334b c25334b = c23433d.f78250b;
        return (c25334b != null ? c25334b.m31379a() : Long.MAX_VALUE) > j10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2267c(C1909b c1909b) {
        int i10 = c1909b.f6235d;
        return i10 == 2 || i10 == 30 || i10 == 27;
    }

    /* JADX INFO: renamed from: d */
    public static void m2268d(C25755a c25755a, PurchaseAsset purchaseAsset) {
        if (MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.equals(purchaseAsset.flavor())) {
            c25755a.f89206o = purchaseAsset.url();
            return;
        }
        c25755a.f89199h = purchaseAsset.fileSize();
        purchaseAsset.downloadKey();
        c25755a.f89198g = purchaseAsset.url();
        for (Long l : purchaseAsset.sinfIdentifiers()) {
            long jLongValue = l.longValue();
            byte[] bArrSinfById = purchaseAsset.sinfById(jLongValue);
            if (bArrSinfById != null && bArrSinfById.length != 0) {
                c25755a.f89195d.put(Integer.valueOf((int) jLongValue), bArrSinfById);
            }
            byte[] bArrSinf2ById = purchaseAsset.sinf2ById(jLongValue);
            if (bArrSinf2ById != null && bArrSinf2ById.length != 0) {
                c25755a.f89196e.put(Integer.valueOf((int) jLongValue), bArrSinf2ById);
            }
            byte[] bArrDpInfoById = purchaseAsset.dpInfoById(jLongValue);
            if (bArrDpInfoById != null && bArrDpInfoById.length != 0) {
                c25755a.f89197f.put(Integer.valueOf((int) jLongValue), bArrDpInfoById);
            }
        }
        List<String> listHashStrings = purchaseAsset.hashStrings();
        if (listHashStrings.isEmpty()) {
            return;
        }
    }
}

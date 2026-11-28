package p098Ea;

import ai.C8541r;
import android.content.Context;
import android.content.res.Resources;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchData;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p224Kb.C3258b;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p326Pb.C4603e;
import p712ja.C19402T;
import p803oi.InterfaceC21237p;
import p883tb.C23314g;
import p994zb.C25777e;

/* JADX INFO: renamed from: Ea.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper$search$3", m24904f = "VoiceSearchHelper.kt", m24905l = {C13449BR.showButton, 383, C13449BR.showDescription, C13449BR.showShareButtons, C13449BR.softKeyboardHeight}, m24906m = "invokeSuspend")
public final class C1052k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C1042a.a f3346a;

    /* JADX INFO: renamed from: b */
    public String f3347b;

    /* JADX INFO: renamed from: c */
    public int f3348c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f3349d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f3350e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f3351f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1042a.a f3352g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f3353h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1052k(Context context, String str, C1042a.a aVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f3350e = context;
        this.f3351f = str;
        this.f3352g = aVar;
        this.f3353h = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1052k c1052k = new C1052k(this.f3350e, this.f3351f, this.f3352g, this.f3353h, continuation);
        c1052k.f3349d = obj;
        return c1052k;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1052k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[PHI: r0
      0x00bb: PHI (r0v7 Nj.G) = (r0v5 Nj.G), (r0v6 Nj.G), (r0v26 Nj.G) binds: [B:24:0x0084, B:36:0x00b7, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0185 A[Catch: g -> 0x01b0, Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a3 A[Catch: g -> 0x01b0, Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b2 A[Catch: g -> 0x01b0, Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01bb A[Catch: g -> 0x01b0, Exception -> 0x01bf, TRY_LEAVE, TryCatch #1 {Exception -> 0x01bf, blocks: (B:13:0x003a, B:82:0x0199, B:84:0x01a3, B:87:0x01aa, B:90:0x01b2, B:76:0x0181, B:78:0x0185, B:91:0x01bb), top: B:110:0x0015 }] */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ea, code lost:
    
        if (r0 == r2) goto L103;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        Object objM25711e;
        Object objM6901b;
        DeveloperToken developerToken;
        String token;
        Object objM25712g;
        BagConfig bagConfigLastBagConfig;
        String countryCode;
        String string;
        LinkedHashMap linkedHashMap;
        boolean z10;
        boolean z11;
        String str;
        String str2;
        Object objM5113a;
        C1042a.a aVar;
        String str3;
        boolean z12;
        String str4;
        String str5;
        List<VoiceSearchData> dataList;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3348c;
        C1042a.a aVar2 = this.f3352g;
        String str6 = this.f3351f;
        String str7 = this.f3353h;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f3349d;
                C1043b c1043b = C1043b.f3301a;
                C19402T c19402t = C19402T.f62131a;
                this.f3349d = interfaceC4052G;
                this.f3348c = 1;
                c19402t.getClass();
                objM25711e = c19402t.m25711e("key_api_token_musicAndroid", this);
                if (objM25711e != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC4052G = (InterfaceC4052G) this.f3349d;
                    C8541r.m11034b(obj);
                    objM6901b = obj;
                    developerToken = (DeveloperToken) objM6901b;
                    if (developerToken != null) {
                        token = developerToken.getToken();
                    } else {
                        token = null;
                    }
                    C1043b.f3307g = token;
                    C19402T c19402t2 = C19402T.f62131a;
                    String str8 = C1043b.f3307g;
                    this.f3349d = interfaceC4052G;
                    this.f3348c = 3;
                    objM25712g = c19402t2.m25712g("key_api_token_musicAndroid", str8, this);
                    if (objM25712g != enumC18475a) {
                        objM25712g = Unit.f64582a;
                    }
                    if (objM25712g != enumC18475a) {
                        C15564i.f52666a.getClass();
                        bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                        if (bagConfigLastBagConfig != null) {
                            countryCode = bagConfigLastBagConfig.getCountryCode();
                        } else {
                            countryCode = null;
                        }
                        Resources resources = this.f3350e.getResources();
                        if (countryCode == null) {
                            countryCode = "us";
                        }
                        string = resources.getString(R.string.search_media_api_url, countryCode);
                        C19981l.m26524f(string, "getString(...)");
                        C1043b.f3301a.getClass();
                        linkedHashMap = new LinkedHashMap();
                        z10 = true;
                        linkedHashMap.put("with", "broadcastStations");
                        if (str6 != null) {
                            if (str6.equals("ARTIST")) {
                                linkedHashMap.put("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            if (str6.equals("songs")) {
                                linkedHashMap.put("filter[artists]", str4);
                            } else {
                                linkedHashMap.put("filter[artists]", str4);
                            }
                            if (str6.equals("PLAYLIST")) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z12) {
                                linkedHashMap.put("entity", str6);
                            }
                        } else {
                            z11 = true;
                        }
                        str = C1043b.f3303c;
                        if (z11) {
                            linkedHashMap.put("term", str);
                        }
                        str2 = C1043b.f3307g;
                        if (str2 != null) {
                            C0767v.m1394e();
                            this.f3349d = interfaceC4052G;
                            this.f3346a = aVar2;
                            this.f3347b = str7;
                            this.f3348c = 4;
                            objM5113a = C3258b.m5113a(string, str2, linkedHashMap, this);
                            if (objM5113a != enumC18475a) {
                                aVar = aVar2;
                                str3 = str7;
                                VoiceSearchResponse voiceSearchResponse = (VoiceSearchResponse) objM5113a;
                                dataList = voiceSearchResponse.getDataList();
                                if (dataList != null) {
                                    C1043b.f3301a.getClass();
                                    C1043b.m1774k(str3, aVar);
                                } else {
                                    C1043b.f3301a.getClass();
                                    C1043b.m1774k(str3, aVar);
                                }
                            }
                        } else {
                            aVar2.mo1762b(str7);
                        }
                        return Unit.f64582a;
                    }
                    return enumC18475a;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                        C1043b.f3307g = null;
                        C1043b.f3301a.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        C4101g.m6221c(C1043b.f3308h, null, null, new C1052k(AppleMusicApplication.C10541a.m15193a(), str6, aVar2, str7, null), 3);
                        return Unit.f64582a;
                    }
                    String str9 = this.f3347b;
                    aVar = this.f3346a;
                    try {
                        C8541r.m11034b(obj);
                        str3 = str9;
                        objM5113a = obj;
                        VoiceSearchResponse voiceSearchResponse2 = (VoiceSearchResponse) objM5113a;
                        dataList = voiceSearchResponse2.getDataList();
                        if (dataList != null || dataList.isEmpty()) {
                            C1043b.f3301a.getClass();
                            C1043b.m1774k(str3, aVar);
                        } else {
                            C1043b.m1769f(C1043b.f3301a, voiceSearchResponse2, aVar, false);
                        }
                    } catch (C23314g e10) {
                        e = e10;
                        z10 = true;
                        if (e.f77957a == 401 || C1043b.f3306f) {
                            C1043b.f3301a.getClass();
                            aVar2.mo1762b(str7);
                        } else {
                            C1043b.f3306f = z10;
                            C19402T c19402t3 = C19402T.f62131a;
                            this.f3349d = e;
                            this.f3346a = null;
                            this.f3347b = null;
                            this.f3348c = 5;
                            Object objM25712g2 = c19402t3.m25712g("key_api_token_musicAndroid", null, this);
                            if (objM25712g2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM25712g2 = Unit.f64582a;
                            }
                        }
                    }
                    return Unit.f64582a;
                }
                interfaceC4052G = (InterfaceC4052G) this.f3349d;
                C8541r.m11034b(obj);
                C15564i.f52666a.getClass();
                bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                if (bagConfigLastBagConfig != null) {
                    countryCode = bagConfigLastBagConfig.getCountryCode();
                } else {
                    countryCode = null;
                }
                Resources resources2 = this.f3350e.getResources();
                if (countryCode == null) {
                    countryCode = "us";
                }
                string = resources2.getString(R.string.search_media_api_url, countryCode);
                C19981l.m26524f(string, "getString(...)");
                C1043b.f3301a.getClass();
                linkedHashMap = new LinkedHashMap();
                z10 = true;
                linkedHashMap.put("with", "broadcastStations");
                if (str6 != null) {
                    if (str6.equals("ARTIST")) {
                        linkedHashMap.put("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if ((str6.equals("songs") || str6.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) && (str4 = C1043b.f3305e) != null) {
                        linkedHashMap.put("filter[artists]", str4);
                    }
                    if (str6.equals("PLAYLIST") || (str5 = C1043b.f3304d) == null || !C1708A.m2849F(str5, "mix", false)) {
                        z11 = true;
                    } else {
                        String strConcat = C1043b.f3303c;
                        C19981l.m26522d(strConcat);
                        if (!C1708A.m2849F(strConcat, "mix", false)) {
                            strConcat = strConcat.concat("mix");
                        }
                        linkedHashMap.put("filter[modules]", C1732w.m2970B(C1732w.m2970B(strConcat, " ", ""), "mix", C15564i.m19419a()));
                        z12 = false;
                        z11 = false;
                    }
                    if (z12) {
                        linkedHashMap.put("entity", str6);
                    }
                } else {
                    z11 = true;
                }
                str = C1043b.f3303c;
                if (z11 && str != null) {
                    linkedHashMap.put("term", str);
                }
                try {
                    str2 = C1043b.f3307g;
                    if (str2 != null) {
                        C0767v.m1394e();
                        this.f3349d = interfaceC4052G;
                        this.f3346a = aVar2;
                        this.f3347b = str7;
                        this.f3348c = 4;
                        objM5113a = C3258b.m5113a(string, str2, linkedHashMap, this);
                        if (objM5113a != enumC18475a) {
                            return enumC18475a;
                        }
                        aVar = aVar2;
                        str3 = str7;
                        VoiceSearchResponse voiceSearchResponse3 = (VoiceSearchResponse) objM5113a;
                        dataList = voiceSearchResponse3.getDataList();
                        if (dataList != null) {
                            C1043b.f3301a.getClass();
                            C1043b.m1774k(str3, aVar);
                        } else {
                            C1043b.f3301a.getClass();
                            C1043b.m1774k(str3, aVar);
                        }
                    } else {
                        aVar2.mo1762b(str7);
                    }
                } catch (C23314g e11) {
                    e = e11;
                    if (e.f77957a == 401) {
                    }
                    C1043b.f3301a.getClass();
                    aVar2.mo1762b(str7);
                }
                return Unit.f64582a;
            }
            interfaceC4052G = (InterfaceC4052G) this.f3349d;
            C8541r.m11034b(obj);
            objM25711e = obj;
            String str10 = (String) objM25711e;
            C1043b.f3307g = str10;
            if (str10 != null) {
                C15564i.f52666a.getClass();
                bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                if (bagConfigLastBagConfig != null) {
                    countryCode = bagConfigLastBagConfig.getCountryCode();
                } else {
                    countryCode = null;
                }
                Resources resources3 = this.f3350e.getResources();
                if (countryCode == null) {
                    countryCode = "us";
                }
                string = resources3.getString(R.string.search_media_api_url, countryCode);
                C19981l.m26524f(string, "getString(...)");
                C1043b.f3301a.getClass();
                linkedHashMap = new LinkedHashMap();
                z10 = true;
                linkedHashMap.put("with", "broadcastStations");
                if (str6 != null) {
                    if (str6.equals("ARTIST")) {
                        linkedHashMap.put("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (str6.equals("songs")) {
                        linkedHashMap.put("filter[artists]", str4);
                    } else {
                        linkedHashMap.put("filter[artists]", str4);
                    }
                    if (str6.equals("PLAYLIST")) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (z12) {
                        linkedHashMap.put("entity", str6);
                    }
                } else {
                    z11 = true;
                }
                str = C1043b.f3303c;
                if (z11) {
                    linkedHashMap.put("term", str);
                }
                str2 = C1043b.f3307g;
                if (str2 != null) {
                    C0767v.m1394e();
                    this.f3349d = interfaceC4052G;
                    this.f3346a = aVar2;
                    this.f3347b = str7;
                    this.f3348c = 4;
                    objM5113a = C3258b.m5113a(string, str2, linkedHashMap, this);
                    if (objM5113a != enumC18475a) {
                        aVar = aVar2;
                        str3 = str7;
                        VoiceSearchResponse voiceSearchResponse4 = (VoiceSearchResponse) objM5113a;
                        dataList = voiceSearchResponse4.getDataList();
                        if (dataList != null) {
                            C1043b.f3301a.getClass();
                            C1043b.m1774k(str3, aVar);
                        } else {
                            C1043b.f3301a.getClass();
                            C1043b.m1774k(str3, aVar);
                        }
                    }
                } else {
                    aVar2.mo1762b(str7);
                }
                return Unit.f64582a;
            }
            C0767v.m1394e();
            this.f3349d = interfaceC4052G;
            this.f3348c = 2;
            objM6901b = C4603e.m6901b(new C25777e(1, null), this);
            if (objM6901b != enumC18475a) {
                developerToken = (DeveloperToken) objM6901b;
                if (developerToken != null) {
                    token = developerToken.getToken();
                } else {
                    token = null;
                }
                C1043b.f3307g = token;
                C19402T c19402t4 = C19402T.f62131a;
                String str11 = C1043b.f3307g;
                this.f3349d = interfaceC4052G;
                this.f3348c = 3;
                objM25712g = c19402t4.m25712g("key_api_token_musicAndroid", str11, this);
                if (objM25712g != enumC18475a) {
                    objM25712g = Unit.f64582a;
                }
                if (objM25712g != enumC18475a) {
                    C15564i.f52666a.getClass();
                    bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                    if (bagConfigLastBagConfig != null) {
                        countryCode = bagConfigLastBagConfig.getCountryCode();
                    } else {
                        countryCode = null;
                    }
                    Resources resources4 = this.f3350e.getResources();
                    if (countryCode == null) {
                        countryCode = "us";
                    }
                    string = resources4.getString(R.string.search_media_api_url, countryCode);
                    C19981l.m26524f(string, "getString(...)");
                    C1043b.f3301a.getClass();
                    linkedHashMap = new LinkedHashMap();
                    z10 = true;
                    linkedHashMap.put("with", "broadcastStations");
                    if (str6 != null) {
                        if (str6.equals("ARTIST")) {
                            linkedHashMap.put("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (str6.equals("songs")) {
                            linkedHashMap.put("filter[artists]", str4);
                        } else {
                            linkedHashMap.put("filter[artists]", str4);
                        }
                        if (str6.equals("PLAYLIST")) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (z12) {
                            linkedHashMap.put("entity", str6);
                        }
                    } else {
                        z11 = true;
                    }
                    str = C1043b.f3303c;
                    if (z11) {
                        linkedHashMap.put("term", str);
                    }
                    str2 = C1043b.f3307g;
                    if (str2 != null) {
                        C0767v.m1394e();
                        this.f3349d = interfaceC4052G;
                        this.f3346a = aVar2;
                        this.f3347b = str7;
                        this.f3348c = 4;
                        objM5113a = C3258b.m5113a(string, str2, linkedHashMap, this);
                        if (objM5113a != enumC18475a) {
                            aVar = aVar2;
                            str3 = str7;
                            VoiceSearchResponse voiceSearchResponse5 = (VoiceSearchResponse) objM5113a;
                            dataList = voiceSearchResponse5.getDataList();
                            if (dataList != null) {
                                C1043b.f3301a.getClass();
                                C1043b.m1774k(str3, aVar);
                            } else {
                                C1043b.f3301a.getClass();
                                C1043b.m1774k(str3, aVar);
                            }
                        }
                    } else {
                        aVar2.mo1762b(str7);
                    }
                    return Unit.f64582a;
                }
            }
            return enumC18475a;
        } catch (Exception unused) {
            C1043b.f3301a.getClass();
            aVar2.mo1762b(str7);
        }
    }
}

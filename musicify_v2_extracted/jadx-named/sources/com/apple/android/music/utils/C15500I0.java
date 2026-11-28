package com.apple.android.music.utils;

import ai.C8541r;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.internals.Offer;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p244Lb.C3491g;
import p712ja.C19418a1;
import p712ja.C19422c;

/* JADX INFO: renamed from: com.apple.android.music.utils.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15500I0 {

    /* JADX INFO: renamed from: a */
    public static final C15500I0 f52516a = new C15500I0();

    static {
        new MutableLiveData();
    }

    /* JADX INFO: renamed from: b */
    public static final String m19339b(StoreLoc storeLoc, C15513O0.a aVar, String str, boolean z10) {
        String strM10d;
        if (storeLoc == null) {
            return null;
        }
        if (aVar == null) {
            aVar = C15513O0.m19373b(str);
        }
        long j10 = aVar.f52537a;
        if (j10 != 0) {
            strM10d = "Finance.Duration.Years";
        } else {
            j10 = aVar.f52538b;
            if (j10 != 0) {
                strM10d = "Finance.Duration.Months";
            } else {
                j10 = aVar.f52539c;
                if (j10 != 0) {
                    strM10d = "Finance.Duration.Weeks";
                } else {
                    j10 = aVar.f52540d;
                    if (j10 != 0) {
                        strM10d = "Finance.Duration.Days";
                    } else {
                        strM10d = "Finance.Duration";
                        j10 = 0;
                    }
                }
            }
        }
        if (z10) {
            strM10d = strM10d.concat(".Cap");
        }
        if (j10 == 1) {
            strM10d = C0002c.m10d(strM10d, ".One");
        }
        HashMap mapM14323r = C10056H.m14323r(new Pair("num", String.valueOf(j10)));
        f52516a.getClass();
        return m19341d(storeLoc, strM10d, mapM14323r);
    }

    /* JADX INFO: renamed from: c */
    public static final String m19340c(String str, boolean z10) {
        f52516a.getClass();
        return m19339b(m19342e(), C15513O0.m19373b(str), str, z10);
    }

    /* JADX INFO: renamed from: d */
    public static String m19341d(StoreLoc storeLoc, String str, HashMap map) {
        StoreLoc.INSTANCE.getClass();
        String strM2970B = null;
        if (StoreLoc.Companion.m19380a(storeLoc, str) && storeLoc != null) {
            strM2970B = storeLoc.getValueByKey(str);
        }
        if (strM2970B != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (C1708A.m2849F(strM2970B, str2, false) && map.get(str2) != null) {
                    strM2970B = C1732w.m2970B(strM2970B, "@@" + str2 + "@@", str3);
                }
            }
        }
        return strM2970B;
    }

    /* JADX INFO: renamed from: e */
    public static StoreLoc m19342e() {
        C19422c.f62311a.getClass();
        CharSequence charSequence = (CharSequence) C19422c.m25780f().m25679d(C19422c.f62337s, "");
        if (charSequence.length() == 0) {
            charSequence = null;
        }
        return C15483B0.m19285p((String) charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static final String m19343f(String str, HashMap map) {
        f52516a.getClass();
        return m19341d(m19342e(), str, map);
    }

    /* JADX INFO: renamed from: g */
    public static String m19344g(StoreLoc storeLoc, String str, Offer offer, HashMap map, String str2) {
        String strConcat;
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(map);
        C15513O0.a aVarM19373b = C15513O0.m19373b(str2);
        String strM19339b = m19339b(storeLoc, aVarM19373b, null, false);
        if (strM19339b == null) {
            strM19339b = "";
        }
        linkedHashMapM14321B.put("intropricingduration", strM19339b);
        String strM19339b2 = m19339b(storeLoc, aVarM19373b, null, true);
        if (strM19339b2 == null) {
            strM19339b2 = "";
        }
        linkedHashMapM14321B.put("introPricingDuration", strM19339b2);
        String introOfferPriceForDisplay = offer.getIntroOfferPriceForDisplay();
        linkedHashMapM14321B.put("introPrice", introOfferPriceForDisplay != null ? introOfferPriceForDisplay : "");
        long j10 = aVarM19373b.f52537a;
        if (j10 != 0) {
            strConcat = ".PXY";
        } else {
            j10 = aVarM19373b.f52538b;
            if (j10 != 0) {
                strConcat = ".PXM";
            } else {
                j10 = aVarM19373b.f52539c;
                if (j10 != 0) {
                    strConcat = ".PXW";
                } else {
                    j10 = aVarM19373b.f52540d;
                    if (j10 != 0) {
                        strConcat = ".PXD";
                    } else {
                        strConcat = ".PX";
                        j10 = 0;
                    }
                }
            }
        }
        if (offer.getIntroOfferPrice() != null && !C19981l.m26520b(offer.getIntroOfferPrice(), 0.0f)) {
            strConcat = strConcat.concat("Y");
        }
        String strM10d = C0002c.m10d(str, strConcat);
        if (j10 == 1) {
            String strM10d2 = C0002c.m10d(strM10d, ".One");
            StoreLoc.INSTANCE.getClass();
            if (StoreLoc.Companion.m19380a(storeLoc, strM10d2)) {
                strM10d = strM10d2;
            }
        }
        linkedHashMapM14321B.size();
        String strM19341d = m19341d(storeLoc, strM10d, linkedHashMapM14321B);
        if (strM19341d != null) {
            return strM19341d;
        }
        if (storeLoc != null) {
            return storeLoc.getValueByKey("FUSE.UpsellBanner.Subscribe.Long");
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static String m19345j(Context context, String str, Offer offer, HashMap map) {
        StoreLoc storeLocM19342e = m19342e();
        String introOfferPeriod = offer.getIntroOfferPeriod();
        if (introOfferPeriod != null && !introOfferPeriod.equals("0")) {
            return m19344g(storeLocM19342e, str, offer, map, introOfferPeriod);
        }
        String freeTrialPeriod = offer.getFreeTrialPeriod();
        if (freeTrialPeriod != null) {
            return m19344g(storeLocM19342e, str, offer, map, freeTrialPeriod);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r8 == r1) goto L28;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19346k(String str, boolean z10, AbstractC18775c abstractC18775c) {
        C15494F0 c15494f0;
        if (abstractC18775c instanceof C15494F0) {
            c15494f0 = (C15494F0) abstractC18775c;
            int i10 = c15494f0.f52481d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15494f0.f52481d = i10 - Integer.MIN_VALUE;
            } else {
                c15494f0 = new C15494F0(abstractC18775c);
            }
        } else {
            c15494f0 = new C15494F0(abstractC18775c);
        }
        Object objM25681f = c15494f0.f52480c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15494f0.f52481d;
        C15500I0 c15500i0 = f52516a;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            C19422c c19422c = C19422c.f62311a;
            c15494f0.f52478a = str;
            c15494f0.f52479b = z10;
            c15494f0.f52481d = 1;
            c19422c.getClass();
            objM25681f = C19422c.m25780f().m25681f(C19422c.f62337s, c15494f0);
            if (objM25681f != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            z10 = c15494f0.f52479b;
            str = c15494f0.f52478a;
            C8541r.m11034b(objM25681f);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c15494f0.f52478a;
            C8541r.m11034b(objM25681f);
        }
        StoreLoc storeLoc = (StoreLoc) objM25681f;
        if (storeLoc == null) {
            return "";
        }
        c15500i0.getClass();
        String valueByKey = storeLoc.getValueByKey(str);
        return valueByKey == null ? "" : valueByKey;
        StoreLoc storeLocM19285p = C15483B0.m19285p((String) objM25681f);
        if (storeLocM19285p != null && !z10) {
            c15500i0.getClass();
            String valueByKey2 = storeLocM19285p.getValueByKey(str);
            return valueByKey2 == null ? "" : valueByKey2;
        }
        c15494f0.f52478a = str;
        c15494f0.f52481d = 2;
        objM25681f = c15500i0.m19349a(c15494f0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r7 == r1) goto L32;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m19347l(Continuation continuation) {
        C15496G0 c15496g0;
        StoreLoc storeLocM19285p;
        StoreLoc storeLoc;
        StoreLoc storeLoc2;
        if (continuation instanceof C15496G0) {
            c15496g0 = (C15496G0) continuation;
            int i10 = c15496g0.f52508c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15496g0.f52508c = i10 - Integer.MIN_VALUE;
            } else {
                c15496g0 = new C15496G0(continuation);
            }
        } else {
            c15496g0 = new C15496G0(continuation);
        }
        Object objM25681f = c15496g0.f52507b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15496g0.f52508c;
        C15500I0 c15500i0 = f52516a;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            C19422c c19422c = C19422c.f62311a;
            c15496g0.f52508c = 1;
            c19422c.getClass();
            objM25681f = C19422c.m25780f().m25681f(C19422c.f62337s, c15496g0);
            if (objM25681f != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(objM25681f);
        } else {
            if (i11 == 2) {
                storeLocM19285p = c15496g0.f52506a;
                C8541r.m11034b(objM25681f);
                if (!((Boolean) objM25681f).booleanValue()) {
                    return storeLocM19285p;
                }
                c15496g0.f52506a = storeLocM19285p;
                c15496g0.f52508c = 3;
                objM25681f = c15500i0.m19349a(c15496g0);
                if (objM25681f != enumC18475a) {
                    storeLoc = storeLocM19285p;
                }
                return enumC18475a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            storeLoc = c15496g0.f52506a;
            C8541r.m11034b(objM25681f);
        }
        storeLoc2 = (StoreLoc) objM25681f;
        if (storeLoc2 == null) {
            return storeLoc;
        }
        return storeLoc2;
        storeLocM19285p = C15483B0.m19285p((String) objM25681f);
        if (storeLocM19285p != null) {
            c15496g0.f52506a = storeLocM19285p;
            c15496g0.f52508c = 2;
            objM25681f = c15500i0.m19352m(c15496g0);
        } else {
            c15496g0.f52506a = storeLocM19285p;
            c15496g0.f52508c = 3;
            objM25681f = c15500i0.m19349a(c15496g0);
            if (objM25681f != enumC18475a) {
                storeLoc = storeLocM19285p;
                storeLoc2 = (StoreLoc) objM25681f;
                if (storeLoc2 == null) {
                    return storeLoc;
                }
                return storeLoc2;
            }
        }
        return enumC18475a;
    }

    /* JADX INFO: renamed from: n */
    public static void m19348n(StoreLoc storeLoc) {
        String valueByKey = storeLoc.getValueByKey("FUSE.ForYou.NotSubscribed.FreeTrial.CTA");
        C19418a1.f62237a.getClass();
        C19418a1.m25769j().m25683h(C19418a1.f62252p, valueByKey);
        C19418a1.m25769j().m25683h(C19418a1.f62251o, storeLoc.getValueByKey("FUSE.ForYou.NotSubscribed.NonTrial.CTA"));
        C19418a1.m25769j().m25683h(C19418a1.f62253q, storeLoc.getValueByKey("FUSE.UpsellBanner.Subscribe.Long"));
        C19418a1.m25769j().m25683h(C19418a1.f62254r, storeLoc.getValueByKey("FUSE.UpsellBanner.Subscribe.NonTrial.Short"));
        String strM19291v = C15483B0.m19291v(storeLoc);
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62337s, strM19291v);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C19422c.m25780f().m25683h(C19422c.f62305U, Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m19349a(AbstractC18775c abstractC18775c) {
        C15485C0 c15485c0;
        if (abstractC18775c instanceof C15485C0) {
            c15485c0 = (C15485C0) abstractC18775c;
            int i10 = c15485c0.f52445c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15485c0.f52445c = i10 - Integer.MIN_VALUE;
            } else {
                c15485c0 = new C15485C0(this, abstractC18775c);
            }
        } else {
            c15485c0 = new C15485C0(this, abstractC18775c);
        }
        Object objM5411a = c15485c0.f52443a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15485c0.f52445c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM5411a);
                C0767v.m1394e();
                c15485c0.f52445c = 1;
                objM5411a = C3491g.m5411a(c15485c0);
                if (objM5411a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM5411a);
            }
            StoreLoc storeLocM19285p = C15483B0.m19285p((String) objM5411a);
            if (storeLocM19285p == null) {
                return null;
            }
            f52516a.getClass();
            m19348n(storeLocM19285p);
            return storeLocM19285p;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m19350h(String str, AbstractC18775c abstractC18775c) {
        C15487D0 c15487d0;
        if (abstractC18775c instanceof C15487D0) {
            c15487d0 = (C15487D0) abstractC18775c;
            int i10 = c15487d0.f52452d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15487d0.f52452d = i10 - Integer.MIN_VALUE;
            } else {
                c15487d0 = new C15487D0(this, abstractC18775c);
            }
        } else {
            c15487d0 = new C15487D0(this, abstractC18775c);
        }
        Object objM19347l = c15487d0.f52450b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15487d0.f52452d;
        if (i11 == 0) {
            C8541r.m11034b(objM19347l);
            c15487d0.f52449a = str;
            c15487d0.f52452d = 1;
            objM19347l = m19347l(c15487d0);
            if (objM19347l == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c15487d0.f52449a;
            C8541r.m11034b(objM19347l);
        }
        StoreLoc storeLoc = (StoreLoc) objM19347l;
        if (storeLoc != null) {
            return storeLoc.getValueByKey(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        if (r9 == r1) goto L37;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19351i(AbstractC18775c abstractC18775c) {
        C15489E0 c15489e0;
        C15500I0 c15500i0;
        String str;
        StoreLoc storeLocM19285p;
        Map<String, String> map;
        Map<String, String> map2;
        if (abstractC18775c instanceof C15489E0) {
            c15489e0 = (C15489E0) abstractC18775c;
            int i10 = c15489e0.f52458e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15489e0.f52458e = i10 - Integer.MIN_VALUE;
            } else {
                c15489e0 = new C15489E0(this, abstractC18775c);
            }
        } else {
            c15489e0 = new C15489E0(this, abstractC18775c);
        }
        Object objM25681f = c15489e0.f52456c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15489e0.f52458e;
        C10086y c10086y = C10086y.f36820a;
        if (i11 == 0) {
            C8541r.m11034b(objM25681f);
            C19422c c19422c = C19422c.f62311a;
            c15489e0.f52454a = this;
            c15489e0.f52458e = 1;
            c19422c.getClass();
            objM25681f = C19422c.m25780f().m25681f(C19422c.f62337s, c15489e0);
            if (objM25681f != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c15489e0.f52454a;
            C8541r.m11034b(objM25681f);
        } else {
            if (i11 == 2) {
                str = c15489e0.f52455b;
                c15500i0 = c15489e0.f52454a;
                C8541r.m11034b(objM25681f);
                if (((Boolean) objM25681f).booleanValue()) {
                    this = c15500i0;
                    c15489e0.f52454a = null;
                    c15489e0.f52455b = null;
                    c15489e0.f52458e = 3;
                    objM25681f = this.m19349a(c15489e0);
                } else {
                    storeLocM19285p = C15483B0.m19285p(str);
                    if (storeLocM19285p == null && (map = storeLocM19285p.loc) != null) {
                        return map;
                    }
                }
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25681f);
        }
        StoreLoc storeLoc = (StoreLoc) objM25681f;
        return (storeLoc == null || (map2 = storeLoc.loc) == null) ? c10086y : map2;
        String str2 = (String) objM25681f;
        if (str2 != null) {
            c15489e0.f52454a = this;
            c15489e0.f52455b = str2;
            c15489e0.f52458e = 2;
            Object objM19352m = this.m19352m(c15489e0);
            if (objM19352m != enumC18475a) {
                c15500i0 = this;
                str = str2;
                objM25681f = objM19352m;
                if (((Boolean) objM25681f).booleanValue()) {
                    storeLocM19285p = C15483B0.m19285p(str);
                    if (storeLocM19285p == null) {
                    }
                } else {
                    this = c15500i0;
                    c15489e0.f52454a = null;
                    c15489e0.f52455b = null;
                    c15489e0.f52458e = 3;
                    objM25681f = this.m19349a(c15489e0);
                }
            }
        } else {
            c15489e0.f52454a = null;
            c15489e0.f52455b = null;
            c15489e0.f52458e = 3;
            objM25681f = this.m19349a(c15489e0);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m19352m(AbstractC18775c abstractC18775c) {
        C15498H0 c15498h0;
        if (abstractC18775c instanceof C15498H0) {
            c15498h0 = (C15498H0) abstractC18775c;
            int i10 = c15498h0.f52512c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15498h0.f52512c = i10 - Integer.MIN_VALUE;
            } else {
                c15498h0 = new C15498H0(this, abstractC18775c);
            }
        } else {
            c15498h0 = new C15498H0(this, abstractC18775c);
        }
        Object objM25680e = c15498h0.f52510a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15498h0.f52512c;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19422c c19422c = C19422c.f62311a;
            c15498h0.f52512c = 1;
            c19422c.getClass();
            objM25680e = C19422c.m25780f().m25680e(C19422c.f62305U, new Long(0L), c15498h0);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25680e);
        }
        long jLongValue = ((Number) objM25680e).longValue();
        if (jLongValue != 0 && System.currentTimeMillis() - jLongValue <= 86400000) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}

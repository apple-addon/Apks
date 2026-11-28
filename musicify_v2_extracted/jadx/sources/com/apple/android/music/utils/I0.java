package com.apple.android.music.utils;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.mediaapi.models.internals.Offer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I0 f51136a = new I0();

    static {
        new MutableLiveData();
    }

    public static final String b(StoreLoc storeLoc, O0.a aVar, String str, boolean z10) {
        String strD;
        if (storeLoc == null) {
            return null;
        }
        if (aVar == null) {
            aVar = O0.b(str);
        }
        long j10 = aVar.f51157a;
        if (j10 != 0) {
            strD = "Finance.Duration.Years";
        } else {
            j10 = aVar.f51158b;
            if (j10 != 0) {
                strD = "Finance.Duration.Months";
            } else {
                j10 = aVar.f51159c;
                if (j10 != 0) {
                    strD = "Finance.Duration.Weeks";
                } else {
                    j10 = aVar.f51160d;
                    if (j10 != 0) {
                        strD = "Finance.Duration.Days";
                    } else {
                        strD = "Finance.Duration";
                        j10 = 0;
                    }
                }
            }
        }
        if (z10) {
            strD = strD.concat(".Cap");
        }
        if (j10 == 1) {
            strD = A.c.d(strD, ".One");
        }
        HashMap mapR = p042bi.H.r(new Pair("num", String.valueOf(j10)));
        f51136a.getClass();
        return d(storeLoc, strD, mapR);
    }

    public static final String c(String str, boolean z10) {
        f51136a.getClass();
        return b(e(), O0.b(str), str, z10);
    }

    public static String d(StoreLoc storeLoc, String str, HashMap map) {
        StoreLoc.INSTANCE.getClass();
        String strB = null;
        if (StoreLoc.Companion.a(storeLoc, str) && storeLoc != null) {
            strB = storeLoc.getValueByKey(str);
        }
        if (strB != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (Gj.A.F(strB, str2, false) && map.get(str2) != null) {
                    strB = Gj.w.B(strB, "@@" + str2 + "@@", str3);
                }
            }
        }
        return strB;
    }

    public static StoreLoc e() {
        C5107c.f60731a.getClass();
        CharSequence charSequence = (CharSequence) C5107c.f().d(C5107c.f60756s, "");
        if (charSequence.length() == 0) {
            charSequence = null;
        }
        return B0.p((String) charSequence);
    }

    public static final String f(String str, HashMap map) {
        f51136a.getClass();
        return d(e(), str, map);
    }

    public static String g(StoreLoc storeLoc, String str, Offer offer, HashMap map, String str2) {
        String strConcat;
        LinkedHashMap linkedHashMapB = p042bi.H.B(map);
        O0.a aVarB = O0.b(str2);
        String strB = b(storeLoc, aVarB, null, false);
        if (strB == null) {
            strB = "";
        }
        linkedHashMapB.put("intropricingduration", strB);
        String strB2 = b(storeLoc, aVarB, null, true);
        if (strB2 == null) {
            strB2 = "";
        }
        linkedHashMapB.put("introPricingDuration", strB2);
        String introOfferPriceForDisplay = offer.getIntroOfferPriceForDisplay();
        linkedHashMapB.put("introPrice", introOfferPriceForDisplay != null ? introOfferPriceForDisplay : "");
        long j10 = aVarB.f51157a;
        if (j10 != 0) {
            strConcat = ".PXY";
        } else {
            j10 = aVarB.f51158b;
            if (j10 != 0) {
                strConcat = ".PXM";
            } else {
                j10 = aVarB.f51159c;
                if (j10 != 0) {
                    strConcat = ".PXW";
                } else {
                    j10 = aVarB.f51160d;
                    if (j10 != 0) {
                        strConcat = ".PXD";
                    } else {
                        strConcat = ".PX";
                        j10 = 0;
                    }
                }
            }
        }
        if (offer.getIntroOfferPrice() != null && !kotlin.jvm.internal.l.b(offer.getIntroOfferPrice(), 0.0f)) {
            strConcat = strConcat.concat("Y");
        }
        String strD = A.c.d(str, strConcat);
        if (j10 == 1) {
            String strD2 = A.c.d(strD, ".One");
            StoreLoc.INSTANCE.getClass();
            if (StoreLoc.Companion.a(storeLoc, strD2)) {
                strD = strD2;
            }
        }
        linkedHashMapB.size();
        String strD3 = d(storeLoc, strD, linkedHashMapB);
        if (strD3 != null) {
            return strD3;
        }
        if (storeLoc != null) {
            return storeLoc.getValueByKey("FUSE.UpsellBanner.Subscribe.Long");
        }
        return null;
    }

    public static String j(Context context, String str, Offer offer, HashMap map) {
        StoreLoc storeLocE = e();
        String introOfferPeriod = offer.getIntroOfferPeriod();
        if (introOfferPeriod != null && !introOfferPeriod.equals("0")) {
            return g(storeLocE, str, offer, map, introOfferPeriod);
        }
        String freeTrialPeriod = offer.getFreeTrialPeriod();
        if (freeTrialPeriod != null) {
            return g(storeLocE, str, offer, map, freeTrialPeriod);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r8 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(java.lang.String r6, boolean r7, p150gi.c r8) {
        /*
            boolean r0 = r8 instanceof com.apple.android.music.utils.F0
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.utils.F0 r0 = (com.apple.android.music.utils.F0) r0
            int r1 = r0.f51103d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51103d = r1
            goto L18
        L13:
            com.apple.android.music.utils.F0 r0 = new com.apple.android.music.utils.F0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f51102c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51103d
            r3 = 2
            r4 = 1
            com.apple.android.music.utils.I0 r5 = com.apple.android.music.utils.I0.f51136a
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.String r6 = r0.f51100a
            p020ai.r.b(r8)
            goto L79
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            boolean r7 = r0.f51101b
            java.lang.String r6 = r0.f51100a
            p020ai.r.b(r8)
            goto L59
        L3e:
            p020ai.r.b(r8)
            ja.c r8 = p202ja.C5107c.f60731a
            r0.f51100a = r6
            r0.f51101b = r7
            r0.f51103d = r4
            r8.getClass()
            ja.E0 r8 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60756s
            java.lang.Object r8 = r8.f(r2, r0)
            if (r8 != r1) goto L59
            goto L78
        L59:
            java.lang.String r8 = (java.lang.String) r8
            com.apple.android.music.utils.StoreLoc r8 = com.apple.android.music.utils.B0.p(r8)
            if (r8 == 0) goto L6e
            if (r7 != 0) goto L6e
            r5.getClass()
            java.lang.String r6 = r8.getValueByKey(r6)
            if (r6 != 0) goto L6d
            goto L88
        L6d:
            return r6
        L6e:
            r0.f51100a = r6
            r0.f51103d = r3
            java.io.Serializable r8 = r5.a(r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            com.apple.android.music.utils.StoreLoc r8 = (com.apple.android.music.utils.StoreLoc) r8
            if (r8 == 0) goto L88
            r5.getClass()
            java.lang.String r6 = r8.getValueByKey(r6)
            if (r6 != 0) goto L87
            goto L88
        L87:
            return r6
        L88:
            java.lang.String r6 = ""
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.I0.k(java.lang.String, boolean, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r7 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable l(kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.apple.android.music.utils.G0
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.utils.G0 r0 = (com.apple.android.music.utils.G0) r0
            int r1 = r0.f51128c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51128c = r1
            goto L18
        L13:
            com.apple.android.music.utils.G0 r0 = new com.apple.android.music.utils.G0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f51127b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51128c
            com.apple.android.music.utils.I0 r3 = com.apple.android.music.utils.I0.f51136a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            com.apple.android.music.utils.StoreLoc r0 = r0.f51126a
            p020ai.r.b(r7)
            goto L83
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            com.apple.android.music.utils.StoreLoc r2 = r0.f51126a
            p020ai.r.b(r7)
            goto L6d
        L3f:
            p020ai.r.b(r7)
            goto L5a
        L43:
            p020ai.r.b(r7)
            ja.c r7 = p202ja.C5107c.f60731a
            r0.f51128c = r6
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60756s
            java.lang.Object r7 = r7.f(r2, r0)
            if (r7 != r1) goto L5a
            goto L81
        L5a:
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.utils.StoreLoc r2 = com.apple.android.music.utils.B0.p(r7)
            if (r2 == 0) goto L77
            r0.f51126a = r2
            r0.f51128c = r5
            java.lang.Object r7 = r3.m(r0)
            if (r7 != r1) goto L6d
            goto L81
        L6d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L76
            goto L77
        L76:
            return r2
        L77:
            r0.f51126a = r2
            r0.f51128c = r4
            java.io.Serializable r7 = r3.a(r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            r0 = r2
        L83:
            com.apple.android.music.utils.StoreLoc r7 = (com.apple.android.music.utils.StoreLoc) r7
            if (r7 != 0) goto L88
            return r0
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.I0.l(kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public static void n(StoreLoc storeLoc) {
        String valueByKey = storeLoc.getValueByKey("FUSE.ForYou.NotSubscribed.FreeTrial.CTA");
        p202ja.a1.f60659a.getClass();
        p202ja.a1.j().h(p202ja.a1.f60673p, valueByKey);
        p202ja.a1.j().h(p202ja.a1.f60672o, storeLoc.getValueByKey("FUSE.ForYou.NotSubscribed.NonTrial.CTA"));
        p202ja.a1.j().h(p202ja.a1.f60674q, storeLoc.getValueByKey("FUSE.UpsellBanner.Subscribe.Long"));
        p202ja.a1.j().h(p202ja.a1.f60675r, storeLoc.getValueByKey("FUSE.UpsellBanner.Subscribe.NonTrial.Short"));
        String strV = B0.v(storeLoc);
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60756s, strV);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5107c.f().h(C5107c.f60725U, Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(p150gi.c cVar) {
        C0 c10;
        if (cVar instanceof C0) {
            c10 = (C0) cVar;
            int i10 = c10.f51067c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10.f51067c = i10 - Integer.MIN_VALUE;
            } else {
                c10 = new C0(this, cVar);
            }
        } else {
            c10 = new C0(this, cVar);
        }
        Object objA = c10.f51065a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c10.f51067c;
        try {
            if (i11 == 0) {
                p020ai.r.b(objA);
                D1.v.e();
                c10.f51067c = 1;
                objA = Lb.g.a(c10);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objA);
            }
            StoreLoc storeLocP = B0.p((String) objA);
            if (storeLocP == null) {
                return null;
            }
            f51136a.getClass();
            n(storeLocP);
            return storeLocP;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, p150gi.c cVar) {
        D0 d10;
        if (cVar instanceof D0) {
            d10 = (D0) cVar;
            int i10 = d10.f51074d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f51074d = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D0(this, cVar);
            }
        } else {
            d10 = new D0(this, cVar);
        }
        Object objL = d10.f51072b;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = d10.f51074d;
        if (i11 == 0) {
            p020ai.r.b(objL);
            d10.f51071a = str;
            d10.f51074d = 1;
            objL = l(d10);
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = d10.f51071a;
            p020ai.r.b(objL);
        }
        StoreLoc storeLoc = (StoreLoc) objL;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(p150gi.c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.utils.E0
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.utils.E0 r0 = (com.apple.android.music.utils.E0) r0
            int r1 = r0.f51080e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51080e = r1
            goto L18
        L13:
            com.apple.android.music.utils.E0 r0 = new com.apple.android.music.utils.E0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f51078c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51080e
            bi.y r3 = p042bi.y.f36259a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            p020ai.r.b(r9)
            goto L96
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.String r8 = r0.f51077b
            com.apple.android.music.utils.I0 r2 = r0.f51076a
            p020ai.r.b(r9)
            goto L74
        L40:
            com.apple.android.music.utils.I0 r8 = r0.f51076a
            p020ai.r.b(r9)
            goto L5f
        L46:
            p020ai.r.b(r9)
            ja.c r9 = p202ja.C5107c.f60731a
            r0.f51076a = r8
            r0.f51080e = r6
            r9.getClass()
            ja.E0 r9 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r2 = p202ja.C5107c.f60756s
            java.lang.Object r9 = r9.f(r2, r0)
            if (r9 != r1) goto L5f
            goto L95
        L5f:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L88
            r0.f51076a = r8
            r0.f51077b = r9
            r0.f51080e = r5
            java.lang.Object r2 = r8.m(r0)
            if (r2 != r1) goto L70
            goto L95
        L70:
            r7 = r2
            r2 = r8
            r8 = r9
            r9 = r7
        L74:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L87
            com.apple.android.music.utils.StoreLoc r8 = com.apple.android.music.utils.B0.p(r8)
            if (r8 == 0) goto La0
            java.util.Map<java.lang.String, java.lang.String> r8 = r8.loc
            if (r8 == 0) goto La0
            return r8
        L87:
            r8 = r2
        L88:
            r9 = 0
            r0.f51076a = r9
            r0.f51077b = r9
            r0.f51080e = r4
            java.io.Serializable r9 = r8.a(r0)
            if (r9 != r1) goto L96
        L95:
            return r1
        L96:
            com.apple.android.music.utils.StoreLoc r9 = (com.apple.android.music.utils.StoreLoc) r9
            if (r9 == 0) goto La0
            java.util.Map<java.lang.String, java.lang.String> r8 = r9.loc
            if (r8 != 0) goto L9f
            goto La0
        L9f:
            return r8
        La0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.I0.i(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(p150gi.c cVar) {
        H0 h3;
        if (cVar instanceof H0) {
            h3 = (H0) cVar;
            int i10 = h3.f51132c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h3.f51132c = i10 - Integer.MIN_VALUE;
            } else {
                h3 = new H0(this, cVar);
            }
        } else {
            h3 = new H0(this, cVar);
        }
        Object objE = h3.f51130a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = h3.f51132c;
        boolean z10 = true;
        if (i11 == 0) {
            p020ai.r.b(objE);
            C5107c c5107c = C5107c.f60731a;
            h3.f51132c = 1;
            c5107c.getClass();
            objE = C5107c.f().e(C5107c.f60725U, new Long(0L), h3);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objE);
        }
        long jLongValue = ((Number) objE).longValue();
        if (jLongValue != 0 && System.currentTimeMillis() - jLongValue <= 86400000) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}

package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.lifecycle.AbstractC9187u;
import bi.C10055G;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11317C;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p195J3.C2446B;
import p262M9.C3671p;
import p283N9.C3948a;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler$handleUri$1", m24904f = "DeepLinkHandler.kt", m24905l = {57, 69}, m24906m = "invokeSuspend")
public final class C13399g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public boolean f46862a;

    /* JADX INFO: renamed from: b */
    public int f46863b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Uri f46864c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ActivityC9033t f46865d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f46866e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bundle f46867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13399g(Uri uri, ActivityC9033t activityC9033t, boolean z10, Bundle bundle, Continuation<? super C13399g> continuation) {
        super(2, continuation);
        this.f46864c = uri;
        this.f46865d = activityC9033t;
        this.f46866e = z10;
        this.f46867f = bundle;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13399g(this.f46864c, this.f46865d, this.f46866e, this.f46867f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13399g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0255  */
    /* JADX WARN: Code duplicated, block: B:112:0x025b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0275  */
    /* JADX WARN: Code duplicated, block: B:123:0x0279  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a5 A[LOOP:0: B:124:0x029f->B:126:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:137:0x031e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0321 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0323  */
    /* JADX WARN: Code duplicated, block: B:141:0x0328  */
    /* JADX WARN: Code duplicated, block: B:142:0x0330  */
    /* JADX WARN: Code duplicated, block: B:144:0x0334  */
    /* JADX WARN: Code duplicated, block: B:145:0x0348  */
    /* JADX WARN: Code duplicated, block: B:147:0x035d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0360  */
    /* JADX WARN: Code duplicated, block: B:151:0x0363  */
    /* JADX WARN: Code duplicated, block: B:152:0x036b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0375  */
    /* JADX WARN: Code duplicated, block: B:155:0x0377  */
    /* JADX WARN: Code duplicated, block: B:158:0x0389  */
    /* JADX WARN: Code duplicated, block: B:159:0x038e  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:169:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:179:0x0408  */
    /* JADX WARN: Code duplicated, block: B:181:0x040c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0414  */
    /* JADX WARN: Code duplicated, block: B:185:0x0418  */
    /* JADX WARN: Code duplicated, block: B:189:0x0420  */
    /* JADX WARN: Code duplicated, block: B:196:0x043d  */
    /* JADX WARN: Code duplicated, block: B:199:0x045e  */
    /* JADX WARN: Code duplicated, block: B:203:0x046c  */
    /* JADX WARN: Code duplicated, block: B:205:0x0479  */
    /* JADX WARN: Code duplicated, block: B:209:0x0489  */
    /* JADX WARN: Code duplicated, block: B:210:0x0495  */
    /* JADX WARN: Code duplicated, block: B:212:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:214:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:224:0x0505  */
    /* JADX WARN: Code duplicated, block: B:237:0x053d  */
    /* JADX WARN: Code duplicated, block: B:240:0x054c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0551  */
    /* JADX WARN: Code duplicated, block: B:243:0x0556  */
    /* JADX WARN: Code duplicated, block: B:245:0x0559  */
    /* JADX WARN: Code duplicated, block: B:248:0x055f  */
    /* JADX WARN: Code duplicated, block: B:250:0x056d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0570  */
    /* JADX WARN: Code duplicated, block: B:253:0x0577  */
    /* JADX WARN: Code duplicated, block: B:255:0x0580  */
    /* JADX WARN: Code duplicated, block: B:258:0x058d  */
    /* JADX WARN: Code duplicated, block: B:260:0x0595  */
    /* JADX WARN: Code duplicated, block: B:263:0x059f  */
    /* JADX WARN: Code duplicated, block: B:266:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:271:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:274:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:279:0x05df  */
    /* JADX WARN: Code duplicated, block: B:282:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:283:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:291:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x047a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x05ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:? A[LOOP:3: B:264:0x05a3->B:300:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:145:0x0348, please report this as an issue */
    /* JADX WARN: Type inference failed for: r0v31, types: [kotlin.jvm.internal.k, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        Object objM16991b;
        Object objM16990a;
        boolean z11;
        Object next;
        String str;
        Uri uri;
        Pair pairM16986b;
        C13391I.a aVar;
        Class<?> cls;
        EnumC13417y enumC13417y;
        int i10;
        boolean z12;
        C3948a c3948a;
        int i11;
        String str2;
        Set<EnumC13395c> set;
        Iterator<T> it;
        Bundle bundle;
        Bundle bundle2;
        String string;
        boolean z13;
        String string2;
        C3948a c3948a2;
        EnumC13393a enumC13393a;
        int i12;
        String str3;
        String string3;
        HashMap<String, String> map;
        String queryParameter;
        int iM2857N;
        boolean zM2980y;
        C15504K0 c15504k0;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        String str4;
        LinkedHashMap linkedHashMap;
        int iM14317n;
        HashMap<String, String> map2;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        Uri uri2;
        String queryParameter7;
        Uri uri3;
        Set<String> queryParameterNames;
        Uri.Builder builderClearQuery;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = this.f46863b;
        ActivityC9033t activityC9033t = this.f46865d;
        if (i13 == 0) {
            C8541r.m11034b(obj);
            C13397e c13397e = C13397e.f46855a;
            c13397e.getClass();
            Uri uriBuild = this.f46864c;
            z10 = C19981l.m26521c(uriBuild.getScheme(), "apple-music") || C19981l.m26521c(uriBuild.getScheme(), "apple-musics");
            String scheme = uriBuild.getScheme();
            if (scheme != null) {
                int iHashCode = scheme.hashCode();
                if (iHashCode != -2074860351) {
                    if (iHashCode == 764353010 && scheme.equals("apple-music")) {
                        uriBuild = uriBuild.buildUpon().scheme("http").build();
                        C19981l.m26524f(uriBuild, "build(...)");
                    }
                } else if (scheme.equals("apple-musics")) {
                    uriBuild = uriBuild.buildUpon().scheme("https").build();
                    C19981l.m26524f(uriBuild, "build(...)");
                }
            }
            this.f46862a = z10;
            this.f46863b = 1;
            objM16991b = C13397e.m16991b(c13397e, uriBuild, activityC9033t, this);
            if (objM16991b != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i13 == 1) {
            boolean z14 = this.f46862a;
            C8541r.m11034b(obj);
            objM16991b = obj;
            z10 = z14;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = this.f46862a;
            C8541r.m11034b(obj);
            objM16990a = obj;
        }
        uri = (Uri) objM16990a;
        C13397e.f46855a.getClass();
        if (!activityC9033t.f63366a.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
            Objects.toString(uri);
            return Unit.f64582a;
        }
        C13391I.f46834a.getClass();
        if (C13391I.m16985a(uri) && (queryParameter7 = uri.getQueryParameter("p")) != null) {
            if (C1708A.m2860Q(queryParameter7)) {
                queryParameter7 = null;
            }
            if (queryParameter7 != null) {
                uri3 = Uri.parse("/".concat(C1708A.m2865V(queryParameter7, "/")));
                queryParameterNames = uri3.getQueryParameterNames();
                builderClearQuery = uri.buildUpon().path(uri3.getPath()).clearQuery();
                for (String str5 : queryParameterNames) {
                    builderClearQuery.appendQueryParameter(str5, uri3.getQueryParameter(str5));
                }
                for (String str6 : uri.getQueryParameterNames()) {
                    if (!queryParameterNames.contains(str6)) {
                        builderClearQuery.appendQueryParameter(str6, uri.getQueryParameter(str6));
                    }
                }
                Uri uriBuild2 = builderClearQuery.build();
                uri.toString();
                Objects.toString(uriBuild2);
                C19981l.m26524f(uriBuild2, "also(...)");
                uri = uriBuild2;
            }
        }
        C13391I.f46834a.getClass();
        pairM16986b = C13391I.m16986b(uri);
        if (pairM16986b != null) {
            C13402j c13402j = (C13402j) pairM16986b.component1();
            aVar = new C13391I.a(c13402j.f46875b, c13402j.f46876c, c13402j.f46877d, c13402j.f46878e, c13402j.f46879f, c13402j.f46880g, c13402j.f46882i, c13402j.f46883j);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            cls = aVar.f46845h;
            if (cls != null) {
                Objects.toString(cls);
                Intent intent = new Intent(activityC9033t, cls);
                intent.putExtra("url", uri.toString());
                activityC9033t.startActivity(intent);
            } else {
                C3671p.m5687d(activityC9033t, R.id.action_pop_to_music_content, null, 6);
                int[] iArr = C13397e.a.f46856a;
                enumC13417y = aVar.f46838a;
                i10 = iArr[enumC13417y.ordinal()];
                if (i10 != 1) {
                    z12 = true;
                } else if (i10 != 2) {
                    z12 = true;
                } else if (i10 != 3) {
                    Objects.toString(uri);
                    enumC13393a = aVar.f46844g;
                    Objects.toString(enumC13393a);
                    if (enumC13393a == null) {
                        i12 = -1;
                    } else {
                        i12 = C13397e.a.f46857b[enumC13393a.ordinal()];
                    }
                    str3 = "student";
                    switch (i12) {
                        case 1:
                            String strM16988d = C13391I.m16988d(uri);
                            string3 = strM16988d != null ? strM16988d : "";
                            map = new HashMap<>();
                            queryParameter = uri.getQueryParameter("adamId");
                            if (queryParameter != null) {
                                map.put("adamId", queryParameter);
                            }
                            map.put("deepLink", "true");
                            iM2857N = C1708A.m2857N(string3, '-', 0, 2);
                            if (iM2857N >= 0) {
                                string3 = C1708A.m2867X(string3, iM2857N, iM2857N + 1, String.valueOf('/')).toString();
                            }
                            zM2980y = C1732w.m2980y(string3, "/subscribe/family", true);
                            if (!zM2980y || C1732w.m2973E(string3, "/upsell", true)) {
                                str3 = "subscriptionoffers";
                            } else if (!C1732w.m2973E(string3, "/subscribe/student", true)) {
                                str3 = C1732w.m2973E(string3, "/carrier", true) ? "carrier" : "subscribe";
                            }
                            c15504k0 = new C15504K0(str3);
                            c15504k0.f52526f = zM2980y;
                            c15504k0.f52524d = map;
                            baseActivity = activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null;
                            if (baseActivity != null) {
                                baseActivity.mo15651q0(c15504k0);
                            }
                            break;
                        case 2:
                            baseActivity2 = activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null;
                            if (baseActivity2 != null) {
                                if (C1732w.m2980y(C13391I.m16988d(uri), "/student", true) || ((queryParameter3 = uri.getQueryParameter("ud_h")) != null && queryParameter3.length() != 0)) {
                                    str3 = "studentsubscriptionoffers";
                                }
                                str4 = str3;
                                uri.toString();
                                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                                C19981l.m26524f(queryParameterNames2, "getQueryParameterNames(...)");
                                Set<String> set2 = queryParameterNames2;
                                iM14317n = C10055G.m14317n(C10077p.m14397A(set2, 10));
                                if (iM14317n < 16) {
                                    iM14317n = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iM14317n);
                                for (Object obj2 : set2) {
                                    queryParameter2 = uri.getQueryParameter((String) obj2);
                                    if (queryParameter2 == null) {
                                        queryParameter2 = "";
                                    }
                                    linkedHashMap.put(obj2, queryParameter2);
                                }
                                map2 = new HashMap<>(linkedHashMap);
                                if (C15502J0.m19364h(activityC9033t, str4)) {
                                    C15504K0 c15504k1 = new C15504K0(str4);
                                    c15504k1.f52524d = map2;
                                    baseActivity2.mo15651q0(c15504k1);
                                } else {
                                    new C15502J0();
                                    Objects.toString(uri);
                                    Objects.toString(map2);
                                    if (uri.getQueryParameter("adamId") != null) {
                                        map2.put("adamId", uri.getQueryParameter("adamId"));
                                    }
                                    map2.put("deepLink", "true");
                                    Intent intentM19361e = C15502J0.m19361e(baseActivity2, str4, "upsell", null, "entry", map2);
                                    intentM19361e.putExtra("startEnterTransition", 0);
                                    intentM19361e.putExtra("startExitTransition", 0);
                                    intentM19361e.putExtra("finishEnterTransition", 0);
                                    intentM19361e.putExtra("finishExitTransition", 0);
                                    intentM19361e.putExtra("original_url", uri.toString());
                                    baseActivity2.m15653s0(intentM19361e, 1001);
                                }
                            }
                            break;
                        case 3:
                            queryParameter4 = uri.getQueryParameter("code");
                            if (queryParameter4 == null) {
                                queryParameter6 = uri.getQueryParameter("returnPath");
                                if (queryParameter6 != null || (uri2 = Uri.parse(queryParameter6)) == null) {
                                    queryParameter5 = null;
                                } else {
                                    queryParameter5 = uri2.getQueryParameter("code");
                                }
                            } else {
                                queryParameter5 = queryParameter4;
                            }
                            if (C15564i.m19439v(activityC9033t) || !C15564i.m19438u()) {
                                C4060K.m6159k(activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null, queryParameter5);
                            } else {
                                Bundle bundle3 = new Bundle();
                                if (queryParameter5 != null) {
                                    bundle3.putString("intent_fragment_redeem_code", queryParameter5);
                                }
                                C3671p.m5687d(activityC9033t, R.id.amplify_redeem_code_fragment, bundle3, 4);
                            }
                            break;
                        case 4:
                            Bundle bundle4 = new Bundle();
                            bundle4.putString("url", uri.toString());
                            C3671p.m5687d(activityC9033t, R.id.family_invite_fragment, bundle4, 4);
                            break;
                        case 5:
                            Bundle bundle5 = new Bundle();
                            bundle5.putString("url", uri.toString());
                            C3671p.m5687d(activityC9033t, R.id.sonos_page_upsell, bundle5, 4);
                            break;
                        case 6:
                        case 7:
                            Bundle bundle6 = new Bundle();
                            bundle6.putString("url", uri.toString());
                            C3671p.m5687d(activityC9033t, R.id.store_page_fragment_dialog, bundle6, 4);
                            break;
                        default:
                            C13397e.m16993d(uri, activityC9033t);
                            break;
                    }
                } else {
                    Objects.toString(enumC13417y);
                    uri.toString();
                }
                c3948a = aVar.f46843f;
                if (c3948a == null) {
                    i11 = aVar.f46839b;
                    str2 = aVar.f46841d;
                    if (i11 == R.id.destination_none || C19981l.m26521c(str2, "intent_key_play_content_url")) {
                        set = aVar.f46842e;
                        if ((set instanceof Collection) || !set.isEmpty()) {
                            it = set.iterator();
                            while (it.hasNext()) {
                                if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                }
                            }
                            bundle = new Bundle();
                            bundle2 = this.f46867f;
                            if (bundle2 != null) {
                                bundle.putAll(bundle2);
                            }
                            C13391I.f46834a.getClass();
                            C13391I.m16987c(uri, bundle);
                            if (str2 != null && (string2 = bundle.getString("content_uri")) != null) {
                                bundle.putString(str2, string2);
                            }
                            string = bundle.getString("intent_key_auto_play_station_id");
                            if (string != null) {
                                C13606L0.m17215J(activityC9033t, string);
                            }
                            if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                            C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                        } else {
                            bundle = new Bundle();
                            bundle2 = this.f46867f;
                            if (bundle2 != null) {
                                bundle.putAll(bundle2);
                            }
                            C13391I.f46834a.getClass();
                            C13391I.m16987c(uri, bundle);
                            if (str2 != null) {
                                bundle.putString(str2, string2);
                            }
                            string = bundle.getString("intent_key_auto_play_station_id");
                            if (string != null) {
                                C13606L0.m17215J(activityC9033t, string);
                            }
                            if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                            C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                        }
                    } else {
                        Objects.toString(uri);
                    }
                } else {
                    c3948a2 = c3948a.f13485b.invoke(uri).booleanValue() ? c3948a : null;
                    if (c3948a2 != null) {
                        c3948a2.f13484a.invoke(uri, activityC9033t);
                    } else {
                        i11 = aVar.f46839b;
                        str2 = aVar.f46841d;
                        if (i11 == R.id.destination_none) {
                            set = aVar.f46842e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            }
                        } else {
                            set = aVar.f46842e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            }
                        }
                    }
                }
            }
        } else if (z11) {
            uri.toString();
        } else {
            uri.toString();
            C13397e.m16993d(uri, activityC9033t);
        }
        return Unit.f64582a;
        Uri uri4 = (Uri) objM16991b;
        if (uri4 == null) {
            return Unit.f64582a;
        }
        C13397e c13397e2 = C13397e.f46855a;
        c13397e2.getClass();
        if (C15564i.m19439v(activityC9033t) && "redeem".equalsIgnoreCase(uri4.getQueryParameter("p"))) {
            C13397e.m16993d(uri4, activityC9033t);
            return Unit.f64582a;
        }
        if (C19981l.m26521c(uri4.getScheme(), "musicsdk")) {
            C13383A.f46805a.getClass();
            if (C13383A.f46806b != null) {
                uri4.toString();
            } else {
                Objects.toString(uri4);
                List<String> pathSegments = uri4.getPathSegments();
                C19981l.m26524f(pathSegments, "getPathSegments(...)");
                Iterator<T> it2 = pathSegments.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    str = (String) next;
                    C19981l.m26522d(str);
                } while (!C1708A.m2849F(str, "authenticate-v", false));
                String str7 = (String) next;
                String strM2874e0 = str7 != null ? C1708A.m2874e0(str7, "authenticate-v") : null;
                Integer numM2967q = strM2874e0 != null ? C1731v.m2967q(strM2874e0) : null;
                int iIntValue = numM2967q != null ? numM2967q.intValue() : 0;
                String queryParameter8 = uri4.getQueryParameter("appPackage");
                String queryParameter9 = uri4.getQueryParameter("devToken");
                String queryParameter10 = uri4.getQueryParameter("appName");
                C13383A.f46806b = new C13383A.a(iIntValue, queryParameter8, queryParameter9, queryParameter10, this.f46866e);
                uri4.toString();
                if (iIntValue < 3 || uri4.getQueryParameter("install") == null) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h()) {
                        C13383A.m16982f(queryParameter9, queryParameter10, queryParameter8, activityC9033t);
                    } else if (C15564i.m19439v(activityC9033t)) {
                        HashMap<String, String> map3 = new HashMap<>();
                        if (queryParameter9 != null) {
                            map3.put("developer_token", queryParameter9);
                        }
                        if (queryParameter8 != null) {
                            map3.put("sdk_app_package", queryParameter8);
                        }
                        if (queryParameter10 != null) {
                            map3.put("sdk_app_name", queryParameter10);
                        }
                        BaseActivity baseActivity3 = activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null;
                        if (baseActivity3 != null) {
                            C15504K0 c15504k2 = new C15504K0("sdk_upsell");
                            c15504k2.f52524d = map3;
                            baseActivity3.mo15651q0(c15504k2);
                        } else {
                            C13383A.m16978b(0, null);
                        }
                    } else {
                        C11317C c11317c = new C11317C();
                        Bundle bundleM2291d = C1361g.m2291d("url", "https://finance-app.itunes.apple.com/sdkSubscribe");
                        String queryParameter11 = uri4.getQueryParameter("contextualId");
                        if (queryParameter11 != null) {
                            if (queryParameter11.length() <= 0) {
                                queryParameter11 = null;
                            }
                            if (queryParameter11 != null) {
                                HashMap mapM3848b = C2446B.m3848b("adamId", queryParameter11);
                                Unit unit = Unit.f64582a;
                                bundleM2291d.putSerializable("request_params", mapM3848b);
                            }
                        }
                        bundleM2291d.putInt("fragment_requestcode", 3457);
                        bundleM2291d.putString("developer_token", queryParameter9);
                        bundleM2291d.putString("sdk_app_package", queryParameter8);
                        bundleM2291d.putString("sdk_app_name", queryParameter10);
                        c11317c.setArguments(bundleM2291d);
                        try {
                            C8990H c8990hM12337M = activityC9033t.m12337M();
                            c8990hM12337M.getClass();
                            c11317c.show(new C9008a(c8990hM12337M), C11317C.class.getSimpleName());
                        } catch (IllegalStateException unused) {
                            C13383A.m16978b(0, null);
                        }
                    }
                } else {
                    Uri uriBuild3 = new Uri.Builder().scheme("musicsdk").authority(queryParameter8).appendPath("authenticateresult").appendQueryParameter("aminstalled", "true").build();
                    C19981l.m26522d(uriBuild3);
                    C13383A.m16980d(activityC9033t, queryParameter8, uriBuild3);
                    C13383A.m16978b(0, null);
                }
            }
            return Unit.f64582a;
        }
        this.f46862a = z10;
        this.f46863b = 2;
        objM16990a = C13397e.m16990a(c13397e2, uri4, this);
        if (objM16990a != enumC18475a) {
            z11 = z10;
            uri = (Uri) objM16990a;
            C13397e.f46855a.getClass();
            if (!activityC9033t.f63366a.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
                Objects.toString(uri);
                return Unit.f64582a;
            }
            C13391I.f46834a.getClass();
            if (C13391I.m16985a(uri)) {
                if (C1708A.m2860Q(queryParameter7)) {
                    queryParameter7 = null;
                }
                if (queryParameter7 != null) {
                    uri3 = Uri.parse("/".concat(C1708A.m2865V(queryParameter7, "/")));
                    queryParameterNames = uri3.getQueryParameterNames();
                    builderClearQuery = uri.buildUpon().path(uri3.getPath()).clearQuery();
                    while (r7.hasNext()) {
                        builderClearQuery.appendQueryParameter(str5, uri3.getQueryParameter(str5));
                    }
                    while (r3.hasNext()) {
                        if (!queryParameterNames.contains(str6)) {
                            builderClearQuery.appendQueryParameter(str6, uri.getQueryParameter(str6));
                        }
                    }
                    Uri uriBuild4 = builderClearQuery.build();
                    uri.toString();
                    Objects.toString(uriBuild4);
                    C19981l.m26524f(uriBuild4, "also(...)");
                    uri = uriBuild4;
                }
            }
            C13391I.f46834a.getClass();
            pairM16986b = C13391I.m16986b(uri);
            if (pairM16986b != null) {
                C13402j c13402j2 = (C13402j) pairM16986b.component1();
                aVar = new C13391I.a(c13402j2.f46875b, c13402j2.f46876c, c13402j2.f46877d, c13402j2.f46878e, c13402j2.f46879f, c13402j2.f46880g, c13402j2.f46882i, c13402j2.f46883j);
            } else {
                aVar = null;
            }
            if (aVar == null) {
                cls = aVar.f46845h;
                if (cls != null) {
                    Objects.toString(cls);
                    Intent intent2 = new Intent(activityC9033t, cls);
                    intent2.putExtra("url", uri.toString());
                    activityC9033t.startActivity(intent2);
                } else {
                    C3671p.m5687d(activityC9033t, R.id.action_pop_to_music_content, null, 6);
                    int[] iArr2 = C13397e.a.f46856a;
                    enumC13417y = aVar.f46838a;
                    i10 = iArr2[enumC13417y.ordinal()];
                    if (i10 != 1) {
                        z12 = true;
                    } else if (i10 != 2) {
                        z12 = true;
                    } else if (i10 != 3) {
                        Objects.toString(uri);
                        enumC13393a = aVar.f46844g;
                        Objects.toString(enumC13393a);
                        if (enumC13393a == null) {
                            i12 = -1;
                        } else {
                            i12 = C13397e.a.f46857b[enumC13393a.ordinal()];
                        }
                        str3 = "student";
                        switch (i12) {
                            case 1:
                                String strM16988d2 = C13391I.m16988d(uri);
                                if (strM16988d2 != null) {
                                }
                                map = new HashMap<>();
                                queryParameter = uri.getQueryParameter("adamId");
                                if (queryParameter != null) {
                                    map.put("adamId", queryParameter);
                                }
                                map.put("deepLink", "true");
                                iM2857N = C1708A.m2857N(string3, '-', 0, 2);
                                if (iM2857N >= 0) {
                                    string3 = C1708A.m2867X(string3, iM2857N, iM2857N + 1, String.valueOf('/')).toString();
                                }
                                zM2980y = C1732w.m2980y(string3, "/subscribe/family", true);
                                if (zM2980y) {
                                    str3 = "subscriptionoffers";
                                } else {
                                    str3 = "subscriptionoffers";
                                }
                                c15504k0 = new C15504K0(str3);
                                c15504k0.f52526f = zM2980y;
                                c15504k0.f52524d = map;
                                if (activityC9033t instanceof BaseActivity) {
                                }
                                if (baseActivity != null) {
                                    baseActivity.mo15651q0(c15504k0);
                                }
                                break;
                            case 2:
                                baseActivity2 = activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null;
                                if (baseActivity2 != null) {
                                    if (C1732w.m2980y(C13391I.m16988d(uri), "/student", true)) {
                                        str3 = "studentsubscriptionoffers";
                                    } else {
                                        str3 = "studentsubscriptionoffers";
                                    }
                                    str4 = str3;
                                    uri.toString();
                                    Set<String> queryParameterNames3 = uri.getQueryParameterNames();
                                    C19981l.m26524f(queryParameterNames3, "getQueryParameterNames(...)");
                                    Set<String> set3 = queryParameterNames3;
                                    iM14317n = C10055G.m14317n(C10077p.m14397A(set3, 10));
                                    if (iM14317n < 16) {
                                        iM14317n = 16;
                                    }
                                    linkedHashMap = new LinkedHashMap(iM14317n);
                                    while (r0.hasNext()) {
                                        queryParameter2 = uri.getQueryParameter((String) obj2);
                                        if (queryParameter2 == null) {
                                            queryParameter2 = "";
                                        }
                                        linkedHashMap.put(obj2, queryParameter2);
                                    }
                                    map2 = new HashMap<>(linkedHashMap);
                                    if (C15502J0.m19364h(activityC9033t, str4)) {
                                        C15504K0 c15504k3 = new C15504K0(str4);
                                        c15504k3.f52524d = map2;
                                        baseActivity2.mo15651q0(c15504k3);
                                    } else {
                                        new C15502J0();
                                        Objects.toString(uri);
                                        Objects.toString(map2);
                                        if (uri.getQueryParameter("adamId") != null) {
                                            map2.put("adamId", uri.getQueryParameter("adamId"));
                                        }
                                        map2.put("deepLink", "true");
                                        Intent intentM19361e2 = C15502J0.m19361e(baseActivity2, str4, "upsell", null, "entry", map2);
                                        intentM19361e2.putExtra("startEnterTransition", 0);
                                        intentM19361e2.putExtra("startExitTransition", 0);
                                        intentM19361e2.putExtra("finishEnterTransition", 0);
                                        intentM19361e2.putExtra("finishExitTransition", 0);
                                        intentM19361e2.putExtra("original_url", uri.toString());
                                        baseActivity2.m15653s0(intentM19361e2, 1001);
                                    }
                                }
                                break;
                            case 3:
                                queryParameter4 = uri.getQueryParameter("code");
                                if (queryParameter4 == null) {
                                    queryParameter6 = uri.getQueryParameter("returnPath");
                                    if (queryParameter6 != null) {
                                        queryParameter5 = null;
                                    } else {
                                        queryParameter5 = null;
                                    }
                                } else {
                                    queryParameter5 = queryParameter4;
                                }
                                if (C15564i.m19439v(activityC9033t)) {
                                    C4060K.m6159k(activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null, queryParameter5);
                                } else {
                                    C4060K.m6159k(activityC9033t instanceof BaseActivity ? (BaseActivity) activityC9033t : null, queryParameter5);
                                }
                                break;
                            case 4:
                                Bundle bundle7 = new Bundle();
                                bundle7.putString("url", uri.toString());
                                C3671p.m5687d(activityC9033t, R.id.family_invite_fragment, bundle7, 4);
                                break;
                            case 5:
                                Bundle bundle8 = new Bundle();
                                bundle8.putString("url", uri.toString());
                                C3671p.m5687d(activityC9033t, R.id.sonos_page_upsell, bundle8, 4);
                                break;
                            case 6:
                            case 7:
                                Bundle bundle9 = new Bundle();
                                bundle9.putString("url", uri.toString());
                                C3671p.m5687d(activityC9033t, R.id.store_page_fragment_dialog, bundle9, 4);
                                break;
                            default:
                                C13397e.m16993d(uri, activityC9033t);
                                break;
                        }
                    } else {
                        Objects.toString(enumC13417y);
                        uri.toString();
                    }
                    c3948a = aVar.f46843f;
                    if (c3948a == null) {
                        i11 = aVar.f46839b;
                        str2 = aVar.f46841d;
                        if (i11 == R.id.destination_none) {
                            set = aVar.f46842e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            }
                        } else {
                            set = aVar.f46842e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f46867f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                C13391I.f46834a.getClass();
                                C13391I.m16987c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    C13606L0.m17215J(activityC9033t, string);
                                }
                                if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                            }
                        }
                    } else {
                        if (c3948a.f13485b.invoke(uri).booleanValue()) {
                        }
                        if (c3948a2 != null) {
                            c3948a2.f13484a.invoke(uri, activityC9033t);
                        } else {
                            i11 = aVar.f46839b;
                            str2 = aVar.f46841d;
                            if (i11 == R.id.destination_none) {
                                set = aVar.f46842e;
                                if (set instanceof Collection) {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f46867f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    C13391I.f46834a.getClass();
                                    C13391I.m16987c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        C13606L0.m17215J(activityC9033t, string);
                                    }
                                    if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                                } else {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f46867f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    C13391I.f46834a.getClass();
                                    C13391I.m16987c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        C13606L0.m17215J(activityC9033t, string);
                                    }
                                    if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                                }
                            } else {
                                set = aVar.f46842e;
                                if (set instanceof Collection) {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f46867f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    C13391I.f46834a.getClass();
                                    C13391I.m16987c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        C13606L0.m17215J(activityC9033t, string);
                                    }
                                    if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                                } else {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC13395c) it.next()).m16989a(uri, activityC9033t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f46867f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    C13391I.f46834a.getClass();
                                    C13391I.m16987c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        C13606L0.m17215J(activityC9033t, string);
                                    }
                                    if (enumC13417y == EnumC13417y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    C3671p.f12515f.mo6950e(new C13394b(aVar.f46839b, bundle, aVar.f46840c, null, z13, 8));
                                }
                            }
                        }
                    }
                }
            } else if (z11) {
                uri.toString();
            } else {
                uri.toString();
                C13397e.m16993d(uri, activityC9033t);
            }
            return Unit.f64582a;
        }
        return enumC18475a;
    }
}

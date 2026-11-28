package com.apple.android.music.navigation.deeplink;

import Nj.K;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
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

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler$handleUri$1", f = "DeepLinkHandler.kt", l = {57, 69}, m = "invokeSuspend")
public final class C3838g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f45614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f45616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f45617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f45618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f45619f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3838g(Uri uri, ActivityC2871t activityC2871t, boolean z10, Bundle bundle, Continuation<? super C3838g> continuation) {
        super(2, continuation);
        this.f45616c = uri;
        this.f45617d = activityC2871t;
        this.f45618e = z10;
        this.f45619f = bundle;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3838g(this.f45616c, this.f45617d, this.f45618e, this.f45619f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3838g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        Object objB;
        Object objA;
        boolean z11;
        Object next;
        String str;
        Uri uri;
        Pair pairB;
        I.a aVar;
        Class<?> cls;
        y yVar;
        int i10;
        boolean z12;
        N9.a aVar2;
        int i11;
        String str2;
        Set<EnumC3834c> set;
        Iterator<T> it;
        Bundle bundle;
        Bundle bundle2;
        String string;
        boolean z13;
        String string2;
        N9.a aVar3;
        EnumC3832a enumC3832a;
        int i12;
        String str3;
        String string3;
        HashMap<String, String> map;
        String queryParameter;
        int iN;
        boolean zY;
        K0 k10;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        String str4;
        LinkedHashMap linkedHashMap;
        int iN2;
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
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = this.f45615b;
        ActivityC2871t activityC2871t = this.f45617d;
        if (i13 == 0) {
            p020ai.r.b(obj);
            C3836e c3836e = C3836e.f45607a;
            c3836e.getClass();
            Uri uriBuild = this.f45616c;
            z10 = kotlin.jvm.internal.l.c(uriBuild.getScheme(), "apple-music") || kotlin.jvm.internal.l.c(uriBuild.getScheme(), "apple-musics");
            String scheme = uriBuild.getScheme();
            if (scheme != null) {
                int iHashCode = scheme.hashCode();
                if (iHashCode != -2074860351) {
                    if (iHashCode == 764353010 && scheme.equals("apple-music")) {
                        uriBuild = uriBuild.buildUpon().scheme("http").build();
                        kotlin.jvm.internal.l.f(uriBuild, "build(...)");
                    }
                } else if (scheme.equals("apple-musics")) {
                    uriBuild = uriBuild.buildUpon().scheme("https").build();
                    kotlin.jvm.internal.l.f(uriBuild, "build(...)");
                }
            }
            this.f45614a = z10;
            this.f45615b = 1;
            objB = C3836e.b(c3836e, uriBuild, activityC2871t, this);
            if (objB != aVar4) {
            }
            return aVar4;
        }
        if (i13 == 1) {
            boolean z14 = this.f45614a;
            p020ai.r.b(obj);
            objB = obj;
            z10 = z14;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = this.f45614a;
            p020ai.r.b(obj);
            objA = obj;
        }
        uri = (Uri) objA;
        C3836e.f45607a.getClass();
        if (!activityC2871t.f61764a.f31431d.a(AbstractC2922u.b.STARTED)) {
            Objects.toString(uri);
            return Unit.f62964a;
        }
        I.f45586a.getClass();
        if (I.a(uri) && (queryParameter7 = uri.getQueryParameter("p")) != null) {
            if (Gj.A.Q(queryParameter7)) {
                queryParameter7 = null;
            }
            if (queryParameter7 != null) {
                uri3 = Uri.parse("/".concat(Gj.A.V(queryParameter7, "/")));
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
                kotlin.jvm.internal.l.f(uriBuild2, "also(...)");
                uri = uriBuild2;
            }
        }
        I.f45586a.getClass();
        pairB = I.b(uri);
        if (pairB != null) {
            j jVar = (j) pairB.component1();
            aVar = new I.a(jVar.f45627b, jVar.f45628c, jVar.f45629d, jVar.f45630e, jVar.f45631f, jVar.f45632g, jVar.f45634i, jVar.f45635j);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            cls = aVar.f45597h;
            if (cls != null) {
                Objects.toString(cls);
                Intent intent = new Intent(activityC2871t, cls);
                intent.putExtra("url", uri.toString());
                activityC2871t.startActivity(intent);
            } else {
                M9.p.d(activityC2871t, R.id.action_pop_to_music_content, null, 6);
                int[] iArr = C3836e.a.f45608a;
                yVar = aVar.f45590a;
                i10 = iArr[yVar.ordinal()];
                if (i10 != 1) {
                    z12 = true;
                } else if (i10 != 2) {
                    z12 = true;
                } else if (i10 != 3) {
                    Objects.toString(uri);
                    enumC3832a = aVar.f45596g;
                    Objects.toString(enumC3832a);
                    if (enumC3832a == null) {
                        i12 = -1;
                    } else {
                        i12 = C3836e.a.f45609b[enumC3832a.ordinal()];
                    }
                    str3 = "student";
                    switch (i12) {
                        case 1:
                            String strD = I.d(uri);
                            string3 = strD != null ? strD : "";
                            map = new HashMap<>();
                            queryParameter = uri.getQueryParameter("adamId");
                            if (queryParameter != null) {
                                map.put("adamId", queryParameter);
                            }
                            map.put("deepLink", "true");
                            iN = Gj.A.N(string3, '-', 0, 2);
                            if (iN >= 0) {
                                string3 = Gj.A.X(string3, iN, iN + 1, String.valueOf('/')).toString();
                            }
                            zY = Gj.w.y(string3, "/subscribe/family", true);
                            if (!zY || Gj.w.E(string3, "/upsell", true)) {
                                str3 = "subscriptionoffers";
                            } else if (!Gj.w.E(string3, "/subscribe/student", true)) {
                                str3 = Gj.w.E(string3, "/carrier", true) ? "carrier" : "subscribe";
                            }
                            k10 = new K0(str3);
                            k10.f51146f = zY;
                            k10.f51144d = map;
                            baseActivity = activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null;
                            if (baseActivity != null) {
                                baseActivity.q0(k10);
                            }
                            break;
                        case 2:
                            baseActivity2 = activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null;
                            if (baseActivity2 != null) {
                                if (Gj.w.y(I.d(uri), "/student", true) || ((queryParameter3 = uri.getQueryParameter("ud_h")) != null && queryParameter3.length() != 0)) {
                                    str3 = "studentsubscriptionoffers";
                                }
                                str4 = str3;
                                uri.toString();
                                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                                kotlin.jvm.internal.l.f(queryParameterNames2, "getQueryParameterNames(...)");
                                Set<String> set2 = queryParameterNames2;
                                iN2 = p042bi.G.n(p042bi.p.A(set2, 10));
                                if (iN2 < 16) {
                                    iN2 = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iN2);
                                for (Object obj2 : set2) {
                                    queryParameter2 = uri.getQueryParameter((String) obj2);
                                    if (queryParameter2 == null) {
                                        queryParameter2 = "";
                                    }
                                    linkedHashMap.put(obj2, queryParameter2);
                                }
                                map2 = new HashMap<>(linkedHashMap);
                                if (J0.h(activityC2871t, str4)) {
                                    K0 k11 = new K0(str4);
                                    k11.f51144d = map2;
                                    baseActivity2.q0(k11);
                                } else {
                                    new J0();
                                    Objects.toString(uri);
                                    Objects.toString(map2);
                                    if (uri.getQueryParameter("adamId") != null) {
                                        map2.put("adamId", uri.getQueryParameter("adamId"));
                                    }
                                    map2.put("deepLink", "true");
                                    Intent intentE = J0.e(baseActivity2, str4, "upsell", null, "entry", map2);
                                    intentE.putExtra("startEnterTransition", 0);
                                    intentE.putExtra("startExitTransition", 0);
                                    intentE.putExtra("finishEnterTransition", 0);
                                    intentE.putExtra("finishExitTransition", 0);
                                    intentE.putExtra("original_url", uri.toString());
                                    baseActivity2.s0(intentE, 1001);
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
                            if (C4153i.v(activityC2871t) || !C4153i.u()) {
                                K.k(activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null, queryParameter5);
                            } else {
                                Bundle bundle3 = new Bundle();
                                if (queryParameter5 != null) {
                                    bundle3.putString("intent_fragment_redeem_code", queryParameter5);
                                }
                                M9.p.d(activityC2871t, R.id.amplify_redeem_code_fragment, bundle3, 4);
                            }
                            break;
                        case 4:
                            Bundle bundle4 = new Bundle();
                            bundle4.putString("url", uri.toString());
                            M9.p.d(activityC2871t, R.id.family_invite_fragment, bundle4, 4);
                            break;
                        case 5:
                            Bundle bundle5 = new Bundle();
                            bundle5.putString("url", uri.toString());
                            M9.p.d(activityC2871t, R.id.sonos_page_upsell, bundle5, 4);
                            break;
                        case 6:
                        case 7:
                            Bundle bundle6 = new Bundle();
                            bundle6.putString("url", uri.toString());
                            M9.p.d(activityC2871t, R.id.store_page_fragment_dialog, bundle6, 4);
                            break;
                        default:
                            C3836e.d(uri, activityC2871t);
                            break;
                    }
                } else {
                    Objects.toString(yVar);
                    uri.toString();
                }
                aVar2 = aVar.f45595f;
                if (aVar2 == null) {
                    i11 = aVar.f45591b;
                    str2 = aVar.f45593d;
                    if (i11 == R.id.destination_none || kotlin.jvm.internal.l.c(str2, "intent_key_play_content_url")) {
                        set = aVar.f45594e;
                        if ((set instanceof Collection) || !set.isEmpty()) {
                            it = set.iterator();
                            while (it.hasNext()) {
                                if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                }
                            }
                            bundle = new Bundle();
                            bundle2 = this.f45619f;
                            if (bundle2 != null) {
                                bundle.putAll(bundle2);
                            }
                            I.f45586a.getClass();
                            I.c(uri, bundle);
                            if (str2 != null && (string2 = bundle.getString("content_uri")) != null) {
                                bundle.putString(str2, string2);
                            }
                            string = bundle.getString("intent_key_auto_play_station_id");
                            if (string != null) {
                                L0.J(activityC2871t, string);
                            }
                            if (yVar == y.APP_ACTIVITY_LEVEL) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                            M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                        } else {
                            bundle = new Bundle();
                            bundle2 = this.f45619f;
                            if (bundle2 != null) {
                                bundle.putAll(bundle2);
                            }
                            I.f45586a.getClass();
                            I.c(uri, bundle);
                            if (str2 != null) {
                                bundle.putString(str2, string2);
                            }
                            string = bundle.getString("intent_key_auto_play_station_id");
                            if (string != null) {
                                L0.J(activityC2871t, string);
                            }
                            if (yVar == y.APP_ACTIVITY_LEVEL) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                            M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                        }
                    } else {
                        Objects.toString(uri);
                    }
                } else {
                    aVar3 = aVar2.f13315b.invoke(uri).booleanValue() ? aVar2 : null;
                    if (aVar3 != null) {
                        aVar3.f13314a.invoke(uri, activityC2871t);
                    } else {
                        i11 = aVar.f45591b;
                        str2 = aVar.f45593d;
                        if (i11 == R.id.destination_none) {
                            set = aVar.f45594e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            }
                        } else {
                            set = aVar.f45594e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            }
                        }
                    }
                }
            }
        } else if (z11) {
            uri.toString();
        } else {
            uri.toString();
            C3836e.d(uri, activityC2871t);
        }
        return Unit.f62964a;
        Uri uri4 = (Uri) objB;
        if (uri4 == null) {
            return Unit.f62964a;
        }
        C3836e c3836e2 = C3836e.f45607a;
        c3836e2.getClass();
        if (C4153i.v(activityC2871t) && "redeem".equalsIgnoreCase(uri4.getQueryParameter("p"))) {
            C3836e.d(uri4, activityC2871t);
            return Unit.f62964a;
        }
        if (kotlin.jvm.internal.l.c(uri4.getScheme(), "musicsdk")) {
            A.f45557a.getClass();
            if (A.f45558b != null) {
                uri4.toString();
            } else {
                Objects.toString(uri4);
                List<String> pathSegments = uri4.getPathSegments();
                kotlin.jvm.internal.l.f(pathSegments, "getPathSegments(...)");
                Iterator<T> it2 = pathSegments.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    str = (String) next;
                    kotlin.jvm.internal.l.d(str);
                } while (!Gj.A.F(str, "authenticate-v", false));
                String str7 = (String) next;
                String strE0 = str7 != null ? Gj.A.e0(str7, "authenticate-v") : null;
                Integer numQ = strE0 != null ? Gj.v.q(strE0) : null;
                int iIntValue = numQ != null ? numQ.intValue() : 0;
                String queryParameter8 = uri4.getQueryParameter("appPackage");
                String queryParameter9 = uri4.getQueryParameter("devToken");
                String queryParameter10 = uri4.getQueryParameter("appName");
                A.f45558b = new A.a(iIntValue, queryParameter8, queryParameter9, queryParameter10, this.f45618e);
                uri4.toString();
                if (iIntValue < 3 || uri4.getQueryParameter("install") == null) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.h()) {
                        A.f(queryParameter9, queryParameter10, queryParameter8, activityC2871t);
                    } else if (C4153i.v(activityC2871t)) {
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
                        BaseActivity baseActivity3 = activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null;
                        if (baseActivity3 != null) {
                            K0 k12 = new K0("sdk_upsell");
                            k12.f51144d = map3;
                            baseActivity3.q0(k12);
                        } else {
                            A.b(0, null);
                        }
                    } else {
                        com.apple.android.music.commerce.fragments.C c10 = new com.apple.android.music.commerce.fragments.C();
                        Bundle bundleD = F9.g.d("url", "https://finance-app.itunes.apple.com/sdkSubscribe");
                        String queryParameter11 = uri4.getQueryParameter("contextualId");
                        if (queryParameter11 != null) {
                            if (queryParameter11.length() <= 0) {
                                queryParameter11 = null;
                            }
                            if (queryParameter11 != null) {
                                HashMap mapB = J3.B.b("adamId", queryParameter11);
                                Unit unit = Unit.f62964a;
                                bundleD.putSerializable("request_params", mapB);
                            }
                        }
                        bundleD.putInt("fragment_requestcode", 3457);
                        bundleD.putString("developer_token", queryParameter9);
                        bundleD.putString("sdk_app_package", queryParameter8);
                        bundleD.putString("sdk_app_name", queryParameter10);
                        c10.setArguments(bundleD);
                        try {
                            androidx.fragment.app.H hM = activityC2871t.M();
                            hM.getClass();
                            c10.show(new C2853a(hM), com.apple.android.music.commerce.fragments.C.class.getSimpleName());
                        } catch (IllegalStateException unused) {
                            A.b(0, null);
                        }
                    }
                } else {
                    Uri uriBuild3 = new Uri.Builder().scheme("musicsdk").authority(queryParameter8).appendPath("authenticateresult").appendQueryParameter("aminstalled", "true").build();
                    kotlin.jvm.internal.l.d(uriBuild3);
                    A.d(activityC2871t, queryParameter8, uriBuild3);
                    A.b(0, null);
                }
            }
            return Unit.f62964a;
        }
        this.f45614a = z10;
        this.f45615b = 2;
        objA = C3836e.a(c3836e2, uri4, this);
        if (objA != aVar4) {
            z11 = z10;
            uri = (Uri) objA;
            C3836e.f45607a.getClass();
            if (!activityC2871t.f61764a.f31431d.a(AbstractC2922u.b.STARTED)) {
                Objects.toString(uri);
                return Unit.f62964a;
            }
            I.f45586a.getClass();
            if (I.a(uri)) {
                if (Gj.A.Q(queryParameter7)) {
                    queryParameter7 = null;
                }
                if (queryParameter7 != null) {
                    uri3 = Uri.parse("/".concat(Gj.A.V(queryParameter7, "/")));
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
                    kotlin.jvm.internal.l.f(uriBuild4, "also(...)");
                    uri = uriBuild4;
                }
            }
            I.f45586a.getClass();
            pairB = I.b(uri);
            if (pairB != null) {
                j jVar2 = (j) pairB.component1();
                aVar = new I.a(jVar2.f45627b, jVar2.f45628c, jVar2.f45629d, jVar2.f45630e, jVar2.f45631f, jVar2.f45632g, jVar2.f45634i, jVar2.f45635j);
            } else {
                aVar = null;
            }
            if (aVar == null) {
                cls = aVar.f45597h;
                if (cls != null) {
                    Objects.toString(cls);
                    Intent intent2 = new Intent(activityC2871t, cls);
                    intent2.putExtra("url", uri.toString());
                    activityC2871t.startActivity(intent2);
                } else {
                    M9.p.d(activityC2871t, R.id.action_pop_to_music_content, null, 6);
                    int[] iArr2 = C3836e.a.f45608a;
                    yVar = aVar.f45590a;
                    i10 = iArr2[yVar.ordinal()];
                    if (i10 != 1) {
                        z12 = true;
                    } else if (i10 != 2) {
                        z12 = true;
                    } else if (i10 != 3) {
                        Objects.toString(uri);
                        enumC3832a = aVar.f45596g;
                        Objects.toString(enumC3832a);
                        if (enumC3832a == null) {
                            i12 = -1;
                        } else {
                            i12 = C3836e.a.f45609b[enumC3832a.ordinal()];
                        }
                        str3 = "student";
                        switch (i12) {
                            case 1:
                                String strD2 = I.d(uri);
                                if (strD2 != null) {
                                }
                                map = new HashMap<>();
                                queryParameter = uri.getQueryParameter("adamId");
                                if (queryParameter != null) {
                                    map.put("adamId", queryParameter);
                                }
                                map.put("deepLink", "true");
                                iN = Gj.A.N(string3, '-', 0, 2);
                                if (iN >= 0) {
                                    string3 = Gj.A.X(string3, iN, iN + 1, String.valueOf('/')).toString();
                                }
                                zY = Gj.w.y(string3, "/subscribe/family", true);
                                if (zY) {
                                    str3 = "subscriptionoffers";
                                } else {
                                    str3 = "subscriptionoffers";
                                }
                                k10 = new K0(str3);
                                k10.f51146f = zY;
                                k10.f51144d = map;
                                if (activityC2871t instanceof BaseActivity) {
                                }
                                if (baseActivity != null) {
                                    baseActivity.q0(k10);
                                }
                                break;
                            case 2:
                                baseActivity2 = activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null;
                                if (baseActivity2 != null) {
                                    if (Gj.w.y(I.d(uri), "/student", true)) {
                                        str3 = "studentsubscriptionoffers";
                                    } else {
                                        str3 = "studentsubscriptionoffers";
                                    }
                                    str4 = str3;
                                    uri.toString();
                                    Set<String> queryParameterNames3 = uri.getQueryParameterNames();
                                    kotlin.jvm.internal.l.f(queryParameterNames3, "getQueryParameterNames(...)");
                                    Set<String> set3 = queryParameterNames3;
                                    iN2 = p042bi.G.n(p042bi.p.A(set3, 10));
                                    if (iN2 < 16) {
                                        iN2 = 16;
                                    }
                                    linkedHashMap = new LinkedHashMap(iN2);
                                    while (r0.hasNext()) {
                                        queryParameter2 = uri.getQueryParameter((String) obj2);
                                        if (queryParameter2 == null) {
                                            queryParameter2 = "";
                                        }
                                        linkedHashMap.put(obj2, queryParameter2);
                                    }
                                    map2 = new HashMap<>(linkedHashMap);
                                    if (J0.h(activityC2871t, str4)) {
                                        K0 k13 = new K0(str4);
                                        k13.f51144d = map2;
                                        baseActivity2.q0(k13);
                                    } else {
                                        new J0();
                                        Objects.toString(uri);
                                        Objects.toString(map2);
                                        if (uri.getQueryParameter("adamId") != null) {
                                            map2.put("adamId", uri.getQueryParameter("adamId"));
                                        }
                                        map2.put("deepLink", "true");
                                        Intent intentE2 = J0.e(baseActivity2, str4, "upsell", null, "entry", map2);
                                        intentE2.putExtra("startEnterTransition", 0);
                                        intentE2.putExtra("startExitTransition", 0);
                                        intentE2.putExtra("finishEnterTransition", 0);
                                        intentE2.putExtra("finishExitTransition", 0);
                                        intentE2.putExtra("original_url", uri.toString());
                                        baseActivity2.s0(intentE2, 1001);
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
                                if (C4153i.v(activityC2871t)) {
                                    K.k(activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null, queryParameter5);
                                } else {
                                    K.k(activityC2871t instanceof BaseActivity ? (BaseActivity) activityC2871t : null, queryParameter5);
                                }
                                break;
                            case 4:
                                Bundle bundle7 = new Bundle();
                                bundle7.putString("url", uri.toString());
                                M9.p.d(activityC2871t, R.id.family_invite_fragment, bundle7, 4);
                                break;
                            case 5:
                                Bundle bundle8 = new Bundle();
                                bundle8.putString("url", uri.toString());
                                M9.p.d(activityC2871t, R.id.sonos_page_upsell, bundle8, 4);
                                break;
                            case 6:
                            case 7:
                                Bundle bundle9 = new Bundle();
                                bundle9.putString("url", uri.toString());
                                M9.p.d(activityC2871t, R.id.store_page_fragment_dialog, bundle9, 4);
                                break;
                            default:
                                C3836e.d(uri, activityC2871t);
                                break;
                        }
                    } else {
                        Objects.toString(yVar);
                        uri.toString();
                    }
                    aVar2 = aVar.f45595f;
                    if (aVar2 == null) {
                        i11 = aVar.f45591b;
                        str2 = aVar.f45593d;
                        if (i11 == R.id.destination_none) {
                            set = aVar.f45594e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            }
                        } else {
                            set = aVar.f45594e;
                            if (set instanceof Collection) {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            } else {
                                it = set.iterator();
                                while (it.hasNext()) {
                                    if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                    }
                                }
                                bundle = new Bundle();
                                bundle2 = this.f45619f;
                                if (bundle2 != null) {
                                    bundle.putAll(bundle2);
                                }
                                I.f45586a.getClass();
                                I.c(uri, bundle);
                                if (str2 != null) {
                                    bundle.putString(str2, string2);
                                }
                                string = bundle.getString("intent_key_auto_play_station_id");
                                if (string != null) {
                                    L0.J(activityC2871t, string);
                                }
                                if (yVar == y.APP_ACTIVITY_LEVEL) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                                M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                            }
                        }
                    } else {
                        if (aVar2.f13315b.invoke(uri).booleanValue()) {
                        }
                        if (aVar3 != null) {
                            aVar3.f13314a.invoke(uri, activityC2871t);
                        } else {
                            i11 = aVar.f45591b;
                            str2 = aVar.f45593d;
                            if (i11 == R.id.destination_none) {
                                set = aVar.f45594e;
                                if (set instanceof Collection) {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f45619f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    I.f45586a.getClass();
                                    I.c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        L0.J(activityC2871t, string);
                                    }
                                    if (yVar == y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                                } else {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f45619f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    I.f45586a.getClass();
                                    I.c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        L0.J(activityC2871t, string);
                                    }
                                    if (yVar == y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                                }
                            } else {
                                set = aVar.f45594e;
                                if (set instanceof Collection) {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f45619f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    I.f45586a.getClass();
                                    I.c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        L0.J(activityC2871t, string);
                                    }
                                    if (yVar == y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                                } else {
                                    it = set.iterator();
                                    while (it.hasNext()) {
                                        if (!((EnumC3834c) it.next()).a(uri, activityC2871t)) {
                                        }
                                    }
                                    bundle = new Bundle();
                                    bundle2 = this.f45619f;
                                    if (bundle2 != null) {
                                        bundle.putAll(bundle2);
                                    }
                                    I.f45586a.getClass();
                                    I.c(uri, bundle);
                                    if (str2 != null) {
                                        bundle.putString(str2, string2);
                                    }
                                    string = bundle.getString("intent_key_auto_play_station_id");
                                    if (string != null) {
                                        L0.J(activityC2871t, string);
                                    }
                                    if (yVar == y.APP_ACTIVITY_LEVEL) {
                                        z13 = z12;
                                    } else {
                                        z13 = false;
                                    }
                                    M9.p.f12363f.e(new C3833b(aVar.f45591b, bundle, aVar.f45592c, null, z13, 8));
                                }
                            }
                        }
                    }
                }
            } else if (z11) {
                uri.toString();
            } else {
                uri.toString();
                C3836e.d(uri, activityC2871t);
            }
            return Unit.f62964a;
        }
        return aVar4;
    }
}

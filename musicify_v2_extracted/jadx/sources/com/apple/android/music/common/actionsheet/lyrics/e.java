package com.apple.android.music.common.actionsheet.lyrics;

import D1.v;
import J3.B;
import Nj.G;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.S;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.reporting.PlayActivityEventsReporter;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.f1;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.SortedSet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$SharePlatformViewController$performLyricsShare$1", f = "ShareLyricsActionSheetFragment.kt", l = {1243}, m = "invokeSuspend")
public final class e extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.ttml.j f41069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SongInfo.SongInfoNative f41071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShareLyricsActionSheetFragment.e f41072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SortedSet<Integer> f41073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f41074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ShareLyricsActionSheetFragment f41075h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ SongInfo.SongInfoPtr f41076j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SongInfo.SongInfoNative songInfoNative, ShareLyricsActionSheetFragment.e eVar, SortedSet<Integer> sortedSet, CollectionItemView collectionItemView, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, SongInfo.SongInfoPtr songInfoPtr, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f41071d = songInfoNative;
        this.f41072e = eVar;
        this.f41073f = sortedSet;
        this.f41074g = collectionItemView;
        this.f41075h = shareLyricsActionSheetFragment;
        this.f41076j = songInfoPtr;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f41071d, this.f41072e, this.f41073f, this.f41074g, this.f41075h, this.f41076j, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x025b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0270  */
    /* JADX WARN: Code duplicated, block: B:58:0x028e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0290 A[SYNTHETIC] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        String lyricsShareSignaturePrefix;
        Object objA;
        com.apple.android.music.ttml.j jVar;
        int i10;
        ArrayList arrayList;
        String str;
        int i11;
        String strA;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = this.f41070c;
        SortedSet<Integer> sortedSet = this.f41073f;
        CollectionItemView collectionItemView = this.f41074g;
        ShareLyricsActionSheetFragment.e eVar = this.f41072e;
        if (i12 == 0) {
            r.b(obj);
            SongInfo.SongInfoNative songInfoNative = this.f41071d;
            com.apple.android.music.ttml.j jVar2 = new com.apple.android.music.ttml.j(songInfoNative.getSections());
            this.f41069b = jVar2;
            this.f41068a = 1;
            this.f41070c = 1;
            eVar.getClass();
            BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
            if (bagConfigLastBagConfig == null || (lyricsShareSignaturePrefix = bagConfigLastBagConfig.getLyricsShareSignaturePrefix()) == null) {
                lyricsShareSignaturePrefix = "";
            }
            Integer numFirst = sortedSet.first();
            kotlin.jvm.internal.l.f(numFirst, "first(...)");
            float begin = jVar2.a(numFirst.intValue()).get().getBegin() / 1000.0f;
            Integer numLast = sortedSet.last();
            kotlin.jvm.internal.l.f(numLast, "last(...)");
            float end = jVar2.a(numLast.intValue()).get().getEnd() / 1000.0f;
            String language = songInfoNative.getLanguage();
            if (language == null) {
                language = LocaleUtil.getSystemLyricsLanguage();
            }
            String strCountryCodeOrDefault = v.e().d().countryCodeOrDefault();
            long adamId = songInfoNative.getAdamId();
            String str2 = String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(begin)}, 1));
            String str3 = String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(end)}, 1));
            StringBuilder sb2 = new StringBuilder("lyrics");
            sb2.append(strCountryCodeOrDefault);
            sb2.append(adamId);
            sb2.append(str2);
            String strA2 = B.a(sb2, str3, language);
            String str4 = ShareLyricsActionSheetFragment.f40971b0;
            songInfoNative.getAdamId();
            String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(begin)}, 1));
            String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(end)}, 1));
            objA = f1.a(String.format("https://music.apple.com/%1$s/lyrics/%2$d?ts=%3$.3f&te=%4$.3f&l=%5$s&tk=%6$s", Arrays.copyOf(new Object[]{strCountryCodeOrDefault, new Long(songInfoNative.getAdamId()), new Float(begin), new Float(end), language, URLEncoder.encode(lyricsShareSignaturePrefix + p516zb.j.a(strA2), "utf-8")}, 6)), collectionItemView);
            kotlin.jvm.internal.l.d(objA);
            if (objA == aVar) {
                return aVar;
            }
            jVar = jVar2;
            i10 = 1;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f41068a;
            jVar = this.f41069b;
            r.b(obj);
            objA = obj;
        }
        String str5 = (String) objA;
        String str6 = ShareLyricsActionSheetFragment.f40971b0;
        String id2 = collectionItemView.getId();
        ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f41075h;
        if (id2 != null) {
            str = PlayActivityEventsReporter.PLAYACTIVITY_FEATURENAME_MESSAGES_SHARE;
            switch (id2) {
                case "copyLink":
                    com.apple.android.music.metrics.b.M(eVar.K());
                    BaseActivity baseActivityK = eVar.K();
                    kotlin.jvm.internal.l.f(baseActivityK, "access$getContext(...)");
                    C4153i c4153i = C4153i.f51285a;
                    Object systemService = baseActivityK.getSystemService("clipboard");
                    kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("COPY_URL", str5));
                    ActivityC2871t activity = shareLyricsActionSheetFragment.getActivity();
                    str = null;
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        View viewY0 = baseActivity.y0();
                        Context context = W7.d.f24797a;
                        if (viewY0 != null) {
                            W7.d.c(viewY0, viewY0.getResources().getText(R.string.share_lyrics_link_copied), 0).l();
                        }
                    }
                    i11 = i10;
                    break;
                case "messages":
                case "default.sms":
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("smsto:"));
                    intent.putExtra("sms_body", str5);
                    if (intent.resolveActivity(eVar.K().getPackageManager()) != null) {
                        com.apple.android.music.metrics.b.M(eVar.K());
                        eVar.K().startActivity(intent);
                    }
                    i11 = i10;
                    break;
                case "whatsapp":
                    Intent intent2 = new Intent("android.intent.action.SEND");
                    intent2.putExtra("android.intent.extra.TEXT", str5);
                    intent2.setType(AppleHeaderName.ContentTypePlainText);
                    intent2.setPackage("com.whatsapp");
                    if (intent2.resolveActivity(eVar.K().getPackageManager()) != null) {
                        com.apple.android.music.metrics.b.M(eVar.K());
                        eVar.K().startActivity(intent2);
                    }
                    i11 = i10;
                    break;
                default:
                    arrayList = new ArrayList(p042bi.p.A(sortedSet, 10));
                    for (Integer num : sortedSet) {
                        kotlin.jvm.internal.l.d(num);
                        LyricsLine.LyricsLineNative lyricsLineNative = jVar.a(num.intValue()).get();
                        kotlin.jvm.internal.l.d(lyricsLineNative);
                        strA = a.a(lyricsLineNative);
                        if (strA == null) {
                            strA = "";
                        }
                        arrayList.add(strA);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putSerializable(S.f40853j, eVar.f40991T);
                    bundle.putSerializable(S.f40854k, collectionItemView);
                    bundle.putStringArray(S.l, (String[]) arrayList.toArray(new String[0]));
                    bundle.putString(S.f40855x, str5);
                    S s10 = new S();
                    s10.setArguments(bundle);
                    s10.f40863h.observe(shareLyricsActionSheetFragment.getViewLifecycleOwner(), new d(shareLyricsActionSheetFragment, 0));
                    s10.show(shareLyricsActionSheetFragment.getParentFragmentManager(), "ShareProgressDialog");
                    str = PlayActivityEventsReporter.PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE;
                    i11 = 0;
                    break;
            }
        } else {
            arrayList = new ArrayList(p042bi.p.A(sortedSet, 10));
            while (r5.hasNext()) {
                kotlin.jvm.internal.l.d(num);
                LyricsLine.LyricsLineNative lyricsLineNative2 = jVar.a(num.intValue()).get();
                kotlin.jvm.internal.l.d(lyricsLineNative2);
                strA = a.a(lyricsLineNative2);
                if (strA == null) {
                    strA = "";
                }
                arrayList.add(strA);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(S.f40853j, eVar.f40991T);
            bundle2.putSerializable(S.f40854k, collectionItemView);
            bundle2.putStringArray(S.l, (String[]) arrayList.toArray(new String[0]));
            bundle2.putString(S.f40855x, str5);
            S s11 = new S();
            s11.setArguments(bundle2);
            s11.f40863h.observe(shareLyricsActionSheetFragment.getViewLifecycleOwner(), new d(shareLyricsActionSheetFragment, 0));
            s11.show(shareLyricsActionSheetFragment.getParentFragmentManager(), "ShareProgressDialog");
            str = PlayActivityEventsReporter.PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE;
            i11 = 0;
        }
        String str7 = str;
        if (str7 != null) {
            String str8 = ShareLyricsActionSheetFragment.f40971b0;
            PlayActivityEventsReporter.getInstance().addLyricsPlayEvent(new com.apple.android.music.ttml.i(this.f41076j), 0L, 0L, 15, true, str7);
        }
        if (i11 != 0) {
            ExtensionsKt.w(shareLyricsActionSheetFragment);
        }
        return Unit.f62964a;
    }
}

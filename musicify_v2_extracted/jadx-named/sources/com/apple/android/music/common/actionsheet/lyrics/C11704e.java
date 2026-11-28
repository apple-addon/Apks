package com.apple.android.music.common.actionsheet.lyrics;

import ai.C8541r;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.C11639S;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.reporting.PlayActivityEventsReporter;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.ttml.C15352i;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.SortedSet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p195J3.C2446B;
import p292Nj.InterfaceC4052G;
import p465W7.C7422d;
import p803oi.InterfaceC21237p;
import p994zb.C25782j;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$SharePlatformViewController$performLyricsShare$1", m24904f = "ShareLyricsActionSheetFragment.kt", m24905l = {1243}, m24906m = "invokeSuspend")
public final class C11704e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42260a;

    /* JADX INFO: renamed from: b */
    public C15353j f42261b;

    /* JADX INFO: renamed from: c */
    public int f42262c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SongInfo.SongInfoNative f42263d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ShareLyricsActionSheetFragment.C11676e f42264e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SortedSet<Integer> f42265f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ CollectionItemView f42266g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ShareLyricsActionSheetFragment f42267h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ SongInfo.SongInfoPtr f42268j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11704e(SongInfo.SongInfoNative songInfoNative, ShareLyricsActionSheetFragment.C11676e c11676e, SortedSet<Integer> sortedSet, CollectionItemView collectionItemView, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, SongInfo.SongInfoPtr songInfoPtr, Continuation<? super C11704e> continuation) {
        super(2, continuation);
        this.f42263d = songInfoNative;
        this.f42264e = c11676e;
        this.f42265f = sortedSet;
        this.f42266g = collectionItemView;
        this.f42267h = shareLyricsActionSheetFragment;
        this.f42268j = songInfoPtr;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11704e(this.f42263d, this.f42264e, this.f42265f, this.f42266g, this.f42267h, this.f42268j, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11704e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x025b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0270  */
    /* JADX WARN: Code duplicated, block: B:58:0x028e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0290 A[SYNTHETIC] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        String lyricsShareSignaturePrefix;
        Object objM19397a;
        C15353j c15353j;
        int i10;
        ArrayList arrayList;
        String str;
        int i11;
        String strM15938a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = this.f42262c;
        SortedSet<Integer> sortedSet = this.f42265f;
        CollectionItemView collectionItemView = this.f42266g;
        ShareLyricsActionSheetFragment.C11676e c11676e = this.f42264e;
        if (i12 == 0) {
            C8541r.m11034b(obj);
            SongInfo.SongInfoNative songInfoNative = this.f42263d;
            C15353j c15353j2 = new C15353j(songInfoNative.getSections());
            this.f42261b = c15353j2;
            this.f42260a = 1;
            this.f42262c = 1;
            c11676e.getClass();
            BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
            if (bagConfigLastBagConfig == null || (lyricsShareSignaturePrefix = bagConfigLastBagConfig.getLyricsShareSignaturePrefix()) == null) {
                lyricsShareSignaturePrefix = "";
            }
            Integer numFirst = sortedSet.first();
            C19981l.m26524f(numFirst, "first(...)");
            float begin = c15353j2.m19235a(numFirst.intValue()).get().getBegin() / 1000.0f;
            Integer numLast = sortedSet.last();
            C19981l.m26524f(numLast, "last(...)");
            float end = c15353j2.m19235a(numLast.intValue()).get().getEnd() / 1000.0f;
            String language = songInfoNative.getLanguage();
            if (language == null) {
                language = LocaleUtil.getSystemLyricsLanguage();
            }
            String strCountryCodeOrDefault = C0767v.m1394e().m26792d().countryCodeOrDefault();
            long adamId = songInfoNative.getAdamId();
            String str2 = String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(begin)}, 1));
            String str3 = String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(end)}, 1));
            StringBuilder sb2 = new StringBuilder("lyrics");
            sb2.append(strCountryCodeOrDefault);
            sb2.append(adamId);
            sb2.append(str2);
            String strM3847a = C2446B.m3847a(sb2, str3, language);
            String str4 = ShareLyricsActionSheetFragment.f42162b0;
            songInfoNative.getAdamId();
            String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(begin)}, 1));
            String.format("%1$.3f", Arrays.copyOf(new Object[]{new Float(end)}, 1));
            objM19397a = C15557f1.m19397a(String.format("https://music.apple.com/%1$s/lyrics/%2$d?ts=%3$.3f&te=%4$.3f&l=%5$s&tk=%6$s", Arrays.copyOf(new Object[]{strCountryCodeOrDefault, new Long(songInfoNative.getAdamId()), new Float(begin), new Float(end), language, URLEncoder.encode(lyricsShareSignaturePrefix + C25782j.m32199a(strM3847a), "utf-8")}, 6)), collectionItemView);
            C19981l.m26522d(objM19397a);
            if (objM19397a == enumC18475a) {
                return enumC18475a;
            }
            c15353j = c15353j2;
            i10 = 1;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f42260a;
            c15353j = this.f42261b;
            C8541r.m11034b(obj);
            objM19397a = obj;
        }
        String str5 = (String) objM19397a;
        String str6 = ShareLyricsActionSheetFragment.f42162b0;
        String id2 = collectionItemView.getId();
        ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f42267h;
        if (id2 != null) {
            str = PlayActivityEventsReporter.PLAYACTIVITY_FEATURENAME_MESSAGES_SHARE;
            switch (id2) {
                case "copyLink":
                    EnumC13331b.m16906M(c11676e.m16067K());
                    BaseActivity baseActivityM16067K = c11676e.m16067K();
                    C19981l.m26524f(baseActivityM16067K, "access$getContext(...)");
                    C15564i c15564i = C15564i.f52666a;
                    Object systemService = baseActivityM16067K.getSystemService("clipboard");
                    C19981l.m26523e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("COPY_URL", str5));
                    ActivityC9033t activity = shareLyricsActionSheetFragment.getActivity();
                    str = null;
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        View viewMo15807y0 = baseActivity.mo15807y0();
                        Context context = C7422d.f25127a;
                        if (viewMo15807y0 != null) {
                            C7422d.m9864c(viewMo15807y0, viewMo15807y0.getResources().getText(R.string.share_lyrics_link_copied), 0).m22495l();
                        }
                    }
                    i11 = i10;
                    break;
                case "messages":
                case "default.sms":
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("smsto:"));
                    intent.putExtra("sms_body", str5);
                    if (intent.resolveActivity(c11676e.m16067K().getPackageManager()) != null) {
                        EnumC13331b.m16906M(c11676e.m16067K());
                        c11676e.m16067K().startActivity(intent);
                    }
                    i11 = i10;
                    break;
                case "whatsapp":
                    Intent intent2 = new Intent("android.intent.action.SEND");
                    intent2.putExtra("android.intent.extra.TEXT", str5);
                    intent2.setType(AppleHeaderName.ContentTypePlainText);
                    intent2.setPackage("com.whatsapp");
                    if (intent2.resolveActivity(c11676e.m16067K().getPackageManager()) != null) {
                        EnumC13331b.m16906M(c11676e.m16067K());
                        c11676e.m16067K().startActivity(intent2);
                    }
                    i11 = i10;
                    break;
                default:
                    arrayList = new ArrayList(C10077p.m14397A(sortedSet, 10));
                    for (Integer num : sortedSet) {
                        C19981l.m26522d(num);
                        LyricsLine.LyricsLineNative lyricsLineNative = c15353j.m19235a(num.intValue()).get();
                        C19981l.m26522d(lyricsLineNative);
                        strM15938a = C11700a.m15938a(lyricsLineNative);
                        if (strM15938a == null) {
                            strM15938a = "";
                        }
                        arrayList.add(strM15938a);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putSerializable(C11639S.f42043j, c11676e.f42182T);
                    bundle.putSerializable(C11639S.f42044k, collectionItemView);
                    bundle.putStringArray(C11639S.f42045l, (String[]) arrayList.toArray(new String[0]));
                    bundle.putString(C11639S.f42046x, str5);
                    C11639S c11639s = new C11639S();
                    c11639s.setArguments(bundle);
                    c11639s.f42054h.observe(shareLyricsActionSheetFragment.getViewLifecycleOwner(), new C11703d(shareLyricsActionSheetFragment, 0));
                    c11639s.show(shareLyricsActionSheetFragment.getParentFragmentManager(), "ShareProgressDialog");
                    str = PlayActivityEventsReporter.PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE;
                    i11 = 0;
                    break;
            }
        } else {
            arrayList = new ArrayList(C10077p.m14397A(sortedSet, 10));
            while (r5.hasNext()) {
                C19981l.m26522d(num);
                LyricsLine.LyricsLineNative lyricsLineNative2 = c15353j.m19235a(num.intValue()).get();
                C19981l.m26522d(lyricsLineNative2);
                strM15938a = C11700a.m15938a(lyricsLineNative2);
                if (strM15938a == null) {
                    strM15938a = "";
                }
                arrayList.add(strM15938a);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(C11639S.f42043j, c11676e.f42182T);
            bundle2.putSerializable(C11639S.f42044k, collectionItemView);
            bundle2.putStringArray(C11639S.f42045l, (String[]) arrayList.toArray(new String[0]));
            bundle2.putString(C11639S.f42046x, str5);
            C11639S c11639s2 = new C11639S();
            c11639s2.setArguments(bundle2);
            c11639s2.f42054h.observe(shareLyricsActionSheetFragment.getViewLifecycleOwner(), new C11703d(shareLyricsActionSheetFragment, 0));
            c11639s2.show(shareLyricsActionSheetFragment.getParentFragmentManager(), "ShareProgressDialog");
            str = PlayActivityEventsReporter.PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE;
            i11 = 0;
        }
        String str7 = str;
        if (str7 != null) {
            String str8 = ShareLyricsActionSheetFragment.f42162b0;
            PlayActivityEventsReporter.getInstance().addLyricsPlayEvent(new C15352i(this.f42268j), 0L, 0L, 15, true, str7);
        }
        if (i11 != 0) {
            ExtensionsKt.m19317w(shareLyricsActionSheetFragment);
        }
        return Unit.f64582a;
    }
}

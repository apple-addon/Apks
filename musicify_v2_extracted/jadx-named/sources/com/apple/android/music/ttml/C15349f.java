package com.apple.android.music.ttml;

import ai.C8541r;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.social.fragments.C15209p;
import com.apple.android.music.ttml.javanative.TTMLParser;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.io.Serializable;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p010Aa.C0095a;
import p032Ba.C0290M;
import p087E.C0911a;
import p149Gj.C1711b;
import p377S.C5546M0;
import p803oi.InterfaceC21238q;
import p902ui.C23539j;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p950x9.C25000a2;

/* JADX INFO: renamed from: com.apple.android.music.ttml.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15349f {

    /* JADX INFO: renamed from: e */
    public static C0290M f51994e;

    /* JADX INFO: renamed from: b */
    public SongInfoTimeProcessor f51996b;

    /* JADX INFO: renamed from: d */
    public C15350g f51998d;

    /* JADX INFO: renamed from: a */
    public final String f51995a = C15349f.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public final ArrayList f51997c = new ArrayList();

    /* JADX INFO: renamed from: f */
    public static SongInfo.SongInfoPtr m19226f(String str, long j10, long j11, C5546M0 c5546m0) throws IllegalStateException, IllegalArgumentException {
        String ttml;
        Attributes attributes;
        String id2;
        Attributes attributes2;
        PlayParams playParams;
        Attributes attributes3;
        if (str == null) {
            throw new IllegalArgumentException("Lyrics file path cannot be null.");
        }
        File file = new File(str);
        if (!file.exists()) {
            throw new IllegalStateException("TTML Not found from file!");
        }
        MediaEntity mediaEntityM31158a = C25000a2.m31158a((String) c5546m0.invoke(C20405d.m26884j(file, C1711b.f5563b)));
        if (mediaEntityM31158a == null || (attributes3 = mediaEntityM31158a.getAttributes()) == null || (ttml = attributes3.getTtmlLocalizations()) == null) {
            ttml = (mediaEntityM31158a == null || (attributes = mediaEntityM31158a.getAttributes()) == null) ? null : attributes.getTtml();
            if (ttml == null) {
                throw new IllegalStateException("TTML Not found in lyrics entity!");
            }
        }
        SongInfo.SongInfoPtr songInfoPtrSongInfoFromTTML = new TTMLParser.TTMLParserNative().songInfoFromTTML(ttml);
        songInfoPtrSongInfoFromTTML.get().setAdamId(j10);
        songInfoPtrSongInfoFromTTML.get().setQueueId(j11);
        SongInfo.SongInfoNative songInfoNative = songInfoPtrSongInfoFromTTML.get();
        if (mediaEntityM31158a == null || (attributes2 = mediaEntityM31158a.getAttributes()) == null || (playParams = attributes2.getPlayParams()) == null || (id2 = playParams.getId()) == null) {
            id2 = "";
        }
        songInfoNative.setLyricsId(id2);
        return songInfoPtrSongInfoFromTTML;
    }

    /* JADX INFO: renamed from: a */
    public final SongInfoTimeProcessor m19227a() {
        SongInfoTimeProcessor songInfoTimeProcessor;
        synchronized (this) {
            try {
                if (this.f51996b == null) {
                    this.f51996b = new SongInfoTimeProcessor();
                }
                songInfoTimeProcessor = this.f51996b;
                C19981l.m26522d(songInfoTimeProcessor);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return songInfoTimeProcessor;
    }

    /* JADX INFO: renamed from: b */
    public final C15350g m19228b() {
        if (this.f51998d == null) {
            this.f51998d = new C15350g();
        }
        return this.f51998d;
    }

    /* JADX INFO: renamed from: c */
    public final long m19229c(SongInfo.SongInfoPtr songInfo, long j10, final PlayerLyricsViewFragment.C13712f lineCallback, final PlayerLyricsViewFragment.C13713g wordCallback, PlayerLyricsViewFragment.C13720n bgWordCallback, final PlayerLyricsViewFragment.C13722p prWordCallback, final PlayerLyricsViewFragment.C13724r prBgWordCallback) {
        C19981l.m26525g(songInfo, "songInfo");
        C19981l.m26525g(lineCallback, "lineCallback");
        C19981l.m26525g(wordCallback, "wordCallback");
        C19981l.m26525g(bgWordCallback, "bgWordCallback");
        C19981l.m26525g(prWordCallback, "prWordCallback");
        C19981l.m26525g(prBgWordCallback, "prBgWordCallback");
        return m19227a().processEvents(songInfo, j10, new InterfaceC21238q() { // from class: com.apple.android.music.ttml.a
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsLineVector lyricLines = (LyricsLineVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                C19981l.m26525g(lyricLines, "lyricLines");
                C15349f c15349f = this.f51984a;
                String str = c15349f.f51995a;
                C10083v.m14454j0(C23539j.m29867o(lyricLines.size()), null, null, null, new C0095a(lyricLines, 11), 31);
                ArrayList<InterfaceC15351h> arrayList = c15349f.f51997c;
                if (arrayList == null || !arrayList.isEmpty()) {
                    for (InterfaceC15351h interfaceC15351h : arrayList) {
                        new LyricsWordVector();
                        new LyricsWordVector();
                        if (interfaceC15351h.m19234a()) {
                        }
                    }
                    lineCallback.invoke(l, lyricLines, l10);
                } else {
                    lineCallback.invoke(l, lyricLines, l10);
                }
                return Unit.f64582a;
            }
        }, new InterfaceC21238q() { // from class: com.apple.android.music.ttml.b
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector words = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                C19981l.m26525g(words, "words");
                wordCallback.invoke(l, words, l10);
                return Unit.f64582a;
            }
        }, new C15209p(bgWordCallback, 1), new InterfaceC21238q() { // from class: com.apple.android.music.ttml.c
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector bgWords = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                C19981l.m26525g(bgWords, "bgWords");
                prWordCallback.invoke(l, bgWords, l10);
                return Unit.f64582a;
            }
        }, new InterfaceC21238q() { // from class: com.apple.android.music.ttml.d
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector bgPrWords = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                C19981l.m26525g(bgPrWords, "bgPrWords");
                prBgWordCallback.invoke(l, bgPrWords, l10);
                return Unit.f64582a;
            }
        }) - j10;
    }

    /* JADX INFO: renamed from: d */
    public final long m19230d(SongInfo.SongInfoPtr songInfo, PlayerLyricsViewFragment.C13712f lineCallback, PlayerLyricsViewFragment.C13713g wordCallback, PlayerLyricsViewFragment.C13720n bgWordCallback, PlayerLyricsViewFragment.C13722p prWordCallback, PlayerLyricsViewFragment.C13724r prBgWordCallback) {
        C19981l.m26525g(songInfo, "songInfo");
        C19981l.m26525g(lineCallback, "lineCallback");
        C19981l.m26525g(wordCallback, "wordCallback");
        C19981l.m26525g(bgWordCallback, "bgWordCallback");
        C19981l.m26525g(prWordCallback, "prWordCallback");
        C19981l.m26525g(prBgWordCallback, "prBgWordCallback");
        C0290M c0290m = f51994e;
        C19981l.m26522d(c0290m);
        long jLongValue = ((Number) c0290m.invoke()).longValue() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        NumberFormat.getNumberInstance(Locale.US).format(jLongValue);
        return m19229c(songInfo, jLongValue, lineCallback, wordCallback, bgWordCallback, prWordCallback, prBgWordCallback);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v9, types: [T] */
    /* JADX INFO: renamed from: e */
    public final Serializable m19231e(long j10, String[] strArr, long j11, String[] strArr2, AbstractC18775c abstractC18775c) {
        C15348e c15348e;
        ?? ttml;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        Attributes attributes;
        String id2;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity mediaEntity2;
        Attributes attributes2;
        PlayParams playParams;
        MediaEntity[] data4;
        MediaEntity mediaEntity3;
        Attributes attributes3;
        if (abstractC18775c instanceof C15348e) {
            c15348e = (C15348e) abstractC18775c;
            int i10 = c15348e.f51993e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15348e.f51993e = i10 - Integer.MIN_VALUE;
            } else {
                c15348e = new C15348e(this, abstractC18775c);
            }
        } else {
            c15348e = new C15348e(this, abstractC18775c);
        }
        Object objM30566D0 = c15348e.f51991c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15348e.f51993e;
        if (i11 == 0) {
            C8541r.m11034b(objM30566D0);
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            String strValueOf = String.valueOf(j10);
            c15348e.f51989a = j10;
            c15348e.f51990b = j11;
            c15348e.f51993e = 1;
            objM30566D0 = ((C24445Q) interfaceC24474aM1576h).m30566D0(strValueOf, strArr, strArr2, c15348e);
            if (objM30566D0 == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c15348e.f51990b;
            j10 = c15348e.f51989a;
            C8541r.m11034b(objM30566D0);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objM30566D0;
        C19964F c19964f = new C19964F();
        MediaEntity mediaEntity4 = null;
        if (mediaApiResponse == null || (data4 = mediaApiResponse.getData()) == null || (mediaEntity3 = (MediaEntity) C10075n.m14359S(data4)) == null || (attributes3 = mediaEntity3.getAttributes()) == null || (ttml = attributes3.getTtmlLocalizations()) == 0) {
            ttml = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null || (attributes = mediaEntity.getAttributes()) == null) ? 0 : attributes.getTtml();
            if (ttml == 0) {
                throw new RuntimeException("TTML Not found!");
            }
        }
        c19964f.f64587a = ttml;
        SongInfo.SongInfoPtr songInfoPtrSongInfoFromTTML = new TTMLParser.TTMLParserNative().songInfoFromTTML((String) c19964f.f64587a);
        songInfoPtrSongInfoFromTTML.get().setAdamId(j10);
        songInfoPtrSongInfoFromTTML.get().setQueueId(j11);
        SongInfo.SongInfoNative songInfoNative = songInfoPtrSongInfoFromTTML.get();
        if (mediaApiResponse == null || (data3 = mediaApiResponse.getData()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14363W(0, data3)) == null || (attributes2 = mediaEntity2.getAttributes()) == null || (playParams = attributes2.getPlayParams()) == null || (id2 = playParams.getId()) == null) {
            id2 = "";
        }
        songInfoNative.setLyricsId(id2);
        if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
            mediaEntity4 = (MediaEntity) C10075n.m14359S(data2);
        }
        return new Pair(songInfoPtrSongInfoFromTTML, mediaEntity4);
    }

    public final void finalize() {
        if (this.f51996b != null) {
            throw new RuntimeException("Make sure to call release() on the LyricsController instance!");
        }
    }
}

package com.apple.android.music.ttml;

import Ba.M;
import Gj.C1150b;
import S.M0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.social.fragments.p;
import com.apple.android.music.ttml.javanative.TTMLParser;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.io.File;
import java.io.Serializable;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.v;
import p308oi.q;
import p455w9.InterfaceC6589a;
import p455w9.Q;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static M f50622e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SongInfoTimeProcessor f50624b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f50626d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50623a = f.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f50625c = new ArrayList();

    public static SongInfo.SongInfoPtr f(String str, long j10, long j11, M0 m10) throws IllegalStateException, IllegalArgumentException {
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
        MediaEntity mediaEntityA = a2.a((String) m10.invoke(li.d.j(file, C1150b.f5517b)));
        if (mediaEntityA == null || (attributes3 = mediaEntityA.getAttributes()) == null || (ttml = attributes3.getTtmlLocalizations()) == null) {
            ttml = (mediaEntityA == null || (attributes = mediaEntityA.getAttributes()) == null) ? null : attributes.getTtml();
            if (ttml == null) {
                throw new IllegalStateException("TTML Not found in lyrics entity!");
            }
        }
        SongInfo.SongInfoPtr songInfoPtrSongInfoFromTTML = new TTMLParser.TTMLParserNative().songInfoFromTTML(ttml);
        songInfoPtrSongInfoFromTTML.get().setAdamId(j10);
        songInfoPtrSongInfoFromTTML.get().setQueueId(j11);
        SongInfo.SongInfoNative songInfoNative = songInfoPtrSongInfoFromTTML.get();
        if (mediaEntityA == null || (attributes2 = mediaEntityA.getAttributes()) == null || (playParams = attributes2.getPlayParams()) == null || (id2 = playParams.getId()) == null) {
            id2 = "";
        }
        songInfoNative.setLyricsId(id2);
        return songInfoPtrSongInfoFromTTML;
    }

    public final SongInfoTimeProcessor a() {
        SongInfoTimeProcessor songInfoTimeProcessor;
        synchronized (this) {
            try {
                if (this.f50624b == null) {
                    this.f50624b = new SongInfoTimeProcessor();
                }
                songInfoTimeProcessor = this.f50624b;
                l.d(songInfoTimeProcessor);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return songInfoTimeProcessor;
    }

    public final g b() {
        if (this.f50626d == null) {
            this.f50626d = new g();
        }
        return this.f50626d;
    }

    public final long c(SongInfo.SongInfoPtr songInfo, long j10, final PlayerLyricsViewFragment.f lineCallback, final PlayerLyricsViewFragment.g wordCallback, PlayerLyricsViewFragment.n bgWordCallback, final PlayerLyricsViewFragment.p prWordCallback, final PlayerLyricsViewFragment.r prBgWordCallback) {
        l.g(songInfo, "songInfo");
        l.g(lineCallback, "lineCallback");
        l.g(wordCallback, "wordCallback");
        l.g(bgWordCallback, "bgWordCallback");
        l.g(prWordCallback, "prWordCallback");
        l.g(prBgWordCallback, "prBgWordCallback");
        return a().processEvents(songInfo, j10, new q() { // from class: com.apple.android.music.ttml.a
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsLineVector lyricLines = (LyricsLineVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                l.g(lyricLines, "lyricLines");
                f fVar = this.f50612a;
                String str = fVar.f50623a;
                v.j0(p425ui.j.o(lyricLines.size()), null, null, null, new Aa.a(lyricLines, 11), 31);
                ArrayList<h> arrayList = fVar.f50625c;
                if (arrayList == null || !arrayList.isEmpty()) {
                    for (h hVar : arrayList) {
                        new LyricsWordVector();
                        new LyricsWordVector();
                        if (hVar.a()) {
                        }
                    }
                    lineCallback.invoke(l, lyricLines, l10);
                } else {
                    lineCallback.invoke(l, lyricLines, l10);
                }
                return Unit.f62964a;
            }
        }, new q() { // from class: com.apple.android.music.ttml.b
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector words = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                l.g(words, "words");
                wordCallback.invoke(l, words, l10);
                return Unit.f62964a;
            }
        }, new p(bgWordCallback, 1), new q() { // from class: com.apple.android.music.ttml.c
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector bgWords = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                l.g(bgWords, "bgWords");
                prWordCallback.invoke(l, bgWords, l10);
                return Unit.f62964a;
            }
        }, new q() { // from class: com.apple.android.music.ttml.d
            @Override // p308oi.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Long l = (Long) obj;
                l.getClass();
                LyricsWordVector bgPrWords = (LyricsWordVector) obj2;
                Long l10 = (Long) obj3;
                l10.getClass();
                l.g(bgPrWords, "bgPrWords");
                prBgWordCallback.invoke(l, bgPrWords, l10);
                return Unit.f62964a;
            }
        }) - j10;
    }

    public final long d(SongInfo.SongInfoPtr songInfo, PlayerLyricsViewFragment.f lineCallback, PlayerLyricsViewFragment.g wordCallback, PlayerLyricsViewFragment.n bgWordCallback, PlayerLyricsViewFragment.p prWordCallback, PlayerLyricsViewFragment.r prBgWordCallback) {
        l.g(songInfo, "songInfo");
        l.g(lineCallback, "lineCallback");
        l.g(wordCallback, "wordCallback");
        l.g(bgWordCallback, "bgWordCallback");
        l.g(prWordCallback, "prWordCallback");
        l.g(prBgWordCallback, "prBgWordCallback");
        M m10 = f50622e;
        l.d(m10);
        long jLongValue = ((Number) m10.invoke()).longValue() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        NumberFormat.getNumberInstance(Locale.US).format(jLongValue);
        return c(songInfo, jLongValue, lineCallback, wordCallback, bgWordCallback, prWordCallback, prBgWordCallback);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v9, types: [T] */
    public final Serializable e(long j10, String[] strArr, long j11, String[] strArr2, p150gi.c cVar) {
        e eVar;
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
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f50621e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f50621e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objD0 = eVar.f50619c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f50621e;
        if (i11 == 0) {
            r.b(objD0);
            InterfaceC6589a interfaceC6589aH = E.a.h();
            String strValueOf = String.valueOf(j10);
            eVar.f50617a = j10;
            eVar.f50618b = j11;
            eVar.f50621e = 1;
            objD0 = ((Q) interfaceC6589aH).D0(strValueOf, strArr, strArr2, eVar);
            if (objD0 == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = eVar.f50618b;
            j10 = eVar.f50617a;
            r.b(objD0);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objD0;
        F f10 = new F();
        MediaEntity mediaEntity4 = null;
        if (mediaApiResponse == null || (data4 = mediaApiResponse.getData()) == null || (mediaEntity3 = (MediaEntity) n.S(data4)) == null || (attributes3 = mediaEntity3.getAttributes()) == null || (ttml = attributes3.getTtmlLocalizations()) == 0) {
            ttml = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) n.S(data)) == null || (attributes = mediaEntity.getAttributes()) == null) ? 0 : attributes.getTtml();
            if (ttml == 0) {
                throw new RuntimeException("TTML Not found!");
            }
        }
        f10.f62969a = ttml;
        SongInfo.SongInfoPtr songInfoPtrSongInfoFromTTML = new TTMLParser.TTMLParserNative().songInfoFromTTML((String) f10.f62969a);
        songInfoPtrSongInfoFromTTML.get().setAdamId(j10);
        songInfoPtrSongInfoFromTTML.get().setQueueId(j11);
        SongInfo.SongInfoNative songInfoNative = songInfoPtrSongInfoFromTTML.get();
        if (mediaApiResponse == null || (data3 = mediaApiResponse.getData()) == null || (mediaEntity2 = (MediaEntity) n.W(0, data3)) == null || (attributes2 = mediaEntity2.getAttributes()) == null || (playParams = attributes2.getPlayParams()) == null || (id2 = playParams.getId()) == null) {
            id2 = "";
        }
        songInfoNative.setLyricsId(id2);
        if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
            mediaEntity4 = (MediaEntity) n.S(data2);
        }
        return new Pair(songInfoPtrSongInfoFromTTML, mediaEntity4);
    }

    public final void finalize() {
        if (this.f50624b != null) {
            throw new RuntimeException("Make sure to call release() on the LyricsController instance!");
        }
    }
}

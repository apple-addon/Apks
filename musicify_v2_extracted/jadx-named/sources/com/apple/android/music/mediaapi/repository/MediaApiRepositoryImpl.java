package com.apple.android.music.mediaapi.repository;

import ai.C8537n;
import ai.C8541r;
import android.database.sqlite.SQLiteFullException;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.InterfaceC9139I;
import bi.C10055G;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10083v;
import bi.C10086y;
import bi.C10087z;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.cache.MediaApiCache;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.GeoLocation;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.Work;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.gson.MediaApiGsonKt;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Contributors;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.HighlightReel;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p028B6.EnumC0244a;
import p035Bd.C0354c;
import p040Bi.C0414e;
import p053C9.C0582E;
import p053C9.C0584G;
import p053C9.C0589e;
import p064Ck.C0720v;
import p067D1.C0747b;
import p067D1.C0767v;
import p087E.C0911a;
import p1000zh.AbstractC25927m;
import p115F6.C1297g;
import p129G.C1477b;
import p149Gj.C1727r;
import p150H.C1787a;
import p259M6.C3651d;
import p280N6.AbstractC3920h;
import p280N6.C3918f;
import p280N6.C3922j;
import p280N6.InterfaceC3919g;
import p292Nj.AbstractC4106i0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.C4902z;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p815p9.C21534a;
import p815p9.C21535b;
import p815p9.InterfaceC21536c;
import p815p9.InterfaceC21544k;
import p871s9.InterfaceC23130a;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J.\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@¢\u0006\u0004\b1\u00102J<\u00107\u001a\u0004\u0018\u00010\u00182\u0006\u00103\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0018092\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b:\u0010;J;\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\u0006\u0010<\u001a\u00020/2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b=\u0010>JA\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b?\u0010@J>\u0010E\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2$\u0010D\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0B\u0012\u0006\u0012\u0004\u0018\u00010C0AH\u0082@¢\u0006\u0004\bE\u0010FJ\u001a\u0010G\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bI\u0010HJ\u001a\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bJ\u0010HJ\u001a\u0010K\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bK\u0010HJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bM\u0010NJ$\u0010R\u001a\u0004\u0018\u00010\u00182\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010Q\u001a\u00020\u001aH\u0082@¢\u0006\u0004\bR\u0010SJ\u001a\u0010T\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bT\u0010HJ\u001a\u0010W\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020UH\u0082@¢\u0006\u0004\bW\u0010XJ\u001a\u0010Y\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bY\u0010HJ\u001a\u0010Z\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bZ\u0010HJ.\u0010]\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020U2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0[H\u0082@¢\u0006\u0004\b]\u0010^J\u001c\u0010`\u001a\u0004\u0018\u00010\u00182\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b`\u0010aJ\u001a\u0010c\u001a\u0004\u0018\u00010\u00182\u0006\u0010b\u001a\u00020\u0018H\u0082@¢\u0006\u0004\bc\u0010aJ\u001c\u0010e\u001a\u0004\u0018\u00010\u00182\b\u0010d\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\be\u0010aJ\u0019\u0010h\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010j\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bj\u0010iJ#\u0010m\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bm\u0010nJ\u001a\u0010o\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bo\u0010pJ\u001a\u0010q\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bq\u0010pJ#\u0010r\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\br\u0010nJ\u001a\u0010s\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bs\u0010pJ\u0019\u0010t\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bt\u0010uJ\u0019\u0010v\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bv\u0010uJ\"\u0010x\u001a\u00020\f2\b\u0010w\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bx\u0010yJ&\u0010|\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z04H\u0082@¢\u0006\u0004\b|\u0010}J\u0010\u0010~\u001a\u00020\fH\u0082@¢\u0006\u0004\b~\u0010\u000eJ\u001a\u0010\u007f\u001a\u00020\f2\b\u0010V\u001a\u0004\u0018\u00010UH\u0082@¢\u0006\u0004\b\u007f\u0010XJ%\u0010\u0081\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J%\u0010\u0083\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\fH\u0082@¢\u0006\u0005\b\u0084\u0001\u0010\u000eJ\"\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0082@¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J,\u0010\u008f\u0001\u001a\u00020\u001a2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00012\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0091\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0092\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0093\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0094\u0001R\u0017\u0010\u0095\u0001\u001a\u00020/8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0093\u0001R\u001d\u0010\u009a\u0001\u001a\b0\u0098\u0001j\u0003`\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009c\u0001"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "Lw9/a;", "mediaApi", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "cache", "", "maxCacheSizeInBytes", "Ls9/a;", "errorReporter", "<init>", "(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;)V", "", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "LNj/G;", "scope", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createMediaApiSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponseForSearch", "", "onlyDownloads", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "createMediaApiPlaylistSearchSession", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "playlistEditSessionType", "", "playlistId", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "createMediaApiPlaylistEditSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "Landroidx/lifecycle/H;", "queryEntity", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;", "", "", "extendedParams", "getGroupResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "", "ids", "queryParams", "getEntitiesWithIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "queryEntityWithFlow", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;", "id", "getEntity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;", "getEntities", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "emitter", "performQuery", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaLibraryResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCacheResponse", "getCatalogResponse", "queryFromMediaLibrary", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "createLibraryMediaApiPageIfNeeded", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "LM6/d;", "itemInfo", "withQueryResults", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryFromCache", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "recommendation", "queryRecommendationFromCache", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryFromCatalog", "queryCatalogRecommendations", "", "urlQueryParams", "refreshRecommendation", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "catalogResponse", "adjustCatalogResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libraryResponse", "adjustLibraryResponse", "mergedResponse", "adjustMergedResponse", "Lcom/apple/android/music/mediaapi/models/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "adjustAlbumLibraryAttributes", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "adjustAlbumRelationships", "Lcom/apple/android/music/mediaapi/models/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "adjustPlaylistRelationships", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V", "adjustPlaylistViews", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adjustPlaylistItemsAssociations", "addTrackCountToPlaylistIfNeeded", "adjustPlaylistTracksIfNeeded", "adjustPlaylistViewsIfNeeded", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "adjustFeaturedArtistView", "mediaApiResponse", "addToCache", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp9/b;", "recommendations", "addRecommendationsToCache", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearRecommendationsCache", "adjustRecommendationModuleIfNeeded", "response", "adjustQueryCmdStatus", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V", "adjustQueryCmdLibrarySourceIfNeeded", "trimCacheIfNeeded", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "queryEntityLibraryMetadata", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocalResourceCacheEnabled", "()Z", "getMediaApi", "()Lw9/a;", "", "sources", "checkIfCatalogueError", "(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z", "Lw9/a;", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "I", "Ls9/a;", "TAG", "Ljava/lang/String;", "kEvictionSizeInBytes", "LNj/i0;", "Lkotlinx/coroutines/CloseableCoroutineDispatcher;", "recommendationsCacheDispatcher", "LNj/i0;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiRepositoryImpl implements MediaApiRepository {
    private final String TAG;
    private final MediaApiCache cache;
    private final InterfaceC23130a errorReporter;
    private final int kEvictionSizeInBytes;
    private final int maxCacheSizeInBytes;
    private final InterfaceC24474a mediaApi;
    private final AbstractC4106i0 recommendationsCacheDispatcher;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaApiRepository.GroupType.values().length];
            try {
                iArr[MediaApiRepository.GroupType.EDITORIAL_GROUPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaApiRepository.GroupType.EDITORIAL_GROUPING_BY_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaApiRepository.GroupType.APPLE_CURATOR_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaApiRepository.GroupType.ROOM_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaApiRepository.GroupType.FROM_PATH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C132292 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiQueryCmd $queryCmd;
        final /* synthetic */ List<C21535b> $recommendations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132292(MediaApiQueryCmd mediaApiQueryCmd, List<C21535b> list, Continuation<? super C132292> continuation) {
            super(2, continuation);
            this.$queryCmd = mediaApiQueryCmd;
            this.$recommendations = list;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiRepositoryImpl.this.new C132292(this.$queryCmd, this.$recommendations, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132292) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x004c  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            InterfaceC21544k interfaceC21544kMo16863c = MediaApiRepositoryImpl.this.cache.mo16863c();
            MediaEntity mediaEntity = this.$queryCmd.getMediaEntity();
            Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
            String id2 = recommendation != null ? recommendation.getId() : null;
            if (id2 == null || id2.length() == 0) {
                z10 = false;
            } else {
                String parentId = recommendation != null ? recommendation.getParentId() : null;
                if (parentId == null || parentId.length() == 0 || this.$queryCmd.getSeeAll()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            String str = ((C21535b) C10083v.m14446b0(this.$recommendations)).f69855c;
            if (!z10 && str.length() > 0) {
                interfaceC21544kMo16863c.mo28238e(str, Type.PERSONAL_RECOMMENDATIONS.getType());
            }
            interfaceC21544kMo16863c.mo28237d(this.$recommendations);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addToCache$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {1038, 1071, 1082}, m24906m = "addToCache")
    public static final class C132301 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132301(Continuation<? super C132301> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.addToCache(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustCatalogResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {661}, m24906m = "adjustCatalogResponse")
    public static final class C132311 extends AbstractC18775c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C132311(Continuation<? super C132311> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustCatalogResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustLibraryResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {683, 684}, m24906m = "adjustLibraryResponse")
    public static final class C132321 extends AbstractC18775c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C132321(Continuation<? super C132321> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustLibraryResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {700}, m24906m = "adjustMergedResponse")
    public static final class C132331 extends AbstractC18775c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C132331(Continuation<? super C132331> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustMergedResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {828}, m24906m = "adjustPlaylistItemsAssociations")
    public static final class C132341 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132341(Continuation<? super C132341> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustPlaylistItemsAssociations(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {933}, m24906m = "adjustPlaylistTracksIfNeeded")
    public static final class C132351 extends AbstractC18775c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C132351(Continuation<? super C132351> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustPlaylistTracksIfNeeded(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {945, 949}, m24906m = "invokeSuspend")
    public static final class C132362 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {
        final /* synthetic */ Relationship $catalogTracksRelationship;
        final /* synthetic */ Playlist $playlist;
        final /* synthetic */ List<C3651d> $tracksItemInfo;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C132362(List<? extends C3651d> list, Relationship relationship, Playlist playlist, MediaApiRepositoryImpl mediaApiRepositoryImpl, Continuation<? super C132362> continuation) {
            super(2, continuation);
            this.$tracksItemInfo = list;
            this.$catalogTracksRelationship = relationship;
            this.$playlist = playlist;
            this.this$0 = mediaApiRepositoryImpl;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132362 c132362 = new C132362(this.$tracksItemInfo, this.$catalogTracksRelationship, this.$playlist, this.this$0, continuation);
            c132362.L$0 = obj;
            return c132362;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((C132362) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM1121b;
            Object objM1135p;
            MediaApiResponse mediaApiResponse;
            Relationship relationship;
            MediaEntity[] data;
            Playlist playlist;
            Map<String, Relationship> relationships;
            LinkedHashMap linkedHashMapM14321B;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            Integer num = null;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                ArrayList arrayList = new ArrayList();
                Iterator it = C10083v.m14434S(this.$tracksItemInfo, 25).iterator();
                while (it.hasNext()) {
                    arrayList.add(C0589e.m1168d(interfaceC4052G, (List) it.next()));
                }
                this.label = 1;
                objM1121b = C0582E.m1121b(arrayList, this);
                if (objM1121b != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                objM1121b = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse = (MediaApiResponse) this.L$0;
                C8541r.m11034b(obj);
                objM1135p = obj;
            }
            relationship = (Relationship) objM1135p;
            if (relationship != null && (playlist = this.$playlist) != null) {
                relationships = playlist.getRelationships();
                if (relationships != null) {
                    linkedHashMapM14321B = C10056H.m14321B(relationships);
                } else {
                    linkedHashMapM14321B = null;
                }
                if (linkedHashMapM14321B != null) {
                    linkedHashMapM14321B.put("tracks", relationship);
                }
                playlist.setRelationships(linkedHashMapM14321B);
            }
            String str = this.this$0.TAG;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                num = new Integer(data.length);
            }
            return new Integer(Log.d(str, "adjustPlaylistTracksIfNeeded() IO PLAYLISTS COMPLETE trackCount: " + num));
            MediaApiResponse mediaApiResponse2 = (MediaApiResponse) objM1121b;
            Relationship relationship2 = new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, mediaApiResponse2 != null ? mediaApiResponse2.getData() : null, mediaApiResponse2 != null ? mediaApiResponse2.getIdsToIndex() : null, (MediaApiPage) null, (Meta) null, (Attributes) null, 927, (C19976g) null);
            Relationship relationship3 = this.$catalogTracksRelationship;
            this.L$0 = mediaApiResponse2;
            this.label = 2;
            objM1135p = C0582E.m1135p(relationship3, relationship2, this);
            if (objM1135p != enumC18475a) {
                mediaApiResponse = mediaApiResponse2;
                relationship = (Relationship) objM1135p;
                if (relationship != null) {
                    relationships = playlist.getRelationships();
                    if (relationships != null) {
                        linkedHashMapM14321B = C10056H.m14321B(relationships);
                    } else {
                        linkedHashMapM14321B = null;
                    }
                    if (linkedHashMapM14321B != null) {
                        linkedHashMapM14321B.put("tracks", relationship);
                    }
                    playlist.setRelationships(linkedHashMapM14321B);
                }
                String str2 = this.this$0.TAG;
                if (mediaApiResponse != null) {
                    num = new Integer(data.length);
                }
                return new Integer(Log.d(str2, "adjustPlaylistTracksIfNeeded() IO PLAYLISTS COMPLETE trackCount: " + num));
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistViews$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {750}, m24906m = "adjustPlaylistViews")
    public static final class C132371 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132371(Continuation<? super C132371> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustPlaylistViews(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {1165, 1210}, m24906m = "adjustRecommendationModuleIfNeeded")
    public static final class C132381 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public C132381(Continuation<? super C132381> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustRecommendationModuleIfNeeded(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C132392 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C132392(Continuation<? super C132392> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiRepositoryImpl.this.new C132392(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132392) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            MediaApiRepositoryImpl.this.cache.mo16862b().clear();
            MediaApiRepositoryImpl.this.cache.mo16863c().clear();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.secondarySubtitle, C13449BR.seekBarHorizontalPadding}, m24906m = "getCatalogResponse")
    public static final class C132401 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132401(Continuation<? super C132401> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getCatalogResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {1389, 1402, 1415, 1418}, m24906m = "invokeSuspend")
    public static final class C132411 extends AbstractC18781i implements InterfaceC21237p<InterfaceC9139I<MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $ids;
        final /* synthetic */ Map<String, String> $queryParams;
        final /* synthetic */ String $type;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132411(List<String> list, MediaApiRepositoryImpl mediaApiRepositoryImpl, String str, Map<String, String> map, Continuation<? super C132411> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = mediaApiRepositoryImpl;
            this.$type = str;
            this.$queryParams = map;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132411 c132411 = new C132411(this.$ids, this.this$0, this.$type, this.$queryParams, continuation);
            c132411.L$0 = obj;
            return c132411;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9139I<MediaApiResponse> interfaceC9139I, Continuation<? super Unit> continuation) {
            return ((C132411) create(interfaceC9139I, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0124  */
        /* JADX WARN: Code duplicated, block: B:44:0x013f  */
        /* JADX WARN: Code duplicated, block: B:47:0x0149  */
        /* JADX WARN: Code duplicated, block: B:51:0x0153 A[LOOP:1: B:50:0x0151->B:51:0x0153, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:53:0x015d  */
        /* JADX WARN: Code duplicated, block: B:57:0x0167 A[LOOP:2: B:56:0x0165->B:57:0x0167, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x0193 A[PHI: r2 r15
          0x0193: PHI (r2v11 p9.c) = (r2v10 p9.c), (r2v17 p9.c) binds: [B:59:0x0190, B:11:0x0029] A[DONT_GENERATE, DONT_INLINE]
          0x0193: PHI (r15v16 com.apple.android.music.mediaapi.repository.MediaApiResponse) = 
          (r15v15 com.apple.android.music.mediaapi.repository.MediaApiResponse)
          (r15v19 com.apple.android.music.mediaapi.repository.MediaApiResponse)
         binds: [B:59:0x0190, B:11:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:64:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:68:0x01b2 A[LOOP:0: B:66:0x01ac->B:68:0x01b2, LOOP_END] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC9139I interfaceC9139I;
            MediaApiResponse mediaApiResponseM1144b;
            InterfaceC21536c interfaceC21536c;
            List list;
            InterfaceC9139I interfaceC9139I2;
            List list2;
            MediaApiResponse mediaApiResponse;
            ArrayList arrayList;
            MediaApiResponse mediaApiResponse2;
            MediaEntity[] data;
            int i10;
            MediaEntity[] data2;
            int i11;
            MediaApiRepositoryImpl mediaApiRepositoryImpl;
            MediaApiResponse mediaApiResponse3;
            InterfaceC21536c interfaceC21536c2;
            Iterator it;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.label;
            if (i12 != 0) {
                if (i12 == 1) {
                    mediaApiResponseM1144b = (MediaApiResponse) this.L$3;
                    interfaceC21536c = (InterfaceC21536c) this.L$2;
                    List list3 = (List) this.L$1;
                    interfaceC9139I = (InterfaceC9139I) this.L$0;
                    C8541r.m11034b(obj);
                    list2 = list3;
                } else {
                    if (i12 == 2) {
                        mediaApiResponseM1144b = (MediaApiResponse) this.L$2;
                        interfaceC21536c = (InterfaceC21536c) this.L$1;
                        interfaceC9139I2 = (InterfaceC9139I) this.L$0;
                        C8541r.m11034b(obj);
                        mediaApiResponse = (MediaApiResponse) obj;
                        arrayList = new ArrayList();
                        if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
                            for (MediaEntity mediaEntity : data2) {
                                arrayList.add(mediaEntity);
                            }
                        }
                        if (mediaApiResponseM1144b != null && (data = mediaApiResponseM1144b.getData()) != null) {
                            for (MediaEntity mediaEntity2 : data) {
                                arrayList.add(mediaEntity2);
                            }
                        }
                        mediaApiResponse2 = new MediaApiResponse();
                        mediaApiResponse2.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
                        String unused = this.this$0.TAG;
                        this.L$0 = interfaceC21536c;
                        this.L$1 = mediaApiResponse;
                        this.L$2 = null;
                        this.label = 3;
                        if (interfaceC9139I2.emit(mediaApiResponse2, this) != enumC18475a) {
                            mediaApiRepositoryImpl = this.this$0;
                            this.L$0 = interfaceC21536c;
                            this.L$1 = mediaApiResponse;
                            this.label = 4;
                            if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != enumC18475a) {
                                mediaApiResponse3 = mediaApiResponse;
                                interfaceC21536c2 = interfaceC21536c;
                            }
                        }
                        return enumC18475a;
                    }
                    if (i12 == 3) {
                        MediaApiResponse mediaApiResponse4 = (MediaApiResponse) this.L$1;
                        interfaceC21536c = (InterfaceC21536c) this.L$0;
                        C8541r.m11034b(obj);
                        mediaApiResponse = mediaApiResponse4;
                        mediaApiRepositoryImpl = this.this$0;
                        this.L$0 = interfaceC21536c;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                        if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != enumC18475a) {
                            mediaApiResponse3 = mediaApiResponse;
                            interfaceC21536c2 = interfaceC21536c;
                        }
                        return enumC18475a;
                    }
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiResponse3 = (MediaApiResponse) this.L$1;
                    interfaceC21536c2 = (InterfaceC21536c) this.L$0;
                    C8541r.m11034b(obj);
                }
                it = C0584G.m1161s(mediaApiResponse3).iterator();
                while (it.hasNext()) {
                    interfaceC21536c2.mo28226a((C21534a) it.next());
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC9139I = (InterfaceC9139I) this.L$0;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = this.$ids.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) it2.next());
            }
            InterfaceC21536c interfaceC21536cMo16862b = this.this$0.cache.mo16862b();
            String unused2 = this.this$0.TAG;
            arrayList2.size();
            mediaApiResponseM1144b = C0584G.m1144b(interfaceC21536cMo16862b.mo28229d(this.$type, this.$ids));
            if (mediaApiResponseM1144b != null) {
                String unused3 = this.this$0.TAG;
                MediaEntity[] data3 = mediaApiResponseM1144b.getData();
                if (data3 != null) {
                    new Integer(data3.length);
                }
                MediaEntity[] data4 = mediaApiResponseM1144b.getData();
                if (data4 == null || data4.length != arrayList2.size()) {
                    MediaEntity[] data5 = mediaApiResponseM1144b.getData();
                    if (data5 != null) {
                        for (MediaEntity mediaEntity3 : data5) {
                            C19968J.m26503a(arrayList2).remove(mediaEntity3.getId());
                        }
                    }
                    C4060K.m6151c(Log.d(this.this$0.TAG, "getEntities() missing " + arrayList2.size() + " ids"));
                } else {
                    String unused4 = this.this$0.TAG;
                    this.L$0 = interfaceC9139I;
                    this.L$1 = arrayList2;
                    this.L$2 = interfaceC21536cMo16862b;
                    this.L$3 = mediaApiResponseM1144b;
                    this.label = 1;
                    if (interfaceC9139I.emit(mediaApiResponseM1144b, this) != enumC18475a) {
                        interfaceC21536c = interfaceC21536cMo16862b;
                        list2 = arrayList2;
                    }
                }
                return enumC18475a;
            }
            interfaceC21536c = interfaceC21536cMo16862b;
            list = arrayList2;
            if (!list.isEmpty()) {
                InterfaceC24474a mediaApi = this.this$0.getMediaApi();
                String str = this.$type;
                Map<String, String> map = this.$queryParams;
                this.L$0 = interfaceC9139I;
                this.L$1 = interfaceC21536c;
                this.L$2 = mediaApiResponseM1144b;
                this.L$3 = null;
                this.label = 2;
                obj = mediaApi.mo30573H(str, list, map, this);
                if (obj != enumC18475a) {
                    interfaceC9139I2 = interfaceC9139I;
                    mediaApiResponse = (MediaApiResponse) obj;
                    arrayList = new ArrayList();
                    if (mediaApiResponse != null) {
                        while (i11 < r10) {
                            arrayList.add(mediaEntity);
                        }
                    }
                    if (mediaApiResponseM1144b != null) {
                        while (i10 < r9) {
                            arrayList.add(mediaEntity2);
                        }
                    }
                    mediaApiResponse2 = new MediaApiResponse();
                    mediaApiResponse2.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
                    String unused5 = this.this$0.TAG;
                    this.L$0 = interfaceC21536c;
                    this.L$1 = mediaApiResponse;
                    this.L$2 = null;
                    this.label = 3;
                    if (interfaceC9139I2.emit(mediaApiResponse2, this) != enumC18475a) {
                        mediaApiRepositoryImpl = this.this$0;
                        this.L$0 = interfaceC21536c;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                        if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != enumC18475a) {
                            mediaApiResponse3 = mediaApiResponse;
                            interfaceC21536c2 = interfaceC21536c;
                            it = C0584G.m1161s(mediaApiResponse3).iterator();
                            while (it.hasNext()) {
                                interfaceC21536c2.mo28226a((C21534a) it.next());
                            }
                        }
                    }
                }
                return enumC18475a;
            }
            return Unit.f64582a;
            list2.clear();
            list = list2;
            if (!list.isEmpty()) {
                InterfaceC24474a mediaApi2 = this.this$0.getMediaApi();
                String str2 = this.$type;
                Map<String, String> map2 = this.$queryParams;
                this.L$0 = interfaceC9139I;
                this.L$1 = interfaceC21536c;
                this.L$2 = mediaApiResponseM1144b;
                this.L$3 = null;
                this.label = 2;
                obj = mediaApi2.mo30573H(str2, list, map2, this);
                if (obj != enumC18475a) {
                    interfaceC9139I2 = interfaceC9139I;
                    mediaApiResponse = (MediaApiResponse) obj;
                    arrayList = new ArrayList();
                    if (mediaApiResponse != null) {
                        while (i11 < r10) {
                            arrayList.add(mediaEntity);
                        }
                    }
                    if (mediaApiResponseM1144b != null) {
                        while (i10 < r9) {
                            arrayList.add(mediaEntity2);
                        }
                    }
                    mediaApiResponse2 = new MediaApiResponse();
                    mediaApiResponse2.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
                    String unused6 = this.this$0.TAG;
                    this.L$0 = interfaceC21536c;
                    this.L$1 = mediaApiResponse;
                    this.L$2 = null;
                    this.label = 3;
                    if (interfaceC9139I2.emit(mediaApiResponse2, this) != enumC18475a) {
                        mediaApiRepositoryImpl = this.this$0;
                        this.L$0 = interfaceC21536c;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                        if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != enumC18475a) {
                            mediaApiResponse3 = mediaApiResponse;
                            interfaceC21536c2 = interfaceC21536c;
                            it = C0584G.m1161s(mediaApiResponse3).iterator();
                            while (it.hasNext()) {
                                interfaceC21536c2.mo28226a((C21534a) it.next());
                            }
                        }
                    }
                }
                return enumC18475a;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntitiesWithIds$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.inviter_email_id, C13449BR.isAvailable, C13449BR.isDarkArtwork, C13449BR.isDescriptionVisible}, m24906m = "getEntitiesWithIds")
    public static final class C132421 extends AbstractC18775c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132421(Continuation<? super C132421> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getEntitiesWithIds(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {1345, 1353, 1356, 1359}, m24906m = "invokeSuspend")
    public static final class C132431 extends AbstractC18781i implements InterfaceC21237p<InterfaceC9139I<MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ Map<String, String> $queryParams;
        final /* synthetic */ String $type;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132431(String str, String str2, Map<String, String> map, Continuation<? super C132431> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$type = str2;
            this.$queryParams = map;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132431 c132431 = MediaApiRepositoryImpl.this.new C132431(this.$id, this.$type, this.$queryParams, continuation);
            c132431.L$0 = obj;
            return c132431;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9139I<MediaApiResponse> interfaceC9139I, Continuation<? super Unit> continuation) {
            return ((C132431) create(interfaceC9139I, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e8  */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00f5, code lost:
        
            if (r2.trimCacheIfNeeded(r15) == r6) goto L40;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC9139I interfaceC9139I;
            InterfaceC21536c interfaceC21536cMo16862b;
            MediaApiResponse mediaApiResponseM1144b;
            int i10;
            Object objMo30608f;
            InterfaceC9139I interfaceC9139I2;
            MediaApiResponse mediaApiResponse;
            InterfaceC21536c interfaceC21536c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            boolean z10 = false;
            int i12 = 1;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC9139I = (InterfaceC9139I) this.L$0;
                interfaceC21536cMo16862b = MediaApiRepositoryImpl.this.cache.mo16862b();
                mediaApiResponseM1144b = C0584G.m1144b(C0354c.m568l(interfaceC21536cMo16862b.mo28230e(this.$queryParams.hashCode(), this.$id, this.$type)));
                if (mediaApiResponseM1144b == null) {
                    if (!z10 || i12 != 0) {
                        InterfaceC24474a mediaApi = MediaApiRepositoryImpl.this.getMediaApi();
                        String str = this.$type;
                        String str2 = this.$id;
                        Map<String, String> map = this.$queryParams;
                        this.L$0 = interfaceC9139I;
                        this.L$1 = interfaceC21536cMo16862b;
                        this.L$2 = null;
                        this.label = 2;
                        objMo30608f = mediaApi.mo30608f(str, str2, "", map, this);
                        if (objMo30608f != enumC18475a) {
                            interfaceC9139I2 = interfaceC9139I;
                            mediaApiResponse = (MediaApiResponse) objMo30608f;
                            String unused = MediaApiRepositoryImpl.this.TAG;
                            this.L$0 = interfaceC21536cMo16862b;
                            this.L$1 = mediaApiResponse;
                            this.label = 3;
                            if (interfaceC9139I2.emit(mediaApiResponse, this) != enumC18475a) {
                                interfaceC21536c = interfaceC21536cMo16862b;
                                MediaApiRepositoryImpl mediaApiRepositoryImpl = MediaApiRepositoryImpl.this;
                                this.L$0 = interfaceC21536c;
                                this.L$1 = mediaApiResponse;
                                this.label = 4;
                            }
                        }
                    }
                    return Unit.f64582a;
                }
                String unused2 = MediaApiRepositoryImpl.this.TAG;
                this.L$0 = interfaceC9139I;
                this.L$1 = interfaceC21536cMo16862b;
                this.L$2 = mediaApiResponseM1144b;
                this.I$0 = 0;
                this.label = 1;
                if (interfaceC9139I.emit(mediaApiResponseM1144b, this) != enumC18475a) {
                    i10 = 0;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                i10 = this.I$0;
                mediaApiResponseM1144b = (MediaApiResponse) this.L$2;
                interfaceC21536cMo16862b = (InterfaceC21536c) this.L$1;
                interfaceC9139I = (InterfaceC9139I) this.L$0;
                C8541r.m11034b(obj);
            } else {
                if (i11 == 2) {
                    InterfaceC21536c interfaceC21536c2 = (InterfaceC21536c) this.L$1;
                    interfaceC9139I2 = (InterfaceC9139I) this.L$0;
                    C8541r.m11034b(obj);
                    interfaceC21536cMo16862b = interfaceC21536c2;
                    objMo30608f = obj;
                    mediaApiResponse = (MediaApiResponse) objMo30608f;
                    String unused3 = MediaApiRepositoryImpl.this.TAG;
                    this.L$0 = interfaceC21536cMo16862b;
                    this.L$1 = mediaApiResponse;
                    this.label = 3;
                    if (interfaceC9139I2.emit(mediaApiResponse, this) != enumC18475a) {
                        interfaceC21536c = interfaceC21536cMo16862b;
                        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = MediaApiRepositoryImpl.this;
                        this.L$0 = interfaceC21536c;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                    }
                    return enumC18475a;
                }
                if (i11 == 3) {
                    mediaApiResponse = (MediaApiResponse) this.L$1;
                    interfaceC21536c = (InterfaceC21536c) this.L$0;
                    C8541r.m11034b(obj);
                    MediaApiRepositoryImpl mediaApiRepositoryImpl3 = MediaApiRepositoryImpl.this;
                    this.L$0 = interfaceC21536c;
                    this.L$1 = mediaApiResponse;
                    this.label = 4;
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiResponse = (MediaApiResponse) this.L$1;
                    interfaceC21536c = (InterfaceC21536c) this.L$0;
                    C8541r.m11034b(obj);
                }
            }
            Iterator it = C0584G.m1161s(mediaApiResponse).iterator();
            while (it.hasNext()) {
                interfaceC21536c.mo28226a((C21534a) it.next());
            }
            return Unit.f64582a;
            Long expiration = mediaApiResponseM1144b.getExpiration();
            z10 = (expiration != null ? expiration.longValue() : 0L) < C0584G.m1147e();
            i12 = i10;
            if (!z10) {
            }
            InterfaceC24474a mediaApi2 = MediaApiRepositoryImpl.this.getMediaApi();
            String str3 = this.$type;
            String str4 = this.$id;
            Map<String, String> map2 = this.$queryParams;
            this.L$0 = interfaceC9139I;
            this.L$1 = interfaceC21536cMo16862b;
            this.L$2 = null;
            this.label = 2;
            objMo30608f = mediaApi2.mo30608f(str3, str4, "", map2, this);
            if (objMo30608f != enumC18475a) {
                interfaceC9139I2 = interfaceC9139I;
                mediaApiResponse = (MediaApiResponse) objMo30608f;
                String unused4 = MediaApiRepositoryImpl.this.TAG;
                this.L$0 = interfaceC21536cMo16862b;
                this.L$1 = mediaApiResponse;
                this.label = 3;
                if (interfaceC9139I2.emit(mediaApiResponse, this) != enumC18475a) {
                    interfaceC21536c = interfaceC21536cMo16862b;
                    MediaApiRepositoryImpl mediaApiRepositoryImpl4 = MediaApiRepositoryImpl.this;
                    this.L$0 = interfaceC21536c;
                    this.L$1 = mediaApiResponse;
                    this.label = 4;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getGroupResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.heroOverlayDesc, C13449BR.hideDivider, C13449BR.hideSchedule, C13449BR.highlightScale, C13449BR.horizontalMarginOverride, C13449BR.icon}, m24906m = "getGroupResponse")
    public static final class C132441 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132441(Continuation<? super C132441> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getGroupResponse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getLocalCacheResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.reaction, 355, C13449BR.retryClickListener}, m24906m = "getLocalCacheResponse")
    public static final class C132451 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132451(Continuation<? super C132451> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getLocalCacheResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getMediaLibraryResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.popular}, m24906m = "getMediaLibraryResponse")
    public static final class C132461 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C132461(Continuation<? super C132461> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getMediaLibraryResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$performQuery$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.isPlaying, C13449BR.isPronunciationRtl, C13449BR.isSelectAllChecked, C13449BR.isTitleVisible, C13449BR.likeState, C13449BR.likeEnabled, C13449BR.maskShapeAppearanceOverlayResource, C13449BR.moduleFcKind, C13449BR.networkBadgeUrl, C13449BR.normalScale, C13449BR.normalScale, C13449BR.onClickListener, 316, 320}, m24906m = "performQuery")
    public static final class C132471 extends AbstractC18775c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C132471(Continuation<? super C132471> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.performQuery(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryCatalogRecommendations$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {604, 607, 610, 614}, m24906m = "queryCatalogRecommendations")
    public static final class C132481 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C132481(Continuation<? super C132481> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryCatalogRecommendations(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {138, C13449BR.footnote, C13449BR.hasArtistLink}, m24906m = "invokeSuspend")
    public static final class C132491 extends AbstractC18781i implements InterfaceC21237p<InterfaceC9139I<MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiQueryCmd $queryCmd;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.forceLyricsButtonEnabled}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC9139I<MediaApiResponse> $$this$liveData;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InterfaceC9139I<MediaApiResponse> interfaceC9139I, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$liveData = interfaceC9139I;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$liveData, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) this.L$0;
                    InterfaceC9139I<MediaApiResponse> interfaceC9139I = this.$$this$liveData;
                    this.label = 1;
                    if (interfaceC9139I.emit(mediaApiResponse, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132491(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super C132491> continuation) {
            super(2, continuation);
            this.$queryCmd = mediaApiQueryCmd;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132491 c132491 = MediaApiRepositoryImpl.this.new C132491(this.$queryCmd, continuation);
            c132491.L$0 = obj;
            return c132491;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9139I<MediaApiResponse> interfaceC9139I, Continuation<? super Unit> continuation) {
            return ((C132491) create(interfaceC9139I, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
        
            if (r1.emit(null, r7) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        
            if (r7 == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
        
            if (r1.emit(null, r7) == r0) goto L31;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.I] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v9 */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r10 = this.label;
            try {
                if (r10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC9139I interfaceC9139I = (InterfaceC9139I) this.L$0;
                    String unused = MediaApiRepositoryImpl.this.TAG;
                    Set<Integer> sources = this.$queryCmd.getSources();
                    this.$queryCmd.getForceRefresh();
                    MediaEntity mediaEntity = this.$queryCmd.getMediaEntity();
                    if (mediaEntity != null) {
                        mediaEntity.getId();
                    }
                    Objects.toString(sources);
                    if (this.$queryCmd.getMediaEntity() != null || this.$queryCmd.isCustomPath()) {
                        MediaApiRepositoryImpl mediaApiRepositoryImpl = MediaApiRepositoryImpl.this;
                        MediaApiQueryCmd mediaApiQueryCmd = this.$queryCmd;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(interfaceC9139I, null);
                        this.L$0 = interfaceC9139I;
                        this.label = 2;
                        Object objPerformQuery = mediaApiRepositoryImpl.performQuery(mediaApiQueryCmd, anonymousClass1, this);
                        r10 = interfaceC9139I;
                        this = objPerformQuery;
                    } else {
                        String unused2 = MediaApiRepositoryImpl.this.TAG;
                        this.label = 1;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                }
                if (r10 == 2) {
                    InterfaceC9139I interfaceC9139I2 = (InterfaceC9139I) this.L$0;
                    C8541r.m11034b(obj);
                    r10 = interfaceC9139I2;
                    this = this;
                } else {
                    if (r10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (Exception unused3) {
                C4130u0.m6265i(this.getContext());
                String unused4 = MediaApiRepositoryImpl.this.TAG;
                this.L$0 = null;
                this.label = 3;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityLibraryMetadata$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {1310}, m24906m = "queryEntityLibraryMetadata")
    public static final class C132501 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132501(Continuation<? super C132501> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryEntityLibraryMetadata(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {224, C13449BR.isGreyedOut}, m24906m = "invokeSuspend")
    public static final class C132511 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiQueryCmd $queryCmd;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.isGroup}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC4866h<MediaApiResponse> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$flow = interfaceC4866h;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) this.L$0;
                    InterfaceC4866h<MediaApiResponse> interfaceC4866h = this.$$this$flow;
                    this.label = 1;
                    if (interfaceC4866h.emit(mediaApiResponse, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132511(MediaApiQueryCmd mediaApiQueryCmd, MediaApiRepositoryImpl mediaApiRepositoryImpl, Continuation<? super C132511> continuation) {
            super(2, continuation);
            this.$queryCmd = mediaApiQueryCmd;
            this.this$0 = mediaApiRepositoryImpl;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132511 c132511 = new C132511(this.$queryCmd, this.this$0, continuation);
            c132511.L$0 = obj;
            return c132511;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C132511) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
        
            if (r7.emit(null, r6) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        
            if (r1.performQuery(r3, r5, r6) == r0) goto L21;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.L$0;
            if (this.$queryCmd.getMediaEntity() != null || this.$queryCmd.isCustomPath()) {
                MediaApiRepositoryImpl mediaApiRepositoryImpl = this.this$0;
                MediaApiQueryCmd mediaApiQueryCmd = this.$queryCmd;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(interfaceC4866h, null);
                this.label = 2;
            } else {
                String unused = this.this$0.TAG;
                this.label = 1;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "e", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {C13449BR.isLive}, m24906m = "invokeSuspend")
    public static final class C132522 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super MediaApiResponse>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C132522(Continuation<? super C132522> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            C132522 c132522 = MediaApiRepositoryImpl.this.new C132522(continuation);
            c132522.L$0 = interfaceC4866h;
            c132522.L$1 = th2;
            return c132522.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.L$0;
                String unused = MediaApiRepositoryImpl.this.TAG;
                this.L$0 = null;
                this.label = 1;
                if (interfaceC4866h.emit(null, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCache$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {502, 515}, m24906m = "queryFromCache")
    public static final class C132531 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132531(Continuation<? super C132531> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryFromCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCatalog$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {559, 577, 581, 584}, m24906m = "queryFromCatalog")
    public static final class C132541 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132541(Continuation<? super C132541> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryFromCatalog(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromMediaLibrary$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {389, C13449BR.softKeyboardHeight, C13449BR.subTitle, C13449BR.symbolImageRes, C13449BR.thumbnailBGColor}, m24906m = "queryFromMediaLibrary")
    public static final class C132551 extends AbstractC18775c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C132551(Continuation<? super C132551> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryFromMediaLibrary(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryLibraryEntityMetadata$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {480}, m24906m = "queryLibraryEntityMetadata")
    public static final class C132561 extends AbstractC18775c {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C132561(Continuation<? super C132561> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C132572 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {
        final /* synthetic */ Recommendation $recommendation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132572(Recommendation recommendation, Continuation<? super C132572> continuation) {
            super(2, continuation);
            this.$recommendation = recommendation;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiRepositoryImpl.this.new C132572(this.$recommendation, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
            return ((C132572) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            String unused = MediaApiRepositoryImpl.this.TAG;
            this.$recommendation.getId();
            this.$recommendation.getParentId();
            InterfaceC21544k interfaceC21544kMo16863c = MediaApiRepositoryImpl.this.cache.mo16863c();
            if (this.$recommendation.useParentId()) {
                String parentId = this.$recommendation.getParentId();
                C19981l.m26522d(parentId);
                return C0584G.m1160r(interfaceC21544kMo16863c.mo28235b(parentId));
            }
            String id2 = this.$recommendation.getId();
            if (id2 == null) {
                id2 = "";
            }
            String parentId2 = this.$recommendation.getParentId();
            return C0584G.m1160r(C0354c.m568l(interfaceC21544kMo16863c.mo28236c(id2, parentId2 != null ? parentId2 : "")));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {630}, m24906m = "invokeSuspend")
    public static final class C132582 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiResponse>, Object> {
        final /* synthetic */ Recommendation $recommendation;
        final /* synthetic */ Map<String, String> $urlQueryParams;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132582(Map<String, String> map, MediaApiRepositoryImpl mediaApiRepositoryImpl, Recommendation recommendation, Continuation<? super C132582> continuation) {
            super(2, continuation);
            this.$urlQueryParams = map;
            this.this$0 = mediaApiRepositoryImpl;
            this.$recommendation = recommendation;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C132582(this.$urlQueryParams, this.this$0, this.$recommendation, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiResponse> continuation) {
            return ((C132582) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.$urlQueryParams.put("action", "refresh");
                InterfaceC24474a mediaApi = this.this$0.getMediaApi();
                String id2 = this.$recommendation.getId();
                C19981l.m26522d(id2);
                Map<String, String> map = this.$urlQueryParams;
                this.label = 1;
                obj = mediaApi.mo30587P(this, id2, map);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = null;
            MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
            if (data2 != null && data2.length != 0) {
                InterfaceC21544k interfaceC21544kMo16863c = this.this$0.cache.mo16863c();
                String id3 = this.$recommendation.getId();
                C19981l.m26522d(id3);
                String parentId = this.$recommendation.getParentId();
                C19981l.m26522d(parentId);
                C21535b c21535bMo28236c = interfaceC21544kMo16863c.mo28236c(id3, parentId);
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    mediaEntity = data[0];
                }
                C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation");
                ((Recommendation) mediaEntity).setIndex(c21535bMo28236c != null ? new Integer(c21535bMo28236c.f69856d) : new Integer(0));
                String unused = this.this$0.TAG;
                this.$recommendation.getId();
                this.$recommendation.getParentId();
                if (c21535bMo28236c != null) {
                    new Integer(c21535bMo28236c.f69856d);
                }
                String id4 = this.$recommendation.getId();
                C19981l.m26522d(id4);
                interfaceC21544kMo16863c.mo28234a(id4);
            }
            return mediaApiResponse;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", m24904f = "MediaApiRepositoryImpl.kt", m24905l = {113, 114}, m24906m = "reset")
    public static final class C132591 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132591(Continuation<? super C132591> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.reset(this);
        }
    }

    public MediaApiRepositoryImpl(InterfaceC24474a mediaApi, MediaApiCache cache, int i10, InterfaceC23130a errorReporter) {
        C19981l.m26525g(mediaApi, "mediaApi");
        C19981l.m26525g(cache, "cache");
        C19981l.m26525g(errorReporter, "errorReporter");
        this.mediaApi = mediaApi;
        this.cache = cache;
        this.maxCacheSizeInBytes = i10;
        this.errorReporter = errorReporter;
        this.TAG = "MediaApiRepo";
        this.kEvictionSizeInBytes = (int) (((double) i10) * 0.25d);
        this.recommendationsCacheDispatcher = C1727r.m2958h("CachedRecommendations");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addRecommendationsToCache(MediaApiQueryCmd mediaApiQueryCmd, List<C21535b> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objM6224f = C4101g.m6224f(this.recommendationsCacheDispatcher, new C132292(mediaApiQueryCmd, list, null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x0161 A[Catch: SQLiteFullException -> 0x004e, Exception -> 0x016e, TryCatch #0 {Exception -> 0x016e, blocks: (B:17:0x0049, B:82:0x0158, B:84:0x0161, B:22:0x005d, B:38:0x008e, B:40:0x0094, B:42:0x00a5, B:44:0x00ad, B:47:0x00b5, B:49:0x00bb, B:52:0x00c3, B:54:0x00d3, B:56:0x00d7, B:58:0x00dc, B:60:0x00e0, B:62:0x00e5, B:64:0x00ea, B:67:0x00f2, B:70:0x0102, B:72:0x0118, B:69:0x00f8, B:73:0x011c, B:74:0x013a, B:75:0x0140, B:77:0x0146, B:28:0x006d, B:31:0x0075, B:34:0x007a, B:85:0x016b), top: B:96:0x0028 }] */
    public final Object addToCache(MediaApiResponse mediaApiResponse, MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super Unit> continuation) {
        C132301 c132301;
        MediaApiRepositoryImpl mediaApiRepositoryImpl;
        MediaApiQueryCmd mediaApiQueryCmd2;
        List<C21534a> list;
        String type;
        List<C21534a> list2;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = this;
        MediaApiResponse mediaApiResponse2 = mediaApiResponse;
        if (continuation instanceof C132301) {
            c132301 = (C132301) continuation;
            int i10 = c132301.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132301.label = i10 - Integer.MIN_VALUE;
            } else {
                c132301 = mediaApiRepositoryImpl2.new C132301(continuation);
            }
        } else {
            c132301 = mediaApiRepositoryImpl2.new C132301(continuation);
        }
        Object obj = c132301.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132301.label;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    MediaEntity[] data = mediaApiResponse2 != null ? mediaApiResponse2.getData() : null;
                    if (data != null && data.length != 0) {
                        c132301.L$0 = mediaApiRepositoryImpl2;
                        c132301.L$1 = mediaApiResponse2;
                        mediaApiQueryCmd2 = mediaApiQueryCmd;
                        c132301.L$2 = mediaApiQueryCmd2;
                        c132301.label = 1;
                        if (mediaApiRepositoryImpl2.trimCacheIfNeeded(c132301) == enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    return Unit.f64582a;
                }
                if (i11 == 1) {
                    MediaApiQueryCmd mediaApiQueryCmd3 = (MediaApiQueryCmd) c132301.L$2;
                    MediaApiResponse mediaApiResponse3 = (MediaApiResponse) c132301.L$1;
                    MediaApiRepositoryImpl mediaApiRepositoryImpl3 = (MediaApiRepositoryImpl) c132301.L$0;
                    try {
                        C8541r.m11034b(obj);
                        mediaApiQueryCmd2 = mediaApiQueryCmd3;
                        mediaApiResponse2 = mediaApiResponse3;
                        mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                    } catch (SQLiteFullException e10) {
                        e = e10;
                        mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                        e.printStackTrace();
                        c132301.L$0 = mediaApiRepositoryImpl2;
                        c132301.L$1 = null;
                        c132301.L$2 = null;
                        c132301.label = 3;
                        if (mediaApiRepositoryImpl2.clearRecommendationsCache(c132301) != enumC18475a) {
                            mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
                            mediaApiRepositoryImpl.cache.mo16862b().clear();
                            return Unit.f64582a;
                        }
                    }
                } else {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132301.L$0;
                        C8541r.m11034b(obj);
                        mediaApiRepositoryImpl.cache.mo16862b().clear();
                        return Unit.f64582a;
                    }
                    List<C21534a> list3 = (List) c132301.L$1;
                    mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c132301.L$0;
                    C8541r.m11034b(obj);
                    list = list3;
                }
                list2 = list;
                if (!list2.isEmpty()) {
                    mediaApiRepositoryImpl2.cache.mo16862b().mo28231f(list2);
                }
                return Unit.f64582a;
                MediaEntity[] data2 = mediaApiResponse2 != null ? mediaApiResponse2.getData() : null;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                C19981l.m26522d(data2);
                for (MediaEntity mediaEntity : data2) {
                    String id2 = mediaEntity.getId();
                    if (id2 != null && id2.length() != 0 && (type = mediaEntity.getType()) != null && type.length() != 0) {
                        if (C19981l.m26521c(mediaEntity.getType(), Type.PERSONAL_RECOMMENDATIONS.getType())) {
                            Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
                            String str = mediaApiRepositoryImpl2.TAG;
                            if (recommendation != null) {
                                recommendation.getId();
                            }
                            if (recommendation != null) {
                                recommendation.getParentId();
                            }
                            Integer index = recommendation != null ? recommendation.getIndex() : null;
                            if (index == null || index.intValue() <= 0) {
                                index = new Integer(arrayList.size());
                            }
                            C21535b c21535bM1361d = C0747b.m1361d(mediaEntity, index.intValue(), mediaApiResponse2.getExpiration(), mediaApiResponse2.getMeta(), mediaApiQueryCmd2.getUrlQueryParams());
                            if (c21535bM1361d != null) {
                                arrayList.add(c21535bM1361d);
                            }
                        } else {
                            String str2 = mediaApiRepositoryImpl2.TAG;
                            mediaEntity.getType();
                            mediaEntity.getId();
                            Objects.toString(mediaApiQueryCmd2.getUrlQueryParams());
                            arrayList2.add(C0414e.m742k(mediaEntity, mediaApiResponse2.getExpiration(), mediaApiQueryCmd2.getUrlQueryParams()));
                        }
                    }
                }
                list2 = arrayList2;
                if (!arrayList.isEmpty()) {
                    c132301.L$0 = mediaApiRepositoryImpl2;
                    c132301.L$1 = arrayList2;
                    c132301.L$2 = null;
                    c132301.label = 2;
                    if (mediaApiRepositoryImpl2.addRecommendationsToCache(mediaApiQueryCmd2, arrayList, c132301) == enumC18475a) {
                        return enumC18475a;
                    }
                    list = arrayList2;
                    list2 = list;
                    if (!list2.isEmpty()) {
                        mediaApiRepositoryImpl2.cache.mo16862b().mo28231f(list2);
                    }
                } else if (!list2.isEmpty()) {
                    mediaApiRepositoryImpl2.cache.mo16862b().mo28231f(list2);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (SQLiteFullException e12) {
            e = e12;
        }
        return Unit.f64582a;
    }

    private final void addTrackCountToPlaylistIfNeeded(Playlist playlist, AbstractC10525l svQueryResults) {
        Relationship relationship;
        MediaEntity[] entities;
        Attributes attributes;
        if (playlist != null && (attributes = playlist.getAttributes()) != null) {
            attributes.setTrackCount(svQueryResults != null ? Integer.valueOf(svQueryResults.getItemCount()) : null);
        }
        LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsSmart()) {
            return;
        }
        Map<String, Relationship> relationships = playlist.getRelationships();
        long j10 = 0;
        if (relationships != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
            long j11 = 0;
            for (MediaEntity mediaEntity : entities) {
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
                if (itemLibraryAttributes != null) {
                    long assetAdamId = itemLibraryAttributes.getAssetAdamId();
                    Integer endPointType = itemLibraryAttributes.getEndPointType();
                    String id2 = (endPointType != null && endPointType.intValue() == 3) ? mediaEntity.getId() : null;
                    if (assetAdamId == 0 && id2 == null) {
                        j11++;
                    }
                }
            }
            j10 = j11;
        }
        Attributes attributes2 = playlist.getAttributes();
        if (attributes2 != null) {
            attributes2.getTrackCount();
        }
        LibraryAttributes libraryAttributes3 = playlist.getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes3 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes3 : null;
        if (playlistLibraryAttributes2 != null) {
            playlistLibraryAttributes2.setNonCollaborativeTracksCount(j10);
        }
    }

    private final void adjustAlbumLibraryAttributes(Album album) {
        Integer trackCount;
        LibraryAttributes libraryAttributes = album != null ? album.getLibraryAttributes() : null;
        if (libraryAttributes != null) {
            Attributes attributes = album.getAttributes();
            int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
            LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
            libraryAttributes.setInMyLibrary(iIntValue == (albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0));
            libraryAttributes.getInMyLibrary();
        }
    }

    private final void adjustAlbumRelationships(Album album) {
        boolean z10;
        Attributes attributes;
        String workName;
        Relationship relationship;
        Relationship relationship2;
        MediaEntity[] entities;
        Relationship relationship3;
        MediaEntity[] entities2;
        String workName2;
        String str;
        MediaEntity[] entities3 = null;
        String str2 = "";
        if ((album != null ? album.getLibraryAttributes() : null) != null) {
            Album album2 = album != null ? album : null;
            if (album2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Map<String, Relationship> relationships = album2.getRelationships();
                if (relationships != null && (relationship3 = relationships.get("tracks")) != null && (entities2 = relationship3.getEntities()) != null) {
                    for (MediaEntity mediaEntity : entities2) {
                        Attributes attributes2 = mediaEntity.getAttributes();
                        if (attributes2 == null || (workName2 = attributes2.getWorkName()) == null) {
                            workName2 = "";
                        }
                        if (workName2.length() > 0) {
                            if (linkedHashMap2.containsKey(workName2)) {
                                str = workName2;
                            } else {
                                Work work = new Work("");
                                String str3 = workName2;
                                str = str3;
                                work.setAttributes(new Attributes((String) null, (String) null, (Date) null, str3, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -9, -1, -1, -1, -1, 16777215, (C19976g) null));
                                linkedHashMap2.put(str, work);
                            }
                            if (!linkedHashMap.containsKey(str)) {
                                linkedHashMap.put(str, new ArrayList());
                            }
                            List list = (List) linkedHashMap.get(str);
                            if (list != null) {
                                list.add(mediaEntity);
                            }
                        }
                    }
                }
                if (!linkedHashMap2.isEmpty()) {
                    for (String str4 : linkedHashMap2.keySet()) {
                        Work work2 = (Work) linkedHashMap2.get(str4);
                        if (work2 != null) {
                            List list2 = (List) linkedHashMap.get(str4);
                            work2.setRelationships(C10055G.m14318o(new Pair("tracks", new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, list2 != null ? (MediaEntity[]) list2.toArray(new MediaEntity[0]) : null, (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 991, (C19976g) null))));
                        }
                    }
                    Map mapM14318o = C10055G.m14318o(new Pair(Relationship.WORKS_RELATIONSHIP_KEY, new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, (MediaEntity[]) linkedHashMap2.values().toArray(new MediaEntity[0]), (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 991, (C19976g) null)));
                    Map<String, Relationship> relationships2 = album2.getRelationships();
                    album2.setRelationships(relationships2 != null ? C10056H.m14327v(relationships2, mapM14318o) : null);
                }
            }
        }
        if (album != null) {
            Map<String, Relationship> relationships3 = album.getRelationships();
            boolean z11 = true;
            if (relationships3 == null || (relationship2 = relationships3.get("tracks")) == null || (entities = relationship2.getEntities()) == null) {
                z10 = z11;
                break;
            }
            int length = entities.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = z11;
                    break;
                }
                boolean zIsExplicit = entities[i10].isExplicit();
                z10 = !zIsExplicit;
                if (!zIsExplicit) {
                    break;
                }
                i10++;
                z11 = z10;
            }
            Attributes attributes3 = album.getAttributes();
            if (attributes3 != null) {
                attributes3.setHasCleanTracks(Boolean.valueOf(z10));
            }
            Map<String, Relationship> relationships4 = album.getRelationships();
            if (relationships4 != null && (relationship = relationships4.get("tracks")) != null) {
                entities3 = relationship.getEntities();
            }
            if (entities3 == null || entities3.length == 0) {
                return;
            }
            Attributes attributes4 = entities3[0].getAttributes();
            if (attributes4 != null && (workName = attributes4.getWorkName()) != null) {
                str2 = workName;
            }
            if (str2.length() <= 0 || (attributes = album.getAttributes()) == null) {
                return;
            }
            attributes.setClassicalAlbum(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a0 -> B:59:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c1 -> B:40:0x00c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00fc -> B:59:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00fe -> B:59:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0123 -> B:59:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0125 -> B:59:0x0128). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object adjustCatalogResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.adjustCatalogResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void adjustFeaturedArtistView(Playlist playlist) {
        Set setM14433R0;
        Set setM14433R1;
        Map<String, Relationship> views;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity[] mediaEntityArr = null;
        if (playlist == null || (relationships = playlist.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            setM14433R0 = C10087z.f36821a;
        } else {
            ArrayList arrayList = new ArrayList(entities.length);
            for (MediaEntity mediaEntity : entities) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                arrayList.add(itemLibraryAttributes != null ? itemLibraryAttributes.getArtistId() : null);
            }
            setM14433R0 = C10083v.m14433R0(arrayList);
        }
        Relationship relationship2 = (playlist == null || (views = playlist.getViews()) == null) ? null : views.get(Relationship.FEATURED_ARTISTS_RELATIONSHIP_KEY);
        MediaEntity[] entities2 = relationship2 != null ? relationship2.getEntities() : null;
        if (entities2 != null) {
            ArrayList arrayList2 = new ArrayList(entities2.length);
            for (MediaEntity mediaEntity2 : entities2) {
                arrayList2.add(mediaEntity2.getId());
            }
            setM14433R1 = C10083v.m14433R0(arrayList2);
        } else {
            setM14433R1 = null;
        }
        setM14433R0.size();
        if (setM14433R1 != null) {
            setM14433R1.size();
        }
        if (setM14433R0.isEmpty()) {
            if (relationship2 != null) {
                relationship2.setEntities(new MediaEntity[0]);
                return;
            }
            return;
        }
        Set setM14419F0 = setM14433R1 != null ? C10083v.m14419F0(setM14433R1, setM14433R0) : null;
        if (entities2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (MediaEntity mediaEntity3 : entities2) {
                if (setM14419F0 == null || !setM14419F0.contains(mediaEntity3.getId())) {
                    arrayList3.add(mediaEntity3);
                } else {
                    mediaEntity3.getId();
                    Attributes attributes = mediaEntity3.getAttributes();
                    if (attributes != null) {
                        attributes.getName();
                    }
                }
            }
            mediaEntityArr = (MediaEntity[]) arrayList3.toArray(new MediaEntity[0]);
        }
        if (relationship2 != null) {
            relationship2.setEntities(mediaEntityArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a7 -> B:52:0x0100). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f9 -> B:51:0x00fa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:42:0x00d5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object adjustLibraryResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r13, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r14) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.adjustLibraryResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008d -> B:40:0x00be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ab -> B:39:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x008f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object adjustMergedResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C132331
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C132331) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            int r10 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$3
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.Object r4 = r0.L$2
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r4
            java.lang.Object r5 = r0.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r6 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r6
            ai.C8541r.m11034b(r12)
            goto Lb0
        L3c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L44:
            ai.C8541r.m11034b(r12)
            if (r11 == 0) goto Lc1
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r11.getData()
            if (r12 == 0) goto Lc1
            int r2 = r12.length
            r4 = 0
            r9 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r9
        L56:
            if (r4 >= r10) goto Lc0
            r5 = r2[r4]
            r5.getType()
            java.lang.String r6 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r7 = r7.getType()
            boolean r7 = kotlin.jvm.internal.C19981l.m26521c(r6, r7)
            r8 = 0
            if (r7 == 0) goto L83
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r6 == 0) goto L76
            r7 = r5
            com.apple.android.music.mediaapi.models.Album r7 = (com.apple.android.music.mediaapi.models.Album) r7
            goto L77
        L76:
            r7 = r8
        L77:
            r11.adjustAlbumLibraryAttributes(r7)
            if (r6 == 0) goto L7f
            r8 = r5
            com.apple.android.music.mediaapi.models.Album r8 = (com.apple.android.music.mediaapi.models.Album) r8
        L7f:
            r11.adjustAlbumRelationships(r8)
            goto Lbe
        L83:
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r7 = r7.getType()
            boolean r6 = kotlin.jvm.internal.C19981l.m26521c(r6, r7)
            if (r6 == 0) goto Lbe
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r6 == 0) goto L96
            r8 = r5
            com.apple.android.music.mediaapi.models.Playlist r8 = (com.apple.android.music.mediaapi.models.Playlist) r8
        L96:
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r2
            r0.L$3 = r5
            r0.I$0 = r4
            r0.I$1 = r10
            r0.label = r3
            java.lang.Object r6 = r11.adjustPlaylistTracksIfNeeded(r8, r0)
            if (r6 != r1) goto Lab
            return r1
        Lab:
            r6 = r11
            r11 = r4
            r4 = r2
            r2 = r5
            r5 = r12
        Lb0:
            java.lang.String r12 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"
            kotlin.jvm.internal.C19981l.m26523e(r2, r12)
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            r6.adjustPlaylistViewsIfNeeded(r2)
            r2 = r4
            r12 = r5
            r4 = r11
            r11 = r6
        Lbe:
            int r4 = r4 + r3
            goto L56
        Lc0:
            return r12
        Lc1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.adjustMergedResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object adjustPlaylistItemsAssociations(Playlist playlist, Continuation<? super Unit> continuation) {
        C132341 c132341;
        Relationship relationship;
        AbstractC25927m abstractC25927mM32286e;
        Object objM32195c;
        MediaEntity[] entities;
        Map<String, Relationship> relationships;
        Attributes attributes;
        Attributes attributes2;
        String name;
        MediaEntity[] data;
        Map<String, Association> associations;
        Association association;
        Map<String, Association> associations2;
        Association association2;
        MediaEntity[] entities2;
        Map<String, Association> associations3;
        Map<String, Association> associations4;
        Meta meta;
        MediaEntity[] entities3;
        MediaEntity[] data2;
        Attributes attributes3;
        Map<String, Relationship> relationships2;
        if (continuation instanceof C132341) {
            c132341 = (C132341) continuation;
            int i10 = c132341.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132341.label = i10 - Integer.MIN_VALUE;
            } else {
                c132341 = new C132341(continuation);
            }
        } else {
            c132341 = new C132341(continuation);
        }
        Object obj = c132341.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132341.label;
        MediaEntity[] mediaEntityArr = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            boolean zEquals = (playlist == null || (attributes2 = playlist.getAttributes()) == null || (name = attributes2.getName()) == null) ? false : name.equals("Friends Mix");
            LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            boolean zIsCollaborative = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsCollaborative() : false;
            if (playlist != null) {
                playlist.getId();
            }
            if (playlist != null && (attributes = playlist.getAttributes()) != null) {
                attributes.getName();
            }
            if (zEquals || zIsCollaborative) {
                relationship = (playlist == null || (relationships = playlist.getRelationships()) == null) ? null : relationships.get("tracks");
                if (relationship != null && (entities = relationship.getEntities()) != null) {
                    for (MediaEntity mediaEntity : entities) {
                        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
                        Attributes attributes4 = mediaEntity.getAttributes();
                        if (attributes4 != null) {
                            attributes4.getName();
                        }
                        if (itemLibraryAttributes != null) {
                            new Integer(itemLibraryAttributes.getPositionInPlaylist());
                        }
                        if (itemLibraryAttributes != null) {
                            itemLibraryAttributes.getPlaylistItemPersistentId();
                        }
                    }
                }
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    ArrayList arrayListM1163u = C0584G.m1163u(playlist);
                    C3651d c3651d = arrayListM1163u != null ? (C3651d) C10083v.m14448d0(arrayListM1163u) : null;
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.mo15094r()) {
                        C3918f c3918f = new C3918f(new C3918f.a());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c3651d);
                        c3918f.m6012l(arrayList);
                        c3918f.f13341o = AbstractC3920h.b.REACTIONS_FROM_PLAYLIST;
                        abstractC25927mM32286e = C1297g.m2249u(c10503a.f38371g, c3918f, c10503a.f38368d, c10503a, c10503a.f38369e);
                    } else {
                        abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("queryItemsFromPlaylist error, state = " + c10503a.f38372h));
                    }
                } else {
                    abstractC25927mM32286e = null;
                }
                C11003m0 c11003m0 = new C11003m0(this, 1);
                c132341.L$0 = this;
                c132341.L$1 = playlist;
                c132341.L$2 = relationship;
                c132341.label = 1;
                objM32195c = C25772j.m32195c(abstractC25927mM32286e, c11003m0, c132341);
                if (objM32195c == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Relationship relationship2 = (Relationship) c132341.L$2;
        playlist = (Playlist) c132341.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132341.L$0;
        C8541r.m11034b(obj);
        relationship = relationship2;
        this = mediaApiRepositoryImpl;
        objM32195c = obj;
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32195c;
        if (abstractC10525l == null) {
            return Unit.f64582a;
        }
        try {
            MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, null, 6);
            abstractC10525l.release();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Relationship relationship3 = (playlist == null || (relationships2 = playlist.getRelationships()) == null) ? null : relationships2.get("tracks");
            MediaEntity[] entities4 = relationship3 != null ? relationship3.getEntities() : null;
            if (entities4 != null) {
                int length = entities4.length;
                int i12 = 0;
                int i13 = 0;
                while (i12 < length) {
                    int i14 = i13 + 1;
                    LibraryAttributes libraryAttributes3 = entities4[i12].getLibraryAttributes();
                    ItemLibraryAttributes itemLibraryAttributes2 = libraryAttributes3 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes3 : null;
                    if (itemLibraryAttributes2 != null && itemLibraryAttributes2.getPlaylistItemPersistentId() != null) {
                        Integer numValueOf = Integer.valueOf(i13);
                        Long playlistItemPersistentId = itemLibraryAttributes2.getPlaylistItemPersistentId();
                        C19981l.m26522d(playlistItemPersistentId);
                        linkedHashMap.put(playlistItemPersistentId, numValueOf);
                    }
                    i12++;
                    i13 = i14;
                }
            }
            String str = this.TAG;
            if (playlist != null) {
                playlist.getId();
            }
            if (playlist != null && (attributes3 = playlist.getAttributes()) != null) {
                attributes3.getName();
            }
            if (mediaApiResponseM1158p != null && (data2 = mediaApiResponseM1158p.getData()) != null) {
                new Integer(data2.length);
            }
            if (mediaApiResponseM1158p != null && (data = mediaApiResponseM1158p.getData()) != null) {
                for (MediaEntity mediaEntity2 : data) {
                    LibraryAttributes libraryAttributes4 = mediaEntity2.getLibraryAttributes();
                    ReactionsLibraryAttributes reactionsLibraryAttributes = libraryAttributes4 instanceof ReactionsLibraryAttributes ? (ReactionsLibraryAttributes) libraryAttributes4 : null;
                    Integer num = (Integer) linkedHashMap.get(reactionsLibraryAttributes != null ? new Long(reactionsLibraryAttributes.getPlaylistItemPersistentId()) : null);
                    MediaEntity mediaEntity3 = (relationship == null || (entities3 = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14363W(num != null ? num.intValue() : -1, entities3);
                    if (mediaEntity3 != null) {
                        Meta meta2 = mediaEntity3.getMeta();
                        if ((meta2 != null ? meta2.getAssociations() : null) == null && (meta = mediaEntity3.getMeta()) != null) {
                            meta.setAssociations(C10086y.f36820a);
                        }
                        Meta meta3 = mediaEntity3.getMeta();
                        if (((meta3 == null || (associations4 = meta3.getAssociations()) == null) ? null : associations4.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) {
                            Meta meta4 = mediaEntity3.getMeta();
                            LinkedHashMap linkedHashMap2 = (meta4 == null || (associations3 = meta4.getAssociations()) == null) ? new LinkedHashMap() : C10056H.m14321B(associations3);
                            linkedHashMap2.put(Association.REACTIONS_ASSOCIATION_KEY, new Association(mediaEntityArr, (Map) (objArr2 == true ? 1 : 0), 3, (C19976g) (objArr == true ? 1 : 0)));
                            Meta meta5 = mediaEntity3.getMeta();
                            if (meta5 != null) {
                                meta5.setAssociations(linkedHashMap2);
                            }
                        }
                        Meta meta6 = mediaEntity3.getMeta();
                        ArrayList arrayList2 = (meta6 == null || (associations2 = meta6.getAssociations()) == null || (association2 = associations2.get(Association.REACTIONS_ASSOCIATION_KEY)) == null || (entities2 = association2.getEntities()) == null) ? new ArrayList() : C10075n.m14382p0(entities2);
                        arrayList2.add(mediaEntity2);
                        Meta meta7 = mediaEntity3.getMeta();
                        if (meta7 != null && (associations = meta7.getAssociations()) != null && (association = associations.get(Association.REACTIONS_ASSOCIATION_KEY)) != null) {
                            association.setEntities((MediaEntity[]) arrayList2.toArray(new MediaEntity[0]));
                        }
                        if (reactionsLibraryAttributes != null) {
                            new Long(reactionsLibraryAttributes.getPlaylistItemPersistentId());
                        }
                        Attributes attributes5 = mediaEntity3.getAttributes();
                        if (attributes5 != null) {
                            attributes5.getName();
                        }
                        Attributes attributes6 = mediaEntity2.getAttributes();
                        if (attributes6 != null) {
                            attributes6.getName();
                        }
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if (attributes7 != null) {
                            attributes7.getReaction();
                        }
                        arrayList2.size();
                        if (reactionsLibraryAttributes != null) {
                            new Long(reactionsLibraryAttributes.getPlaylistItemPersistentId());
                        }
                        if (reactionsLibraryAttributes != null) {
                            reactionsLibraryAttributes.getPersonArtworkURL();
                        }
                    } else {
                        if (reactionsLibraryAttributes != null) {
                            new Long(reactionsLibraryAttributes.getPlaylistItemPersistentId());
                        }
                        Attributes attributes8 = mediaEntity2.getAttributes();
                        if (attributes8 != null) {
                            attributes8.getName();
                        }
                        Attributes attributes9 = mediaEntity2.getAttributes();
                        if (attributes9 != null) {
                            attributes9.getReaction();
                        }
                    }
                }
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            abstractC10525l.release();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10525l adjustPlaylistItemsAssociations$lambda$16(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        C19981l.m26525g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    private final void adjustPlaylistRelationships(Playlist playlist, AbstractC10525l svQueryResults) {
        Attributes attributes;
        Attributes attributes2;
        if (((playlist == null || (attributes2 = playlist.getAttributes()) == null) ? null : attributes2.getTrackCount()) == null) {
            addTrackCountToPlaylistIfNeeded(playlist, svQueryResults);
            if (playlist != null && (attributes = playlist.getAttributes()) != null) {
                attributes.getTrackCount();
            }
            if (svQueryResults != null) {
                svQueryResults.getItemCount();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object adjustPlaylistTracksIfNeeded(Playlist playlist, Continuation<? super Unit> continuation) {
        C132351 c132351;
        MediaApiRepositoryImpl mediaApiRepositoryImpl;
        Map<String, Relationship> relationships;
        List<C3651d> list;
        if (continuation instanceof C132351) {
            c132351 = (C132351) continuation;
            int i10 = c132351.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132351.label = i10 - Integer.MIN_VALUE;
            } else {
                c132351 = new C132351(continuation);
            }
        } else {
            c132351 = new C132351(continuation);
        }
        Object obj = c132351.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132351.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) {
                if ((playlist != null ? playlist.getLibraryAttributes() : null) == null) {
                    Relationship relationship = (playlist == null || (relationships = playlist.getRelationships()) == null) ? null : relationships.get("tracks");
                    ArrayList arrayListM1164v = C0584G.m1164v(relationship != null ? relationship.getEntities() : null);
                    arrayListM1164v.size();
                    if (!arrayListM1164v.isEmpty()) {
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C132362 c132362 = new C132362(arrayListM1164v, relationship, playlist, this, null);
                        c132351.L$0 = this;
                        c132351.L$1 = arrayListM1164v;
                        c132351.J$0 = jCurrentTimeMillis;
                        c132351.label = 1;
                        if (C4101g.m6224f(executorC7857b, c132362, c132351) == enumC18475a) {
                            return enumC18475a;
                        }
                        mediaApiRepositoryImpl = this;
                        list = arrayListM1164v;
                    }
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list2 = (List) c132351.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c132351.L$0;
        C8541r.m11034b(obj);
        list = list2;
        mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
        String str = mediaApiRepositoryImpl.TAG;
        System.currentTimeMillis();
        for (C3651d c3651d : list) {
            if (c3651d != null) {
                c3651d.m5649d();
            }
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:160:0x029d  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object adjustPlaylistViews(Playlist playlist, Continuation<? super Unit> continuation) throws Exception {
        C132371 c132371;
        C3651d c3651d;
        Object objM32194b;
        Attributes attributes;
        Exception e10;
        Boolean boolValueOf;
        MediaEntity[] mediaEntityArr;
        Map<String, Relationship> views;
        Set<String> setKeySet;
        Map<String, Relationship> views2;
        Attributes attributes2;
        Attributes attributes3;
        boolean z10;
        Meta meta;
        Attributes attributes4;
        Attributes attributes5;
        MediaApiRepositoryImpl mediaApiRepositoryImpl = this;
        Playlist playlist2 = playlist;
        if (continuation instanceof C132371) {
            c132371 = (C132371) continuation;
            int i10 = c132371.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132371.label = i10 - Integer.MIN_VALUE;
            } else {
                c132371 = mediaApiRepositoryImpl.new C132371(continuation);
            }
        } else {
            c132371 = mediaApiRepositoryImpl.new C132371(continuation);
        }
        Object obj = c132371.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132371.label;
        String[] strArr = null;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            LibraryAttributes libraryAttributes = playlist2 != null ? playlist2.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            boolean zIsCollaborative = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsCollaborative() : false;
            LibraryAttributes libraryAttributes2 = playlist2 != null ? playlist2.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
            if (playlistLibraryAttributes2 != null) {
                playlistLibraryAttributes2.getContainerCollaboratorStatus();
            }
            if (playlist2 != null) {
                playlist2.getId();
            }
            if (playlist2 != null && (attributes = playlist2.getAttributes()) != null) {
                attributes.getName();
            }
            if (zIsCollaborative) {
                ArrayList arrayListM1163u = C0584G.m1163u(playlist2);
                c3651d = arrayListM1163u != null ? (C3651d) C10083v.m14446b0(arrayListM1163u) : null;
                try {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    AbstractC25927m<AbstractC10525l> abstractC25927mM15131m0 = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).m15131m0(c3651d, true) : null;
                    c132371.L$0 = mediaApiRepositoryImpl;
                    c132371.L$1 = playlist2;
                    c132371.L$2 = c3651d;
                    c132371.label = 1;
                    objM32194b = C25772j.m32194b(abstractC25927mM15131m0, c132371);
                    if (objM32194b == enumC18475a) {
                        return enumC18475a;
                    }
                } catch (Exception e11) {
                    e10 = e11;
                    if (!(e10 instanceof CancellationException)) {
                        throw e10;
                    }
                    String str = mediaApiRepositoryImpl.TAG;
                    if (c3651d != null) {
                        c3651d.m5649d();
                    }
                    return Unit.f64582a;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C3651d c3651d2 = (C3651d) c132371.L$2;
        playlist2 = (Playlist) c132371.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c132371.L$0;
        try {
            C8541r.m11034b(obj);
            c3651d = c3651d2;
            mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
            objM32194b = obj;
        } catch (Exception e12) {
            e10 = e12;
            c3651d = c3651d2;
            mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
            if (!(e10 instanceof CancellationException)) {
                throw e10;
            }
            String str2 = mediaApiRepositoryImpl.TAG;
            if (c3651d != null) {
                c3651d.m5649d();
            }
            return Unit.f64582a;
        }
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32194b;
        C19981l.m26522d(abstractC10525l);
        MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, null, 6);
        MediaEntity[] data = mediaApiResponseM1158p != null ? mediaApiResponseM1158p.getData() : null;
        abstractC10525l.release();
        if (c3651d != null) {
            c3651d.m5649d();
        }
        String str3 = mediaApiRepositoryImpl.TAG;
        if (playlist2 != null) {
            playlist2.getId();
        }
        if (playlist2 != null && (attributes5 = playlist2.getAttributes()) != null) {
            attributes5.getName();
        }
        if (data != null) {
            new Integer(data.length);
        }
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                SocialProfile socialProfile = mediaEntity instanceof SocialProfile ? (SocialProfile) mediaEntity : null;
                if (socialProfile != null && (attributes4 = socialProfile.getAttributes()) != null) {
                    attributes4.getName();
                }
                if (socialProfile != null && (meta = socialProfile.getMeta()) != null) {
                    meta.getRole();
                }
            }
        }
        if (data != null) {
            int length = data.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    z10 = false;
                    break;
                }
                Meta meta2 = data[i12].getMeta();
                if (C19981l.m26521c(meta2 != null ? meta2.getRole() : null, "Pending")) {
                    z10 = true;
                    break;
                }
                i12++;
            }
            boolValueOf = Boolean.valueOf(z10);
        } else {
            boolValueOf = null;
        }
        if (playlist2 != null) {
            playlist2.getId();
        }
        if (playlist2 != null && (attributes3 = playlist2.getAttributes()) != null) {
            attributes3.getName();
        }
        if (data != null) {
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity2 : data) {
                Meta meta3 = mediaEntity2.getMeta();
                if (!C19981l.m26521c(meta3 != null ? meta3.getRole() : null, "Pending")) {
                    arrayList.add(mediaEntity2);
                }
            }
            mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
        } else {
            mediaEntityArr = null;
        }
        if (playlist2 != null) {
            playlist2.getId();
        }
        if (playlist2 != null && (attributes2 = playlist2.getAttributes()) != null) {
            attributes2.getName();
        }
        if (mediaEntityArr != null) {
            new Integer(mediaEntityArr.length);
        }
        if (playlist2 == null || (views2 = playlist2.getViews()) == null || !(!views2.isEmpty())) {
            String str4 = null;
            LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("collaborators", new Relationship(str4, (String) (0 == true ? 1 : 0), "Collaborators", (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), mediaEntityArr, (Map) C0584G.m1150h(data, null), (MediaApiPage) (0 == true ? 1 : 0), new Meta(str4, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, boolValueOf, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33521663, (C19976g) null), (Attributes) (0 == true ? 1 : 0), 667, (C19976g) (0 == true ? 1 : 0))));
            if (playlist2 != null) {
                playlist2.setViews(linkedHashMapM14325t);
            }
        } else {
            Map<String, Relationship> views3 = playlist2.getViews();
            LinkedHashMap linkedHashMapM14321B = views3 != null ? C10056H.m14321B(views3) : null;
            if (linkedHashMapM14321B != null) {
                linkedHashMapM14321B.put("collaborators", new Relationship((String) null, (String) null, "Collaborators", (String) null, (String) null, mediaEntityArr, C0584G.m1150h(data, null), (MediaApiPage) null, (Meta) null, (Attributes) null, 923, (C19976g) null));
            }
            playlist2.setViews(linkedHashMapM14321B);
        }
        Meta meta4 = new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null);
        Views views4 = new Views();
        if (playlist2 != null && (views = playlist2.getViews()) != null && (setKeySet = views.keySet()) != null) {
            strArr = (String[]) setKeySet.toArray(new String[0]);
        }
        views4.setOrder(strArr);
        meta4.setViews(views4);
        if (playlist2 != null) {
            playlist2.setMeta(meta4);
        }
        return Unit.f64582a;
    }

    private final void adjustPlaylistViewsIfNeeded(Playlist playlist) {
        Map<String, Relationship> views;
        Relationship relationship = null;
        LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        boolean zIsCollaborative = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsCollaborative() : false;
        int containerCollaboratorStatus = playlistLibraryAttributes != null ? playlistLibraryAttributes.getContainerCollaboratorStatus() : 0;
        boolean z10 = containerCollaboratorStatus == EnumC0244a.Host.m508a() || containerCollaboratorStatus == EnumC0244a.ActiveCollaborator.m508a();
        if (zIsCollaborative && z10) {
            if (playlist != null && (views = playlist.getViews()) != null) {
                relationship = views.get(Relationship.FEATURED_ARTISTS_RELATIONSHIP_KEY);
            }
            if (relationship != null) {
                adjustFeaturedArtistView(playlist);
            }
        }
    }

    private final void adjustQueryCmdLibrarySourceIfNeeded(MediaApiResponse response, MediaApiQueryCmd queryCmd) {
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (C0582E.m1122c(queryCmd.getSources())) {
            return;
        }
        boolean zContains = queryCmd.getSources().contains(2);
        boolean zAdjustLibrarySource = false;
        if (response != null && (data = response.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) != null) {
            zAdjustLibrarySource = mediaEntity.adjustLibrarySource();
        }
        if (zContains && zAdjustLibrarySource) {
            Set<Integer> setM14337t = C10060L.m14337t(2);
            setM14337t.addAll(C10083v.m14419F0(queryCmd.getSources(), setM14337t));
            queryCmd.setSources(setM14337t);
            setM14337t.toString();
        }
    }

    private final void adjustQueryCmdStatus(MediaApiResponse response, MediaApiQueryCmd queryCmd) {
        Set<Integer> sources = response != null ? response.getSources() : null;
        if (sources == null || sources.isEmpty()) {
            return;
        }
        Set<Integer> sources2 = response != null ? response.getSources() : null;
        C19981l.m26522d(sources2);
        if (C10083v.m14419F0(queryCmd.getSources(), C10083v.m14433R0(sources2)).isEmpty()) {
            response.setQueryCmdStatus(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:136:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:144:0x0306  */
    /* JADX WARN: Code duplicated, block: B:145:0x030b  */
    /* JADX WARN: Code duplicated, block: B:153:0x033a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0348 A[LOOP:4: B:154:0x0342->B:156:0x0348, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x0366  */
    /* JADX WARN: Code duplicated, block: B:162:0x0399  */
    /* JADX WARN: Code duplicated, block: B:211:0x046b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0477  */
    /* JADX WARN: Code duplicated, block: B:217:0x0485 A[LOOP:1: B:215:0x047f->B:217:0x0485, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x016c  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01da  */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0209  */
    /* JADX WARN: Code duplicated, block: B:88:0x0210  */
    /* JADX WARN: Code duplicated, block: B:90:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v60, types: [com.apple.android.music.mediaapi.repository.MediaApiResponse] */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [com.apple.android.music.mediaapi.models.MediaEntity] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x0399 -> B:163:0x039c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x046b -> B:210:0x0468). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object adjustRecommendationModuleIfNeeded(com.apple.android.music.mediaapi.models.Recommendation r51, kotlin.coroutines.Continuation<? super kotlin.Unit> r52) {
        /*
            Method dump skipped, instruction units count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.adjustRecommendationModuleIfNeeded(com.apple.android.music.mediaapi.models.Recommendation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10525l adjustRecommendationModuleIfNeeded$lambda$32$lambda$24(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        C19981l.m26525g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10525l adjustRecommendationModuleIfNeeded$lambda$32$lambda$28(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        C19981l.m26525g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    private final boolean checkIfCatalogueError(Set<Integer> sources, MediaApiResponse catalogResponse) {
        Integer status;
        Error[] errors;
        Error[] errors2;
        boolean zM1122c = C0582E.m1122c(sources);
        Error error = null;
        boolean z10 = (catalogResponse != null ? catalogResponse.getData() : null) == null;
        if (zM1122c && z10) {
            if (((catalogResponse == null || (errors2 = catalogResponse.getErrors()) == null) ? 0 : errors2.length) > 0) {
                if (catalogResponse != null && (errors = catalogResponse.getErrors()) != null) {
                    error = errors[0];
                }
                Objects.toString(error);
                if (((error == null || (status = error.getStatus()) == null) ? 0 : status.intValue()) == 404) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearRecommendationsCache(Continuation<? super Unit> continuation) throws Throwable {
        Object objM6224f = C4101g.m6224f(this.recommendationsCacheDispatcher, new C132392(null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    private final MediaApiPage createLibraryMediaApiPageIfNeeded(MediaApiQueryCmd queryCmd) {
        C3922j c3922jMo6004g;
        InterfaceC3919g mediaLibraryQueryParams = queryCmd.getMediaLibraryQueryParams();
        if (mediaLibraryQueryParams != null) {
            mediaLibraryQueryParams.mo6004g();
        }
        InterfaceC3919g mediaLibraryQueryParams2 = queryCmd.getMediaLibraryQueryParams();
        int i10 = (mediaLibraryQueryParams2 == null || (c3922jMo6004g = mediaLibraryQueryParams2.mo6004g()) == null) ? 0 : c3922jMo6004g.f13368a;
        if (i10 > 0) {
            return new MediaApiPage(0, i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r8 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCatalogResponse(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C132401 c132401;
        if (continuation instanceof C132401) {
            c132401 = (C132401) continuation;
            int i10 = c132401.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132401.label = i10 - Integer.MIN_VALUE;
            } else {
                c132401 = new C132401(continuation);
            }
        } else {
            c132401 = new C132401(continuation);
        }
        Object objQueryFromCatalog = c132401.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132401.label;
        if (i11 == 0) {
            C8541r.m11034b(objQueryFromCatalog);
            if (!mediaApiQueryCmd.getSources().contains(new Integer(1))) {
                return null;
            }
            Objects.toString(mediaApiQueryCmd.getMediaEntity());
            c132401.L$0 = this;
            c132401.label = 1;
            objQueryFromCatalog = queryFromCatalog(mediaApiQueryCmd, c132401);
            if (objQueryFromCatalog != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = (MediaApiRepositoryImpl) c132401.L$0;
            C8541r.m11034b(objQueryFromCatalog);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objQueryFromCatalog);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryFromCatalog;
        if (mediaApiResponse != null) {
            mediaApiResponse.setSources(C1477b.m2539m(new Integer(1)));
        }
        return mediaApiResponse;
        c132401.L$0 = null;
        c132401.label = 2;
        objQueryFromCatalog = this.adjustCatalogResponse((MediaApiResponse) objQueryFromCatalog, c132401);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0084 A[Catch: Exception -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x003f, blocks: (B:17:0x003b, B:35:0x0080, B:37:0x0084, B:22:0x0045, B:32:0x0073, B:25:0x004c, B:27:0x005b, B:29:0x0061), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLocalCacheResponse(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C132451 c132451;
        MediaApiResponse mediaApiResponse;
        if (continuation instanceof C132451) {
            c132451 = (C132451) continuation;
            int i10 = c132451.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132451.label = i10 - Integer.MIN_VALUE;
            } else {
                c132451 = new C132451(continuation);
            }
        } else {
            c132451 = new C132451(continuation);
        }
        Object objQueryFromCache = c132451.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132451.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objQueryFromCache);
                if (!mediaApiQueryCmd.getSources().contains(new Integer(1)) || mediaApiQueryCmd.getIgnoreCache()) {
                    return null;
                }
                Objects.toString(mediaApiQueryCmd.getMediaEntity());
                c132451.L$0 = this;
                c132451.label = 1;
                objQueryFromCache = queryFromCache(mediaApiQueryCmd, c132451);
                if (objQueryFromCache == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                this = (MediaApiRepositoryImpl) c132451.L$0;
                C8541r.m11034b(objQueryFromCache);
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objQueryFromCache);
                    return null;
                }
                this = (MediaApiRepositoryImpl) c132451.L$0;
                C8541r.m11034b(objQueryFromCache);
            }
            mediaApiResponse = (MediaApiResponse) objQueryFromCache;
            if (mediaApiResponse != null) {
                mediaApiResponse.setSources(C1477b.m2539m(new Integer(1)));
            }
            return mediaApiResponse;
            c132451.L$0 = this;
            c132451.label = 2;
            objQueryFromCache = this.adjustCatalogResponse((MediaApiResponse) objQueryFromCache, c132451);
            if (objQueryFromCache == enumC18475a) {
                return enumC18475a;
            }
            mediaApiResponse = (MediaApiResponse) objQueryFromCache;
            if (mediaApiResponse != null) {
                mediaApiResponse.setSources(C1477b.m2539m(new Integer(1)));
            }
            return mediaApiResponse;
        } catch (Exception e10) {
            String str = this.TAG;
            e10.getMessage();
            this.cache.mo16862b().clear();
            c132451.L$0 = null;
            c132451.label = 3;
            if (this.clearRecommendationsCache(c132451) == enumC18475a) {
                return enumC18475a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return isLocalResourceCacheEnabled() ? this.mediaApi : C0911a.m1577i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMediaLibraryResponse(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) throws Exception {
        C132461 c132461;
        if (continuation instanceof C132461) {
            c132461 = (C132461) continuation;
            int i10 = c132461.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132461.label = i10 - Integer.MIN_VALUE;
            } else {
                c132461 = new C132461(continuation);
            }
        } else {
            c132461 = new C132461(continuation);
        }
        Object objQueryFromMediaLibrary = c132461.result;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132461.label;
        if (i11 == 0) {
            C8541r.m11034b(objQueryFromMediaLibrary);
            if (mediaApiQueryCmd.getSources().contains(new Integer(2))) {
                Objects.toString(mediaApiQueryCmd.getMediaEntity());
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (!c10503a.mo15094r()) {
                        C4060K.m6151c(Log.e(this.TAG, "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary state: " + c10503a.f38372h));
                        return null;
                    }
                    c132461.label = 1;
                    objQueryFromMediaLibrary = queryFromMediaLibrary(mediaApiQueryCmd, c132461);
                    if (objQueryFromMediaLibrary == obj) {
                        return obj;
                    }
                } else {
                    C4060K.m6151c(Log.e(this.TAG, "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary is not instantiated"));
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objQueryFromMediaLibrary);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryFromMediaLibrary;
        if (mediaApiResponse != null) {
            mediaApiResponse.setSources(C1477b.m2539m(new Integer(2)));
        }
        return mediaApiResponse;
    }

    private final boolean isLocalResourceCacheEnabled() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
            return bagConfigM3016b.getIsResourceCacheEnabled();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x032d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x032f  */
    /* JADX WARN: Code duplicated, block: B:111:0x034e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0171  */
    /* JADX WARN: Code duplicated, block: B:37:0x0184  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a7 A[PHI: r10 r11 r12 r13
      0x01a7: PHI (r10v10 'this' com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) = 
      (r10v1 'this' com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl)
      (r10v14 'this' com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl)
     binds: [B:33:0x016f, B:41:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r11v8 com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) = 
      (r11v1 com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd)
      (r11v11 com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd)
     binds: [B:33:0x016f, B:41:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r12v8 oi.p<? super com.apple.android.music.mediaapi.repository.MediaApiResponse, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
      (r12v1 oi.p<? super com.apple.android.music.mediaapi.repository.MediaApiResponse, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
      (r12v11 oi.p<? super com.apple.android.music.mediaapi.repository.MediaApiResponse, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
     binds: [B:33:0x016f, B:41:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r13v8 com.apple.android.music.mediaapi.repository.MediaApiResponse) = 
      (r13v5 com.apple.android.music.mediaapi.repository.MediaApiResponse)
      (r13v11 com.apple.android.music.mediaapi.repository.MediaApiResponse)
     binds: [B:33:0x016f, B:41:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x021d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0237  */
    /* JADX WARN: Code duplicated, block: B:66:0x023f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0263  */
    /* JADX WARN: Code duplicated, block: B:76:0x026d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x0291  */
    /* JADX WARN: Code duplicated, block: B:87:0x02b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x030c  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0327, code lost:
    
        if (r10.invoke(r13, r0) == r1) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0348, code lost:
    
        if (r12.invoke(r11, r0) == r1) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x036c, code lost:
    
        if (r12.invoke(r10, r0) == r1) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x019e, code lost:
    
        if (r11.invoke(r10, r0) == r1) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x025b, code lost:
    
        if (r12.invoke(r13, r0) == r1) goto L113;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performQuery(MediaApiQueryCmd mediaApiQueryCmd, InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) throws Exception {
        C132471 c132471;
        MediaApiResponse mediaApiResponse;
        MediaApiQueryCmd mediaApiQueryCmd2;
        InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p2;
        MediaApiRepositoryImpl mediaApiRepositoryImpl;
        MediaApiResponse mediaApiResponse2;
        boolean zContains;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2;
        boolean zIsExpired;
        Object localCacheResponse;
        MediaApiRepositoryImpl mediaApiRepositoryImpl3;
        InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p3;
        MediaApiResponse mediaApiResponse3;
        MediaApiQueryCmd mediaApiQueryCmd3;
        MediaApiResponse mediaApiResponse4;
        MediaApiRepositoryImpl mediaApiRepositoryImpl4;
        MediaApiResponse mediaApiResponse5;
        MediaApiQueryCmd mediaApiQueryCmd4;
        MediaApiRepositoryImpl mediaApiRepositoryImpl5;
        MediaApiResponse mediaApiResponse6;
        Object catalogResponse;
        MediaApiQueryCmd mediaApiQueryCmd5;
        MediaApiResponse mediaApiResponse7;
        MediaApiResponse mediaApiResponse8;
        MediaApiQueryCmd mediaApiQueryCmd6;
        MediaApiResponse mediaApiResponse9;
        InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p4;
        MediaApiRepositoryImpl mediaApiRepositoryImpl6;
        long jCurrentTimeMillis;
        Object objM1137r;
        MediaApiQueryCmd mediaApiQueryCmd7;
        Object obj;
        InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p5;
        MediaApiRepositoryImpl mediaApiRepositoryImpl7;
        Object objAdjustMergedResponse;
        MediaApiRepositoryImpl mediaApiRepositoryImpl8;
        if (continuation instanceof C132471) {
            c132471 = (C132471) continuation;
            int i10 = c132471.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132471.label = i10 - Integer.MIN_VALUE;
            } else {
                c132471 = new C132471(continuation);
            }
        } else {
            c132471 = new C132471(continuation);
        }
        Object mediaLibraryResponse = c132471.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c132471.label) {
            case 0:
                C8541r.m11034b(mediaLibraryResponse);
                Set<Integer> sources = mediaApiQueryCmd.getSources();
                mediaApiQueryCmd.getForceRefresh();
                MediaEntity mediaEntity = mediaApiQueryCmd.getMediaEntity();
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                Objects.toString(sources);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                c132471.L$0 = this;
                c132471.L$1 = mediaApiQueryCmd;
                c132471.L$2 = interfaceC21237p;
                c132471.J$0 = jCurrentTimeMillis2;
                c132471.label = 1;
                mediaLibraryResponse = getMediaLibraryResponse(mediaApiQueryCmd, c132471);
                if (mediaLibraryResponse != enumC18475a) {
                    mediaApiResponse = (MediaApiResponse) mediaLibraryResponse;
                    String str = this.TAG;
                    System.currentTimeMillis();
                    if (mediaApiResponse == null) {
                        zContains = mediaApiQueryCmd.getSources().contains(new Integer(1));
                        if (this.isLocalResourceCacheEnabled()) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            c132471.L$0 = this;
                            c132471.L$1 = mediaApiQueryCmd;
                            c132471.L$2 = interfaceC21237p;
                            c132471.L$3 = mediaApiResponse;
                            c132471.Z$0 = zContains;
                            c132471.J$0 = jCurrentTimeMillis3;
                            c132471.label = 4;
                            localCacheResponse = this.getLocalCacheResponse(mediaApiQueryCmd, c132471);
                            if (localCacheResponse != enumC18475a) {
                                MediaApiQueryCmd mediaApiQueryCmd8 = mediaApiQueryCmd;
                                mediaApiRepositoryImpl3 = this;
                                zIsExpired = zContains;
                                interfaceC21237p3 = interfaceC21237p;
                                mediaApiResponse3 = mediaApiResponse;
                                mediaLibraryResponse = localCacheResponse;
                                mediaApiQueryCmd3 = mediaApiQueryCmd8;
                                mediaApiResponse4 = (MediaApiResponse) mediaLibraryResponse;
                                String str2 = mediaApiRepositoryImpl3.TAG;
                                System.currentTimeMillis();
                                Objects.toString(mediaApiResponse4);
                                if (mediaApiResponse4 != null) {
                                    zIsExpired = mediaApiResponse4.isExpired();
                                    mediaApiQueryCmd3.getShouldEmitExpired();
                                    if (zIsExpired || mediaApiQueryCmd3.getShouldEmitExpired()) {
                                        Set<Integer> mergeStrategy = mediaApiQueryCmd3.getMergeStrategy();
                                        Set<Integer> sources2 = mediaApiQueryCmd3.getSources();
                                        c132471.L$0 = mediaApiRepositoryImpl3;
                                        c132471.L$1 = mediaApiQueryCmd3;
                                        c132471.L$2 = interfaceC21237p3;
                                        c132471.L$3 = mediaApiResponse3;
                                        c132471.L$4 = mediaApiRepositoryImpl3;
                                        c132471.Z$0 = zIsExpired;
                                        c132471.label = 5;
                                        mediaLibraryResponse = C0582E.m1137r(mediaApiResponse3, mediaApiResponse4, mergeStrategy, sources2, c132471);
                                        if (mediaLibraryResponse != enumC18475a) {
                                            mediaApiRepositoryImpl4 = mediaApiRepositoryImpl3;
                                            c132471.L$0 = mediaApiRepositoryImpl4;
                                            c132471.L$1 = mediaApiQueryCmd3;
                                            c132471.L$2 = interfaceC21237p3;
                                            c132471.L$3 = mediaApiResponse3;
                                            c132471.L$4 = null;
                                            c132471.Z$0 = zIsExpired;
                                            c132471.label = 6;
                                            mediaLibraryResponse = mediaApiRepositoryImpl3.adjustMergedResponse((MediaApiResponse) mediaLibraryResponse, c132471);
                                            if (mediaLibraryResponse != enumC18475a) {
                                                mediaApiResponse5 = mediaApiResponse3;
                                                interfaceC21237p = interfaceC21237p3;
                                                mediaApiQueryCmd4 = mediaApiQueryCmd3;
                                                mediaApiRepositoryImpl5 = mediaApiRepositoryImpl4;
                                                mediaApiResponse6 = (MediaApiResponse) mediaLibraryResponse;
                                                if (!zIsExpired && !mediaApiQueryCmd4.getForceRefresh()) {
                                                    mediaApiRepositoryImpl5.adjustQueryCmdStatus(mediaApiResponse6, mediaApiQueryCmd4);
                                                }
                                                String str3 = mediaApiRepositoryImpl5.TAG;
                                                c132471.L$0 = mediaApiRepositoryImpl5;
                                                c132471.L$1 = mediaApiQueryCmd4;
                                                c132471.L$2 = interfaceC21237p;
                                                c132471.L$3 = mediaApiResponse5;
                                                c132471.Z$0 = zIsExpired;
                                                c132471.label = 7;
                                            }
                                        }
                                    }
                                }
                                mediaApiResponse = mediaApiResponse3;
                                interfaceC21237p = interfaceC21237p3;
                                mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                                mediaApiQueryCmd = mediaApiQueryCmd3;
                                String str4 = mediaApiRepositoryImpl2.TAG;
                                mediaApiQueryCmd.getForceRefresh();
                                if (zIsExpired && !mediaApiQueryCmd.getForceRefresh()) {
                                    return Unit.f64582a;
                                }
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                c132471.L$0 = mediaApiRepositoryImpl2;
                                c132471.L$1 = mediaApiQueryCmd;
                                c132471.L$2 = interfaceC21237p;
                                c132471.L$3 = mediaApiResponse;
                                c132471.J$0 = jCurrentTimeMillis4;
                                c132471.label = 8;
                                catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                                if (catalogResponse != enumC18475a) {
                                    MediaApiResponse mediaApiResponse10 = mediaApiResponse;
                                    mediaLibraryResponse = catalogResponse;
                                    mediaApiQueryCmd5 = mediaApiQueryCmd;
                                    mediaApiResponse7 = mediaApiResponse10;
                                    mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                                    String str5 = mediaApiRepositoryImpl2.TAG;
                                    System.currentTimeMillis();
                                    boolean zCheckIfCatalogueError = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                                    Set<Integer> sources3 = mediaApiQueryCmd5.getSources();
                                    Objects.toString(mediaApiResponse8);
                                    Objects.toString(sources3);
                                    if (mediaApiResponse8 != null && !zCheckIfCatalogueError) {
                                        c132471.L$0 = mediaApiRepositoryImpl2;
                                        c132471.L$1 = mediaApiQueryCmd5;
                                        c132471.L$2 = interfaceC21237p;
                                        c132471.L$3 = mediaApiResponse7;
                                        c132471.L$4 = mediaApiResponse8;
                                        c132471.label = 9;
                                        if (mediaApiRepositoryImpl2.addToCache(mediaApiResponse8, mediaApiQueryCmd5, c132471) != enumC18475a) {
                                            MediaApiRepositoryImpl mediaApiRepositoryImpl9 = mediaApiRepositoryImpl2;
                                            mediaApiQueryCmd6 = mediaApiQueryCmd5;
                                            mediaApiResponse9 = mediaApiResponse8;
                                            interfaceC21237p4 = interfaceC21237p;
                                            mediaApiRepositoryImpl6 = mediaApiRepositoryImpl9;
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            Set<Integer> mergeStrategy2 = mediaApiQueryCmd6.getMergeStrategy();
                                            Set<Integer> sources4 = mediaApiQueryCmd6.getSources();
                                            c132471.L$0 = mediaApiRepositoryImpl6;
                                            c132471.L$1 = mediaApiQueryCmd6;
                                            c132471.L$2 = interfaceC21237p4;
                                            c132471.L$3 = mediaApiRepositoryImpl6;
                                            c132471.L$4 = null;
                                            c132471.J$0 = jCurrentTimeMillis;
                                            c132471.label = 10;
                                            objM1137r = C0582E.m1137r(mediaApiResponse7, mediaApiResponse9, mergeStrategy2, sources4, c132471);
                                            if (objM1137r != enumC18475a) {
                                                mediaApiQueryCmd7 = mediaApiQueryCmd6;
                                                obj = objM1137r;
                                                interfaceC21237p5 = interfaceC21237p4;
                                                mediaApiRepositoryImpl7 = mediaApiRepositoryImpl6;
                                                c132471.L$0 = mediaApiRepositoryImpl7;
                                                c132471.L$1 = mediaApiQueryCmd7;
                                                c132471.L$2 = interfaceC21237p5;
                                                c132471.L$3 = null;
                                                c132471.J$0 = jCurrentTimeMillis;
                                                c132471.label = 11;
                                                objAdjustMergedResponse = mediaApiRepositoryImpl6.adjustMergedResponse((MediaApiResponse) obj, c132471);
                                                if (objAdjustMergedResponse != enumC18475a) {
                                                    MediaApiRepositoryImpl mediaApiRepositoryImpl10 = mediaApiRepositoryImpl7;
                                                    mediaLibraryResponse = objAdjustMergedResponse;
                                                    mediaApiRepositoryImpl8 = mediaApiRepositoryImpl10;
                                                    MediaApiResponse mediaApiResponse11 = (MediaApiResponse) mediaLibraryResponse;
                                                    String str6 = mediaApiRepositoryImpl8.TAG;
                                                    System.currentTimeMillis();
                                                    mediaApiRepositoryImpl8.adjustQueryCmdStatus(mediaApiResponse11, mediaApiQueryCmd7);
                                                    c132471.L$0 = null;
                                                    c132471.L$1 = null;
                                                    c132471.L$2 = null;
                                                    c132471.label = 12;
                                                }
                                            }
                                        }
                                    } else if (mediaApiResponse7 == null) {
                                        MediaApiResponse mediaApiResponse12 = new MediaApiResponse();
                                        mediaApiResponse12.setQueryCmdStatus(new Integer(-1));
                                        c132471.L$0 = null;
                                        c132471.L$1 = null;
                                        c132471.L$2 = null;
                                        c132471.L$3 = null;
                                        c132471.label = 14;
                                    } else {
                                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                        c132471.L$0 = null;
                                        c132471.L$1 = null;
                                        c132471.L$2 = null;
                                        c132471.L$3 = null;
                                        c132471.label = 13;
                                    }
                                }
                            }
                            break;
                        } else {
                            mediaApiRepositoryImpl2 = this;
                            zIsExpired = zContains;
                            String str7 = mediaApiRepositoryImpl2.TAG;
                            mediaApiQueryCmd.getForceRefresh();
                            if (zIsExpired) {
                            }
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            c132471.L$0 = mediaApiRepositoryImpl2;
                            c132471.L$1 = mediaApiQueryCmd;
                            c132471.L$2 = interfaceC21237p;
                            c132471.L$3 = mediaApiResponse;
                            c132471.J$0 = jCurrentTimeMillis5;
                            c132471.label = 8;
                            catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                            if (catalogResponse != enumC18475a) {
                                MediaApiResponse mediaApiResponse13 = mediaApiResponse;
                                mediaLibraryResponse = catalogResponse;
                                mediaApiQueryCmd5 = mediaApiQueryCmd;
                                mediaApiResponse7 = mediaApiResponse13;
                                mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                                String str8 = mediaApiRepositoryImpl2.TAG;
                                System.currentTimeMillis();
                                boolean zCheckIfCatalogueError2 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                                Set<Integer> sources5 = mediaApiQueryCmd5.getSources();
                                Objects.toString(mediaApiResponse8);
                                Objects.toString(sources5);
                                if (mediaApiResponse8 != null) {
                                    if (mediaApiResponse7 == null) {
                                        MediaApiResponse mediaApiResponse14 = new MediaApiResponse();
                                        mediaApiResponse14.setQueryCmdStatus(new Integer(-1));
                                        c132471.L$0 = null;
                                        c132471.L$1 = null;
                                        c132471.L$2 = null;
                                        c132471.L$3 = null;
                                        c132471.label = 14;
                                    } else {
                                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                        c132471.L$0 = null;
                                        c132471.L$1 = null;
                                        c132471.L$2 = null;
                                        c132471.L$3 = null;
                                        c132471.label = 13;
                                    }
                                } else if (mediaApiResponse7 == null) {
                                    MediaApiResponse mediaApiResponse15 = new MediaApiResponse();
                                    mediaApiResponse15.setQueryCmdStatus(new Integer(-1));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 14;
                                } else {
                                    mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 13;
                                }
                            }
                        }
                    } else {
                        c132471.L$0 = this;
                        c132471.L$1 = mediaApiQueryCmd;
                        c132471.L$2 = interfaceC21237p;
                        c132471.L$3 = mediaApiResponse;
                        c132471.label = 2;
                        if (this.adjustLibraryResponse(mediaApiResponse, c132471) != enumC18475a) {
                            InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p6 = interfaceC21237p;
                            mediaApiQueryCmd2 = mediaApiQueryCmd;
                            interfaceC21237p2 = interfaceC21237p6;
                            mediaApiRepositoryImpl = this;
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiRepositoryImpl.adjustQueryCmdStatus(mediaApiResponse2, mediaApiQueryCmd2);
                            mediaApiRepositoryImpl.adjustQueryCmdLibrarySourceIfNeeded(mediaApiResponse2, mediaApiQueryCmd2);
                            c132471.L$0 = mediaApiRepositoryImpl;
                            c132471.L$1 = mediaApiQueryCmd2;
                            c132471.L$2 = interfaceC21237p2;
                            c132471.L$3 = mediaApiResponse2;
                            c132471.label = 3;
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 1:
                interfaceC21237p = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd = (MediaApiQueryCmd) c132471.L$1;
                this = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                mediaApiResponse = (MediaApiResponse) mediaLibraryResponse;
                String str9 = this.TAG;
                System.currentTimeMillis();
                if (mediaApiResponse == null) {
                    c132471.L$0 = this;
                    c132471.L$1 = mediaApiQueryCmd;
                    c132471.L$2 = interfaceC21237p;
                    c132471.L$3 = mediaApiResponse;
                    c132471.label = 2;
                    if (this.adjustLibraryResponse(mediaApiResponse, c132471) != enumC18475a) {
                        InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p7 = interfaceC21237p;
                        mediaApiQueryCmd2 = mediaApiQueryCmd;
                        interfaceC21237p2 = interfaceC21237p7;
                        mediaApiRepositoryImpl = this;
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiRepositoryImpl.adjustQueryCmdStatus(mediaApiResponse2, mediaApiQueryCmd2);
                        mediaApiRepositoryImpl.adjustQueryCmdLibrarySourceIfNeeded(mediaApiResponse2, mediaApiQueryCmd2);
                        c132471.L$0 = mediaApiRepositoryImpl;
                        c132471.L$1 = mediaApiQueryCmd2;
                        c132471.L$2 = interfaceC21237p2;
                        c132471.L$3 = mediaApiResponse2;
                        c132471.label = 3;
                    }
                    break;
                } else {
                    zContains = mediaApiQueryCmd.getSources().contains(new Integer(1));
                    if (this.isLocalResourceCacheEnabled()) {
                        long jCurrentTimeMillis6 = System.currentTimeMillis();
                        c132471.L$0 = this;
                        c132471.L$1 = mediaApiQueryCmd;
                        c132471.L$2 = interfaceC21237p;
                        c132471.L$3 = mediaApiResponse;
                        c132471.Z$0 = zContains;
                        c132471.J$0 = jCurrentTimeMillis6;
                        c132471.label = 4;
                        localCacheResponse = this.getLocalCacheResponse(mediaApiQueryCmd, c132471);
                        if (localCacheResponse != enumC18475a) {
                            MediaApiQueryCmd mediaApiQueryCmd9 = mediaApiQueryCmd;
                            mediaApiRepositoryImpl3 = this;
                            zIsExpired = zContains;
                            interfaceC21237p3 = interfaceC21237p;
                            mediaApiResponse3 = mediaApiResponse;
                            mediaLibraryResponse = localCacheResponse;
                            mediaApiQueryCmd3 = mediaApiQueryCmd9;
                            mediaApiResponse4 = (MediaApiResponse) mediaLibraryResponse;
                            String str10 = mediaApiRepositoryImpl3.TAG;
                            System.currentTimeMillis();
                            Objects.toString(mediaApiResponse4);
                            if (mediaApiResponse4 != null) {
                                zIsExpired = mediaApiResponse4.isExpired();
                                mediaApiQueryCmd3.getShouldEmitExpired();
                                if (zIsExpired) {
                                }
                                Set<Integer> mergeStrategy3 = mediaApiQueryCmd3.getMergeStrategy();
                                Set<Integer> sources6 = mediaApiQueryCmd3.getSources();
                                c132471.L$0 = mediaApiRepositoryImpl3;
                                c132471.L$1 = mediaApiQueryCmd3;
                                c132471.L$2 = interfaceC21237p3;
                                c132471.L$3 = mediaApiResponse3;
                                c132471.L$4 = mediaApiRepositoryImpl3;
                                c132471.Z$0 = zIsExpired;
                                c132471.label = 5;
                                mediaLibraryResponse = C0582E.m1137r(mediaApiResponse3, mediaApiResponse4, mergeStrategy3, sources6, c132471);
                                if (mediaLibraryResponse != enumC18475a) {
                                    mediaApiRepositoryImpl4 = mediaApiRepositoryImpl3;
                                    c132471.L$0 = mediaApiRepositoryImpl4;
                                    c132471.L$1 = mediaApiQueryCmd3;
                                    c132471.L$2 = interfaceC21237p3;
                                    c132471.L$3 = mediaApiResponse3;
                                    c132471.L$4 = null;
                                    c132471.Z$0 = zIsExpired;
                                    c132471.label = 6;
                                    mediaLibraryResponse = mediaApiRepositoryImpl3.adjustMergedResponse((MediaApiResponse) mediaLibraryResponse, c132471);
                                    if (mediaLibraryResponse != enumC18475a) {
                                        mediaApiResponse5 = mediaApiResponse3;
                                        interfaceC21237p = interfaceC21237p3;
                                        mediaApiQueryCmd4 = mediaApiQueryCmd3;
                                        mediaApiRepositoryImpl5 = mediaApiRepositoryImpl4;
                                        mediaApiResponse6 = (MediaApiResponse) mediaLibraryResponse;
                                        if (!zIsExpired) {
                                            mediaApiRepositoryImpl5.adjustQueryCmdStatus(mediaApiResponse6, mediaApiQueryCmd4);
                                        }
                                        String str11 = mediaApiRepositoryImpl5.TAG;
                                        c132471.L$0 = mediaApiRepositoryImpl5;
                                        c132471.L$1 = mediaApiQueryCmd4;
                                        c132471.L$2 = interfaceC21237p;
                                        c132471.L$3 = mediaApiResponse5;
                                        c132471.Z$0 = zIsExpired;
                                        c132471.label = 7;
                                    }
                                }
                            }
                            mediaApiResponse = mediaApiResponse3;
                            interfaceC21237p = interfaceC21237p3;
                            mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                            mediaApiQueryCmd = mediaApiQueryCmd3;
                            String str12 = mediaApiRepositoryImpl2.TAG;
                            mediaApiQueryCmd.getForceRefresh();
                            if (zIsExpired) {
                            }
                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                            c132471.L$0 = mediaApiRepositoryImpl2;
                            c132471.L$1 = mediaApiQueryCmd;
                            c132471.L$2 = interfaceC21237p;
                            c132471.L$3 = mediaApiResponse;
                            c132471.J$0 = jCurrentTimeMillis7;
                            c132471.label = 8;
                            catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                            if (catalogResponse != enumC18475a) {
                                MediaApiResponse mediaApiResponse16 = mediaApiResponse;
                                mediaLibraryResponse = catalogResponse;
                                mediaApiQueryCmd5 = mediaApiQueryCmd;
                                mediaApiResponse7 = mediaApiResponse16;
                                mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                                String str13 = mediaApiRepositoryImpl2.TAG;
                                System.currentTimeMillis();
                                boolean zCheckIfCatalogueError3 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                                Set<Integer> sources7 = mediaApiQueryCmd5.getSources();
                                Objects.toString(mediaApiResponse8);
                                Objects.toString(sources7);
                                if (mediaApiResponse8 != null) {
                                    if (mediaApiResponse7 == null) {
                                        MediaApiResponse mediaApiResponse17 = new MediaApiResponse();
                                        mediaApiResponse17.setQueryCmdStatus(new Integer(-1));
                                        c132471.L$0 = null;
                                        c132471.L$1 = null;
                                        c132471.L$2 = null;
                                        c132471.L$3 = null;
                                        c132471.label = 14;
                                    } else {
                                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                        c132471.L$0 = null;
                                        c132471.L$1 = null;
                                        c132471.L$2 = null;
                                        c132471.L$3 = null;
                                        c132471.label = 13;
                                    }
                                } else if (mediaApiResponse7 == null) {
                                    MediaApiResponse mediaApiResponse18 = new MediaApiResponse();
                                    mediaApiResponse18.setQueryCmdStatus(new Integer(-1));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 14;
                                } else {
                                    mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 13;
                                }
                            }
                        }
                        break;
                    } else {
                        mediaApiRepositoryImpl2 = this;
                        zIsExpired = zContains;
                        String str14 = mediaApiRepositoryImpl2.TAG;
                        mediaApiQueryCmd.getForceRefresh();
                        if (zIsExpired) {
                        }
                        long jCurrentTimeMillis8 = System.currentTimeMillis();
                        c132471.L$0 = mediaApiRepositoryImpl2;
                        c132471.L$1 = mediaApiQueryCmd;
                        c132471.L$2 = interfaceC21237p;
                        c132471.L$3 = mediaApiResponse;
                        c132471.J$0 = jCurrentTimeMillis8;
                        c132471.label = 8;
                        catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                        if (catalogResponse != enumC18475a) {
                            MediaApiResponse mediaApiResponse19 = mediaApiResponse;
                            mediaLibraryResponse = catalogResponse;
                            mediaApiQueryCmd5 = mediaApiQueryCmd;
                            mediaApiResponse7 = mediaApiResponse19;
                            mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                            String str15 = mediaApiRepositoryImpl2.TAG;
                            System.currentTimeMillis();
                            boolean zCheckIfCatalogueError4 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                            Set<Integer> sources8 = mediaApiQueryCmd5.getSources();
                            Objects.toString(mediaApiResponse8);
                            Objects.toString(sources8);
                            if (mediaApiResponse8 != null) {
                                if (mediaApiResponse7 == null) {
                                    MediaApiResponse mediaApiResponse110 = new MediaApiResponse();
                                    mediaApiResponse110.setQueryCmdStatus(new Integer(-1));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 14;
                                } else {
                                    mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 13;
                                }
                            } else if (mediaApiResponse7 == null) {
                                MediaApiResponse mediaApiResponse111 = new MediaApiResponse();
                                mediaApiResponse111.setQueryCmdStatus(new Integer(-1));
                                c132471.L$0 = null;
                                c132471.L$1 = null;
                                c132471.L$2 = null;
                                c132471.L$3 = null;
                                c132471.label = 14;
                            } else {
                                mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                c132471.L$0 = null;
                                c132471.L$1 = null;
                                c132471.L$2 = null;
                                c132471.L$3 = null;
                                c132471.label = 13;
                            }
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 2:
                mediaApiResponse2 = (MediaApiResponse) c132471.L$3;
                interfaceC21237p2 = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd2 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                mediaApiRepositoryImpl.adjustQueryCmdStatus(mediaApiResponse2, mediaApiQueryCmd2);
                mediaApiRepositoryImpl.adjustQueryCmdLibrarySourceIfNeeded(mediaApiResponse2, mediaApiQueryCmd2);
                c132471.L$0 = mediaApiRepositoryImpl;
                c132471.L$1 = mediaApiQueryCmd2;
                c132471.L$2 = interfaceC21237p2;
                c132471.L$3 = mediaApiResponse2;
                c132471.label = 3;
                break;
            case 3:
                mediaApiResponse2 = (MediaApiResponse) c132471.L$3;
                interfaceC21237p2 = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd2 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                MediaApiQueryCmd mediaApiQueryCmd10 = mediaApiQueryCmd2;
                interfaceC21237p = interfaceC21237p2;
                mediaApiQueryCmd = mediaApiQueryCmd10;
                mediaApiResponse = mediaApiResponse2;
                this = mediaApiRepositoryImpl;
                zContains = mediaApiQueryCmd.getSources().contains(new Integer(1));
                if (this.isLocalResourceCacheEnabled()) {
                    long jCurrentTimeMillis9 = System.currentTimeMillis();
                    c132471.L$0 = this;
                    c132471.L$1 = mediaApiQueryCmd;
                    c132471.L$2 = interfaceC21237p;
                    c132471.L$3 = mediaApiResponse;
                    c132471.Z$0 = zContains;
                    c132471.J$0 = jCurrentTimeMillis9;
                    c132471.label = 4;
                    localCacheResponse = this.getLocalCacheResponse(mediaApiQueryCmd, c132471);
                    if (localCacheResponse != enumC18475a) {
                        MediaApiQueryCmd mediaApiQueryCmd11 = mediaApiQueryCmd;
                        mediaApiRepositoryImpl3 = this;
                        zIsExpired = zContains;
                        interfaceC21237p3 = interfaceC21237p;
                        mediaApiResponse3 = mediaApiResponse;
                        mediaLibraryResponse = localCacheResponse;
                        mediaApiQueryCmd3 = mediaApiQueryCmd11;
                        mediaApiResponse4 = (MediaApiResponse) mediaLibraryResponse;
                        String str16 = mediaApiRepositoryImpl3.TAG;
                        System.currentTimeMillis();
                        Objects.toString(mediaApiResponse4);
                        if (mediaApiResponse4 != null) {
                            zIsExpired = mediaApiResponse4.isExpired();
                            mediaApiQueryCmd3.getShouldEmitExpired();
                            if (zIsExpired) {
                            }
                            Set<Integer> mergeStrategy4 = mediaApiQueryCmd3.getMergeStrategy();
                            Set<Integer> sources9 = mediaApiQueryCmd3.getSources();
                            c132471.L$0 = mediaApiRepositoryImpl3;
                            c132471.L$1 = mediaApiQueryCmd3;
                            c132471.L$2 = interfaceC21237p3;
                            c132471.L$3 = mediaApiResponse3;
                            c132471.L$4 = mediaApiRepositoryImpl3;
                            c132471.Z$0 = zIsExpired;
                            c132471.label = 5;
                            mediaLibraryResponse = C0582E.m1137r(mediaApiResponse3, mediaApiResponse4, mergeStrategy4, sources9, c132471);
                            if (mediaLibraryResponse != enumC18475a) {
                                mediaApiRepositoryImpl4 = mediaApiRepositoryImpl3;
                                c132471.L$0 = mediaApiRepositoryImpl4;
                                c132471.L$1 = mediaApiQueryCmd3;
                                c132471.L$2 = interfaceC21237p3;
                                c132471.L$3 = mediaApiResponse3;
                                c132471.L$4 = null;
                                c132471.Z$0 = zIsExpired;
                                c132471.label = 6;
                                mediaLibraryResponse = mediaApiRepositoryImpl3.adjustMergedResponse((MediaApiResponse) mediaLibraryResponse, c132471);
                                if (mediaLibraryResponse != enumC18475a) {
                                    mediaApiResponse5 = mediaApiResponse3;
                                    interfaceC21237p = interfaceC21237p3;
                                    mediaApiQueryCmd4 = mediaApiQueryCmd3;
                                    mediaApiRepositoryImpl5 = mediaApiRepositoryImpl4;
                                    mediaApiResponse6 = (MediaApiResponse) mediaLibraryResponse;
                                    if (!zIsExpired) {
                                        mediaApiRepositoryImpl5.adjustQueryCmdStatus(mediaApiResponse6, mediaApiQueryCmd4);
                                    }
                                    String str17 = mediaApiRepositoryImpl5.TAG;
                                    c132471.L$0 = mediaApiRepositoryImpl5;
                                    c132471.L$1 = mediaApiQueryCmd4;
                                    c132471.L$2 = interfaceC21237p;
                                    c132471.L$3 = mediaApiResponse5;
                                    c132471.Z$0 = zIsExpired;
                                    c132471.label = 7;
                                }
                            }
                        }
                        mediaApiResponse = mediaApiResponse3;
                        interfaceC21237p = interfaceC21237p3;
                        mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                        mediaApiQueryCmd = mediaApiQueryCmd3;
                        String str18 = mediaApiRepositoryImpl2.TAG;
                        mediaApiQueryCmd.getForceRefresh();
                        if (zIsExpired) {
                        }
                        long jCurrentTimeMillis10 = System.currentTimeMillis();
                        c132471.L$0 = mediaApiRepositoryImpl2;
                        c132471.L$1 = mediaApiQueryCmd;
                        c132471.L$2 = interfaceC21237p;
                        c132471.L$3 = mediaApiResponse;
                        c132471.J$0 = jCurrentTimeMillis10;
                        c132471.label = 8;
                        catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                        if (catalogResponse != enumC18475a) {
                            MediaApiResponse mediaApiResponse112 = mediaApiResponse;
                            mediaLibraryResponse = catalogResponse;
                            mediaApiQueryCmd5 = mediaApiQueryCmd;
                            mediaApiResponse7 = mediaApiResponse112;
                            mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                            String str19 = mediaApiRepositoryImpl2.TAG;
                            System.currentTimeMillis();
                            boolean zCheckIfCatalogueError5 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                            Set<Integer> sources10 = mediaApiQueryCmd5.getSources();
                            Objects.toString(mediaApiResponse8);
                            Objects.toString(sources10);
                            if (mediaApiResponse8 != null) {
                                if (mediaApiResponse7 == null) {
                                    MediaApiResponse mediaApiResponse113 = new MediaApiResponse();
                                    mediaApiResponse113.setQueryCmdStatus(new Integer(-1));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 14;
                                } else {
                                    mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                    c132471.L$0 = null;
                                    c132471.L$1 = null;
                                    c132471.L$2 = null;
                                    c132471.L$3 = null;
                                    c132471.label = 13;
                                }
                            } else if (mediaApiResponse7 == null) {
                                MediaApiResponse mediaApiResponse114 = new MediaApiResponse();
                                mediaApiResponse114.setQueryCmdStatus(new Integer(-1));
                                c132471.L$0 = null;
                                c132471.L$1 = null;
                                c132471.L$2 = null;
                                c132471.L$3 = null;
                                c132471.label = 14;
                            } else {
                                mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                c132471.L$0 = null;
                                c132471.L$1 = null;
                                c132471.L$2 = null;
                                c132471.L$3 = null;
                                c132471.label = 13;
                            }
                        }
                    }
                    break;
                } else {
                    mediaApiRepositoryImpl2 = this;
                    zIsExpired = zContains;
                    String str110 = mediaApiRepositoryImpl2.TAG;
                    mediaApiQueryCmd.getForceRefresh();
                    if (zIsExpired) {
                    }
                    long jCurrentTimeMillis11 = System.currentTimeMillis();
                    c132471.L$0 = mediaApiRepositoryImpl2;
                    c132471.L$1 = mediaApiQueryCmd;
                    c132471.L$2 = interfaceC21237p;
                    c132471.L$3 = mediaApiResponse;
                    c132471.J$0 = jCurrentTimeMillis11;
                    c132471.label = 8;
                    catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                    if (catalogResponse != enumC18475a) {
                        MediaApiResponse mediaApiResponse115 = mediaApiResponse;
                        mediaLibraryResponse = catalogResponse;
                        mediaApiQueryCmd5 = mediaApiQueryCmd;
                        mediaApiResponse7 = mediaApiResponse115;
                        mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                        String str111 = mediaApiRepositoryImpl2.TAG;
                        System.currentTimeMillis();
                        boolean zCheckIfCatalogueError6 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                        Set<Integer> sources11 = mediaApiQueryCmd5.getSources();
                        Objects.toString(mediaApiResponse8);
                        Objects.toString(sources11);
                        if (mediaApiResponse8 != null) {
                            if (mediaApiResponse7 == null) {
                                MediaApiResponse mediaApiResponse116 = new MediaApiResponse();
                                mediaApiResponse116.setQueryCmdStatus(new Integer(-1));
                                c132471.L$0 = null;
                                c132471.L$1 = null;
                                c132471.L$2 = null;
                                c132471.L$3 = null;
                                c132471.label = 14;
                            } else {
                                mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                                c132471.L$0 = null;
                                c132471.L$1 = null;
                                c132471.L$2 = null;
                                c132471.L$3 = null;
                                c132471.label = 13;
                            }
                        } else if (mediaApiResponse7 == null) {
                            MediaApiResponse mediaApiResponse117 = new MediaApiResponse();
                            mediaApiResponse117.setQueryCmdStatus(new Integer(-1));
                            c132471.L$0 = null;
                            c132471.L$1 = null;
                            c132471.L$2 = null;
                            c132471.L$3 = null;
                            c132471.label = 14;
                        } else {
                            mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                            c132471.L$0 = null;
                            c132471.L$1 = null;
                            c132471.L$2 = null;
                            c132471.L$3 = null;
                            c132471.label = 13;
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 4:
                zIsExpired = c132471.Z$0;
                MediaApiResponse mediaApiResponse20 = (MediaApiResponse) c132471.L$3;
                InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p8 = (InterfaceC21237p) c132471.L$2;
                MediaApiQueryCmd mediaApiQueryCmd12 = (MediaApiQueryCmd) c132471.L$1;
                MediaApiRepositoryImpl mediaApiRepositoryImpl11 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                mediaApiResponse3 = mediaApiResponse20;
                mediaApiRepositoryImpl3 = mediaApiRepositoryImpl11;
                mediaApiQueryCmd3 = mediaApiQueryCmd12;
                interfaceC21237p3 = interfaceC21237p8;
                mediaApiResponse4 = (MediaApiResponse) mediaLibraryResponse;
                String str112 = mediaApiRepositoryImpl3.TAG;
                System.currentTimeMillis();
                Objects.toString(mediaApiResponse4);
                if (mediaApiResponse4 != null) {
                    zIsExpired = mediaApiResponse4.isExpired();
                    mediaApiQueryCmd3.getShouldEmitExpired();
                    if (zIsExpired) {
                        break;
                    }
                    Set<Integer> mergeStrategy5 = mediaApiQueryCmd3.getMergeStrategy();
                    Set<Integer> sources12 = mediaApiQueryCmd3.getSources();
                    c132471.L$0 = mediaApiRepositoryImpl3;
                    c132471.L$1 = mediaApiQueryCmd3;
                    c132471.L$2 = interfaceC21237p3;
                    c132471.L$3 = mediaApiResponse3;
                    c132471.L$4 = mediaApiRepositoryImpl3;
                    c132471.Z$0 = zIsExpired;
                    c132471.label = 5;
                    mediaLibraryResponse = C0582E.m1137r(mediaApiResponse3, mediaApiResponse4, mergeStrategy5, sources12, c132471);
                    if (mediaLibraryResponse != enumC18475a) {
                        mediaApiRepositoryImpl4 = mediaApiRepositoryImpl3;
                        c132471.L$0 = mediaApiRepositoryImpl4;
                        c132471.L$1 = mediaApiQueryCmd3;
                        c132471.L$2 = interfaceC21237p3;
                        c132471.L$3 = mediaApiResponse3;
                        c132471.L$4 = null;
                        c132471.Z$0 = zIsExpired;
                        c132471.label = 6;
                        mediaLibraryResponse = mediaApiRepositoryImpl3.adjustMergedResponse((MediaApiResponse) mediaLibraryResponse, c132471);
                        if (mediaLibraryResponse != enumC18475a) {
                            mediaApiResponse5 = mediaApiResponse3;
                            interfaceC21237p = interfaceC21237p3;
                            mediaApiQueryCmd4 = mediaApiQueryCmd3;
                            mediaApiRepositoryImpl5 = mediaApiRepositoryImpl4;
                            mediaApiResponse6 = (MediaApiResponse) mediaLibraryResponse;
                            if (!zIsExpired) {
                                mediaApiRepositoryImpl5.adjustQueryCmdStatus(mediaApiResponse6, mediaApiQueryCmd4);
                            }
                            String str113 = mediaApiRepositoryImpl5.TAG;
                            c132471.L$0 = mediaApiRepositoryImpl5;
                            c132471.L$1 = mediaApiQueryCmd4;
                            c132471.L$2 = interfaceC21237p;
                            c132471.L$3 = mediaApiResponse5;
                            c132471.Z$0 = zIsExpired;
                            c132471.label = 7;
                        }
                        break;
                    }
                    return enumC18475a;
                }
                mediaApiResponse = mediaApiResponse3;
                interfaceC21237p = interfaceC21237p3;
                mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                mediaApiQueryCmd = mediaApiQueryCmd3;
                String str114 = mediaApiRepositoryImpl2.TAG;
                mediaApiQueryCmd.getForceRefresh();
                if (zIsExpired) {
                    break;
                }
                long jCurrentTimeMillis12 = System.currentTimeMillis();
                c132471.L$0 = mediaApiRepositoryImpl2;
                c132471.L$1 = mediaApiQueryCmd;
                c132471.L$2 = interfaceC21237p;
                c132471.L$3 = mediaApiResponse;
                c132471.J$0 = jCurrentTimeMillis12;
                c132471.label = 8;
                catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                if (catalogResponse != enumC18475a) {
                    MediaApiResponse mediaApiResponse118 = mediaApiResponse;
                    mediaLibraryResponse = catalogResponse;
                    mediaApiQueryCmd5 = mediaApiQueryCmd;
                    mediaApiResponse7 = mediaApiResponse118;
                    mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                    String str115 = mediaApiRepositoryImpl2.TAG;
                    System.currentTimeMillis();
                    boolean zCheckIfCatalogueError7 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                    Set<Integer> sources13 = mediaApiQueryCmd5.getSources();
                    Objects.toString(mediaApiResponse8);
                    Objects.toString(sources13);
                    if (mediaApiResponse8 != null) {
                        if (mediaApiResponse7 == null) {
                            MediaApiResponse mediaApiResponse119 = new MediaApiResponse();
                            mediaApiResponse119.setQueryCmdStatus(new Integer(-1));
                            c132471.L$0 = null;
                            c132471.L$1 = null;
                            c132471.L$2 = null;
                            c132471.L$3 = null;
                            c132471.label = 14;
                        } else {
                            mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                            c132471.L$0 = null;
                            c132471.L$1 = null;
                            c132471.L$2 = null;
                            c132471.L$3 = null;
                            c132471.label = 13;
                        }
                    } else if (mediaApiResponse7 == null) {
                        MediaApiResponse mediaApiResponse1110 = new MediaApiResponse();
                        mediaApiResponse1110.setQueryCmdStatus(new Integer(-1));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 14;
                    } else {
                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 13;
                    }
                    break;
                }
                return enumC18475a;
            case 5:
                zIsExpired = c132471.Z$0;
                mediaApiRepositoryImpl3 = (MediaApiRepositoryImpl) c132471.L$4;
                mediaApiResponse3 = (MediaApiResponse) c132471.L$3;
                interfaceC21237p3 = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd3 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl4 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                c132471.L$0 = mediaApiRepositoryImpl4;
                c132471.L$1 = mediaApiQueryCmd3;
                c132471.L$2 = interfaceC21237p3;
                c132471.L$3 = mediaApiResponse3;
                c132471.L$4 = null;
                c132471.Z$0 = zIsExpired;
                c132471.label = 6;
                mediaLibraryResponse = mediaApiRepositoryImpl3.adjustMergedResponse((MediaApiResponse) mediaLibraryResponse, c132471);
                if (mediaLibraryResponse != enumC18475a) {
                    mediaApiResponse5 = mediaApiResponse3;
                    interfaceC21237p = interfaceC21237p3;
                    mediaApiQueryCmd4 = mediaApiQueryCmd3;
                    mediaApiRepositoryImpl5 = mediaApiRepositoryImpl4;
                    mediaApiResponse6 = (MediaApiResponse) mediaLibraryResponse;
                    if (!zIsExpired) {
                        mediaApiRepositoryImpl5.adjustQueryCmdStatus(mediaApiResponse6, mediaApiQueryCmd4);
                    }
                    String str116 = mediaApiRepositoryImpl5.TAG;
                    c132471.L$0 = mediaApiRepositoryImpl5;
                    c132471.L$1 = mediaApiQueryCmd4;
                    c132471.L$2 = interfaceC21237p;
                    c132471.L$3 = mediaApiResponse5;
                    c132471.Z$0 = zIsExpired;
                    c132471.label = 7;
                    break;
                }
                return enumC18475a;
            case 6:
                zIsExpired = c132471.Z$0;
                mediaApiResponse5 = (MediaApiResponse) c132471.L$3;
                interfaceC21237p = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd4 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl5 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                mediaApiResponse6 = (MediaApiResponse) mediaLibraryResponse;
                if (!zIsExpired) {
                    mediaApiRepositoryImpl5.adjustQueryCmdStatus(mediaApiResponse6, mediaApiQueryCmd4);
                }
                String str117 = mediaApiRepositoryImpl5.TAG;
                c132471.L$0 = mediaApiRepositoryImpl5;
                c132471.L$1 = mediaApiQueryCmd4;
                c132471.L$2 = interfaceC21237p;
                c132471.L$3 = mediaApiResponse5;
                c132471.Z$0 = zIsExpired;
                c132471.label = 7;
                break;
            case 7:
                zIsExpired = c132471.Z$0;
                mediaApiResponse5 = (MediaApiResponse) c132471.L$3;
                interfaceC21237p = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd4 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl5 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                mediaApiResponse = mediaApiResponse5;
                mediaApiQueryCmd = mediaApiQueryCmd4;
                mediaApiRepositoryImpl2 = mediaApiRepositoryImpl5;
                String str118 = mediaApiRepositoryImpl2.TAG;
                mediaApiQueryCmd.getForceRefresh();
                if (zIsExpired) {
                    break;
                }
                long jCurrentTimeMillis13 = System.currentTimeMillis();
                c132471.L$0 = mediaApiRepositoryImpl2;
                c132471.L$1 = mediaApiQueryCmd;
                c132471.L$2 = interfaceC21237p;
                c132471.L$3 = mediaApiResponse;
                c132471.J$0 = jCurrentTimeMillis13;
                c132471.label = 8;
                catalogResponse = mediaApiRepositoryImpl2.getCatalogResponse(mediaApiQueryCmd, c132471);
                if (catalogResponse != enumC18475a) {
                    MediaApiResponse mediaApiResponse1111 = mediaApiResponse;
                    mediaLibraryResponse = catalogResponse;
                    mediaApiQueryCmd5 = mediaApiQueryCmd;
                    mediaApiResponse7 = mediaApiResponse1111;
                    mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                    String str119 = mediaApiRepositoryImpl2.TAG;
                    System.currentTimeMillis();
                    boolean zCheckIfCatalogueError8 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                    Set<Integer> sources14 = mediaApiQueryCmd5.getSources();
                    Objects.toString(mediaApiResponse8);
                    Objects.toString(sources14);
                    if (mediaApiResponse8 != null) {
                        if (mediaApiResponse7 == null) {
                            MediaApiResponse mediaApiResponse1112 = new MediaApiResponse();
                            mediaApiResponse1112.setQueryCmdStatus(new Integer(-1));
                            c132471.L$0 = null;
                            c132471.L$1 = null;
                            c132471.L$2 = null;
                            c132471.L$3 = null;
                            c132471.label = 14;
                        } else {
                            mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                            c132471.L$0 = null;
                            c132471.L$1 = null;
                            c132471.L$2 = null;
                            c132471.L$3 = null;
                            c132471.label = 13;
                        }
                    } else if (mediaApiResponse7 == null) {
                        MediaApiResponse mediaApiResponse1113 = new MediaApiResponse();
                        mediaApiResponse1113.setQueryCmdStatus(new Integer(-1));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 14;
                    } else {
                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 13;
                    }
                    break;
                }
                return enumC18475a;
            case 8:
                MediaApiResponse mediaApiResponse21 = (MediaApiResponse) c132471.L$3;
                InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p9 = (InterfaceC21237p) c132471.L$2;
                MediaApiQueryCmd mediaApiQueryCmd13 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                mediaApiResponse7 = mediaApiResponse21;
                mediaApiQueryCmd5 = mediaApiQueryCmd13;
                interfaceC21237p = interfaceC21237p9;
                mediaApiResponse8 = (MediaApiResponse) mediaLibraryResponse;
                String str1110 = mediaApiRepositoryImpl2.TAG;
                System.currentTimeMillis();
                boolean zCheckIfCatalogueError9 = mediaApiRepositoryImpl2.checkIfCatalogueError(mediaApiQueryCmd5.getSources(), mediaApiResponse8);
                Set<Integer> sources15 = mediaApiQueryCmd5.getSources();
                Objects.toString(mediaApiResponse8);
                Objects.toString(sources15);
                if (mediaApiResponse8 != null) {
                    if (mediaApiResponse7 == null) {
                        MediaApiResponse mediaApiResponse1114 = new MediaApiResponse();
                        mediaApiResponse1114.setQueryCmdStatus(new Integer(-1));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 14;
                    } else {
                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 13;
                    }
                    break;
                } else {
                    if (mediaApiResponse7 == null) {
                        MediaApiResponse mediaApiResponse1115 = new MediaApiResponse();
                        mediaApiResponse1115.setQueryCmdStatus(new Integer(-1));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 14;
                    } else {
                        mediaApiResponse7.setQueryCmdStatus(new Integer(0));
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.L$3 = null;
                        c132471.label = 13;
                    }
                    break;
                }
                return enumC18475a;
            case 9:
                mediaApiResponse9 = (MediaApiResponse) c132471.L$4;
                mediaApiResponse7 = (MediaApiResponse) c132471.L$3;
                InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p10 = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd6 = (MediaApiQueryCmd) c132471.L$1;
                MediaApiRepositoryImpl mediaApiRepositoryImpl12 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                interfaceC21237p4 = interfaceC21237p10;
                mediaApiRepositoryImpl6 = mediaApiRepositoryImpl12;
                jCurrentTimeMillis = System.currentTimeMillis();
                Set<Integer> mergeStrategy6 = mediaApiQueryCmd6.getMergeStrategy();
                Set<Integer> sources16 = mediaApiQueryCmd6.getSources();
                c132471.L$0 = mediaApiRepositoryImpl6;
                c132471.L$1 = mediaApiQueryCmd6;
                c132471.L$2 = interfaceC21237p4;
                c132471.L$3 = mediaApiRepositoryImpl6;
                c132471.L$4 = null;
                c132471.J$0 = jCurrentTimeMillis;
                c132471.label = 10;
                objM1137r = C0582E.m1137r(mediaApiResponse7, mediaApiResponse9, mergeStrategy6, sources16, c132471);
                if (objM1137r != enumC18475a) {
                    mediaApiQueryCmd7 = mediaApiQueryCmd6;
                    obj = objM1137r;
                    interfaceC21237p5 = interfaceC21237p4;
                    mediaApiRepositoryImpl7 = mediaApiRepositoryImpl6;
                    c132471.L$0 = mediaApiRepositoryImpl7;
                    c132471.L$1 = mediaApiQueryCmd7;
                    c132471.L$2 = interfaceC21237p5;
                    c132471.L$3 = null;
                    c132471.J$0 = jCurrentTimeMillis;
                    c132471.label = 11;
                    objAdjustMergedResponse = mediaApiRepositoryImpl6.adjustMergedResponse((MediaApiResponse) obj, c132471);
                    if (objAdjustMergedResponse != enumC18475a) {
                        MediaApiRepositoryImpl mediaApiRepositoryImpl13 = mediaApiRepositoryImpl7;
                        mediaLibraryResponse = objAdjustMergedResponse;
                        mediaApiRepositoryImpl8 = mediaApiRepositoryImpl13;
                        MediaApiResponse mediaApiResponse120 = (MediaApiResponse) mediaLibraryResponse;
                        String str20 = mediaApiRepositoryImpl8.TAG;
                        System.currentTimeMillis();
                        mediaApiRepositoryImpl8.adjustQueryCmdStatus(mediaApiResponse120, mediaApiQueryCmd7);
                        c132471.L$0 = null;
                        c132471.L$1 = null;
                        c132471.L$2 = null;
                        c132471.label = 12;
                    }
                    break;
                }
                return enumC18475a;
            case 10:
                long j10 = c132471.J$0;
                mediaApiRepositoryImpl6 = (MediaApiRepositoryImpl) c132471.L$3;
                InterfaceC21237p<? super MediaApiResponse, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p11 = (InterfaceC21237p) c132471.L$2;
                MediaApiQueryCmd mediaApiQueryCmd14 = (MediaApiQueryCmd) c132471.L$1;
                MediaApiRepositoryImpl mediaApiRepositoryImpl14 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                obj = mediaLibraryResponse;
                mediaApiRepositoryImpl7 = mediaApiRepositoryImpl14;
                jCurrentTimeMillis = j10;
                interfaceC21237p5 = interfaceC21237p11;
                mediaApiQueryCmd7 = mediaApiQueryCmd14;
                c132471.L$0 = mediaApiRepositoryImpl7;
                c132471.L$1 = mediaApiQueryCmd7;
                c132471.L$2 = interfaceC21237p5;
                c132471.L$3 = null;
                c132471.J$0 = jCurrentTimeMillis;
                c132471.label = 11;
                objAdjustMergedResponse = mediaApiRepositoryImpl6.adjustMergedResponse((MediaApiResponse) obj, c132471);
                if (objAdjustMergedResponse != enumC18475a) {
                    MediaApiRepositoryImpl mediaApiRepositoryImpl15 = mediaApiRepositoryImpl7;
                    mediaLibraryResponse = objAdjustMergedResponse;
                    mediaApiRepositoryImpl8 = mediaApiRepositoryImpl15;
                    MediaApiResponse mediaApiResponse121 = (MediaApiResponse) mediaLibraryResponse;
                    String str21 = mediaApiRepositoryImpl8.TAG;
                    System.currentTimeMillis();
                    mediaApiRepositoryImpl8.adjustQueryCmdStatus(mediaApiResponse121, mediaApiQueryCmd7);
                    c132471.L$0 = null;
                    c132471.L$1 = null;
                    c132471.L$2 = null;
                    c132471.label = 12;
                    break;
                }
                return enumC18475a;
            case 11:
                interfaceC21237p5 = (InterfaceC21237p) c132471.L$2;
                mediaApiQueryCmd7 = (MediaApiQueryCmd) c132471.L$1;
                mediaApiRepositoryImpl8 = (MediaApiRepositoryImpl) c132471.L$0;
                C8541r.m11034b(mediaLibraryResponse);
                MediaApiResponse mediaApiResponse122 = (MediaApiResponse) mediaLibraryResponse;
                String str22 = mediaApiRepositoryImpl8.TAG;
                System.currentTimeMillis();
                mediaApiRepositoryImpl8.adjustQueryCmdStatus(mediaApiResponse122, mediaApiQueryCmd7);
                c132471.L$0 = null;
                c132471.L$1 = null;
                c132471.L$2 = null;
                c132471.label = 12;
                break;
            case 12:
                C8541r.m11034b(mediaLibraryResponse);
                return Unit.f64582a;
            case 13:
                C8541r.m11034b(mediaLibraryResponse);
                return Unit.f64582a;
            case 14:
                C8541r.m11034b(mediaLibraryResponse);
                return Unit.f64582a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object queryCatalogRecommendations(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C132481 c132481;
        Recommendation recommendation;
        Recommendation recommendation2;
        MediaApiResponse mediaApiResponse;
        MediaEntity[] data;
        MediaApiResponse mediaApiResponse2;
        Recommendation recommendation3;
        MediaEntity[] data2;
        MediaApiRepositoryImpl mediaApiRepositoryImpl = this;
        if (continuation instanceof C132481) {
            c132481 = (C132481) continuation;
            int i10 = c132481.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132481.label = i10 - Integer.MIN_VALUE;
            } else {
                c132481 = mediaApiRepositoryImpl.new C132481(continuation);
            }
        } else {
            c132481 = mediaApiRepositoryImpl.new C132481(continuation);
        }
        Object obj = c132481.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132481.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = mediaApiQueryCmd.getMediaEntity();
            C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation");
            Recommendation recommendation4 = (Recommendation) mediaEntity;
            LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(mediaApiQueryCmd.getUrlQueryParams());
            linkedHashMapM14321B.put("types", C10083v.m14454j0(MediaApiGsonKt.getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES(), ",", null, null, null, 62));
            recommendation4.getId();
            recommendation4.getParentId();
            if (recommendation4.getId() == null || recommendation4.getParentId() == null) {
                InterfaceC24474a mediaApi = mediaApiRepositoryImpl.getMediaApi();
                c132481.L$0 = mediaApiRepositoryImpl;
                c132481.L$1 = recommendation4;
                c132481.label = 3;
                Object objMo30600b = mediaApi.mo30600b(linkedHashMapM14321B, c132481);
                if (objMo30600b != enumC18475a) {
                    recommendation = recommendation4;
                    obj = objMo30600b;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null) {
                        data = mediaApiResponse.getData();
                    } else {
                        data = null;
                    }
                    if (data == null) {
                    }
                    recommendation2 = recommendation;
                }
            } else if (mediaApiQueryCmd.getSeeAll()) {
                InterfaceC24474a mediaApi2 = mediaApiRepositoryImpl.getMediaApi();
                String id2 = recommendation4.getId();
                C19981l.m26522d(id2);
                Map<String, String> urlQueryParams = mediaApiQueryCmd.getUrlQueryParams();
                c132481.L$0 = recommendation4;
                c132481.label = 1;
                Object objMo30581L = mediaApi2.mo30581L(c132481, id2, urlQueryParams);
                if (objMo30581L != enumC18475a) {
                    obj = objMo30581L;
                    recommendation2 = recommendation4;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            } else {
                c132481.L$0 = recommendation4;
                c132481.label = 2;
                Object objRefreshRecommendation = mediaApiRepositoryImpl.refreshRecommendation(recommendation4, linkedHashMapM14321B, c132481);
                if (objRefreshRecommendation != enumC18475a) {
                    obj = objRefreshRecommendation;
                    recommendation2 = recommendation4;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            recommendation2 = (Recommendation) c132481.L$0;
            C8541r.m11034b(obj);
            mediaApiResponse = (MediaApiResponse) obj;
        } else if (i11 != 2) {
            if (i11 == 3) {
                Recommendation recommendation5 = (Recommendation) c132481.L$1;
                MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c132481.L$0;
                C8541r.m11034b(obj);
                recommendation = recommendation5;
                mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
                mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null) {
                    data = mediaApiResponse.getData();
                } else {
                    data = null;
                }
                if (data == null && data.length != 0 && recommendation.getParentId() != null) {
                    String str = mediaApiRepositoryImpl.TAG;
                    recommendation.getParentId();
                    c132481.L$0 = recommendation;
                    c132481.L$1 = mediaApiResponse;
                    c132481.label = 4;
                    if (mediaApiRepositoryImpl.clearRecommendationsCache(c132481) != enumC18475a) {
                        mediaApiResponse2 = mediaApiResponse;
                        recommendation3 = recommendation;
                    }
                    return enumC18475a;
                }
                recommendation2 = recommendation;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse2 = (MediaApiResponse) c132481.L$1;
                recommendation3 = (Recommendation) c132481.L$0;
                C8541r.m11034b(obj);
            }
            mediaApiResponse = mediaApiResponse2;
            recommendation2 = recommendation3;
        } else {
            recommendation2 = (Recommendation) c132481.L$0;
            C8541r.m11034b(obj);
            mediaApiResponse = (MediaApiResponse) obj;
        }
        String parentId = recommendation2.getParentId();
        if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
            for (MediaEntity mediaEntity2 : data2) {
                if (mediaEntity2 instanceof Recommendation) {
                    ((Recommendation) mediaEntity2).setParentId(parentId);
                }
            }
        }
        return mediaApiResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryEntityLibraryMetadata(MediaEntity mediaEntity, Continuation<? super MediaEntity> continuation) {
        C132501 c132501;
        MediaEntity[] data;
        if (continuation instanceof C132501) {
            c132501 = (C132501) continuation;
            int i10 = c132501.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132501.label = i10 - Integer.MIN_VALUE;
            } else {
                c132501 = new C132501(continuation);
            }
        } else {
            c132501 = new C132501(continuation);
        }
        Object objQueryLibraryEntityMetadata = c132501.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132501.label;
        boolean z10 = true;
        MediaEntity mediaEntity2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objQueryLibraryEntityMetadata);
            if (mediaEntity != null) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                boolean z11 = (libraryAttributes != null ? new Long(libraryAttributes.getPersistentId()) : null) != null;
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                boolean z12 = (libraryAttributes2 != null ? libraryAttributes2.getCloudId() : null) != null;
                mediaEntity.getType();
                boolean z13 = C0584G.m1152j(mediaEntity) || z11 || z12;
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if ((mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) && z13) {
                    ArrayList arrayListM1163u = C0584G.m1163u(mediaEntity);
                    C3651d c3651d = arrayListM1163u != null ? (C3651d) C10083v.m14446b0(arrayListM1163u) : null;
                    c132501.L$0 = this;
                    c132501.label = 1;
                    objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(c3651d, false, c132501);
                    if (objQueryLibraryEntityMetadata == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    C4060K.m6151c(Log.e(this.TAG, "queryEntityLibraryMetadata() ERROR invalid id"));
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (MediaApiRepositoryImpl) c132501.L$0;
        C8541r.m11034b(objQueryLibraryEntityMetadata);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryLibraryEntityMetadata;
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data2 != null) {
            if (!(data2.length == 0)) {
                z10 = false;
            }
        }
        if (z10) {
            C4060K.m6151c(Log.e(this.TAG, "queryEntityLibraryMetadata() ERROR MediaLibrary could not find the correct id"));
            return null;
        }
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            mediaEntity2 = data[0];
        }
        Unit unit = Unit.f64582a;
        return mediaEntity2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bf, code lost:
    
        if (r9 == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object queryFromCache(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C132531 c132531;
        String id2;
        String type;
        if (continuation instanceof C132531) {
            c132531 = (C132531) continuation;
            int i10 = c132531.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132531.label = i10 - Integer.MIN_VALUE;
            } else {
                c132531 = new C132531(continuation);
            }
        } else {
            c132531 = new C132531(continuation);
        }
        Object objQueryEntityLibraryMetadata = c132531.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132531.label;
        if (i11 == 0) {
            C8541r.m11034b(objQueryEntityLibraryMetadata);
            if (mediaApiQueryCmd.getMediaEntity() != null || mediaApiQueryCmd.isCustomPath()) {
                MediaEntity mediaEntity = mediaApiQueryCmd.getMediaEntity();
                if (mediaEntity != null) {
                    mediaEntity.getType();
                }
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                mediaApiQueryCmd.getPath();
                InterfaceC21536c interfaceC21536cMo16862b = this.cache.mo16862b();
                if (mediaEntity instanceof Recommendation) {
                    c132531.label = 1;
                    Object objQueryRecommendationFromCache = queryRecommendationFromCache((Recommendation) mediaEntity, c132531);
                    if (objQueryRecommendationFromCache != enumC18475a) {
                        return objQueryRecommendationFromCache;
                    }
                } else {
                    if (mediaApiQueryCmd.isCustomPath()) {
                        return C0584G.m1144b(C0354c.m568l(interfaceC21536cMo16862b.mo28233h(mediaApiQueryCmd.getUrlQueryParams().hashCode(), mediaApiQueryCmd.getPath())));
                    }
                    id2 = mediaEntity != null ? mediaEntity.getId() : null;
                    type = mediaEntity != null ? mediaEntity.getType() : null;
                    if (C0584G.m1151i(id2)) {
                        c132531.L$0 = this;
                        c132531.L$1 = mediaApiQueryCmd;
                        c132531.L$2 = type;
                        c132531.label = 2;
                        objQueryEntityLibraryMetadata = queryEntityLibraryMetadata(mediaEntity, c132531);
                    }
                    if (C0584G.m1151i(id2)) {
                        String str = this.TAG;
                        return null;
                    }
                    if (type == null) {
                        String str2 = this.TAG;
                        return null;
                    }
                    String str3 = this.TAG;
                    try {
                        InterfaceC21536c interfaceC21536cMo16862b2 = this.cache.mo16862b();
                        C19981l.m26522d(id2);
                        C21534a c21534aMo28230e = interfaceC21536cMo16862b2.mo28230e(mediaApiQueryCmd.getUrlQueryParams().hashCode(), id2, type);
                        mediaApiQueryCmd.getUrlQueryParams().hashCode();
                        return C0584G.m1144b(C0354c.m568l(c21534aMo28230e));
                    } catch (Exception e10) {
                        e10.toString();
                    }
                }
                return enumC18475a;
            }
            return null;
        }
        if (i11 == 1) {
            C8541r.m11034b(objQueryEntityLibraryMetadata);
            return objQueryEntityLibraryMetadata;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str4 = (String) c132531.L$2;
        mediaApiQueryCmd = (MediaApiQueryCmd) c132531.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132531.L$0;
        C8541r.m11034b(objQueryEntityLibraryMetadata);
        type = str4;
        this = mediaApiRepositoryImpl;
        MediaEntity mediaEntity2 = (MediaEntity) objQueryEntityLibraryMetadata;
        id2 = mediaEntity2 != null ? mediaEntity2.getId() : null;
        if (C0584G.m1151i(id2)) {
            String str5 = this.TAG;
            return null;
        }
        if (type == null) {
            String str6 = this.TAG;
            return null;
        }
        String str7 = this.TAG;
        InterfaceC21536c interfaceC21536cMo16862b3 = this.cache.mo16862b();
        C19981l.m26522d(id2);
        C21534a c21534aMo28230e2 = interfaceC21536cMo16862b3.mo28230e(mediaApiQueryCmd.getUrlQueryParams().hashCode(), id2, type);
        mediaApiQueryCmd.getUrlQueryParams().hashCode();
        return C0584G.m1144b(C0354c.m568l(c21534aMo28230e2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x0127  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ea, code lost:
    
        if (r12 == r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011c, code lost:
    
        if (r12 == r0) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object queryFromCatalog(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C132541 c132541;
        String type;
        String id2;
        String str;
        if (continuation instanceof C132541) {
            c132541 = (C132541) continuation;
            int i10 = c132541.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132541.label = i10 - Integer.MIN_VALUE;
            } else {
                c132541 = new C132541(continuation);
            }
        } else {
            c132541 = new C132541(continuation);
        }
        C132541 c132542 = c132541;
        Object objQueryEntityLibraryMetadata = c132542.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132542.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(objQueryEntityLibraryMetadata);
                return objQueryEntityLibraryMetadata;
            }
            if (i11 == 2) {
                C8541r.m11034b(objQueryEntityLibraryMetadata);
                return objQueryEntityLibraryMetadata;
            }
            if (i11 == 3) {
                String str2 = (String) c132542.L$2;
                mediaApiQueryCmd = (MediaApiQueryCmd) c132542.L$1;
                MediaApiRepositoryImpl mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132542.L$0;
                C8541r.m11034b(objQueryEntityLibraryMetadata);
                type = str2;
                this = mediaApiRepositoryImpl;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (MediaApiRepositoryImpl) c132542.L$0;
                C8541r.m11034b(objQueryEntityLibraryMetadata);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryEntityLibraryMetadata;
            String str3 = this.TAG;
            Objects.toString(mediaApiResponse);
            return mediaApiResponse;
        }
        C8541r.m11034b(objQueryEntityLibraryMetadata);
        if (mediaApiQueryCmd.getMediaEntity() != null || mediaApiQueryCmd.isCustomPath()) {
            if (mediaApiQueryCmd.isCustomPath()) {
                InterfaceC24474a mediaApi = getMediaApi();
                String path = mediaApiQueryCmd.getPath();
                Map<String, String> urlQueryParams = mediaApiQueryCmd.getUrlQueryParams();
                c132542.label = 1;
                Object objMo30571G = mediaApi.mo30571G(path, urlQueryParams, c132542);
                if (objMo30571G != enumC18475a) {
                    return objMo30571G;
                }
            } else {
                MediaEntity mediaEntity = mediaApiQueryCmd.getMediaEntity();
                String type2 = mediaEntity != null ? mediaEntity.getType() : null;
                if (type2 != null && type2.length() != 0) {
                    MediaEntity mediaEntity2 = mediaApiQueryCmd.getMediaEntity();
                    type = mediaEntity2 != null ? mediaEntity2.getType() : null;
                    if (type != null && type.length() != 0) {
                        id2 = mediaEntity2.getId();
                        if (type.equals(Type.PERSONAL_RECOMMENDATIONS.getType())) {
                            c132542.label = 2;
                            Object objQueryCatalogRecommendations = queryCatalogRecommendations(mediaApiQueryCmd, c132542);
                            if (objQueryCatalogRecommendations != enumC18475a) {
                                return objQueryCatalogRecommendations;
                            }
                        } else if (C0584G.m1151i(id2)) {
                            c132542.L$0 = this;
                            c132542.L$1 = mediaApiQueryCmd;
                            c132542.L$2 = type;
                            c132542.label = 3;
                            objQueryEntityLibraryMetadata = queryEntityLibraryMetadata(mediaEntity2, c132542);
                        } else {
                            str = id2;
                            if (!C0584G.m1151i(str)) {
                                String str4 = this.TAG;
                            } else {
                                String str5 = type;
                                InterfaceC24474a mediaApi2 = this.getMediaApi();
                                C19981l.m26522d(str);
                                String path2 = mediaApiQueryCmd.getPath();
                                Map<String, String> urlQueryParams2 = mediaApiQueryCmd.getUrlQueryParams();
                                c132542.L$0 = this;
                                c132542.L$1 = str5;
                                c132542.L$2 = str;
                                c132542.label = 4;
                                objQueryEntityLibraryMetadata = mediaApi2.mo30608f(str5, str, path2, urlQueryParams2, c132542);
                            }
                        }
                    }
                }
            }
            return enumC18475a;
        }
        return null;
        MediaEntity mediaEntity3 = (MediaEntity) objQueryEntityLibraryMetadata;
        id2 = mediaEntity3 != null ? mediaEntity3.getId() : null;
        str = id2;
        if (!C0584G.m1151i(str)) {
            String str6 = this.TAG;
            return null;
        }
        String str7 = type;
        InterfaceC24474a mediaApi3 = this.getMediaApi();
        C19981l.m26522d(str);
        String path3 = mediaApiQueryCmd.getPath();
        Map<String, String> urlQueryParams3 = mediaApiQueryCmd.getUrlQueryParams();
        c132542.L$0 = this;
        c132542.L$1 = str7;
        c132542.L$2 = str;
        c132542.label = 4;
        objQueryEntityLibraryMetadata = mediaApi3.mo30608f(str7, str, path3, urlQueryParams3, c132542);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:136:0x02d2 A[Catch: Exception -> 0x026d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x026d, blocks: (B:98:0x0201, B:108:0x021b, B:118:0x026f, B:102:0x020b, B:122:0x028a, B:125:0x02ae, B:136:0x02d2), top: B:175:0x0201 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0302  */
    /* JADX WARN: Code duplicated, block: B:185:0x034f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0125 A[Catch: CancellationException -> 0x01be, TryCatch #6 {CancellationException -> 0x01be, blocks: (B:159:0x034f, B:49:0x011f, B:51:0x0125, B:53:0x0132), top: B:185:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d0 A[Catch: Exception -> 0x0328, TRY_LEAVE, TryCatch #7 {Exception -> 0x0328, blocks: (B:72:0x01c5, B:134:0x02c7, B:138:0x02e0, B:77:0x01d0), top: B:187:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [com.apple.android.medialibrary.library.MediaLibrary, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27, types: [com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v34, types: [com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd] */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v24, types: [com.apple.android.medialibrary.library.MediaLibrary] */
    /* JADX WARN: Type inference failed for: r12v28, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v17, types: [com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v22, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl] */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v6, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17, types: [M6.d] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v38, types: [M6.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v45, types: [com.apple.android.medialibrary.library.MediaLibrary] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x023d -> B:112:0x0246). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x027b -> B:114:0x025f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:145:0x030d -> B:146:0x0316). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x0348 -> B:158:0x034d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016f -> B:158:0x034d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0192 -> B:158:0x034d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object queryFromMediaLibrary(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r21, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.queryFromMediaLibrary(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(C3651d c3651d, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        C132561 c132561;
        if (continuation instanceof C132561) {
            c132561 = (C132561) continuation;
            int i10 = c132561.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132561.label = i10 - Integer.MIN_VALUE;
            } else {
                c132561 = new C132561(continuation);
            }
        } else {
            c132561 = new C132561(continuation);
        }
        Object objM32195c = c132561.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132561.label;
        if (i11 == 0) {
            C8541r.m11034b(objM32195c);
            Objects.toString(c3651d);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo15094r()) {
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = c10503a.mo15063C(c3651d, null);
                    C0720v c0720v = new C0720v(this, 4);
                    c132561.Z$0 = z10;
                    c132561.label = 1;
                    objM32195c = C25772j.m32195c(abstractC25927mMo15063C, c0720v, c132561);
                    if (objM32195c == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z10 = c132561.Z$0;
        C8541r.m11034b(objM32195c);
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32195c;
        if (abstractC10525l != null) {
            return C0584G.m1158p(abstractC10525l, z10, null, 4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10525l queryLibraryEntityMetadata$lambda$3(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        C19981l.m26525g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryRecommendationFromCache(Recommendation recommendation, Continuation<? super MediaApiResponse> continuation) {
        return C4101g.m6224f(this.recommendationsCacheDispatcher, new C132572(recommendation, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshRecommendation(Recommendation recommendation, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        return C4101g.m6224f(this.recommendationsCacheDispatcher, new C132582(map, this, recommendation, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object trimCacheIfNeeded(Continuation<? super Unit> continuation) {
        InterfaceC21536c interfaceC21536cMo16862b = this.cache.mo16862b();
        Long lMo28227b = interfaceC21536cMo16862b.mo28227b();
        if ((lMo28227b != null ? lMo28227b.longValue() : 0L) >= this.maxCacheSizeInBytes) {
            List<C21534a> listMo28232g = interfaceC21536cMo16862b.mo28232g();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (C21534a c21534a : listMo28232g) {
                if (!linkedHashMap.containsKey(c21534a.m28225a())) {
                    linkedHashMap.put(c21534a.m28225a(), new ArrayList());
                }
                List list = (List) linkedHashMap.get(c21534a.m28225a());
                if (list != null) {
                    String str = c21534a.f69846a;
                    if (str == null) {
                        C19981l.m26531m("id");
                        throw null;
                    }
                    list.add(str);
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                interfaceC21536cMo16862b.mo28228c((String) entry.getKey(), (List) entry.getValue());
            }
        }
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public MediaApiPlaylistSession createMediaApiPlaylistEditSession(MediaApiRepository.PlaylistEditSessionType playlistEditSessionType, InterfaceC4052G scope, long playlistId, AbstractC10525l svQueryResults, long parentPid) {
        C19981l.m26525g(playlistEditSessionType, "playlistEditSessionType");
        C19981l.m26525g(scope, "scope");
        return new MediaApiPlaylistSession(playlistEditSessionType, scope, playlistId, svQueryResults, parentPid);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession(InterfaceC4052G scope, MediaApiResponse mediaApiResponseForSearch, Boolean onlyDownloads) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(mediaApiResponseForSearch, "mediaApiResponseForSearch");
        return new MediaApiPlaylistSearchSessionImpl(scope, mediaApiResponseForSearch, onlyDownloads);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public MediaApiSearchSession createMediaApiSearchSession(MediaApiRepository.SearchSessionType searchSessionType, InterfaceC4052G scope, InterfaceC3919g mediaLibraryQueryParams) {
        C19981l.m26525g(searchSessionType, "searchSessionType");
        C19981l.m26525g(scope, "scope");
        return new MediaApiSearchSessionImpl(searchSessionType, this.mediaApi, scope);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public AbstractC9138H<MediaApiResponse> getEntities(String type, List<String> ids, Map<String, String> queryParams) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(ids, "ids");
        C19981l.m26525g(queryParams, "queryParams");
        C7858c c7858c = C4087Y.f13770a;
        return CoroutineLiveDataKt.m12768a(ExecutorC7857b.f26834b, new C132411(ids, this, type, queryParams, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009d, code lost:
    
        if (r13 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d0, code lost:
    
        if (r13 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e2, code lost:
    
        if (r13 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fe, code lost:
    
        if (p053C9.C0582E.m1128i(r12, r0) == r1) goto L42;
     */
    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getEntitiesWithIds(String str, List<String> list, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        C132421 c132421;
        long jCurrentTimeMillis;
        MediaApiResponse mediaApiResponse;
        MediaApiRepositoryImpl mediaApiRepositoryImpl;
        MediaApiResponse mediaApiResponse2;
        if (continuation instanceof C132421) {
            c132421 = (C132421) continuation;
            int i10 = c132421.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132421.label = i10 - Integer.MIN_VALUE;
            } else {
                c132421 = new C132421(continuation);
            }
        } else {
            c132421 = new C132421(continuation);
        }
        Object objMo30573H = c132421.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132421.label;
        if (i11 == 0) {
            C8541r.m11034b(objMo30573H);
            jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC24474a mediaApi = getMediaApi();
            if (C19981l.m26521c(str, Type.EDITORIAL_ITEMS.getType())) {
                c132421.L$0 = this;
                c132421.L$1 = str;
                c132421.J$0 = jCurrentTimeMillis;
                c132421.label = 1;
                objMo30573H = mediaApi.mo30606e(list, map, c132421);
            } else if (C19981l.m26521c(str, Type.SOCIAL_PROFILES.getType())) {
                String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
                Set setM14433R0 = C10083v.m14433R0(list);
                c132421.L$0 = this;
                c132421.L$1 = str;
                c132421.J$0 = jCurrentTimeMillis;
                c132421.label = 2;
                objMo30573H = mediaApi.mo30614i(setM14433R0, strStoreFrontLanguageOrDefault, c132421);
            } else {
                c132421.L$0 = this;
                c132421.L$1 = str;
                c132421.J$0 = jCurrentTimeMillis;
                c132421.label = 3;
                objMo30573H = mediaApi.mo30573H(str, list, map, c132421);
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            long j10 = c132421.J$0;
            String str2 = (String) c132421.L$1;
            MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c132421.L$0;
            C8541r.m11034b(objMo30573H);
            jCurrentTimeMillis = j10;
            str = str2;
            this = mediaApiRepositoryImpl2;
            mediaApiResponse = (MediaApiResponse) objMo30573H;
        } else if (i11 == 2) {
            long j11 = c132421.J$0;
            String str3 = (String) c132421.L$1;
            MediaApiRepositoryImpl mediaApiRepositoryImpl3 = (MediaApiRepositoryImpl) c132421.L$0;
            C8541r.m11034b(objMo30573H);
            jCurrentTimeMillis = j11;
            str = str3;
            this = mediaApiRepositoryImpl3;
            mediaApiResponse = (MediaApiResponse) objMo30573H;
        } else if (i11 == 3) {
            long j12 = c132421.J$0;
            String str4 = (String) c132421.L$1;
            MediaApiRepositoryImpl mediaApiRepositoryImpl4 = (MediaApiRepositoryImpl) c132421.L$0;
            C8541r.m11034b(objMo30573H);
            jCurrentTimeMillis = j12;
            str = str4;
            this = mediaApiRepositoryImpl4;
            mediaApiResponse = (MediaApiResponse) objMo30573H;
        } else {
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaApiResponse2 = (MediaApiResponse) c132421.L$2;
            mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c132421.L$0;
            C8541r.m11034b(objMo30573H);
        }
        String str5 = mediaApiRepositoryImpl.TAG;
        System.currentTimeMillis();
        return mediaApiResponse2;
        String str6 = str;
        mediaApiRepositoryImpl = this;
        mediaApiResponse2 = mediaApiResponse;
        if (mediaApiResponse2 != null && (r12 = mediaApiResponse2.getData()) != null) {
            c132421.L$0 = mediaApiRepositoryImpl;
            c132421.L$1 = str6;
            c132421.L$2 = mediaApiResponse2;
            c132421.J$0 = jCurrentTimeMillis;
            c132421.label = 4;
        }
        String str7 = mediaApiRepositoryImpl.TAG;
        System.currentTimeMillis();
        return mediaApiResponse2;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public AbstractC9138H<MediaApiResponse> getEntity(String type, String id2, Map<String, String> queryParams) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(queryParams, "queryParams");
        C7858c c7858c = C4087Y.f13770a;
        return CoroutineLiveDataKt.m12768a(ExecutorC7857b.f26834b, new C132431(id2, type, queryParams, null));
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0093, code lost:
    
        if (r4 == r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ab, code lost:
    
        if (r4 == r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
    
        if (r4 == r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cf, code lost:
    
        if (r4 == r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e1, code lost:
    
        if (r4 == r7) goto L62;
     */
    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getGroupResponse(MediaApiQueryCmd mediaApiQueryCmd, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        C132441 c132441;
        MediaApiResponse mediaApiResponse;
        if (continuation instanceof C132441) {
            c132441 = (C132441) continuation;
            int i10 = c132441.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132441.label = i10 - Integer.MIN_VALUE;
            } else {
                c132441 = new C132441(continuation);
            }
        } else {
            c132441 = new C132441(continuation);
        }
        Object objMo30640w = c132441.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c132441.label) {
            case 0:
                C8541r.m11034b(objMo30640w);
                MediaApiRepository.GroupType groupType = mediaApiQueryCmd.getGroupType();
                mediaApiQueryCmd.getGroupingId();
                Objects.toString(groupType);
                InterfaceC24474a interfaceC24474aM1577i = C0911a.m1577i();
                if (mediaApiQueryCmd.getGroupingId() == null || mediaApiQueryCmd.getGroupType() == null) {
                    return null;
                }
                MediaApiRepository.GroupType groupType2 = mediaApiQueryCmd.getGroupType();
                int i11 = groupType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[groupType2.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        String groupingId = mediaApiQueryCmd.getGroupingId();
                        c132441.label = 2;
                        objMo30640w = ((C24445Q) interfaceC24474aM1577i).m30643x0(c132441, groupingId, map);
                    } else if (i11 == 3) {
                        String groupingId2 = mediaApiQueryCmd.getGroupingId();
                        c132441.label = 3;
                        objMo30640w = ((C24445Q) interfaceC24474aM1577i).mo30605d0(c132441, groupingId2, map);
                    } else if (i11 == 4) {
                        String groupingId3 = mediaApiQueryCmd.getGroupingId();
                        c132441.label = 4;
                        objMo30640w = ((C24445Q) interfaceC24474aM1577i).mo30627o0(c132441, groupingId3, map);
                    } else {
                        if (i11 != 5) {
                            throw new C8537n();
                        }
                        String groupingId4 = mediaApiQueryCmd.getGroupingId();
                        c132441.label = 5;
                        objMo30640w = ((C24445Q) interfaceC24474aM1577i).mo30591T(c132441, groupingId4, map);
                    }
                    break;
                } else {
                    String groupingId5 = mediaApiQueryCmd.getGroupingId();
                    c132441.label = 1;
                    objMo30640w = ((C24445Q) interfaceC24474aM1577i).mo30640w(c132441, groupingId5, map);
                    break;
                }
                return enumC18475a;
            case 1:
                C8541r.m11034b(objMo30640w);
                mediaApiResponse = (MediaApiResponse) objMo30640w;
                c132441.L$0 = mediaApiResponse;
                c132441.label = 6;
                if (C0582E.m1124e(mediaApiResponse, c132441) == enumC18475a) {
                    return enumC18475a;
                }
                return mediaApiResponse;
            case 2:
                C8541r.m11034b(objMo30640w);
                mediaApiResponse = (MediaApiResponse) objMo30640w;
                c132441.L$0 = mediaApiResponse;
                c132441.label = 6;
                if (C0582E.m1124e(mediaApiResponse, c132441) == enumC18475a) {
                    return enumC18475a;
                }
                return mediaApiResponse;
            case 3:
                C8541r.m11034b(objMo30640w);
                mediaApiResponse = (MediaApiResponse) objMo30640w;
                c132441.L$0 = mediaApiResponse;
                c132441.label = 6;
                if (C0582E.m1124e(mediaApiResponse, c132441) == enumC18475a) {
                    return enumC18475a;
                }
                return mediaApiResponse;
            case 4:
                C8541r.m11034b(objMo30640w);
                mediaApiResponse = (MediaApiResponse) objMo30640w;
                c132441.L$0 = mediaApiResponse;
                c132441.label = 6;
                if (C0582E.m1124e(mediaApiResponse, c132441) == enumC18475a) {
                    return enumC18475a;
                }
                return mediaApiResponse;
            case 5:
                C8541r.m11034b(objMo30640w);
                mediaApiResponse = (MediaApiResponse) objMo30640w;
                c132441.L$0 = mediaApiResponse;
                c132441.label = 6;
                if (C0582E.m1124e(mediaApiResponse, c132441) == enumC18475a) {
                    return enumC18475a;
                }
                return mediaApiResponse;
            case 6:
                MediaApiResponse mediaApiResponse2 = (MediaApiResponse) c132441.L$0;
                C8541r.m11034b(objMo30640w);
                return mediaApiResponse2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public AbstractC9138H<MediaApiResponse> queryEntity(MediaApiQueryCmd queryCmd) {
        C19981l.m26525g(queryCmd, "queryCmd");
        C7858c c7858c = C4087Y.f13770a;
        return CoroutineLiveDataKt.m12768a(ExecutorC7857b.f26834b, new C132491(queryCmd, null));
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public InterfaceC4864g<MediaApiResponse> queryEntityWithFlow(MediaApiQueryCmd queryCmd) {
        C19981l.m26525g(queryCmd, "queryCmd");
        C4902z c4902z = new C4902z(new C4877m0(new C132511(queryCmd, this, null)), new C132522(null));
        C7858c c7858c = C4087Y.f13770a;
        return C12947Q0.m16696z(c4902z, ExecutorC7857b.f26834b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r5.mo30617j0(r0) == r1) goto L21;
     */
    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object reset(Continuation<? super Unit> continuation) {
        C132591 c132591;
        if (continuation instanceof C132591) {
            c132591 = (C132591) continuation;
            int i10 = c132591.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132591.label = i10 - Integer.MIN_VALUE;
            } else {
                c132591 = new C132591(continuation);
            }
        } else {
            c132591 = new C132591(continuation);
        }
        Object obj = c132591.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132591.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c132591.L$0 = this;
            c132591.label = 1;
            if (clearRecommendationsCache(c132591) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = (MediaApiRepositoryImpl) c132591.L$0;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        InterfaceC24474a mediaApi = this.getMediaApi();
        c132591.L$0 = null;
        c132591.label = 2;
    }

    public /* synthetic */ MediaApiRepositoryImpl(InterfaceC24474a interfaceC24474a, MediaApiCache mediaApiCache, int i10, InterfaceC23130a interfaceC23130a, int i11, C19976g c19976g) {
        this(interfaceC24474a, mediaApiCache, (i11 & 4) != 0 ? 10485760 : i10, interfaceC23130a);
    }
}

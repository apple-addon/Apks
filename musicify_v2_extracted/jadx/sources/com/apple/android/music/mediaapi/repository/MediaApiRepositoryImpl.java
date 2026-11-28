package com.apple.android.music.mediaapi.repository;

import C9.C1012e;
import C9.E;
import Ck.C1036v;
import F6.g;
import H.C1151a;
import M6.d;
import N6.f;
import N6.h;
import Nj.AbstractC1704i0;
import Nj.C1699g;
import Nj.G;
import Nj.K;
import Nj.Y;
import Qj.C1850z;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.m0;
import android.database.sqlite.SQLiteFullException;
import android.util.Log;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.I;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.library3.Q0;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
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
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.L;
import p042bi.n;
import p042bi.v;
import p042bi.y;
import p042bi.z;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;
import p319p9.k;
import p455w9.InterfaceC6589a;
import p515z9.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J.\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@¢\u0006\u0004\b1\u00102J<\u00107\u001a\u0004\u0018\u00010\u00182\u0006\u00103\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0018092\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b:\u0010;J;\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\u0006\u0010<\u001a\u00020/2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b=\u0010>JA\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b?\u0010@J>\u0010E\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2$\u0010D\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0B\u0012\u0006\u0012\u0004\u0018\u00010C0AH\u0082@¢\u0006\u0004\bE\u0010FJ\u001a\u0010G\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bI\u0010HJ\u001a\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bJ\u0010HJ\u001a\u0010K\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bK\u0010HJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bM\u0010NJ$\u0010R\u001a\u0004\u0018\u00010\u00182\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010Q\u001a\u00020\u001aH\u0082@¢\u0006\u0004\bR\u0010SJ\u001a\u0010T\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bT\u0010HJ\u001a\u0010W\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020UH\u0082@¢\u0006\u0004\bW\u0010XJ\u001a\u0010Y\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bY\u0010HJ\u001a\u0010Z\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bZ\u0010HJ.\u0010]\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020U2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0[H\u0082@¢\u0006\u0004\b]\u0010^J\u001c\u0010`\u001a\u0004\u0018\u00010\u00182\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b`\u0010aJ\u001a\u0010c\u001a\u0004\u0018\u00010\u00182\u0006\u0010b\u001a\u00020\u0018H\u0082@¢\u0006\u0004\bc\u0010aJ\u001c\u0010e\u001a\u0004\u0018\u00010\u00182\b\u0010d\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\be\u0010aJ\u0019\u0010h\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010j\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bj\u0010iJ#\u0010m\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bm\u0010nJ\u001a\u0010o\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bo\u0010pJ\u001a\u0010q\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bq\u0010pJ#\u0010r\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\br\u0010nJ\u001a\u0010s\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bs\u0010pJ\u0019\u0010t\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bt\u0010uJ\u0019\u0010v\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bv\u0010uJ\"\u0010x\u001a\u00020\f2\b\u0010w\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bx\u0010yJ&\u0010|\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z04H\u0082@¢\u0006\u0004\b|\u0010}J\u0010\u0010~\u001a\u00020\fH\u0082@¢\u0006\u0004\b~\u0010\u000eJ\u001a\u0010\u007f\u001a\u00020\f2\b\u0010V\u001a\u0004\u0018\u00010UH\u0082@¢\u0006\u0004\b\u007f\u0010XJ%\u0010\u0081\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J%\u0010\u0083\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\fH\u0082@¢\u0006\u0005\b\u0084\u0001\u0010\u000eJ\"\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0082@¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J,\u0010\u008f\u0001\u001a\u00020\u001a2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00012\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0091\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0092\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0093\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0094\u0001R\u0017\u0010\u0095\u0001\u001a\u00020/8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0093\u0001R\u001d\u0010\u009a\u0001\u001a\b0\u0098\u0001j\u0003`\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009c\u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "Lw9/a;", "mediaApi", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "cache", "", "maxCacheSizeInBytes", "Ls9/a;", "errorReporter", "<init>", "(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;)V", "", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "LNj/G;", "scope", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createMediaApiSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponseForSearch", "", "onlyDownloads", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "createMediaApiPlaylistSearchSession", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "playlistEditSessionType", "", "playlistId", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "createMediaApiPlaylistEditSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "Landroidx/lifecycle/H;", "queryEntity", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;", "", "", "extendedParams", "getGroupResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "", "ids", "queryParams", "getEntitiesWithIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "queryEntityWithFlow", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;", "id", "getEntity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;", "getEntities", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "emitter", "performQuery", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaLibraryResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCacheResponse", "getCatalogResponse", "queryFromMediaLibrary", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "createLibraryMediaApiPageIfNeeded", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "LM6/d;", "itemInfo", "withQueryResults", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryFromCache", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "recommendation", "queryRecommendationFromCache", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryFromCatalog", "queryCatalogRecommendations", "", "urlQueryParams", "refreshRecommendation", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "catalogResponse", "adjustCatalogResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libraryResponse", "adjustLibraryResponse", "mergedResponse", "adjustMergedResponse", "Lcom/apple/android/music/mediaapi/models/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "adjustAlbumLibraryAttributes", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "adjustAlbumRelationships", "Lcom/apple/android/music/mediaapi/models/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "adjustPlaylistRelationships", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V", "adjustPlaylistViews", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adjustPlaylistItemsAssociations", "addTrackCountToPlaylistIfNeeded", "adjustPlaylistTracksIfNeeded", "adjustPlaylistViewsIfNeeded", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "adjustFeaturedArtistView", "mediaApiResponse", "addToCache", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp9/b;", "recommendations", "addRecommendationsToCache", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearRecommendationsCache", "adjustRecommendationModuleIfNeeded", "response", "adjustQueryCmdStatus", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V", "adjustQueryCmdLibrarySourceIfNeeded", "trimCacheIfNeeded", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "queryEntityLibraryMetadata", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocalResourceCacheEnabled", "()Z", "getMediaApi", "()Lw9/a;", "", "sources", "checkIfCatalogueError", "(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z", "Lw9/a;", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "I", "Ls9/a;", "TAG", "Ljava/lang/String;", "kEvictionSizeInBytes", "LNj/i0;", "Lkotlinx/coroutines/CloseableCoroutineDispatcher;", "recommendationsCacheDispatcher", "LNj/i0;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiRepositoryImpl implements MediaApiRepository {
    private final String TAG;
    private final MediaApiCache cache;
    private final p380s9.a errorReporter;
    private final int kEvictionSizeInBytes;
    private final int maxCacheSizeInBytes;
    private final InterfaceC6589a mediaApi;
    private final AbstractC1704i0 recommendationsCacheDispatcher;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2", f = "MediaApiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiQueryCmd $queryCmd;
        final /* synthetic */ List<p319p9.b> $recommendations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MediaApiQueryCmd mediaApiQueryCmd, List<p319p9.b> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$queryCmd = mediaApiQueryCmd;
            this.$recommendations = list;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiRepositoryImpl.this.new AnonymousClass2(this.$queryCmd, this.$recommendations, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x004c  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            k kVarC = MediaApiRepositoryImpl.this.cache.c();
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
            String str = ((p319p9.b) v.b0(this.$recommendations)).f68168c;
            if (!z10 && str.length() > 0) {
                kVarC.e(str, Type.PERSONAL_RECOMMENDATIONS.getType());
            }
            kVarC.d(this.$recommendations);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addToCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {1038, 1071, 1082}, m = "addToCache")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.addToCache(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustCatalogResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {661}, m = "adjustCatalogResponse")
    public static final class C37801 extends p150gi.c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C37801(Continuation<? super C37801> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustCatalogResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustLibraryResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {683, 684}, m = "adjustLibraryResponse")
    public static final class C37811 extends p150gi.c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C37811(Continuation<? super C37811> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustLibraryResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {700}, m = "adjustMergedResponse")
    public static final class C37821 extends p150gi.c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C37821(Continuation<? super C37821> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustMergedResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {828}, m = "adjustPlaylistItemsAssociations")
    public static final class C37831 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C37831(Continuation<? super C37831> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustPlaylistItemsAssociations(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {933}, m = "adjustPlaylistTracksIfNeeded")
    public static final class C37841 extends p150gi.c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C37841(Continuation<? super C37841> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustPlaylistTracksIfNeeded(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2", f = "MediaApiRepositoryImpl.kt", l = {945, 949}, m = "invokeSuspend")
    public static final class C37852 extends i implements p<G, Continuation<? super Integer>, Object> {
        final /* synthetic */ Relationship $catalogTracksRelationship;
        final /* synthetic */ Playlist $playlist;
        final /* synthetic */ List<d> $tracksItemInfo;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C37852(List<? extends d> list, Relationship relationship, Playlist playlist, MediaApiRepositoryImpl mediaApiRepositoryImpl, Continuation<? super C37852> continuation) {
            super(2, continuation);
            this.$tracksItemInfo = list;
            this.$catalogTracksRelationship = relationship;
            this.$playlist = playlist;
            this.this$0 = mediaApiRepositoryImpl;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C37852 c37852 = new C37852(this.$tracksItemInfo, this.$catalogTracksRelationship, this.$playlist, this.this$0, continuation);
            c37852.L$0 = obj;
            return c37852;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((C37852) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objP;
            MediaApiResponse mediaApiResponse;
            Relationship relationship;
            MediaEntity[] data;
            Playlist playlist;
            Map<String, Relationship> relationships;
            LinkedHashMap linkedHashMapB;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            Integer num = null;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.L$0;
                ArrayList arrayList = new ArrayList();
                Iterator it = v.S(this.$tracksItemInfo, 25).iterator();
                while (it.hasNext()) {
                    arrayList.add(C1012e.d(g10, (List) it.next()));
                }
                this.label = 1;
                objB = E.b(arrayList, this);
                if (objB != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                r.b(obj);
                objB = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse = (MediaApiResponse) this.L$0;
                r.b(obj);
                objP = obj;
            }
            relationship = (Relationship) objP;
            if (relationship != null && (playlist = this.$playlist) != null) {
                relationships = playlist.getRelationships();
                if (relationships != null) {
                    linkedHashMapB = H.B(relationships);
                } else {
                    linkedHashMapB = null;
                }
                if (linkedHashMapB != null) {
                    linkedHashMapB.put("tracks", relationship);
                }
                playlist.setRelationships(linkedHashMapB);
            }
            String str = this.this$0.TAG;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                num = new Integer(data.length);
            }
            return new Integer(Log.d(str, "adjustPlaylistTracksIfNeeded() IO PLAYLISTS COMPLETE trackCount: " + num));
            MediaApiResponse mediaApiResponse2 = (MediaApiResponse) objB;
            Relationship relationship2 = new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, mediaApiResponse2 != null ? mediaApiResponse2.getData() : null, mediaApiResponse2 != null ? mediaApiResponse2.getIdsToIndex() : null, (MediaApiPage) null, (Meta) null, (Attributes) null, 927, (C5263g) null);
            Relationship relationship3 = this.$catalogTracksRelationship;
            this.L$0 = mediaApiResponse2;
            this.label = 2;
            objP = E.p(relationship3, relationship2, this);
            if (objP != aVar) {
                mediaApiResponse = mediaApiResponse2;
                relationship = (Relationship) objP;
                if (relationship != null) {
                    relationships = playlist.getRelationships();
                    if (relationships != null) {
                        linkedHashMapB = H.B(relationships);
                    } else {
                        linkedHashMapB = null;
                    }
                    if (linkedHashMapB != null) {
                        linkedHashMapB.put("tracks", relationship);
                    }
                    playlist.setRelationships(linkedHashMapB);
                }
                String str2 = this.this$0.TAG;
                if (mediaApiResponse != null) {
                    num = new Integer(data.length);
                }
                return new Integer(Log.d(str2, "adjustPlaylistTracksIfNeeded() IO PLAYLISTS COMPLETE trackCount: " + num));
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistViews$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {750}, m = "adjustPlaylistViews")
    public static final class C37861 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C37861(Continuation<? super C37861> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustPlaylistViews(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {1165, 1210}, m = "adjustRecommendationModuleIfNeeded")
    public static final class C37871 extends p150gi.c {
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

        public C37871(Continuation<? super C37871> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.adjustRecommendationModuleIfNeeded(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2", f = "MediaApiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C37882 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public C37882(Continuation<? super C37882> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiRepositoryImpl.this.new C37882(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C37882) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            MediaApiRepositoryImpl.this.cache.b().clear();
            MediaApiRepositoryImpl.this.cache.c().clear();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {BR.secondarySubtitle, BR.seekBarHorizontalPadding}, m = "getCatalogResponse")
    public static final class C37891 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C37891(Continuation<? super C37891> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getCatalogResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1", f = "MediaApiRepositoryImpl.kt", l = {1389, 1402, 1415, 1418}, m = "invokeSuspend")
    public static final class C37901 extends i implements p<I<MediaApiResponse>, Continuation<? super Unit>, Object> {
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
        public C37901(List<String> list, MediaApiRepositoryImpl mediaApiRepositoryImpl, String str, Map<String, String> map, Continuation<? super C37901> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = mediaApiRepositoryImpl;
            this.$type = str;
            this.$queryParams = map;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C37901 c37901 = new C37901(this.$ids, this.this$0, this.$type, this.$queryParams, continuation);
            c37901.L$0 = obj;
            return c37901;
        }

        @Override // p308oi.p
        public final Object invoke(I<MediaApiResponse> i10, Continuation<? super Unit> continuation) {
            return ((C37901) create(i10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            I i10;
            MediaApiResponse mediaApiResponseB;
            p319p9.c cVar;
            List list;
            I i11;
            List list2;
            MediaApiResponse mediaApiResponse;
            ArrayList arrayList;
            MediaApiResponse mediaApiResponse2;
            MediaEntity[] data;
            int i12;
            MediaEntity[] data2;
            int i13;
            MediaApiRepositoryImpl mediaApiRepositoryImpl;
            MediaApiResponse mediaApiResponse3;
            p319p9.c cVar2;
            Iterator it;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 == 1) {
                    mediaApiResponseB = (MediaApiResponse) this.L$3;
                    cVar = (p319p9.c) this.L$2;
                    List list3 = (List) this.L$1;
                    i10 = (I) this.L$0;
                    r.b(obj);
                    list2 = list3;
                } else {
                    if (i14 == 2) {
                        mediaApiResponseB = (MediaApiResponse) this.L$2;
                        cVar = (p319p9.c) this.L$1;
                        i11 = (I) this.L$0;
                        r.b(obj);
                        mediaApiResponse = (MediaApiResponse) obj;
                        arrayList = new ArrayList();
                        if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
                            for (MediaEntity mediaEntity : data2) {
                                arrayList.add(mediaEntity);
                            }
                        }
                        if (mediaApiResponseB != null && (data = mediaApiResponseB.getData()) != null) {
                            for (MediaEntity mediaEntity2 : data) {
                                arrayList.add(mediaEntity2);
                            }
                        }
                        mediaApiResponse2 = new MediaApiResponse();
                        mediaApiResponse2.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
                        String unused = this.this$0.TAG;
                        this.L$0 = cVar;
                        this.L$1 = mediaApiResponse;
                        this.L$2 = null;
                        this.label = 3;
                        if (i11.emit(mediaApiResponse2, this) != aVar) {
                            mediaApiRepositoryImpl = this.this$0;
                            this.L$0 = cVar;
                            this.L$1 = mediaApiResponse;
                            this.label = 4;
                            if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != aVar) {
                                mediaApiResponse3 = mediaApiResponse;
                                cVar2 = cVar;
                            }
                        }
                        return aVar;
                    }
                    if (i14 == 3) {
                        MediaApiResponse mediaApiResponse4 = (MediaApiResponse) this.L$1;
                        cVar = (p319p9.c) this.L$0;
                        r.b(obj);
                        mediaApiResponse = mediaApiResponse4;
                        mediaApiRepositoryImpl = this.this$0;
                        this.L$0 = cVar;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                        if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != aVar) {
                            mediaApiResponse3 = mediaApiResponse;
                            cVar2 = cVar;
                        }
                        return aVar;
                    }
                    if (i14 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiResponse3 = (MediaApiResponse) this.L$1;
                    cVar2 = (p319p9.c) this.L$0;
                    r.b(obj);
                }
                it = C9.G.s(mediaApiResponse3).iterator();
                while (it.hasNext()) {
                    cVar2.a((p319p9.a) it.next());
                }
                return Unit.f62964a;
            }
            r.b(obj);
            i10 = (I) this.L$0;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = this.$ids.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) it2.next());
            }
            p319p9.c cVarB = this.this$0.cache.b();
            String unused2 = this.this$0.TAG;
            arrayList2.size();
            mediaApiResponseB = C9.G.b(cVarB.d(this.$type, this.$ids));
            if (mediaApiResponseB != null) {
                String unused3 = this.this$0.TAG;
                MediaEntity[] data3 = mediaApiResponseB.getData();
                if (data3 != null) {
                    new Integer(data3.length);
                }
                MediaEntity[] data4 = mediaApiResponseB.getData();
                if (data4 == null || data4.length != arrayList2.size()) {
                    MediaEntity[] data5 = mediaApiResponseB.getData();
                    if (data5 != null) {
                        for (MediaEntity mediaEntity3 : data5) {
                            J.a(arrayList2).remove(mediaEntity3.getId());
                        }
                    }
                    K.c(Log.d(this.this$0.TAG, "getEntities() missing " + arrayList2.size() + " ids"));
                } else {
                    String unused4 = this.this$0.TAG;
                    this.L$0 = i10;
                    this.L$1 = arrayList2;
                    this.L$2 = cVarB;
                    this.L$3 = mediaApiResponseB;
                    this.label = 1;
                    if (i10.emit(mediaApiResponseB, this) != aVar) {
                        cVar = cVarB;
                        list2 = arrayList2;
                    }
                }
                return aVar;
            }
            cVar = cVarB;
            list = arrayList2;
            if (!list.isEmpty()) {
                InterfaceC6589a mediaApi = this.this$0.getMediaApi();
                String str = this.$type;
                Map<String, String> map = this.$queryParams;
                this.L$0 = i10;
                this.L$1 = cVar;
                this.L$2 = mediaApiResponseB;
                this.L$3 = null;
                this.label = 2;
                obj = mediaApi.H(str, list, map, this);
                if (obj != aVar) {
                    i11 = i10;
                    mediaApiResponse = (MediaApiResponse) obj;
                    arrayList = new ArrayList();
                    if (mediaApiResponse != null) {
                        while (i13 < r10) {
                            arrayList.add(mediaEntity);
                        }
                    }
                    if (mediaApiResponseB != null) {
                        while (i12 < r9) {
                            arrayList.add(mediaEntity2);
                        }
                    }
                    mediaApiResponse2 = new MediaApiResponse();
                    mediaApiResponse2.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
                    String unused5 = this.this$0.TAG;
                    this.L$0 = cVar;
                    this.L$1 = mediaApiResponse;
                    this.L$2 = null;
                    this.label = 3;
                    if (i11.emit(mediaApiResponse2, this) != aVar) {
                        mediaApiRepositoryImpl = this.this$0;
                        this.L$0 = cVar;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                        if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != aVar) {
                            mediaApiResponse3 = mediaApiResponse;
                            cVar2 = cVar;
                            it = C9.G.s(mediaApiResponse3).iterator();
                            while (it.hasNext()) {
                                cVar2.a((p319p9.a) it.next());
                            }
                        }
                    }
                }
                return aVar;
            }
            return Unit.f62964a;
            list2.clear();
            list = list2;
            if (!list.isEmpty()) {
                InterfaceC6589a mediaApi2 = this.this$0.getMediaApi();
                String str2 = this.$type;
                Map<String, String> map2 = this.$queryParams;
                this.L$0 = i10;
                this.L$1 = cVar;
                this.L$2 = mediaApiResponseB;
                this.L$3 = null;
                this.label = 2;
                obj = mediaApi2.H(str2, list, map2, this);
                if (obj != aVar) {
                    i11 = i10;
                    mediaApiResponse = (MediaApiResponse) obj;
                    arrayList = new ArrayList();
                    if (mediaApiResponse != null) {
                        while (i13 < r10) {
                            arrayList.add(mediaEntity);
                        }
                    }
                    if (mediaApiResponseB != null) {
                        while (i12 < r9) {
                            arrayList.add(mediaEntity2);
                        }
                    }
                    mediaApiResponse2 = new MediaApiResponse();
                    mediaApiResponse2.setData((MediaEntity[]) arrayList.toArray(new MediaEntity[0]));
                    String unused6 = this.this$0.TAG;
                    this.L$0 = cVar;
                    this.L$1 = mediaApiResponse;
                    this.L$2 = null;
                    this.label = 3;
                    if (i11.emit(mediaApiResponse2, this) != aVar) {
                        mediaApiRepositoryImpl = this.this$0;
                        this.L$0 = cVar;
                        this.L$1 = mediaApiResponse;
                        this.label = 4;
                        if (mediaApiRepositoryImpl.trimCacheIfNeeded(this) != aVar) {
                            mediaApiResponse3 = mediaApiResponse;
                            cVar2 = cVar;
                            it = C9.G.s(mediaApiResponse3).iterator();
                            while (it.hasNext()) {
                                cVar2.a((p319p9.a) it.next());
                            }
                        }
                    }
                }
                return aVar;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntitiesWithIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {BR.inviter_email_id, BR.isAvailable, BR.isDarkArtwork, BR.isDescriptionVisible}, m = "getEntitiesWithIds")
    public static final class C37911 extends p150gi.c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C37911(Continuation<? super C37911> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getEntitiesWithIds(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1", f = "MediaApiRepositoryImpl.kt", l = {1345, 1353, 1356, 1359}, m = "invokeSuspend")
    public static final class C37921 extends i implements p<I<MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ Map<String, String> $queryParams;
        final /* synthetic */ String $type;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C37921(String str, String str2, Map<String, String> map, Continuation<? super C37921> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$type = str2;
            this.$queryParams = map;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C37921 c37921 = MediaApiRepositoryImpl.this.new C37921(this.$id, this.$type, this.$queryParams, continuation);
            c37921.L$0 = obj;
            return c37921;
        }

        @Override // p308oi.p
        public final Object invoke(I<MediaApiResponse> i10, Continuation<? super Unit> continuation) {
            return ((C37921) create(i10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e8  */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00f5, code lost:
        
            if (r2.trimCacheIfNeeded(r15) == r6) goto L40;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
            /*
                Method dump skipped, instruction units count: 275
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37921.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getGroupResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {BR.heroOverlayDesc, BR.hideDivider, BR.hideSchedule, BR.highlightScale, BR.horizontalMarginOverride, BR.icon}, m = "getGroupResponse")
    public static final class C37931 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C37931(Continuation<? super C37931> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getGroupResponse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getLocalCacheResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {BR.reaction, 355, BR.retryClickListener}, m = "getLocalCacheResponse")
    public static final class C37941 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C37941(Continuation<? super C37941> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getLocalCacheResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getMediaLibraryResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {BR.popular}, m = "getMediaLibraryResponse")
    public static final class C37951 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public C37951(Continuation<? super C37951> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.getMediaLibraryResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$performQuery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {BR.isPlaying, BR.isPronunciationRtl, BR.isSelectAllChecked, BR.isTitleVisible, BR.likeState, BR.likeEnabled, BR.maskShapeAppearanceOverlayResource, BR.moduleFcKind, BR.networkBadgeUrl, BR.normalScale, BR.normalScale, BR.onClickListener, 316, 320}, m = "performQuery")
    public static final class C37961 extends p150gi.c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C37961(Continuation<? super C37961> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.performQuery(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryCatalogRecommendations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {604, 607, 610, 614}, m = "queryCatalogRecommendations")
    public static final class C37971 extends p150gi.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C37971(Continuation<? super C37971> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryCatalogRecommendations(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1", f = "MediaApiRepositoryImpl.kt", l = {138, BR.footnote, BR.hasArtistLink}, m = "invokeSuspend")
    public static final class C37981 extends i implements p<I<MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiQueryCmd $queryCmd;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1", f = "MediaApiRepositoryImpl.kt", l = {BR.forceLyricsButtonEnabled}, m = "invokeSuspend")
        public static final class C05431 extends i implements p<MediaApiResponse, Continuation<? super Unit>, Object> {
            final /* synthetic */ I<MediaApiResponse> $$this$liveData;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05431(I<MediaApiResponse> i10, Continuation<? super C05431> continuation) {
                super(2, continuation);
                this.$$this$liveData = i10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C05431 c05431 = new C05431(this.$$this$liveData, continuation);
                c05431.L$0 = obj;
                return c05431;
            }

            @Override // p308oi.p
            public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super Unit> continuation) {
                return ((C05431) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    r.b(obj);
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) this.L$0;
                    I<MediaApiResponse> i11 = this.$$this$liveData;
                    this.label = 1;
                    if (i11.emit(mediaApiResponse, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C37981(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super C37981> continuation) {
            super(2, continuation);
            this.$queryCmd = mediaApiQueryCmd;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C37981 c37981 = MediaApiRepositoryImpl.this.new C37981(this.$queryCmd, continuation);
            c37981.L$0 = obj;
            return c37981;
        }

        @Override // p308oi.p
        public final Object invoke(I<MediaApiResponse> i10, Continuation<? super Unit> continuation) {
            return ((C37981) create(i10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2a
                if (r1 == r4) goto L26
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r8)
                goto L9c
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                java.lang.Object r1 = r7.L$0
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L85
                goto L9c
            L26:
                p020ai.r.b(r8)
                goto L6e
            L2a:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.this
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r8)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r7.$queryCmd
                java.util.Set r8 = r8.getSources()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r7.$queryCmd
                r6.getForceRefresh()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r7.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getMediaEntity()
                if (r6 == 0) goto L4d
                r6.getId()
            L4d:
                java.util.Objects.toString(r8)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r7.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r8 = r8.getMediaEntity()
                if (r8 != 0) goto L71
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r7.$queryCmd
                boolean r8 = r8.isCustomPath()
                if (r8 != 0) goto L71
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.this
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r8)
                r7.label = r4
                java.lang.Object r7 = r1.emit(r5, r7)
                if (r7 != r0) goto L6e
                goto L9b
            L6e:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L71:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.this     // Catch: java.lang.Exception -> L85
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4 = r7.$queryCmd     // Catch: java.lang.Exception -> L85
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1 r6 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1     // Catch: java.lang.Exception -> L85
                r6.<init>(r1, r5)     // Catch: java.lang.Exception -> L85
                r7.L$0 = r1     // Catch: java.lang.Exception -> L85
                r7.label = r3     // Catch: java.lang.Exception -> L85
                java.lang.Object r7 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$performQuery(r8, r4, r6, r7)     // Catch: java.lang.Exception -> L85
                if (r7 != r0) goto L9c
                goto L9b
            L85:
                ei.e r8 = r7.getContext()
                Nj.C1727u0.i(r8)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.this
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r8)
                r7.L$0 = r5
                r7.label = r2
                java.lang.Object r7 = r1.emit(r5, r7)
                if (r7 != r0) goto L9c
            L9b:
                return r0
            L9c:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37981.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityLibraryMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {1310}, m = "queryEntityLibraryMetadata")
    public static final class C37991 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C37991(Continuation<? super C37991> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryEntityLibraryMetadata(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1", f = "MediaApiRepositoryImpl.kt", l = {224, BR.isGreyedOut}, m = "invokeSuspend")
    public static final class C38001 extends i implements p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaApiQueryCmd $queryCmd;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1", f = "MediaApiRepositoryImpl.kt", l = {BR.isGroup}, m = "invokeSuspend")
        public static final class C05441 extends i implements p<MediaApiResponse, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC1833h<MediaApiResponse> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C05441(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super C05441> continuation) {
                super(2, continuation);
                this.$$this$flow = interfaceC1833h;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C05441 c05441 = new C05441(this.$$this$flow, continuation);
                c05441.L$0 = obj;
                return c05441;
            }

            @Override // p308oi.p
            public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super Unit> continuation) {
                return ((C05441) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    r.b(obj);
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) this.L$0;
                    InterfaceC1833h<MediaApiResponse> interfaceC1833h = this.$$this$flow;
                    this.label = 1;
                    if (interfaceC1833h.emit(mediaApiResponse, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38001(MediaApiQueryCmd mediaApiQueryCmd, MediaApiRepositoryImpl mediaApiRepositoryImpl, Continuation<? super C38001> continuation) {
            super(2, continuation);
            this.$queryCmd = mediaApiQueryCmd;
            this.this$0 = mediaApiRepositoryImpl;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C38001 c38001 = new C38001(this.$queryCmd, this.this$0, continuation);
            c38001.L$0 = obj;
            return c38001;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C38001) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
        
            if (r7.emit(null, r6) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        
            if (r1.performQuery(r3, r5, r6) == r0) goto L21;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L57
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L42
            L1c:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r6.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getMediaEntity()
                r4 = 0
                if (r1 != 0) goto L45
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r6.$queryCmd
                boolean r1 = r1.isCustomPath()
                if (r1 != 0) goto L45
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r6.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r1)
                r6.label = r3
                java.lang.Object r6 = r7.emit(r4, r6)
                if (r6 != r0) goto L42
                goto L56
            L42:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L45:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r6.this$0
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3 = r6.$queryCmd
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1 r5 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1
                r5.<init>(r7, r4)
                r6.label = r2
                java.lang.Object r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$performQuery(r1, r3, r5, r6)
                if (r6 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38001.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LQj/h;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "e", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2", f = "MediaApiRepositoryImpl.kt", l = {BR.isLive}, m = "invokeSuspend")
    public static final class C38012 extends i implements q<InterfaceC1833h<? super MediaApiResponse>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C38012(Continuation<? super C38012> continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            C38012 c38012 = MediaApiRepositoryImpl.this.new C38012(continuation);
            c38012.L$0 = interfaceC1833h;
            c38012.L$1 = th2;
            return c38012.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.L$0;
                String unused = MediaApiRepositoryImpl.this.TAG;
                this.L$0 = null;
                this.label = 1;
                if (interfaceC1833h.emit(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {502, 515}, m = "queryFromCache")
    public static final class C38021 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C38021(Continuation<? super C38021> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryFromCache(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCatalog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {559, 577, 581, 584}, m = "queryFromCatalog")
    public static final class C38031 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C38031(Continuation<? super C38031> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryFromCatalog(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromMediaLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {389, BR.softKeyboardHeight, BR.subTitle, BR.symbolImageRes, BR.thumbnailBGColor}, m = "queryFromMediaLibrary")
    public static final class C38041 extends p150gi.c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C38041(Continuation<? super C38041> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryFromMediaLibrary(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryLibraryEntityMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {480}, m = "queryLibraryEntityMetadata")
    public static final class C38051 extends p150gi.c {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C38051(Continuation<? super C38051> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2", f = "MediaApiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C38062 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {
        final /* synthetic */ Recommendation $recommendation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38062(Recommendation recommendation, Continuation<? super C38062> continuation) {
            super(2, continuation);
            this.$recommendation = recommendation;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiRepositoryImpl.this.new C38062(this.$recommendation, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
            return ((C38062) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            String unused = MediaApiRepositoryImpl.this.TAG;
            this.$recommendation.getId();
            this.$recommendation.getParentId();
            k kVarC = MediaApiRepositoryImpl.this.cache.c();
            if (this.$recommendation.useParentId()) {
                String parentId = this.$recommendation.getParentId();
                l.d(parentId);
                return C9.G.r(kVarC.b(parentId));
            }
            String id2 = this.$recommendation.getId();
            if (id2 == null) {
                id2 = "";
            }
            String parentId2 = this.$recommendation.getParentId();
            return C9.G.r(Bd.c.l(kVarC.c(id2, parentId2 != null ? parentId2 : "")));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2", f = "MediaApiRepositoryImpl.kt", l = {630}, m = "invokeSuspend")
    public static final class C38072 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {
        final /* synthetic */ Recommendation $recommendation;
        final /* synthetic */ Map<String, String> $urlQueryParams;
        int label;
        final /* synthetic */ MediaApiRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38072(Map<String, String> map, MediaApiRepositoryImpl mediaApiRepositoryImpl, Recommendation recommendation, Continuation<? super C38072> continuation) {
            super(2, continuation);
            this.$urlQueryParams = map;
            this.this$0 = mediaApiRepositoryImpl;
            this.$recommendation = recommendation;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C38072(this.$urlQueryParams, this.this$0, this.$recommendation, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
            return ((C38072) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                this.$urlQueryParams.put("action", "refresh");
                InterfaceC6589a mediaApi = this.this$0.getMediaApi();
                String id2 = this.$recommendation.getId();
                l.d(id2);
                Map<String, String> map = this.$urlQueryParams;
                this.label = 1;
                obj = mediaApi.P(this, id2, map);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = null;
            MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
            if (data2 != null && data2.length != 0) {
                k kVarC = this.this$0.cache.c();
                String id3 = this.$recommendation.getId();
                l.d(id3);
                String parentId = this.$recommendation.getParentId();
                l.d(parentId);
                p319p9.b bVarC = kVarC.c(id3, parentId);
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    mediaEntity = data[0];
                }
                l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation");
                ((Recommendation) mediaEntity).setIndex(bVarC != null ? new Integer(bVarC.f68169d) : new Integer(0));
                String unused = this.this$0.TAG;
                this.$recommendation.getId();
                this.$recommendation.getParentId();
                if (bVarC != null) {
                    new Integer(bVarC.f68169d);
                }
                String id4 = this.$recommendation.getId();
                l.d(id4);
                kVarC.a(id4);
            }
            return mediaApiResponse;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {113, 114}, m = "reset")
    public static final class C38081 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C38081(Continuation<? super C38081> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiRepositoryImpl.this.reset(this);
        }
    }

    public MediaApiRepositoryImpl(InterfaceC6589a mediaApi, MediaApiCache cache, int i10, p380s9.a errorReporter) {
        l.g(mediaApi, "mediaApi");
        l.g(cache, "cache");
        l.g(errorReporter, "errorReporter");
        this.mediaApi = mediaApi;
        this.cache = cache;
        this.maxCacheSizeInBytes = i10;
        this.errorReporter = errorReporter;
        this.TAG = "MediaApiRepo";
        this.kEvictionSizeInBytes = (int) (((double) i10) * 0.25d);
        this.recommendationsCacheDispatcher = Gj.r.h("CachedRecommendations");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addRecommendationsToCache(MediaApiQueryCmd mediaApiQueryCmd, List<p319p9.b> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objF = C1699g.f(this.recommendationsCacheDispatcher, new AnonymousClass2(mediaApiQueryCmd, list, null), continuation);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x0161 A[Catch: SQLiteFullException -> 0x004e, Exception -> 0x016e, TryCatch #0 {Exception -> 0x016e, blocks: (B:17:0x0049, B:82:0x0158, B:84:0x0161, B:22:0x005d, B:38:0x008e, B:40:0x0094, B:42:0x00a5, B:44:0x00ad, B:47:0x00b5, B:49:0x00bb, B:52:0x00c3, B:54:0x00d3, B:56:0x00d7, B:58:0x00dc, B:60:0x00e0, B:62:0x00e5, B:64:0x00ea, B:67:0x00f2, B:70:0x0102, B:72:0x0118, B:69:0x00f8, B:73:0x011c, B:74:0x013a, B:75:0x0140, B:77:0x0146, B:28:0x006d, B:31:0x0075, B:34:0x007a, B:85:0x016b), top: B:96:0x0028 }] */
    public final Object addToCache(MediaApiResponse mediaApiResponse, MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl;
        MediaApiQueryCmd mediaApiQueryCmd2;
        List<p319p9.a> list;
        String type;
        List<p319p9.a> list2;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = this;
        MediaApiResponse mediaApiResponse2 = mediaApiResponse;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = mediaApiRepositoryImpl2.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = mediaApiRepositoryImpl2.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            try {
                if (i11 == 0) {
                    r.b(obj);
                    MediaEntity[] data = mediaApiResponse2 != null ? mediaApiResponse2.getData() : null;
                    if (data != null && data.length != 0) {
                        anonymousClass1.L$0 = mediaApiRepositoryImpl2;
                        anonymousClass1.L$1 = mediaApiResponse2;
                        mediaApiQueryCmd2 = mediaApiQueryCmd;
                        anonymousClass1.L$2 = mediaApiQueryCmd2;
                        anonymousClass1.label = 1;
                        if (mediaApiRepositoryImpl2.trimCacheIfNeeded(anonymousClass1) == aVar) {
                        }
                        return aVar;
                    }
                    return Unit.f62964a;
                }
                if (i11 == 1) {
                    MediaApiQueryCmd mediaApiQueryCmd3 = (MediaApiQueryCmd) anonymousClass1.L$2;
                    MediaApiResponse mediaApiResponse3 = (MediaApiResponse) anonymousClass1.L$1;
                    MediaApiRepositoryImpl mediaApiRepositoryImpl3 = (MediaApiRepositoryImpl) anonymousClass1.L$0;
                    try {
                        r.b(obj);
                        mediaApiQueryCmd2 = mediaApiQueryCmd3;
                        mediaApiResponse2 = mediaApiResponse3;
                        mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                    } catch (SQLiteFullException e10) {
                        e = e10;
                        mediaApiRepositoryImpl2 = mediaApiRepositoryImpl3;
                        e.printStackTrace();
                        anonymousClass1.L$0 = mediaApiRepositoryImpl2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        if (mediaApiRepositoryImpl2.clearRecommendationsCache(anonymousClass1) != aVar) {
                            mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
                            mediaApiRepositoryImpl.cache.b().clear();
                            return Unit.f62964a;
                        }
                    }
                } else {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mediaApiRepositoryImpl = (MediaApiRepositoryImpl) anonymousClass1.L$0;
                        r.b(obj);
                        mediaApiRepositoryImpl.cache.b().clear();
                        return Unit.f62964a;
                    }
                    List<p319p9.a> list3 = (List) anonymousClass1.L$1;
                    mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) anonymousClass1.L$0;
                    r.b(obj);
                    list = list3;
                }
                list2 = list;
                if (!list2.isEmpty()) {
                    mediaApiRepositoryImpl2.cache.b().f(list2);
                }
                return Unit.f62964a;
                MediaEntity[] data2 = mediaApiResponse2 != null ? mediaApiResponse2.getData() : null;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                l.d(data2);
                for (MediaEntity mediaEntity : data2) {
                    String id2 = mediaEntity.getId();
                    if (id2 != null && id2.length() != 0 && (type = mediaEntity.getType()) != null && type.length() != 0) {
                        if (l.c(mediaEntity.getType(), Type.PERSONAL_RECOMMENDATIONS.getType())) {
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
                            p319p9.b bVarD = D1.b.d(mediaEntity, index.intValue(), mediaApiResponse2.getExpiration(), mediaApiResponse2.getMeta(), mediaApiQueryCmd2.getUrlQueryParams());
                            if (bVarD != null) {
                                arrayList.add(bVarD);
                            }
                        } else {
                            String str2 = mediaApiRepositoryImpl2.TAG;
                            mediaEntity.getType();
                            mediaEntity.getId();
                            Objects.toString(mediaApiQueryCmd2.getUrlQueryParams());
                            arrayList2.add(Bi.e.k(mediaEntity, mediaApiResponse2.getExpiration(), mediaApiQueryCmd2.getUrlQueryParams()));
                        }
                    }
                }
                list2 = arrayList2;
                if (!arrayList.isEmpty()) {
                    anonymousClass1.L$0 = mediaApiRepositoryImpl2;
                    anonymousClass1.L$1 = arrayList2;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    if (mediaApiRepositoryImpl2.addRecommendationsToCache(mediaApiQueryCmd2, arrayList, anonymousClass1) == aVar) {
                        return aVar;
                    }
                    list = arrayList2;
                    list2 = list;
                    if (!list2.isEmpty()) {
                        mediaApiRepositoryImpl2.cache.b().f(list2);
                    }
                } else if (!list2.isEmpty()) {
                    mediaApiRepositoryImpl2.cache.b().f(list2);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (SQLiteFullException e12) {
            e = e12;
        }
        return Unit.f62964a;
    }

    private final void addTrackCountToPlaylistIfNeeded(Playlist playlist, com.apple.android.medialibrary.results.l svQueryResults) {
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
                                work.setAttributes(new Attributes((String) null, (String) null, (Date) null, str3, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -9, -1, -1, -1, -1, 16777215, (C5263g) null));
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
                            work2.setRelationships(p042bi.G.o(new Pair("tracks", new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, list2 != null ? (MediaEntity[]) list2.toArray(new MediaEntity[0]) : null, (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 991, (C5263g) null))));
                        }
                    }
                    Map mapO = p042bi.G.o(new Pair(Relationship.WORKS_RELATIONSHIP_KEY, new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, (MediaEntity[]) linkedHashMap2.values().toArray(new MediaEntity[0]), (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 991, (C5263g) null)));
                    Map<String, Relationship> relationships2 = album2.getRelationships();
                    album2.setRelationships(relationships2 != null ? H.v(relationships2, mapO) : null);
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
        Set setR0;
        Set setR1;
        Map<String, Relationship> views;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity[] mediaEntityArr = null;
        if (playlist == null || (relationships = playlist.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            setR0 = z.f36260a;
        } else {
            ArrayList arrayList = new ArrayList(entities.length);
            for (MediaEntity mediaEntity : entities) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                arrayList.add(itemLibraryAttributes != null ? itemLibraryAttributes.getArtistId() : null);
            }
            setR0 = v.R0(arrayList);
        }
        Relationship relationship2 = (playlist == null || (views = playlist.getViews()) == null) ? null : views.get(Relationship.FEATURED_ARTISTS_RELATIONSHIP_KEY);
        MediaEntity[] entities2 = relationship2 != null ? relationship2.getEntities() : null;
        if (entities2 != null) {
            ArrayList arrayList2 = new ArrayList(entities2.length);
            for (MediaEntity mediaEntity2 : entities2) {
                arrayList2.add(mediaEntity2.getId());
            }
            setR1 = v.R0(arrayList2);
        } else {
            setR1 = null;
        }
        setR0.size();
        if (setR1 != null) {
            setR1.size();
        }
        if (setR0.isEmpty()) {
            if (relationship2 != null) {
                relationship2.setEntities(new MediaEntity[0]);
                return;
            }
            return;
        }
        Set setF0 = setR1 != null ? v.F0(setR1, setR0) : null;
        if (entities2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (MediaEntity mediaEntity3 : entities2) {
                if (setF0 == null || !setF0.contains(mediaEntity3.getId())) {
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
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37821
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37821) r0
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
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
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
            p020ai.r.b(r12)
            goto Lb0
        L3c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L44:
            p020ai.r.b(r12)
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
            boolean r7 = kotlin.jvm.internal.l.c(r6, r7)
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
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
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
            kotlin.jvm.internal.l.e(r2, r12)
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
        C37831 c37831;
        Relationship relationship;
        m mVarE;
        Object objC;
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
        if (continuation instanceof C37831) {
            c37831 = (C37831) continuation;
            int i10 = c37831.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37831.label = i10 - Integer.MIN_VALUE;
            } else {
                c37831 = new C37831(continuation);
            }
        } else {
            c37831 = new C37831(continuation);
        }
        Object obj = c37831.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37831.label;
        MediaEntity[] mediaEntityArr = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i11 == 0) {
            r.b(obj);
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
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    ArrayList arrayListU = C9.G.u(playlist);
                    d dVar = arrayListU != null ? (d) v.d0(arrayListU) : null;
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.r()) {
                        f fVar = new f(new f.a());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(dVar);
                        fVar.l(arrayList);
                        fVar.f13175o = h.b.REACTIONS_FROM_PLAYLIST;
                        mVarE = g.u(aVar2.f37778g, fVar, aVar2.f37775d, aVar2, aVar2.f37776e);
                    } else {
                        mVarE = m.e(new A6.b("queryItemsFromPlaylist error, state = " + aVar2.f37779h));
                    }
                } else {
                    mVarE = null;
                }
                C3301m0 c3301m0 = new C3301m0(this, 1);
                c37831.L$0 = this;
                c37831.L$1 = playlist;
                c37831.L$2 = relationship;
                c37831.label = 1;
                objC = j.c(mVarE, c3301m0, c37831);
                if (objC == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Relationship relationship2 = (Relationship) c37831.L$2;
        playlist = (Playlist) c37831.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl = (MediaApiRepositoryImpl) c37831.L$0;
        r.b(obj);
        relationship = relationship2;
        this = mediaApiRepositoryImpl;
        objC = obj;
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objC;
        if (lVar == null) {
            return Unit.f62964a;
        }
        try {
            MediaApiResponse mediaApiResponseP = C9.G.p(lVar, false, null, 6);
            lVar.release();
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
                        l.d(playlistItemPersistentId);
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
            if (mediaApiResponseP != null && (data2 = mediaApiResponseP.getData()) != null) {
                new Integer(data2.length);
            }
            if (mediaApiResponseP != null && (data = mediaApiResponseP.getData()) != null) {
                for (MediaEntity mediaEntity2 : data) {
                    LibraryAttributes libraryAttributes4 = mediaEntity2.getLibraryAttributes();
                    ReactionsLibraryAttributes reactionsLibraryAttributes = libraryAttributes4 instanceof ReactionsLibraryAttributes ? (ReactionsLibraryAttributes) libraryAttributes4 : null;
                    Integer num = (Integer) linkedHashMap.get(reactionsLibraryAttributes != null ? new Long(reactionsLibraryAttributes.getPlaylistItemPersistentId()) : null);
                    MediaEntity mediaEntity3 = (relationship == null || (entities3 = relationship.getEntities()) == null) ? null : (MediaEntity) n.W(num != null ? num.intValue() : -1, entities3);
                    if (mediaEntity3 != null) {
                        Meta meta2 = mediaEntity3.getMeta();
                        if ((meta2 != null ? meta2.getAssociations() : null) == null && (meta = mediaEntity3.getMeta()) != null) {
                            meta.setAssociations(y.f36259a);
                        }
                        Meta meta3 = mediaEntity3.getMeta();
                        if (((meta3 == null || (associations4 = meta3.getAssociations()) == null) ? null : associations4.get(Association.REACTIONS_ASSOCIATION_KEY)) == null) {
                            Meta meta4 = mediaEntity3.getMeta();
                            LinkedHashMap linkedHashMap2 = (meta4 == null || (associations3 = meta4.getAssociations()) == null) ? new LinkedHashMap() : H.B(associations3);
                            linkedHashMap2.put(Association.REACTIONS_ASSOCIATION_KEY, new Association(mediaEntityArr, (Map) (objArr2 == true ? 1 : 0), 3, (C5263g) (objArr == true ? 1 : 0)));
                            Meta meta5 = mediaEntity3.getMeta();
                            if (meta5 != null) {
                                meta5.setAssociations(linkedHashMap2);
                            }
                        }
                        Meta meta6 = mediaEntity3.getMeta();
                        ArrayList arrayList2 = (meta6 == null || (associations2 = meta6.getAssociations()) == null || (association2 = associations2.get(Association.REACTIONS_ASSOCIATION_KEY)) == null || (entities2 = association2.getEntities()) == null) ? new ArrayList() : n.p0(entities2);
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
            return Unit.f62964a;
        } catch (Throwable th2) {
            lVar.release();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.android.medialibrary.results.l adjustPlaylistItemsAssociations$lambda$16(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        l.g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    private final void adjustPlaylistRelationships(Playlist playlist, com.apple.android.medialibrary.results.l svQueryResults) {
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
        C37841 c37841;
        MediaApiRepositoryImpl mediaApiRepositoryImpl;
        Map<String, Relationship> relationships;
        List<d> list;
        if (continuation instanceof C37841) {
            c37841 = (C37841) continuation;
            int i10 = c37841.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37841.label = i10 - Integer.MIN_VALUE;
            } else {
                c37841 = new C37841(continuation);
            }
        } else {
            c37841 = new C37841(continuation);
        }
        Object obj = c37841.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37841.label;
        if (i11 == 0) {
            r.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) {
                if ((playlist != null ? playlist.getLibraryAttributes() : null) == null) {
                    Relationship relationship = (playlist == null || (relationships = playlist.getRelationships()) == null) ? null : relationships.get("tracks");
                    ArrayList arrayListV = C9.G.v(relationship != null ? relationship.getEntities() : null);
                    arrayListV.size();
                    if (!arrayListV.isEmpty()) {
                        Xj.c cVar = Y.f13596a;
                        Xj.b bVar = Xj.b.f26480b;
                        C37852 c37852 = new C37852(arrayListV, relationship, playlist, this, null);
                        c37841.L$0 = this;
                        c37841.L$1 = arrayListV;
                        c37841.J$0 = jCurrentTimeMillis;
                        c37841.label = 1;
                        if (C1699g.f(bVar, c37852, c37841) == aVar) {
                            return aVar;
                        }
                        mediaApiRepositoryImpl = this;
                        list = arrayListV;
                    }
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list2 = (List) c37841.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c37841.L$0;
        r.b(obj);
        list = list2;
        mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
        String str = mediaApiRepositoryImpl.TAG;
        System.currentTimeMillis();
        for (d dVar : list) {
            if (dVar != null) {
                dVar.d();
            }
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:160:0x029d  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object adjustPlaylistViews(Playlist playlist, Continuation<? super Unit> continuation) throws Exception {
        C37861 c37861;
        d dVar;
        Object objB;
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
        if (continuation instanceof C37861) {
            c37861 = (C37861) continuation;
            int i10 = c37861.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37861.label = i10 - Integer.MIN_VALUE;
            } else {
                c37861 = mediaApiRepositoryImpl.new C37861(continuation);
            }
        } else {
            c37861 = mediaApiRepositoryImpl.new C37861(continuation);
        }
        Object obj = c37861.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37861.label;
        String[] strArr = null;
        if (i11 == 0) {
            r.b(obj);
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
                ArrayList arrayListU = C9.G.u(playlist2);
                dVar = arrayListU != null ? (d) v.b0(arrayListU) : null;
                try {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    m<com.apple.android.medialibrary.results.l> mVarM0 = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).m0(dVar, true) : null;
                    c37861.L$0 = mediaApiRepositoryImpl;
                    c37861.L$1 = playlist2;
                    c37861.L$2 = dVar;
                    c37861.label = 1;
                    objB = j.b(mVarM0, c37861);
                    if (objB == aVar) {
                        return aVar;
                    }
                } catch (Exception e11) {
                    e10 = e11;
                    if (!(e10 instanceof CancellationException)) {
                        throw e10;
                    }
                    String str = mediaApiRepositoryImpl.TAG;
                    if (dVar != null) {
                        dVar.d();
                    }
                    return Unit.f62964a;
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d dVar2 = (d) c37861.L$2;
        playlist2 = (Playlist) c37861.L$1;
        MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c37861.L$0;
        try {
            r.b(obj);
            dVar = dVar2;
            mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
            objB = obj;
        } catch (Exception e12) {
            e10 = e12;
            dVar = dVar2;
            mediaApiRepositoryImpl = mediaApiRepositoryImpl2;
            if (!(e10 instanceof CancellationException)) {
                throw e10;
            }
            String str2 = mediaApiRepositoryImpl.TAG;
            if (dVar != null) {
                dVar.d();
            }
            return Unit.f62964a;
        }
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objB;
        l.d(lVar);
        MediaApiResponse mediaApiResponseP = C9.G.p(lVar, false, null, 6);
        MediaEntity[] data = mediaApiResponseP != null ? mediaApiResponseP.getData() : null;
        lVar.release();
        if (dVar != null) {
            dVar.d();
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
                if (l.c(meta2 != null ? meta2.getRole() : null, "Pending")) {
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
                if (!l.c(meta3 != null ? meta3.getRole() : null, "Pending")) {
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
            LinkedHashMap linkedHashMapT = H.t(new Pair("collaborators", new Relationship(str4, (String) (0 == true ? 1 : 0), "Collaborators", (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), mediaEntityArr, (Map) C9.G.h(data, null), (MediaApiPage) (0 == true ? 1 : 0), new Meta(str4, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, boolValueOf, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33521663, (C5263g) null), (Attributes) (0 == true ? 1 : 0), 667, (C5263g) (0 == true ? 1 : 0))));
            if (playlist2 != null) {
                playlist2.setViews(linkedHashMapT);
            }
        } else {
            Map<String, Relationship> views3 = playlist2.getViews();
            LinkedHashMap linkedHashMapB = views3 != null ? H.B(views3) : null;
            if (linkedHashMapB != null) {
                linkedHashMapB.put("collaborators", new Relationship((String) null, (String) null, "Collaborators", (String) null, (String) null, mediaEntityArr, C9.G.h(data, null), (MediaApiPage) null, (Meta) null, (Attributes) null, 923, (C5263g) null));
            }
            playlist2.setViews(linkedHashMapB);
        }
        Meta meta4 = new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C5263g) null);
        Views views4 = new Views();
        if (playlist2 != null && (views = playlist2.getViews()) != null && (setKeySet = views.keySet()) != null) {
            strArr = (String[]) setKeySet.toArray(new String[0]);
        }
        views4.setOrder(strArr);
        meta4.setViews(views4);
        if (playlist2 != null) {
            playlist2.setMeta(meta4);
        }
        return Unit.f62964a;
    }

    private final void adjustPlaylistViewsIfNeeded(Playlist playlist) {
        Map<String, Relationship> views;
        Relationship relationship = null;
        LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        boolean zIsCollaborative = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsCollaborative() : false;
        int containerCollaboratorStatus = playlistLibraryAttributes != null ? playlistLibraryAttributes.getContainerCollaboratorStatus() : 0;
        boolean z10 = containerCollaboratorStatus == B6.a.Host.a() || containerCollaboratorStatus == B6.a.ActiveCollaborator.a();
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
        if (E.c(queryCmd.getSources())) {
            return;
        }
        boolean zContains = queryCmd.getSources().contains(2);
        boolean zAdjustLibrarySource = false;
        if (response != null && (data = response.getData()) != null && (mediaEntity = (MediaEntity) n.W(0, data)) != null) {
            zAdjustLibrarySource = mediaEntity.adjustLibrarySource();
        }
        if (zContains && zAdjustLibrarySource) {
            Set<Integer> setT = L.t(2);
            setT.addAll(v.F0(queryCmd.getSources(), setT));
            queryCmd.setSources(setT);
            setT.toString();
        }
    }

    private final void adjustQueryCmdStatus(MediaApiResponse response, MediaApiQueryCmd queryCmd) {
        Set<Integer> sources = response != null ? response.getSources() : null;
        if (sources == null || sources.isEmpty()) {
            return;
        }
        Set<Integer> sources2 = response != null ? response.getSources() : null;
        l.d(sources2);
        if (v.F0(queryCmd.getSources(), v.R0(sources2)).isEmpty()) {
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
    public static final com.apple.android.medialibrary.results.l adjustRecommendationModuleIfNeeded$lambda$32$lambda$24(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        l.g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.android.medialibrary.results.l adjustRecommendationModuleIfNeeded$lambda$32$lambda$28(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        l.g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    private final boolean checkIfCatalogueError(Set<Integer> sources, MediaApiResponse catalogResponse) {
        Integer status;
        Error[] errors;
        Error[] errors2;
        boolean zC = E.c(sources);
        Error error = null;
        boolean z10 = (catalogResponse != null ? catalogResponse.getData() : null) == null;
        if (zC && z10) {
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
        Object objF = C1699g.f(this.recommendationsCacheDispatcher, new C37882(null), continuation);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    private final MediaApiPage createLibraryMediaApiPageIfNeeded(MediaApiQueryCmd queryCmd) {
        N6.j jVarG;
        N6.g mediaLibraryQueryParams = queryCmd.getMediaLibraryQueryParams();
        if (mediaLibraryQueryParams != null) {
            mediaLibraryQueryParams.g();
        }
        N6.g mediaLibraryQueryParams2 = queryCmd.getMediaLibraryQueryParams();
        int i10 = (mediaLibraryQueryParams2 == null || (jVarG = mediaLibraryQueryParams2.g()) == null) ? 0 : jVarG.f13201a;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCatalogResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37891
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37891) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r8)
            goto L6c
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r6 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r6
            p020ai.r.b(r8)
            goto L5f
        L3b:
            p020ai.r.b(r8)
            java.util.Set r8 = r7.getSources()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            boolean r8 = r8.contains(r2)
            if (r8 == 0) goto L7d
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.getMediaEntity()
            java.util.Objects.toString(r8)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r6.queryFromCatalog(r7, r0)
            if (r8 != r1) goto L5f
            goto L6b
        L5f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r8 = r6.adjustCatalogResponse(r8, r0)
            if (r8 != r1) goto L6c
        L6b:
            return r1
        L6c:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L7c
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            java.util.Set r6 = G.b.m(r6)
            r8.setSources(r6)
        L7c:
            return r8
        L7d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.getCatalogResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0084 A[Catch: Exception -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x003f, blocks: (B:17:0x003b, B:35:0x0080, B:37:0x0084, B:22:0x0045, B:32:0x0073, B:25:0x004c, B:27:0x005b, B:29:0x0061), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLocalCacheResponse(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C37941 c37941;
        MediaApiResponse mediaApiResponse;
        if (continuation instanceof C37941) {
            c37941 = (C37941) continuation;
            int i10 = c37941.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37941.label = i10 - Integer.MIN_VALUE;
            } else {
                c37941 = new C37941(continuation);
            }
        } else {
            c37941 = new C37941(continuation);
        }
        Object objQueryFromCache = c37941.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37941.label;
        try {
            if (i11 == 0) {
                r.b(objQueryFromCache);
                if (!mediaApiQueryCmd.getSources().contains(new Integer(1)) || mediaApiQueryCmd.getIgnoreCache()) {
                    return null;
                }
                Objects.toString(mediaApiQueryCmd.getMediaEntity());
                c37941.L$0 = this;
                c37941.label = 1;
                objQueryFromCache = queryFromCache(mediaApiQueryCmd, c37941);
                if (objQueryFromCache == aVar) {
                }
                return aVar;
            }
            if (i11 == 1) {
                this = (MediaApiRepositoryImpl) c37941.L$0;
                r.b(objQueryFromCache);
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(objQueryFromCache);
                    return null;
                }
                this = (MediaApiRepositoryImpl) c37941.L$0;
                r.b(objQueryFromCache);
            }
            mediaApiResponse = (MediaApiResponse) objQueryFromCache;
            if (mediaApiResponse != null) {
                mediaApiResponse.setSources(G.b.m(new Integer(1)));
            }
            return mediaApiResponse;
            c37941.L$0 = this;
            c37941.label = 2;
            objQueryFromCache = this.adjustCatalogResponse((MediaApiResponse) objQueryFromCache, c37941);
            if (objQueryFromCache == aVar) {
                return aVar;
            }
            mediaApiResponse = (MediaApiResponse) objQueryFromCache;
            if (mediaApiResponse != null) {
                mediaApiResponse.setSources(G.b.m(new Integer(1)));
            }
            return mediaApiResponse;
        } catch (Exception e10) {
            String str = this.TAG;
            e10.getMessage();
            this.cache.b().clear();
            c37941.L$0 = null;
            c37941.label = 3;
            if (this.clearRecommendationsCache(c37941) == aVar) {
                return aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return isLocalResourceCacheEnabled() ? this.mediaApi : E.a.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMediaLibraryResponse(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) throws Exception {
        C37951 c37951;
        if (continuation instanceof C37951) {
            c37951 = (C37951) continuation;
            int i10 = c37951.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37951.label = i10 - Integer.MIN_VALUE;
            } else {
                c37951 = new C37951(continuation);
            }
        } else {
            c37951 = new C37951(continuation);
        }
        Object objQueryFromMediaLibrary = c37951.result;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37951.label;
        if (i11 == 0) {
            r.b(objQueryFromMediaLibrary);
            if (mediaApiQueryCmd.getSources().contains(new Integer(2))) {
                Objects.toString(mediaApiQueryCmd.getMediaEntity());
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (!aVar.r()) {
                        K.c(Log.e(this.TAG, "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary state: " + aVar.f37779h));
                        return null;
                    }
                    c37951.label = 1;
                    objQueryFromMediaLibrary = queryFromMediaLibrary(mediaApiQueryCmd, c37951);
                    if (objQueryFromMediaLibrary == obj) {
                        return obj;
                    }
                } else {
                    K.c(Log.e(this.TAG, "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary is not instantiated"));
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(objQueryFromMediaLibrary);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryFromMediaLibrary;
        if (mediaApiResponse != null) {
            mediaApiResponse.setSources(G.b.m(new Integer(2)));
        }
        return mediaApiResponse;
    }

    private final boolean isLocalResourceCacheEnabled() {
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null) {
            return bagConfigB.getIsResourceCacheEnabled();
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performQuery(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11, p308oi.p<? super com.apple.android.music.mediaapi.repository.MediaApiResponse, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.performQuery(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, oi.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object queryCatalogRecommendations(MediaApiQueryCmd mediaApiQueryCmd, Continuation<? super MediaApiResponse> continuation) {
        C37971 c37971;
        Recommendation recommendation;
        Recommendation recommendation2;
        MediaApiResponse mediaApiResponse;
        MediaEntity[] data;
        MediaApiResponse mediaApiResponse2;
        Recommendation recommendation3;
        MediaEntity[] data2;
        MediaApiRepositoryImpl mediaApiRepositoryImpl = this;
        if (continuation instanceof C37971) {
            c37971 = (C37971) continuation;
            int i10 = c37971.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37971.label = i10 - Integer.MIN_VALUE;
            } else {
                c37971 = mediaApiRepositoryImpl.new C37971(continuation);
            }
        } else {
            c37971 = mediaApiRepositoryImpl.new C37971(continuation);
        }
        Object obj = c37971.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37971.label;
        if (i11 == 0) {
            r.b(obj);
            MediaEntity mediaEntity = mediaApiQueryCmd.getMediaEntity();
            l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation");
            Recommendation recommendation4 = (Recommendation) mediaEntity;
            LinkedHashMap linkedHashMapB = H.B(mediaApiQueryCmd.getUrlQueryParams());
            linkedHashMapB.put("types", v.j0(MediaApiGsonKt.getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES(), ",", null, null, null, 62));
            recommendation4.getId();
            recommendation4.getParentId();
            if (recommendation4.getId() == null || recommendation4.getParentId() == null) {
                InterfaceC6589a mediaApi = mediaApiRepositoryImpl.getMediaApi();
                c37971.L$0 = mediaApiRepositoryImpl;
                c37971.L$1 = recommendation4;
                c37971.label = 3;
                Object objB = mediaApi.b(linkedHashMapB, c37971);
                if (objB != aVar) {
                    recommendation = recommendation4;
                    obj = objB;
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
                InterfaceC6589a mediaApi2 = mediaApiRepositoryImpl.getMediaApi();
                String id2 = recommendation4.getId();
                l.d(id2);
                Map<String, String> urlQueryParams = mediaApiQueryCmd.getUrlQueryParams();
                c37971.L$0 = recommendation4;
                c37971.label = 1;
                Object objL = mediaApi2.L(c37971, id2, urlQueryParams);
                if (objL != aVar) {
                    obj = objL;
                    recommendation2 = recommendation4;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            } else {
                c37971.L$0 = recommendation4;
                c37971.label = 2;
                Object objRefreshRecommendation = mediaApiRepositoryImpl.refreshRecommendation(recommendation4, linkedHashMapB, c37971);
                if (objRefreshRecommendation != aVar) {
                    obj = objRefreshRecommendation;
                    recommendation2 = recommendation4;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            }
            return aVar;
        }
        if (i11 == 1) {
            recommendation2 = (Recommendation) c37971.L$0;
            r.b(obj);
            mediaApiResponse = (MediaApiResponse) obj;
        } else if (i11 != 2) {
            if (i11 == 3) {
                Recommendation recommendation5 = (Recommendation) c37971.L$1;
                MediaApiRepositoryImpl mediaApiRepositoryImpl2 = (MediaApiRepositoryImpl) c37971.L$0;
                r.b(obj);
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
                    c37971.L$0 = recommendation;
                    c37971.L$1 = mediaApiResponse;
                    c37971.label = 4;
                    if (mediaApiRepositoryImpl.clearRecommendationsCache(c37971) != aVar) {
                        mediaApiResponse2 = mediaApiResponse;
                        recommendation3 = recommendation;
                    }
                    return aVar;
                }
                recommendation2 = recommendation;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse2 = (MediaApiResponse) c37971.L$1;
                recommendation3 = (Recommendation) c37971.L$0;
                r.b(obj);
            }
            mediaApiResponse = mediaApiResponse2;
            recommendation2 = recommendation3;
        } else {
            recommendation2 = (Recommendation) c37971.L$0;
            r.b(obj);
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
        C37991 c37991;
        MediaEntity[] data;
        if (continuation instanceof C37991) {
            c37991 = (C37991) continuation;
            int i10 = c37991.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37991.label = i10 - Integer.MIN_VALUE;
            } else {
                c37991 = new C37991(continuation);
            }
        } else {
            c37991 = new C37991(continuation);
        }
        Object objQueryLibraryEntityMetadata = c37991.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37991.label;
        boolean z10 = true;
        MediaEntity mediaEntity2 = null;
        if (i11 == 0) {
            r.b(objQueryLibraryEntityMetadata);
            if (mediaEntity != null) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                boolean z11 = (libraryAttributes != null ? new Long(libraryAttributes.getPersistentId()) : null) != null;
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                boolean z12 = (libraryAttributes2 != null ? libraryAttributes2.getCloudId() : null) != null;
                mediaEntity.getType();
                boolean z13 = C9.G.j(mediaEntity) || z11 || z12;
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if ((mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) && z13) {
                    ArrayList arrayListU = C9.G.u(mediaEntity);
                    d dVar = arrayListU != null ? (d) v.b0(arrayListU) : null;
                    c37991.L$0 = this;
                    c37991.label = 1;
                    objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(dVar, false, c37991);
                    if (objQueryLibraryEntityMetadata == aVar) {
                        return aVar;
                    }
                } else {
                    K.c(Log.e(this.TAG, "queryEntityLibraryMetadata() ERROR invalid id"));
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (MediaApiRepositoryImpl) c37991.L$0;
        r.b(objQueryLibraryEntityMetadata);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryLibraryEntityMetadata;
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data2 != null) {
            if (!(data2.length == 0)) {
                z10 = false;
            }
        }
        if (z10) {
            K.c(Log.e(this.TAG, "queryEntityLibraryMetadata() ERROR MediaLibrary could not find the correct id"));
            return null;
        }
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            mediaEntity2 = data[0];
        }
        Unit unit = Unit.f62964a;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryFromCache(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r9) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.queryFromCache(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, kotlin.coroutines.Continuation):java.lang.Object");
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryFromCatalog(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.queryFromCatalog(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, kotlin.coroutines.Continuation):java.lang.Object");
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
    public final Object queryLibraryEntityMetadata(d dVar, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        C38051 c38051;
        if (continuation instanceof C38051) {
            c38051 = (C38051) continuation;
            int i10 = c38051.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38051.label = i10 - Integer.MIN_VALUE;
            } else {
                c38051 = new C38051(continuation);
            }
        } else {
            c38051 = new C38051(continuation);
        }
        Object objC = c38051.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38051.label;
        if (i11 == 0) {
            r.b(objC);
            Objects.toString(dVar);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.r()) {
                    m<com.apple.android.medialibrary.results.l> mVarC = aVar2.C(dVar, null);
                    C1036v c1036v = new C1036v(this, 4);
                    c38051.Z$0 = z10;
                    c38051.label = 1;
                    objC = j.c(mVarC, c1036v, c38051);
                    if (objC == aVar) {
                        return aVar;
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z10 = c38051.Z$0;
        r.b(objC);
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objC;
        if (lVar != null) {
            return C9.G.p(lVar, z10, null, 4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.android.medialibrary.results.l queryLibraryEntityMetadata$lambda$3(MediaApiRepositoryImpl mediaApiRepositoryImpl, Throwable it) {
        l.g(it, "it");
        String str = mediaApiRepositoryImpl.TAG;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryRecommendationFromCache(Recommendation recommendation, Continuation<? super MediaApiResponse> continuation) {
        return C1699g.f(this.recommendationsCacheDispatcher, new C38062(recommendation, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshRecommendation(Recommendation recommendation, Map<String, String> map, Continuation<? super MediaApiResponse> continuation) {
        return C1699g.f(this.recommendationsCacheDispatcher, new C38072(map, this, recommendation, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object trimCacheIfNeeded(Continuation<? super Unit> continuation) {
        p319p9.c cVarB = this.cache.b();
        Long lB = cVarB.b();
        if ((lB != null ? lB.longValue() : 0L) >= this.maxCacheSizeInBytes) {
            List<p319p9.a> listG = cVarB.g();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (p319p9.a aVar : listG) {
                if (!linkedHashMap.containsKey(aVar.a())) {
                    linkedHashMap.put(aVar.a(), new ArrayList());
                }
                List list = (List) linkedHashMap.get(aVar.a());
                if (list != null) {
                    String str = aVar.f68159a;
                    if (str == null) {
                        l.m("id");
                        throw null;
                    }
                    list.add(str);
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                cVarB.c((String) entry.getKey(), (List) entry.getValue());
            }
        }
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public MediaApiPlaylistSession createMediaApiPlaylistEditSession(MediaApiRepository.PlaylistEditSessionType playlistEditSessionType, G scope, long playlistId, com.apple.android.medialibrary.results.l svQueryResults, long parentPid) {
        l.g(playlistEditSessionType, "playlistEditSessionType");
        l.g(scope, "scope");
        return new MediaApiPlaylistSession(playlistEditSessionType, scope, playlistId, svQueryResults, parentPid);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession(G scope, MediaApiResponse mediaApiResponseForSearch, Boolean onlyDownloads) {
        l.g(scope, "scope");
        l.g(mediaApiResponseForSearch, "mediaApiResponseForSearch");
        return new MediaApiPlaylistSearchSessionImpl(scope, mediaApiResponseForSearch, onlyDownloads);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public MediaApiSearchSession createMediaApiSearchSession(MediaApiRepository.SearchSessionType searchSessionType, G scope, N6.g mediaLibraryQueryParams) {
        l.g(searchSessionType, "searchSessionType");
        l.g(scope, "scope");
        return new MediaApiSearchSessionImpl(searchSessionType, this.mediaApi, scope);
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public androidx.lifecycle.H<MediaApiResponse> getEntities(String type, List<String> ids, Map<String, String> queryParams) {
        l.g(type, "type");
        l.g(ids, "ids");
        l.g(queryParams, "queryParams");
        Xj.c cVar = Y.f13596a;
        return CoroutineLiveDataKt.a(Xj.b.f26480b, new C37901(ids, this, type, queryParams, null));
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
    
        if (C9.E.i(r12, r0) == r1) goto L42;
     */
    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getEntitiesWithIds(java.lang.String r10, java.util.List<java.lang.String> r11, java.util.Map<java.lang.String, java.lang.String> r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.getEntitiesWithIds(java.lang.String, java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public androidx.lifecycle.H<MediaApiResponse> getEntity(String type, String id2, Map<String, String> queryParams) {
        l.g(type, "type");
        l.g(id2, "id");
        l.g(queryParams, "queryParams");
        Xj.c cVar = Y.f13596a;
        return CoroutineLiveDataKt.a(Xj.b.f26480b, new C37921(id2, type, queryParams, null));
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
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getGroupResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5, java.util.Map<java.lang.String, java.lang.String> r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r7) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.getGroupResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public androidx.lifecycle.H<MediaApiResponse> queryEntity(MediaApiQueryCmd queryCmd) {
        l.g(queryCmd, "queryCmd");
        Xj.c cVar = Y.f13596a;
        return CoroutineLiveDataKt.a(Xj.b.f26480b, new C37981(queryCmd, null));
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public InterfaceC1832g<MediaApiResponse> queryEntityWithFlow(MediaApiQueryCmd queryCmd) {
        l.g(queryCmd, "queryCmd");
        C1850z c1850z = new C1850z(new m0(new C38001(queryCmd, this, null)), new C38012(null));
        Xj.c cVar = Y.f13596a;
        return Q0.z(c1850z, Xj.b.f26480b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r5.j0(r0) == r1) goto L21;
     */
    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object reset(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38081
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38081) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L58
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r5 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r5
            p020ai.r.b(r6)
            goto L48
        L3a:
            p020ai.r.b(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.clearRecommendationsCache(r0)
            if (r6 != r1) goto L48
            goto L57
        L48:
            w9.a r5 = r5.getMediaApi()
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.j0(r0)
            if (r5 != r1) goto L58
        L57:
            return r1
        L58:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.reset(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ MediaApiRepositoryImpl(InterfaceC6589a interfaceC6589a, MediaApiCache mediaApiCache, int i10, p380s9.a aVar, int i11, C5263g c5263g) {
        this(interfaceC6589a, mediaApiCache, (i11 & 4) != 0 ? 10485760 : i10, aVar);
    }
}

package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC9299T;
import androidx.paging.AbstractC9315e0;
import androidx.paging.C9322i;
import androidx.paging.LivePagedList;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10523j;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.C10987i;
import com.apple.android.music.collection.mediaapi.fragment.C10991j;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.network.adapters.TargetContent;
import com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession;
import com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15585s;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0076b;
import p009A9.C0093a;
import p009A9.EnumC0094b;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p035Bd.C0354c;
import p053C9.C0584G;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p106Ei.C1118N;
import p118F9.C1369o;
import p126Fh.C1434a;
import p129G.C1477b;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p167Hh.C1976i;
import p177I6.AbstractC2287V;
import p177I6.C2276J;
import p201J9.InterfaceC2854a;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.InterfaceC3919g;
import p292Nj.AbstractC4044C;
import p292Nj.C4060K;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4110k0;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p347Qb.C4777a;
import p355Qj.C4839M;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p402T4.C6354x0;
import p449Vb.C7110O;
import p475Wh.C7482a;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p567b9.C9886g;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19374E0;
import p712ja.C19403T0;
import p712ja.C19412Y;
import p712ja.C19422c;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p763m7.C20584c;
import p763m7.C20587f;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p814p7.C21529b;
import p814p7.C21530c;
import p814p7.C21532e;
import p830q9.C22774l;
import p840r.C22896c;
import p850r9.C22931a;
import p850r9.C22932b;
import p890u3.C23408a;
import p911v6.C23672c;
import p911v6.EnumC23673d;
import p929w9.InterfaceC24474a;
import p947x6.EnumC24915b;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010#\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u0080\u00032\u00020\u00012\u00020\u0002:\u0002\u0081\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J5\u00103\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\u001b2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001b2\b\b\u0002\u00102\u001a\u00020\u001b¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0016¢\u0006\u0004\b5\u0010\u0018J\r\u00106\u001a\u00020\u001b¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120:2\u0006\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010\u0018J\u001d\u0010@\u001a\u00020\u001b2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0016¢\u0006\u0004\bE\u0010\u0018J\r\u0010F\u001a\u00020\u0016¢\u0006\u0004\bF\u0010\u0018J\r\u0010G\u001a\u00020\u0016¢\u0006\u0004\bG\u0010\u0018J\u001f\u0010K\u001a\u00020\u001b2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\u001b2\b\u0010O\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010P\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bP\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u0013H\u0016¢\u0006\u0004\b[\u0010\\J\u001b\u0010^\u001a\u0004\u0018\u00010\u00132\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b^\u0010_J!\u0010`\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>2\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00162\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\"\u0010f\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0096@¢\u0006\u0004\bf\u0010gJ!\u0010h\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bh\u0010*J\u0019\u0010j\u001a\u00020\u001b2\b\u0010i\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bj\u0010kJ!\u0010l\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bl\u0010*J!\u0010m\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bm\u0010*J\u000f\u0010n\u001a\u00020\u001bH\u0016¢\u0006\u0004\bn\u00107J\u0017\u0010p\u001a\u00020\u00162\b\u0010o\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u0016H\u0016¢\u0006\u0004\br\u0010\u0018J\r\u0010s\u001a\u00020\u0016¢\u0006\u0004\bs\u0010\u0018J\u000f\u0010t\u001a\u00020\u0016H\u0014¢\u0006\u0004\bt\u0010\u0018J\u0017\u0010v\u001a\u00020\u00162\u0006\u0010u\u001a\u00020\u001bH\u0016¢\u0006\u0004\bv\u0010\u001eJ\u0017\u0010x\u001a\u00020\u00162\b\u0010w\u001a\u0004\u0018\u00010H¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020\u0016¢\u0006\u0004\bz\u0010\u0018J\u000f\u0010{\u001a\u00020\u0016H\u0016¢\u0006\u0004\b{\u0010\u0018J\u0011\u0010|\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b|\u0010}J\u0019\u0010~\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b~\u0010qJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00162\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0018J\u000f\u0010\u0087\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0087\u0001\u00107J\"\u0010\u008a\u0001\u001a\u00020\u00162\u0007\u0010\u0088\u0001\u001a\u00020H2\u0007\u0010\u0089\u0001\u001a\u00020\u001b¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0018J\u0011\u0010\u008d\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0018J\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u008e\u0001\u001a\u00020HH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0018J\u000f\u0010\u0092\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0018J\u001e\u0010\u0095\u0001\u001a\u00030\u0094\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0015\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0018J\u001c\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010#\u001a\u00020\u0013H\u0082@¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u009e\u0001\u0010qJ!\u0010\u009f\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0005\b\u009f\u0001\u0010*J!\u0010 \u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0005\b \u0001\u0010*J(\u0010¥\u0001\u001a\u00020\u00162\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J(\u0010§\u0001\u001a\u00020\u00162\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b§\u0001\u0010¦\u0001J)\u0010«\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010\u00112\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010®\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b®\u0001\u0010QJ\u0013\u0010°\u0001\u001a\u00030¯\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010²\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b²\u0001\u0010³\u0001J*\u0010¶\u0001\u001a\u00030£\u00012\t\b\u0002\u0010´\u0001\u001a\u00020\u001b2\t\b\u0002\u0010µ\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¸\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b¸\u0001\u0010QJ#\u0010¹\u0001\u001a\u00020\u001b2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$H\u0002¢\u0006\u0005\b¹\u0001\u0010LJ!\u0010»\u0001\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010º\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J$\u0010½\u0001\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010i\u001a\u00020\u0013H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0011\u0010¿\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b¿\u0001\u0010\u0018J\u0011\u0010À\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÀ\u0001\u0010\u0018J\u0011\u0010Á\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÁ\u0001\u0010\u0018J\u0015\u0010Â\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÄ\u0001\u0010\u0018J\u0013\u0010Æ\u0001\u001a\u00030Å\u0001H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\"\u0010Ê\u0001\u001a\u00020\u00162\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130È\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0011\u0010Ì\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0005\bÌ\u0001\u00107J\"\u0010Í\u0001\u001a\u00020\u00162\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130È\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010Ë\u0001J\u0011\u0010Î\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÎ\u0001\u0010\u0018J\u0011\u0010Ï\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÏ\u0001\u0010\u0018R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001e\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020H0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R)\u0010Ý\u0001\u001a\u00020\u001b2\u0007\u0010Ü\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0005\bß\u0001\u00107R)\u0010à\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bà\u0001\u0010á\u0001\u001a\u0005\bâ\u0001\u0010}\"\u0005\bã\u0001\u0010qR+\u0010ä\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010\u0081\u0001\"\u0006\bç\u0001\u0010è\u0001R(\u0010]\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b]\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001\"\u0005\bì\u0001\u0010yR+\u0010í\u0001\u001a\u0004\u0018\u00010R8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010Ñ\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R*\u0010ò\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010é\u0001\u001a\u0006\bó\u0001\u0010ë\u0001\"\u0005\bô\u0001\u0010yR*\u0010\u00ad\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010é\u0001\u001a\u0006\bõ\u0001\u0010ë\u0001\"\u0005\bö\u0001\u0010yR0\u0010÷\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\b÷\u0001\u0010ø\u0001\u0012\u0005\bý\u0001\u0010\u0018\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R'\u0010þ\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bþ\u0001\u0010Þ\u0001\u001a\u0005\bÿ\u0001\u00107\"\u0005\b\u0080\u0002\u0010\u001eR&\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020H0\u0081\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R'\u0010\u0086\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0086\u0002\u0010Þ\u0001\u001a\u0005\b\u0086\u0002\u00107\"\u0005\b\u0087\u0002\u0010\u001eR*\u0010\u0088\u0002\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0088\u0002\u0010é\u0001\u001a\u0006\b\u0089\u0002\u0010ë\u0001\"\u0005\b\u008a\u0002\u0010yR'\u0010\u008b\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008b\u0002\u0010Þ\u0001\u001a\u0005\b\u008b\u0002\u00107\"\u0005\b\u008c\u0002\u0010\u001eR'\u0010\u008d\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008d\u0002\u0010Þ\u0001\u001a\u0005\b\u008d\u0002\u00107\"\u0005\b\u008e\u0002\u0010\u001eR'\u0010\u008f\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008f\u0002\u0010Þ\u0001\u001a\u0005\b\u0090\u0002\u00107\"\u0005\b\u0091\u0002\u0010\u001eR'\u0010\u0092\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0092\u0002\u0010Þ\u0001\u001a\u0005\b\u0092\u0002\u00107\"\u0005\b\u0093\u0002\u0010\u001eR'\u0010\u0094\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0094\u0002\u0010Þ\u0001\u001a\u0005\b\u0094\u0002\u00107\"\u0005\b\u0095\u0002\u0010\u001eR)\u0010\u0096\u0002\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010ø\u0001\u001a\u0006\b\u0097\u0002\u0010ú\u0001\"\u0006\b\u0098\u0002\u0010ü\u0001R\u0019\u0010\u0099\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010Þ\u0001R\"\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020b0:8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R#\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030¡\u00010:8\u0006¢\u0006\u0010\n\u0006\b\u009e\u0002\u0010\u009b\u0002\u001a\u0006\b\u009f\u0002\u0010\u009d\u0002R\"\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0:8\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010\u009b\u0002\u001a\u0006\b¡\u0002\u0010\u009d\u0002R#\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020\u001b0¢\u00028\u0006¢\u0006\u0010\n\u0006\b£\u0002\u0010¤\u0002\u001a\u0006\b¥\u0002\u0010¦\u0002R*\u0010§\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010¢\u00028\u0006¢\u0006\u0010\n\u0006\b§\u0002\u0010¤\u0002\u001a\u0006\b¨\u0002\u0010¦\u0002R\"\u0010ª\u0002\u001a\t\u0012\u0005\u0012\u00030©\u00020\u00118\u0006¢\u0006\u000f\n\u0006\bª\u0002\u0010«\u0002\u001a\u0005\b¬\u0002\u0010\u0015R\u001b\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R+\u0010¯\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010\u00110\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010\u0083\u0002R8\u0010±\u0002\u001a\u0005\u0018\u00010°\u00022\n\u0010Ü\u0001\u001a\u0005\u0018\u00010°\u00028\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0002\u0010²\u0002\u001a\u0006\b³\u0002\u0010´\u0002\"\u0006\bµ\u0002\u0010¶\u0002R?\u0010¸\u0002\u001a\u0018\u0012\u0004\u0012\u00020H\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020$0\u0081\u0002\u0018\u00010·\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010¼\u0001\"\u0006\b»\u0002\u0010¼\u0002R\u001a\u0010¾\u0002\u001a\u00030½\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R,\u0010Ã\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120:8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010\u009d\u0002R\u0019\u0010Ä\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Þ\u0001R\u001c\u0010Å\u0002\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u001a\u0010È\u0002\u001a\u00030Ç\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R(\u0010Ê\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010«\u0002R*\u0010Ë\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bË\u0002\u0010é\u0001\u001a\u0006\bÌ\u0002\u0010ë\u0001\"\u0005\bÍ\u0002\u0010yR!\u0010Î\u0002\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Û\u0001R(\u0010Ï\u0002\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010¹\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ù\u0001R#\u0010Ó\u0002\u001a\f\u0012\u0005\u0012\u00030Ò\u0002\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010Ô\u0002R'\u0010Õ\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÕ\u0002\u0010Þ\u0001\u001a\u0005\bÖ\u0002\u00107\"\u0005\b×\u0002\u0010\u001eR\u0019\u0010Ø\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010Þ\u0001R\u0019\u0010Ù\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010Þ\u0001R$\u0010Û\u0002\u001a\n\u0012\u0005\u0012\u00030Ú\u00020¢\u00028\u0006¢\u0006\u0010\n\u0006\bÛ\u0002\u0010¤\u0002\u001a\u0006\bÜ\u0002\u0010¦\u0002R%\u0010Ý\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010Ú\u0002\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010Ô\u0002R\u001d\u0010Þ\u0002\u001a\b\u0012\u0004\u0012\u00020H0\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010Û\u0001R&\u0010ß\u0002\u001a\u000f\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0002\u0010¹\u0002R\u0019\u0010M\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010à\u0002R#\u0010á\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0>0:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0002\u0010\u009b\u0002R!\u0010â\u0002\u001a\b\u0012\u0004\u0012\u00020R0\u00118\u0006¢\u0006\u000f\n\u0006\bâ\u0002\u0010«\u0002\u001a\u0005\bã\u0002\u0010\u0015R\u001f\u0010æ\u0002\u001a\n\u0012\u0005\u0012\u00030å\u00020ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010Á\u0002R(\u0010ç\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010«\u0002R \u0010è\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00020:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0002\u0010\u009b\u0002R$\u0010é\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00020\u00118\u0006¢\u0006\u000f\n\u0006\bé\u0002\u0010«\u0002\u001a\u0005\bê\u0002\u0010\u0015R\u0018\u0010ì\u0002\u001a\u00030ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u0018\u0010ï\u0002\u001a\u00030î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0002\u0010ð\u0002R%\u0010ñ\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0002\u0010Ô\u0002R%\u0010ò\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010Ô\u0002R*\u0010ó\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bó\u0002\u0010é\u0001\u001a\u0006\bô\u0002\u0010ë\u0001\"\u0005\bõ\u0002\u0010yR\u0019\u0010ø\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bö\u0002\u0010÷\u0002R\u0019\u0010ú\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0002\u0010÷\u0002R!\u0010ÿ\u0002\u001a\u00030å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\bû\u0002\u0010ü\u0002*\u0006\bý\u0002\u0010þ\u0002¨\u0006\u0082\u0003"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSuggestedTracksResult", "()Landroidx/lifecycle/H;", "", "recreatedSearchSessionIfNeeded", "()V", "refreshData", "refreshState", "", "forceCatalogQuery", "reloadData", "(Z)V", "Lm7/f;", "scheme", "updateColorScheme", "(Lm7/f;)V", LookupType.ITEM, "", "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "isItemRemovedFromPlaylist", "refreshEntirePlaylist", "forceCatalogRequery", "isFromReloadData", "getPlaylistData", "(ZZZZ)V", "checkForCollabLink", "needSuggestedSongsPicker", "()Z", "shouldAppend", "shouldRefresh", "Landroidx/lifecycle/MutableLiveData;", "getUserPlaylistSuggestions", "(ZZ)Landroidx/lifecycle/MutableLiveData;", "saveSuggestedItemsImpressions", "", "sources", "isPersonalMixError", "(Ljava/util/Set;)Z", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "updatePlaylistIfNeeded", "observeUserPlaylistUpdate", "onPageDataSourceInitiated", "", "storeId", "playbackState", "updatePlaybackItemState", "(Ljava/lang/String;I)Z", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "collectionId", "isCurrentCollection", "(Ljava/lang/String;)Z", "", "collectionPid", "(J)Z", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSearchResultItems", "()Ljava/util/List;", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemInViewModelWhenRemovedFromLibrary", "newItem", "updateItemInViewModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "isUserCreatedPlaylist", "contentItem", "isDownloadingCollection", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "invalidateOptionsMenu", "syncPlaylistToCloud", "onCleared", "offlineBannerVisible", "setOfflineBannerVisible", "searchTerm", "getPlaylistWithSearchTermData", "(Ljava/lang/String;)V", "resetPlaylistSearchMode", "reloadFromCloudServiceEvent", "getPreviewPlaybackItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "updatePreviewPlaybackItem", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "isPreviewPlaybackInProgress", "socialProfileId", "approve", "actOnCollabRequest", "(Ljava/lang/String;Z)V", "clonePlWithNonCollaboratableContent", "onCollectionAddedToMediaLibrary", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "checkForCollaborationPlaylistsInMediaLibrary", "runPlaylistDownloadsAudit", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "getPlaylistSearchSession", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "refreshPlaylistSearchDataSource", "Lcom/apple/android/medialibrary/results/SVMediaError;", "addSuggestedItemToPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeItemFromSearchPlaylistItems", "removeItemFromMainPlaylistItemsWithIndex", "addItemToMainPlaylistItemsWithIndex", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "playlistMediaApiResponse", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "submitPlaylistResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V", "submitResponse", "Lp7/c;", "playlistDataSourceFactory", "Landroidx/paging/T;", "buildPlaylistPageList", "(Lp7/c;)Landroidx/lifecycle/H;", "url", "collabApproveLink", "Landroidx/paging/T$d;", "getPagedListConfig", "()Landroidx/paging/T$d;", "resolveFavoritesPlaylistId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "itemRemovedFromPlaylist", "forceRefresh", "getQueryCommand", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCollabJoinLink", "updatePlaybackItemStateForSearchResults", "", "getSearchIdsToIndexForSearch", "()Ljava/util/Map;", "updateItemAtPositionInSearchResults", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "removePageLiveDataObservers", "cancelSearchJobListeners", "registerPlaylistSearchPageListener", "getPlaylistMediaApiResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "registerPlaylistSearchListener", "Lcom/apple/android/music/mediaapi/models/Song;", "getEmptyMediaEntity", "()Lcom/apple/android/music/mediaapi/models/Song;", "", "searchEntities", "mapSearchResultsIdsToIndex", "(Ljava/util/List;)V", "hasAdditionalPages", "createSearchPagedList", "registerSearchPageLiveDataObserver", "registerNormalPageLiveDataObserver", "newlyClonedPid", "Ljava/lang/Long;", "LAh/b;", "playlistUpdateDisposable", "LAh/b;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "LNj/r0;", "populateLibraryArtwork", "LNj/r0;", "viewsDirectlyRelatedContent", "Ljava/util/List;", "value", "existCollaborationPlaylists", "Z", "getExistCollaborationPlaylists", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "setItemPreviewed", "suggestionsDataImpressions", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestionsDataImpressions", "setSuggestionsDataImpressions", "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "persistentId", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "getUrl", "setUrl", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "forceCacheReload", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "isAutomaticPlay", "setAutomaticPlay", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "isContainerSelected", "setContainerSelected", "isAddMusicMode", "setAddMusicMode", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "queryCollaborationData", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "playlistLoadLiveData", "getPlaylistLoadLiveData", "invalidateOptionMenuLiveData", "getInvalidateOptionMenuLiveData", "Landroidx/lifecycle/MediatorLiveData;", "searchBottomLoadingAnimationLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getSearchBottomLoadingAnimationLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "result", "getResult", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "collabUpsellLiveData", "Landroidx/lifecycle/H;", "getCollabUpsellLiveData", "_artworkColorScheme", "Lm7/f;", "playlistSources", "Lcom/apple/android/music/mediaapi/models/Playlist;", "data", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getData", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "setData", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "setIdsToIndex", "(Ljava/util/Map;)V", "Lw9/a;", "mediaApi", "Lw9/a;", "mTrackSuggestionsResult$delegate", "Lai/k;", "getMTrackSuggestionsResult", "mTrackSuggestionsResult", "isSearchingInPlaylist", "dataSourceFactory", "Lp7/c;", "Lp7/e;", "searchDataSourceFactory", "Lp7/e;", "playlistSearchLiveData", "playlistSearchTerm", "getPlaylistSearchTerm", "setPlaylistSearchTerm", "searchItemsResult", "idsToIndexSearch", "jobSearchResults", "Landroidx/lifecycle/K;", "LA9/a;", "searchPageObserver", "Landroidx/lifecycle/K;", "hasPendingInvitees", "getHasPendingInvitees", "setHasPendingInvitees", "isEditingCollaborativePlaylist", "playlistUpdatedLocally", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchResultsMediatorLiveData", "getSearchResultsMediatorLiveData", "searchResultObserver", "views", "extraMap", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "selectedItemSateLiveData", "plClonedMutableLiveData", "getPlClonedMutableLiveData", "Lai/k;", "LAh/a;", "generalDisposableDelegate", "playlistLiveData", "rawPlaylistLiveData", "observablePlaylist", "getObservablePlaylist", "LZj/a;", "mutex", "LZj/a;", "LNj/D;", "getPlaylistErrorHandler", "LNj/D;", "liveDataObserver", "liveSearchDataObserver", "playbackStoreId", "getPlaybackStoreId", "setPlaybackStoreId", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "getColorScheme", "colorScheme", "getGeneralDisposable", "()LAh/a;", "getGeneralDisposable$delegate", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/lang/Object;", "generalDisposable", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistViewModel extends BaseViewModel implements InterfaceC11153g {
    public static final int $stable = 8;
    public static final int NUMBER_OF_SUGGESTED_ITEMS_PER_COLUMN = 5;
    private static final int PLAYLIST_PAGE_SIZE = 100;
    private static final String TAG = "PlaylistViewModel";
    private static final String VIEW_COLLABORATORS = "collaborators";
    private static final String VIEW_CONTRIBUTORS = "contributors";
    private static final String VIEW_FRIENDS_LISTENED = "friends-who-listened";
    private C20587f _artworkColorScheme;
    private String cloudId;
    private final AbstractC9138H<EnumC11152f> collabUpsellLiveData;
    private Playlist data;
    private C21530c dataSourceFactory;
    private final MutableLiveData<C11155i> errorLiveData;
    private boolean existCollaborationPlaylists;
    private Map<String, String> extraMap;
    private int filteredOutItemCount;
    private boolean forceCacheReload;
    private final InterfaceC8534k<C0135a> generalDisposableDelegate;
    private final InterfaceC4046D getPlaylistErrorHandler;
    private boolean hasPendingInvitees;
    private String highlightedTrackId;
    private String id;
    private Map<String, ? extends Set<Integer>> idsToIndex;
    private Map<String, Integer> idsToIndexSearch;
    private final MutableLiveData<Boolean> invalidateOptionMenuLiveData;
    private boolean isAddMusicMode;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private boolean isEditingCollaborativePlaylist;
    private boolean isPlayableOnLoad;
    private boolean isSearchingInPlaylist;
    private boolean isShowOfflineContentOnly;
    private MediaEntity itemPreviewed;
    private InterfaceC4124r0 jobSearchResults;
    private int launchMode;
    private final InterfaceC9141K<AbstractC9299T<MediaEntity>> liveDataObserver;
    private final InterfaceC9141K<AbstractC9299T<MediaEntity>> liveSearchDataObserver;

    /* JADX INFO: renamed from: mTrackSuggestionsResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mTrackSuggestionsResult;
    private InterfaceC24474a mediaApi;
    private PageRenderEvent metricsPageRenderEvent;
    private final InterfaceC8346a mutex;
    private Long newlyClonedPid;
    private final AbstractC9138H<Playlist> observablePlaylist;
    private Long persistentId;
    private final AbstractC9138H<Long> plClonedMutableLiveData;
    private String playbackStoreId;
    private AbstractC9138H<AbstractC9299T<MediaEntity>> playlistLiveData;
    private final MutableLiveData<MediaApiResponse> playlistLoadLiveData;
    private AbstractC9138H<AbstractC9299T<MediaEntity>> playlistSearchLiveData;
    private String playlistSearchTerm;
    private final Set<AbstractC9138H<AbstractC9299T<MediaEntity>>> playlistSources;
    private InterfaceC0136b playlistUpdateDisposable;
    private boolean playlistUpdatedLocally;
    private InterfaceC4124r0 populateLibraryArtwork;
    private boolean queryCollaborationData;
    private final MutableLiveData<Playlist> rawPlaylistLiveData;
    private final MediatorLiveData<AbstractC9299T<MediaEntity>> result;
    private final MediatorLiveData<Boolean> searchBottomLoadingAnimationLiveData;
    private C21532e searchDataSourceFactory;
    private List<MediaEntity> searchItemsResult;
    private InterfaceC9141K<C0093a> searchPageObserver;
    private InterfaceC9141K<MediaApiSearchResultsResponse> searchResultObserver;
    private final MediatorLiveData<MediaApiSearchResultsResponse> searchResultsMediatorLiveData;
    private MediaApiPlaylistSearchSession searchSession;
    private final Set<String> selectedItemIds;
    private final MutableLiveData<Set<String>> selectedItemSateLiveData;
    private boolean shouldSyncPlaylistToCloud;
    private PlaylistSuggestionData suggestionsDataImpressions;
    private String url;
    private final List<String> views;
    private final List<String> viewsDirectlyRelatedContent;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$A */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$saveSuggestedItemsImpressions$2", m24904f = "PlaylistViewModel.kt", m24905l = {1050}, m24906m = "invokeSuspend")
    public static final class C11108A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40684a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinkedHashMap f40686c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19573B f40687d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11108A(LinkedHashMap linkedHashMap, C19573B c19573b, Continuation continuation) {
            super(2, continuation);
            this.f40686c = linkedHashMap;
            this.f40687d = c19573b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11108A(this.f40686c, this.f40687d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11108A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40684a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474a = playlistViewModel.mediaApi;
                this.f40684a = 1;
                obj = interfaceC24474a.mo30628p(this.f40686c, this.f40687d, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((MediaApiSuggestedEntitiesResponse) obj) != null) {
                String unused = PlaylistViewModel.TAG;
                PlaylistSuggestionData suggestionsDataImpressions = playlistViewModel.getSuggestionsDataImpressions();
                if (suggestionsDataImpressions != null) {
                    suggestionsDataImpressions.clearSuggestionsData();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11109B extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11110C extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
            th2.getMessage();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$D */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$syncPlaylistToCloud$1", m24904f = "PlaylistViewModel.kt", m24905l = {1418}, m24906m = "invokeSuspend")
    public static final class C11111D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40688a;

        public C11111D(Continuation<? super C11111D> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11111D(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11111D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            C3651d playlist;
            AbstractC25927m abstractC25927mM32286e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40688a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Long persistentId = playlistViewModel.getPersistentId();
                if (persistentId != null) {
                    long jLongValue = persistentId.longValue();
                    String unused = PlaylistViewModel.TAG;
                    playlist = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, jLongValue);
                } else {
                    playlist = null;
                }
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    String unused2 = PlaylistViewModel.TAG;
                    return Unit.f64582a;
                }
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.isReady()) {
                    int i11 = C2276J.f7313h;
                    SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                    C19981l.m26525g(library, "library");
                    C19981l.m26525g(playlist, "playlist");
                    C1002a operationManager = c10503a.f38368d;
                    C19981l.m26525g(operationManager, "operationManager");
                    C1000b idGenerator = c10503a.f38369e;
                    C19981l.m26525g(idGenerator, "idGenerator");
                    C2276J c2276j = new C2276J(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), playlist, library, c10503a);
                    ExecutorService executorService = AbstractC2287V.f7345e;
                    C4518o c4518o = C7482a.f25397a;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c2276j.m32296l(new C4507d(executorService)), new C1570i(c2276j, operationManager)), new C1569h(c2276j, operationManager)), new C1571j(c2276j, operationManager));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("syncPlaylistToCloud error, state = " + c10503a.f38372h));
                }
                this.f40688a = 1;
                obj = C15515P0.m19376a(abstractC25927mM32286e, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            SVMediaError sVMediaError = (SVMediaError) obj;
            if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                C4060K.m6151c(Log.e(PlaylistViewModel.TAG, "Sync playlist to cloud to error: " + sVMediaError.code()));
            } else {
                String unused3 = PlaylistViewModel.TAG;
                playlistViewModel.setShouldSyncPlaylistToCloud(false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11112E extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1", m24904f = "PlaylistViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11113F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11112E f40691b;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1$2", m24904f = "PlaylistViewModel.kt", m24905l = {1100}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f40692a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4068O f40693b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ PlaylistViewModel f40694c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4068O c4068o, PlaylistViewModel playlistViewModel, Continuation continuation) {
                super(2, continuation);
                this.f40693b = c4068o;
                this.f40694c = playlistViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f40693b, this.f40694c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f40692a;
                C4068O c4068o = this.f40693b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    if (c4068o.isActive()) {
                        this.f40692a = 1;
                        if (c4068o.m6278O(this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                if (c4068o.mo6136z()) {
                    c4068o.m6285Y();
                    Unit unit = Unit.f64582a;
                }
                C4060K.m6151c(Log.d(PlaylistViewModel.TAG, "Pl was updated. false"));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC18306a implements InterfaceC4046D {
            @Override // p292Nj.InterfaceC4046D
            public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
                String unused = PlaylistViewModel.TAG;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1$result$1", m24904f = "PlaylistViewModel.kt", m24905l = {1085}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f40695a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f40696b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C3651d f40697c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3651d c3651d, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f40697c = c3651d;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f40697c, continuation);
                cVar.f40696b = obj;
                return cVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                InterfaceC4052G interfaceC4052G;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f40695a;
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f40696b;
                        try {
                            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                            if (mediaLibraryM15114d0 == null) {
                                String unused = PlaylistViewModel.TAG;
                                return Unit.f64582a;
                            }
                            AbstractC25927m<C10523j> abstractC25927mM15141w0 = ((C10503a) mediaLibraryM15114d0).m15141w0(C0354c.m568l(this.f40697c), MediaLibrary.EnumC10502g.SubscribedPlaylistTTL);
                            this.f40696b = interfaceC4052G2;
                            this.f40695a = 1;
                            Object objM19376a = C15515P0.m19376a(abstractC25927mM15141w0, this);
                            if (objM19376a == enumC18475a) {
                                return enumC18475a;
                            }
                            obj = objM19376a;
                            interfaceC4052G = interfaceC4052G2;
                        } catch (Exception unused2) {
                            interfaceC4052G = interfaceC4052G2;
                            C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
                            String unused3 = PlaylistViewModel.TAG;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC4052G = (InterfaceC4052G) this.f40696b;
                        try {
                            C8541r.m11034b(obj);
                        } catch (Exception unused4) {
                            C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
                            String unused5 = PlaylistViewModel.TAG;
                        }
                    }
                    C19981l.m26522d(obj);
                    return Unit.f64582a;
                } catch (CancellationException e10) {
                    String unused6 = PlaylistViewModel.TAG;
                    String unused7 = PlaylistViewModel.TAG;
                    throw e10;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11113F(C11112E c11112e, Continuation continuation) {
            super(2, continuation);
            this.f40691b = c11112e;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11113F(this.f40691b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11113F) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            C3651d c3651dM1162t = C0584G.m1162t(playlistViewModel.getData());
            if (c3651dM1162t != null) {
                C23408a c23408aM12808a = C9161c0.m12808a(playlistViewModel);
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(C9161c0.m12808a(playlistViewModel), new b(InterfaceC4046D.a.f13735a), null, new a(C4101g.m6219a(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.f40691b), null, new c(c3651dM1162t, null), 2), playlistViewModel, null), 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11115b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40698a;

        static {
            int[] iArr = new int[EnumC0094b.values().length];
            try {
                iArr[EnumC0094b.ON_PAGE_LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0094b.ON_PAGE_LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0094b.ON_PAGE_LOADING_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0094b.OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40698a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11116c extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$actOnCollabRequest$2", m24904f = "PlaylistViewModel.kt", m24905l = {1732}, m24906m = "invokeSuspend")
    public static final class C11117d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40699a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Pair<String, Boolean>[] f40701c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11117d(Pair<String, Boolean>[] pairArr, Continuation<? super C11117d> continuation) {
            super(2, continuation);
            this.f40701c = pairArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11117d(this.f40701c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11117d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40699a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C22774l c22774l = new C22774l();
                Playlist data = PlaylistViewModel.this.getData();
                Long persistentId = data != null ? data.getPersistentId() : null;
                C19981l.m26522d(persistentId);
                long jLongValue = persistentId.longValue();
                this.f40699a = 1;
                obj = c22774l.m29104a(jLongValue, this.f40701c, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22931a c22931a = (C22931a) obj;
            String unused = PlaylistViewModel.TAG;
            Objects.toString(c22931a);
            if (c22931a.f76594a != null) {
                String unused2 = PlaylistViewModel.TAG;
                Objects.toString(c22931a.f76594a);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11118e extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$addItemToEntities$2", m24904f = "PlaylistViewModel.kt", m24905l = {1903, C13449BR.textColorOverride}, m24906m = "invokeSuspend")
    public static final class C11119f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC8346a f40702a;

        /* JADX INFO: renamed from: b */
        public List f40703b;

        /* JADX INFO: renamed from: c */
        public PlaylistViewModel f40704c;

        /* JADX INFO: renamed from: d */
        public int f40705d;

        /* JADX INFO: renamed from: e */
        public int f40706e;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ MediaEntity f40708g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ List<MediaEntity> f40709h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f40710j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11119f(MediaEntity mediaEntity, List<MediaEntity> list, int i10, Continuation<? super C11119f> continuation) {
            super(2, continuation);
            this.f40708g = mediaEntity;
            this.f40709h = list;
            this.f40710j = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11119f(this.f40708g, this.f40709h, this.f40710j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11119f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        
            if (r12 == r0) goto L29;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            InterfaceC8346a interfaceC8346a;
            List<MediaEntity> list;
            int i10;
            PlaylistViewModel playlistViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f40706e;
            MediaEntity mediaEntity = this.f40708g;
            PlaylistViewModel playlistViewModel2 = PlaylistViewModel.this;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = playlistViewModel2.mutex;
                this.f40702a = interfaceC8346a;
                list = this.f40709h;
                this.f40703b = list;
                this.f40704c = playlistViewModel2;
                i10 = this.f40710j;
                this.f40705d = i10;
                this.f40706e = 1;
                if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                    playlistViewModel = playlistViewModel2;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                i10 = this.f40705d;
                playlistViewModel = this.f40704c;
                list = this.f40703b;
                interfaceC8346a = this.f40702a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            SVMediaError sVMediaError = (SVMediaError) obj;
            if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
                String unused = PlaylistViewModel.TAG;
                mediaEntity.getTitle();
                Playlist data = playlistViewModel2.getData();
                if (data != null) {
                    data.getTitle();
                }
            } else {
                String unused2 = PlaylistViewModel.TAG;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                mediaEntity.getTitle();
                Playlist data2 = playlistViewModel2.getData();
                if (data2 != null) {
                    data2.getTitle();
                }
                Objects.toString(enumC10513aCode);
                new Throwable().fillInStackTrace();
            }
            return Unit.f64582a;
            if (list != null) {
                try {
                    list.remove(i10);
                } catch (Throwable th2) {
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            if ((list != null ? list.size() : 0) > 5 && list != null) {
                list.add(i10, list.remove(list.size() - 1));
            }
            playlistViewModel.getMTrackSuggestionsResult().postValue(list);
            Unit unit = Unit.f64582a;
            interfaceC8346a.mo10874b(null);
            playlistViewModel2.refreshData();
            this.f40702a = null;
            this.f40703b = null;
            this.f40704c = null;
            this.f40706e = 2;
            obj = playlistViewModel2.addSuggestedItemToPlaylist(mediaEntity, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", m24904f = "PlaylistViewModel.kt", m24905l = {C13449BR.useWidePointer}, m24906m = "addSuggestedItemToPlaylist")
    public static final class C11120g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f40711a;

        /* JADX INFO: renamed from: c */
        public int f40713c;

        public C11120g(Continuation<? super C11120g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40711a = obj;
            this.f40713c |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.addSuggestedItemToPlaylist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11121h extends AbstractC9299T.a<MediaEntity> {
        public C11121h() {
        }

        @Override // androidx.paging.AbstractC9299T.a
        /* JADX INFO: renamed from: a */
        public final void mo13171a(MediaEntity mediaEntity) {
            MediaEntity itemAtEnd = mediaEntity;
            C19981l.m26525g(itemAtEnd, "itemAtEnd");
            String unused = PlaylistViewModel.TAG;
        }

        @Override // androidx.paging.AbstractC9299T.a
        /* JADX INFO: renamed from: b */
        public final void mo13172b(MediaEntity mediaEntity) {
            MediaEntity itemAtFront = mediaEntity;
            C19981l.m26525g(itemAtFront, "itemAtFront");
            String unused = PlaylistViewModel.TAG;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            playlistViewModel.getUrl();
            playlistViewModel.checkForCollabLink();
            playlistViewModel.invalidateOptionsMenu();
        }

        @Override // androidx.paging.AbstractC9299T.a
        /* JADX INFO: renamed from: c */
        public final void mo13173c() {
            PlaylistViewModel.this.checkForCollabLink();
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11122i extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollabLink$2", m24904f = "PlaylistViewModel.kt", m24905l = {742}, m24906m = "invokeSuspend")
    public static final class C11123j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40715a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f40717a;

            static {
                int[] iArr = new int[EnumC24915b.values().length];
                try {
                    iArr[EnumC24915b.JOINED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC24915b.PENDING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC24915b.NOT_JOINED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC24915b.UKNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f40717a = iArr;
            }
        }

        public C11123j(Continuation<? super C11123j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11123j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11123j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:56:0x011a  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40715a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = PlaylistViewModel.TAG;
                Playlist data = playlistViewModel.getData();
                if (data != null) {
                    data.getId();
                }
                playlistViewModel.getUrl();
                C22774l c22774l = new C22774l();
                Playlist data2 = playlistViewModel.getData();
                String id2 = data2 != null ? data2.getId() : null;
                C19981l.m26522d(id2);
                String url = playlistViewModel.getUrl();
                C19981l.m26522d(url);
                this.f40715a = 1;
                obj = c22774l.m29105b(id2, url, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C22932b c22932b = (C22932b) obj;
            String unused2 = PlaylistViewModel.TAG;
            Objects.toString(c22932b);
            if (c22932b.f76595a == null) {
                int i11 = a.f40717a[c22932b.f76597c.ordinal()];
                if (i11 != 1 && i11 != 2) {
                    if (i11 == 3) {
                        if (C19981l.m26521c(c22932b.f76596b, Boolean.TRUE)) {
                            C15564i c15564i = C15564i.f52666a;
                            AbstractC9138H<EnumC11152f> collabUpsellLiveData = playlistViewModel.getCollabUpsellLiveData();
                            EnumC11152f enumC11152f = EnumC11152f.JOIN_UPSELL_OPENINVITATION;
                            c15564i.getClass();
                            C15564i.m19413B(collabUpsellLiveData, enumC11152f);
                        } else {
                            C15564i c15564i2 = C15564i.f52666a;
                            AbstractC9138H<EnumC11152f> collabUpsellLiveData2 = playlistViewModel.getCollabUpsellLiveData();
                            EnumC11152f enumC11152f2 = EnumC11152f.JOIN_UPSELL_CLOSEINVITATION;
                            c15564i2.getClass();
                            C15564i.m19413B(collabUpsellLiveData2, enumC11152f2);
                        }
                    } else {
                        if (i11 != 4) {
                            throw new C8537n();
                        }
                        C4060K.m6151c(Log.e(PlaylistViewModel.TAG, "checkForCollabLink: CollabStatus unknown!"));
                    }
                }
            } else {
                String unused3 = PlaylistViewModel.TAG;
                Error error = c22932b.f76595a;
                error.getCode();
                String code = error.getCode();
                if (code == null) {
                    playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_GENERIC));
                } else {
                    int iHashCode = code.hashCode();
                    if (iHashCode != -1215942833) {
                        if (iHashCode != -840997486) {
                            if (iHashCode == 1353225353 && code.equals("COLLABORATION_MAX_ACTIVE_COLLABORATORS")) {
                                playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_MAX_USERS));
                            } else {
                                playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_GENERIC));
                            }
                        } else if (code.equals("COLLABORATION_MAX_PENDING_REQUEST")) {
                            playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_MAX_PENDING));
                        } else {
                            playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_GENERIC));
                        }
                    } else if (code.equals("CAN_JOIN_COLLABORATION_INVITE_EXPIRED")) {
                        String unused4 = PlaylistViewModel.TAG;
                        playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_EXPIRED_INVITATION));
                    } else {
                        playlistViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_GENERIC));
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11124k extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollaborationPlaylistsInMediaLibrary$2", m24904f = "PlaylistViewModel.kt", m24905l = {1790}, m24906m = "invokeSuspend")
    public static final class C11125l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40718a;

        public C11125l(Continuation<? super C11125l> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11125l(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11125l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40718a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC25927m<Boolean> abstractC25927mIsEmptyCollaborationPlaylists = LibraryQueryHelper.isEmptyCollaborationPlaylists();
                this.f40718a = 1;
                obj = C15515P0.m19376a(abstractC25927mIsEmptyCollaborationPlaylists, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            boolean z10 = !((Boolean) obj).booleanValue();
            String unused = PlaylistViewModel.TAG;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (z10 != playlistViewModel.getExistCollaborationPlaylists()) {
                playlistViewModel.existCollaborationPlaylists = z10;
                playlistViewModel.invalidateOptionsMenu();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11126m extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$clonePlWithNonCollaboratableContent$2", m24904f = "PlaylistViewModel.kt", m24905l = {1749}, m24906m = "invokeSuspend")
    public static final class C11127n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40720a;

        public C11127n(Continuation<? super C11127n> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11127n(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11127n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40720a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (playlistViewModel.getPersistentId() != null) {
                    C22774l c22774l = new C22774l();
                    Long persistentId = playlistViewModel.getPersistentId();
                    C19981l.m26522d(persistentId);
                    long jLongValue = persistentId.longValue();
                    this.f40720a = 1;
                    obj = c22774l.m29107d(jLongValue, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            long jLongValue2 = ((Number) obj).longValue();
            if (jLongValue2 > 0) {
                String unused = PlaylistViewModel.TAG;
                playlistViewModel.newlyClonedPid = new Long(jLongValue2);
                C15564i c15564i = C15564i.f52666a;
                AbstractC9138H<Long> plClonedMutableLiveData = playlistViewModel.getPlClonedMutableLiveData();
                Long l = new Long(jLongValue2);
                c15564i.getClass();
                C15564i.m19413B(plClonedMutableLiveData, l);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11128o extends AbstractC9299T.a<MediaEntity> {
        @Override // androidx.paging.AbstractC9299T.a
        /* JADX INFO: renamed from: a */
        public final void mo13171a(MediaEntity mediaEntity) {
            MediaEntity itemAtEnd = mediaEntity;
            C19981l.m26525g(itemAtEnd, "itemAtEnd");
            String unused = PlaylistViewModel.TAG;
        }

        @Override // androidx.paging.AbstractC9299T.a
        /* JADX INFO: renamed from: b */
        public final void mo13172b(MediaEntity mediaEntity) {
            MediaEntity itemAtFront = mediaEntity;
            C19981l.m26525g(itemAtFront, "itemAtFront");
            String unused = PlaylistViewModel.TAG;
        }

        @Override // androidx.paging.AbstractC9299T.a
        /* JADX INFO: renamed from: c */
        public final void mo13173c() {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1", m24904f = "PlaylistViewModel.kt", m24905l = {579, 583, 617}, m24906m = "invokeSuspend")
    public static final class C11129p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40722a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f40724c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f40725d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f40726e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f40727f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ long f40728g;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$1", m24904f = "PlaylistViewModel.kt", m24905l = {605, 612}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super MediaApiResponse>, MediaApiResponse, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public int f40729a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f40730b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ MediaApiResponse f40731c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ boolean f40732d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f40732d = z10;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, MediaApiResponse mediaApiResponse, Continuation<? super Boolean> continuation) {
                a aVar = new a(this.f40732d, continuation);
                aVar.f40730b = interfaceC4866h;
                aVar.f40731c = mediaApiResponse;
                return aVar.invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
            
                if (r6.emit(r1, r5) == r0) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
            
                r5 = r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
            
                if (r6.emit(r1, r5) == r0) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
            
                return r0;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                MediaApiResponse mediaApiResponse;
                MediaApiResponse mediaApiResponse2;
                boolean z10;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f40729a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f40730b;
                    mediaApiResponse = this.f40731c;
                    if (this.f40732d) {
                        if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                            this.f40730b = mediaApiResponse;
                            this.f40729a = 1;
                        }
                        z10 = false;
                        if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                            z10 = true;
                        }
                        return Boolean.valueOf(!z10);
                    }
                    this.f40730b = mediaApiResponse;
                    this.f40729a = 2;
                } else {
                    if (i10 != 1 && i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiResponse2 = (MediaApiResponse) this.f40730b;
                    C8541r.m11034b(obj);
                }
                mediaApiResponse = mediaApiResponse2;
                z10 = false;
                if (mediaApiResponse != null) {
                    z10 = true;
                }
                return Boolean.valueOf(!z10);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlaylistViewModel f40733a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MediaApiQueryCmd f40734b;

            public b(long j10, PlaylistViewModel playlistViewModel, MediaApiQueryCmd mediaApiQueryCmd) {
                this.f40733a = playlistViewModel;
                this.f40734b = mediaApiQueryCmd;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                System.currentTimeMillis();
                String unused = PlaylistViewModel.TAG;
                if (mediaApiResponse != null) {
                    mediaApiResponse.isCommandCompleted();
                }
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                boolean zIsCommandCompleted = mediaApiResponse != null ? mediaApiResponse.isCommandCompleted() : false;
                String unused2 = PlaylistViewModel.TAG;
                if (mediaApiResponse != null) {
                    mediaApiResponse.isCommandCompleted();
                }
                Objects.toString(mediaEntity);
                boolean z10 = mediaEntity instanceof LibraryPlaylist;
                MediaApiQueryCmd mediaApiQueryCmd = this.f40734b;
                PlaylistViewModel playlistViewModel = this.f40733a;
                if (!z10 || zIsCommandCompleted) {
                    String unused3 = PlaylistViewModel.TAG;
                    playlistViewModel.getIsCatalogSubmitted().set(true);
                    playlistViewModel.submitPlaylistResponse(mediaApiResponse, mediaApiQueryCmd);
                } else {
                    InterfaceC4124r0 interfaceC4124r0 = playlistViewModel.populateLibraryArtwork;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(null);
                    }
                    playlistViewModel.populateLibraryArtwork = C4101g.m6221c(C9161c0.m12808a(playlistViewModel), new C11165s(InterfaceC4046D.a.f13735a), null, new C11164r(playlistViewModel, mediaApiResponse, mediaApiQueryCmd, null), 2);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11129p(boolean z10, boolean z11, boolean z12, boolean z13, long j10, Continuation<? super C11129p> continuation) {
            super(2, continuation);
            this.f40724c = z10;
            this.f40725d = z11;
            this.f40726e = z12;
            this.f40727f = z13;
            this.f40728g = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11129p(this.f40724c, this.f40725d, this.f40726e, this.f40727f, this.f40728g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11129p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0068 A[PHI: r8
          0x0068: PHI (r8v11 java.lang.Object) = (r8v7 java.lang.Object), (r8v0 java.lang.Object) binds: [B:27:0x0065, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x0078  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
        
            if (r8 == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00d1, code lost:
        
            if (r1.collect(r4, r7) == r0) goto L36;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaApiQueryCmd mediaApiQueryCmd;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40722a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    C8541r.m11034b(obj);
                    mediaApiQueryCmd = (MediaApiQueryCmd) obj;
                    boolean z10 = this.f40726e;
                    mediaApiQueryCmd.setIgnoreCache(z10);
                    mediaApiQueryCmd.setForceRefresh(z10);
                    if (playlistViewModel.playlistUpdatedLocally && mediaApiQueryCmd.getSources().contains(new Integer(1))) {
                        Set setM14431Q0 = C10083v.m14431Q0(mediaApiQueryCmd.getSources());
                        setM14431Q0.remove(new Integer(1));
                        mediaApiQueryCmd.setSources(C10083v.m14433R0(setM14431Q0));
                    }
                    playlistViewModel.getIsCatalogSubmitted().set(false);
                    C4877m0 c4877m0 = new C4877m0(new C4839M(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(mediaApiQueryCmd), new a(this.f40727f, null), null));
                    b bVar = new b(this.f40728g, playlistViewModel, mediaApiQueryCmd);
                    this.f40722a = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            String url = playlistViewModel.getUrl();
            if (url == null || C1708A.m2860Q(url) || !Uri.parse(url).getPathSegments().contains("library-mix")) {
                this.f40722a = 2;
                obj = playlistViewModel.getQueryCommand(this.f40724c, this.f40725d, this);
                if (obj != enumC18475a) {
                    mediaApiQueryCmd = (MediaApiQueryCmd) obj;
                    boolean z11 = this.f40726e;
                    mediaApiQueryCmd.setIgnoreCache(z11);
                    mediaApiQueryCmd.setForceRefresh(z11);
                    if (playlistViewModel.playlistUpdatedLocally) {
                        Set setM14431Q1 = C10083v.m14431Q0(mediaApiQueryCmd.getSources());
                        setM14431Q1.remove(new Integer(1));
                        mediaApiQueryCmd.setSources(C10083v.m14433R0(setM14431Q1));
                    }
                    playlistViewModel.getIsCatalogSubmitted().set(false);
                    C4877m0 c4877m1 = new C4877m0(new C4839M(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(mediaApiQueryCmd), new a(this.f40727f, null), null));
                    b bVar2 = new b(this.f40728g, playlistViewModel, mediaApiQueryCmd);
                    this.f40722a = 3;
                }
            } else {
                this.f40722a = 1;
                obj = playlistViewModel.resolveFavoritesPlaylistId(this);
            }
            return enumC18475a;
            if (!((Boolean) obj).booleanValue()) {
                return Unit.f64582a;
            }
            this.f40722a = 2;
            obj = playlistViewModel.getQueryCommand(this.f40724c, this.f40725d, this);
            if (obj != enumC18475a) {
                mediaApiQueryCmd = (MediaApiQueryCmd) obj;
                boolean z12 = this.f40726e;
                mediaApiQueryCmd.setIgnoreCache(z12);
                mediaApiQueryCmd.setForceRefresh(z12);
                if (playlistViewModel.playlistUpdatedLocally) {
                    Set setM14431Q2 = C10083v.m14431Q0(mediaApiQueryCmd.getSources());
                    setM14431Q2.remove(new Integer(1));
                    mediaApiQueryCmd.setSources(C10083v.m14433R0(setM14431Q2));
                }
                playlistViewModel.getIsCatalogSubmitted().set(false);
                C4877m0 c4877m2 = new C4877m0(new C4839M(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(mediaApiQueryCmd), new a(this.f40727f, null), null));
                b bVar3 = new b(this.f40728g, playlistViewModel, mediaApiQueryCmd);
                this.f40722a = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", m24904f = "PlaylistViewModel.kt", m24905l = {903}, m24906m = "getQueryCommand")
    public static final class C11130q extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public PlaylistViewModel f40735a;

        /* JADX INFO: renamed from: b */
        public Playlist f40736b;

        /* JADX INFO: renamed from: c */
        public boolean f40737c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f40738d;

        /* JADX INFO: renamed from: f */
        public int f40740f;

        public C11130q(Continuation<? super C11130q> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40738d = obj;
            this.f40740f |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.getQueryCommand(false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11131r extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getUserPlaylistSuggestions$2", m24904f = "PlaylistViewModel.kt", m24905l = {1011, 1903}, m24906m = "invokeSuspend")
    public static final class C11132s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaApiSuggestedEntitiesResponse f40741a;

        /* JADX INFO: renamed from: b */
        public ArrayList f40742b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8346a f40743c;

        /* JADX INFO: renamed from: d */
        public int f40744d;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ LinkedHashMap f40746f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C19573B f40747g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f40748h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11132s(LinkedHashMap linkedHashMap, C19573B c19573b, boolean z10, Continuation continuation) {
            super(2, continuation);
            this.f40746f = linkedHashMap;
            this.f40747g = c19573b;
            this.f40748h = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11132s(this.f40746f, this.f40747g, this.f40748h, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11132s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0099 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #0 {all -> 0x009d, blocks: (B:33:0x0087, B:35:0x008d, B:37:0x0093, B:39:0x0099), top: B:56:0x0087 }] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            ArrayList arrayListM14428O0;
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse;
            InterfaceC8346a interfaceC8346a;
            MediaApiResponse suggestedEntities;
            MediaEntity[] data2;
            ArrayList arrayListM14382p0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40744d;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            ArrayList arrayListM14382p1 = null;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474a = playlistViewModel.mediaApi;
                this.f40744d = 1;
                obj = interfaceC24474a.mo30628p(this.f40746f, this.f40747g, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a = this.f40743c;
                arrayListM14428O0 = this.f40742b;
                mediaApiSuggestedEntitiesResponse = this.f40741a;
                C8541r.m11034b(obj);
            }
            try {
                suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                if (suggestedEntities != null && (data2 = suggestedEntities.getData()) != null) {
                    arrayListM14382p0 = C10075n.m14382p0(data2);
                    if (arrayListM14428O0 != null) {
                        arrayListM14428O0.addAll(arrayListM14382p0);
                    }
                }
                interfaceC8346a.mo10874b(null);
                playlistViewModel.getMTrackSuggestionsResult().postValue(arrayListM14428O0);
                return Unit.f64582a;
            } catch (Throwable th2) {
                interfaceC8346a.mo10874b(null);
                throw th2;
            }
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse2 = (MediaApiSuggestedEntitiesResponse) obj;
            if ((mediaApiSuggestedEntitiesResponse2 != null ? mediaApiSuggestedEntitiesResponse2.getSuggestedEntities() : null) != null) {
                String unused = PlaylistViewModel.TAG;
                String unused2 = PlaylistViewModel.TAG;
                MediaApiResponse suggestedEntities2 = mediaApiSuggestedEntitiesResponse2.getSuggestedEntities();
                if ((suggestedEntities2 != null ? suggestedEntities2.getData() : null) != null) {
                    if (this.f40748h) {
                        List list = (List) playlistViewModel.getMTrackSuggestionsResult().getValue();
                        arrayListM14428O0 = list != null ? C10083v.m14428O0(list) : null;
                        InterfaceC8346a interfaceC8346a2 = playlistViewModel.mutex;
                        this.f40741a = mediaApiSuggestedEntitiesResponse2;
                        this.f40742b = arrayListM14428O0;
                        this.f40743c = interfaceC8346a2;
                        this.f40744d = 2;
                        if (interfaceC8346a2.mo10873a(this) != enumC18475a) {
                            mediaApiSuggestedEntitiesResponse = mediaApiSuggestedEntitiesResponse2;
                            interfaceC8346a = interfaceC8346a2;
                            suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                            if (suggestedEntities != null) {
                                arrayListM14382p0 = C10075n.m14382p0(data2);
                                if (arrayListM14428O0 != null) {
                                    arrayListM14428O0.addAll(arrayListM14382p0);
                                }
                            }
                            interfaceC8346a.mo10874b(null);
                            playlistViewModel.getMTrackSuggestionsResult().postValue(arrayListM14428O0);
                        }
                        return enumC18475a;
                    }
                    MutableLiveData mTrackSuggestionsResult = playlistViewModel.getMTrackSuggestionsResult();
                    MediaApiResponse suggestedEntities3 = mediaApiSuggestedEntitiesResponse2.getSuggestedEntities();
                    if (suggestedEntities3 != null && (data = suggestedEntities3.getData()) != null) {
                        arrayListM14382p1 = C10075n.m14382p0(data);
                    }
                    mTrackSuggestionsResult.postValue(arrayListM14382p1);
                    PlaylistSuggestionData suggestionsDataImpressions = playlistViewModel.getSuggestionsDataImpressions();
                    if (suggestionsDataImpressions != null) {
                        suggestionsDataImpressions.clearSuggestionsData();
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11133t<T> implements InterfaceC0876h {
        public C11133t() {
        }

        @Override // p083Dh.InterfaceC0876h
        public final boolean test(Object obj) {
            PlaylistViewModel playlistViewModel;
            Playlist data;
            LibraryAttributes libraryAttributes;
            C23672c libraryEntityChangedEvent = (C23672c) obj;
            C19981l.m26525g(libraryEntityChangedEvent, "libraryEntityChangedEvent");
            if (libraryEntityChangedEvent.f79160b != 4 || (data = (playlistViewModel = PlaylistViewModel.this).getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null) {
                return false;
            }
            return libraryEntityChangedEvent.f79159a == libraryAttributes.getPersistentId() && playlistViewModel.getData() != null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11134u<T> implements InterfaceC0873e {
        public C11134u() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            boolean z10;
            C23672c changeEvent = (C23672c) obj;
            C19981l.m26525g(changeEvent, "changeEvent");
            String unused = PlaylistViewModel.TAG;
            changeEvent.toString();
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            Playlist data = playlistViewModel.getData();
            if (data != null) {
                if (data.isCollaborated()) {
                    z10 = changeEvent.f79161c == EnumC23673d.UPDATED_PLAYLIST;
                }
            }
            playlistViewModel.reloadData(z10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$v */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", m24904f = "PlaylistViewModel.kt", m24905l = {1292}, m24906m = "onTrackAddedToLibrary")
    public static final class C11135v extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public PlaylistViewModel f40751a;

        /* JADX INFO: renamed from: b */
        public MediaEntity f40752b;

        /* JADX INFO: renamed from: c */
        public int f40753c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f40754d;

        /* JADX INFO: renamed from: f */
        public int f40756f;

        public C11135v(Continuation<? super C11135v> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40754d = obj;
            this.f40756f |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.onTrackAddedToLibrary(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11136w extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$x */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$reloadData$2", m24904f = "PlaylistViewModel.kt", m24905l = {C13449BR.repeatActionAllowed}, m24906m = "invokeSuspend")
    public static final class C11137x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40757a;

        public C11137x(Continuation<? super C11137x> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C11137x(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11137x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40757a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f40757a = 1;
                obj = C19403T0.m25717e().m25680e(C19403T0.f62137e, Boolean.FALSE, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                PlaylistViewModel.this.checkForCollaborationPlaylistsInMediaLibrary();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$y */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", m24904f = "PlaylistViewModel.kt", m24905l = {841}, m24906m = "resolveFavoritesPlaylistId")
    public static final class C11138y extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public PlaylistViewModel f40759a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40760b;

        /* JADX INFO: renamed from: d */
        public int f40762d;

        public C11138y(Continuation<? super C11138y> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40760b = obj;
            this.f40762d |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.resolveFavoritesPlaylistId(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11139z extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.viewsDirectlyRelatedContent = C10076o.m14390t(VIEW_FRIENDS_LISTENED, "collaborators", VIEW_CONTRIBUTORS);
        this.persistentId = 0L;
        this.selectedItemIds = new LinkedHashSet();
        this.queryCollaborationData = true;
        this.errorLiveData = new MutableLiveData<>();
        this.playlistLoadLiveData = new MutableLiveData<>();
        this.invalidateOptionMenuLiveData = new MutableLiveData<>();
        this.searchBottomLoadingAnimationLiveData = new MediatorLiveData<>();
        this.result = new MediatorLiveData<>();
        this.collabUpsellLiveData = new SingleLiveEventObservable();
        this.playlistSources = new LinkedHashSet();
        this.mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.mTrackSuggestionsResult = C8535l.m11031b(new C7110O(1));
        this.searchResultsMediatorLiveData = new MediatorLiveData<>();
        this.views = C10076o.m14392v(Relationship.FEATURED_ARTISTS_RELATIONSHIP_KEY);
        this.extraMap = C10056H.m14325t(new Pair("offset", "0"), new Pair("limit[tracks]", "100"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, C10083v.m14454j0(C10076o.m14390t("extendedAssetUrls", "offers", "editorialArtwork", "editorialVideo", SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE), ",", null, null, null, 62)), new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("include", "tracks,curator"), new Pair("omit[resource]", "autos"));
        this.metricsPageRenderEvent = pageRenderEvent;
        this.selectedItemSateLiveData = new MutableLiveData<>(getSelectedItemIds());
        this.plClonedMutableLiveData = new SingleLiveEventObservable();
        this.generalDisposableDelegate = C8535l.m11031b(new C9886g(1));
        MutableLiveData<Playlist> mutableLiveData = new MutableLiveData<>();
        this.rawPlaylistLiveData = mutableLiveData;
        this.observablePlaylist = mutableLiveData;
        this.mutex = C8349d.m10877a();
        this.getPlaylistErrorHandler = new C11109B(InterfaceC4046D.a.f13735a);
        this.liveDataObserver = new C11163q(this, 0);
        this.liveSearchDataObserver = new C10987i(this, 1);
    }

    private final void addItemToMainPlaylistItemsWithIndex(MediaEntity item, int uiIndex) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        Map<String, Relationship> relationships3;
        Relationship relationship3;
        MediaEntity[] entities;
        Playlist data = getData();
        ArrayList arrayListM14382p0 = (data == null || (relationships3 = data.getRelationships()) == null || (relationship3 = relationships3.get("tracks")) == null || (entities = relationship3.getEntities()) == null) ? null : C10075n.m14382p0(entities);
        if (uiIndex < 0) {
            return;
        }
        if (arrayListM14382p0 != null) {
            arrayListM14382p0.add(uiIndex, item);
        }
        MediaEntity[] mediaEntityArr = arrayListM14382p0 != null ? (MediaEntity[]) arrayListM14382p0.toArray(new MediaEntity[0]) : null;
        LinkedHashMap linkedHashMapM1150h = C0584G.m1150h(mediaEntityArr, null);
        this.idsToIndex = linkedHashMapM1150h;
        Playlist data2 = getData();
        if (data2 != null && (relationships2 = data2.getRelationships()) != null && (relationship2 = relationships2.get("tracks")) != null) {
            relationship2.setIdsToIndex(linkedHashMapM1150h);
        }
        Playlist data3 = getData();
        if (data3 == null || (relationships = data3.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) {
            return;
        }
        relationship.setEntities(mediaEntityArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object addSuggestedItemToPlaylist(MediaEntity mediaEntity, Continuation<? super SVMediaError> continuation) throws Exception {
        C11120g c11120g;
        if (continuation instanceof C11120g) {
            c11120g = (C11120g) continuation;
            int i10 = c11120g.f40713c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11120g.f40713c = i10 - Integer.MIN_VALUE;
            } else {
                c11120g = new C11120g(continuation);
            }
        } else {
            c11120g = new C11120g(continuation);
        }
        Object objM19376a = c11120g.f40711a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11120g.f40713c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
            if (playlistSuggestionData != null) {
                playlistSuggestionData.addSelectedSuggestion(mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED.getTitle());
            }
            MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
            C3651d.b bVar = C3651d.b.ID_TYPE_PID;
            Long persistentId = getPersistentId();
            C3651d c3651d = new C3651d(enumC10500e, bVar, persistentId != null ? persistentId.longValue() : 0L);
            c3651d.f12459a.get().setFromCollectionLibrary(true);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a();
            UserProfile userProfileM10235c = C7754c.m10235c();
            String socialProfileId = userProfileM10235c != null ? userProfileM10235c.getSocialProfileId() : "";
            setShouldSyncPlaylistToCloud(true);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.isReady()) {
                    AbstractC25927m<SVMediaError> abstractC25927mM15115T = c10503a.m15115T(c3651d, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), socialProfileId, false);
                    c11120g.f40713c = 1;
                    objM19376a = C15515P0.m19376a(abstractC25927mM15115T, c11120g);
                    if (objM19376a == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return new SVMediaError(SVMediaError.EnumC10513a.InvalidMLInstance);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM19376a);
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    private final AbstractC9138H<AbstractC9299T<MediaEntity>> buildPlaylistPageList(C21530c playlistDataSourceFactory) {
        AbstractC9299T.d config = getPagedListConfig();
        C19981l.m26525g(playlistDataSourceFactory, "dataSourceFactory");
        C19981l.m26525g(config, "config");
        C4110k0 c4110k0 = C4110k0.f13810a;
        AbstractC4044C abstractC4044CM1831d = C1118N.m1831d(C22896c.f76369e);
        return new LivePagedList(c4110k0, null, config, new C11121h(), new C6354x0(abstractC4044CM1831d, new C9322i(abstractC4044CM1831d, playlistDataSourceFactory)), C1118N.m1831d(C22896c.f76368d), abstractC4044CM1831d);
    }

    private final void cancelSearchJobListeners() {
        AbstractC9138H<MediaApiSearchResultsResponse> abstractC9138HSearchResultsResponseObservable;
        MutableLiveData<C0093a> mediaApiResponseEventLiveData;
        MutableLiveData<C0093a> mediaApiResponseEventLiveData2;
        InterfaceC4124r0 interfaceC4124r0 = this.jobSearchResults;
        if (interfaceC4124r0 != null && !interfaceC4124r0.mo6133e0()) {
            InterfaceC4124r0 interfaceC4124r1 = this.jobSearchResults;
            if (interfaceC4124r1 != null) {
                interfaceC4124r1.mo6132a(null);
            }
            this.jobSearchResults = null;
        }
        MediaApiResponse value = this.playlistLoadLiveData.getValue();
        if (value != null && (mediaApiResponseEventLiveData2 = value.getMediaApiResponseEventLiveData()) != null && this.searchPageObserver != null) {
            this.searchBottomLoadingAnimationLiveData.removeSource(mediaApiResponseEventLiveData2);
        }
        MediaApiResponse playlistMediaApiResponse = getPlaylistMediaApiResponse();
        if (playlistMediaApiResponse == null || (mediaApiResponseEventLiveData = playlistMediaApiResponse.getMediaApiResponseEventLiveData()) == null) {
            this.searchPageObserver = null;
        } else if (this.searchPageObserver != null) {
            this.searchBottomLoadingAnimationLiveData.removeSource(mediaApiResponseEventLiveData);
            this.searchPageObserver = null;
        }
        MediaApiPlaylistSearchSession playlistSearchSession = getPlaylistSearchSession();
        if (playlistSearchSession == null || (abstractC9138HSearchResultsResponseObservable = playlistSearchSession.searchResultsResponseObservable()) == null) {
            this.searchResultObserver = null;
        } else {
            this.searchResultsMediatorLiveData.removeSource(abstractC9138HSearchResultsResponseObservable);
            this.searchResultObserver = null;
        }
    }

    private final boolean collabApproveLink(String url) {
        if (url == null) {
            return false;
        }
        Uri uri = Uri.parse(url);
        C19981l.m26524f(uri, "parse(...)");
        return C1732w.m2980y(uri.getQueryParameter(CarrierLinkQueryParameters.ADAM_ID), "pending", false);
    }

    private final void createSearchPagedList(List<? extends MediaEntity> searchEntities) {
        removePageLiveDataObservers();
        C21532e c21532e = new C21532e(searchEntities, C9161c0.m12808a(this));
        this.searchDataSourceFactory = c21532e;
        AbstractC9299T.d config = getPagedListConfig();
        C19981l.m26525g(config, "config");
        C4110k0 c4110k0 = C4110k0.f13810a;
        AbstractC4044C abstractC4044CM1831d = C1118N.m1831d(C22896c.f76369e);
        this.playlistSearchLiveData = new LivePagedList(c4110k0, null, config, new C11128o(), new C6354x0(abstractC4044CM1831d, new C9322i(abstractC4044CM1831d, c21532e)), C1118N.m1831d(C22896c.f76368d), abstractC4044CM1831d);
        registerSearchPageLiveDataObserver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0135a generalDisposableDelegate$lambda$2() {
        return new C0135a();
    }

    private final Song getEmptyMediaEntity() {
        return new Song(PlaylistPageController.MEDIA_ENTITY_EMPTY_ID);
    }

    private final C0135a getGeneralDisposable() {
        return this.generalDisposableDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<MediaEntity>> getMTrackSuggestionsResult() {
        return (MutableLiveData) this.mTrackSuggestionsResult.getValue();
    }

    private final AbstractC9299T.d getPagedListConfig() {
        AbstractC9299T.d.a aVar = new AbstractC9299T.d.a();
        aVar.f33117d = false;
        aVar.f33116c = 40;
        aVar.f33115b = 60;
        aVar.m13179b(100);
        return aVar.m13178a();
    }

    public static /* synthetic */ void getPlaylistData$default(PlaylistViewModel playlistViewModel, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        if ((i10 & 8) != 0) {
            z13 = false;
        }
        playlistViewModel.getPlaylistData(z10, z11, z12, z13);
    }

    private final MediaApiResponse getPlaylistMediaApiResponse() {
        MediaApiPlaylistSearchSession playlistSearchSession = getPlaylistSearchSession();
        MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = playlistSearchSession instanceof MediaApiPlaylistSearchSessionImpl ? (MediaApiPlaylistSearchSessionImpl) playlistSearchSession : null;
        if (mediaApiPlaylistSearchSessionImpl != null) {
            return mediaApiPlaylistSearchSessionImpl.getMediaApiResponse();
        }
        return null;
    }

    private final synchronized MediaApiPlaylistSearchSession getPlaylistSearchSession() {
        MediaApiResponse value;
        try {
            if (this.searchSession == null && getData() != null && (value = this.playlistLoadLiveData.getValue()) != null) {
                this.searchSession = MediaApiRepositoryHolder.INSTANCE.getInstance().createMediaApiPlaylistSearchSession(C9161c0.m12808a(this), value, Boolean.valueOf(getIsShowOfflineContentOnly()));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.searchSession;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryCommand(boolean z10, boolean z11, Continuation<? super MediaApiQueryCmd> continuation) {
        C11130q c11130q;
        Playlist playlist;
        Object objM25719g;
        Long persistentId;
        Set<Integer> setM14383q0;
        Set<Integer> setM14383q1;
        if (continuation instanceof C11130q) {
            c11130q = (C11130q) continuation;
            int i10 = c11130q.f40740f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11130q.f40740f = i10 - Integer.MIN_VALUE;
            } else {
                c11130q = new C11130q(continuation);
            }
        } else {
            c11130q = new C11130q(continuation);
        }
        Object obj = c11130q.f40738d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11130q.f40740f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (UtilsKt.m15593b(getUrl())) {
                Map<String, String> map = this.extraMap;
                String id2 = getId();
                C19981l.m26522d(id2);
                map.put("filter[personal-mix]", id2);
                return new MediaApiQueryCmd.Builder().withSources(C1477b.m2539m(new Integer(1))).withPath("playlists").withUrlQueryParams(this.extraMap).build();
            }
            if (getPersistentId() == null || ((persistentId = getPersistentId()) != null && persistentId.longValue() == 0)) {
                String cloudId = getCloudId();
                if (cloudId != null && cloudId.length() != 0) {
                    String cloudId2 = getCloudId();
                    C19981l.m26522d(cloudId2);
                    playlist = new LibraryPlaylist(cloudId2);
                } else if (getId() != null) {
                    String id3 = getId();
                    C19981l.m26522d(id3);
                    playlist = new Playlist(id3);
                } else {
                    this.errorLiveData.postValue(new C11155i(EnumC11154h.GENERIC_ERROR_WITH_RETRY));
                    playlist = new Playlist();
                }
            } else {
                Long persistentId2 = getPersistentId();
                C19981l.m26522d(persistentId2);
                playlist = new LibraryPlaylist(persistentId2.longValue());
            }
            playlist.setType(Type.PLAYLISTS.getType());
            c11130q.f40735a = this;
            c11130q.f40736b = playlist;
            c11130q.f40737c = z10;
            c11130q.f40740f = 1;
            objM25719g = C19403T0.m25719g(c11130q);
            if (objM25719g == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c11130q.f40737c;
            Playlist playlist2 = c11130q.f40736b;
            PlaylistViewModel playlistViewModel = c11130q.f40735a;
            C8541r.m11034b(obj);
            playlist = playlist2;
            this = playlistViewModel;
            objM25719g = obj;
        }
        if (((Boolean) objM25719g).booleanValue() && !this.views.contains(VIEW_FRIENDS_LISTENED)) {
            this.views.add(VIEW_FRIENDS_LISTENED);
        }
        boolean z12 = false;
        if (!this.isAddMusicMode) {
            String url = this.getUrl();
            if (url != null && !C1708A.m2860Q(url)) {
                List<String> pathSegments = Uri.parse(url).getPathSegments();
                C19981l.m26524f(pathSegments, "getPathSegments(...)");
                Iterator<T> it = pathSegments.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        if (!C19981l.m26521c(str, "friends-mix")) {
                            C19981l.m26522d(str);
                            if (C1732w.m2973E(str, "pl.pm", false)) {
                            }
                        }
                        if (!this.views.contains(VIEW_CONTRIBUTORS)) {
                            this.views.add(VIEW_CONTRIBUTORS);
                        }
                        this.extraMap.put("meta[playlists:tracks]", VIEW_CONTRIBUTORS);
                    }
                }
            }
            if (this.queryCollaborationData) {
                if (!this.views.contains("collaborators")) {
                    this.views.add("collaborators");
                }
                this.extraMap.put("with", "lightProfiles");
                this.extraMap.put("extend[social-profiles]", "isOnboarded, followState");
                this.extraMap.put("associate[playlists:tracks]", "collaborators");
            }
            this.extraMap.put("views", C10083v.m14454j0(this.views, ",", null, null, null, 62));
        }
        this.extraMap.put("relate[songs]", "artists,albums");
        this.extraMap.put("relate[music-videos]", "artists,albums");
        C3918f.a aVar = new C3918f.a();
        aVar.f13347f = false;
        if (this.getIsShowOfflineContentOnly()) {
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
        }
        boolean z13 = this.isEditingCollaborativePlaylist;
        boolean z14 = this.isAddMusicMode;
        if (z13 && z14) {
            z12 = true;
        }
        aVar.f13353l = z12;
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(playlist).withMediaLibraryQueryParams(new C3918f(aVar)).withUrlQueryParams(this.extraMap);
        boolean z15 = playlist instanceof LibraryPlaylist;
        if (z15) {
            setM14383q0 = (this.getIsShowOfflineContentOnly() || z10) ? C1477b.m2539m(new Integer(2)) : C10075n.m14383q0(new Integer[]{new Integer(2), new Integer(1)});
        } else {
            setM14383q0 = this.getLaunchMode() == 0 ? C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)}) : C10075n.m14383q0(new Integer[]{new Integer(2), new Integer(1)});
        }
        MediaApiQueryCmd.Builder builderWithSources = builderWithUrlQueryParams.withSources(setM14383q0);
        if (z15) {
            setM14383q1 = this.getIsShowOfflineContentOnly() ? C1477b.m2539m(new Integer(1)) : C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(4), new Integer(8), new Integer(16)});
        } else {
            setM14383q1 = C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(4), new Integer(8)});
        }
        return builderWithSources.withMergeStrategy(setM14383q1).withQueryResults(z15).build();
    }

    public static /* synthetic */ Object getQueryCommand$default(PlaylistViewModel playlistViewModel, boolean z10, boolean z11, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return playlistViewModel.getQueryCommand(z10, z11, continuation);
    }

    private final Map<String, Integer> getSearchIdsToIndexForSearch() {
        if (this.searchDataSourceFactory != null) {
            return this.idsToIndexSearch;
        }
        return null;
    }

    private final boolean hasAdditionalPages() {
        MediaApiResponse value;
        if (getData() == null || (value = this.playlistLoadLiveData.getValue()) == null) {
            return false;
        }
        return value.hasAdditionalPages();
    }

    private final boolean isCollabJoinLink(String url) {
        if (url == null) {
            return false;
        }
        Uri uri = Uri.parse(url);
        C19981l.m26524f(uri, "parse(...)");
        return C1732w.m2980y(uri.getQueryParameter(CarrierLinkQueryParameters.ADAM_ID), "join", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void liveDataObserver$lambda$11(PlaylistViewModel playlistViewModel, AbstractC9299T it) {
        C19981l.m26525g(it, "it");
        playlistViewModel.result.postValue(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void liveSearchDataObserver$lambda$12(PlaylistViewModel playlistViewModel, AbstractC9299T it) {
        C19981l.m26525g(it, "it");
        boolean z10 = playlistViewModel.isSearchingInPlaylist;
        it.toString();
        playlistViewModel.result.postValue(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mTrackSuggestionsResult_delegate$lambda$1() {
        return new MutableLiveData();
    }

    private final void mapSearchResultsIdsToIndex(List<? extends MediaEntity> searchEntities) {
        Map<String, Integer> map;
        if (this.idsToIndexSearch == null) {
            this.idsToIndexSearch = new LinkedHashMap();
        }
        Map<String, Integer> map2 = this.idsToIndexSearch;
        if (map2 != null) {
            map2.clear();
        }
        int i10 = 0;
        for (Object obj : searchEntities) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            String id2 = ((MediaEntity) obj).getId();
            if (id2 != null && (map = this.idsToIndexSearch) != null) {
                map.put(id2, Integer.valueOf(i10));
            }
            i10 = i11;
        }
    }

    private final void refreshPlaylistSearchDataSource() {
        if (getData() != null) {
            List<MediaEntity> searchResultItems = getSearchResultItems();
            Objects.toString(searchResultItems);
            List<MediaEntity> list = this.searchItemsResult;
            if (list == null || list.isEmpty()) {
                createSearchPagedList(C0354c.m568l(getEmptyMediaEntity()));
            } else if (searchResultItems != null) {
                createSearchPagedList(C10083v.m14426M0(searchResultItems));
            }
        }
    }

    private final void registerNormalPageLiveDataObserver() {
        AbstractC9138H<AbstractC9299T<MediaEntity>> abstractC9138H = this.playlistLiveData;
        if (abstractC9138H == null || this.playlistSources.contains(abstractC9138H)) {
            return;
        }
        this.playlistSources.add(abstractC9138H);
        this.result.addSource(abstractC9138H, this.liveDataObserver);
    }

    private final void registerPlaylistSearchListener() {
        AbstractC9138H<MediaApiSearchResultsResponse> abstractC9138HSearchResultsResponseObservable;
        Objects.toString(getPlaylistSearchSession());
        if (this.searchResultObserver != null) {
            return;
        }
        C10991j c10991j = new C10991j(this, 1);
        MediaApiPlaylistSearchSession playlistSearchSession = getPlaylistSearchSession();
        if (playlistSearchSession != null && (abstractC9138HSearchResultsResponseObservable = playlistSearchSession.searchResultsResponseObservable()) != null) {
            abstractC9138HSearchResultsResponseObservable.toString();
            this.searchResultsMediatorLiveData.addSource(abstractC9138HSearchResultsResponseObservable, c10991j);
        }
        this.searchResultObserver = c10991j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerPlaylistSearchListener$lambda$34(PlaylistViewModel playlistViewModel, MediaApiSearchResultsResponse mediaApiSearchResultsResponse) {
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse song;
        List<MediaEntity> data = (mediaApiSearchResultsResponse == null || (results = mediaApiSearchResultsResponse.getResults()) == null || (song = results.getSong()) == null) ? null : song.getData();
        if (data != null) {
            data.size();
        }
        List<MediaEntity> list = data;
        if (list != null && !list.isEmpty()) {
            playlistViewModel.searchItemsResult = C10083v.m14428O0(list);
            playlistViewModel.mapSearchResultsIdsToIndex(data);
            playlistViewModel.createSearchPagedList(data);
        } else {
            C10085x c10085x = C10085x.f36819a;
            playlistViewModel.searchItemsResult = C10083v.m14428O0(c10085x);
            playlistViewModel.mapSearchResultsIdsToIndex(c10085x);
            playlistViewModel.createSearchPagedList(C0354c.m568l(playlistViewModel.getEmptyMediaEntity()));
        }
    }

    private final void registerPlaylistSearchPageListener() {
        MutableLiveData<C0093a> mediaApiResponseEventLiveData;
        if (this.searchPageObserver != null) {
            return;
        }
        C11162p c11162p = new C11162p(this, 0);
        MediaApiResponse playlistMediaApiResponse = getPlaylistMediaApiResponse();
        if (playlistMediaApiResponse != null && (mediaApiResponseEventLiveData = playlistMediaApiResponse.getMediaApiResponseEventLiveData()) != null) {
            mediaApiResponseEventLiveData.toString();
            this.searchBottomLoadingAnimationLiveData.addSource(mediaApiResponseEventLiveData, c11162p);
        }
        this.searchPageObserver = c11162p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerPlaylistSearchPageListener$lambda$31(PlaylistViewModel playlistViewModel, C0093a it) {
        C19981l.m26525g(it, "it");
        boolean zHasAdditionalPages = playlistViewModel.hasAdditionalPages();
        EnumC0094b enumC0094b = it.f331a;
        Objects.toString(enumC0094b);
        int i10 = C11115b.f40698a[enumC0094b.ordinal()];
        if (i10 == 1) {
            Boolean value = playlistViewModel.searchBottomLoadingAnimationLiveData.getValue();
            Boolean bool = Boolean.TRUE;
            if (C19981l.m26521c(value, bool)) {
                return;
            }
            playlistViewModel.searchBottomLoadingAnimationLiveData.postValue(bool);
            return;
        }
        if (i10 == 2) {
            if (C19981l.m26521c(playlistViewModel.searchBottomLoadingAnimationLiveData.getValue(), Boolean.valueOf(zHasAdditionalPages))) {
                return;
            }
            playlistViewModel.searchBottomLoadingAnimationLiveData.postValue(Boolean.valueOf(zHasAdditionalPages));
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new C8537n();
            }
            Boolean value2 = playlistViewModel.searchBottomLoadingAnimationLiveData.getValue();
            Boolean bool2 = Boolean.FALSE;
            if (C19981l.m26521c(value2, bool2)) {
                return;
            }
            playlistViewModel.searchBottomLoadingAnimationLiveData.postValue(bool2);
        }
    }

    private final void registerSearchPageLiveDataObserver() {
        AbstractC9138H<AbstractC9299T<MediaEntity>> abstractC9138H = this.playlistSearchLiveData;
        if (abstractC9138H == null || this.playlistSources.contains(abstractC9138H)) {
            return;
        }
        this.playlistSources.add(abstractC9138H);
        this.result.addSource(abstractC9138H, this.liveSearchDataObserver);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    private final void removeItemFromMainPlaylistItemsWithIndex(MediaEntity item, int uiIndex) {
        boolean z10;
        MediaEntity[] mediaEntityArr;
        LinkedHashMap linkedHashMapM1150h;
        Playlist data;
        Playlist data2;
        Map<String, Relationship> relationships;
        Relationship relationship;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        Map<String, Relationship> relationships3;
        Relationship relationship3;
        MediaEntity[] entities;
        Map<String, Relationship> relationships4;
        Relationship relationship4;
        Playlist data3 = getData();
        Map<String, Set<Integer>> idsToIndex = (data3 == null || (relationships4 = data3.getRelationships()) == null || (relationship4 = relationships4.get("tracks")) == null) ? null : relationship4.getIdsToIndex();
        if (idsToIndex != null) {
            if (idsToIndex.containsKey(item.getId())) {
                Playlist data4 = getData();
                ArrayList arrayListM14382p0 = (data4 == null || (relationships3 = data4.getRelationships()) == null || (relationship3 = relationships3.get("tracks")) == null || (entities = relationship3.getEntities()) == null) ? null : C10075n.m14382p0(entities);
                int size = arrayListM14382p0 != null ? arrayListM14382p0.size() : 0;
                if (this.isSearchingInPlaylist) {
                    LibraryAttributes libraryAttributes = item.getLibraryAttributes();
                    ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                    int positionInPlaylist = itemLibraryAttributes != null ? itemLibraryAttributes.getPositionInPlaylist() : -1;
                    Set<Integer> set = idsToIndex.get(item.getId());
                    item.getTitle();
                    item.getId();
                    Objects.toString(set);
                    if (set == null || !set.contains(Integer.valueOf(positionInPlaylist))) {
                        z10 = false;
                    } else if (arrayListM14382p0 != null) {
                    }
                    if (arrayListM14382p0 != null) {
                        mediaEntityArr = (MediaEntity[]) arrayListM14382p0.toArray(new MediaEntity[0]);
                    } else {
                        mediaEntityArr = null;
                    }
                    linkedHashMapM1150h = C0584G.m1150h(mediaEntityArr, null);
                    this.idsToIndex = linkedHashMapM1150h;
                    data = getData();
                    if (data != null && (relationships2 = data.getRelationships()) != null && (relationship2 = relationships2.get("tracks")) != null) {
                        relationship2.setIdsToIndex(linkedHashMapM1150h);
                    }
                    data2 = getData();
                    if (data2 != null && (relationships = data2.getRelationships()) != null && (relationship = relationships.get("tracks")) != null) {
                        relationship.setEntities(mediaEntityArr);
                    }
                    this.playlistUpdatedLocally = !z10 && isUserCreatedPlaylist();
                }
                if (uiIndex == -1 || uiIndex >= size) {
                    return;
                }
                if (arrayListM14382p0 != null) {
                }
                z10 = true;
                if (arrayListM14382p0 != null) {
                    mediaEntityArr = (MediaEntity[]) arrayListM14382p0.toArray(new MediaEntity[0]);
                } else {
                    mediaEntityArr = null;
                }
                linkedHashMapM1150h = C0584G.m1150h(mediaEntityArr, null);
                this.idsToIndex = linkedHashMapM1150h;
                data = getData();
                if (data != null) {
                    relationship2.setIdsToIndex(linkedHashMapM1150h);
                }
                data2 = getData();
                if (data2 != null) {
                    relationship.setEntities(mediaEntityArr);
                }
                this.playlistUpdatedLocally = !z10 && isUserCreatedPlaylist();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    private final void removeItemFromSearchPlaylistItems(MediaEntity item) {
        boolean zBooleanValue;
        int iIntValue;
        List<MediaEntity> searchResultItems = getSearchResultItems();
        if (searchResultItems != null) {
            Map<String, Integer> searchIdsToIndexForSearch = getSearchIdsToIndexForSearch();
            String id2 = item.getId();
            if (id2 == null) {
                zBooleanValue = false;
            } else {
                Boolean boolValueOf = searchIdsToIndexForSearch != null ? Boolean.valueOf(searchIdsToIndexForSearch.containsKey(id2)) : null;
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                String id3 = item.getId();
                if (id3 == null) {
                    iIntValue = -1;
                } else {
                    Integer num = searchIdsToIndexForSearch != null ? searchIdsToIndexForSearch.get(id3) : null;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                }
                if (iIntValue >= 0) {
                    searchResultItems.remove(iIntValue);
                    mapSearchResultsIdsToIndex(searchResultItems);
                }
            }
        }
    }

    private final void removePageLiveDataObservers() {
        Iterator<AbstractC9138H<AbstractC9299T<MediaEntity>>> it = this.playlistSources.iterator();
        while (it.hasNext()) {
            this.result.removeSource(it.next());
            it.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveFavoritesPlaylistId(Continuation<? super Boolean> continuation) {
        C11138y c11138y;
        String id2;
        if (continuation instanceof C11138y) {
            c11138y = (C11138y) continuation;
            int i10 = c11138y.f40762d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11138y.f40762d = i10 - Integer.MIN_VALUE;
            } else {
                c11138y = new C11138y(continuation);
            }
        } else {
            c11138y = new C11138y(continuation);
        }
        Object objM19376a = c11138y.f40760b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11138y.f40762d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.mo15094r()) {
                        C3921i.a aVar = new C3921i.a();
                        aVar.m6013b(C3921i.b.FAVORITES_PLAYLIST);
                        aVar.f13347f = true;
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R = c10503a.mo15076R(aVar.mo5990a());
                        c11138y.f40759a = this;
                        c11138y.f40762d = 1;
                        objM19376a = C15515P0.m19376a(abstractC25927mMo15076R, c11138y);
                        if (objM19376a == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
                this.errorLiveData.postValue(new C11155i(EnumC11154h.TRACKACTION_ML_NOT_READY));
                return Boolean.FALSE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c11138y.f40759a;
            C8541r.m11034b(objM19376a);
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
            if (abstractC10525l.getItemCount() > 0 && (id2 = abstractC10525l.getItemAtIndex(0).getId()) != null && id2.length() != 0) {
                this.setUrl(null);
                this.setId(id2);
                return Boolean.TRUE;
            }
            this.errorLiveData.postValue(new C11155i(EnumC11154h.GENERIC_ERROR_WITH_RETRY));
            return Boolean.FALSE;
        } catch (Exception unused) {
            C4130u0.m6265i(c11138y.getContext());
            this.errorLiveData.postValue(new C11155i(EnumC11154h.GENERIC_ERROR_WITH_RETRY));
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitPlaylistResponse(MediaApiResponse playlistMediaApiResponse, MediaApiQueryCmd queryCmd) {
        removePageLiveDataObservers();
        submitResponse(playlistMediaApiResponse, queryCmd);
        registerNormalPageLiveDataObserver();
    }

    private final void submitResponse(MediaApiResponse playlistMediaApiResponse, MediaApiQueryCmd queryCmd) {
        C21530c c21530c = new C21530c(C9161c0.m12808a(this), playlistMediaApiResponse, queryCmd, this.playlistLoadLiveData);
        this.playlistLiveData = buildPlaylistPageList(c21530c);
        this.dataSourceFactory = c21530c;
    }

    private final void updateItemAtPositionInSearchResults(MediaEntity item, MediaEntity newItem) {
        Integer num;
        List<MediaEntity> searchResultItems = getSearchResultItems();
        Map<String, Integer> searchIdsToIndexForSearch = getSearchIdsToIndexForSearch();
        if (item == null || searchResultItems == null || searchIdsToIndexForSearch == null || (num = searchIdsToIndexForSearch.get(item.getId())) == null) {
            return;
        }
        if (!isUserCreatedPlaylist()) {
            searchResultItems.set(num.intValue(), newItem);
        } else if (searchResultItems.get(num.intValue()).getPositionInPlaylist() == item.getPositionInPlaylist()) {
            searchResultItems.set(num.intValue(), newItem);
        }
    }

    private final boolean updatePlaybackItemStateForSearchResults(String storeId, int playbackState) {
        Attributes attributes;
        boolean z10 = playbackState == 1 || playbackState == 0;
        Map<String, Integer> searchIdsToIndexForSearch = getSearchIdsToIndexForSearch();
        if (searchIdsToIndexForSearch != null && searchIdsToIndexForSearch.containsKey(storeId)) {
            List<MediaEntity> searchResultItems = getSearchResultItems();
            Integer num = searchIdsToIndexForSearch.get(storeId);
            if (num != null) {
                int iIntValue = num.intValue();
                MediaEntity mediaEntity = searchResultItems != null ? searchResultItems.get(iIntValue) : null;
                if (!((mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? false : Boolean.valueOf(z10).equals(attributes.getIsPlaying()))) {
                    MediaEntity mediaEntityShallowCopy = mediaEntity != null ? mediaEntity.shallowCopy() : null;
                    if (mediaEntityShallowCopy != null) {
                        Attributes attributes2 = mediaEntityShallowCopy.getAttributes();
                        if (attributes2 != null) {
                            attributes2.setPlaying(Boolean.valueOf(z10));
                        }
                        searchResultItems.set(iIntValue, mediaEntityShallowCopy);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void actOnCollabRequest(String socialProfileId, boolean approve) {
        C19981l.m26525g(socialProfileId, "socialProfileId");
        Pair[] pairArr = {new Pair(socialProfileId, Boolean.valueOf(approve))};
        Playlist data = getData();
        if ((data != null ? data.getPersistentId() : null) != null) {
            Playlist data2 = getData();
            if (data2 != null) {
                data2.getPersistentId();
            }
            C4101g.m6221c(C9161c0.m12808a(this), new C11116c(InterfaceC4046D.a.f13735a), null, new C11117d(pairArr, null), 2);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void addItemToEntities(MediaEntity item, int uiIndex) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        C19981l.m26525g(item, "item");
        item.getTitle();
        item.getId();
        MediaEntity mediaEntity = this.itemPreviewed;
        if (C19981l.m26521c(mediaEntity != null ? mediaEntity.getId() : null, item.getId())) {
            this.itemPreviewed = null;
        }
        Playlist data = getData();
        addItemToMainPlaylistItemsWithIndex(item, (data == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? -1 : entities.length);
        C4101g.m6221c(C9161c0.m12808a(this), new C11118e(InterfaceC4046D.a.f13735a), null, new C11119f(item, getSuggestedTracksResult().getValue(), uiIndex, null), 2);
    }

    public final void checkForCollabLink() {
        MediaLibrary mediaLibraryM15114d0;
        getUrl();
        Long l = this.newlyClonedPid;
        if ((l != null ? l.longValue() : 0L) > 0) {
            this.newlyClonedPid = null;
            C15564i c15564i = C15564i.f52666a;
            AbstractC9138H<EnumC11152f> abstractC9138H = this.collabUpsellLiveData;
            EnumC11152f enumC11152f = EnumC11152f.INVITATION_UPSELL;
            c15564i.getClass();
            C15564i.m19413B(abstractC9138H, enumC11152f);
            return;
        }
        if (!C15564i.m19437t()) {
            if (isCollabJoinLink(getUrl())) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (C15564i.m19442y(AppleMusicApplication.C10541a.m15193a())) {
                    postError(new C11155i(EnumC11154h.COLLAB_JOIN_ERROR_U13));
                    return;
                }
                return;
            }
            return;
        }
        if (!isCollabJoinLink(getUrl())) {
            if (collabApproveLink(getUrl())) {
                C15564i c15564i2 = C15564i.f52666a;
                AbstractC9138H<EnumC11152f> abstractC9138H2 = this.collabUpsellLiveData;
                EnumC11152f enumC11152f2 = EnumC11152f.APPROVE_COLLAB_REQUEST;
                c15564i2.getClass();
                C15564i.m19413B(abstractC9138H2, enumC11152f2);
                return;
            }
            return;
        }
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                if (C4777a.m7054h() && ((mediaLibraryM15114d0 = C10503a.m15114d0()) == null || !((C10503a) mediaLibraryM15114d0).isReady())) {
                    postError(new C11155i(EnumC11154h.TRACKACTION_ML_NOT_READY));
                    return;
                }
                C23408a c23408aM12808a = C9161c0.m12808a(this);
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(new C11122i(InterfaceC4046D.a.f13735a)), null, new C11123j(null), 2);
                return;
            }
        }
        postError(new C11155i(EnumC11154h.TRACKACTION_SHOW_UPSELL));
    }

    public final void checkForCollaborationPlaylistsInMediaLibrary() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) {
            C4101g.m6221c(C9161c0.m12808a(this), new C11124k(InterfaceC4046D.a.f13735a), null, new C11125l(null), 2);
        }
    }

    public final void clonePlWithNonCollaboratableContent() {
        C4101g.m6221c(C9161c0.m12808a(this), new C11126m(InterfaceC4046D.a.f13735a), null, new C11127n(null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public C11148b getActionButtonState(MediaEntity collection) {
        C11148b c11148b;
        if (getIsShowOfflineContentOnly()) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_playlist_add_to_library_content_description, false, false);
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_playlist_add_to_library_content_description, true, true);
        }
        Playlist data = collection instanceof Playlist ? (Playlist) collection : null;
        if (data == null && (data = getData()) == null) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_playlist_add_to_library_content_description, false, true);
        }
        LibraryAttributes libraryAttributes = data.getLibraryAttributes();
        boolean z10 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 2;
        C12357a.f44236a.getClass();
        boolean zM16319o = C12357a.m16319o(data);
        boolean z11 = libraryAttributes != null && libraryAttributes.getInMyLibrary();
        boolean z12 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 4;
        if (zM16319o) {
            c11148b = new C11148b(EnumC11147a.DOWNLOADED, R.string.ax_playlist_downloaded_playlist_content_description, true, true);
        } else if (z10) {
            c11148b = new C11148b(EnumC11147a.DOWNLOADING, R.string.ax_playlist_download_playlist_content_description, true, true);
        } else if (z11) {
            c11148b = new C11148b(EnumC11147a.DOWNLOAD, R.string.ax_playlist_download_playlist_content_description, true, true);
        } else {
            c11148b = z12 ? new C11148b(EnumC11147a.LOADING, R.string.ax_playlist_add_to_library_content_description, false, true) : new C11148b(EnumC11147a.ADD, R.string.ax_playlist_add_to_library_content_description, true, true);
        }
        c11148b.toString();
        return c11148b;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: getArtworkColorScheme, reason: from getter */
    public C20587f get_artworkColorScheme() {
        return this._artworkColorScheme;
    }

    public String getCloudId() {
        return this.cloudId;
    }

    public final AbstractC9138H<EnumC11152f> getCollabUpsellLiveData() {
        return this.collabUpsellLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public C20587f getColorScheme() {
        C20587f c20587f = this._artworkColorScheme;
        if (this.isAddMusicMode) {
            return null;
        }
        C20584c.f66765g.getClass();
        if (((Boolean) ((InterfaceC4899x0) C19422c.f62308X.getValue()).getValue()).booleanValue()) {
            return null;
        }
        return c20587f;
    }

    public final MutableLiveData<C11155i> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final boolean getExistCollaborationPlaylists() {
        return this.existCollaborationPlaylists;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getFilteredOutItemCount() {
        return this.filteredOutItemCount;
    }

    public boolean getForceCacheReload() {
        return this.forceCacheReload;
    }

    public final boolean getHasPendingInvitees() {
        return this.hasPendingInvitees;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public String getHighlightedTrackId() {
        return this.highlightedTrackId;
    }

    public String getId() {
        return this.id;
    }

    public final Map<String, Set<Integer>> getIdsToIndex() {
        return this.idsToIndex;
    }

    public final MutableLiveData<Boolean> getInvalidateOptionMenuLiveData() {
        return this.invalidateOptionMenuLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getItemAtPos(int pos) {
        Playlist data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (getData() == null || (data = getData()) == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return entities[pos];
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getItemById(String id2) {
        Set<Integer> set;
        Integer num;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        Integer num2;
        if (getData() == null || id2 == null) {
            return null;
        }
        List<MediaEntity> searchResultItems = getSearchResultItems();
        Map<String, Integer> searchIdsToIndexForSearch = getSearchIdsToIndexForSearch();
        Objects.toString(searchResultItems);
        Objects.toString(searchIdsToIndexForSearch);
        List<MediaEntity> list = searchResultItems;
        MediaEntity mediaEntity = (list == null || list.isEmpty() || searchIdsToIndexForSearch == null || searchIdsToIndexForSearch.isEmpty() || (num2 = searchIdsToIndexForSearch.get(id2)) == null || num2.intValue() < 0) ? null : searchResultItems.get(num2.intValue());
        if (mediaEntity != null) {
            mediaEntity.toString();
        }
        Playlist data = getData();
        Map<String, Set<Integer>> idsToIndex = (data == null || (relationships2 = data.getRelationships()) == null || (relationship2 = relationships2.get("tracks")) == null) ? null : relationship2.getIdsToIndex();
        if (mediaEntity != null) {
            return mediaEntity;
        }
        if (idsToIndex != null && (set = idsToIndex.get(id2)) != null && (num = (Integer) C10083v.m14447c0(set)) != null) {
            int iIntValue = num.intValue();
            Playlist data2 = getData();
            if (data2 != null && (relationships = data2.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
                return (MediaEntity) C10075n.m14363W(iIntValue, entities);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Set<Integer> getItemIndexesById(String id2) {
        Map<String, ? extends Set<Integer>> map;
        if (id2 == null || (map = this.idsToIndex) == null) {
            return null;
        }
        return map.get(id2);
    }

    public final MediaEntity getItemPreviewed() {
        return this.itemPreviewed;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getLaunchMode() {
        return this.launchMode;
    }

    public final AbstractC9138H<Playlist> getObservablePlaylist() {
        return this.observablePlaylist;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Long getPersistentId() {
        return this.persistentId;
    }

    public final AbstractC9138H<Long> getPlClonedMutableLiveData() {
        return this.plClonedMutableLiveData;
    }

    public final String getPlaybackStoreId() {
        return this.playbackStoreId;
    }

    public final void getPlaylistData(boolean isItemRemovedFromPlaylist, boolean refreshEntirePlaylist, boolean forceCatalogRequery, boolean isFromReloadData) {
        getData();
        canLoadContent();
        if (getData() == null || canLoadContent() || refreshEntirePlaylist) {
            C4101g.m6221c(C9161c0.m12808a(this), this.getPlaylistErrorHandler, null, new C11129p(isItemRemovedFromPlaylist, refreshEntirePlaylist, forceCatalogRequery, isFromReloadData, System.currentTimeMillis(), null), 2);
        }
    }

    public final MutableLiveData<MediaApiResponse> getPlaylistLoadLiveData() {
        return this.playlistLoadLiveData;
    }

    public final String getPlaylistSearchTerm() {
        return this.playlistSearchTerm;
    }

    public final InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    public final void getPlaylistWithSearchTermData(String searchTerm) {
        if (searchTerm == null || C1708A.m2860Q(searchTerm)) {
            return;
        }
        recreatedSearchSessionIfNeeded();
        this.isSearchingInPlaylist = true;
        this.playlistSearchTerm = searchTerm;
        registerPlaylistSearchPageListener();
        registerPlaylistSearchListener();
        MediaApiPlaylistSearchSession playlistSearchSession = getPlaylistSearchSession();
        if (playlistSearchSession != null) {
            playlistSearchSession.searchPlaylistItems(searchTerm);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getPreviewPlaybackItem() {
        return this.itemPreviewed;
    }

    public final MediatorLiveData<AbstractC9299T<MediaEntity>> getResult() {
        return this.result;
    }

    public final MediatorLiveData<Boolean> getSearchBottomLoadingAnimationLiveData() {
        return this.searchBottomLoadingAnimationLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getSearchItemPos(MediaEntity mediaEntity) {
        Playlist data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        Map<String, Set<Integer>> idsToIndex;
        Set<Integer> set;
        Integer num;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        String id2 = mediaEntity.getId();
        if (id2 == null || (data = getData()) == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (idsToIndex = relationship.getIdsToIndex()) == null || (set = idsToIndex.get(id2)) == null || (num = (Integer) C10083v.m14447c0(set)) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public List<MediaEntity> getSearchResultItems() {
        if (this.searchDataSourceFactory != null) {
            return this.searchItemsResult;
        }
        return null;
    }

    public final MediatorLiveData<MediaApiSearchResultsResponse> getSearchResultsMediatorLiveData() {
        return this.searchResultsMediatorLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public boolean getShouldSyncPlaylistToCloud() {
        return this.shouldSyncPlaylistToCloud;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: getSuggestedSongsImpressionData, reason: from getter */
    public PlaylistSuggestionData getSuggestionsDataImpressions() {
        return this.suggestionsDataImpressions;
    }

    public final AbstractC9138H<List<MediaEntity>> getSuggestedTracksResult() {
        return getMTrackSuggestionsResult();
    }

    public final PlaylistSuggestionData getSuggestionsDataImpressions() {
        return this.suggestionsDataImpressions;
    }

    public String getUrl() {
        return this.url;
    }

    public final MutableLiveData<List<MediaEntity>> getUserPlaylistSuggestions(boolean shouldAppend, boolean shouldRefresh) {
        String id2;
        Attributes attributes;
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("limit", "25"), new Pair("types", "songs"), new Pair("meta", "source"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        Playlist data = getData();
        if (data == null || (id2 = data.getUniversalCloudLibraryId()) == null) {
            id2 = getId();
            C19981l.m26522d(id2);
        }
        if (getMTrackSuggestionsResult().getValue() != null && !shouldRefresh && !shouldAppend) {
            return getMTrackSuggestionsResult();
        }
        if (this.suggestionsDataImpressions == null) {
            Playlist data2 = getData();
            this.suggestionsDataImpressions = new PlaylistSuggestionData((data2 == null || (attributes = data2.getAttributes()) == null) ? null : attributes.getName(), new TargetContent(id2, "playlists"));
        }
        PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
        String strValueOf = String.valueOf(playlistSuggestionData != null ? playlistSuggestionData.getRequestBodyWithImpressions() : null);
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strValueOf, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(new C11131r(InterfaceC4046D.a.f13735a)), null, new C11132s(linkedHashMapM14325t, c19573bM25972b, shouldAppend, null), 2);
        return getMTrackSuggestionsResult();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void invalidateOptionsMenu() {
        this.invalidateOptionMenuLiveData.postValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public final boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    /* JADX INFO: renamed from: isAutomaticPlay, reason: from getter */
    public boolean getIsAutomaticPlay() {
        return this.isAutomaticPlay;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: isContainerSelected, reason: from getter */
    public boolean getIsContainerSelected() {
        return this.isContainerSelected;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isCurrentCollection(String collectionId) {
        return (getData() == null || getId() == null || !C19981l.m26521c(getId(), collectionId)) ? false : true;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Boolean isDirectlyRelatedContent(String viewKey) {
        C19981l.m26525g(viewKey, "viewKey");
        if (!this.isAddMusicMode && this.viewsDirectlyRelatedContent.contains(viewKey)) {
            return Boolean.TRUE;
        }
        return null;
    }

    public final void isDownloadingCollection(MediaEntity contentItem) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        if (contentItem == null || (libraryAttributes = contentItem.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary() || (libraryAttributes2 = contentItem.getLibraryAttributes()) == null || libraryAttributes2.getIsDownloaded()) {
            return;
        }
        Long persistentId = getPersistentId();
        if (persistentId != null && persistentId.longValue() == 0) {
            return;
        }
        CollectionItemView collectionItemView = contentItem.toCollectionItemView(null, false);
        if (!C12357a.m16318n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null) || (libraryAttributes3 = contentItem.getLibraryAttributes()) == null) {
            return;
        }
        libraryAttributes3.setActionButtonState(2);
    }

    public final boolean isPersonalMixError(Set<Integer> sources) {
        if (sources == null) {
            return false;
        }
        sources.contains(1);
        return true;
    }

    /* JADX INFO: renamed from: isPlayableOnLoad, reason: from getter */
    public boolean getIsPlayableOnLoad() {
        return this.isPlayableOnLoad;
    }

    public final boolean isPreviewPlaybackInProgress() {
        Attributes attributes;
        MediaEntity mediaEntity = this.itemPreviewed;
        if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) {
            return false;
        }
        return C19981l.m26521c(attributes.getIsPreviewPlaying(), Boolean.TRUE);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isUserCreatedPlaylist() {
        if (getData() == null) {
            return false;
        }
        Playlist data = getData();
        LibraryAttributes libraryAttributes = data != null ? data.getLibraryAttributes() : null;
        if (libraryAttributes instanceof PlaylistLibraryAttributes) {
            return ((PlaylistLibraryAttributes) libraryAttributes).getCanRemoveItems();
        }
        return false;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: metricsPageRenderEvent, reason: from getter */
    public PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    public final boolean needSuggestedSongsPicker() {
        return (!isUserCreatedPlaylist() || this.isAddMusicMode || getIsShowOfflineContentOnly()) ? false : true;
    }

    public final void observeUserPlaylistUpdate() {
        MediaLibrary mediaLibraryM15114d0;
        InterfaceC0136b interfaceC0136b = this.playlistUpdateDisposable;
        if ((interfaceC0136b == null || interfaceC0136b.mo318e()) && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null) {
            C1976i c1976iM32279j = ((C10503a) mediaLibraryM15114d0).f38383s.m32278i(C25431a.m31570a()).m32276f(new C11133t()).m32279j(new C11134u(), C1434a.f4452e);
            getGeneralDisposable().mo316c(c1976iM32279j);
            this.playlistUpdateDisposable = c1976iM32279j;
        }
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        removePageLiveDataObservers();
        cancelSearchJobListeners();
        syncPlaylistToCloud();
        if (this.generalDisposableDelegate.isInitialized()) {
            getGeneralDisposable().m317d();
        }
        MediaApiResponse value = this.playlistLoadLiveData.getValue();
        if (value != null) {
            value.release();
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void onCollectionAddedToMediaLibrary() {
        Playlist data = getData();
        if (data != null) {
            data.getTitle();
        }
        Playlist data2 = getData();
        if (data2 != null) {
            data2.getId();
        }
        updateLibraryAttributesForItem(getData());
    }

    public final void onPageDataSourceInitiated() {
        String currentPlaybackId = getCurrentPlaybackId();
        this.playbackStoreId = currentPlaybackId;
        updatePlaybackItemState(currentPlaybackId, getCurrentPlaybackState());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation) throws Exception {
        C11135v c11135v;
        LibraryAttributes libraryAttributes;
        if (continuation instanceof C11135v) {
            c11135v = (C11135v) continuation;
            int i11 = c11135v.f40756f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11135v.f40756f = i11 - Integer.MIN_VALUE;
            } else {
                c11135v = new C11135v(continuation);
            }
        } else {
            c11135v = new C11135v(continuation);
        }
        Object objM19376a = c11135v.f40754d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c11135v.f40756f;
        if (i12 == 0) {
            C8541r.m11034b(objM19376a);
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
            AbstractC25927m<Long> abstractC25927mM2317n = C1369o.m2317n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null);
            c11135v.f40751a = this;
            c11135v.f40752b = mediaEntity;
            c11135v.f40753c = i10;
            c11135v.f40756f = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mM2317n, c11135v);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c11135v.f40753c;
            mediaEntity = c11135v.f40752b;
            this = c11135v.f40751a;
            C8541r.m11034b(objM19376a);
        }
        Long l = (Long) objM19376a;
        if (l != null) {
            if (mediaEntity != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
                libraryAttributes.setPersistentId(l.longValue());
            }
            this.updateItemAtPosition(mediaEntity, i10);
        }
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void postError(C11155i error) {
        C19981l.m26525g(error, "error");
        this.errorLiveData.postValue(error);
    }

    public final synchronized void recreatedSearchSessionIfNeeded() {
        try {
            Objects.toString(this.searchSession);
            if (this.searchSession != null && getData() != null) {
                MediaApiResponse value = this.playlistLoadLiveData.getValue();
                MediaApiPlaylistSearchSession mediaApiPlaylistSearchSession = this.searchSession;
                MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = mediaApiPlaylistSearchSession instanceof MediaApiPlaylistSearchSessionImpl ? (MediaApiPlaylistSearchSessionImpl) mediaApiPlaylistSearchSession : null;
                MediaApiResponse mediaApiResponse = mediaApiPlaylistSearchSessionImpl != null ? mediaApiPlaylistSearchSessionImpl.getMediaApiResponse() : null;
                if (value != null && mediaApiResponse != value) {
                    MediaApiPlaylistSearchSession mediaApiPlaylistSearchSession2 = this.searchSession;
                    MediaApiResponse value2 = this.playlistLoadLiveData.getValue();
                    Objects.toString(mediaApiPlaylistSearchSession2);
                    Objects.toString(mediaApiResponse);
                    Objects.toString(value2);
                    cancelSearchJobListeners();
                    this.searchSession = MediaApiRepositoryHolder.INSTANCE.getInstance().createMediaApiPlaylistSearchSession(C9161c0.m12808a(this), value, Boolean.valueOf(getIsShowOfflineContentOnly()));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void refreshData() {
        MutableLiveData<MediaApiResponse> mutableLiveData;
        MediaApiResponse value;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (getData() != null) {
            List<MediaEntity> searchResultItems = getSearchResultItems();
            Objects.toString(searchResultItems);
            if (searchResultItems != null || this.isSearchingInPlaylist) {
                removePageLiveDataObservers();
                registerSearchPageLiveDataObserver();
                refreshPlaylistSearchDataSource();
                return;
            }
            removePageLiveDataObservers();
            registerNormalPageLiveDataObserver();
            C21530c c21530c = this.dataSourceFactory;
            if (c21530c == null || (value = (mutableLiveData = c21530c.f69821c).getValue()) == null) {
                return;
            }
            MediaEntity[] data = value.getData();
            C21529b c21529b = new C21529b(c21530c.f69819a, (data == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14382p0(entities), value);
            AbstractC9315e0<MediaEntity> abstractC9315e0 = c21530c.f69822d;
            if (abstractC9315e0 != null) {
                abstractC9315e0.mo13204c();
            }
            c21530c.f69822d = c21529b;
            mutableLiveData.postValue(value);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void refreshState() {
        this.selectedItemSateLiveData.postValue(getSelectedItemIds());
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void reloadData(boolean forceCatalogQuery) {
        PlaylistViewModel playlistViewModel;
        if (getData() != null) {
            setForceCacheReload(true);
            if (getSearchResultItems() != null || this.isSearchingInPlaylist) {
                playlistViewModel = this;
                playlistViewModel.refreshPlaylistSearchDataSource();
            } else {
                removePageLiveDataObservers();
                registerNormalPageLiveDataObserver();
                playlistViewModel = this;
                getPlaylistData$default(playlistViewModel, false, false, forceCatalogQuery, true, 3, null);
            }
        } else {
            playlistViewModel = this;
        }
        if (playlistViewModel.isAddMusicMode) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(playlistViewModel), new C11136w(InterfaceC4046D.a.f13735a), null, playlistViewModel.new C11137x(null), 2);
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        reloadData(isUserCreatedPlaylist());
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void removeItemFromEntities(MediaEntity item, int uiIndex, boolean isPlaylistItemRemovedFromLibrary) {
        C19981l.m26525g(item, "item");
        item.getTitle();
        item.getId();
        if (isPlaylistItemRemovedFromLibrary) {
            setShouldSyncPlaylistToCloud(true);
            C19412Y.f62180a.getClass();
            C19374E0 c19374e0M25741j = C19412Y.m25741j();
            MediaLibrary.EnumC10497b enumC10497b = C19412Y.f62167C;
            int iIntValue = ((Number) c19374e0M25741j.m25679d(C19412Y.f62166B, Integer.valueOf(enumC10497b.ordinal()))).intValue();
            MediaLibrary.EnumC10497b[] enumC10497bArrValues = MediaLibrary.EnumC10497b.values();
            if (iIntValue >= 0 && iIntValue < enumC10497bArrValues.length) {
                enumC10497b = enumC10497bArrValues[iIntValue];
            }
            if (enumC10497b != MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToPlaylistOnly) {
                removeItemFromMainPlaylistItemsWithIndex(item, uiIndex);
                removeItemFromSearchPlaylistItems(item);
            }
        } else {
            removeItemFromMainPlaylistItemsWithIndex(item, uiIndex);
            removeItemFromSearchPlaylistItems(item);
        }
        refreshData();
    }

    public final void resetPlaylistSearchMode() {
        this.searchItemsResult = null;
        this.idsToIndexSearch = null;
        this.playlistSearchTerm = null;
        this.isSearchingInPlaylist = false;
        cancelSearchJobListeners();
    }

    public final void runPlaylistDownloadsAudit() {
        Long persistentId;
        Playlist data = getData();
        long jLongValue = (data == null || (persistentId = data.getPersistentId()) == null) ? 0L : persistentId.longValue();
        if (jLongValue > 0) {
            C15585s.f52788c.m19476a().m19475f(C15585s.a.PLAYLIST, jLongValue, false);
        }
    }

    public final void saveSuggestedItemsImpressions() {
        PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
        if (playlistSuggestionData == null || playlistSuggestionData.isSuggestionsDataEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("types", "songs"), new Pair("action", "save"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        PlaylistSuggestionData playlistSuggestionData2 = this.suggestionsDataImpressions;
        String strValueOf = String.valueOf(playlistSuggestionData2 != null ? playlistSuggestionData2.getRequestBodyWithImpressions() : null);
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strValueOf, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(new C11139z(InterfaceC4046D.a.f13735a)), null, new C11108A(linkedHashMapM14325t, c19573bM25972b, null), 2);
    }

    public final MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.LIBRARY;
    }

    public final void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
    }

    public void setAutomaticPlay(boolean z10) {
        this.isAutomaticPlay = z10;
    }

    public void setCloudId(String str) {
        this.cloudId = str;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setContainerSelected(boolean z10) {
        this.isContainerSelected = z10;
    }

    public void setData(Playlist playlist) {
        this.data = playlist;
        ExtensionsKt.m19318x(this.rawPlaylistLiveData, playlist);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setFilteredOutItemCount(int i10) {
        this.filteredOutItemCount = i10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setForceCacheReload(boolean z10) {
        this.forceCacheReload = z10;
    }

    public final void setHasPendingInvitees(boolean z10) {
        this.hasPendingInvitees = z10;
    }

    public void setHighlightedTrackId(String str) {
        this.highlightedTrackId = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public final void setIdsToIndex(Map<String, ? extends Set<Integer>> map) {
        this.idsToIndex = map;
    }

    public final void setItemPreviewed(MediaEntity mediaEntity) {
        this.itemPreviewed = mediaEntity;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setLaunchMode(int i10) {
        this.launchMode = i10;
    }

    public void setPersistentId(Long l) {
        this.persistentId = l;
    }

    public void setPlayableOnLoad(boolean z10) {
        this.isPlayableOnLoad = z10;
    }

    public final void setPlaybackStoreId(String str) {
        this.playbackStoreId = str;
    }

    public final void setPlaylistSearchTerm(String str) {
        this.playlistSearchTerm = str;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setShouldSyncPlaylistToCloud(boolean z10) {
        this.shouldSyncPlaylistToCloud = z10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    public final void setSuggestionsDataImpressions(PlaylistSuggestionData playlistSuggestionData) {
        this.suggestionsDataImpressions = playlistSuggestionData;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public final void syncPlaylistToCloud() {
        Long persistentId = getPersistentId();
        if ((persistentId != null && persistentId.longValue() == 0) || !getShouldSyncPlaylistToCloud()) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), new C11110C(InterfaceC4046D.a.f13735a), null, new C11111D(null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateCollectionPageExtraSection() {
        getMTrackSuggestionsResult().postValue(getMTrackSuggestionsResult().getValue());
    }

    public final void updateColorScheme(C20587f scheme) {
        C19981l.m26525g(scheme, "scheme");
        Integer.toHexString(scheme.f66767a);
        this._artworkColorScheme = scheme;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateItemAtPosition(MediaEntity item, int pos) {
        Map<String, ? extends Set<Integer>> map;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getTitle();
        }
        if (getData() == null || (map = this.idsToIndex) == null) {
            return;
        }
        if (!map.containsKey(item != null ? item.getId() : null) || pos == -1) {
            return;
        }
        Playlist data = getData();
        if (pos > ((data == null || (relationships2 = data.getRelationships()) == null || (relationship2 = relationships2.get("tracks")) == null || (entities2 = relationship2.getEntities()) == null) ? 0 : entities2.length)) {
            return;
        }
        MediaEntity mediaEntityShallowCopy = item != null ? item.shallowCopy() : null;
        if (mediaEntityShallowCopy != null) {
            Playlist data2 = getData();
            if (data2 != null && (relationships = data2.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
                entities[pos] = mediaEntityShallowCopy;
            }
            updateItemAtPositionInSearchResults(item, mediaEntityShallowCopy);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean updateItemInViewModel(MediaEntity newItem) {
        Set<Integer> itemIndexesById = getItemIndexesById(newItem != null ? newItem.getId() : null);
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return false;
        }
        Iterator<T> it = itemIndexesById.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            MediaEntity itemAtPos = getItemAtPos(iIntValue);
            if (itemAtPos != null) {
                updateItemAtPosition(itemAtPos, iIntValue);
            }
        }
        return true;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateItemInViewModelWhenRemovedFromLibrary(MediaEntity item, int uiIndex) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (!isUserCreatedPlaylist() || uiIndex == -1 || item == null) {
            updateItemAtPosition(item, uiIndex);
        } else {
            removeItemFromMainPlaylistItemsWithIndex(item, uiIndex);
            removeItemFromSearchPlaylistItems(item);
        }
        refreshData();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateItemWithDownloadStateInViewModel(MediaEntity item, int pos) {
        updateItemAtPosition(item, pos);
    }

    public final boolean updatePlaybackItemState(String storeId, int playbackState) {
        Set<Integer> set;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, ? extends Set<Integer>> map;
        Playlist data;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        if (getData() == null) {
            return false;
        }
        boolean zUpdatePlaybackItemStateForSearchResults = updatePlaybackItemStateForSearchResults(storeId, playbackState);
        MediaEntity mediaEntity = null;
        if (storeId == null || (map = this.idsToIndex) == null || !map.containsKey(storeId)) {
            set = null;
        } else {
            Map<String, ? extends Set<Integer>> map2 = this.idsToIndex;
            set = map2 != null ? map2.get(storeId) : null;
            Set<Integer> set2 = set;
            if (set2 != null && !set2.isEmpty() && (data = getData()) != null && (relationships2 = data.getRelationships()) != null && (relationship2 = relationships2.get("tracks")) != null && (entities2 = relationship2.getEntities()) != null) {
                mediaEntity = (MediaEntity) C10075n.m14363W(((Number) C10083v.m14445a0(set)).intValue(), entities2);
            }
        }
        if (mediaEntity != null && set != null) {
            boolean z10 = playbackState == 1 || playbackState == 0;
            Attributes attributes = mediaEntity.getAttributes();
            if (!(attributes != null ? Boolean.valueOf(z10).equals(attributes.getIsPlaying()) : false)) {
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null) {
                    attributes2.setPlaying(Boolean.valueOf(z10));
                }
                MediaEntity mediaEntityShallowCopy = mediaEntity.shallowCopy();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Attributes attributes3 = mediaEntityShallowCopy.getAttributes();
                    if (attributes3 != null) {
                        attributes3.setPlaying(Boolean.valueOf(z10));
                    }
                    Playlist data2 = getData();
                    if (data2 != null && (relationships = data2.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
                        entities[iIntValue] = mediaEntityShallowCopy;
                    }
                    mediaEntityShallowCopy = mediaEntity.shallowCopy();
                }
                return true;
            }
        }
        return zUpdatePlaybackItemStateForSearchResults;
    }

    public final void updatePlaylistIfNeeded() {
        Playlist data;
        LibraryAttributes libraryAttributes;
        if (getData() == null || (data = getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null || !libraryAttributes.getIsSubscribed()) {
            return;
        }
        C11112E c11112e = new C11112E(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11112e), null, new C11113F(c11112e, null), 2);
    }

    public void updatePreviewPlayProgress(float progress) {
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        MediaEntity mediaEntity = this.itemPreviewed;
        if (mediaEntity != null) {
            if (mediaEntity != null && (attributes3 = mediaEntity.getAttributes()) != null) {
                attributes3.setPreviewProgress(Float.valueOf(progress / 100));
            }
            if (progress >= 100.0f) {
                MediaEntity mediaEntity2 = this.itemPreviewed;
                if (mediaEntity2 != null && (attributes2 = mediaEntity2.getAttributes()) != null) {
                    attributes2.setPreviewPlaying(Boolean.FALSE);
                }
                MediaEntity mediaEntity3 = this.itemPreviewed;
                if (mediaEntity3 != null && (attributes = mediaEntity3.getAttributes()) != null) {
                    attributes.setPreviewProgress(Float.valueOf(0.0f));
                }
            }
            if (!this.isAddMusicMode) {
                getMTrackSuggestionsResult().postValue(getMTrackSuggestionsResult().getValue());
            } else {
                updateItemInViewModel(this.itemPreviewed);
                refreshData();
            }
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updatePreviewPlaybackItem(MediaEntity item) {
        this.itemPreviewed = item;
    }

    public final void withArguments(Bundle arguments) {
        setId(arguments != null ? arguments.getString("adamId") : null);
        setPersistentId(arguments != null ? Long.valueOf(arguments.getLong("medialibrary_pid", 0L)) : null);
        setUrl(arguments != null ? arguments.getString("url") : null);
        setCloudId(arguments != null ? arguments.getString("cloudUId") : null);
        setLaunchMode(arguments != null ? arguments.getInt("launchMode") : 0);
        setForceCacheReload(arguments != null ? arguments.getBoolean("repo_cache_reload") : false);
        setShowOfflineContentOnly(arguments != null ? arguments.getBoolean("intent_key_library_downloaded_music") : false);
        this.queryCollaborationData = arguments != null ? arguments.getBoolean("query_collaboration_data", true) : true;
        Long persistentId = getPersistentId();
        if (persistentId != null && persistentId.longValue() == 0) {
            setId(UtilsKt.m15595d(getUrl(), getId()));
        }
        this.isEditingCollaborativePlaylist = arguments != null ? arguments.getBoolean("intent_key_is_editing_collaboration_playlist", false) : false;
        getPersistentId();
        getUrl();
        getId();
        getCloudId();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Playlist getData() {
        return this.data;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isCurrentCollection(long collectionPid) {
        Long persistentId;
        if (getData() == null) {
            return false;
        }
        Long persistentId2 = getPersistentId();
        return (persistentId2 == null || persistentId2.longValue() != 0) && (persistentId = getPersistentId()) != null && persistentId.longValue() == collectionPid;
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setOfflineBannerVisible(boolean offlineBannerVisible) {
    }
}

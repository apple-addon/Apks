package com.apple.android.music.collection.mediaapi.viewmodel;

import Ei.N;
import I6.J;
import I6.V;
import Nj.C1699g;
import Nj.C1708k0;
import Nj.C1727u0;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.O;
import Nj.Y;
import Qj.InterfaceC1833h;
import T4.x0;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import androidx.paging.C2936i;
import androidx.paging.LivePagedList;
import androidx.paging.T;
import androidx.paging.e0;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.C3288i;
import com.apple.android.music.collection.mediaapi.fragment.C3291j;
import com.apple.android.music.common.BaseViewModel;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4172s;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.P0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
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
import p033b9.C3093g;
import p202ja.C5107c;
import p202ja.E0;
import p202ja.T0;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010#\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u0080\u00032\u00020\u00012\u00020\u0002:\u0002\u0081\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J5\u00103\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\u001b2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001b2\b\b\u0002\u00102\u001a\u00020\u001b¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0016¢\u0006\u0004\b5\u0010\u0018J\r\u00106\u001a\u00020\u001b¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120:2\u0006\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010\u0018J\u001d\u0010@\u001a\u00020\u001b2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0016¢\u0006\u0004\bE\u0010\u0018J\r\u0010F\u001a\u00020\u0016¢\u0006\u0004\bF\u0010\u0018J\r\u0010G\u001a\u00020\u0016¢\u0006\u0004\bG\u0010\u0018J\u001f\u0010K\u001a\u00020\u001b2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\u001b2\b\u0010O\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010P\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bP\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u0013H\u0016¢\u0006\u0004\b[\u0010\\J\u001b\u0010^\u001a\u0004\u0018\u00010\u00132\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b^\u0010_J!\u0010`\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>2\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00162\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\"\u0010f\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0096@¢\u0006\u0004\bf\u0010gJ!\u0010h\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bh\u0010*J\u0019\u0010j\u001a\u00020\u001b2\b\u0010i\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bj\u0010kJ!\u0010l\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bl\u0010*J!\u0010m\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bm\u0010*J\u000f\u0010n\u001a\u00020\u001bH\u0016¢\u0006\u0004\bn\u00107J\u0017\u0010p\u001a\u00020\u00162\b\u0010o\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u0016H\u0016¢\u0006\u0004\br\u0010\u0018J\r\u0010s\u001a\u00020\u0016¢\u0006\u0004\bs\u0010\u0018J\u000f\u0010t\u001a\u00020\u0016H\u0014¢\u0006\u0004\bt\u0010\u0018J\u0017\u0010v\u001a\u00020\u00162\u0006\u0010u\u001a\u00020\u001bH\u0016¢\u0006\u0004\bv\u0010\u001eJ\u0017\u0010x\u001a\u00020\u00162\b\u0010w\u001a\u0004\u0018\u00010H¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020\u0016¢\u0006\u0004\bz\u0010\u0018J\u000f\u0010{\u001a\u00020\u0016H\u0016¢\u0006\u0004\b{\u0010\u0018J\u0011\u0010|\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b|\u0010}J\u0019\u0010~\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b~\u0010qJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00162\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0018J\u000f\u0010\u0087\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0087\u0001\u00107J\"\u0010\u008a\u0001\u001a\u00020\u00162\u0007\u0010\u0088\u0001\u001a\u00020H2\u0007\u0010\u0089\u0001\u001a\u00020\u001b¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0018J\u0011\u0010\u008d\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0018J\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u008e\u0001\u001a\u00020HH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0018J\u000f\u0010\u0092\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0018J\u001e\u0010\u0095\u0001\u001a\u00030\u0094\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0015\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0018J\u001c\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010#\u001a\u00020\u0013H\u0082@¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u009e\u0001\u0010qJ!\u0010\u009f\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0005\b\u009f\u0001\u0010*J!\u0010 \u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0005\b \u0001\u0010*J(\u0010¥\u0001\u001a\u00020\u00162\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J(\u0010§\u0001\u001a\u00020\u00162\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b§\u0001\u0010¦\u0001J)\u0010«\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010\u00112\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010®\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b®\u0001\u0010QJ\u0013\u0010°\u0001\u001a\u00030¯\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010²\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b²\u0001\u0010³\u0001J*\u0010¶\u0001\u001a\u00030£\u00012\t\b\u0002\u0010´\u0001\u001a\u00020\u001b2\t\b\u0002\u0010µ\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¸\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b¸\u0001\u0010QJ#\u0010¹\u0001\u001a\u00020\u001b2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$H\u0002¢\u0006\u0005\b¹\u0001\u0010LJ!\u0010»\u0001\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010º\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J$\u0010½\u0001\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010i\u001a\u00020\u0013H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0011\u0010¿\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b¿\u0001\u0010\u0018J\u0011\u0010À\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÀ\u0001\u0010\u0018J\u0011\u0010Á\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÁ\u0001\u0010\u0018J\u0015\u0010Â\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÄ\u0001\u0010\u0018J\u0013\u0010Æ\u0001\u001a\u00030Å\u0001H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\"\u0010Ê\u0001\u001a\u00020\u00162\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130È\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0011\u0010Ì\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0005\bÌ\u0001\u00107J\"\u0010Í\u0001\u001a\u00020\u00162\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130È\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010Ë\u0001J\u0011\u0010Î\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÎ\u0001\u0010\u0018J\u0011\u0010Ï\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÏ\u0001\u0010\u0018R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001e\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020H0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R)\u0010Ý\u0001\u001a\u00020\u001b2\u0007\u0010Ü\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0005\bß\u0001\u00107R)\u0010à\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bà\u0001\u0010á\u0001\u001a\u0005\bâ\u0001\u0010}\"\u0005\bã\u0001\u0010qR+\u0010ä\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010\u0081\u0001\"\u0006\bç\u0001\u0010è\u0001R(\u0010]\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b]\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001\"\u0005\bì\u0001\u0010yR+\u0010í\u0001\u001a\u0004\u0018\u00010R8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010Ñ\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R*\u0010ò\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010é\u0001\u001a\u0006\bó\u0001\u0010ë\u0001\"\u0005\bô\u0001\u0010yR*\u0010\u00ad\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010é\u0001\u001a\u0006\bõ\u0001\u0010ë\u0001\"\u0005\bö\u0001\u0010yR0\u0010÷\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\b÷\u0001\u0010ø\u0001\u0012\u0005\bý\u0001\u0010\u0018\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R'\u0010þ\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bþ\u0001\u0010Þ\u0001\u001a\u0005\bÿ\u0001\u00107\"\u0005\b\u0080\u0002\u0010\u001eR&\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020H0\u0081\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R'\u0010\u0086\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0086\u0002\u0010Þ\u0001\u001a\u0005\b\u0086\u0002\u00107\"\u0005\b\u0087\u0002\u0010\u001eR*\u0010\u0088\u0002\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0088\u0002\u0010é\u0001\u001a\u0006\b\u0089\u0002\u0010ë\u0001\"\u0005\b\u008a\u0002\u0010yR'\u0010\u008b\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008b\u0002\u0010Þ\u0001\u001a\u0005\b\u008b\u0002\u00107\"\u0005\b\u008c\u0002\u0010\u001eR'\u0010\u008d\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008d\u0002\u0010Þ\u0001\u001a\u0005\b\u008d\u0002\u00107\"\u0005\b\u008e\u0002\u0010\u001eR'\u0010\u008f\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008f\u0002\u0010Þ\u0001\u001a\u0005\b\u0090\u0002\u00107\"\u0005\b\u0091\u0002\u0010\u001eR'\u0010\u0092\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0092\u0002\u0010Þ\u0001\u001a\u0005\b\u0092\u0002\u00107\"\u0005\b\u0093\u0002\u0010\u001eR'\u0010\u0094\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0094\u0002\u0010Þ\u0001\u001a\u0005\b\u0094\u0002\u00107\"\u0005\b\u0095\u0002\u0010\u001eR)\u0010\u0096\u0002\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010ø\u0001\u001a\u0006\b\u0097\u0002\u0010ú\u0001\"\u0006\b\u0098\u0002\u0010ü\u0001R\u0019\u0010\u0099\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010Þ\u0001R\"\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020b0:8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R#\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030¡\u00010:8\u0006¢\u0006\u0010\n\u0006\b\u009e\u0002\u0010\u009b\u0002\u001a\u0006\b\u009f\u0002\u0010\u009d\u0002R\"\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0:8\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010\u009b\u0002\u001a\u0006\b¡\u0002\u0010\u009d\u0002R#\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020\u001b0¢\u00028\u0006¢\u0006\u0010\n\u0006\b£\u0002\u0010¤\u0002\u001a\u0006\b¥\u0002\u0010¦\u0002R*\u0010§\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010¢\u00028\u0006¢\u0006\u0010\n\u0006\b§\u0002\u0010¤\u0002\u001a\u0006\b¨\u0002\u0010¦\u0002R\"\u0010ª\u0002\u001a\t\u0012\u0005\u0012\u00030©\u00020\u00118\u0006¢\u0006\u000f\n\u0006\bª\u0002\u0010«\u0002\u001a\u0005\b¬\u0002\u0010\u0015R\u001b\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R+\u0010¯\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010\u00110\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010\u0083\u0002R8\u0010±\u0002\u001a\u0005\u0018\u00010°\u00022\n\u0010Ü\u0001\u001a\u0005\u0018\u00010°\u00028\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0002\u0010²\u0002\u001a\u0006\b³\u0002\u0010´\u0002\"\u0006\bµ\u0002\u0010¶\u0002R?\u0010¸\u0002\u001a\u0018\u0012\u0004\u0012\u00020H\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020$0\u0081\u0002\u0018\u00010·\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010¼\u0001\"\u0006\b»\u0002\u0010¼\u0002R\u001a\u0010¾\u0002\u001a\u00030½\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R,\u0010Ã\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120:8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010\u009d\u0002R\u0019\u0010Ä\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Þ\u0001R\u001c\u0010Å\u0002\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u001a\u0010È\u0002\u001a\u00030Ç\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R(\u0010Ê\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010«\u0002R*\u0010Ë\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bË\u0002\u0010é\u0001\u001a\u0006\bÌ\u0002\u0010ë\u0001\"\u0005\bÍ\u0002\u0010yR!\u0010Î\u0002\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Û\u0001R(\u0010Ï\u0002\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010¹\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ù\u0001R#\u0010Ó\u0002\u001a\f\u0012\u0005\u0012\u00030Ò\u0002\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010Ô\u0002R'\u0010Õ\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÕ\u0002\u0010Þ\u0001\u001a\u0005\bÖ\u0002\u00107\"\u0005\b×\u0002\u0010\u001eR\u0019\u0010Ø\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010Þ\u0001R\u0019\u0010Ù\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010Þ\u0001R$\u0010Û\u0002\u001a\n\u0012\u0005\u0012\u00030Ú\u00020¢\u00028\u0006¢\u0006\u0010\n\u0006\bÛ\u0002\u0010¤\u0002\u001a\u0006\bÜ\u0002\u0010¦\u0002R%\u0010Ý\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010Ú\u0002\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010Ô\u0002R\u001d\u0010Þ\u0002\u001a\b\u0012\u0004\u0012\u00020H0\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010Û\u0001R&\u0010ß\u0002\u001a\u000f\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0002\u0010¹\u0002R\u0019\u0010M\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010à\u0002R#\u0010á\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0>0:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0002\u0010\u009b\u0002R!\u0010â\u0002\u001a\b\u0012\u0004\u0012\u00020R0\u00118\u0006¢\u0006\u000f\n\u0006\bâ\u0002\u0010«\u0002\u001a\u0005\bã\u0002\u0010\u0015R\u001f\u0010æ\u0002\u001a\n\u0012\u0005\u0012\u00030å\u00020ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010Á\u0002R(\u0010ç\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010«\u0002R \u0010è\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00020:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0002\u0010\u009b\u0002R$\u0010é\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00020\u00118\u0006¢\u0006\u000f\n\u0006\bé\u0002\u0010«\u0002\u001a\u0005\bê\u0002\u0010\u0015R\u0018\u0010ì\u0002\u001a\u00030ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u0018\u0010ï\u0002\u001a\u00030î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0002\u0010ð\u0002R%\u0010ñ\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0002\u0010Ô\u0002R%\u0010ò\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010Ô\u0002R*\u0010ó\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bó\u0002\u0010é\u0001\u001a\u0006\bô\u0002\u0010ë\u0001\"\u0005\bõ\u0002\u0010yR\u0019\u0010ø\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bö\u0002\u0010÷\u0002R\u0019\u0010ú\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0002\u0010÷\u0002R!\u0010ÿ\u0002\u001a\u00030å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\bû\u0002\u0010ü\u0002*\u0006\bý\u0002\u0010þ\u0002¨\u0006\u0082\u0003"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSuggestedTracksResult", "()Landroidx/lifecycle/H;", "", "recreatedSearchSessionIfNeeded", "()V", "refreshData", "refreshState", "", "forceCatalogQuery", "reloadData", "(Z)V", "Lm7/f;", "scheme", "updateColorScheme", "(Lm7/f;)V", LookupType.ITEM, "", "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "isItemRemovedFromPlaylist", "refreshEntirePlaylist", "forceCatalogRequery", "isFromReloadData", "getPlaylistData", "(ZZZZ)V", "checkForCollabLink", "needSuggestedSongsPicker", "()Z", "shouldAppend", "shouldRefresh", "Landroidx/lifecycle/MutableLiveData;", "getUserPlaylistSuggestions", "(ZZ)Landroidx/lifecycle/MutableLiveData;", "saveSuggestedItemsImpressions", "", "sources", "isPersonalMixError", "(Ljava/util/Set;)Z", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "updatePlaylistIfNeeded", "observeUserPlaylistUpdate", "onPageDataSourceInitiated", "", "storeId", "playbackState", "updatePlaybackItemState", "(Ljava/lang/String;I)Z", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "collectionId", "isCurrentCollection", "(Ljava/lang/String;)Z", "", "collectionPid", "(J)Z", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSearchResultItems", "()Ljava/util/List;", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemInViewModelWhenRemovedFromLibrary", "newItem", "updateItemInViewModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "isUserCreatedPlaylist", "contentItem", "isDownloadingCollection", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "invalidateOptionsMenu", "syncPlaylistToCloud", "onCleared", "offlineBannerVisible", "setOfflineBannerVisible", "searchTerm", "getPlaylistWithSearchTermData", "(Ljava/lang/String;)V", "resetPlaylistSearchMode", "reloadFromCloudServiceEvent", "getPreviewPlaybackItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "updatePreviewPlaybackItem", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "isPreviewPlaybackInProgress", "socialProfileId", "approve", "actOnCollabRequest", "(Ljava/lang/String;Z)V", "clonePlWithNonCollaboratableContent", "onCollectionAddedToMediaLibrary", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "checkForCollaborationPlaylistsInMediaLibrary", "runPlaylistDownloadsAudit", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "getPlaylistSearchSession", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "refreshPlaylistSearchDataSource", "Lcom/apple/android/medialibrary/results/SVMediaError;", "addSuggestedItemToPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeItemFromSearchPlaylistItems", "removeItemFromMainPlaylistItemsWithIndex", "addItemToMainPlaylistItemsWithIndex", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "playlistMediaApiResponse", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "submitPlaylistResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V", "submitResponse", "Lp7/c;", "playlistDataSourceFactory", "Landroidx/paging/T;", "buildPlaylistPageList", "(Lp7/c;)Landroidx/lifecycle/H;", "url", "collabApproveLink", "Landroidx/paging/T$d;", "getPagedListConfig", "()Landroidx/paging/T$d;", "resolveFavoritesPlaylistId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "itemRemovedFromPlaylist", "forceRefresh", "getQueryCommand", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCollabJoinLink", "updatePlaybackItemStateForSearchResults", "", "getSearchIdsToIndexForSearch", "()Ljava/util/Map;", "updateItemAtPositionInSearchResults", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "removePageLiveDataObservers", "cancelSearchJobListeners", "registerPlaylistSearchPageListener", "getPlaylistMediaApiResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "registerPlaylistSearchListener", "Lcom/apple/android/music/mediaapi/models/Song;", "getEmptyMediaEntity", "()Lcom/apple/android/music/mediaapi/models/Song;", "", "searchEntities", "mapSearchResultsIdsToIndex", "(Ljava/util/List;)V", "hasAdditionalPages", "createSearchPagedList", "registerSearchPageLiveDataObserver", "registerNormalPageLiveDataObserver", "newlyClonedPid", "Ljava/lang/Long;", "LAh/b;", "playlistUpdateDisposable", "LAh/b;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "LNj/r0;", "populateLibraryArtwork", "LNj/r0;", "viewsDirectlyRelatedContent", "Ljava/util/List;", "value", "existCollaborationPlaylists", "Z", "getExistCollaborationPlaylists", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "setItemPreviewed", "suggestionsDataImpressions", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestionsDataImpressions", "setSuggestionsDataImpressions", "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "persistentId", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "getUrl", "setUrl", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "forceCacheReload", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "isAutomaticPlay", "setAutomaticPlay", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "isContainerSelected", "setContainerSelected", "isAddMusicMode", "setAddMusicMode", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "queryCollaborationData", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "playlistLoadLiveData", "getPlaylistLoadLiveData", "invalidateOptionMenuLiveData", "getInvalidateOptionMenuLiveData", "Landroidx/lifecycle/MediatorLiveData;", "searchBottomLoadingAnimationLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getSearchBottomLoadingAnimationLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "result", "getResult", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "collabUpsellLiveData", "Landroidx/lifecycle/H;", "getCollabUpsellLiveData", "_artworkColorScheme", "Lm7/f;", "playlistSources", "Lcom/apple/android/music/mediaapi/models/Playlist;", "data", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getData", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "setData", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "setIdsToIndex", "(Ljava/util/Map;)V", "Lw9/a;", "mediaApi", "Lw9/a;", "mTrackSuggestionsResult$delegate", "Lai/k;", "getMTrackSuggestionsResult", "mTrackSuggestionsResult", "isSearchingInPlaylist", "dataSourceFactory", "Lp7/c;", "Lp7/e;", "searchDataSourceFactory", "Lp7/e;", "playlistSearchLiveData", "playlistSearchTerm", "getPlaylistSearchTerm", "setPlaylistSearchTerm", "searchItemsResult", "idsToIndexSearch", "jobSearchResults", "Landroidx/lifecycle/K;", "LA9/a;", "searchPageObserver", "Landroidx/lifecycle/K;", "hasPendingInvitees", "getHasPendingInvitees", "setHasPendingInvitees", "isEditingCollaborativePlaylist", "playlistUpdatedLocally", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchResultsMediatorLiveData", "getSearchResultsMediatorLiveData", "searchResultObserver", "views", "extraMap", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "selectedItemSateLiveData", "plClonedMutableLiveData", "getPlClonedMutableLiveData", "Lai/k;", "LAh/a;", "generalDisposableDelegate", "playlistLiveData", "rawPlaylistLiveData", "observablePlaylist", "getObservablePlaylist", "LZj/a;", "mutex", "LZj/a;", "LNj/D;", "getPlaylistErrorHandler", "LNj/D;", "liveDataObserver", "liveSearchDataObserver", "playbackStoreId", "getPlaybackStoreId", "setPlaybackStoreId", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "getColorScheme", "colorScheme", "getGeneralDisposable", "()LAh/a;", "getGeneralDisposable$delegate", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/lang/Object;", "generalDisposable", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistViewModel extends BaseViewModel implements com.apple.android.music.collection.mediaapi.viewmodel.g {
    public static final int $stable = 8;
    public static final int NUMBER_OF_SUGGESTED_ITEMS_PER_COLUMN = 5;
    private static final int PLAYLIST_PAGE_SIZE = 100;
    private static final String TAG = "PlaylistViewModel";
    private static final String VIEW_COLLABORATORS = "collaborators";
    private static final String VIEW_CONTRIBUTORS = "contributors";
    private static final String VIEW_FRIENDS_LISTENED = "friends-who-listened";
    private p258m7.f _artworkColorScheme;
    private String cloudId;
    private final H<f> collabUpsellLiveData;
    private Playlist data;
    private p318p7.c dataSourceFactory;
    private final MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> errorLiveData;
    private boolean existCollaborationPlaylists;
    private Map<String, String> extraMap;
    private int filteredOutItemCount;
    private boolean forceCacheReload;
    private final p020ai.k<Ah.a> generalDisposableDelegate;
    private final Nj.D getPlaylistErrorHandler;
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
    private InterfaceC1721r0 jobSearchResults;
    private int launchMode;
    private final K<T<MediaEntity>> liveDataObserver;
    private final K<T<MediaEntity>> liveSearchDataObserver;

    /* JADX INFO: renamed from: mTrackSuggestionsResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mTrackSuggestionsResult;
    private InterfaceC6589a mediaApi;
    private PageRenderEvent metricsPageRenderEvent;
    private final Zj.a mutex;
    private Long newlyClonedPid;
    private final H<Playlist> observablePlaylist;
    private Long persistentId;
    private final H<Long> plClonedMutableLiveData;
    private String playbackStoreId;
    private H<T<MediaEntity>> playlistLiveData;
    private final MutableLiveData<MediaApiResponse> playlistLoadLiveData;
    private H<T<MediaEntity>> playlistSearchLiveData;
    private String playlistSearchTerm;
    private final Set<H<T<MediaEntity>>> playlistSources;
    private Ah.b playlistUpdateDisposable;
    private boolean playlistUpdatedLocally;
    private InterfaceC1721r0 populateLibraryArtwork;
    private boolean queryCollaborationData;
    private final MutableLiveData<Playlist> rawPlaylistLiveData;
    private final MediatorLiveData<T<MediaEntity>> result;
    private final MediatorLiveData<Boolean> searchBottomLoadingAnimationLiveData;
    private p318p7.e searchDataSourceFactory;
    private List<MediaEntity> searchItemsResult;
    private K<A9.a> searchPageObserver;
    private K<MediaApiSearchResultsResponse> searchResultObserver;
    private final MediatorLiveData<MediaApiSearchResultsResponse> searchResultsMediatorLiveData;
    private MediaApiPlaylistSearchSession searchSession;
    private final Set<String> selectedItemIds;
    private final MutableLiveData<Set<String>> selectedItemSateLiveData;
    private boolean shouldSyncPlaylistToCloud;
    private PlaylistSuggestionData suggestionsDataImpressions;
    private String url;
    private final List<String> views;
    private final List<String> viewsDirectlyRelatedContent;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$saveSuggestedItemsImpressions$2", f = "PlaylistViewModel.kt", l = {1050}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39506a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f39508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ jk.B f39509d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(LinkedHashMap linkedHashMap, jk.B b10, Continuation continuation) {
            super(2, continuation);
            this.f39508c = linkedHashMap;
            this.f39509d = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new A(this.f39508c, this.f39509d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39506a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a interfaceC6589a = playlistViewModel.mediaApi;
                this.f39506a = 1;
                obj = interfaceC6589a.p(this.f39508c, this.f39509d, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (((MediaApiSuggestedEntitiesResponse) obj) != null) {
                String unused = PlaylistViewModel.TAG;
                PlaylistSuggestionData suggestionsDataImpressions = playlistViewModel.getSuggestionsDataImpressions();
                if (suggestionsDataImpressions != null) {
                    suggestionsDataImpressions.clearSuggestionsData();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
            th2.getMessage();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$syncPlaylistToCloud$1", f = "PlaylistViewModel.kt", l = {1418}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39510a;

        public D(Continuation<? super D> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new D(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            M6.d playlist;
            p522zh.m mVarE;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39510a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Long persistentId = playlistViewModel.getPersistentId();
                if (persistentId != null) {
                    long jLongValue = persistentId.longValue();
                    String unused = PlaylistViewModel.TAG;
                    playlist = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, jLongValue);
                } else {
                    playlist = null;
                }
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    String unused2 = PlaylistViewModel.TAG;
                    return Unit.f62964a;
                }
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.isReady()) {
                    int i11 = J.f7239h;
                    SVMediaLibrary.SVMediaLibraryPtr library = aVar2.f37778g;
                    kotlin.jvm.internal.l.g(library, "library");
                    kotlin.jvm.internal.l.g(playlist, "playlist");
                    E6.a operationManager = aVar2.f37775d;
                    kotlin.jvm.internal.l.g(operationManager, "operationManager");
                    E5.b idGenerator = aVar2.f37776e;
                    kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                    J j10 = new J(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), playlist, library, aVar2);
                    ExecutorService executorService = V.f7270e;
                    Oh.o oVar = Wh.a.f25060a;
                    mVarE = new Mh.g(new Mh.d(new Mh.f(j10.l(new Oh.d(executorService)), new G6.i(j10, operationManager)), new G6.h(j10, operationManager)), new G6.j(j10, operationManager));
                } else {
                    mVarE = p522zh.m.e(new A6.b("syncPlaylistToCloud error, state = " + aVar2.f37779h));
                }
                this.f39510a = 1;
                obj = P0.a(mVarE, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            SVMediaError sVMediaError = (SVMediaError) obj;
            if (sVMediaError.code() != SVMediaError.a.NoError) {
                Nj.K.c(Log.e(PlaylistViewModel.TAG, "Sync playlist to cloud to error: " + sVMediaError.code()));
            } else {
                String unused3 = PlaylistViewModel.TAG;
                playlistViewModel.setShouldSyncPlaylistToCloud(false);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1", f = "PlaylistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class F extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f39513b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1$2", f = "PlaylistViewModel.kt", l = {1100}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39514a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ O f39515b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ PlaylistViewModel f39516c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(O o10, PlaylistViewModel playlistViewModel, Continuation continuation) {
                super(2, continuation);
                this.f39515b = o10;
                this.f39516c = playlistViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f39515b, this.f39516c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39514a;
                O o10 = this.f39515b;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    if (o10.isActive()) {
                        this.f39514a = 1;
                        if (o10.O(this) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                if (o10.z()) {
                    o10.Y();
                    Unit unit = Unit.f62964a;
                }
                Nj.K.c(Log.d(PlaylistViewModel.TAG, "Pl was updated. false"));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends p108ei.a implements Nj.D {
            @Override // Nj.D
            public final void handleException(p108ei.e eVar, Throwable th2) {
                String unused = PlaylistViewModel.TAG;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1$result$1", f = "PlaylistViewModel.kt", l = {1085}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39517a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f39518b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ M6.d f39519c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(M6.d dVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f39519c = dVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f39519c, continuation);
                cVar.f39518b = obj;
                return cVar;
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                G g10;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39517a;
                try {
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        G g11 = (G) this.f39518b;
                        try {
                            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                            if (mediaLibraryD0 == null) {
                                String unused = PlaylistViewModel.TAG;
                                return Unit.f62964a;
                            }
                            p522zh.m<com.apple.android.medialibrary.results.j> mVarW0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).w0(Bd.c.l(this.f39519c), MediaLibrary.g.SubscribedPlaylistTTL);
                            this.f39518b = g11;
                            this.f39517a = 1;
                            Object objA = P0.a(mVarW0, this);
                            if (objA == aVar) {
                                return aVar;
                            }
                            obj = objA;
                            g10 = g11;
                        } catch (Exception unused2) {
                            g10 = g11;
                            C1727u0.i(g10.getCoroutineContext());
                            String unused3 = PlaylistViewModel.TAG;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g10 = (G) this.f39518b;
                        try {
                            p020ai.r.b(obj);
                        } catch (Exception unused4) {
                            C1727u0.i(g10.getCoroutineContext());
                            String unused5 = PlaylistViewModel.TAG;
                        }
                    }
                    kotlin.jvm.internal.l.d(obj);
                    return Unit.f62964a;
                } catch (CancellationException e10) {
                    String unused6 = PlaylistViewModel.TAG;
                    String unused7 = PlaylistViewModel.TAG;
                    throw e10;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(E e10, Continuation continuation) {
            super(2, continuation);
            this.f39513b = e10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new F(this.f39513b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((F) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            M6.d dVarT = C9.G.t(playlistViewModel.getData());
            if (dVarT != null) {
                p413u3.a aVarA = c0.a(playlistViewModel);
                Xj.c cVar = Y.f13596a;
                C1699g.c(c0.a(playlistViewModel), new b(Nj.D.a.f13561a), null, new a(C1699g.a(aVarA, Xj.b.f26480b.plus(this.f39513b), null, new c(dVarT, null), 2), playlistViewModel, null), 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C3342b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39520a;

        static {
            int[] iArr = new int[A9.b.values().length];
            try {
                iArr[A9.b.ON_PAGE_LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A9.b.ON_PAGE_LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A9.b.ON_PAGE_LOADING_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[A9.b.OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39520a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3343c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$actOnCollabRequest$2", f = "PlaylistViewModel.kt", l = {1732}, m = "invokeSuspend")
    public static final class C3344d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39521a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pair<String, Boolean>[] f39523c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3344d(Pair<String, Boolean>[] pairArr, Continuation<? super C3344d> continuation) {
            super(2, continuation);
            this.f39523c = pairArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C3344d(this.f39523c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C3344d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39521a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p339q9.l lVar = new p339q9.l();
                Playlist data = PlaylistViewModel.this.getData();
                Long persistentId = data != null ? data.getPersistentId() : null;
                kotlin.jvm.internal.l.d(persistentId);
                long jLongValue = persistentId.longValue();
                this.f39521a = 1;
                obj = lVar.a(jLongValue, this.f39523c, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.a aVar2 = (p359r9.a) obj;
            String unused = PlaylistViewModel.TAG;
            Objects.toString(aVar2);
            if (aVar2.f74872a != null) {
                String unused2 = PlaylistViewModel.TAG;
                Objects.toString(aVar2.f74872a);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3345e extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$addItemToEntities$2", f = "PlaylistViewModel.kt", l = {1903, BR.textColorOverride}, m = "invokeSuspend")
    public static final class C3346f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zj.a f39524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f39525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public PlaylistViewModel f39526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39528e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f39530g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ List<MediaEntity> f39531h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f39532j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3346f(MediaEntity mediaEntity, List<MediaEntity> list, int i10, Continuation<? super C3346f> continuation) {
            super(2, continuation);
            this.f39530g = mediaEntity;
            this.f39531h = list;
            this.f39532j = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new C3346f(this.f39530g, this.f39531h, this.f39532j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C3346f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        
            if (r12 == r0) goto L29;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 206
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3346f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {BR.useWidePointer}, m = "addSuggestedItemToPlaylist")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39533a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39535c;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39533a = obj;
            this.f39535c |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.addSuggestedItemToPlaylist(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends T.a<MediaEntity> {
        public h() {
        }

        @Override // androidx.paging.T.a
        public final void a(MediaEntity mediaEntity) {
            MediaEntity itemAtEnd = mediaEntity;
            kotlin.jvm.internal.l.g(itemAtEnd, "itemAtEnd");
            String unused = PlaylistViewModel.TAG;
        }

        @Override // androidx.paging.T.a
        public final void b(MediaEntity mediaEntity) {
            MediaEntity itemAtFront = mediaEntity;
            kotlin.jvm.internal.l.g(itemAtFront, "itemAtFront");
            String unused = PlaylistViewModel.TAG;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            playlistViewModel.getUrl();
            playlistViewModel.checkForCollabLink();
            playlistViewModel.invalidateOptionsMenu();
        }

        @Override // androidx.paging.T.a
        public final void c() {
            PlaylistViewModel.this.checkForCollabLink();
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollabLink$2", f = "PlaylistViewModel.kt", l = {742}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39537a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39539a;

            static {
                int[] iArr = new int[p472x6.b.values().length];
                try {
                    iArr[p472x6.b.JOINED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p472x6.b.PENDING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p472x6.b.NOT_JOINED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[p472x6.b.UKNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f39539a = iArr;
            }
        }

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:56:0x011a  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39537a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String unused = PlaylistViewModel.TAG;
                Playlist data = playlistViewModel.getData();
                if (data != null) {
                    data.getId();
                }
                playlistViewModel.getUrl();
                p339q9.l lVar = new p339q9.l();
                Playlist data2 = playlistViewModel.getData();
                String id2 = data2 != null ? data2.getId() : null;
                kotlin.jvm.internal.l.d(id2);
                String url = playlistViewModel.getUrl();
                kotlin.jvm.internal.l.d(url);
                this.f39537a = 1;
                obj = lVar.b(id2, url, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p359r9.b bVar = (p359r9.b) obj;
            String unused2 = PlaylistViewModel.TAG;
            Objects.toString(bVar);
            if (bVar.f74873a == null) {
                int i11 = a.f39539a[bVar.f74875c.ordinal()];
                if (i11 != 1 && i11 != 2) {
                    if (i11 == 3) {
                        if (kotlin.jvm.internal.l.c(bVar.f74874b, Boolean.TRUE)) {
                            C4153i c4153i = C4153i.f51285a;
                            H<f> collabUpsellLiveData = playlistViewModel.getCollabUpsellLiveData();
                            f fVar = f.JOIN_UPSELL_OPENINVITATION;
                            c4153i.getClass();
                            C4153i.B(collabUpsellLiveData, fVar);
                        } else {
                            C4153i c4153i2 = C4153i.f51285a;
                            H<f> collabUpsellLiveData2 = playlistViewModel.getCollabUpsellLiveData();
                            f fVar2 = f.JOIN_UPSELL_CLOSEINVITATION;
                            c4153i2.getClass();
                            C4153i.B(collabUpsellLiveData2, fVar2);
                        }
                    } else {
                        if (i11 != 4) {
                            throw new p020ai.n();
                        }
                        Nj.K.c(Log.e(PlaylistViewModel.TAG, "checkForCollabLink: CollabStatus unknown!"));
                    }
                }
            } else {
                String unused3 = PlaylistViewModel.TAG;
                Error error = bVar.f74873a;
                error.getCode();
                String code = error.getCode();
                if (code == null) {
                    playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC));
                } else {
                    int iHashCode = code.hashCode();
                    if (iHashCode != -1215942833) {
                        if (iHashCode != -840997486) {
                            if (iHashCode == 1353225353 && code.equals("COLLABORATION_MAX_ACTIVE_COLLABORATORS")) {
                                playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_USERS));
                            } else {
                                playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC));
                            }
                        } else if (code.equals("COLLABORATION_MAX_PENDING_REQUEST")) {
                            playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_PENDING));
                        } else {
                            playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC));
                        }
                    } else if (code.equals("CAN_JOIN_COLLABORATION_INVITE_EXPIRED")) {
                        String unused4 = PlaylistViewModel.TAG;
                        playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_EXPIRED_INVITATION));
                    } else {
                        playlistViewModel.getErrorLiveData().postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC));
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollaborationPlaylistsInMediaLibrary$2", f = "PlaylistViewModel.kt", l = {1790}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39540a;

        public l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new l(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39540a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p522zh.m<Boolean> mVarIsEmptyCollaborationPlaylists = LibraryQueryHelper.isEmptyCollaborationPlaylists();
                this.f39540a = 1;
                obj = P0.a(mVarIsEmptyCollaborationPlaylists, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            boolean z10 = !((Boolean) obj).booleanValue();
            String unused = PlaylistViewModel.TAG;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (z10 != playlistViewModel.getExistCollaborationPlaylists()) {
                playlistViewModel.existCollaborationPlaylists = z10;
                playlistViewModel.invalidateOptionsMenu();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$clonePlWithNonCollaboratableContent$2", f = "PlaylistViewModel.kt", l = {1749}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39542a;

        public n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new n(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39542a;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (playlistViewModel.getPersistentId() != null) {
                    p339q9.l lVar = new p339q9.l();
                    Long persistentId = playlistViewModel.getPersistentId();
                    kotlin.jvm.internal.l.d(persistentId);
                    long jLongValue = persistentId.longValue();
                    this.f39542a = 1;
                    obj = lVar.d(jLongValue, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            long jLongValue2 = ((Number) obj).longValue();
            if (jLongValue2 > 0) {
                String unused = PlaylistViewModel.TAG;
                playlistViewModel.newlyClonedPid = new Long(jLongValue2);
                C4153i c4153i = C4153i.f51285a;
                H<Long> plClonedMutableLiveData = playlistViewModel.getPlClonedMutableLiveData();
                Long l = new Long(jLongValue2);
                c4153i.getClass();
                C4153i.B(plClonedMutableLiveData, l);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends T.a<MediaEntity> {
        @Override // androidx.paging.T.a
        public final void a(MediaEntity mediaEntity) {
            MediaEntity itemAtEnd = mediaEntity;
            kotlin.jvm.internal.l.g(itemAtEnd, "itemAtEnd");
            String unused = PlaylistViewModel.TAG;
        }

        @Override // androidx.paging.T.a
        public final void b(MediaEntity mediaEntity) {
            MediaEntity itemAtFront = mediaEntity;
            kotlin.jvm.internal.l.g(itemAtFront, "itemAtFront");
            String unused = PlaylistViewModel.TAG;
        }

        @Override // androidx.paging.T.a
        public final void c() {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1", f = "PlaylistViewModel.kt", l = {579, 583, 617}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39544a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f39546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f39547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39548e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f39549f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f39550g;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$1", f = "PlaylistViewModel.kt", l = {605, 612}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<InterfaceC1833h<? super MediaApiResponse>, MediaApiResponse, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f39552b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ MediaApiResponse f39553c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f39554d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f39554d = z10;
            }

            @Override // p308oi.q
            public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, MediaApiResponse mediaApiResponse, Continuation<? super Boolean> continuation) {
                a aVar = new a(this.f39554d, continuation);
                aVar.f39552b = interfaceC1833h;
                aVar.f39553c = mediaApiResponse;
                return aVar.invokeSuspend(Unit.f62964a);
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
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f39551a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1d
                    if (r1 == r3) goto L15
                    if (r1 != r2) goto Ld
                    goto L15
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    java.lang.Object r5 = r5.f39552b
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                    p020ai.r.b(r6)
                    goto L3e
                L1d:
                    p020ai.r.b(r6)
                    java.lang.Object r6 = r5.f39552b
                    Qj.h r6 = (Qj.InterfaceC1833h) r6
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r5.f39553c
                    boolean r4 = r5.f39554d
                    if (r4 == 0) goto L40
                    if (r1 == 0) goto L4b
                    boolean r2 = r1.isCommandCompleted()
                    if (r2 != r3) goto L4b
                    r5.f39552b = r1
                    r5.f39551a = r3
                    java.lang.Object r5 = r6.emit(r1, r5)
                    if (r5 != r0) goto L3d
                    goto L4a
                L3d:
                    r5 = r1
                L3e:
                    r1 = r5
                    goto L4b
                L40:
                    r5.f39552b = r1
                    r5.f39551a = r2
                    java.lang.Object r5 = r6.emit(r1, r5)
                    if (r5 != r0) goto L3d
                L4a:
                    return r0
                L4b:
                    r5 = 0
                    if (r1 == 0) goto L55
                    boolean r6 = r1.isCommandCompleted()
                    if (r6 != r3) goto L55
                    r5 = r3
                L55:
                    r5 = r5 ^ r3
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlaylistViewModel f39555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MediaApiQueryCmd f39556b;

            public b(long j10, PlaylistViewModel playlistViewModel, MediaApiQueryCmd mediaApiQueryCmd) {
                this.f39555a = playlistViewModel;
                this.f39556b = mediaApiQueryCmd;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                System.currentTimeMillis();
                String unused = PlaylistViewModel.TAG;
                if (mediaApiResponse != null) {
                    mediaApiResponse.isCommandCompleted();
                }
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
                boolean zIsCommandCompleted = mediaApiResponse != null ? mediaApiResponse.isCommandCompleted() : false;
                String unused2 = PlaylistViewModel.TAG;
                if (mediaApiResponse != null) {
                    mediaApiResponse.isCommandCompleted();
                }
                Objects.toString(mediaEntity);
                boolean z10 = mediaEntity instanceof LibraryPlaylist;
                MediaApiQueryCmd mediaApiQueryCmd = this.f39556b;
                PlaylistViewModel playlistViewModel = this.f39555a;
                if (!z10 || zIsCommandCompleted) {
                    String unused3 = PlaylistViewModel.TAG;
                    playlistViewModel.getIsCatalogSubmitted().set(true);
                    playlistViewModel.submitPlaylistResponse(mediaApiResponse, mediaApiQueryCmd);
                } else {
                    InterfaceC1721r0 interfaceC1721r0 = playlistViewModel.populateLibraryArtwork;
                    if (interfaceC1721r0 != null) {
                        interfaceC1721r0.a(null);
                    }
                    playlistViewModel.populateLibraryArtwork = C1699g.c(c0.a(playlistViewModel), new com.apple.android.music.collection.mediaapi.viewmodel.s(Nj.D.a.f13561a), null, new com.apple.android.music.collection.mediaapi.viewmodel.r(playlistViewModel, mediaApiResponse, mediaApiQueryCmd, null), 2);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z10, boolean z11, boolean z12, boolean z13, long j10, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f39546c = z10;
            this.f39547d = z11;
            this.f39548e = z12;
            this.f39549f = z13;
            this.f39550g = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new p(this.f39546c, this.f39547d, this.f39548e, this.f39549f, this.f39550g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {903}, m = "getQueryCommand")
    public static final class q extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PlaylistViewModel f39557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Playlist f39558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f39559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f39560d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39562f;

        public q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39560d = obj;
            this.f39562f |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.getQueryCommand(false, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getUserPlaylistSuggestions$2", f = "PlaylistViewModel.kt", l = {1011, 1903}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiSuggestedEntitiesResponse f39563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f39564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Zj.a f39565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39566d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f39568f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ jk.B f39569g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f39570h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(LinkedHashMap linkedHashMap, jk.B b10, boolean z10, Continuation continuation) {
            super(2, continuation);
            this.f39568f = linkedHashMap;
            this.f39569g = b10;
            this.f39570h = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new s(this.f39568f, this.f39569g, this.f39570h, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0099 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #0 {all -> 0x009d, blocks: (B:33:0x0087, B:35:0x008d, B:37:0x0093, B:39:0x0099), top: B:56:0x0087 }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            ArrayList arrayListO0;
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse;
            Zj.a aVar;
            MediaApiResponse suggestedEntities;
            MediaEntity[] data2;
            ArrayList arrayListP0;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39566d;
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            ArrayList arrayListP1 = null;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a interfaceC6589a = playlistViewModel.mediaApi;
                this.f39566d = 1;
                obj = interfaceC6589a.p(this.f39568f, this.f39569g, this);
                if (obj != aVar2) {
                }
                return aVar2;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = this.f39565c;
                arrayListO0 = this.f39564b;
                mediaApiSuggestedEntitiesResponse = this.f39563a;
                p020ai.r.b(obj);
            }
            try {
                suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                if (suggestedEntities != null && (data2 = suggestedEntities.getData()) != null) {
                    arrayListP0 = p042bi.n.p0(data2);
                    if (arrayListO0 != null) {
                        arrayListO0.addAll(arrayListP0);
                    }
                }
                aVar.b(null);
                playlistViewModel.getMTrackSuggestionsResult().postValue(arrayListO0);
                return Unit.f62964a;
            } catch (Throwable th2) {
                aVar.b(null);
                throw th2;
            }
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse2 = (MediaApiSuggestedEntitiesResponse) obj;
            if ((mediaApiSuggestedEntitiesResponse2 != null ? mediaApiSuggestedEntitiesResponse2.getSuggestedEntities() : null) != null) {
                String unused = PlaylistViewModel.TAG;
                String unused2 = PlaylistViewModel.TAG;
                MediaApiResponse suggestedEntities2 = mediaApiSuggestedEntitiesResponse2.getSuggestedEntities();
                if ((suggestedEntities2 != null ? suggestedEntities2.getData() : null) != null) {
                    if (this.f39570h) {
                        List list = (List) playlistViewModel.getMTrackSuggestionsResult().getValue();
                        arrayListO0 = list != null ? p042bi.v.O0(list) : null;
                        Zj.a aVar3 = playlistViewModel.mutex;
                        this.f39563a = mediaApiSuggestedEntitiesResponse2;
                        this.f39564b = arrayListO0;
                        this.f39565c = aVar3;
                        this.f39566d = 2;
                        if (aVar3.a(this) != aVar2) {
                            mediaApiSuggestedEntitiesResponse = mediaApiSuggestedEntitiesResponse2;
                            aVar = aVar3;
                            suggestedEntities = mediaApiSuggestedEntitiesResponse.getSuggestedEntities();
                            if (suggestedEntities != null) {
                                arrayListP0 = p042bi.n.p0(data2);
                                if (arrayListO0 != null) {
                                    arrayListO0.addAll(arrayListP0);
                                }
                            }
                            aVar.b(null);
                            playlistViewModel.getMTrackSuggestionsResult().postValue(arrayListO0);
                        }
                        return aVar2;
                    }
                    MutableLiveData mTrackSuggestionsResult = playlistViewModel.getMTrackSuggestionsResult();
                    MediaApiResponse suggestedEntities3 = mediaApiSuggestedEntitiesResponse2.getSuggestedEntities();
                    if (suggestedEntities3 != null && (data = suggestedEntities3.getData()) != null) {
                        arrayListP1 = p042bi.n.p0(data);
                    }
                    mTrackSuggestionsResult.postValue(arrayListP1);
                    PlaylistSuggestionData suggestionsDataImpressions = playlistViewModel.getSuggestionsDataImpressions();
                    if (suggestionsDataImpressions != null) {
                        suggestionsDataImpressions.clearSuggestionsData();
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t<T> implements Dh.h {
        public t() {
        }

        @Override // Dh.h
        public final boolean test(Object obj) {
            PlaylistViewModel playlistViewModel;
            Playlist data;
            LibraryAttributes libraryAttributes;
            p434v6.c libraryEntityChangedEvent = (p434v6.c) obj;
            kotlin.jvm.internal.l.g(libraryEntityChangedEvent, "libraryEntityChangedEvent");
            if (libraryEntityChangedEvent.f77403b != 4 || (data = (playlistViewModel = PlaylistViewModel.this).getData()) == null || (libraryAttributes = data.getLibraryAttributes()) == null) {
                return false;
            }
            return libraryEntityChangedEvent.f77402a == libraryAttributes.getPersistentId() && playlistViewModel.getData() != null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u<T> implements Dh.e {
        public u() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        @Override // Dh.e
        public final void accept(Object obj) {
            boolean z10;
            p434v6.c changeEvent = (p434v6.c) obj;
            kotlin.jvm.internal.l.g(changeEvent, "changeEvent");
            String unused = PlaylistViewModel.TAG;
            changeEvent.toString();
            PlaylistViewModel playlistViewModel = PlaylistViewModel.this;
            Playlist data = playlistViewModel.getData();
            if (data != null) {
                if (data.isCollaborated()) {
                    z10 = changeEvent.f77404c == p434v6.d.UPDATED_PLAYLIST;
                }
            }
            playlistViewModel.reloadData(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {1292}, m = "onTrackAddedToLibrary")
    public static final class v extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PlaylistViewModel f39573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MediaEntity f39574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f39576d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39578f;

        public v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39576d = obj;
            this.f39578f |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.onTrackAddedToLibrary(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$reloadData$2", f = "PlaylistViewModel.kt", l = {BR.repeatActionAllowed}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39579a;

        public x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistViewModel.this.new x(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((x) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39579a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f39579a = 1;
                obj = T0.e().e(T0.f60562e, Boolean.FALSE, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                PlaylistViewModel.this.checkForCollaborationPlaylistsInMediaLibrary();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {841}, m = "resolveFavoritesPlaylistId")
    public static final class y extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PlaylistViewModel f39581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39582b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39584d;

        public y(Continuation<? super y> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39582b = obj;
            this.f39584d |= Integer.MIN_VALUE;
            return PlaylistViewModel.this.resolveFavoritesPlaylistId(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = PlaylistViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.viewsDirectlyRelatedContent = p042bi.o.t(VIEW_FRIENDS_LISTENED, "collaborators", VIEW_CONTRIBUTORS);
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
        this.mTrackSuggestionsResult = p020ai.l.b(new Vb.O(1));
        this.searchResultsMediatorLiveData = new MediatorLiveData<>();
        this.views = p042bi.o.v(Relationship.FEATURED_ARTISTS_RELATIONSHIP_KEY);
        this.extraMap = p042bi.H.t(new Pair("offset", "0"), new Pair("limit[tracks]", "100"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, p042bi.v.j0(p042bi.o.t("extendedAssetUrls", "offers", "editorialArtwork", "editorialVideo", SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE), ",", null, null, null, 62)), new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("include", "tracks,curator"), new Pair("omit[resource]", "autos"));
        this.metricsPageRenderEvent = pageRenderEvent;
        this.selectedItemSateLiveData = new MutableLiveData<>(getSelectedItemIds());
        this.plClonedMutableLiveData = new SingleLiveEventObservable();
        this.generalDisposableDelegate = p020ai.l.b(new C3093g(1));
        MutableLiveData<Playlist> mutableLiveData = new MutableLiveData<>();
        this.rawPlaylistLiveData = mutableLiveData;
        this.observablePlaylist = mutableLiveData;
        this.mutex = Zj.d.a();
        this.getPlaylistErrorHandler = new B(Nj.D.a.f13561a);
        this.liveDataObserver = new com.apple.android.music.collection.mediaapi.viewmodel.q(this, 0);
        this.liveSearchDataObserver = new C3288i(this, 1);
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
        ArrayList arrayListP0 = (data == null || (relationships3 = data.getRelationships()) == null || (relationship3 = relationships3.get("tracks")) == null || (entities = relationship3.getEntities()) == null) ? null : p042bi.n.p0(entities);
        if (uiIndex < 0) {
            return;
        }
        if (arrayListP0 != null) {
            arrayListP0.add(uiIndex, item);
        }
        MediaEntity[] mediaEntityArr = arrayListP0 != null ? (MediaEntity[]) arrayListP0.toArray(new MediaEntity[0]) : null;
        LinkedHashMap linkedHashMapH = C9.G.h(mediaEntityArr, null);
        this.idsToIndex = linkedHashMapH;
        Playlist data2 = getData();
        if (data2 != null && (relationships2 = data2.getRelationships()) != null && (relationship2 = relationships2.get("tracks")) != null) {
            relationship2.setIdsToIndex(linkedHashMapH);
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
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f39535c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f39535c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objA = gVar.f39533a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f39535c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
            if (playlistSuggestionData != null) {
                playlistSuggestionData.addSelectedSuggestion(mediaEntity, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED.getTitle());
            }
            MediaLibrary.e eVar = MediaLibrary.e.EntityTypeContainer;
            M6.d.b bVar = M6.d.b.ID_TYPE_PID;
            Long persistentId = getPersistentId();
            M6.d dVar = new M6.d(eVar, bVar, persistentId != null ? persistentId.longValue() : 0L);
            dVar.f12307a.get().setFromCollectionLibrary(true);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a();
            UserProfile userProfileC = Xa.c.c();
            String socialProfileId = userProfileC != null ? userProfileC.getSocialProfileId() : "";
            setShouldSyncPlaylistToCloud(true);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.isReady()) {
                    p522zh.m<SVMediaError> mVarT = aVar2.T(dVar, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), socialProfileId, false);
                    gVar.f39535c = 1;
                    objA = P0.a(mVarT, gVar);
                    if (objA == aVar) {
                        return aVar;
                    }
                }
            }
            return new SVMediaError(SVMediaError.a.InvalidMLInstance);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(objA);
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        return objA;
    }

    private final H<T<MediaEntity>> buildPlaylistPageList(p318p7.c playlistDataSourceFactory) {
        T.d config = getPagedListConfig();
        kotlin.jvm.internal.l.g(playlistDataSourceFactory, "dataSourceFactory");
        kotlin.jvm.internal.l.g(config, "config");
        C1708k0 c1708k0 = C1708k0.f13636a;
        Nj.C cD = N.d(p349r.c.f74651e);
        return new LivePagedList(c1708k0, null, config, new h(), new x0(cD, new C2936i(cD, playlistDataSourceFactory)), N.d(p349r.c.f74650d), cD);
    }

    private final void cancelSearchJobListeners() {
        H<MediaApiSearchResultsResponse> hSearchResultsResponseObservable;
        MutableLiveData<A9.a> mediaApiResponseEventLiveData;
        MutableLiveData<A9.a> mediaApiResponseEventLiveData2;
        InterfaceC1721r0 interfaceC1721r0 = this.jobSearchResults;
        if (interfaceC1721r0 != null && !interfaceC1721r0.e0()) {
            InterfaceC1721r0 interfaceC1721r1 = this.jobSearchResults;
            if (interfaceC1721r1 != null) {
                interfaceC1721r1.a(null);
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
        if (playlistSearchSession == null || (hSearchResultsResponseObservable = playlistSearchSession.searchResultsResponseObservable()) == null) {
            this.searchResultObserver = null;
        } else {
            this.searchResultsMediatorLiveData.removeSource(hSearchResultsResponseObservable);
            this.searchResultObserver = null;
        }
    }

    private final boolean collabApproveLink(String url) {
        if (url == null) {
            return false;
        }
        Uri uri = Uri.parse(url);
        kotlin.jvm.internal.l.f(uri, "parse(...)");
        return Gj.w.y(uri.getQueryParameter(CarrierLinkQueryParameters.ADAM_ID), "pending", false);
    }

    private final void createSearchPagedList(List<? extends MediaEntity> searchEntities) {
        removePageLiveDataObservers();
        p318p7.e eVar = new p318p7.e(searchEntities, c0.a(this));
        this.searchDataSourceFactory = eVar;
        T.d config = getPagedListConfig();
        kotlin.jvm.internal.l.g(config, "config");
        C1708k0 c1708k0 = C1708k0.f13636a;
        Nj.C cD = N.d(p349r.c.f74651e);
        this.playlistSearchLiveData = new LivePagedList(c1708k0, null, config, new o(), new x0(cD, new C2936i(cD, eVar)), N.d(p349r.c.f74650d), cD);
        registerSearchPageLiveDataObserver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.a generalDisposableDelegate$lambda$2() {
        return new Ah.a();
    }

    private final Song getEmptyMediaEntity() {
        return new Song(PlaylistPageController.MEDIA_ENTITY_EMPTY_ID);
    }

    private final Ah.a getGeneralDisposable() {
        return this.generalDisposableDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<List<MediaEntity>> getMTrackSuggestionsResult() {
        return (MutableLiveData) this.mTrackSuggestionsResult.getValue();
    }

    private final T.d getPagedListConfig() {
        T.d.a aVar = new T.d.a();
        aVar.f32621d = false;
        aVar.f32620c = 40;
        aVar.f32619b = 60;
        aVar.b(100);
        return aVar.a();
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
                this.searchSession = MediaApiRepositoryHolder.INSTANCE.getInstance().createMediaApiPlaylistSearchSession(c0.a(this), value, Boolean.valueOf(getIsShowOfflineContentOnly()));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.searchSession;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryCommand(boolean z10, boolean z11, Continuation<? super MediaApiQueryCmd> continuation) {
        q qVar;
        Playlist playlist;
        Object objG;
        Long persistentId;
        Set<Integer> setQ0;
        Set<Integer> setQ1;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i10 = qVar.f39562f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f39562f = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        } else {
            qVar = new q(continuation);
        }
        Object obj = qVar.f39560d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = qVar.f39562f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (UtilsKt.b(getUrl())) {
                Map<String, String> map = this.extraMap;
                String id2 = getId();
                kotlin.jvm.internal.l.d(id2);
                map.put("filter[personal-mix]", id2);
                return new MediaApiQueryCmd.Builder().withSources(G.b.m(new Integer(1))).withPath("playlists").withUrlQueryParams(this.extraMap).build();
            }
            if (getPersistentId() == null || ((persistentId = getPersistentId()) != null && persistentId.longValue() == 0)) {
                String cloudId = getCloudId();
                if (cloudId != null && cloudId.length() != 0) {
                    String cloudId2 = getCloudId();
                    kotlin.jvm.internal.l.d(cloudId2);
                    playlist = new LibraryPlaylist(cloudId2);
                } else if (getId() != null) {
                    String id3 = getId();
                    kotlin.jvm.internal.l.d(id3);
                    playlist = new Playlist(id3);
                } else {
                    this.errorLiveData.postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY));
                    playlist = new Playlist();
                }
            } else {
                Long persistentId2 = getPersistentId();
                kotlin.jvm.internal.l.d(persistentId2);
                playlist = new LibraryPlaylist(persistentId2.longValue());
            }
            playlist.setType(Type.PLAYLISTS.getType());
            qVar.f39557a = this;
            qVar.f39558b = playlist;
            qVar.f39559c = z10;
            qVar.f39562f = 1;
            objG = T0.g(qVar);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = qVar.f39559c;
            Playlist playlist2 = qVar.f39558b;
            PlaylistViewModel playlistViewModel = qVar.f39557a;
            p020ai.r.b(obj);
            playlist = playlist2;
            this = playlistViewModel;
            objG = obj;
        }
        if (((Boolean) objG).booleanValue() && !this.views.contains(VIEW_FRIENDS_LISTENED)) {
            this.views.add(VIEW_FRIENDS_LISTENED);
        }
        boolean z12 = false;
        if (!this.isAddMusicMode) {
            String url = this.getUrl();
            if (url != null && !Gj.A.Q(url)) {
                List<String> pathSegments = Uri.parse(url).getPathSegments();
                kotlin.jvm.internal.l.f(pathSegments, "getPathSegments(...)");
                Iterator<T> it = pathSegments.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        if (!kotlin.jvm.internal.l.c(str, "friends-mix")) {
                            kotlin.jvm.internal.l.d(str);
                            if (Gj.w.E(str, "pl.pm", false)) {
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
            this.extraMap.put("views", p042bi.v.j0(this.views, ",", null, null, null, 62));
        }
        this.extraMap.put("relate[songs]", "artists,albums");
        this.extraMap.put("relate[music-videos]", "artists,albums");
        N6.f.a aVar2 = new N6.f.a();
        aVar2.f13181f = false;
        if (this.getIsShowOfflineContentOnly()) {
            aVar2.f13178c = N6.g.a.Downloaded;
        }
        boolean z13 = this.isEditingCollaborativePlaylist;
        boolean z14 = this.isAddMusicMode;
        if (z13 && z14) {
            z12 = true;
        }
        aVar2.l = z12;
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(playlist).withMediaLibraryQueryParams(new N6.f(aVar2)).withUrlQueryParams(this.extraMap);
        boolean z15 = playlist instanceof LibraryPlaylist;
        if (z15) {
            setQ0 = (this.getIsShowOfflineContentOnly() || z10) ? G.b.m(new Integer(2)) : p042bi.n.q0(new Integer[]{new Integer(2), new Integer(1)});
        } else {
            setQ0 = this.getLaunchMode() == 0 ? p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2)}) : p042bi.n.q0(new Integer[]{new Integer(2), new Integer(1)});
        }
        MediaApiQueryCmd.Builder builderWithSources = builderWithUrlQueryParams.withSources(setQ0);
        if (z15) {
            setQ1 = this.getIsShowOfflineContentOnly() ? G.b.m(new Integer(1)) : p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2), new Integer(4), new Integer(8), new Integer(16)});
        } else {
            setQ1 = p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2), new Integer(4), new Integer(8)});
        }
        return builderWithSources.withMergeStrategy(setQ1).withQueryResults(z15).build();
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
        kotlin.jvm.internal.l.f(uri, "parse(...)");
        return Gj.w.y(uri.getQueryParameter(CarrierLinkQueryParameters.ADAM_ID), "join", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void liveDataObserver$lambda$11(PlaylistViewModel playlistViewModel, T it) {
        kotlin.jvm.internal.l.g(it, "it");
        playlistViewModel.result.postValue(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void liveSearchDataObserver$lambda$12(PlaylistViewModel playlistViewModel, T it) {
        kotlin.jvm.internal.l.g(it, "it");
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
                p042bi.o.z();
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
                createSearchPagedList(Bd.c.l(getEmptyMediaEntity()));
            } else if (searchResultItems != null) {
                createSearchPagedList(p042bi.v.M0(searchResultItems));
            }
        }
    }

    private final void registerNormalPageLiveDataObserver() {
        H<T<MediaEntity>> h3 = this.playlistLiveData;
        if (h3 == null || this.playlistSources.contains(h3)) {
            return;
        }
        this.playlistSources.add(h3);
        this.result.addSource(h3, this.liveDataObserver);
    }

    private final void registerPlaylistSearchListener() {
        H<MediaApiSearchResultsResponse> hSearchResultsResponseObservable;
        Objects.toString(getPlaylistSearchSession());
        if (this.searchResultObserver != null) {
            return;
        }
        C3291j c3291j = new C3291j(this, 1);
        MediaApiPlaylistSearchSession playlistSearchSession = getPlaylistSearchSession();
        if (playlistSearchSession != null && (hSearchResultsResponseObservable = playlistSearchSession.searchResultsResponseObservable()) != null) {
            hSearchResultsResponseObservable.toString();
            this.searchResultsMediatorLiveData.addSource(hSearchResultsResponseObservable, c3291j);
        }
        this.searchResultObserver = c3291j;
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
            playlistViewModel.searchItemsResult = p042bi.v.O0(list);
            playlistViewModel.mapSearchResultsIdsToIndex(data);
            playlistViewModel.createSearchPagedList(data);
        } else {
            p042bi.x xVar = p042bi.x.f36258a;
            playlistViewModel.searchItemsResult = p042bi.v.O0(xVar);
            playlistViewModel.mapSearchResultsIdsToIndex(xVar);
            playlistViewModel.createSearchPagedList(Bd.c.l(playlistViewModel.getEmptyMediaEntity()));
        }
    }

    private final void registerPlaylistSearchPageListener() {
        MutableLiveData<A9.a> mediaApiResponseEventLiveData;
        if (this.searchPageObserver != null) {
            return;
        }
        com.apple.android.music.collection.mediaapi.viewmodel.p pVar = new com.apple.android.music.collection.mediaapi.viewmodel.p(this, 0);
        MediaApiResponse playlistMediaApiResponse = getPlaylistMediaApiResponse();
        if (playlistMediaApiResponse != null && (mediaApiResponseEventLiveData = playlistMediaApiResponse.getMediaApiResponseEventLiveData()) != null) {
            mediaApiResponseEventLiveData.toString();
            this.searchBottomLoadingAnimationLiveData.addSource(mediaApiResponseEventLiveData, pVar);
        }
        this.searchPageObserver = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerPlaylistSearchPageListener$lambda$31(PlaylistViewModel playlistViewModel, A9.a it) {
        kotlin.jvm.internal.l.g(it, "it");
        boolean zHasAdditionalPages = playlistViewModel.hasAdditionalPages();
        A9.b bVar = it.f367a;
        Objects.toString(bVar);
        int i10 = C3342b.f39520a[bVar.ordinal()];
        if (i10 == 1) {
            Boolean value = playlistViewModel.searchBottomLoadingAnimationLiveData.getValue();
            Boolean bool = Boolean.TRUE;
            if (kotlin.jvm.internal.l.c(value, bool)) {
                return;
            }
            playlistViewModel.searchBottomLoadingAnimationLiveData.postValue(bool);
            return;
        }
        if (i10 == 2) {
            if (kotlin.jvm.internal.l.c(playlistViewModel.searchBottomLoadingAnimationLiveData.getValue(), Boolean.valueOf(zHasAdditionalPages))) {
                return;
            }
            playlistViewModel.searchBottomLoadingAnimationLiveData.postValue(Boolean.valueOf(zHasAdditionalPages));
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new p020ai.n();
            }
            Boolean value2 = playlistViewModel.searchBottomLoadingAnimationLiveData.getValue();
            Boolean bool2 = Boolean.FALSE;
            if (kotlin.jvm.internal.l.c(value2, bool2)) {
                return;
            }
            playlistViewModel.searchBottomLoadingAnimationLiveData.postValue(bool2);
        }
    }

    private final void registerSearchPageLiveDataObserver() {
        H<T<MediaEntity>> h3 = this.playlistSearchLiveData;
        if (h3 == null || this.playlistSources.contains(h3)) {
            return;
        }
        this.playlistSources.add(h3);
        this.result.addSource(h3, this.liveSearchDataObserver);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    private final void removeItemFromMainPlaylistItemsWithIndex(MediaEntity item, int uiIndex) {
        boolean z10;
        MediaEntity[] mediaEntityArr;
        LinkedHashMap linkedHashMapH;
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
                ArrayList arrayListP0 = (data4 == null || (relationships3 = data4.getRelationships()) == null || (relationship3 = relationships3.get("tracks")) == null || (entities = relationship3.getEntities()) == null) ? null : p042bi.n.p0(entities);
                int size = arrayListP0 != null ? arrayListP0.size() : 0;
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
                    } else if (arrayListP0 != null) {
                    }
                    if (arrayListP0 != null) {
                        mediaEntityArr = (MediaEntity[]) arrayListP0.toArray(new MediaEntity[0]);
                    } else {
                        mediaEntityArr = null;
                    }
                    linkedHashMapH = C9.G.h(mediaEntityArr, null);
                    this.idsToIndex = linkedHashMapH;
                    data = getData();
                    if (data != null && (relationships2 = data.getRelationships()) != null && (relationship2 = relationships2.get("tracks")) != null) {
                        relationship2.setIdsToIndex(linkedHashMapH);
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
                if (arrayListP0 != null) {
                }
                z10 = true;
                if (arrayListP0 != null) {
                    mediaEntityArr = (MediaEntity[]) arrayListP0.toArray(new MediaEntity[0]);
                } else {
                    mediaEntityArr = null;
                }
                linkedHashMapH = C9.G.h(mediaEntityArr, null);
                this.idsToIndex = linkedHashMapH;
                data = getData();
                if (data != null) {
                    relationship2.setIdsToIndex(linkedHashMapH);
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
        Iterator<H<T<MediaEntity>>> it = this.playlistSources.iterator();
        while (it.hasNext()) {
            this.result.removeSource(it.next());
            it.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveFavoritesPlaylistId(Continuation<? super Boolean> continuation) {
        y yVar;
        String id2;
        if (continuation instanceof y) {
            yVar = (y) continuation;
            int i10 = yVar.f39584d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                yVar.f39584d = i10 - Integer.MIN_VALUE;
            } else {
                yVar = new y(continuation);
            }
        } else {
            yVar = new y(continuation);
        }
        Object objA = yVar.f39582b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = yVar.f39584d;
        try {
            if (i11 == 0) {
                p020ai.r.b(objA);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.r()) {
                        N6.i.a aVar3 = new N6.i.a();
                        aVar3.b(N6.i.b.FAVORITES_PLAYLIST);
                        aVar3.f13181f = true;
                        p522zh.m<com.apple.android.medialibrary.results.l> mVarR = aVar2.R(aVar3.a());
                        yVar.f39581a = this;
                        yVar.f39584d = 1;
                        objA = P0.a(mVarR, yVar);
                        if (objA == aVar) {
                            return aVar;
                        }
                    }
                }
                this.errorLiveData.postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY));
                return Boolean.FALSE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = yVar.f39581a;
            p020ai.r.b(objA);
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objA;
            if (lVar.getItemCount() > 0 && (id2 = lVar.getItemAtIndex(0).getId()) != null && id2.length() != 0) {
                this.setUrl(null);
                this.setId(id2);
                return Boolean.TRUE;
            }
            this.errorLiveData.postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY));
            return Boolean.FALSE;
        } catch (Exception unused) {
            C1727u0.i(yVar.getContext());
            this.errorLiveData.postValue(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY));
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
        p318p7.c cVar = new p318p7.c(c0.a(this), playlistMediaApiResponse, queryCmd, this.playlistLoadLiveData);
        this.playlistLiveData = buildPlaylistPageList(cVar);
        this.dataSourceFactory = cVar;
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
        kotlin.jvm.internal.l.g(socialProfileId, "socialProfileId");
        Pair[] pairArr = {new Pair(socialProfileId, Boolean.valueOf(approve))};
        Playlist data = getData();
        if ((data != null ? data.getPersistentId() : null) != null) {
            Playlist data2 = getData();
            if (data2 != null) {
                data2.getPersistentId();
            }
            C1699g.c(c0.a(this), new C3343c(Nj.D.a.f13561a), null, new C3344d(pairArr, null), 2);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void addItemToEntities(MediaEntity item, int uiIndex) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        kotlin.jvm.internal.l.g(item, "item");
        item.getTitle();
        item.getId();
        MediaEntity mediaEntity = this.itemPreviewed;
        if (kotlin.jvm.internal.l.c(mediaEntity != null ? mediaEntity.getId() : null, item.getId())) {
            this.itemPreviewed = null;
        }
        Playlist data = getData();
        addItemToMainPlaylistItemsWithIndex(item, (data == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? -1 : entities.length);
        C1699g.c(c0.a(this), new C3345e(Nj.D.a.f13561a), null, new C3346f(item, getSuggestedTracksResult().getValue(), uiIndex, null), 2);
    }

    public final void checkForCollabLink() {
        MediaLibrary mediaLibraryD0;
        getUrl();
        Long l10 = this.newlyClonedPid;
        if ((l10 != null ? l10.longValue() : 0L) > 0) {
            this.newlyClonedPid = null;
            C4153i c4153i = C4153i.f51285a;
            H<f> h3 = this.collabUpsellLiveData;
            f fVar = f.INVITATION_UPSELL;
            c4153i.getClass();
            C4153i.B(h3, fVar);
            return;
        }
        if (!C4153i.t()) {
            if (isCollabJoinLink(getUrl())) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (C4153i.y(AppleMusicApplication.a.a())) {
                    postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_U13));
                    return;
                }
                return;
            }
            return;
        }
        if (!isCollabJoinLink(getUrl())) {
            if (collabApproveLink(getUrl())) {
                C4153i c4153i2 = C4153i.f51285a;
                H<f> h10 = this.collabUpsellLiveData;
                f fVar2 = f.APPROVE_COLLAB_REQUEST;
                c4153i2.getClass();
                C4153i.B(h10, fVar2);
                return;
            }
            return;
        }
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                if (Qb.a.h() && ((mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady())) {
                    postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY));
                    return;
                }
                p413u3.a aVarA = c0.a(this);
                Xj.c cVar = Y.f13596a;
                C1699g.c(aVarA, Xj.b.f26480b.plus(new i(Nj.D.a.f13561a)), null, new j(null), 2);
                return;
            }
        }
        postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL));
    }

    public final void checkForCollaborationPlaylistsInMediaLibrary() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) {
            C1699g.c(c0.a(this), new k(Nj.D.a.f13561a), null, new l(null), 2);
        }
    }

    public final void clonePlWithNonCollaboratableContent() {
        C1699g.c(c0.a(this), new m(Nj.D.a.f13561a), null, new n(null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public C3348b getActionButtonState(MediaEntity collection) {
        C3348b c3348b;
        if (getIsShowOfflineContentOnly()) {
            return new C3348b(EnumC3347a.ADD, R.string.ax_playlist_add_to_library_content_description, false, false);
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            return new C3348b(EnumC3347a.ADD, R.string.ax_playlist_add_to_library_content_description, true, true);
        }
        Playlist data = collection instanceof Playlist ? (Playlist) collection : null;
        if (data == null && (data = getData()) == null) {
            return new C3348b(EnumC3347a.ADD, R.string.ax_playlist_add_to_library_content_description, false, true);
        }
        LibraryAttributes libraryAttributes = data.getLibraryAttributes();
        boolean z10 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 2;
        com.apple.android.music.download.controller.a.f43025a.getClass();
        boolean zO = com.apple.android.music.download.controller.a.o(data);
        boolean z11 = libraryAttributes != null && libraryAttributes.getInMyLibrary();
        boolean z12 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 4;
        if (zO) {
            c3348b = new C3348b(EnumC3347a.DOWNLOADED, R.string.ax_playlist_downloaded_playlist_content_description, true, true);
        } else if (z10) {
            c3348b = new C3348b(EnumC3347a.DOWNLOADING, R.string.ax_playlist_download_playlist_content_description, true, true);
        } else if (z11) {
            c3348b = new C3348b(EnumC3347a.DOWNLOAD, R.string.ax_playlist_download_playlist_content_description, true, true);
        } else {
            c3348b = z12 ? new C3348b(EnumC3347a.LOADING, R.string.ax_playlist_add_to_library_content_description, false, true) : new C3348b(EnumC3347a.ADD, R.string.ax_playlist_add_to_library_content_description, true, true);
        }
        c3348b.toString();
        return c3348b;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: getArtworkColorScheme, reason: from getter */
    public p258m7.f get_artworkColorScheme() {
        return this._artworkColorScheme;
    }

    public String getCloudId() {
        return this.cloudId;
    }

    public final H<f> getCollabUpsellLiveData() {
        return this.collabUpsellLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getColorScheme() {
        p258m7.f fVar = this._artworkColorScheme;
        if (this.isAddMusicMode) {
            return null;
        }
        p258m7.c.f65114g.getClass();
        if (((Boolean) ((Qj.x0) C5107c.f60728X.getValue()).getValue()).booleanValue()) {
            return null;
        }
        return fVar;
    }

    public final MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final boolean getExistCollaborationPlaylists() {
        return this.existCollaborationPlaylists;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getFilteredOutItemCount() {
        return this.filteredOutItemCount;
    }

    public boolean getForceCacheReload() {
        return this.forceCacheReload;
    }

    public final boolean getHasPendingInvitees() {
        return this.hasPendingInvitees;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
        if (idsToIndex != null && (set = idsToIndex.get(id2)) != null && (num = (Integer) p042bi.v.c0(set)) != null) {
            int iIntValue = num.intValue();
            Playlist data2 = getData();
            if (data2 != null && (relationships = data2.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
                return (MediaEntity) p042bi.n.W(iIntValue, entities);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getLaunchMode() {
        return this.launchMode;
    }

    public final H<Playlist> getObservablePlaylist() {
        return this.observablePlaylist;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Long getPersistentId() {
        return this.persistentId;
    }

    public final H<Long> getPlClonedMutableLiveData() {
        return this.plClonedMutableLiveData;
    }

    public final String getPlaybackStoreId() {
        return this.playbackStoreId;
    }

    public final void getPlaylistData(boolean isItemRemovedFromPlaylist, boolean refreshEntirePlaylist, boolean forceCatalogRequery, boolean isFromReloadData) {
        getData();
        canLoadContent();
        if (getData() == null || canLoadContent() || refreshEntirePlaylist) {
            C1699g.c(c0.a(this), this.getPlaylistErrorHandler, null, new p(isItemRemovedFromPlaylist, refreshEntirePlaylist, forceCatalogRequery, isFromReloadData, System.currentTimeMillis(), null), 2);
        }
    }

    public final MutableLiveData<MediaApiResponse> getPlaylistLoadLiveData() {
        return this.playlistLoadLiveData;
    }

    public final String getPlaylistSearchTerm() {
        return this.playlistSearchTerm;
    }

    public final J9.a getPlaylistSession() {
        com.apple.android.music.viewmodel.a aVar = this.activityLevelAttributesReaderInterface;
        if (aVar != null) {
            return (J9.a) aVar.getAttributeValue(32, J9.a.class);
        }
        return null;
    }

    public final void getPlaylistWithSearchTermData(String searchTerm) {
        if (searchTerm == null || Gj.A.Q(searchTerm)) {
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public MediaEntity getPreviewPlaybackItem() {
        return this.itemPreviewed;
    }

    public final MediatorLiveData<T<MediaEntity>> getResult() {
        return this.result;
    }

    public final MediatorLiveData<Boolean> getSearchBottomLoadingAnimationLiveData() {
        return this.searchBottomLoadingAnimationLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getSearchItemPos(MediaEntity mediaEntity) {
        Playlist data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        Map<String, Set<Integer>> idsToIndex;
        Set<Integer> set;
        Integer num;
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        String id2 = mediaEntity.getId();
        if (id2 == null || (data = getData()) == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (idsToIndex = relationship.getIdsToIndex()) == null || (set = idsToIndex.get(id2)) == null || (num = (Integer) p042bi.v.c0(set)) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public List<MediaEntity> getSearchResultItems() {
        if (this.searchDataSourceFactory != null) {
            return this.searchItemsResult;
        }
        return null;
    }

    public final MediatorLiveData<MediaApiSearchResultsResponse> getSearchResultsMediatorLiveData() {
        return this.searchResultsMediatorLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public boolean getShouldSyncPlaylistToCloud() {
        return this.shouldSyncPlaylistToCloud;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: getSuggestedSongsImpressionData, reason: from getter */
    public PlaylistSuggestionData getSuggestionsDataImpressions() {
        return this.suggestionsDataImpressions;
    }

    public final H<List<MediaEntity>> getSuggestedTracksResult() {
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
        LinkedHashMap linkedHashMapT = p042bi.H.t(new Pair("limit", "25"), new Pair("types", "songs"), new Pair("meta", "source"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        Playlist data = getData();
        if (data == null || (id2 = data.getUniversalCloudLibraryId()) == null) {
            id2 = getId();
            kotlin.jvm.internal.l.d(id2);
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
        Pattern pattern = jk.w.f61470e;
        jk.B b10 = jk.C.a.b(strValueOf, jk.w.a.b(AppleHeaderName.ContentTypeApplicationJson));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(new r(Nj.D.a.f13561a)), null, new s(linkedHashMapT, b10, shouldAppend, null), 2);
        return getMTrackSuggestionsResult();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: isContainerSelected, reason: from getter */
    public boolean getIsContainerSelected() {
        return this.isContainerSelected;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(String collectionId) {
        return (getData() == null || getId() == null || !kotlin.jvm.internal.l.c(getId(), collectionId)) ? false : true;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Boolean isDirectlyRelatedContent(String viewKey) {
        kotlin.jvm.internal.l.g(viewKey, "viewKey");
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
        if (!com.apple.android.music.download.controller.a.n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null) || (libraryAttributes3 = contentItem.getLibraryAttributes()) == null) {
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
        return kotlin.jvm.internal.l.c(attributes.getIsPreviewPlaying(), Boolean.TRUE);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: metricsPageRenderEvent, reason: from getter */
    public PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    public final boolean needSuggestedSongsPicker() {
        return (!isUserCreatedPlaylist() || this.isAddMusicMode || getIsShowOfflineContentOnly()) ? false : true;
    }

    public final void observeUserPlaylistUpdate() {
        MediaLibrary mediaLibraryD0;
        Ah.b bVar = this.playlistUpdateDisposable;
        if ((bVar == null || bVar.e()) && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null) {
            Hh.i iVarJ = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37789s.i(p502yh.a.a()).f(new t()).j(new u(), Fh.a.f4432e);
            getGeneralDisposable().c(iVarJ);
            this.playlistUpdateDisposable = iVarJ;
        }
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        removePageLiveDataObservers();
        cancelSearchJobListeners();
        syncPlaylistToCloud();
        if (this.generalDisposableDelegate.isInitialized()) {
            getGeneralDisposable().d();
        }
        MediaApiResponse value = this.playlistLoadLiveData.getValue();
        if (value != null) {
            value.release();
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation) throws Exception {
        v vVar;
        LibraryAttributes libraryAttributes;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i11 = vVar.f39578f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                vVar.f39578f = i11 - Integer.MIN_VALUE;
            } else {
                vVar = new v(continuation);
            }
        } else {
            vVar = new v(continuation);
        }
        Object objA = vVar.f39576d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = vVar.f39578f;
        if (i12 == 0) {
            p020ai.r.b(objA);
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
            p522zh.m<Long> mVarN = F9.o.n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null);
            vVar.f39573a = this;
            vVar.f39574b = mediaEntity;
            vVar.f39575c = i10;
            vVar.f39578f = 1;
            objA = P0.a(mVarN, vVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = vVar.f39575c;
            mediaEntity = vVar.f39574b;
            this = vVar.f39573a;
            p020ai.r.b(objA);
        }
        Long l10 = (Long) objA;
        if (l10 != null) {
            if (mediaEntity != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
                libraryAttributes.setPersistentId(l10.longValue());
            }
            this.updateItemAtPosition(mediaEntity, i10);
        }
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void postError(com.apple.android.music.collection.mediaapi.viewmodel.i error) {
        kotlin.jvm.internal.l.g(error, "error");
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
                    this.searchSession = MediaApiRepositoryHolder.INSTANCE.getInstance().createMediaApiPlaylistSearchSession(c0.a(this), value, Boolean.valueOf(getIsShowOfflineContentOnly()));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
            p318p7.c cVar = this.dataSourceFactory;
            if (cVar == null || (value = (mutableLiveData = cVar.f68134c).getValue()) == null) {
                return;
            }
            MediaEntity[] data = value.getData();
            p318p7.b bVar = new p318p7.b(cVar.f68132a, (data == null || (mediaEntity = (MediaEntity) p042bi.n.W(0, data)) == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : p042bi.n.p0(entities), value);
            e0<MediaEntity> e0Var = cVar.f68135d;
            if (e0Var != null) {
                e0Var.c();
            }
            cVar.f68135d = bVar;
            mutableLiveData.postValue(value);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshState() {
        this.selectedItemSateLiveData.postValue(getSelectedItemIds());
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
        C1699g.c(c0.a(playlistViewModel), new w(Nj.D.a.f13561a), null, playlistViewModel.new x(null), 2);
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        reloadData(isUserCreatedPlaylist());
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void removeItemFromEntities(MediaEntity item, int uiIndex, boolean isPlaylistItemRemovedFromLibrary) {
        kotlin.jvm.internal.l.g(item, "item");
        item.getTitle();
        item.getId();
        if (isPlaylistItemRemovedFromLibrary) {
            setShouldSyncPlaylistToCloud(true);
            p202ja.Y.f60604a.getClass();
            E0 e0J = p202ja.Y.j();
            MediaLibrary.b bVar = p202ja.Y.f60591C;
            int iIntValue = ((Number) e0J.d(p202ja.Y.f60590B, Integer.valueOf(bVar.ordinal()))).intValue();
            MediaLibrary.b[] bVarArrValues = MediaLibrary.b.values();
            if (iIntValue >= 0 && iIntValue < bVarArrValues.length) {
                bVar = bVarArrValues[iIntValue];
            }
            if (bVar != MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly) {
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
            C4172s.f51405c.a().f(C4172s.a.PLAYLIST, jLongValue, false);
        }
    }

    public final void saveSuggestedItemsImpressions() {
        PlaylistSuggestionData playlistSuggestionData = this.suggestionsDataImpressions;
        if (playlistSuggestionData == null || playlistSuggestionData.isSuggestionsDataEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapT = p042bi.H.t(new Pair("types", "songs"), new Pair("action", "save"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        PlaylistSuggestionData playlistSuggestionData2 = this.suggestionsDataImpressions;
        String strValueOf = String.valueOf(playlistSuggestionData2 != null ? playlistSuggestionData2.getRequestBodyWithImpressions() : null);
        Pattern pattern = jk.w.f61470e;
        jk.B b10 = jk.C.a.b(strValueOf, jk.w.a.b(AppleHeaderName.ContentTypeApplicationJson));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(new z(Nj.D.a.f13561a)), null, new A(linkedHashMapT, b10, null), 2);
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setContainerSelected(boolean z10) {
        this.isContainerSelected = z10;
    }

    public void setData(Playlist playlist) {
        this.data = playlist;
        ExtensionsKt.x(this.rawPlaylistLiveData, playlist);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setFilteredOutItemCount(int i10) {
        this.filteredOutItemCount = i10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setLaunchMode(int i10) {
        this.launchMode = i10;
    }

    public void setPersistentId(Long l10) {
        this.persistentId = l10;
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShouldSyncPlaylistToCloud(boolean z10) {
        this.shouldSyncPlaylistToCloud = z10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
        C1699g.c(c0.a(this), new C(Nj.D.a.f13561a), null, new D(null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateCollectionPageExtraSection() {
        getMTrackSuggestionsResult().postValue(getMTrackSuggestionsResult().getValue());
    }

    public final void updateColorScheme(p258m7.f scheme) {
        kotlin.jvm.internal.l.g(scheme, "scheme");
        Integer.toHexString(scheme.f65116a);
        this._artworkColorScheme = scheme;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
                mediaEntity = (MediaEntity) p042bi.n.W(((Number) p042bi.v.a0(set)).intValue(), entities2);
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
        E e10 = new E(Nj.D.a.f13561a);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(e10), null, new F(e10, null), 2);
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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
            setId(UtilsKt.d(getUrl(), getId()));
        }
        this.isEditingCollaborativePlaylist = arguments != null ? arguments.getBoolean("intent_key_is_editing_collaboration_playlist", false) : false;
        getPersistentId();
        getUrl();
        getId();
        getCloudId();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Playlist getData() {
        return this.data;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setOfflineBannerVisible(boolean offlineBannerVisible) {
    }
}

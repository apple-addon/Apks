package com.apple.android.music.library;

import G8.w;
import Gj.A;
import I3.C1299u;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.K;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.L0;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.H;
import p042bi.L;
import p202ja.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ë\u00022\u00020\u0001:\u0004ì\u0002í\u0002B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00122\b\b\u0001\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0012¢\u0006\u0004\b-\u0010\u001bJ\r\u0010.\u001a\u00020\u0012¢\u0006\u0004\b.\u0010\u001bJ\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020&¢\u0006\u0004\b0\u0010)J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u001bJ\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u001bJ\u0015\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u0010\u001bJ-\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d2\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\u0015\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d¢\u0006\u0004\b;\u0010=J\u001f\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020&2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020&2\u0006\u0010A\u001a\u00020\u001d¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010\u001bJ\r\u0010E\u001a\u00020&¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020!¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0012H\u0016¢\u0006\u0004\bJ\u0010\u001bJ\u000f\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u0012¢\u0006\u0004\bN\u0010\u001bJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010\u001bJ\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u0010\u001bJ\r\u0010Q\u001a\u00020&¢\u0006\u0004\bQ\u0010FJ\u0015\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0012H\u0002¢\u0006\u0004\bY\u0010\u001bJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\\\u0010\u001bJ\u0017\u0010_\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020&H\u0002¢\u0006\u0004\ba\u0010FJ\u000f\u0010b\u001a\u00020\u0012H\u0002¢\u0006\u0004\bb\u0010\u001bJ\u0010\u0010_\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b_\u0010cJ(\u0010h\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010g\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bh\u0010iJ\"\u0010l\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bl\u0010mJ!\u0010n\u001a\u00020\u001d2\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0004\bn\u0010oJ!\u0010l\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0004\bl\u0010qJ\u0017\u0010s\u001a\u00020&2\u0006\u0010r\u001a\u00020\u001dH\u0002¢\u0006\u0004\bs\u0010CJ\u0017\u0010u\u001a\u00020\u00122\u0006\u0010t\u001a\u00020&H\u0002¢\u0006\u0004\bu\u0010)J\u000f\u0010v\u001a\u00020\u0012H\u0002¢\u0006\u0004\bv\u0010\u001bJ\u000f\u0010w\u001a\u00020\u0012H\u0002¢\u0006\u0004\bw\u0010\u001bJ'\u0010z\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0004\b|\u0010}J!\u0010~\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\b~\u0010\u007fJ$\u0010~\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\b\u0010y\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0005\b~\u0010\u0080\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0082\u0001\u0010 JI\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\b\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JI\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\b\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0088\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010p\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u008b\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u008c\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JC\u0010\u008f\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0093\u0001JQ\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2\u0016\u0010p\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010e09\"\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J_\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2$\u0010p\u001a\u0013\u0012\u000f\b\u0001\u0012\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u000109\"\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0098\u0001J\u001e\u0010\u0099\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001e\u0010\u009b\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J.\u0010\u009e\u0001\u001a\u00020\u00122\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020x2\u0007\u0010\u009d\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0011\u0010 \u0001\u001a\u00020&H\u0002¢\u0006\u0005\b \u0001\u0010FJ\u0012\u0010¡\u0001\u001a\u00020\u0012H\u0082@¢\u0006\u0005\b¡\u0001\u0010cJ\u0011\u0010¢\u0001\u001a\u00020&H\u0002¢\u0006\u0005\b¢\u0001\u0010FJ\u0012\u0010£\u0001\u001a\u00020\u0012H\u0082@¢\u0006\u0005\b£\u0001\u0010cJ\u0011\u0010¤\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¤\u0001\u0010\u001bJ\u001a\u0010¦\u0001\u001a\u00020\u00122\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b¦\u0001\u0010\u0014J\u0011\u0010§\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b§\u0001\u0010\u001bJ\u0011\u0010¨\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¨\u0001\u0010\u001bJ-\u0010©\u0001\u001a\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u00012\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0013\u0010¬\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001f\u0010°\u0001\u001a\u00030¯\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010«\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0011\u0010²\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b²\u0001\u0010\u001bJ\u001e\u0010µ\u0001\u001a\u00020&2\n\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b·\u0001\u0010\u001bJ\u0013\u0010¹\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0013\u0010»\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010º\u0001R'\u0010¼\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0005\b¼\u0001\u0010F\"\u0005\b¾\u0001\u0010)R'\u0010¿\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¿\u0001\u0010½\u0001\u001a\u0005\b¿\u0001\u0010F\"\u0005\bÀ\u0001\u0010)R)\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0085\u0001\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010[\"\u0005\bÃ\u0001\u0010\u0014R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010Ä\u0001R0\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010Å\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ä\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R(\u0010É\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0005\bÍ\u0001\u0010 R)\u0010Î\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÎ\u0001\u0010Á\u0001\u001a\u0005\bÏ\u0001\u0010[\"\u0005\bÐ\u0001\u0010\u0014R)\u0010Ñ\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Á\u0001R)\u0010Ø\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ò\u0001\u001a\u0006\bÙ\u0001\u0010Ô\u0001\"\u0006\bÚ\u0001\u0010Ö\u0001R)\u0010Û\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ò\u0001\u001a\u0006\bÜ\u0001\u0010Ô\u0001\"\u0006\bÝ\u0001\u0010Ö\u0001R/\u0010Þ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0006\bÞ\u0001\u0010Ê\u0001\u0012\u0005\bá\u0001\u0010\u001b\u001a\u0006\bß\u0001\u0010Ì\u0001\"\u0005\bà\u0001\u0010 R'\u0010â\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bâ\u0001\u0010½\u0001\u001a\u0005\bâ\u0001\u0010F\"\u0005\bã\u0001\u0010)R\u0019\u0010ä\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010½\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ç\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010½\u0001R'\u0010è\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bè\u0001\u0010½\u0001\u001a\u0005\bè\u0001\u0010F\"\u0005\bé\u0001\u0010)R\u0019\u0010ê\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010½\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0018\u0010ï\u0001\u001a\u00030î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R(\u0010ñ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010Ê\u0001\u001a\u0006\bò\u0001\u0010Ì\u0001\"\u0005\bó\u0001\u0010 R(\u0010ô\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010Ê\u0001\u001a\u0006\bõ\u0001\u0010Ì\u0001\"\u0005\bö\u0001\u0010 R(\u0010÷\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b÷\u0001\u0010Ê\u0001\u001a\u0006\bø\u0001\u0010Ì\u0001\"\u0005\bù\u0001\u0010 R'\u0010ú\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bú\u0001\u0010½\u0001\u001a\u0005\bú\u0001\u0010F\"\u0005\bû\u0001\u0010)R)\u0010ü\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bü\u0001\u0010Á\u0001\u001a\u0005\bý\u0001\u0010[\"\u0005\bþ\u0001\u0010\u0014R(\u0010ÿ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÿ\u0001\u0010Ê\u0001\u001a\u0006\b\u0080\u0002\u0010Ì\u0001\"\u0005\b\u0081\u0002\u0010 R\u001b\u0010\u0082\u0002\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R!\u0010\u0084\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0005\b\u0086\u0002\u0010\u000fR!\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0087\u0002\u0010\u0085\u0002\u001a\u0005\b\u0087\u0002\u0010\u000fR!\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0088\u0002\u0010\u0085\u0002\u001a\u0005\b\u0089\u0002\u0010\u000fR!\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u008a\u0002\u0010\u0085\u0002\u001a\u0005\b\u008b\u0002\u0010\u000fR.\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010\u0085\u0002\u001a\u0005\b\u008d\u0002\u0010\u000f\"\u0006\b\u008e\u0002\u0010\u008f\u0002R.\u0010\u0090\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0002\u0010\u0085\u0002\u001a\u0005\b\u0091\u0002\u0010\u000f\"\u0006\b\u0092\u0002\u0010\u008f\u0002R\u001f\u0010\u0093\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0085\u0002R.\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0094\u0002\u0010\u0085\u0002\u001a\u0005\b\u0095\u0002\u0010\u000f\"\u0006\b\u0096\u0002\u0010\u008f\u0002R.\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0097\u0002\u0010\u0085\u0002\u001a\u0005\b\u0098\u0002\u0010\u000f\"\u0006\b\u0099\u0002\u0010\u008f\u0002R.\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009a\u0002\u0010\u0085\u0002\u001a\u0005\b\u009a\u0002\u0010\u000f\"\u0006\b\u009b\u0002\u0010\u008f\u0002R!\u0010\u009c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\u000f\n\u0006\b\u009c\u0002\u0010\u0085\u0002\u001a\u0005\b\u009d\u0002\u0010\u000fR!\u0010\u009e\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u009e\u0002\u0010\u0085\u0002\u001a\u0005\b\u009f\u0002\u0010\u000fR!\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\u000f\n\u0006\b \u0002\u0010\u0085\u0002\u001a\u0005\b¡\u0002\u0010\u000fR!\u0010¢\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b¢\u0002\u0010\u0085\u0002\u001a\u0005\b£\u0002\u0010\u000fR!\u0010¤\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b¤\u0002\u0010\u0085\u0002\u001a\u0005\b¥\u0002\u0010\u000fR!\u0010¦\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b8\u0006¢\u0006\u000f\n\u0006\b¦\u0002\u0010\u0085\u0002\u001a\u0005\b§\u0002\u0010\u000fR,\u0010¨\u0002\u001a\u0013\u0012\u000f\u0012\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\f0\u000b8\u0006¢\u0006\u000f\n\u0006\b¨\u0002\u0010\u0085\u0002\u001a\u0005\b©\u0002\u0010\u000fR\u001c\u0010«\u0002\u001a\u0005\u0018\u00010ª\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R\u0019\u0010µ\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010½\u0001R*\u0010\u00ad\u0002\u001a\u00020\u001d2\u0007\u0010Å\u0001\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010Ê\u0001\u001a\u0006\b®\u0002\u0010Ì\u0001R0\u0010°\u0002\u001a\u0005\u0018\u00010¯\u00022\n\u0010Å\u0001\u001a\u0005\u0018\u00010¯\u00028\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010Á\u0001R\u001b\u0010´\u0002\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R'\u0010¶\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010\u0085\u0002R\u001c\u0010¸\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u001c\u0010º\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010¹\u0002R/\u0010½\u0002\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010¼\u00020»\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001c\u0010¿\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010¹\u0002R\u001c\u0010À\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010¹\u0002R'\u0010Á\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÁ\u0002\u0010½\u0001\u001a\u0005\bÂ\u0002\u0010F\"\u0005\bÃ\u0002\u0010)R\u0018\u0010Å\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u0018\u0010Ç\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010Æ\u0002R'\u0010È\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÈ\u0002\u0010½\u0001\u001a\u0005\bÈ\u0002\u0010F\"\u0005\bÉ\u0002\u0010)R\u001b\u0010Ê\u0002\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010æ\u0001R$\u0010Ì\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010Í\u0002R\u0015\u0010Ï\u0002\u001a\u00030«\u00018F¢\u0006\b\u001a\u0006\bÎ\u0002\u0010\u00ad\u0001R\u0013\u0010Ð\u0002\u001a\u00020&8F¢\u0006\u0007\u001a\u0005\bÐ\u0002\u0010FR\u0014\u0010S\u001a\u00030Ñ\u00028F¢\u0006\b\u001a\u0006\bÒ\u0002\u0010Ó\u0002R\u0015\u0010×\u0002\u001a\u00030Ô\u00028F¢\u0006\b\u001a\u0006\bÕ\u0002\u0010Ö\u0002R\u0013\u0010Ù\u0002\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\bØ\u0002\u0010[R\u0013\u0010Û\u0002\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\bÚ\u0002\u0010[R\u001e\u0010ß\u0002\u001a\t\u0012\u0005\u0012\u00030Ü\u00020d8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010Þ\u0002R\u001e\u0010ã\u0002\u001a\t\u0012\u0004\u0012\u0002030à\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010â\u0002R\u0016\u0010ä\u0002\u001a\u00020&8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bä\u0002\u0010FR\u001a\u0010è\u0002\u001a\u0005\u0018\u00010å\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bæ\u0002\u0010ç\u0002R\u0016\u0010ê\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bé\u0002\u0010[¨\u0006î\u0002"}, d2 = {"Lcom/apple/android/music/library/LibraryDetailsViewModel;", "Lcom/apple/android/music/library/LibrarySortOptionsViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "getSearchResultsPageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "searchWordFilter", "", "setSearchWordFilter", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "args", "updateDownloadMusicMode", "(Landroid/os/Bundle;)V", "init", "loadData", "()V", "onNetworkChange", "", "error", "showError", "(I)V", "", "newCurrentPlayingPersistentIdId", "newCurrentPlayingId", "updateCurrentPlayingItem", "(JLjava/lang/String;)V", "", "isPlaying", "updateCurrentPlayingItemState", "(Z)V", "pos", "updateAdapterAtPos", "(IZ)V", "reinitializeLibrary", "onStart", "connectivity", "setConnectivity", "setRefreshLayoutState", "onDownloadedLibraryStateChanged", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "event", "onUpdateLibraryEvent", "(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V", "onCleared", "id", "", "", "getString", "(I[Ljava/lang/Object;)Ljava/lang/String;", "(I)Ljava/lang/String;", "isVisibleToUser", "setUserVisibleHint", "(ZLandroid/os/Bundle;)V", "position", "isSubHeaderPosition", "(I)Z", "resetSearch", "isShowSearchViewInList", "()Z", "persistentID", "getIndex", "(J)I", "reloadFromCloudServiceEvent", "Lcom/apple/android/music/model/CollectionItemView;", "getSeeMoreCollectionItemView", "()Lcom/apple/android/music/model/CollectionItemView;", "invalidateOptionsMenu", "favoriteArtist", "unfavoriteArtist", "isFavoritedArtist", "Landroid/app/Activity;", "context", "startStation", "(Landroid/app/Activity;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getDetailPageArtist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "registerLibrarySectionSearchResultsListener", "getSearchWordFilter", "()Ljava/lang/String;", "createSearchSession", "Lcom/apple/android/music/library/model/LibrarySections;", "detailTypeSection", "setupDetailPage", "(Lcom/apple/android/music/library/model/LibrarySections;)I", "shouldLoadData", "setupDetailPageWithSearchFilter", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "queryResult", "contentType", "subscribeAndHandleQueryResult", "(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "mediaApiSearchResultsResponse", "onQueryResult", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemCount", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)I", "svQueryResults", "(Lcom/apple/android/medialibrary/results/l;I)V", "type", "shouldTurnOffFastScroller", "fastScrollerEnabled", "enableDisableFastScroller", "setupAlbumsDetailsPageForType", "setupAlbumsDetailsPageForTypeWithSearchFilter", "Lcom/apple/android/music/library/LibraryDetailsViewModel$a;", "attributesBuilder", "subscribeAndHandleAlbumSubsectionQueryResult", "(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "getSubSectionAttributes", "()Lcom/apple/android/music/library/LibraryDetailsViewModel$a;", "onAlbumSubSectionQueryResult", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "count", "setupIndexListView", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "artistPid", "pageTitle", "updateStructureController", "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)V", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)V", "Lf9/b;", "dataSource", "(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V", "(Lf9/b;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "setupResults", "(Lcom/apple/android/medialibrary/results/l;)V", "createDataSourceForLinearContent", "(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V", "createDataSource", "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)Lf9/b;", "artistName", "createDataSourceWithMultipleSubsections", "(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V", "", "(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V", "invalidateStructureController", "(Lf9/b;)V", "updateDataSourceCurrentPlayingItem", "artistAlbumQueryResults", "emptyResults", "showCombinedResultForArtist", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V", "isUpdateCurrentPlayingItemInProgress", "awaitUpdateCurrentPlayingItemFinish", "isUpdateCurrentPlayingItemStateInProgress", "awaitUpdateCurrentPlayingItemStateFinish", "customizeErrorForPlaylist", MimeTypes.BASE_TYPE_TEXT, "showProgressLoader", "showContent", "hideProgressLoader", "getLibrarySection", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;", "LN6/g;", "getSearchMediaParams", "()LN6/g;", "libraryQueryParams", "LN6/g$a;", "getSearchDownloadState", "(LN6/g;)LN6/g$a;", "isLibraryArtistFetchable", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "artistResponseResult", "isArtistFetchable", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z", "queryArtistForFavoriteStatusById", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "queryCmdForArtistFavoriteStatusDetailPage", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "queryCmdForArtistFetchableDetailPage", "isHasMixedContentTypes", "Z", "setHasMixedContentTypes", "isHasConnectivity", "setHasConnectivity", "Ljava/lang/String;", "getPageTitle", "setPageTitle", "Lf9/b;", "value", "previousDataSource", "getPreviousDataSource", "()Lf9/b;", "pageContentType", "I", "getPageContentType", "()I", "setPageContentType", "librarySearchAdamId", "getLibrarySearchAdamId", "setLibrarySearchAdamId", "pidToDetail", "J", "getPidToDetail", "()J", "setPidToDetail", "(J)V", "seeMoreTitle", "parentPidForNewPlaylists", "getParentPidForNewPlaylists", "setParentPidForNewPlaylists", "playbackFilterId", "getPlaybackFilterId", "setPlaybackFilterId", "playbackFilterContentType", "getPlaybackFilterContentType", "setPlaybackFilterContentType", "getPlaybackFilterContentType$annotations", "isDisableNonOfflineContent", "setDisableNonOfflineContent", "isLoadInProgress", "mostRecentlyEditedPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "turnOffFastScroller", "isFastScrollerEnabled", "setFastScrollerEnabled", "isReinitializeLibraryPending", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "queryHelper", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "LAh/a;", "compositeDisposable", "LAh/a;", "svQueryResultVersionNumber", "getSvQueryResultVersionNumber", "setSvQueryResultVersionNumber", "downloadsSvQueryResultVersionNumber", "getDownloadsSvQueryResultVersionNumber", "setDownloadsSvQueryResultVersionNumber", "adapterPosition", "getAdapterPosition", "setAdapterPosition", "isAddItemToPlaylistMode", "setAddItemToPlaylistMode", "artworkUrl", "getArtworkUrl", "setArtworkUrl", "artworkBgColor", "getArtworkBgColor", "setArtworkBgColor", "detailPageArtist", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "fastScrollerVisibleLiveData", "Landroidx/lifecycle/MutableLiveData;", "getFastScrollerVisibleLiveData", "isRefreshingLiveData", "refreshLayoutEnabledLiveData", "getRefreshLayoutEnabledLiveData", "errorPageButtonVisible", "getErrorPageButtonVisible", "disableArtistDetailPageHeaderLiveData", "getDisableArtistDetailPageHeaderLiveData", "setDisableArtistDetailPageHeaderLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "playlistsLoaderVisibleLiveData", "getPlaylistsLoaderVisibleLiveData", "setPlaylistsLoaderVisibleLiveData", "errorDescriptionVisible", "errorTitleLiveData", "getErrorTitleLiveData", "setErrorTitleLiveData", "errorDescriptionLiveData", "getErrorDescriptionLiveData", "setErrorDescriptionLiveData", "isErrorLayoutVisibleLiveData", "setErrorLayoutVisibleLiveData", "playlistLoaderTextLiveData", "getPlaylistLoaderTextLiveData", "playlistLoaderLiveData", "getPlaylistLoaderLiveData", "playlistErrorButtonLabelLiveData", "getPlaylistErrorButtonLabelLiveData", "dismissFragmentLiveData", "getDismissFragmentLiveData", "artistWithNoContentLiveData", "getArtistWithNoContentLiveData", "invalidateOptionMenuLiveData", "getInvalidateOptionMenuLiveData", "libraryResponse", "getLibraryResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "playlistTrackCount", "getPlaylistTrackCount", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "songsSearchQueryResultsIndices", "Lcom/apple/android/medialibrary/results/l;", "pageResultsLiveData", "LNj/r0;", "updateCurrentPlayingItemJob", "LNj/r0;", "updateCurrentPlayingItemStateJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/Pair;", "reportedPlayingTrack", "Ljava/util/concurrent/atomic/AtomicReference;", "librarySectionSearchResultsJob", "isArtistFetchableJob", "forceReloadData", "getForceReloadData", "setForceReloadData", "LNj/D;", "loadDataErrorHandler", "LNj/D;", "updateCurrentPlayingItemErrorHandler", "isDownloadedMusicMode", "setDownloadedMusicMode", "seeMoreCollectionItemView", "", "artistFetchableParams", "Ljava/util/Map;", "getParams", "params", "isAddMusicToPlaylistMode", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "resources", "getSearchViewQueryHint", "searchViewQueryHint", "getSearchViewContentDescription", "searchViewContentDescription", "Lcom/apple/android/medialibrary/results/SVMediaError;", "getReinitializeInstanceSingle", "()Lzh/m;", "reinitializeInstanceSingle", "LSh/a;", "getUpdateLibraryObserver", "()LSh/a;", "updateLibraryObserver", "isLibraryDownloadedMusicMode", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "currentLibraryState", "getFilterOnSearchWithNoResultsErrorDescription", "filterOnSearchWithNoResultsErrorDescription", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryDetailsViewModel extends LibrarySortOptionsViewModel {
    public static final int $stable = 8;
    private static final String TAG = "LibraryDetailsViewModel";
    private static final String VARIOUS_ARTIST = "Various Artists";
    private int adapterPosition;
    private final Map<String, String> artistFetchableParams;
    private final MutableLiveData<Boolean> artistWithNoContentLiveData;
    private int artworkBgColor;
    private String artworkUrl;
    private final Ah.a compositeDisposable;
    private p120f9.b dataSource;
    private MediaEntity detailPageArtist;
    private MutableLiveData<Boolean> disableArtistDetailPageHeaderLiveData;
    private final MutableLiveData<Boolean> dismissFragmentLiveData;
    private int downloadsSvQueryResultVersionNumber;
    private MutableLiveData<String> errorDescriptionLiveData;
    private MutableLiveData<Boolean> errorDescriptionVisible;
    private final MutableLiveData<Boolean> errorPageButtonVisible;
    private MutableLiveData<String> errorTitleLiveData;
    private final MutableLiveData<Boolean> fastScrollerVisibleLiveData;
    private F9.a filterByEntity;
    private boolean forceReloadData;
    private final MutableLiveData<Integer> invalidateOptionMenuLiveData;
    private boolean isAddItemToPlaylistMode;
    private boolean isArtistFetchable;
    private InterfaceC1721r0 isArtistFetchableJob;
    private boolean isDisableNonOfflineContent;
    private boolean isDownloadedMusicMode;
    private MutableLiveData<Boolean> isErrorLayoutVisibleLiveData;
    private boolean isFastScrollerEnabled;
    private boolean isHasConnectivity;
    private boolean isHasMixedContentTypes;
    private boolean isLoadInProgress;
    private final MutableLiveData<Boolean> isRefreshingLiveData;
    private boolean isReinitializeLibraryPending;
    private final MutableLiveData<T0<p120f9.b>> libraryResponse;
    private String librarySearchAdamId;
    private InterfaceC1721r0 librarySectionSearchResultsJob;
    private final D loadDataErrorHandler;
    private CollectionItemView mostRecentlyEditedPlaylist;
    private int pageContentType;
    private MutableLiveData<T0<Search2PageResultsViewModel.d>> pageResultsLiveData;
    private String pageTitle;
    private long parentPidForNewPlaylists;
    private long pidToDetail;
    private int playbackFilterContentType;
    private long playbackFilterId;
    private final MutableLiveData<String> playlistErrorButtonLabelLiveData;
    private final MutableLiveData<Boolean> playlistLoaderLiveData;
    private final MutableLiveData<String> playlistLoaderTextLiveData;
    private int playlistTrackCount;
    private MutableLiveData<Boolean> playlistsLoaderVisibleLiveData;
    private p120f9.b previousDataSource;
    private LibraryQueryHelper queryHelper;
    private final MutableLiveData<Boolean> refreshLayoutEnabledLiveData;
    private final AtomicReference<Pair<Long, String>> reportedPlayingTrack;
    private MediaApiSearchSession searchSession;
    private String searchWordFilter;
    private CollectionItemView seeMoreCollectionItemView;
    private String seeMoreTitle;
    private com.apple.android.medialibrary.results.l songsSearchQueryResultsIndices;
    private int svQueryResultVersionNumber;
    private boolean turnOffFastScroller;
    private final D updateCurrentPlayingItemErrorHandler;
    private InterfaceC1721r0 updateCurrentPlayingItemJob;
    private InterfaceC1721r0 updateCurrentPlayingItemStateJob;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f43667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f43668b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43670b;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            try {
                iArr[LibrarySections.MADEFORYOU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibrarySections.PLAYLISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LibrarySections.ALBUMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LibrarySections.ARTISTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LibrarySections.SONGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LibrarySections.MUSICVIDEOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LibrarySections.GENRES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LibrarySections.COMPILATIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[LibrarySections.COMPOSERS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f43669a = iArr;
            int[] iArr2 = new int[com.apple.android.medialibrary.results.h.a.values().length];
            try {
                iArr2[com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            f43670b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends CommonHeaderCollectionItem {
        public d(String str) {
            super(str);
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 39;
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getId() {
            String librarySearchAdamId = LibraryDetailsViewModel.this.getLibrarySearchAdamId();
            kotlin.jvm.internal.l.d(librarySearchAdamId);
            return librarySearchAdamId;
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
        public final long getPersistentId() {
            return LibraryDetailsViewModel.this.getPidToDetail();
        }

        @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getSubTitle() {
            String pageTitle = LibraryDetailsViewModel.this.getPageTitle();
            kotlin.jvm.internal.l.d(pageTitle);
            return pageTitle;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$isLibraryArtistFetchable$1", f = "LibraryDetailsViewModel.kt", l = {1738}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43672a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryDetailsViewModel f43674a;

            public a(LibraryDetailsViewModel libraryDetailsViewModel) {
                this.f43674a = libraryDetailsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    LibraryDetailsViewModel libraryDetailsViewModel = this.f43674a;
                    libraryDetailsViewModel.isArtistFetchable = libraryDetailsViewModel.isArtistFetchable(mediaApiResponse);
                    String unused = LibraryDetailsViewModel.TAG;
                    boolean unused2 = libraryDetailsViewModel.isArtistFetchable;
                    libraryDetailsViewModel.getDisableArtistDetailPageHeaderLiveData().postValue(Boolean.valueOf(!libraryDetailsViewModel.isArtistFetchable));
                }
                return Unit.f62964a;
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43672a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
                InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(libraryDetailsViewModel.queryCmdForArtistFetchableDetailPage().build());
                a aVar2 = new a(libraryDetailsViewModel);
                this.f43672a = 1;
                if (interfaceC1832gQueryEntityWithFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$loadData$1", f = "LibraryDetailsViewModel.kt", l = {316, 317}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaLibrary f43675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43676b;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0087  */
        /* JADX WARN: Code duplicated, block: B:36:0x008d  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            MediaLibrary mediaLibraryD0;
            MediaLibrary mediaLibrary;
            MediaLibrary.MediaLibraryState mediaLibraryStateState;
            com.apple.android.medialibrary.results.h hVarC;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43676b;
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    libraryDetailsViewModel.showError(3);
                } else if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h == MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED && libraryDetailsViewModel.detailTypeSection == LibrarySections.PLAYLISTS) {
                    libraryDetailsViewModel.showError(1);
                } else if (libraryDetailsViewModel.shouldLoadData()) {
                    libraryDetailsViewModel.hideProgressLoader();
                    libraryDetailsViewModel.isLoadInProgress = true;
                    this.f43675a = mediaLibraryD0;
                    this.f43676b = 1;
                    if (libraryDetailsViewModel.setupDetailPage(this) != aVar) {
                    }
                    return aVar;
                }
                return Unit.f62964a;
            }
            if (i10 == 1) {
                MediaLibrary mediaLibrary2 = this.f43675a;
                p020ai.r.b(obj);
                mediaLibraryD0 = mediaLibrary2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaLibrary = this.f43675a;
                p020ai.r.b(obj);
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            if (((Boolean) obj).booleanValue()) {
                if (libraryDetailsViewModel.detailTypeSection == LibrarySections.PLAYLISTS) {
                    mediaLibraryStateState = mediaLibrary.state();
                    hVarC = mediaLibrary.c();
                    if (mediaLibraryStateState == MediaLibrary.MediaLibraryState.ERROR && hVarC != null) {
                        if (hVarC.f37822a == com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed) {
                            libraryDetailsViewModel.showError(4);
                            return Unit.f62964a;
                        }
                    }
                }
                libraryDetailsViewModel.showError(3);
            }
            return Unit.f62964a;
            p522zh.m<Boolean> mVarIsEntityEmpty = LibraryQueryHelper.isEntityEmpty(libraryDetailsViewModel.detailTypeSection, !libraryDetailsViewModel.getIsAddItemToPlaylistMode() && libraryDetailsViewModel.getIsDownloadedMusicMode());
            this.f43675a = mediaLibraryD0;
            this.f43676b = 2;
            Object objA = P0.a(mVarIsEntityEmpty, this);
            if (objA != aVar) {
                MediaLibrary mediaLibrary3 = mediaLibraryD0;
                obj = objA;
                mediaLibrary = mediaLibrary3;
                kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
                if (((Boolean) obj).booleanValue()) {
                    if (libraryDetailsViewModel.detailTypeSection == LibrarySections.PLAYLISTS) {
                        mediaLibraryStateState = mediaLibrary.state();
                        hVarC = mediaLibrary.c();
                        if (mediaLibraryStateState == MediaLibrary.MediaLibraryState.ERROR) {
                            if (hVarC.f37822a == com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed) {
                                libraryDetailsViewModel.showError(4);
                                return Unit.f62964a;
                            }
                        }
                    }
                    libraryDetailsViewModel.showError(3);
                }
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel", f = "LibraryDetailsViewModel.kt", l = {509}, m = "onQueryResult")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LibraryDetailsViewModel f43678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f43679b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f43681d;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f43679b = obj;
            this.f43681d |= Integer.MIN_VALUE;
            return LibraryDetailsViewModel.this.onQueryResult(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$queryArtistForFavoriteStatusById$1", f = "LibraryDetailsViewModel.kt", l = {1765}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43682a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryDetailsViewModel f43684a;

            public a(LibraryDetailsViewModel libraryDetailsViewModel) {
                this.f43684a = libraryDetailsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaEntity[] data2;
                MediaEntity mediaEntity;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                String unused = LibraryDetailsViewModel.TAG;
                if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(data2)) != null) {
                    mediaEntity.getTitle();
                }
                MediaEntity mediaEntity2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
                LibraryDetailsViewModel libraryDetailsViewModel = this.f43684a;
                libraryDetailsViewModel.detailPageArtist = mediaEntity2;
                libraryDetailsViewModel.invalidateOptionsMenu();
                return Unit.f62964a;
            }
        }

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43682a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
                InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(libraryDetailsViewModel.queryCmdForArtistFavoriteStatusDetailPage().build());
                a aVar2 = new a(libraryDetailsViewModel);
                this.f43682a = 1;
                if (interfaceC1832gQueryEntityWithFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$registerLibrarySectionSearchResultsListener$1", f = "LibraryDetailsViewModel.kt", l = {BR.imageAspectRatio}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43685a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryDetailsViewModel f43687a;

            public a(LibraryDetailsViewModel libraryDetailsViewModel) {
                this.f43687a = libraryDetailsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
                Error error = mediaApiSearchResultsResponse.getError();
                LibraryDetailsViewModel libraryDetailsViewModel = this.f43687a;
                if (error != null) {
                    K.c(Log.d(LibraryDetailsViewModel.TAG, "ERROR on Search library query. pageContentType: " + libraryDetailsViewModel.getPageContentType()));
                } else {
                    String unused = LibraryDetailsViewModel.TAG;
                    if (!libraryDetailsViewModel.isShowAlbumsListForContentType) {
                        Object objOnQueryResult = libraryDetailsViewModel.onQueryResult(mediaApiSearchResultsResponse, libraryDetailsViewModel.getPageContentType(), continuation);
                        return objOnQueryResult == p129fi.a.COROUTINE_SUSPENDED ? objOnQueryResult : Unit.f62964a;
                    }
                    libraryDetailsViewModel.onAlbumSubSectionQueryResult(mediaApiSearchResultsResponse, libraryDetailsViewModel.getSubSectionAttributes());
                }
                return Unit.f62964a;
            }
        }

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            n0<MediaApiSearchResultsResponse> n0VarSearchResultsResponseSharedFlow;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43685a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
                MediaApiSearchSession mediaApiSearchSession = libraryDetailsViewModel.searchSession;
                if (mediaApiSearchSession == null || (n0VarSearchResultsResponseSharedFlow = mediaApiSearchSession.searchResultsResponseSharedFlow()) == null) {
                    return Unit.f62964a;
                }
                a aVar2 = new a(libraryDetailsViewModel);
                this.f43685a = 1;
                if (n0VarSearchResultsResponseSharedFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T, R> implements Dh.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LibraryQueryHelper f43689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f43690c;

        public j(LibraryQueryHelper libraryQueryHelper, long j10) {
            this.f43689b = libraryQueryHelper;
            this.f43690c = j10;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            com.apple.android.medialibrary.results.l recentQueryResults = (com.apple.android.medialibrary.results.l) obj;
            kotlin.jvm.internal.l.g(recentQueryResults, "recentQueryResults");
            LibraryDetailsViewModel.this.mostRecentlyEditedPlaylist = recentQueryResults.getItemAtIndex(0);
            return this.f43689b.getLibraryPlaylists(this.f43690c, p042bi.o.t(N6.i.b.USER_CREATED_PLAYLISTS, N6.i.b.COLLABORATIVE_PLAYLISTS));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements Dh.e<com.apple.android.medialibrary.results.l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f43692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f43693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.results.l f43694d;

        public k(boolean z10, a aVar, com.apple.android.medialibrary.results.l lVar) {
            this.f43692b = z10;
            this.f43693c = aVar;
            this.f43694d = lVar;
        }

        @Override // Dh.e
        public final void accept(com.apple.android.medialibrary.results.l lVar) {
            com.apple.android.medialibrary.results.l artistVideosQueryResult = lVar;
            kotlin.jvm.internal.l.g(artistVideosQueryResult, "artistVideosQueryResult");
            String unused = LibraryDetailsViewModel.TAG;
            artistVideosQueryResult.toString();
            int itemCount = artistVideosQueryResult.getItemCount();
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            com.apple.android.medialibrary.results.l lVar2 = this.f43694d;
            a aVar = this.f43693c;
            if (itemCount != 0) {
                String unused2 = LibraryDetailsViewModel.TAG;
                artistVideosQueryResult.getItemCount();
                libraryDetailsViewModel.getPageTitle();
                libraryDetailsViewModel.createDataSourceWithMultipleSubsections(libraryDetailsViewModel.getPageTitle(), aVar.f43667a, aVar.f43668b, libraryDetailsViewModel.sectionToDetail, lVar2, artistVideosQueryResult);
                return;
            }
            String unused3 = LibraryDetailsViewModel.TAG;
            libraryDetailsViewModel.getPageTitle();
            artistVideosQueryResult.release();
            if (this.f43692b) {
                libraryDetailsViewModel.getArtistWithNoContentLiveData().postValue(Boolean.TRUE);
                return;
            }
            String pageTitle = libraryDetailsViewModel.getPageTitle();
            long j10 = aVar.f43667a;
            String str = aVar.f43668b;
            int i10 = libraryDetailsViewModel.sectionToDetail;
            kotlin.jvm.internal.l.d(lVar2);
            libraryDetailsViewModel.createDataSourceWithMultipleSubsections(pageTitle, j10, str, i10, lVar2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryDetailsViewModel.TAG;
            String unused2 = LibraryDetailsViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryDetailsViewModel.TAG;
            String unused2 = LibraryDetailsViewModel.TAG;
            Objects.toString(th2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n<T> implements Dh.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f43696b;

        public n(a aVar) {
            this.f43696b = aVar;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            LibraryDetailsViewModel.this.onAlbumSubSectionQueryResult((com.apple.android.medialibrary.results.l) obj, this.f43696b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel", f = "LibraryDetailsViewModel.kt", l = {497}, m = "subscribeAndHandleQueryResult")
    public static final class o extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LibraryDetailsViewModel f43697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f43698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f43699c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f43701e;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f43699c = obj;
            this.f43701e |= Integer.MIN_VALUE;
            return LibraryDetailsViewModel.this.subscribeAndHandleQueryResult(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItem$1", f = "LibraryDetailsViewModel.kt", l = {1142}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43702a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f43704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f43705d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(long j10, String str, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f43704c = j10;
            this.f43705d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new p(this.f43704c, this.f43705d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String currentPlaybackId;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43702a;
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (libraryDetailsViewModel.isUpdateCurrentPlayingItemStateInProgress()) {
                    this.f43702a = 1;
                    if (libraryDetailsViewModel.awaitUpdateCurrentPlayingItemStateFinish(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (libraryDetailsViewModel.getCurrentPlaybackPersistentId() != 0 || ((currentPlaybackId = libraryDetailsViewModel.getCurrentPlaybackId()) != null && currentPlaybackId.length() != 0)) {
                p120f9.b bVar = libraryDetailsViewModel.dataSource;
                Integer num = bVar != null ? new Integer(bVar.p(libraryDetailsViewModel.getCurrentPlaybackPersistentId(), libraryDetailsViewModel.getCurrentPlaybackId())) : null;
                if (num != null) {
                    libraryDetailsViewModel.updateAdapterAtPos(num.intValue(), false);
                }
            }
            p120f9.b bVar2 = libraryDetailsViewModel.dataSource;
            if (bVar2 != null) {
                bVar2.f58011H = this.f43704c;
            }
            p120f9.b bVar3 = libraryDetailsViewModel.dataSource;
            if (bVar3 != null) {
                bVar3.f58012L = this.f43705d;
            }
            libraryDetailsViewModel.updateCurrentPlayingItemState(true);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItemState$1", f = "LibraryDetailsViewModel.kt", l = {1173}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43706a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f43708c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z10, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f43708c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new q(this.f43708c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43706a;
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                if (libraryDetailsViewModel.isUpdateCurrentPlayingItemInProgress()) {
                    this.f43706a = 1;
                    if (libraryDetailsViewModel.awaitUpdateCurrentPlayingItemFinish(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p120f9.b bVar = libraryDetailsViewModel.dataSource;
            long j10 = bVar != null ? bVar.f58011H : 0L;
            p120f9.b bVar2 = libraryDetailsViewModel.dataSource;
            String str = bVar2 != null ? bVar2.f58012L : null;
            p120f9.b bVar3 = libraryDetailsViewModel.dataSource;
            Integer num = bVar3 != null ? new Integer(bVar3.p(j10, str)) : null;
            String unused = LibraryDetailsViewModel.TAG;
            p120f9.b bVar4 = libraryDetailsViewModel.dataSource;
            boolean z10 = this.f43708c;
            if (bVar4 != null) {
                bVar4.f58013M = z10;
            }
            if (num != null) {
                libraryDetailsViewModel.updateAdapterAtPos(num.intValue(), z10);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends Sh.a<UpdateLibraryEvent> {
        public r() {
        }

        @Override // p522zh.k
        public final void b() {
            String unused = LibraryDetailsViewModel.TAG;
        }

        @Override // p522zh.k
        public final void c(Object obj) {
            UpdateLibraryEvent updateLibraryEvent = (UpdateLibraryEvent) obj;
            kotlin.jvm.internal.l.g(updateLibraryEvent, "updateLibraryEvent");
            LibraryDetailsViewModel.this.onUpdateLibraryEvent(updateLibraryEvent);
        }

        @Override // p522zh.k
        public final void onError(Throwable e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            String unused = LibraryDetailsViewModel.TAG;
            e10.toString();
        }
    }

    public LibraryDetailsViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c cVar) {
        super(aVar, aVar2, libraryViewModel, cVar);
        this.compositeDisposable = new Ah.a();
        this.downloadsSvQueryResultVersionNumber = -1;
        this.fastScrollerVisibleLiveData = new MutableLiveData<>();
        this.isRefreshingLiveData = new MutableLiveData<>();
        this.refreshLayoutEnabledLiveData = new MutableLiveData<>();
        this.errorPageButtonVisible = new MutableLiveData<>();
        this.disableArtistDetailPageHeaderLiveData = new MutableLiveData<>();
        this.playlistsLoaderVisibleLiveData = new MutableLiveData<>();
        this.errorDescriptionVisible = new MutableLiveData<>();
        this.errorTitleLiveData = new MutableLiveData<>();
        this.errorDescriptionLiveData = new MutableLiveData<>();
        this.isErrorLayoutVisibleLiveData = new MutableLiveData<>();
        this.playlistLoaderTextLiveData = new MutableLiveData<>();
        this.playlistLoaderLiveData = new MutableLiveData<>();
        this.playlistErrorButtonLabelLiveData = new MutableLiveData<>();
        this.dismissFragmentLiveData = new MutableLiveData<>();
        this.artistWithNoContentLiveData = new MutableLiveData<>();
        this.invalidateOptionMenuLiveData = new MutableLiveData<>();
        this.libraryResponse = new MutableLiveData<>();
        this.isArtistFetchable = true;
        this.pageResultsLiveData = new MutableLiveData<>();
        this.reportedPlayingTrack = new AtomicReference<>(null);
        D.a aVar3 = D.a.f13561a;
        this.loadDataErrorHandler = new l(aVar3);
        this.updateCurrentPlayingItemErrorHandler = new m(aVar3);
        this.artistFetchableParams = H.t(new Pair("art[artists:url]", "c"), new Pair("omit[resource]", "autos"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitUpdateCurrentPlayingItemFinish(Continuation<? super Unit> continuation) {
        InterfaceC1721r0 interfaceC1721r0 = this.updateCurrentPlayingItemJob;
        if (interfaceC1721r0 == null) {
            return Unit.f62964a;
        }
        Object objL = interfaceC1721r0.L(continuation);
        return objL == p129fi.a.COROUTINE_SUSPENDED ? objL : Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitUpdateCurrentPlayingItemStateFinish(Continuation<? super Unit> continuation) {
        InterfaceC1721r0 interfaceC1721r0 = this.updateCurrentPlayingItemStateJob;
        if (interfaceC1721r0 == null) {
            return Unit.f62964a;
        }
        Object objL = interfaceC1721r0.L(continuation);
        return objL == p129fi.a.COROUTINE_SUSPENDED ? objL : Unit.f62964a;
    }

    private final p120f9.b createDataSource(com.apple.android.medialibrary.results.l svQueryResults, int type, String artistId, long artistPid, String pageTitle) {
        p120f9.b dVar;
        this.isHasMixedContentTypes = false;
        if (type != 26 && type != 27) {
            switch (type) {
                case 1:
                case 3:
                case 5:
                    dVar = new p120f9.d(getContext(), svQueryResults, !isAddMusicToPlaylistMode(), true, pageTitle, type);
                    break;
                case 2:
                    dVar = new p120f9.d(getContext(), svQueryResults, !isAddMusicToPlaylistMode(), false, pageTitle, type);
                    break;
                case 4:
                case 8:
                    dVar = new p120f9.b(getContext(), svQueryResults, this.pageTitle, type);
                    break;
                case 6:
                case 7:
                    dVar = new p120f9.d(getContext(), svQueryResults, false, true, pageTitle, type);
                    break;
                default:
                    dVar = null;
                    break;
            }
        } else {
            p120f9.f fVar = new p120f9.f(getContext(), svQueryResults, false, isAddMusicToPlaylistMode(), false, pageTitle, type);
            dVar = fVar;
            if (artistId != null) {
                dVar = fVar;
                if (artistId.length() > 0) {
                    dVar = fVar;
                    if (!"0".equals(artistId)) {
                        fVar.f58046e0 = pageTitle;
                        fVar.f58044c0 = artistPid;
                        fVar.f58045d0 = artistId;
                        dVar = fVar;
                    }
                }
            }
        }
        boolean z10 = getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC;
        if (type == 4 && !isAddMusicToPlaylistMode()) {
            LibrarySections librarySections = LibrarySections.PLAYLISTS;
        }
        if (!isAddMusicToPlaylistMode() && this.detailTypeSection != LibrarySections.MADEFORYOU && !z10 && dVar != null) {
            CollectionItemView collectionItemView = this.mostRecentlyEditedPlaylist;
            com.apple.android.medialibrary.results.l lVar = dVar.f58023c;
            if (lVar != null && lVar.getItemCount() > 0) {
                dVar.f58030k = collectionItemView;
            }
        }
        return dVar;
    }

    private final void createDataSourceForLinearContent(com.apple.android.medialibrary.results.l svQueryResults, String pageTitle, long artistPid, String artistId, int type) {
        updateStructureController(createDataSource(svQueryResults, type, artistId, artistPid, pageTitle), svQueryResults);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createDataSourceWithMultipleSubsections(String artistName, long artistPid, String artistId, int type, com.apple.android.medialibrary.results.l... svQueryResults) {
        p120f9.f fVar;
        int length = svQueryResults.length;
        if (svQueryResults.length < 2) {
            fVar = new p120f9.f(getContext(), svQueryResults[0], !isAddMusicToPlaylistMode(), true, true, this.pageTitle, type);
            this.isHasMixedContentTypes = false;
        } else {
            p120f9.c cVar = new p120f9.c(getContext(), !isAddMusicToPlaylistMode(), this.pageTitle, type, (com.apple.android.medialibrary.results.l[]) Arrays.copyOf(svQueryResults, svQueryResults.length));
            cVar.f58014Q = isAddMusicToPlaylistMode();
            this.isHasMixedContentTypes = true;
            fVar = cVar;
        }
        if (artistId != null && artistId.length() != 0 && !"0".equals(artistId) && this.isHasConnectivity) {
            fVar.f58046e0 = artistName;
            fVar.f58044c0 = artistPid;
            fVar.f58045d0 = artistId;
        }
        setupResults(svQueryResults[0]);
        invalidateStructureController(fVar);
    }

    private final void createSearchSession() {
        if (this.searchSession == null) {
            this.searchSession = MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(MediaApiRepositoryHolder.INSTANCE.getInstance(), MediaApiRepository.SearchSessionType.LIBRARY, c0.a(this), null, 4, null);
        }
    }

    private final void customizeErrorForPlaylist() {
        if (this.isDownloadedMusicMode) {
            this.errorTitleLiveData.postValue(getString(R.string.empty_downloads_error_title));
            this.errorDescriptionLiveData.postValue(getString(R.string.empty_downloads_error_desc));
        } else {
            this.errorTitleLiveData.postValue(getString(R.string.empty_playlists_error_title));
            this.errorDescriptionLiveData.postValue(getString(R.string.empty_playlists_error_desc));
        }
        if (isAddMusicToPlaylistMode() || this.isDownloadedMusicMode) {
            return;
        }
        this.playlistErrorButtonLabelLiveData.postValue(getString(R.string.new_playlist_button));
        this.errorPageButtonVisible.postValue(Boolean.TRUE);
    }

    private final void enableDisableFastScroller(boolean fastScrollerEnabled) {
        if (this.turnOffFastScroller) {
            this.isFastScrollerEnabled = false;
        } else {
            this.isFastScrollerEnabled = fastScrollerEnabled;
        }
    }

    private final LibraryState getCurrentLibraryState() {
        LibraryViewModel libraryViewModel = this.libraryViewModel;
        if (libraryViewModel != null) {
            return libraryViewModel.getCurrentLibraryState();
        }
        return null;
    }

    private final String getFilterOnSearchWithNoResultsErrorDescription() {
        LibrarySections librarySections = this.detailTypeSection;
        switch (librarySections == null ? -1 : c.f43669a[librarySections.ordinal()]) {
            case 1:
            case 2:
                return getString(R.string.library_section_playlists_filter_on_with_no_results);
            case 3:
                return getString(R.string.library_section_albums_filter_on_with_no_results);
            case 4:
                return getString(R.string.library_section_artists_filter_on_with_no_results);
            case 5:
                return getString(R.string.library_section_songs_filter_on_with_no_results);
            case 6:
                return getString(R.string.library_section_music_videos_filter_on_with_no_results);
            case 7:
            default:
                return "";
            case 8:
                return getString(R.string.library_section_compilations_filter_on_with_no_results);
        }
    }

    private final int getItemCount(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int contentType) {
        SearchResultsResponse.SearchSectionResultResponse seasons;
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse episode;
        List<MediaEntity> data2;
        SearchResultsResponse.SearchSectionResultResponse playlist;
        List<MediaEntity> data3;
        SearchResultsResponse.SearchSectionResultResponse song;
        List<MediaEntity> data4;
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse music_video;
        List<MediaEntity> data5;
        SearchResultsResponse.SearchSectionResultResponse album;
        List<MediaEntity> data6;
        SearchResultsResponse.SearchSectionResultResponse artist;
        List<MediaEntity> data7;
        SearchResultsResponse.SearchSectionResultResponse composer;
        List<MediaEntity> data8;
        SearchResultsResponse.SearchSectionResultResponse genre;
        List<MediaEntity> data9;
        if (mediaApiSearchResultsResponse == null) {
            return 0;
        }
        if (contentType == 26) {
            SearchResultsResponse results2 = mediaApiSearchResultsResponse.getResults();
            if (results2 == null || (seasons = results2.getSeasons()) == null || (data = seasons.getData()) == null) {
                return 40;
            }
            data.size();
            return 40;
        }
        if (contentType == 27) {
            SearchResultsResponse results3 = mediaApiSearchResultsResponse.getResults();
            if (results3 == null || (episode = results3.getEpisode()) == null || (data2 = episode.getData()) == null) {
                return 40;
            }
            data2.size();
            return 40;
        }
        if (contentType != 46) {
            switch (contentType) {
                case 1:
                    SearchResultsResponse results4 = mediaApiSearchResultsResponse.getResults();
                    if (results4 == null || (song = results4.getSong()) == null || (data4 = song.getData()) == null) {
                        return 40;
                    }
                    data4.size();
                    return 40;
                case 2:
                    if (!isAddMusicToPlaylistMode() || (results = mediaApiSearchResultsResponse.getResults()) == null || (music_video = results.getMusic_video()) == null || (data5 = music_video.getData()) == null) {
                        return 40;
                    }
                    data5.size();
                    return 40;
                case 3:
                case 5:
                    SearchResultsResponse results5 = mediaApiSearchResultsResponse.getResults();
                    if (results5 == null || (album = results5.getAlbum()) == null || (data6 = album.getData()) == null) {
                        return 40;
                    }
                    data6.size();
                    return 40;
                case 4:
                    break;
                case 6:
                    SearchResultsResponse results6 = mediaApiSearchResultsResponse.getResults();
                    if (results6 == null || (artist = results6.getArtist()) == null || (data7 = artist.getData()) == null) {
                        return 40;
                    }
                    data7.size();
                    return 40;
                case 7:
                    SearchResultsResponse results7 = mediaApiSearchResultsResponse.getResults();
                    if (results7 == null || (composer = results7.getComposer()) == null || (data8 = composer.getData()) == null) {
                        return 40;
                    }
                    data8.size();
                    return 40;
                case 8:
                    SearchResultsResponse results8 = mediaApiSearchResultsResponse.getResults();
                    if (results8 == null || (genre = results8.getGenre()) == null || (data9 = genre.getData()) == null) {
                        return 40;
                    }
                    data9.size();
                    return 40;
                default:
                    return 40;
            }
        }
        SearchResultsResponse results9 = mediaApiSearchResultsResponse.getResults();
        if (results9 == null || (playlist = results9.getPlaylist()) == null || (data3 = playlist.getData()) == null) {
            return 40;
        }
        data3.size();
        return 40;
    }

    private final List<MediaEntity> getLibrarySection(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int contentType) {
        SearchResultsResponse.SearchSectionResultResponse episode;
        SearchResultsResponse.SearchSectionResultResponse playlist;
        SearchResultsResponse.SearchSectionResultResponse song;
        SearchResultsResponse.SearchSectionResultResponse music_video;
        SearchResultsResponse.SearchSectionResultResponse album;
        SearchResultsResponse.SearchSectionResultResponse music_video2;
        SearchResultsResponse.SearchSectionResultResponse album2;
        SearchResultsResponse.SearchSectionResultResponse album3;
        SearchResultsResponse.SearchSectionResultResponse artist;
        SearchResultsResponse.SearchSectionResultResponse composer;
        SearchResultsResponse.SearchSectionResultResponse genre;
        if (mediaApiSearchResultsResponse == null) {
            return null;
        }
        if (contentType == 27) {
            SearchResultsResponse results = mediaApiSearchResultsResponse.getResults();
            if (results == null || (episode = results.getEpisode()) == null) {
                return null;
            }
            return episode.getData();
        }
        if (contentType != 46) {
            switch (contentType) {
                case 1:
                    SearchResultsResponse results2 = mediaApiSearchResultsResponse.getResults();
                    if (results2 == null || (song = results2.getSong()) == null) {
                        return null;
                    }
                    return song.getData();
                case 2:
                    SearchResultsResponse results3 = mediaApiSearchResultsResponse.getResults();
                    if (results3 == null || (music_video = results3.getMusic_video()) == null) {
                        return null;
                    }
                    return music_video.getData();
                case 3:
                    if (!this.isShowAlbumsListForContentType) {
                        SearchResultsResponse results4 = mediaApiSearchResultsResponse.getResults();
                        if (results4 == null || (album = results4.getAlbum()) == null) {
                            return null;
                        }
                        return album.getData();
                    }
                    SearchResultsResponse results5 = mediaApiSearchResultsResponse.getResults();
                    List<MediaEntity> data = (results5 == null || (album2 = results5.getAlbum()) == null) ? null : album2.getData();
                    if (data != null) {
                        return data;
                    }
                    SearchResultsResponse results6 = mediaApiSearchResultsResponse.getResults();
                    if (results6 == null || (music_video2 = results6.getMusic_video()) == null) {
                        return null;
                    }
                    return music_video2.getData();
                case 4:
                    break;
                case 5:
                    SearchResultsResponse results7 = mediaApiSearchResultsResponse.getResults();
                    if (results7 == null || (album3 = results7.getAlbum()) == null) {
                        return null;
                    }
                    return album3.getData();
                case 6:
                    SearchResultsResponse results8 = mediaApiSearchResultsResponse.getResults();
                    if (results8 == null || (artist = results8.getArtist()) == null) {
                        return null;
                    }
                    return artist.getData();
                case 7:
                    SearchResultsResponse results9 = mediaApiSearchResultsResponse.getResults();
                    if (results9 == null || (composer = results9.getComposer()) == null) {
                        return null;
                    }
                    return composer.getData();
                case 8:
                    SearchResultsResponse results10 = mediaApiSearchResultsResponse.getResults();
                    if (results10 == null || (genre = results10.getGenre()) == null) {
                        return null;
                    }
                    return genre.getData();
                default:
                    return null;
            }
        }
        SearchResultsResponse results11 = mediaApiSearchResultsResponse.getResults();
        if (results11 == null || (playlist = results11.getPlaylist()) == null) {
            return null;
        }
        return playlist.getData();
    }

    private final p522zh.m<SVMediaError> getReinitializeInstanceSingle() {
        String str = TAG;
        Objects.toString(com.apple.android.medialibrary.library.a.d0());
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return p522zh.m.e(new Throwable(A.c.d(str, " : reinitializeInstanceSingle: MediaLibrary is null")));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).c0(AppleMusicApplication.a.a());
    }

    private final N6.g.a getSearchDownloadState(N6.g libraryQueryParams) {
        N6.g.a downloadState;
        if (!(libraryQueryParams instanceof N6.a)) {
            return (libraryQueryParams == null || (downloadState = libraryQueryParams.getDownloadState()) == null) ? N6.g.a.None : downloadState;
        }
        N6.g.a aVar = ((N6.a) libraryQueryParams).f13133r;
        kotlin.jvm.internal.l.d(aVar);
        return aVar;
    }

    private final N6.g getSearchMediaParams() {
        N6.f.a aVar = new N6.f.a();
        aVar.b(N6.g.c.MediaTypeMovie);
        aVar.b(N6.g.c.MediaTypeTVShow);
        aVar.b(N6.g.c.MediaTypeMusicVideo);
        LibrarySections librarySections = this.detailTypeSection;
        LibrarySections librarySections2 = LibrarySections.SONGS;
        if (librarySections == librarySections2) {
            aVar.f13176a = LibraryQueryHelper.getLibrarySectionSortDescriptor(librarySections2);
        } else if (librarySections == LibrarySections.COMPILATIONS) {
            N6.f.b collectionType = N6.f.b.CollectionTypeCompilation;
            kotlin.jvm.internal.l.g(collectionType, "collectionType");
            aVar.f13157o = collectionType;
        }
        return new N6.f(aVar);
    }

    private final String getSearchWordFilter() {
        return this.searchWordFilter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a getSubSectionAttributes() {
        int i10 = this.sectionToDetail;
        if (i10 == 6) {
            a aVar = new a();
            aVar.f43667a = this.pidToDetail;
            aVar.f43668b = this.librarySearchAdamId;
            return aVar;
        }
        if (i10 == 7) {
            return new a();
        }
        if (i10 == 8) {
            return new a();
        }
        if (i10 == 26) {
            a aVar2 = new a();
            aVar2.f43667a = this.pidToDetail;
            aVar2.f43668b = this.librarySearchAdamId;
            return aVar2;
        }
        if (i10 != 33) {
            return null;
        }
        a aVar3 = new a();
        aVar3.f43667a = this.pidToDetail;
        aVar3.f43668b = this.librarySearchAdamId;
        return aVar3;
    }

    private final Sh.a<UpdateLibraryEvent> getUpdateLibraryObserver() {
        r rVar = new r();
        this.compositeDisposable.c(rVar);
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressLoader() {
        this.playlistsLoaderVisibleLiveData.postValue(Boolean.FALSE);
    }

    private final void invalidateStructureController(p120f9.b dataSource) {
        updateDataSourceCurrentPlayingItem(dataSource);
        if (this.libraryResponse.getValue() != null) {
            T0<p120f9.b> value = this.libraryResponse.getValue();
            if ((value != null ? value.f40704c : null) != dataSource) {
                T0<p120f9.b> value2 = this.libraryResponse.getValue();
                this.previousDataSource = value2 != null ? value2.f40704c : null;
                this.dataSource = dataSource;
            }
        } else {
            this.dataSource = dataSource;
        }
        Thread.currentThread().getName();
        this.libraryResponse.postValue(new T0<>(U0.SUCCESS, dataSource, null));
        this.artistWithNoContentLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isArtistFetchable(MediaApiResponse artistResponseResult) {
        MediaEntity[] data;
        MediaEntity[] data2;
        Error[] errors;
        Error error;
        Integer status;
        if (artistResponseResult != null && (errors = artistResponseResult.getErrors()) != null && (error = (Error) p042bi.n.S(errors)) != null && (status = error.getStatus()) != null && status.intValue() == 404) {
            return false;
        }
        MediaEntity mediaEntity = (artistResponseResult == null || (data2 = artistResponseResult.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data2);
        if (mediaEntity != null) {
            mediaEntity.getTitle();
        }
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        if (artistResponseResult != null && (data = artistResponseResult.getData()) != null) {
            if (!(data.length == 0)) {
                return true;
            }
        }
        return false;
    }

    private final void isLibraryArtistFetchable() {
        InterfaceC1721r0 interfaceC1721r0;
        if (kotlin.jvm.internal.l.c(this.pageTitle, VARIOUS_ARTIST)) {
            InterfaceC1721r0 interfaceC1721r1 = this.isArtistFetchableJob;
            if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.isArtistFetchableJob) != null) {
                interfaceC1721r0.a(null);
            }
            this.isArtistFetchableJob = C1699g.c(c0.a(this), null, null, new e(null), 3);
        }
    }

    private final boolean isLibraryDownloadedMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUpdateCurrentPlayingItemInProgress() {
        InterfaceC1721r0 interfaceC1721r0 = this.updateCurrentPlayingItemJob;
        return interfaceC1721r0 != null && interfaceC1721r0.isActive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUpdateCurrentPlayingItemStateInProgress() {
        InterfaceC1721r0 interfaceC1721r0 = this.updateCurrentPlayingItemStateJob;
        return interfaceC1721r0 != null && interfaceC1721r0.isActive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAlbumSubSectionQueryResult(com.apple.android.medialibrary.results.l svQueryResults, a attributesBuilder) {
        this.isLoadInProgress = false;
        boolean z10 = svQueryResults == null || svQueryResults.getItemCount() == 0;
        long j10 = attributesBuilder.f43667a;
        if (z10) {
            if (svQueryResults != null) {
                svQueryResults.release();
            }
            int i10 = this.sectionToDetail;
            if (i10 != 6 && i10 != 26) {
                return;
            }
            isArtistDetailPage();
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.valueOf(true ^ isArtistDetailPage()));
        } else {
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
        }
        this.fastScrollerVisibleLiveData.postValue(Boolean.FALSE);
        int i11 = this.sectionToDetail;
        if (i11 == 6) {
            showCombinedResultForArtist(svQueryResults, attributesBuilder, z10);
            return;
        }
        if (i11 == 8) {
            createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f43667a, attributesBuilder.f43668b, i11, svQueryResults);
            setupIndexListView(svQueryResults != null ? svQueryResults.getItemCount() : 0);
        } else if (i11 == 26) {
            createDataSourceForLinearContent(svQueryResults, this.seeMoreTitle, attributesBuilder.f43667a, attributesBuilder.f43668b, 27);
        } else if (i11 != 33) {
            createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f43667a, attributesBuilder.f43668b, i11, svQueryResults);
        } else {
            createDataSourceForLinearContent(svQueryResults, this.seeMoreTitle, attributesBuilder.f43667a, attributesBuilder.f43668b, 26);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object onQueryResult(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int i10, Continuation<? super Unit> continuation) {
        g gVar;
        LibraryDetailsViewModel libraryDetailsViewModel;
        List<MediaEntity> list;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i11 = gVar.f43681d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gVar.f43681d = i11 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        g gVar2 = gVar;
        Object objM = gVar2.f43679b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = gVar2.f43681d;
        boolean z10 = false;
        if (i12 == 0) {
            p020ai.r.b(objM);
            this.turnOffFastScroller = shouldTurnOffFastScroller(i10);
            updateStructureController$default(this, mediaApiSearchResultsResponse, i10, (String) null, 0L, (String) null, 28, (Object) null);
            p120f9.b bVar = this.dataSource;
            if (bVar != null && (list = bVar.f58025e) != null) {
                new Integer(list.size());
            }
            if (isTopLibrarySection()) {
                p120f9.b bVar2 = this.dataSource;
                List<MediaEntity> list2 = bVar2 != null ? bVar2.f58025e : null;
                if (list2 == null || list2.isEmpty()) {
                    LibrarySections librarySections = this.detailTypeSection;
                    if (librarySections != null) {
                        Y y10 = Y.f60604a;
                        gVar2.f43678a = this;
                        gVar2.f43681d = 1;
                        objM = y10.m(librarySections, gVar2);
                        if (objM == aVar) {
                            return aVar;
                        }
                        libraryDetailsViewModel = this;
                    } else {
                        libraryDetailsViewModel = this;
                    }
                    if (z10) {
                        libraryDetailsViewModel.showError(6);
                    }
                    return Unit.f62964a;
                }
                libraryDetailsViewModel.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
                return Unit.f62964a;
            }
            libraryDetailsViewModel = this;
            libraryDetailsViewModel.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
            return Unit.f62964a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        libraryDetailsViewModel = gVar2.f43678a;
        p020ai.r.b(objM);
        if (((Boolean) objM).booleanValue()) {
            z10 = true;
        }
        if (z10) {
            libraryDetailsViewModel.showError(6);
        } else {
            libraryDetailsViewModel.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
        }
        return Unit.f62964a;
    }

    private final void queryArtistForFavoriteStatusById() {
        C1699g.c(c0.a(this), null, null, new h(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistFavoriteStatusDetailPage() {
        Artist artist = new Artist();
        artist.setId(this.librarySearchAdamId);
        artist.setType(Type.ARTISTS.getType());
        artist.setPersistentId(this.pidToDetail);
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new N6.b(new N6.b.a())).withSources(L.q(2)).withQueryOnlyEntityMetadata(true).withQueryResults(true);
        return builderForEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistFetchableDetailPage() {
        Artist artist = new Artist();
        artist.setId(this.librarySearchAdamId);
        artist.setType(Type.ARTISTS.getType());
        artist.setPersistentId(this.pidToDetail);
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new N6.b(new N6.b.a())).withUrlQueryParams(this.artistFetchableParams).withSources(L.q(1)).ignoreCache(false).withQueryResults(false);
        return builderForEntity;
    }

    private final void registerLibrarySectionSearchResultsListener() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.librarySectionSearchResultsJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.librarySectionSearchResultsJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.librarySectionSearchResultsJob = C1699g.c(c0.a(this), null, null, new i(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reinitializeLibrary$lambda$10(LibraryDetailsViewModel libraryDetailsViewModel, Throwable th2) {
        libraryDetailsViewModel.hideProgressLoader();
        libraryDetailsViewModel.showError(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reinitializeLibrary$lambda$9(LibraryDetailsViewModel libraryDetailsViewModel, SVMediaError initializeError) {
        kotlin.jvm.internal.l.g(initializeError, "initializeError");
        libraryDetailsViewModel.hideProgressLoader();
        if (initializeError.code() != SVMediaError.a.NoError) {
            Objects.toString(initializeError.code());
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
            com.apple.android.medialibrary.results.h hVar = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37792v : null;
            if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || hVar == null) {
                return;
            }
            if (hVar.f37822a == com.apple.android.medialibrary.results.h.a.InitialLoadContainersFailed) {
                libraryDetailsViewModel.showError(4);
            }
        }
    }

    private final void setupAlbumsDetailsPageForType() {
        p522zh.m<com.apple.android.medialibrary.results.l> artistAlbums;
        int i10 = this.sectionToDetail;
        if (i10 == 6) {
            this.pageContentType = 3;
            LibraryQueryHelper libraryQueryHelper = this.queryHelper;
            artistAlbums = libraryQueryHelper != null ? libraryQueryHelper.getArtistAlbums(this.pidToDetail) : null;
            a aVar = new a();
            aVar.f43667a = this.pidToDetail;
            aVar.f43668b = this.librarySearchAdamId;
            subscribeAndHandleAlbumSubsectionQueryResult(artistAlbums, aVar);
            return;
        }
        if (i10 == 7) {
            this.pageContentType = 3;
            LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
            subscribeAndHandleAlbumSubsectionQueryResult(libraryQueryHelper2 != null ? libraryQueryHelper2.getComposerAlbums(this.pidToDetail) : null, new a());
            return;
        }
        if (i10 == 8) {
            this.pageContentType = 3;
            LibraryQueryHelper libraryQueryHelper3 = this.queryHelper;
            subscribeAndHandleAlbumSubsectionQueryResult(libraryQueryHelper3 != null ? libraryQueryHelper3.getGenreAlbums(this.pidToDetail) : null, new a());
            return;
        }
        if (i10 == 26) {
            this.pageContentType = 27;
            LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
            artistAlbums = libraryQueryHelper4 != null ? libraryQueryHelper4.getSeasonEpisodes(this.pidToDetail) : null;
            a aVar2 = new a();
            aVar2.f43667a = this.pidToDetail;
            aVar2.f43668b = this.librarySearchAdamId;
            subscribeAndHandleAlbumSubsectionQueryResult(artistAlbums, aVar2);
            return;
        }
        if (i10 != 33) {
            return;
        }
        this.pageContentType = 26;
        LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
        artistAlbums = libraryQueryHelper5 != null ? libraryQueryHelper5.getShowSeasons(this.pidToDetail) : null;
        a aVar3 = new a();
        aVar3.f43667a = this.pidToDetail;
        aVar3.f43668b = this.librarySearchAdamId;
        subscribeAndHandleAlbumSubsectionQueryResult(artistAlbums, aVar3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    private final void setupAlbumsDetailsPageForTypeWithSearchFilter() {
        M6.d dVarH;
        M6.d dVar;
        String str;
        MediaApiSearchSession mediaApiSearchSession;
        int i10 = this.sectionToDetail;
        N6.g artistAlbumsParams = null;
        if (i10 != 6) {
            if (i10 == 7) {
                this.pageContentType = 3;
                dVar = new M6.d(MediaLibrary.e.EntityTypeComposer, M6.d.b.ID_TYPE_PID, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper = this.queryHelper;
                if (libraryQueryHelper != null) {
                    artistAlbumsParams = libraryQueryHelper.getComposerAlbumsParams();
                }
            } else if (i10 == 8) {
                this.pageContentType = 3;
                dVar = new M6.d(MediaLibrary.e.EntityTypeGenre, M6.d.b.ID_TYPE_PID, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
                if (libraryQueryHelper2 != null) {
                    artistAlbumsParams = libraryQueryHelper2.getGenreAlbumsParams();
                }
            } else if (i10 == 26) {
                this.pageContentType = 27;
                dVar = new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper3 = this.queryHelper;
                if (libraryQueryHelper3 != null) {
                    artistAlbumsParams = libraryQueryHelper3.getSeasonEpisodesParams();
                }
            } else if (i10 != 33) {
                dVar = null;
            } else {
                this.pageContentType = 26;
                dVarH = F9.o.h(33, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
                if (libraryQueryHelper4 != null) {
                    artistAlbumsParams = libraryQueryHelper4.getShowSeasonsParams();
                }
            }
            Objects.toString(artistAlbumsParams);
            Objects.toString(dVar);
            if (artistAlbumsParams != null) {
                N6.g searchMediaParams = getSearchMediaParams();
                searchMediaParams.b(getSearchDownloadState(artistAlbumsParams));
                searchMediaParams.h(dVar);
                str = this.searchWordFilter;
                if (str != null || (mediaApiSearchSession = this.searchSession) == null) {
                }
                mediaApiSearchSession.searchLibrary(str, searchMediaParams, MediaLibrary.e.EntityTypeAlbum);
                return;
            }
        }
        this.pageContentType = 3;
        dVarH = F9.o.h(6, this.pidToDetail);
        LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
        if (libraryQueryHelper5 != null) {
            artistAlbumsParams = libraryQueryHelper5.getArtistAlbumsParams();
        }
        dVar = dVarH;
        Objects.toString(artistAlbumsParams);
        Objects.toString(dVar);
        if (artistAlbumsParams != null) {
            N6.g searchMediaParams2 = getSearchMediaParams();
            searchMediaParams2.b(getSearchDownloadState(artistAlbumsParams));
            searchMediaParams2.h(dVar);
            str = this.searchWordFilter;
            if (str != null) {
            }
        }
    }

    private final int setupDetailPage(LibrarySections detailTypeSection) {
        switch (c.f43669a[detailTypeSection.ordinal()]) {
            case 1:
            case 2:
                return 4;
            case 3:
                return 3;
            case 4:
                return 6;
            case 5:
                return 1;
            case 6:
                return 2;
            case 7:
                return 8;
            case 8:
                return 5;
            case 9:
                return 7;
            default:
                return 0;
        }
    }

    private final void setupDetailPageWithSearchFilter() {
        MediaApiSearchSession mediaApiSearchSession;
        if (this.isShowAlbumsListForContentType) {
            setupAlbumsDetailsPageForTypeWithSearchFilter();
            return;
        }
        MediaLibrary.e eVar = MediaLibrary.e.EntityTypeUnknown;
        LibrarySections librarySections = this.detailTypeSection;
        N6.g libraryMadeForYouParams = null;
        switch (librarySections == null ? -1 : c.f43669a[librarySections.ordinal()]) {
            case 1:
                LibraryQueryHelper libraryQueryHelper = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper != null ? libraryQueryHelper.getLibraryMadeForYouParams(this.parentPidForNewPlaylists, null) : null;
                eVar = MediaLibrary.e.EntityTypeContainer;
                break;
            case 2:
                if (this.isAddItemToPlaylistMode) {
                    LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
                    if (libraryQueryHelper2 != null) {
                        libraryMadeForYouParams = libraryQueryHelper2.getLibraryPlaylistsParams(this.parentPidForNewPlaylists, Bd.c.l(N6.i.b.USER_CREATED_PLAYLISTS));
                    }
                } else {
                    LibraryQueryHelper libraryQueryHelper3 = this.queryHelper;
                    if (libraryQueryHelper3 != null) {
                        libraryMadeForYouParams = libraryQueryHelper3.getLibraryPlaylistsParams(this.parentPidForNewPlaylists, Bd.c.l(null), isAddMusicToPlaylistMode());
                    }
                }
                eVar = MediaLibrary.e.EntityTypeContainer;
                break;
            case 3:
                LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper4 != null ? libraryQueryHelper4.getLibraryAlbumsParams() : null;
                eVar = MediaLibrary.e.EntityTypeAlbum;
                break;
            case 4:
                LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper5 != null ? libraryQueryHelper5.getLibraryArtistsParams() : null;
                eVar = MediaLibrary.e.EntityTypeAlbumArtist;
                break;
            case 5:
                LibraryQueryHelper libraryQueryHelper6 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper6 != null ? libraryQueryHelper6.getLibrarySongsParams() : null;
                eVar = MediaLibrary.e.EntityTypeTrack;
                break;
            case 6:
                LibraryQueryHelper libraryQueryHelper7 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper7 != null ? libraryQueryHelper7.getLibraryMusicVideosParams() : null;
                eVar = MediaLibrary.e.EntityTypeTrack;
                break;
            case 7:
                LibraryQueryHelper libraryQueryHelper8 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper8 != null ? libraryQueryHelper8.getLibraryGenresParams() : null;
                eVar = MediaLibrary.e.EntityTypeGenre;
                break;
            case 8:
                LibraryQueryHelper libraryQueryHelper9 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper9 != null ? libraryQueryHelper9.getLibraryCompilationsParams() : null;
                eVar = MediaLibrary.e.EntityTypeAlbum;
                break;
            case 9:
                LibraryQueryHelper libraryQueryHelper10 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper10 != null ? libraryQueryHelper10.getLibraryComposersParams() : null;
                eVar = MediaLibrary.e.EntityTypeComposer;
                break;
            default:
                Objects.toString(this.detailTypeSection);
                break;
        }
        if (libraryMadeForYouParams != null) {
            N6.g searchMediaParams = getSearchMediaParams();
            LibrarySections librarySections2 = this.detailTypeSection;
            int i10 = librarySections2 != null ? c.f43669a[librarySections2.ordinal()] : -1;
            if (i10 == 1 || i10 == 2 || i10 == 6) {
                searchMediaParams = libraryMadeForYouParams;
            }
            searchMediaParams.b(getSearchDownloadState(libraryMadeForYouParams));
            searchMediaParams.c(libraryMadeForYouParams.e());
            String str = this.searchWordFilter;
            if (str == null || (mediaApiSearchSession = this.searchSession) == null) {
                return;
            }
            mediaApiSearchSession.searchLibrary(str, searchMediaParams, eVar);
        }
    }

    private final void setupIndexListView(int count) {
        if (count >= 50) {
            enableDisableFastScroller(true);
        } else {
            enableDisableFastScroller(false);
        }
    }

    private final void setupResults(com.apple.android.medialibrary.results.l svQueryResults) {
        if (svQueryResults != null) {
            svQueryResults.addObserver(new com.apple.android.music.medialibrary.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldLoadData() {
        String str = this.searchWordFilter;
        if ((str != null && !A.Q(str)) || this.forceReloadData) {
            this.forceReloadData = false;
            return true;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        int iQ0 = mediaLibraryD0 != null ? (int) ((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0() : -1;
        if (iQ0 != -1) {
            int i10 = this.svQueryResultVersionNumber;
            boolean z10 = (i10 == 0 || i10 == iQ0) ? false : true;
            boolean z11 = i10 == 0;
            if (!this.isLoadInProgress && ((z11 || z10) && this.detailTypeSection != null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean shouldTurnOffFastScroller(int type) {
        return type == 2 || type == 4 || type == 8 || type == 26;
    }

    private final void showCombinedResultForArtist(com.apple.android.medialibrary.results.l artistAlbumQueryResults, a attributesBuilder, boolean emptyResults) {
        LibraryQueryHelper libraryQueryHelper = this.queryHelper;
        p522zh.m<com.apple.android.medialibrary.results.l> musicVideosForArtist = libraryQueryHelper != null ? libraryQueryHelper.getMusicVideosForArtist(attributesBuilder.f43667a, true) : null;
        Hh.f fVarJ = musicVideosForArtist != null ? musicVideosForArtist.i(p502yh.a.a()).j(new k(emptyResults, attributesBuilder, artistAlbumQueryResults), new D0().a()) : null;
        if (fVarJ != null) {
            this.compositeDisposable.c(fVarJ);
        }
    }

    private final void showContent() {
        boolean z10 = this.isDownloadedMusicMode;
        this.isDisableNonOfflineContent = z10 || !this.isHasConnectivity;
        LibraryQueryHelper libraryQueryHelper = new LibraryQueryHelper(z10);
        this.queryHelper = libraryQueryHelper;
        libraryQueryHelper.setCurrentLibraryState(getCurrentLibraryState());
        loadData();
        setRefreshLayoutState();
    }

    private final void showProgressLoader(String text) {
        this.playlistLoaderLiveData.postValue(Boolean.TRUE);
        this.playlistLoaderTextLiveData.postValue(text);
    }

    private final void subscribeAndHandleAlbumSubsectionQueryResult(p522zh.m<com.apple.android.medialibrary.results.l> queryResult, a attributesBuilder) {
        Hh.f fVarJ = queryResult != null ? new Mh.e(queryResult.i(p502yh.a.a()), new D0().a()).j(new n(attributesBuilder), Fh.a.f4432e) : null;
        if (fVarJ != null) {
            this.compositeDisposable.c(fVarJ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object subscribeAndHandleQueryResult(p522zh.m<com.apple.android.medialibrary.results.l> mVar, int i10, Continuation<? super Unit> continuation) throws Exception {
        o oVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i11 = oVar.f43701e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                oVar.f43701e = i11 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        Object objA = oVar.f43699c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = oVar.f43701e;
        if (i12 == 0) {
            p020ai.r.b(objA);
            if (mVar != null) {
                oVar.f43697a = this;
                oVar.f43698b = i10;
                oVar.f43701e = 1;
                objA = P0.a(mVar, oVar);
                if (objA == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i10 = oVar.f43698b;
        this = oVar.f43697a;
        p020ai.r.b(objA);
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objA;
        lVar.getItemCount();
        this.onQueryResult(lVar, i10);
        return Unit.f62964a;
    }

    private final void updateDataSourceCurrentPlayingItem(p120f9.b dataSource) {
        Pair<Long, String> pair = this.reportedPlayingTrack.get();
        if (pair == null) {
            pair = new Pair<>(Long.valueOf(getCurrentPlaybackPersistentId()), getCurrentPlaybackId());
        }
        long jLongValue = pair.component1().longValue();
        String strComponent2 = pair.component2();
        if (dataSource != null) {
            dataSource.f58011H = jLongValue;
        }
        if (dataSource != null) {
            dataSource.f58012L = strComponent2;
        }
        if (dataSource != null) {
            boolean z10 = true;
            if (getCurrentPlaybackState() != 1 && getCurrentPlaybackState() != 0) {
                z10 = false;
            }
            dataSource.f58013M = z10;
        }
    }

    private final void updateStructureController(com.apple.android.medialibrary.results.l svQueryResults, int type, String artistId, long artistPid, String pageTitle) {
        updateStructureController(createDataSource(svQueryResults, type, artistId, artistPid, pageTitle), svQueryResults);
        this.svQueryResultVersionNumber = svQueryResults != null ? svQueryResults.l() : 0;
        this.downloadsSvQueryResultVersionNumber = svQueryResults != null ? svQueryResults.k() : 0;
    }

    public static /* synthetic */ void updateStructureController$default(LibraryDetailsViewModel libraryDetailsViewModel, com.apple.android.medialibrary.results.l lVar, int i10, String str, long j10, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            j10 = 0;
        }
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        libraryDetailsViewModel.updateStructureController(lVar, i10, str, j10, str2);
    }

    public final void favoriteArtist() {
        LibraryAttributes libraryAttributes;
        MediaEntity mediaEntity = this.detailPageArtist;
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
        if (collectionItemView != null) {
            F9.o.v((BaseContentItem) collectionItemView, MediaLibrary.f.a(2), 2, true);
            MediaEntity mediaEntity2 = this.detailPageArtist;
            if (mediaEntity2 != null && (libraryAttributes = mediaEntity2.getLibraryAttributes()) != null) {
                libraryAttributes.setLikeState(2);
            }
            invalidateOptionsMenu();
        }
    }

    public final int getAdapterPosition() {
        return this.adapterPosition;
    }

    public final MutableLiveData<Boolean> getArtistWithNoContentLiveData() {
        return this.artistWithNoContentLiveData;
    }

    public final int getArtworkBgColor() {
        return this.artworkBgColor;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    public final MediaEntity getDetailPageArtist() {
        return this.detailPageArtist;
    }

    public final MutableLiveData<Boolean> getDisableArtistDetailPageHeaderLiveData() {
        return this.disableArtistDetailPageHeaderLiveData;
    }

    public final MutableLiveData<Boolean> getDismissFragmentLiveData() {
        return this.dismissFragmentLiveData;
    }

    public final int getDownloadsSvQueryResultVersionNumber() {
        return this.downloadsSvQueryResultVersionNumber;
    }

    public final MutableLiveData<String> getErrorDescriptionLiveData() {
        return this.errorDescriptionLiveData;
    }

    public final MutableLiveData<Boolean> getErrorPageButtonVisible() {
        return this.errorPageButtonVisible;
    }

    public final MutableLiveData<String> getErrorTitleLiveData() {
        return this.errorTitleLiveData;
    }

    public final MutableLiveData<Boolean> getFastScrollerVisibleLiveData() {
        return this.fastScrollerVisibleLiveData;
    }

    public final F9.a getFilterByEntity() {
        return this.filterByEntity;
    }

    public final boolean getForceReloadData() {
        return this.forceReloadData;
    }

    public final int getIndex(long persistentID) {
        com.apple.android.medialibrary.results.l lVar = this.songsSearchQueryResultsIndices;
        if (lVar == null || lVar == null) {
            return -1;
        }
        return lVar.c(persistentID);
    }

    public final MutableLiveData<Integer> getInvalidateOptionMenuLiveData() {
        return this.invalidateOptionMenuLiveData;
    }

    public final MutableLiveData<T0<p120f9.b>> getLibraryResponse() {
        return this.libraryResponse;
    }

    public final String getLibrarySearchAdamId() {
        return this.librarySearchAdamId;
    }

    public final int getPageContentType() {
        return this.pageContentType;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final N6.g getParams() {
        this.queryHelper = new LibraryQueryHelper(false);
        N6.i.a aVar = new N6.i.a();
        LibraryQueryHelper libraryQueryHelper = this.queryHelper;
        if (libraryQueryHelper != null) {
            libraryQueryHelper.setOfflineFilterParam(aVar);
        }
        if (this.isDownloadedMusicMode) {
            aVar.f13181f = false;
        }
        aVar.f13194m = this.parentPidForNewPlaylists;
        aVar.f13176a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.PLAYLISTS);
        return aVar.a();
    }

    public final long getParentPidForNewPlaylists() {
        return this.parentPidForNewPlaylists;
    }

    public final long getPidToDetail() {
        return this.pidToDetail;
    }

    public final int getPlaybackFilterContentType() {
        return this.playbackFilterContentType;
    }

    public final long getPlaybackFilterId() {
        return this.playbackFilterId;
    }

    public final MutableLiveData<String> getPlaylistErrorButtonLabelLiveData() {
        return this.playlistErrorButtonLabelLiveData;
    }

    public final MutableLiveData<Boolean> getPlaylistLoaderLiveData() {
        return this.playlistLoaderLiveData;
    }

    public final MutableLiveData<String> getPlaylistLoaderTextLiveData() {
        return this.playlistLoaderTextLiveData;
    }

    public final int getPlaylistTrackCount() {
        return this.playlistTrackCount;
    }

    public final MutableLiveData<Boolean> getPlaylistsLoaderVisibleLiveData() {
        return this.playlistsLoaderVisibleLiveData;
    }

    public final p120f9.b getPreviousDataSource() {
        return this.previousDataSource;
    }

    public final MutableLiveData<Boolean> getRefreshLayoutEnabledLiveData() {
        return this.refreshLayoutEnabledLiveData;
    }

    public final Resources getResources() {
        Resources resources = getContext().getResources();
        kotlin.jvm.internal.l.f(resources, "getResources(...)");
        return resources;
    }

    public final MutableLiveData<T0<Search2PageResultsViewModel.d>> getSearchResultsPageLiveData() {
        return this.pageResultsLiveData;
    }

    public final String getSearchViewContentDescription() {
        int i10 = this.pageContentType;
        if (i10 == 46) {
            return getString(R.string.library_section_search_in_made_for_you);
        }
        switch (i10) {
            case 1:
                return getString(R.string.library_section_search_in_songs);
            case 2:
                return getString(R.string.library_section_search_in_music_videos);
            case 3:
                return getString(R.string.library_section_search_in_albums);
            case 4:
                return getString(R.string.library_section_search_in_playlist);
            case 5:
                return getString(R.string.library_section_search_in_compilations);
            case 6:
                return getString(R.string.library_section_search_in_artists);
            case 7:
                return getString(R.string.library_section_search_in_composers);
            case 8:
                return getString(R.string.library_section_search_in_genres);
            default:
                return getString(R.string.search);
        }
    }

    public final String getSearchViewQueryHint() {
        int i10 = this.pageContentType;
        if (i10 == 46) {
            return getString(R.string.library_section_search_in_made_for_you);
        }
        switch (i10) {
            case 1:
                return getString(R.string.library_section_search_in_songs);
            case 2:
                return getString(R.string.library_section_search_in_music_videos);
            case 3:
                return getString(R.string.library_section_search_in_albums);
            case 4:
                return getString(R.string.library_section_search_in_playlist);
            case 5:
                return getString(R.string.library_section_search_in_compilations);
            case 6:
                return getString(R.string.library_section_search_in_artists);
            case 7:
                return getString(R.string.library_section_search_in_composers);
            case 8:
                return getString(R.string.library_section_search_in_genres);
            default:
                return getString(R.string.search);
        }
    }

    public final CollectionItemView getSeeMoreCollectionItemView() {
        if (this.seeMoreCollectionItemView == null) {
            this.seeMoreCollectionItemView = new d(this.seeMoreTitle);
        }
        return this.seeMoreCollectionItemView;
    }

    public final String getString(int id2, Object... args) {
        kotlin.jvm.internal.l.g(args, "args");
        String string = getContext().getString(id2, Arrays.copyOf(args, args.length));
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public final int getSvQueryResultVersionNumber() {
        return this.svQueryResultVersionNumber;
    }

    public final void init(Bundle args) {
        kotlin.jvm.internal.l.g(args, "args");
        boolean z10 = args.getBoolean("intent_key_is_playlist_folder", false);
        LibrarySections librarySections = LibrarySections.ALBUMS;
        int i10 = args.getInt("intent_key_library_detail_pagetype_position", librarySections.getPosition());
        p144gc.d dVarD = p144gc.d.d();
        Context context = getContext();
        dVarD.getClass();
        this.isHasConnectivity = p144gc.d.f(context);
        this.isDownloadedMusicMode = isLibraryDownloadedMusicMode() && !args.getBoolean("intent_key_ignore_downloadd_mode", false);
        LibrarySections itemAtPosition = LibrarySections.getItemAtPosition(i10);
        setDetailTypeSection(itemAtPosition);
        kotlin.jvm.internal.l.d(itemAtPosition);
        this.pageContentType = setupDetailPage(itemAtPosition);
        int i11 = args.getInt("intent_key_show_albums_for_type", 0);
        this.sectionToDetail = i11;
        if (i11 != 33) {
            switch (i11) {
                case 2:
                    librarySections = LibrarySections.MUSICVIDEOS;
                    break;
                case 4:
                    librarySections = LibrarySections.PLAYLISTS;
                    break;
                case 5:
                    librarySections = LibrarySections.COMPILATIONS;
                    break;
                case 6:
                    librarySections = LibrarySections.ARTISTS;
                    break;
                case 7:
                    librarySections = LibrarySections.COMPOSERS;
                    break;
                case 8:
                    librarySections = LibrarySections.GENRES;
                    break;
            }
        } else {
            librarySections = LibrarySections.SHOWS;
        }
        this.librarySectionToShowAlbumSubSection = librarySections;
        this.isShowAlbumsListForContentType = args.getBoolean("intent_key_show_albums", false);
        this.isAddItemToPlaylistMode = args.containsKey("intent_key_add_item_to_playlist");
        this.pageTitle = args.getString("intent_key_library_detail_title");
        this.seeMoreTitle = args.getString("intent_key_library_see_more_title");
        this.parentPidForNewPlaylists = args.getLong("intent_key_new_playlist_parent_pid", 0L);
        if (z10) {
            this.parentPidForNewPlaylists = args.getLong("medialibrary_pid", 0L);
        }
        this.librarySearchAdamId = args.getString("adamId");
        this.adapterPosition = args.getInt("num", this.adapterPosition);
        this.pidToDetail = args.getLong("medialibrary_pid", 0L);
        this.playbackFilterContentType = args.getInt("intent_key_show_albums_for_type", 0);
        this.playbackFilterId = args.getLong("medialibrary_pid", 0L);
        this.filterByEntity = (F9.a) args.getParcelable("intent_key_filter_by_entity");
        this.playlistTrackCount = args.getInt("intent_key_playlist_track_count", 0);
        this.artworkUrl = args.getString("artwork_url");
        this.artworkBgColor = args.getInt("artwork_background_color");
        createSearchSession();
        registerLibrarySectionSearchResultsListener();
    }

    public final void invalidateOptionsMenu() {
        MutableLiveData<Integer> mutableLiveData = this.invalidateOptionMenuLiveData;
        Integer value = mutableLiveData.getValue();
        int i10 = 1;
        if (value != null) {
            int iIntValue = (value.intValue() + 1) % com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF;
            i10 = (Integer.MAX_VALUE & (((iIntValue ^ com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF) & ((-iIntValue) | iIntValue)) >> 31)) + iIntValue;
        }
        ExtensionsKt.x(mutableLiveData, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: isAddItemToPlaylistMode, reason: from getter */
    public final boolean getIsAddItemToPlaylistMode() {
        return this.isAddItemToPlaylistMode;
    }

    public final boolean isAddMusicToPlaylistMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    /* JADX INFO: renamed from: isDisableNonOfflineContent, reason: from getter */
    public final boolean getIsDisableNonOfflineContent() {
        return this.isDisableNonOfflineContent;
    }

    /* JADX INFO: renamed from: isDownloadedMusicMode, reason: from getter */
    public final boolean getIsDownloadedMusicMode() {
        return this.isDownloadedMusicMode;
    }

    public final MutableLiveData<Boolean> isErrorLayoutVisibleLiveData() {
        return this.isErrorLayoutVisibleLiveData;
    }

    /* JADX INFO: renamed from: isFastScrollerEnabled, reason: from getter */
    public final boolean getIsFastScrollerEnabled() {
        return this.isFastScrollerEnabled;
    }

    public final boolean isFavoritedArtist() {
        MediaEntity mediaEntity = this.detailPageArtist;
        if (mediaEntity != null) {
            return mediaEntity.isFavorite();
        }
        return false;
    }

    /* JADX INFO: renamed from: isHasConnectivity, reason: from getter */
    public final boolean getIsHasConnectivity() {
        return this.isHasConnectivity;
    }

    /* JADX INFO: renamed from: isHasMixedContentTypes, reason: from getter */
    public final boolean getIsHasMixedContentTypes() {
        return this.isHasMixedContentTypes;
    }

    public final MutableLiveData<Boolean> isRefreshingLiveData() {
        return this.isRefreshingLiveData;
    }

    public final boolean isShowSearchViewInList() {
        return false;
    }

    public final boolean isSubHeaderPosition(int position) {
        p120f9.b bVar;
        T0<p120f9.b> value = this.libraryResponse.getValue();
        return (value == null || (bVar = value.f40704c) == null || !bVar.t(position)) ? false : true;
    }

    public final void loadData() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.loadDataErrorHandler), null, new f(null), 2);
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1;
        InterfaceC1721r0 interfaceC1721r2;
        T0<p120f9.b> value;
        p120f9.b bVar;
        super.onCleared();
        this.compositeDisposable.d();
        if (!this.compositeDisposable.f492b) {
            this.compositeDisposable.dispose();
        }
        if (this.libraryResponse.getValue() != null && (value = this.libraryResponse.getValue()) != null && (bVar = value.f40704c) != null) {
            bVar.release();
        }
        com.apple.android.medialibrary.results.l lVar = this.songsSearchQueryResultsIndices;
        if (lVar != null) {
            lVar.release();
        }
        InterfaceC1721r0 interfaceC1721r3 = this.updateCurrentPlayingItemJob;
        if (interfaceC1721r3 != null && interfaceC1721r3.isActive() && (interfaceC1721r2 = this.updateCurrentPlayingItemJob) != null) {
            interfaceC1721r2.a(null);
        }
        InterfaceC1721r0 interfaceC1721r4 = this.updateCurrentPlayingItemStateJob;
        if (interfaceC1721r4 != null && interfaceC1721r4.isActive() && (interfaceC1721r1 = this.updateCurrentPlayingItemStateJob) != null) {
            interfaceC1721r1.a(null);
        }
        InterfaceC1721r0 interfaceC1721r5 = this.librarySectionSearchResultsJob;
        if (interfaceC1721r5 != null && interfaceC1721r5.isActive() && (interfaceC1721r0 = this.librarySectionSearchResultsJob) != null) {
            interfaceC1721r0.a(null);
        }
        p120f9.b bVar2 = this.dataSource;
        if (bVar2 != null) {
            bVar2.release();
            this.dataSource = null;
        }
    }

    public final void onDownloadedLibraryStateChanged() {
        this.queryHelper = new LibraryQueryHelper(this.isDownloadedMusicMode);
        this.isDisableNonOfflineContent = this.isDownloadedMusicMode || !this.isHasConnectivity;
        setRefreshLayoutState();
        loadData();
    }

    public final void onNetworkChange() {
        p144gc.d dVarD = p144gc.d.d();
        Context context = getContext();
        dVarD.getClass();
        boolean zF = p144gc.d.f(context);
        this.isHasConnectivity = zF;
        this.isDisableNonOfflineContent = this.isDownloadedMusicMode || !zF;
        if (this.isReinitializeLibraryPending) {
            this.isReinitializeLibraryPending = false;
            reinitializeLibrary();
        }
    }

    public final void onStart() {
        showContent();
        if (isArtistDetailPage()) {
            queryArtistForFavoriteStatusById();
        }
        this.compositeDisposable.c(F9.o.l(getUpdateLibraryObserver(), null).j(new H6.d(2), new D0().a()));
        if (isArtistDetailPage()) {
            isLibraryArtistFetchable();
        }
    }

    public final void onUpdateLibraryEvent(UpdateLibraryEvent event) {
        int i10;
        kotlin.jvm.internal.l.g(event, "event");
        this.isRefreshingLiveData.postValue(Boolean.FALSE);
        int i11 = event.f37761a;
        if (i11 != 30) {
            if (i11 == 50) {
                if (this.detailTypeSection == LibrarySections.PLAYLISTS) {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
                    com.apple.android.medialibrary.results.h hVar = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37792v : null;
                    if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || hVar == null) {
                        return;
                    }
                    com.apple.android.medialibrary.results.h.a aVar = hVar.f37822a;
                    Objects.toString(aVar);
                    int i12 = aVar != null ? c.f43670b[aVar.ordinal()] : -1;
                    if (i12 == 1) {
                        showError(4);
                        return;
                    } else if (i12 != 2) {
                        Objects.toString(aVar);
                        return;
                    } else {
                        this.dismissFragmentLiveData.postValue(Boolean.TRUE);
                        return;
                    }
                }
                return;
            }
            if (i11 == 51) {
                showError(2);
                return;
            }
            if (i11 == 60) {
                showError(1);
                return;
            }
            if (i11 != 61) {
                MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                int iQ0 = mediaLibraryD1 != null ? (int) ((com.apple.android.medialibrary.library.a) mediaLibraryD1).q0() : -1;
                int i13 = this.svQueryResultVersionNumber;
                if (i13 != 0 && i13 != iQ0) {
                    loadData();
                    return;
                }
                if (!this.isDownloadedMusicMode || (i10 = this.downloadsSvQueryResultVersionNumber) == -1) {
                    return;
                }
                MediaLibrary mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0();
                if (i10 != (mediaLibraryD2 != null ? (int) ((com.apple.android.medialibrary.library.a) mediaLibraryD2).a0() : -1)) {
                    loadData();
                    return;
                }
                return;
            }
        }
        loadData();
    }

    public final void reinitializeLibrary() {
        this.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
        showProgressLoader(getString(R.string.playlists_loading_message));
        Mh.m mVarI = getReinitializeInstanceSingle().i(p502yh.a.a());
        w wVar = new w(this, 4);
        D0 d10 = new D0();
        d10.f40435a = new C1299u(this);
        mVarI.j(wVar, d10.a());
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        if (com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(this.pageContentType))) {
            loadData();
        }
    }

    public final void resetSearch() {
        p120f9.b bVar;
        if (this.pageContentType == 1) {
            T0<p120f9.b> value = this.libraryResponse.getValue();
            com.apple.android.medialibrary.results.l lVar = null;
            if ((value != null ? value.f40704c : null) != null) {
                com.apple.android.medialibrary.results.l lVar2 = this.songsSearchQueryResultsIndices;
                if (lVar2 != null) {
                    lVar2.release();
                }
                T0<p120f9.b> value2 = this.libraryResponse.getValue();
                if (value2 != null && (bVar = value2.f40704c) != null) {
                    bVar.f58019X = false;
                    lVar = bVar.f58023c;
                }
                this.songsSearchQueryResultsIndices = lVar;
            }
        }
        loadData();
    }

    public final void setAdapterPosition(int i10) {
        this.adapterPosition = i10;
    }

    public final void setAddItemToPlaylistMode(boolean z10) {
        this.isAddItemToPlaylistMode = z10;
    }

    public final void setArtworkBgColor(int i10) {
        this.artworkBgColor = i10;
    }

    public final void setArtworkUrl(String str) {
        this.artworkUrl = str;
    }

    public final void setConnectivity(boolean connectivity) {
        this.isHasConnectivity = connectivity;
        showContent();
    }

    public final void setDisableArtistDetailPageHeaderLiveData(MutableLiveData<Boolean> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.disableArtistDetailPageHeaderLiveData = mutableLiveData;
    }

    public final void setDisableNonOfflineContent(boolean z10) {
        this.isDisableNonOfflineContent = z10;
    }

    public final void setDownloadedMusicMode(boolean z10) {
        this.isDownloadedMusicMode = z10;
    }

    public final void setDownloadsSvQueryResultVersionNumber(int i10) {
        this.downloadsSvQueryResultVersionNumber = i10;
    }

    public final void setErrorDescriptionLiveData(MutableLiveData<String> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.errorDescriptionLiveData = mutableLiveData;
    }

    public final void setErrorLayoutVisibleLiveData(MutableLiveData<Boolean> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.isErrorLayoutVisibleLiveData = mutableLiveData;
    }

    public final void setErrorTitleLiveData(MutableLiveData<String> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.errorTitleLiveData = mutableLiveData;
    }

    public final void setFastScrollerEnabled(boolean z10) {
        this.isFastScrollerEnabled = z10;
    }

    public final void setForceReloadData(boolean z10) {
        this.forceReloadData = z10;
    }

    public final void setHasConnectivity(boolean z10) {
        this.isHasConnectivity = z10;
    }

    public final void setHasMixedContentTypes(boolean z10) {
        this.isHasMixedContentTypes = z10;
    }

    public final void setLibrarySearchAdamId(String str) {
        this.librarySearchAdamId = str;
    }

    public final void setPageContentType(int i10) {
        this.pageContentType = i10;
    }

    public final void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public final void setParentPidForNewPlaylists(long j10) {
        this.parentPidForNewPlaylists = j10;
    }

    public final void setPidToDetail(long j10) {
        this.pidToDetail = j10;
    }

    public final void setPlaybackFilterContentType(int i10) {
        this.playbackFilterContentType = i10;
    }

    public final void setPlaybackFilterId(long j10) {
        this.playbackFilterId = j10;
    }

    public final void setPlaylistsLoaderVisibleLiveData(MutableLiveData<Boolean> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.playlistsLoaderVisibleLiveData = mutableLiveData;
    }

    public final void setRefreshLayoutState() {
        if (this.isDownloadedMusicMode || isAddMusicToPlaylistMode()) {
            this.refreshLayoutEnabledLiveData.postValue(Boolean.FALSE);
        } else {
            this.refreshLayoutEnabledLiveData.postValue(Boolean.TRUE);
        }
    }

    public final void setSearchWordFilter(String searchWordFilter) {
        kotlin.jvm.internal.l.g(searchWordFilter, "searchWordFilter");
        if (A.Q(searchWordFilter) || !kotlin.jvm.internal.l.c(this.searchWordFilter, searchWordFilter)) {
            this.searchWordFilter = searchWordFilter;
            loadData();
        }
    }

    public final void setSvQueryResultVersionNumber(int i10) {
        this.svQueryResultVersionNumber = i10;
    }

    public final void setUserVisibleHint(boolean isVisibleToUser, Bundle args) {
        if (!isVisibleToUser || args == null) {
            return;
        }
        boolean z10 = args.getBoolean("intent_key_library_downloaded_music", this.isDownloadedMusicMode);
        boolean z11 = this.isDownloadedMusicMode;
        if (z10 != z11) {
            this.isDisableNonOfflineContent = z11 || !this.isHasConnectivity;
            this.queryHelper = new LibraryQueryHelper(z11);
            loadData();
        } else if (z11) {
            int i10 = this.downloadsSvQueryResultVersionNumber;
            if (i10 != -1) {
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (i10 != (mediaLibraryD0 != null ? (int) ((com.apple.android.medialibrary.library.a) mediaLibraryD0).a0() : -1)) {
                    loadData();
                }
            }
        }
    }

    public final void showError(int error) {
        if (error == 0) {
            MutableLiveData<Boolean> mutableLiveData = this.isErrorLayoutVisibleLiveData;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(bool);
            this.playlistsLoaderVisibleLiveData.postValue(bool);
            return;
        }
        if (error == 1) {
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
            this.playlistsLoaderVisibleLiveData.postValue(Boolean.TRUE);
            this.playlistLoaderTextLiveData.postValue(getString(R.string.playlists_loading_message));
            return;
        }
        if (error == 2) {
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.TRUE);
            MutableLiveData<Boolean> mutableLiveData2 = this.playlistsLoaderVisibleLiveData;
            Boolean bool2 = Boolean.FALSE;
            mutableLiveData2.postValue(bool2);
            this.errorPageButtonVisible.postValue(bool2);
            return;
        }
        if (error == 3) {
            this.isLoadInProgress = false;
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.TRUE);
            if (this.detailTypeSection == LibrarySections.PLAYLISTS) {
                customizeErrorForPlaylist();
                return;
            }
            if (this.isDownloadedMusicMode) {
                this.errorTitleLiveData.postValue(getString(R.string.empty_downloads_error_title));
                this.errorDescriptionLiveData.postValue(getString(R.string.empty_downloads_error_desc));
            } else {
                this.errorTitleLiveData.postValue(getString(R.string.empty_library_empty_title));
                if (getDetailTypeSection() == LibrarySections.MADEFORYOU) {
                    this.errorDescriptionLiveData.postValue(getString(R.string.empty_library_made_for_you_empty_desc));
                } else {
                    this.errorDescriptionLiveData.postValue(getString(R.string.empty_library_empty_desc));
                }
            }
            this.errorPageButtonVisible.postValue(Boolean.FALSE);
            return;
        }
        if (error == 4) {
            this.isLoadInProgress = false;
            MutableLiveData<Boolean> mutableLiveData3 = this.isErrorLayoutVisibleLiveData;
            Boolean bool3 = Boolean.TRUE;
            mutableLiveData3.postValue(bool3);
            this.errorTitleLiveData.postValue(getString(R.string.library_error_import_subscribed_playlist_title));
            this.errorDescriptionVisible.postValue(Boolean.FALSE);
            this.errorPageButtonVisible.postValue(bool3);
            this.playlistErrorButtonLabelLiveData.postValue(getString(R.string.library_not_loaded_button));
            return;
        }
        if (error == 5) {
            this.isLoadInProgress = false;
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.TRUE);
            this.errorTitleLiveData.postValue(getString(R.string.network_error_description));
            MutableLiveData<Boolean> mutableLiveData4 = this.errorDescriptionVisible;
            Boolean bool4 = Boolean.FALSE;
            mutableLiveData4.postValue(bool4);
            this.errorPageButtonVisible.postValue(bool4);
            return;
        }
        if (error == 6) {
            MutableLiveData<Boolean> mutableLiveData5 = this.isErrorLayoutVisibleLiveData;
            Boolean bool5 = Boolean.TRUE;
            mutableLiveData5.postValue(bool5);
            this.errorTitleLiveData.postValue(getString(R.string.search_no_result_title));
            this.errorDescriptionLiveData.postValue(getFilterOnSearchWithNoResultsErrorDescription());
            this.errorPageButtonVisible.postValue(bool5);
            this.playlistErrorButtonLabelLiveData.postValue(getString(R.string.library_favorite_turn_off_filter));
        }
    }

    public final void startStation(Activity context) {
        kotlin.jvm.internal.l.g(context, "context");
        MediaEntity mediaEntity = this.detailPageArtist;
        if (mediaEntity != null) {
            L0.n(context, mediaEntity.toCollectionItemView(null));
        }
    }

    public final void unfavoriteArtist() {
        LibraryAttributes libraryAttributes;
        MediaEntity mediaEntity = this.detailPageArtist;
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
        if (collectionItemView != null) {
            F9.o.v((BaseContentItem) collectionItemView, MediaLibrary.f.a(1), 1, true);
            MediaEntity mediaEntity2 = this.detailPageArtist;
            if (mediaEntity2 != null && (libraryAttributes = mediaEntity2.getLibraryAttributes()) != null) {
                libraryAttributes.setLikeState(1);
            }
            invalidateOptionsMenu();
        }
    }

    public final void updateAdapterAtPos(int pos, boolean isPlaying) {
        p120f9.b bVar;
        CollectionItemView itemAtIndex;
        if (pos == -1 || (bVar = this.dataSource) == null || (itemAtIndex = bVar.getItemAtIndex(pos)) == null) {
            return;
        }
        itemAtIndex.setPlaying(isPlaying);
        itemAtIndex.getTitle();
        p120f9.b bVar2 = this.dataSource;
        if (bVar2 != null) {
            bVar2.notifyPropertyChanged(BR.isPlaying);
        }
        invalidateStructureController(this.dataSource);
    }

    public final void updateCurrentPlayingItem(long newCurrentPlayingPersistentIdId, String newCurrentPlayingId) {
        kotlin.jvm.internal.l.g(newCurrentPlayingId, "newCurrentPlayingId");
        this.reportedPlayingTrack.set(new Pair<>(Long.valueOf(newCurrentPlayingPersistentIdId), newCurrentPlayingId));
        if (this.dataSource != null) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Nj.Y.f13596a;
            this.updateCurrentPlayingItemJob = C1699g.c(aVarA, Uj.q.f22955a.z0().plus(this.updateCurrentPlayingItemErrorHandler), null, new p(newCurrentPlayingPersistentIdId, newCurrentPlayingId, null), 2);
        }
    }

    public final void updateCurrentPlayingItemState(boolean isPlaying) {
        if (this.dataSource != null) {
            p413u3.a aVarA = c0.a(this);
            Xj.c cVar = Nj.Y.f13596a;
            this.updateCurrentPlayingItemStateJob = C1699g.c(aVarA, Uj.q.f22955a.z0().plus(this.updateCurrentPlayingItemErrorHandler), null, new q(isPlaying, null), 2);
        }
    }

    public final void updateDownloadMusicMode(Bundle args) {
        kotlin.jvm.internal.l.g(args, "args");
        boolean z10 = false;
        if (isLibraryDownloadedMusicMode() && !args.getBoolean("intent_key_ignore_downloadd_mode", false)) {
            z10 = true;
        }
        this.isDownloadedMusicMode = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setupDetailPage(Continuation<? super Unit> continuation) throws Exception {
        String searchWordFilter = getSearchWordFilter();
        String string = searchWordFilter != null ? A.k0(searchWordFilter).toString() : null;
        if (string != null && !A.Q(string)) {
            setupDetailPageWithSearchFilter();
            return Unit.f62964a;
        }
        String str = TAG;
        LibrarySections librarySections = this.detailTypeSection;
        isAddMusicToPlaylistMode();
        Objects.toString(librarySections);
        if (!this.isShowAlbumsListForContentType) {
            LibrarySections librarySections2 = this.detailTypeSection;
            switch (librarySections2 == null ? -1 : c.f43669a[librarySections2.ordinal()]) {
                case 1:
                    this.pageContentType = 4;
                    LibraryQueryHelper libraryQueryHelper = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult = subscribeAndHandleQueryResult(libraryQueryHelper != null ? libraryQueryHelper.getLibraryMadeForYou(this.parentPidForNewPlaylists, null) : null, 4, continuation);
                    return objSubscribeAndHandleQueryResult == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult : Unit.f62964a;
                case 2:
                    this.pageContentType = 4;
                    if (!this.isAddItemToPlaylistMode) {
                        LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
                        Object objSubscribeAndHandleQueryResult2 = subscribeAndHandleQueryResult(libraryQueryHelper2 != null ? libraryQueryHelper2.getLibraryPlaylists(this.parentPidForNewPlaylists, Bd.c.l(null), isAddMusicToPlaylistMode()) : null, 4, continuation);
                        return objSubscribeAndHandleQueryResult2 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult2 : Unit.f62964a;
                    }
                    long j10 = this.parentPidForNewPlaylists;
                    LibraryQueryHelper libraryQueryHelper3 = new LibraryQueryHelper(false);
                    this.queryHelper = libraryQueryHelper3;
                    p522zh.m<com.apple.android.medialibrary.results.l> libraryRecentPlaylists = libraryQueryHelper3.getLibraryRecentPlaylists(this.parentPidForNewPlaylists, 1);
                    Object objSubscribeAndHandleQueryResult3 = subscribeAndHandleQueryResult(libraryRecentPlaylists != null ? libraryRecentPlaylists.f(new j(libraryQueryHelper3, j10)) : null, 4, continuation);
                    return objSubscribeAndHandleQueryResult3 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult3 : Unit.f62964a;
                case 3:
                    this.pageContentType = 3;
                    LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult4 = subscribeAndHandleQueryResult(libraryQueryHelper4 != null ? libraryQueryHelper4.getLibraryAlbums() : null, 3, continuation);
                    return objSubscribeAndHandleQueryResult4 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult4 : Unit.f62964a;
                case 4:
                    this.pageContentType = 6;
                    LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult5 = subscribeAndHandleQueryResult(libraryQueryHelper5 != null ? libraryQueryHelper5.getLibraryArtists() : null, 6, continuation);
                    return objSubscribeAndHandleQueryResult5 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult5 : Unit.f62964a;
                case 5:
                    this.pageContentType = 1;
                    LibraryQueryHelper libraryQueryHelper6 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult6 = subscribeAndHandleQueryResult(libraryQueryHelper6 != null ? libraryQueryHelper6.getLibrarySongs() : null, 1, continuation);
                    return objSubscribeAndHandleQueryResult6 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult6 : Unit.f62964a;
                case 6:
                    this.pageContentType = 2;
                    LibraryQueryHelper libraryQueryHelper7 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult7 = subscribeAndHandleQueryResult(libraryQueryHelper7 != null ? libraryQueryHelper7.getLibraryMusicVideos() : null, 2, continuation);
                    return objSubscribeAndHandleQueryResult7 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult7 : Unit.f62964a;
                case 7:
                    this.pageContentType = 8;
                    LibraryQueryHelper libraryQueryHelper8 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult8 = subscribeAndHandleQueryResult(libraryQueryHelper8 != null ? libraryQueryHelper8.getLibraryGenres() : null, 8, continuation);
                    return objSubscribeAndHandleQueryResult8 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult8 : Unit.f62964a;
                case 8:
                    this.pageContentType = 5;
                    LibraryQueryHelper libraryQueryHelper9 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult9 = subscribeAndHandleQueryResult(libraryQueryHelper9 != null ? libraryQueryHelper9.getLibraryCompilations() : null, 5, continuation);
                    return objSubscribeAndHandleQueryResult9 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult9 : Unit.f62964a;
                case 9:
                    this.pageContentType = 7;
                    LibraryQueryHelper libraryQueryHelper10 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult10 = subscribeAndHandleQueryResult(libraryQueryHelper10 != null ? libraryQueryHelper10.getLibraryComposers() : null, 7, continuation);
                    return objSubscribeAndHandleQueryResult10 == p129fi.a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult10 : Unit.f62964a;
                default:
                    K.c(Log.e(str, "setupDetailPage: err not implemented " + this.detailTypeSection));
                    break;
            }
        } else {
            setupAlbumsDetailsPageForType();
        }
        return Unit.f62964a;
    }

    public static /* synthetic */ void updateStructureController$default(LibraryDetailsViewModel libraryDetailsViewModel, MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int i10, String str, long j10, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            j10 = 0;
        }
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        libraryDetailsViewModel.updateStructureController(mediaApiSearchResultsResponse, i10, str, j10, str2);
    }

    public final String getString(int id2) {
        String string = getContext().getString(id2);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    private final void updateStructureController(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int type, String artistId, long artistPid, String pageTitle) {
        updateStructureController(createDataSource(mediaApiSearchResultsResponse, type, artistId, artistPid, pageTitle), mediaApiSearchResultsResponse);
    }

    private final void updateStructureController(p120f9.b dataSource, com.apple.android.medialibrary.results.l svQueryResults) {
        setupResults(svQueryResults);
        this.isLoadInProgress = false;
        invalidateStructureController(dataSource);
    }

    private final void updateStructureController(p120f9.b dataSource, MediaApiSearchResultsResponse mediaApiSearchResultsResponse) {
        this.isLoadInProgress = false;
        invalidateStructureController(dataSource);
    }

    private final void onQueryResult(com.apple.android.medialibrary.results.l svQueryResults, int contentType) {
        this.isLoadInProgress = false;
        this.turnOffFastScroller = shouldTurnOffFastScroller(contentType);
        setupIndexListView(svQueryResults != null ? svQueryResults.getItemCount() : 0);
        updateStructureController$default(this, svQueryResults, contentType, (String) null, 0L, (String) null, 28, (Object) null);
        if (svQueryResults == null || svQueryResults.getItemCount() != 0) {
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
        }
    }

    public static /* synthetic */ void getPlaybackFilterContentType$annotations() {
    }

    private final void createDataSourceWithMultipleSubsections(String artistName, long artistPid, String artistId, int type, List<? extends MediaEntity>... svQueryResults) {
        p120f9.f fVar;
        int length = svQueryResults.length;
        if (svQueryResults.length < 2) {
            fVar = new p120f9.f(getContext(), (List<MediaEntity>) svQueryResults[0], !isAddMusicToPlaylistMode(), true, true, this.pageTitle, type);
            this.isHasMixedContentTypes = false;
        } else {
            p120f9.c cVar = new p120f9.c(getContext(), !isAddMusicToPlaylistMode(), this.pageTitle, type, (List[]) Arrays.copyOf(svQueryResults, svQueryResults.length));
            cVar.f58014Q = isAddMusicToPlaylistMode();
            this.isHasMixedContentTypes = true;
            fVar = cVar;
        }
        if (artistId != null && artistId.length() != 0 && !"0".equals(artistId) && this.isHasConnectivity) {
            fVar.f58046e0 = artistName;
            fVar.f58044c0 = artistPid;
            fVar.f58045d0 = artistId;
        }
        invalidateStructureController(fVar);
    }

    private final p120f9.b createDataSource(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int type, String artistId, long artistPid, String pageTitle) {
        p120f9.b dVar;
        this.isHasMixedContentTypes = false;
        if (type != 26 && type != 27) {
            boolean z10 = false;
            switch (type) {
                case 1:
                case 3:
                case 5:
                    List<MediaEntity> librarySection = getLibrarySection(mediaApiSearchResultsResponse, type);
                    if (!isAddMusicToPlaylistMode()) {
                        List<MediaEntity> list = librarySection;
                        z10 = !(list == null || list.isEmpty());
                    }
                    dVar = new p120f9.d(getContext(), getLibrarySection(mediaApiSearchResultsResponse, type), z10, true, pageTitle, type);
                    break;
                case 2:
                    List<MediaEntity> librarySection2 = getLibrarySection(mediaApiSearchResultsResponse, type);
                    if (!isAddMusicToPlaylistMode()) {
                        List<MediaEntity> list2 = librarySection2;
                        z10 = !(list2 == null || list2.isEmpty());
                    }
                    dVar = new p120f9.d(getContext(), librarySection2, z10, false, pageTitle, type);
                    break;
                case 4:
                case 8:
                    dVar = new p120f9.b(type, getContext(), this.pageTitle, getLibrarySection(mediaApiSearchResultsResponse, type));
                    break;
                case 6:
                case 7:
                    dVar = new p120f9.d(getContext(), getLibrarySection(mediaApiSearchResultsResponse, type), false, true, pageTitle, type);
                    break;
                default:
                    dVar = null;
                    break;
            }
        } else {
            p120f9.f fVar = new p120f9.f(getContext(), getLibrarySection(mediaApiSearchResultsResponse, type), false, isAddMusicToPlaylistMode(), false, pageTitle, type);
            dVar = fVar;
            if (artistId != null) {
                dVar = fVar;
                if (artistId.length() > 0) {
                    dVar = fVar;
                    if (!"0".equals(artistId)) {
                        fVar.f58046e0 = pageTitle;
                        fVar.f58044c0 = artistPid;
                        fVar.f58045d0 = artistId;
                        dVar = fVar;
                    }
                }
            }
        }
        List<MediaEntity> list3 = dVar != null ? dVar.f58025e : null;
        if (list3 != null && !list3.isEmpty() && type == 4 && this.detailTypeSection != LibrarySections.MADEFORYOU && !isAddMusicToPlaylistMode() && dVar != null) {
            CollectionItemView collectionItemView = this.mostRecentlyEditedPlaylist;
            com.apple.android.medialibrary.results.l lVar = dVar.f58023c;
            if (lVar != null && lVar.getItemCount() > 0) {
                dVar.f58030k = collectionItemView;
            }
        }
        if (dVar != null) {
            dVar.f58024d = new WeakReference<>(this.songsSearchQueryResultsIndices);
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAlbumSubSectionQueryResult(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, a attributesBuilder) {
        List<MediaEntity> list;
        List<MediaEntity> list2;
        List<MediaEntity> list3;
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse album;
        SearchResultsResponse results2;
        SearchResultsResponse.SearchSectionResultResponse music_video;
        List<MediaEntity> librarySection = getLibrarySection(mediaApiSearchResultsResponse, this.pageContentType);
        if (librarySection != null) {
            librarySection.size();
        }
        Objects.toString(librarySection);
        this.isLoadInProgress = false;
        List<MediaEntity> data = null;
        List<MediaEntity> data2 = (mediaApiSearchResultsResponse == null || (results2 = mediaApiSearchResultsResponse.getResults()) == null || (music_video = results2.getMusic_video()) == null) ? null : music_video.getData();
        if (mediaApiSearchResultsResponse != null && (results = mediaApiSearchResultsResponse.getResults()) != null && (album = results.getAlbum()) != null) {
            data = album.getData();
        }
        boolean z10 = this.sectionToDetail != 6 ? (list = librarySection) == null || list.isEmpty() : ((list2 = data2) == null || list2.isEmpty()) && ((list3 = data) == null || list3.isEmpty());
        MutableLiveData<Boolean> mutableLiveData = this.isErrorLayoutVisibleLiveData;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        this.fastScrollerVisibleLiveData.postValue(bool);
        List<MediaEntity> list4 = data2;
        int i10 = this.sectionToDetail;
        if (i10 != 6) {
            if (i10 == 8) {
                if (attributesBuilder != null) {
                    createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f43667a, attributesBuilder.f43668b, i10, librarySection);
                }
                setupIndexListView(librarySection != null ? librarySection.size() : 0);
            } else if (attributesBuilder != null) {
                createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f43667a, attributesBuilder.f43668b, i10, librarySection);
            }
        } else if (attributesBuilder != null) {
            long j10 = attributesBuilder.f43667a;
            List<MediaEntity> list5 = data;
            if (list5 != null && !list5.isEmpty()) {
                createDataSourceWithMultipleSubsections(this.pageTitle, j10, attributesBuilder.f43668b, this.sectionToDetail, data);
            } else {
                createDataSourceWithMultipleSubsections(this.pageTitle, j10, attributesBuilder.f43668b, this.sectionToDetail, list4);
            }
        }
        if (z10) {
            showError(3);
        }
    }
}

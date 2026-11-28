package com.apple.android.music.library;

import ai.C8531h;
import ai.C8541r;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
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
import com.apple.android.music.medialibrary.C13324a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p017Ah.C0135a;
import p035Bd.C0354c;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p118F9.C1355a;
import p118F9.C1369o;
import p126Fh.C1434a;
import p138G8.C1602w;
import p149Gj.C1708A;
import p157H6.C1903d;
import p167Hh.C1973f;
import p174I3.C2246u;
import p259M6.C3651d;
import p270Mh.C3751e;
import p270Mh.C3759m;
import p280N6.C3913a;
import p280N6.C3914b;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.InterfaceC3919g;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p394Sh.AbstractC6205a;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p638f9.C18423b;
import p638f9.C18424c;
import p638f9.C18425d;
import p638f9.C18427f;
import p658gc.C18715d;
import p712ja.C19412Y;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ë\u00022\u00020\u0001:\u0004ì\u0002í\u0002B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00122\b\b\u0001\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0012¢\u0006\u0004\b-\u0010\u001bJ\r\u0010.\u001a\u00020\u0012¢\u0006\u0004\b.\u0010\u001bJ\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020&¢\u0006\u0004\b0\u0010)J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u001bJ\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u001bJ\u0015\u00105\u001a\u00020\u00122\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u0010\u001bJ-\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d2\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010:09\"\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\u0015\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u001d¢\u0006\u0004\b;\u0010=J\u001f\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020&2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020&2\u0006\u0010A\u001a\u00020\u001d¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010\u001bJ\r\u0010E\u001a\u00020&¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020!¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0012H\u0016¢\u0006\u0004\bJ\u0010\u001bJ\u000f\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u0012¢\u0006\u0004\bN\u0010\u001bJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010\u001bJ\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u0010\u001bJ\r\u0010Q\u001a\u00020&¢\u0006\u0004\bQ\u0010FJ\u0015\u0010T\u001a\u00020\u00122\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0012H\u0002¢\u0006\u0004\bY\u0010\u001bJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\\\u0010\u001bJ\u0017\u0010_\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020&H\u0002¢\u0006\u0004\ba\u0010FJ\u000f\u0010b\u001a\u00020\u0012H\u0002¢\u0006\u0004\bb\u0010\u001bJ\u0010\u0010_\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b_\u0010cJ(\u0010h\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010g\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bh\u0010iJ\"\u0010l\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bl\u0010mJ!\u0010n\u001a\u00020\u001d2\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0004\bn\u0010oJ!\u0010l\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0004\bl\u0010qJ\u0017\u0010s\u001a\u00020&2\u0006\u0010r\u001a\u00020\u001dH\u0002¢\u0006\u0004\bs\u0010CJ\u0017\u0010u\u001a\u00020\u00122\u0006\u0010t\u001a\u00020&H\u0002¢\u0006\u0004\bu\u0010)J\u000f\u0010v\u001a\u00020\u0012H\u0002¢\u0006\u0004\bv\u0010\u001bJ\u000f\u0010w\u001a\u00020\u0012H\u0002¢\u0006\u0004\bw\u0010\u001bJ'\u0010z\u001a\u00020\u00122\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0004\b|\u0010}J!\u0010~\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\b~\u0010\u007fJ$\u0010~\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\b\u0010y\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0005\b~\u0010\u0080\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0082\u0001\u0010 JI\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\b\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JI\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\u000b\b\u0002\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\t\b\u0002\u0010\u0084\u0001\u001a\u00020!2\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0088\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010p\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u008b\u0001J(\u0010\u0086\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u008c\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JC\u0010\u008f\u0001\u001a\u00020\u00122\b\u0010p\u001a\u0004\u0018\u00010e2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010p\u001a\u0004\u0018\u00010e2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001JF\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u00012\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010r\u001a\u00020\u001d2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0093\u0001JQ\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2\u0016\u0010p\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010e09\"\u0004\u0018\u00010eH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J_\u0010\u0095\u0001\u001a\u00020\u00122\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0084\u0001\u001a\u00020!2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010r\u001a\u00020\u001d2$\u0010p\u001a\u0013\u0012\u000f\b\u0001\u0012\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u000109\"\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0098\u0001J\u001e\u0010\u0099\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001e\u0010\u009b\u0001\u001a\u00020\u00122\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J.\u0010\u009e\u0001\u001a\u00020\u00122\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010e2\u0006\u0010y\u001a\u00020x2\u0007\u0010\u009d\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0011\u0010 \u0001\u001a\u00020&H\u0002¢\u0006\u0005\b \u0001\u0010FJ\u0012\u0010¡\u0001\u001a\u00020\u0012H\u0082@¢\u0006\u0005\b¡\u0001\u0010cJ\u0011\u0010¢\u0001\u001a\u00020&H\u0002¢\u0006\u0005\b¢\u0001\u0010FJ\u0012\u0010£\u0001\u001a\u00020\u0012H\u0082@¢\u0006\u0005\b£\u0001\u0010cJ\u0011\u0010¤\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¤\u0001\u0010\u001bJ\u001a\u0010¦\u0001\u001a\u00020\u00122\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b¦\u0001\u0010\u0014J\u0011\u0010§\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b§\u0001\u0010\u001bJ\u0011\u0010¨\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¨\u0001\u0010\u001bJ-\u0010©\u0001\u001a\u000b\u0012\u0004\u0012\u00020V\u0018\u00010\u0097\u00012\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010g\u001a\u00020\u001dH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0013\u0010¬\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001f\u0010°\u0001\u001a\u00030¯\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010«\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0011\u0010²\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b²\u0001\u0010\u001bJ\u001e\u0010µ\u0001\u001a\u00020&2\n\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b·\u0001\u0010\u001bJ\u0013\u0010¹\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0013\u0010»\u0001\u001a\u00030¸\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010º\u0001R'\u0010¼\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0005\b¼\u0001\u0010F\"\u0005\b¾\u0001\u0010)R'\u0010¿\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¿\u0001\u0010½\u0001\u001a\u0005\b¿\u0001\u0010F\"\u0005\bÀ\u0001\u0010)R)\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0085\u0001\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010[\"\u0005\bÃ\u0001\u0010\u0014R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010Ä\u0001R0\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010Å\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ä\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R(\u0010É\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0005\bÍ\u0001\u0010 R)\u0010Î\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÎ\u0001\u0010Á\u0001\u001a\u0005\bÏ\u0001\u0010[\"\u0005\bÐ\u0001\u0010\u0014R)\u0010Ñ\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Á\u0001R)\u0010Ø\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ò\u0001\u001a\u0006\bÙ\u0001\u0010Ô\u0001\"\u0006\bÚ\u0001\u0010Ö\u0001R)\u0010Û\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ò\u0001\u001a\u0006\bÜ\u0001\u0010Ô\u0001\"\u0006\bÝ\u0001\u0010Ö\u0001R/\u0010Þ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u001e\n\u0006\bÞ\u0001\u0010Ê\u0001\u0012\u0005\bá\u0001\u0010\u001b\u001a\u0006\bß\u0001\u0010Ì\u0001\"\u0005\bà\u0001\u0010 R'\u0010â\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bâ\u0001\u0010½\u0001\u001a\u0005\bâ\u0001\u0010F\"\u0005\bã\u0001\u0010)R\u0019\u0010ä\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010½\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ç\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010½\u0001R'\u0010è\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bè\u0001\u0010½\u0001\u001a\u0005\bè\u0001\u0010F\"\u0005\bé\u0001\u0010)R\u0019\u0010ê\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010½\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0018\u0010ï\u0001\u001a\u00030î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R(\u0010ñ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010Ê\u0001\u001a\u0006\bò\u0001\u0010Ì\u0001\"\u0005\bó\u0001\u0010 R(\u0010ô\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010Ê\u0001\u001a\u0006\bõ\u0001\u0010Ì\u0001\"\u0005\bö\u0001\u0010 R(\u0010÷\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b÷\u0001\u0010Ê\u0001\u001a\u0006\bø\u0001\u0010Ì\u0001\"\u0005\bù\u0001\u0010 R'\u0010ú\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bú\u0001\u0010½\u0001\u001a\u0005\bú\u0001\u0010F\"\u0005\bû\u0001\u0010)R)\u0010ü\u0001\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bü\u0001\u0010Á\u0001\u001a\u0005\bý\u0001\u0010[\"\u0005\bþ\u0001\u0010\u0014R(\u0010ÿ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÿ\u0001\u0010Ê\u0001\u001a\u0006\b\u0080\u0002\u0010Ì\u0001\"\u0005\b\u0081\u0002\u0010 R\u001b\u0010\u0082\u0002\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R!\u0010\u0084\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0005\b\u0086\u0002\u0010\u000fR!\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0087\u0002\u0010\u0085\u0002\u001a\u0005\b\u0087\u0002\u0010\u000fR!\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u0088\u0002\u0010\u0085\u0002\u001a\u0005\b\u0089\u0002\u0010\u000fR!\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u008a\u0002\u0010\u0085\u0002\u001a\u0005\b\u008b\u0002\u0010\u000fR.\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010\u0085\u0002\u001a\u0005\b\u008d\u0002\u0010\u000f\"\u0006\b\u008e\u0002\u0010\u008f\u0002R.\u0010\u0090\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0002\u0010\u0085\u0002\u001a\u0005\b\u0091\u0002\u0010\u000f\"\u0006\b\u0092\u0002\u0010\u008f\u0002R\u001f\u0010\u0093\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0085\u0002R.\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0094\u0002\u0010\u0085\u0002\u001a\u0005\b\u0095\u0002\u0010\u000f\"\u0006\b\u0096\u0002\u0010\u008f\u0002R.\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0097\u0002\u0010\u0085\u0002\u001a\u0005\b\u0098\u0002\u0010\u000f\"\u0006\b\u0099\u0002\u0010\u008f\u0002R.\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009a\u0002\u0010\u0085\u0002\u001a\u0005\b\u009a\u0002\u0010\u000f\"\u0006\b\u009b\u0002\u0010\u008f\u0002R!\u0010\u009c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\u000f\n\u0006\b\u009c\u0002\u0010\u0085\u0002\u001a\u0005\b\u009d\u0002\u0010\u000fR!\u0010\u009e\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b\u009e\u0002\u0010\u0085\u0002\u001a\u0005\b\u009f\u0002\u0010\u000fR!\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0006¢\u0006\u000f\n\u0006\b \u0002\u0010\u0085\u0002\u001a\u0005\b¡\u0002\u0010\u000fR!\u0010¢\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b¢\u0002\u0010\u0085\u0002\u001a\u0005\b£\u0002\u0010\u000fR!\u0010¤\u0002\u001a\b\u0012\u0004\u0012\u00020&0\u000b8\u0006¢\u0006\u000f\n\u0006\b¤\u0002\u0010\u0085\u0002\u001a\u0005\b¥\u0002\u0010\u000fR!\u0010¦\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b8\u0006¢\u0006\u000f\n\u0006\b¦\u0002\u0010\u0085\u0002\u001a\u0005\b§\u0002\u0010\u000fR,\u0010¨\u0002\u001a\u0013\u0012\u000f\u0012\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\f0\u000b8\u0006¢\u0006\u000f\n\u0006\b¨\u0002\u0010\u0085\u0002\u001a\u0005\b©\u0002\u0010\u000fR\u001c\u0010«\u0002\u001a\u0005\u0018\u00010ª\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R\u0019\u0010µ\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010½\u0001R*\u0010\u00ad\u0002\u001a\u00020\u001d2\u0007\u0010Å\u0001\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010Ê\u0001\u001a\u0006\b®\u0002\u0010Ì\u0001R0\u0010°\u0002\u001a\u0005\u0018\u00010¯\u00022\n\u0010Å\u0001\u001a\u0005\u0018\u00010¯\u00028\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010Á\u0001R\u001b\u0010´\u0002\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R'\u0010¶\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010\u0085\u0002R\u001c\u0010¸\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u001c\u0010º\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010¹\u0002R/\u0010½\u0002\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010¼\u00020»\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u001c\u0010¿\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010¹\u0002R\u001c\u0010À\u0002\u001a\u0005\u0018\u00010·\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010¹\u0002R'\u0010Á\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÁ\u0002\u0010½\u0001\u001a\u0005\bÂ\u0002\u0010F\"\u0005\bÃ\u0002\u0010)R\u0018\u0010Å\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u0018\u0010Ç\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010Æ\u0002R'\u0010È\u0002\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÈ\u0002\u0010½\u0001\u001a\u0005\bÈ\u0002\u0010F\"\u0005\bÉ\u0002\u0010)R\u001b\u0010Ê\u0002\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010æ\u0001R$\u0010Ì\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010Í\u0002R\u0015\u0010Ï\u0002\u001a\u00030«\u00018F¢\u0006\b\u001a\u0006\bÎ\u0002\u0010\u00ad\u0001R\u0013\u0010Ð\u0002\u001a\u00020&8F¢\u0006\u0007\u001a\u0005\bÐ\u0002\u0010FR\u0014\u0010S\u001a\u00030Ñ\u00028F¢\u0006\b\u001a\u0006\bÒ\u0002\u0010Ó\u0002R\u0015\u0010×\u0002\u001a\u00030Ô\u00028F¢\u0006\b\u001a\u0006\bÕ\u0002\u0010Ö\u0002R\u0013\u0010Ù\u0002\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\bØ\u0002\u0010[R\u0013\u0010Û\u0002\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\bÚ\u0002\u0010[R\u001e\u0010ß\u0002\u001a\t\u0012\u0005\u0012\u00030Ü\u00020d8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010Þ\u0002R\u001e\u0010ã\u0002\u001a\t\u0012\u0004\u0012\u0002030à\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010â\u0002R\u0016\u0010ä\u0002\u001a\u00020&8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bä\u0002\u0010FR\u001a\u0010è\u0002\u001a\u0005\u0018\u00010å\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bæ\u0002\u0010ç\u0002R\u0016\u0010ê\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bé\u0002\u0010[¨\u0006î\u0002"}, m26487d2 = {"Lcom/apple/android/music/library/LibraryDetailsViewModel;", "Lcom/apple/android/music/library/LibrarySortOptionsViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "getSearchResultsPageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "searchWordFilter", "", "setSearchWordFilter", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "args", "updateDownloadMusicMode", "(Landroid/os/Bundle;)V", "init", "loadData", "()V", "onNetworkChange", "", "error", "showError", "(I)V", "", "newCurrentPlayingPersistentIdId", "newCurrentPlayingId", "updateCurrentPlayingItem", "(JLjava/lang/String;)V", "", "isPlaying", "updateCurrentPlayingItemState", "(Z)V", "pos", "updateAdapterAtPos", "(IZ)V", "reinitializeLibrary", "onStart", "connectivity", "setConnectivity", "setRefreshLayoutState", "onDownloadedLibraryStateChanged", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "event", "onUpdateLibraryEvent", "(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V", "onCleared", "id", "", "", "getString", "(I[Ljava/lang/Object;)Ljava/lang/String;", "(I)Ljava/lang/String;", "isVisibleToUser", "setUserVisibleHint", "(ZLandroid/os/Bundle;)V", "position", "isSubHeaderPosition", "(I)Z", "resetSearch", "isShowSearchViewInList", "()Z", "persistentID", "getIndex", "(J)I", "reloadFromCloudServiceEvent", "Lcom/apple/android/music/model/CollectionItemView;", "getSeeMoreCollectionItemView", "()Lcom/apple/android/music/model/CollectionItemView;", "invalidateOptionsMenu", "favoriteArtist", "unfavoriteArtist", "isFavoritedArtist", "Landroid/app/Activity;", "context", "startStation", "(Landroid/app/Activity;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getDetailPageArtist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "registerLibrarySectionSearchResultsListener", "getSearchWordFilter", "()Ljava/lang/String;", "createSearchSession", "Lcom/apple/android/music/library/model/LibrarySections;", "detailTypeSection", "setupDetailPage", "(Lcom/apple/android/music/library/model/LibrarySections;)I", "shouldLoadData", "setupDetailPageWithSearchFilter", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "queryResult", "contentType", "subscribeAndHandleQueryResult", "(Lzh/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "mediaApiSearchResultsResponse", "onQueryResult", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemCount", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)I", "svQueryResults", "(Lcom/apple/android/medialibrary/results/l;I)V", "type", "shouldTurnOffFastScroller", "fastScrollerEnabled", "enableDisableFastScroller", "setupAlbumsDetailsPageForType", "setupAlbumsDetailsPageForTypeWithSearchFilter", "Lcom/apple/android/music/library/LibraryDetailsViewModel$a;", "attributesBuilder", "subscribeAndHandleAlbumSubsectionQueryResult", "(Lzh/m;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "getSubSectionAttributes", "()Lcom/apple/android/music/library/LibraryDetailsViewModel$a;", "onAlbumSubSectionQueryResult", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;)V", "count", "setupIndexListView", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "artistPid", "pageTitle", "updateStructureController", "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)V", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)V", "Lf9/b;", "dataSource", "(Lf9/b;Lcom/apple/android/medialibrary/results/l;)V", "(Lf9/b;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "setupResults", "(Lcom/apple/android/medialibrary/results/l;)V", "createDataSourceForLinearContent", "(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JLjava/lang/String;I)V", "createDataSource", "(Lcom/apple/android/medialibrary/results/l;ILjava/lang/String;JLjava/lang/String;)Lf9/b;", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;ILjava/lang/String;JLjava/lang/String;)Lf9/b;", "artistName", "createDataSourceWithMultipleSubsections", "(Ljava/lang/String;JLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V", "", "(Ljava/lang/String;JLjava/lang/String;I[Ljava/util/List;)V", "invalidateStructureController", "(Lf9/b;)V", "updateDataSourceCurrentPlayingItem", "artistAlbumQueryResults", "emptyResults", "showCombinedResultForArtist", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/library/LibraryDetailsViewModel$a;Z)V", "isUpdateCurrentPlayingItemInProgress", "awaitUpdateCurrentPlayingItemFinish", "isUpdateCurrentPlayingItemStateInProgress", "awaitUpdateCurrentPlayingItemStateFinish", "customizeErrorForPlaylist", MimeTypes.BASE_TYPE_TEXT, "showProgressLoader", "showContent", "hideProgressLoader", "getLibrarySection", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;I)Ljava/util/List;", "LN6/g;", "getSearchMediaParams", "()LN6/g;", "libraryQueryParams", "LN6/g$a;", "getSearchDownloadState", "(LN6/g;)LN6/g$a;", "isLibraryArtistFetchable", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "artistResponseResult", "isArtistFetchable", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z", "queryArtistForFavoriteStatusById", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "queryCmdForArtistFavoriteStatusDetailPage", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "queryCmdForArtistFetchableDetailPage", "isHasMixedContentTypes", "Z", "setHasMixedContentTypes", "isHasConnectivity", "setHasConnectivity", "Ljava/lang/String;", "getPageTitle", "setPageTitle", "Lf9/b;", "value", "previousDataSource", "getPreviousDataSource", "()Lf9/b;", "pageContentType", "I", "getPageContentType", "()I", "setPageContentType", "librarySearchAdamId", "getLibrarySearchAdamId", "setLibrarySearchAdamId", "pidToDetail", "J", "getPidToDetail", "()J", "setPidToDetail", "(J)V", "seeMoreTitle", "parentPidForNewPlaylists", "getParentPidForNewPlaylists", "setParentPidForNewPlaylists", "playbackFilterId", "getPlaybackFilterId", "setPlaybackFilterId", "playbackFilterContentType", "getPlaybackFilterContentType", "setPlaybackFilterContentType", "getPlaybackFilterContentType$annotations", "isDisableNonOfflineContent", "setDisableNonOfflineContent", "isLoadInProgress", "mostRecentlyEditedPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "turnOffFastScroller", "isFastScrollerEnabled", "setFastScrollerEnabled", "isReinitializeLibraryPending", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "queryHelper", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "LAh/a;", "compositeDisposable", "LAh/a;", "svQueryResultVersionNumber", "getSvQueryResultVersionNumber", "setSvQueryResultVersionNumber", "downloadsSvQueryResultVersionNumber", "getDownloadsSvQueryResultVersionNumber", "setDownloadsSvQueryResultVersionNumber", "adapterPosition", "getAdapterPosition", "setAdapterPosition", "isAddItemToPlaylistMode", "setAddItemToPlaylistMode", "artworkUrl", "getArtworkUrl", "setArtworkUrl", "artworkBgColor", "getArtworkBgColor", "setArtworkBgColor", "detailPageArtist", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "fastScrollerVisibleLiveData", "Landroidx/lifecycle/MutableLiveData;", "getFastScrollerVisibleLiveData", "isRefreshingLiveData", "refreshLayoutEnabledLiveData", "getRefreshLayoutEnabledLiveData", "errorPageButtonVisible", "getErrorPageButtonVisible", "disableArtistDetailPageHeaderLiveData", "getDisableArtistDetailPageHeaderLiveData", "setDisableArtistDetailPageHeaderLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "playlistsLoaderVisibleLiveData", "getPlaylistsLoaderVisibleLiveData", "setPlaylistsLoaderVisibleLiveData", "errorDescriptionVisible", "errorTitleLiveData", "getErrorTitleLiveData", "setErrorTitleLiveData", "errorDescriptionLiveData", "getErrorDescriptionLiveData", "setErrorDescriptionLiveData", "isErrorLayoutVisibleLiveData", "setErrorLayoutVisibleLiveData", "playlistLoaderTextLiveData", "getPlaylistLoaderTextLiveData", "playlistLoaderLiveData", "getPlaylistLoaderLiveData", "playlistErrorButtonLabelLiveData", "getPlaylistErrorButtonLabelLiveData", "dismissFragmentLiveData", "getDismissFragmentLiveData", "artistWithNoContentLiveData", "getArtistWithNoContentLiveData", "invalidateOptionMenuLiveData", "getInvalidateOptionMenuLiveData", "libraryResponse", "getLibraryResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "playlistTrackCount", "getPlaylistTrackCount", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "songsSearchQueryResultsIndices", "Lcom/apple/android/medialibrary/results/l;", "pageResultsLiveData", "LNj/r0;", "updateCurrentPlayingItemJob", "LNj/r0;", "updateCurrentPlayingItemStateJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/Pair;", "reportedPlayingTrack", "Ljava/util/concurrent/atomic/AtomicReference;", "librarySectionSearchResultsJob", "isArtistFetchableJob", "forceReloadData", "getForceReloadData", "setForceReloadData", "LNj/D;", "loadDataErrorHandler", "LNj/D;", "updateCurrentPlayingItemErrorHandler", "isDownloadedMusicMode", "setDownloadedMusicMode", "seeMoreCollectionItemView", "", "artistFetchableParams", "Ljava/util/Map;", "getParams", "params", "isAddMusicToPlaylistMode", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "resources", "getSearchViewQueryHint", "searchViewQueryHint", "getSearchViewContentDescription", "searchViewContentDescription", "Lcom/apple/android/medialibrary/results/SVMediaError;", "getReinitializeInstanceSingle", "()Lzh/m;", "reinitializeInstanceSingle", "LSh/a;", "getUpdateLibraryObserver", "()LSh/a;", "updateLibraryObserver", "isLibraryDownloadedMusicMode", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "currentLibraryState", "getFilterOnSearchWithNoResultsErrorDescription", "filterOnSearchWithNoResultsErrorDescription", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryDetailsViewModel extends LibrarySortOptionsViewModel {
    public static final int $stable = 8;
    private static final String TAG = "LibraryDetailsViewModel";
    private static final String VARIOUS_ARTIST = "Various Artists";
    private int adapterPosition;
    private final Map<String, String> artistFetchableParams;
    private final MutableLiveData<Boolean> artistWithNoContentLiveData;
    private int artworkBgColor;
    private String artworkUrl;
    private final C0135a compositeDisposable;
    private C18423b dataSource;
    private MediaEntity detailPageArtist;
    private MutableLiveData<Boolean> disableArtistDetailPageHeaderLiveData;
    private final MutableLiveData<Boolean> dismissFragmentLiveData;
    private int downloadsSvQueryResultVersionNumber;
    private MutableLiveData<String> errorDescriptionLiveData;
    private MutableLiveData<Boolean> errorDescriptionVisible;
    private final MutableLiveData<Boolean> errorPageButtonVisible;
    private MutableLiveData<String> errorTitleLiveData;
    private final MutableLiveData<Boolean> fastScrollerVisibleLiveData;
    private C1355a filterByEntity;
    private boolean forceReloadData;
    private final MutableLiveData<Integer> invalidateOptionMenuLiveData;
    private boolean isAddItemToPlaylistMode;
    private boolean isArtistFetchable;
    private InterfaceC4124r0 isArtistFetchableJob;
    private boolean isDisableNonOfflineContent;
    private boolean isDownloadedMusicMode;
    private MutableLiveData<Boolean> isErrorLayoutVisibleLiveData;
    private boolean isFastScrollerEnabled;
    private boolean isHasConnectivity;
    private boolean isHasMixedContentTypes;
    private boolean isLoadInProgress;
    private final MutableLiveData<Boolean> isRefreshingLiveData;
    private boolean isReinitializeLibraryPending;
    private final MutableLiveData<C11590T0<C18423b>> libraryResponse;
    private String librarySearchAdamId;
    private InterfaceC4124r0 librarySectionSearchResultsJob;
    private final InterfaceC4046D loadDataErrorHandler;
    private CollectionItemView mostRecentlyEditedPlaylist;
    private int pageContentType;
    private MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> pageResultsLiveData;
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
    private C18423b previousDataSource;
    private LibraryQueryHelper queryHelper;
    private final MutableLiveData<Boolean> refreshLayoutEnabledLiveData;
    private final AtomicReference<Pair<Long, String>> reportedPlayingTrack;
    private MediaApiSearchSession searchSession;
    private String searchWordFilter;
    private CollectionItemView seeMoreCollectionItemView;
    private String seeMoreTitle;
    private AbstractC10525l songsSearchQueryResultsIndices;
    private int svQueryResultVersionNumber;
    private boolean turnOffFastScroller;
    private final InterfaceC4046D updateCurrentPlayingItemErrorHandler;
    private InterfaceC4124r0 updateCurrentPlayingItemJob;
    private InterfaceC4124r0 updateCurrentPlayingItemStateJob;

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12576a {

        /* JADX INFO: renamed from: a */
        public long f44893a;

        /* JADX INFO: renamed from: b */
        public String f44894b;
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12578c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44895a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f44896b;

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
            f44895a = iArr;
            int[] iArr2 = new int[C10521h.a.values().length];
            try {
                iArr2[C10521h.a.InitialLoadContainersFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[C10521h.a.InitialLoadItemsFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            f44896b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12579d extends CommonHeaderCollectionItem {
        public C12579d(String str) {
            super(str);
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 39;
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getId() {
            String librarySearchAdamId = LibraryDetailsViewModel.this.getLibrarySearchAdamId();
            C19981l.m26522d(librarySearchAdamId);
            return librarySearchAdamId;
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
        public final long getPersistentId() {
            return LibraryDetailsViewModel.this.getPidToDetail();
        }

        @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getSubTitle() {
            String pageTitle = LibraryDetailsViewModel.this.getPageTitle();
            C19981l.m26522d(pageTitle);
            return pageTitle;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel$isLibraryArtistFetchable$1", m24904f = "LibraryDetailsViewModel.kt", m24905l = {1738}, m24906m = "invokeSuspend")
    public static final class C12580e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44898a;

        /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryDetailsViewModel f44900a;

            public a(LibraryDetailsViewModel libraryDetailsViewModel) {
                this.f44900a = libraryDetailsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    LibraryDetailsViewModel libraryDetailsViewModel = this.f44900a;
                    libraryDetailsViewModel.isArtistFetchable = libraryDetailsViewModel.isArtistFetchable(mediaApiResponse);
                    String unused = LibraryDetailsViewModel.TAG;
                    boolean unused2 = libraryDetailsViewModel.isArtistFetchable;
                    libraryDetailsViewModel.getDisableArtistDetailPageHeaderLiveData().postValue(Boolean.valueOf(!libraryDetailsViewModel.isArtistFetchable));
                }
                return Unit.f64582a;
            }
        }

        public C12580e(Continuation<? super C12580e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new C12580e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12580e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44898a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(libraryDetailsViewModel.queryCmdForArtistFetchableDetailPage().build());
                a aVar = new a(libraryDetailsViewModel);
                this.f44898a = 1;
                if (interfaceC4864gQueryEntityWithFlow.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel$loadData$1", m24904f = "LibraryDetailsViewModel.kt", m24905l = {316, 317}, m24906m = "invokeSuspend")
    public static final class C12581f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaLibrary f44901a;

        /* JADX INFO: renamed from: b */
        public int f44902b;

        public C12581f(Continuation<? super C12581f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new C12581f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12581f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0087  */
        /* JADX WARN: Code duplicated, block: B:36:0x008d  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            MediaLibrary mediaLibraryM15114d0;
            MediaLibrary mediaLibrary;
            MediaLibrary.MediaLibraryState mediaLibraryStateState;
            C10521h c10521hMo15080c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44902b;
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    libraryDetailsViewModel.showError(3);
                } else if (((C10503a) mediaLibraryM15114d0).f38372h == MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED && libraryDetailsViewModel.detailTypeSection == LibrarySections.PLAYLISTS) {
                    libraryDetailsViewModel.showError(1);
                } else if (libraryDetailsViewModel.shouldLoadData()) {
                    libraryDetailsViewModel.hideProgressLoader();
                    libraryDetailsViewModel.isLoadInProgress = true;
                    this.f44901a = mediaLibraryM15114d0;
                    this.f44902b = 1;
                    if (libraryDetailsViewModel.setupDetailPage(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                return Unit.f64582a;
            }
            if (i10 == 1) {
                MediaLibrary mediaLibrary2 = this.f44901a;
                C8541r.m11034b(obj);
                mediaLibraryM15114d0 = mediaLibrary2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaLibrary = this.f44901a;
                C8541r.m11034b(obj);
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            if (((Boolean) obj).booleanValue()) {
                if (libraryDetailsViewModel.detailTypeSection == LibrarySections.PLAYLISTS) {
                    mediaLibraryStateState = mediaLibrary.state();
                    c10521hMo15080c = mediaLibrary.mo15080c();
                    if (mediaLibraryStateState == MediaLibrary.MediaLibraryState.ERROR && c10521hMo15080c != null) {
                        if (c10521hMo15080c.f38417a == C10521h.a.InitialLoadContainersFailed) {
                            libraryDetailsViewModel.showError(4);
                            return Unit.f64582a;
                        }
                    }
                }
                libraryDetailsViewModel.showError(3);
            }
            return Unit.f64582a;
            AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty = LibraryQueryHelper.isEntityEmpty(libraryDetailsViewModel.detailTypeSection, !libraryDetailsViewModel.getIsAddItemToPlaylistMode() && libraryDetailsViewModel.getIsDownloadedMusicMode());
            this.f44901a = mediaLibraryM15114d0;
            this.f44902b = 2;
            Object objM19376a = C15515P0.m19376a(abstractC25927mIsEntityEmpty, this);
            if (objM19376a != enumC18475a) {
                MediaLibrary mediaLibrary3 = mediaLibraryM15114d0;
                obj = objM19376a;
                mediaLibrary = mediaLibrary3;
                C19981l.m26524f(obj, "toSuspendable(...)");
                if (((Boolean) obj).booleanValue()) {
                    if (libraryDetailsViewModel.detailTypeSection == LibrarySections.PLAYLISTS) {
                        mediaLibraryStateState = mediaLibrary.state();
                        c10521hMo15080c = mediaLibrary.mo15080c();
                        if (mediaLibraryStateState == MediaLibrary.MediaLibraryState.ERROR) {
                            if (c10521hMo15080c.f38417a == C10521h.a.InitialLoadContainersFailed) {
                                libraryDetailsViewModel.showError(4);
                                return Unit.f64582a;
                            }
                        }
                    }
                    libraryDetailsViewModel.showError(3);
                }
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel", m24904f = "LibraryDetailsViewModel.kt", m24905l = {509}, m24906m = "onQueryResult")
    public static final class C12582g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public LibraryDetailsViewModel f44904a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f44905b;

        /* JADX INFO: renamed from: d */
        public int f44907d;

        public C12582g(Continuation<? super C12582g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f44905b = obj;
            this.f44907d |= Integer.MIN_VALUE;
            return LibraryDetailsViewModel.this.onQueryResult(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel$queryArtistForFavoriteStatusById$1", m24904f = "LibraryDetailsViewModel.kt", m24905l = {1765}, m24906m = "invokeSuspend")
    public static final class C12583h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44908a;

        /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryDetailsViewModel f44910a;

            public a(LibraryDetailsViewModel libraryDetailsViewModel) {
                this.f44910a = libraryDetailsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaEntity[] data2;
                MediaEntity mediaEntity;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                String unused = LibraryDetailsViewModel.TAG;
                if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data2)) != null) {
                    mediaEntity.getTitle();
                }
                MediaEntity mediaEntity2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                LibraryDetailsViewModel libraryDetailsViewModel = this.f44910a;
                libraryDetailsViewModel.detailPageArtist = mediaEntity2;
                libraryDetailsViewModel.invalidateOptionsMenu();
                return Unit.f64582a;
            }
        }

        public C12583h(Continuation<? super C12583h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new C12583h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12583h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44908a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(libraryDetailsViewModel.queryCmdForArtistFavoriteStatusDetailPage().build());
                a aVar = new a(libraryDetailsViewModel);
                this.f44908a = 1;
                if (interfaceC4864gQueryEntityWithFlow.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel$registerLibrarySectionSearchResultsListener$1", m24904f = "LibraryDetailsViewModel.kt", m24905l = {C13449BR.imageAspectRatio}, m24906m = "invokeSuspend")
    public static final class C12584i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44911a;

        /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryDetailsViewModel f44913a;

            public a(LibraryDetailsViewModel libraryDetailsViewModel) {
                this.f44913a = libraryDetailsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
                Error error = mediaApiSearchResultsResponse.getError();
                LibraryDetailsViewModel libraryDetailsViewModel = this.f44913a;
                if (error != null) {
                    C4060K.m6151c(Log.d(LibraryDetailsViewModel.TAG, "ERROR on Search library query. pageContentType: " + libraryDetailsViewModel.getPageContentType()));
                } else {
                    String unused = LibraryDetailsViewModel.TAG;
                    if (!libraryDetailsViewModel.isShowAlbumsListForContentType) {
                        Object objOnQueryResult = libraryDetailsViewModel.onQueryResult(mediaApiSearchResultsResponse, libraryDetailsViewModel.getPageContentType(), continuation);
                        return objOnQueryResult == EnumC18475a.COROUTINE_SUSPENDED ? objOnQueryResult : Unit.f64582a;
                    }
                    libraryDetailsViewModel.onAlbumSubSectionQueryResult(mediaApiSearchResultsResponse, libraryDetailsViewModel.getSubSectionAttributes());
                }
                return Unit.f64582a;
            }
        }

        public C12584i(Continuation<? super C12584i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new C12584i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12584i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4879n0<MediaApiSearchResultsResponse> interfaceC4879n0SearchResultsResponseSharedFlow;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44911a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
                MediaApiSearchSession mediaApiSearchSession = libraryDetailsViewModel.searchSession;
                if (mediaApiSearchSession == null || (interfaceC4879n0SearchResultsResponseSharedFlow = mediaApiSearchSession.searchResultsResponseSharedFlow()) == null) {
                    return Unit.f64582a;
                }
                a aVar = new a(libraryDetailsViewModel);
                this.f44911a = 1;
                if (interfaceC4879n0SearchResultsResponseSharedFlow.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12585j<T, R> implements InterfaceC0875g {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LibraryQueryHelper f44915b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f44916c;

        public C12585j(LibraryQueryHelper libraryQueryHelper, long j10) {
            this.f44915b = libraryQueryHelper;
            this.f44916c = j10;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            AbstractC10525l recentQueryResults = (AbstractC10525l) obj;
            C19981l.m26525g(recentQueryResults, "recentQueryResults");
            LibraryDetailsViewModel.this.mostRecentlyEditedPlaylist = recentQueryResults.getItemAtIndex(0);
            return this.f44915b.getLibraryPlaylists(this.f44916c, C10076o.m14390t(C3921i.b.USER_CREATED_PLAYLISTS, C3921i.b.COLLABORATIVE_PLAYLISTS));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12586k implements InterfaceC0873e<AbstractC10525l> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f44918b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C12576a f44919c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC10525l f44920d;

        public C12586k(boolean z10, C12576a c12576a, AbstractC10525l abstractC10525l) {
            this.f44918b = z10;
            this.f44919c = c12576a;
            this.f44920d = abstractC10525l;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(AbstractC10525l abstractC10525l) {
            AbstractC10525l artistVideosQueryResult = abstractC10525l;
            C19981l.m26525g(artistVideosQueryResult, "artistVideosQueryResult");
            String unused = LibraryDetailsViewModel.TAG;
            artistVideosQueryResult.toString();
            int itemCount = artistVideosQueryResult.getItemCount();
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            AbstractC10525l abstractC10525l2 = this.f44920d;
            C12576a c12576a = this.f44919c;
            if (itemCount != 0) {
                String unused2 = LibraryDetailsViewModel.TAG;
                artistVideosQueryResult.getItemCount();
                libraryDetailsViewModel.getPageTitle();
                libraryDetailsViewModel.createDataSourceWithMultipleSubsections(libraryDetailsViewModel.getPageTitle(), c12576a.f44893a, c12576a.f44894b, libraryDetailsViewModel.sectionToDetail, abstractC10525l2, artistVideosQueryResult);
                return;
            }
            String unused3 = LibraryDetailsViewModel.TAG;
            libraryDetailsViewModel.getPageTitle();
            artistVideosQueryResult.release();
            if (this.f44918b) {
                libraryDetailsViewModel.getArtistWithNoContentLiveData().postValue(Boolean.TRUE);
                return;
            }
            String pageTitle = libraryDetailsViewModel.getPageTitle();
            long j10 = c12576a.f44893a;
            String str = c12576a.f44894b;
            int i10 = libraryDetailsViewModel.sectionToDetail;
            C19981l.m26522d(abstractC10525l2);
            libraryDetailsViewModel.createDataSourceWithMultipleSubsections(pageTitle, j10, str, i10, abstractC10525l2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12587l extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryDetailsViewModel.TAG;
            String unused2 = LibraryDetailsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12588m extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryDetailsViewModel.TAG;
            String unused2 = LibraryDetailsViewModel.TAG;
            Objects.toString(th2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12589n<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12576a f44922b;

        public C12589n(C12576a c12576a) {
            this.f44922b = c12576a;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            LibraryDetailsViewModel.this.onAlbumSubSectionQueryResult((AbstractC10525l) obj, this.f44922b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel", m24904f = "LibraryDetailsViewModel.kt", m24905l = {497}, m24906m = "subscribeAndHandleQueryResult")
    public static final class C12590o extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public LibraryDetailsViewModel f44923a;

        /* JADX INFO: renamed from: b */
        public int f44924b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f44925c;

        /* JADX INFO: renamed from: e */
        public int f44927e;

        public C12590o(Continuation<? super C12590o> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f44925c = obj;
            this.f44927e |= Integer.MIN_VALUE;
            return LibraryDetailsViewModel.this.subscribeAndHandleQueryResult(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItem$1", m24904f = "LibraryDetailsViewModel.kt", m24905l = {1142}, m24906m = "invokeSuspend")
    public static final class C12591p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44928a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f44930c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44931d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12591p(long j10, String str, Continuation<? super C12591p> continuation) {
            super(2, continuation);
            this.f44930c = j10;
            this.f44931d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new C12591p(this.f44930c, this.f44931d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12591p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String currentPlaybackId;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44928a;
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (libraryDetailsViewModel.isUpdateCurrentPlayingItemStateInProgress()) {
                    this.f44928a = 1;
                    if (libraryDetailsViewModel.awaitUpdateCurrentPlayingItemStateFinish(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (libraryDetailsViewModel.getCurrentPlaybackPersistentId() != 0 || ((currentPlaybackId = libraryDetailsViewModel.getCurrentPlaybackId()) != null && currentPlaybackId.length() != 0)) {
                C18423b c18423b = libraryDetailsViewModel.dataSource;
                Integer num = c18423b != null ? new Integer(c18423b.m24579p(libraryDetailsViewModel.getCurrentPlaybackPersistentId(), libraryDetailsViewModel.getCurrentPlaybackId())) : null;
                if (num != null) {
                    libraryDetailsViewModel.updateAdapterAtPos(num.intValue(), false);
                }
            }
            C18423b c18423b2 = libraryDetailsViewModel.dataSource;
            if (c18423b2 != null) {
                c18423b2.f59554H = this.f44930c;
            }
            C18423b c18423b3 = libraryDetailsViewModel.dataSource;
            if (c18423b3 != null) {
                c18423b3.f59555L = this.f44931d;
            }
            libraryDetailsViewModel.updateCurrentPlayingItemState(true);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItemState$1", m24904f = "LibraryDetailsViewModel.kt", m24905l = {1173}, m24906m = "invokeSuspend")
    public static final class C12592q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44932a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f44934c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12592q(boolean z10, Continuation<? super C12592q> continuation) {
            super(2, continuation);
            this.f44934c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryDetailsViewModel.this.new C12592q(this.f44934c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12592q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44932a;
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (libraryDetailsViewModel.isUpdateCurrentPlayingItemInProgress()) {
                    this.f44932a = 1;
                    if (libraryDetailsViewModel.awaitUpdateCurrentPlayingItemFinish(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C18423b c18423b = libraryDetailsViewModel.dataSource;
            long j10 = c18423b != null ? c18423b.f59554H : 0L;
            C18423b c18423b2 = libraryDetailsViewModel.dataSource;
            String str = c18423b2 != null ? c18423b2.f59555L : null;
            C18423b c18423b3 = libraryDetailsViewModel.dataSource;
            Integer num = c18423b3 != null ? new Integer(c18423b3.m24579p(j10, str)) : null;
            String unused = LibraryDetailsViewModel.TAG;
            C18423b c18423b4 = libraryDetailsViewModel.dataSource;
            boolean z10 = this.f44934c;
            if (c18423b4 != null) {
                c18423b4.f59556M = z10;
            }
            if (num != null) {
                libraryDetailsViewModel.updateAdapterAtPos(num.intValue(), z10);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryDetailsViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12593r extends AbstractC6205a<UpdateLibraryEvent> {
        public C12593r() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            String unused = LibraryDetailsViewModel.TAG;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object obj) {
            UpdateLibraryEvent updateLibraryEvent = (UpdateLibraryEvent) obj;
            C19981l.m26525g(updateLibraryEvent, "updateLibraryEvent");
            LibraryDetailsViewModel.this.onUpdateLibraryEvent(updateLibraryEvent);
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            String unused = LibraryDetailsViewModel.TAG;
            e10.toString();
        }
    }

    public LibraryDetailsViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c) {
        super(interfaceC15614a, interfaceC15614a2, libraryViewModel, interfaceC15616c);
        this.compositeDisposable = new C0135a();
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
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.loadDataErrorHandler = new C12587l(aVar);
        this.updateCurrentPlayingItemErrorHandler = new C12588m(aVar);
        this.artistFetchableParams = C10056H.m14325t(new Pair("art[artists:url]", "c"), new Pair("omit[resource]", "autos"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitUpdateCurrentPlayingItemFinish(Continuation<? super Unit> continuation) {
        InterfaceC4124r0 interfaceC4124r0 = this.updateCurrentPlayingItemJob;
        if (interfaceC4124r0 == null) {
            return Unit.f64582a;
        }
        Object objMo6130L = interfaceC4124r0.mo6130L(continuation);
        return objMo6130L == EnumC18475a.COROUTINE_SUSPENDED ? objMo6130L : Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitUpdateCurrentPlayingItemStateFinish(Continuation<? super Unit> continuation) {
        InterfaceC4124r0 interfaceC4124r0 = this.updateCurrentPlayingItemStateJob;
        if (interfaceC4124r0 == null) {
            return Unit.f64582a;
        }
        Object objMo6130L = interfaceC4124r0.mo6130L(continuation);
        return objMo6130L == EnumC18475a.COROUTINE_SUSPENDED ? objMo6130L : Unit.f64582a;
    }

    private final C18423b createDataSource(AbstractC10525l svQueryResults, int type, String artistId, long artistPid, String pageTitle) {
        C18423b c18425d;
        this.isHasMixedContentTypes = false;
        if (type != 26 && type != 27) {
            switch (type) {
                case 1:
                case 3:
                case 5:
                    c18425d = new C18425d(getContext(), svQueryResults, !isAddMusicToPlaylistMode(), true, pageTitle, type);
                    break;
                case 2:
                    c18425d = new C18425d(getContext(), svQueryResults, !isAddMusicToPlaylistMode(), false, pageTitle, type);
                    break;
                case 4:
                case 8:
                    c18425d = new C18423b(getContext(), svQueryResults, this.pageTitle, type);
                    break;
                case 6:
                case 7:
                    c18425d = new C18425d(getContext(), svQueryResults, false, true, pageTitle, type);
                    break;
                default:
                    c18425d = null;
                    break;
            }
        } else {
            C18427f c18427f = new C18427f(getContext(), svQueryResults, false, isAddMusicToPlaylistMode(), false, pageTitle, type);
            c18425d = c18427f;
            if (artistId != null) {
                c18425d = c18427f;
                if (artistId.length() > 0) {
                    c18425d = c18427f;
                    if (!"0".equals(artistId)) {
                        c18427f.f59590e0 = pageTitle;
                        c18427f.f59588c0 = artistPid;
                        c18427f.f59589d0 = artistId;
                        c18425d = c18427f;
                    }
                }
            }
        }
        boolean z10 = getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC;
        if (type == 4 && !isAddMusicToPlaylistMode()) {
            LibrarySections librarySections = LibrarySections.PLAYLISTS;
        }
        if (!isAddMusicToPlaylistMode() && this.detailTypeSection != LibrarySections.MADEFORYOU && !z10 && c18425d != null) {
            CollectionItemView collectionItemView = this.mostRecentlyEditedPlaylist;
            AbstractC10525l abstractC10525l = c18425d.f59566c;
            if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
                c18425d.f59573k = collectionItemView;
            }
        }
        return c18425d;
    }

    private final void createDataSourceForLinearContent(AbstractC10525l svQueryResults, String pageTitle, long artistPid, String artistId, int type) {
        updateStructureController(createDataSource(svQueryResults, type, artistId, artistPid, pageTitle), svQueryResults);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createDataSourceWithMultipleSubsections(String artistName, long artistPid, String artistId, int type, AbstractC10525l... svQueryResults) {
        C18427f c18427f;
        int length = svQueryResults.length;
        if (svQueryResults.length < 2) {
            c18427f = new C18427f(getContext(), svQueryResults[0], !isAddMusicToPlaylistMode(), true, true, this.pageTitle, type);
            this.isHasMixedContentTypes = false;
        } else {
            C18424c c18424c = new C18424c(getContext(), !isAddMusicToPlaylistMode(), this.pageTitle, type, (AbstractC10525l[]) Arrays.copyOf(svQueryResults, svQueryResults.length));
            c18424c.f59557Q = isAddMusicToPlaylistMode();
            this.isHasMixedContentTypes = true;
            c18427f = c18424c;
        }
        if (artistId != null && artistId.length() != 0 && !"0".equals(artistId) && this.isHasConnectivity) {
            c18427f.f59590e0 = artistName;
            c18427f.f59588c0 = artistPid;
            c18427f.f59589d0 = artistId;
        }
        setupResults(svQueryResults[0]);
        invalidateStructureController(c18427f);
    }

    private final void createSearchSession() {
        if (this.searchSession == null) {
            this.searchSession = MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(MediaApiRepositoryHolder.INSTANCE.getInstance(), MediaApiRepository.SearchSessionType.LIBRARY, C9161c0.m12808a(this), null, 4, null);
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
        switch (librarySections == null ? -1 : C12578c.f44895a[librarySections.ordinal()]) {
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

    private final AbstractC25927m<SVMediaError> getReinitializeInstanceSingle() {
        String str = TAG;
        Objects.toString(C10503a.m15114d0());
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return AbstractC25927m.m32286e(new Throwable(C0002c.m10d(str, " : reinitializeInstanceSingle: MediaLibrary is null")));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return ((C10503a) mediaLibraryM15114d0).m15122c0(AppleMusicApplication.C10541a.m15193a());
    }

    private final InterfaceC3919g.a getSearchDownloadState(InterfaceC3919g libraryQueryParams) {
        InterfaceC3919g.a downloadState;
        if (!(libraryQueryParams instanceof C3913a)) {
            return (libraryQueryParams == null || (downloadState = libraryQueryParams.getDownloadState()) == null) ? InterfaceC3919g.a.None : downloadState;
        }
        InterfaceC3919g.a aVar = ((C3913a) libraryQueryParams).f13298r;
        C19981l.m26522d(aVar);
        return aVar;
    }

    private final InterfaceC3919g getSearchMediaParams() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
        LibrarySections librarySections = this.detailTypeSection;
        LibrarySections librarySections2 = LibrarySections.SONGS;
        if (librarySections == librarySections2) {
            aVar.f13342a = LibraryQueryHelper.getLibrarySectionSortDescriptor(librarySections2);
        } else if (librarySections == LibrarySections.COMPILATIONS) {
            C3918f.b collectionType = C3918f.b.CollectionTypeCompilation;
            C19981l.m26525g(collectionType, "collectionType");
            aVar.f13322o = collectionType;
        }
        return new C3918f(aVar);
    }

    private final String getSearchWordFilter() {
        return this.searchWordFilter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C12576a getSubSectionAttributes() {
        int i10 = this.sectionToDetail;
        if (i10 == 6) {
            C12576a c12576a = new C12576a();
            c12576a.f44893a = this.pidToDetail;
            c12576a.f44894b = this.librarySearchAdamId;
            return c12576a;
        }
        if (i10 == 7) {
            return new C12576a();
        }
        if (i10 == 8) {
            return new C12576a();
        }
        if (i10 == 26) {
            C12576a c12576a2 = new C12576a();
            c12576a2.f44893a = this.pidToDetail;
            c12576a2.f44894b = this.librarySearchAdamId;
            return c12576a2;
        }
        if (i10 != 33) {
            return null;
        }
        C12576a c12576a3 = new C12576a();
        c12576a3.f44893a = this.pidToDetail;
        c12576a3.f44894b = this.librarySearchAdamId;
        return c12576a3;
    }

    private final AbstractC6205a<UpdateLibraryEvent> getUpdateLibraryObserver() {
        C12593r c12593r = new C12593r();
        this.compositeDisposable.mo316c(c12593r);
        return c12593r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressLoader() {
        this.playlistsLoaderVisibleLiveData.postValue(Boolean.FALSE);
    }

    private final void invalidateStructureController(C18423b dataSource) {
        updateDataSourceCurrentPlayingItem(dataSource);
        if (this.libraryResponse.getValue() != null) {
            C11590T0<C18423b> value = this.libraryResponse.getValue();
            if ((value != null ? value.f41892c : null) != dataSource) {
                C11590T0<C18423b> value2 = this.libraryResponse.getValue();
                this.previousDataSource = value2 != null ? value2.f41892c : null;
                this.dataSource = dataSource;
            }
        } else {
            this.dataSource = dataSource;
        }
        Thread.currentThread().getName();
        this.libraryResponse.postValue(new C11590T0<>(EnumC11592U0.SUCCESS, dataSource, null));
        this.artistWithNoContentLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isArtistFetchable(MediaApiResponse artistResponseResult) {
        MediaEntity[] data;
        MediaEntity[] data2;
        Error[] errors;
        Error error;
        Integer status;
        if (artistResponseResult != null && (errors = artistResponseResult.getErrors()) != null && (error = (Error) C10075n.m14359S(errors)) != null && (status = error.getStatus()) != null && status.intValue() == 404) {
            return false;
        }
        MediaEntity mediaEntity = (artistResponseResult == null || (data2 = artistResponseResult.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data2);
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
        InterfaceC4124r0 interfaceC4124r0;
        if (C19981l.m26521c(this.pageTitle, VARIOUS_ARTIST)) {
            InterfaceC4124r0 interfaceC4124r1 = this.isArtistFetchableJob;
            if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.isArtistFetchableJob) != null) {
                interfaceC4124r0.mo6132a(null);
            }
            this.isArtistFetchableJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12580e(null), 3);
        }
    }

    private final boolean isLibraryDownloadedMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUpdateCurrentPlayingItemInProgress() {
        InterfaceC4124r0 interfaceC4124r0 = this.updateCurrentPlayingItemJob;
        return interfaceC4124r0 != null && interfaceC4124r0.isActive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUpdateCurrentPlayingItemStateInProgress() {
        InterfaceC4124r0 interfaceC4124r0 = this.updateCurrentPlayingItemStateJob;
        return interfaceC4124r0 != null && interfaceC4124r0.isActive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAlbumSubSectionQueryResult(AbstractC10525l svQueryResults, C12576a attributesBuilder) {
        this.isLoadInProgress = false;
        boolean z10 = svQueryResults == null || svQueryResults.getItemCount() == 0;
        long j10 = attributesBuilder.f44893a;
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
            createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f44893a, attributesBuilder.f44894b, i11, svQueryResults);
            setupIndexListView(svQueryResults != null ? svQueryResults.getItemCount() : 0);
        } else if (i11 == 26) {
            createDataSourceForLinearContent(svQueryResults, this.seeMoreTitle, attributesBuilder.f44893a, attributesBuilder.f44894b, 27);
        } else if (i11 != 33) {
            createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f44893a, attributesBuilder.f44894b, i11, svQueryResults);
        } else {
            createDataSourceForLinearContent(svQueryResults, this.seeMoreTitle, attributesBuilder.f44893a, attributesBuilder.f44894b, 26);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object onQueryResult(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int i10, Continuation<? super Unit> continuation) {
        C12582g c12582g;
        LibraryDetailsViewModel libraryDetailsViewModel;
        List<MediaEntity> list;
        if (continuation instanceof C12582g) {
            c12582g = (C12582g) continuation;
            int i11 = c12582g.f44907d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12582g.f44907d = i11 - Integer.MIN_VALUE;
            } else {
                c12582g = new C12582g(continuation);
            }
        } else {
            c12582g = new C12582g(continuation);
        }
        C12582g c12582g2 = c12582g;
        Object objM25759m = c12582g2.f44905b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c12582g2.f44907d;
        boolean z10 = false;
        if (i12 == 0) {
            C8541r.m11034b(objM25759m);
            this.turnOffFastScroller = shouldTurnOffFastScroller(i10);
            updateStructureController$default(this, mediaApiSearchResultsResponse, i10, (String) null, 0L, (String) null, 28, (Object) null);
            C18423b c18423b = this.dataSource;
            if (c18423b != null && (list = c18423b.f59568e) != null) {
                new Integer(list.size());
            }
            if (isTopLibrarySection()) {
                C18423b c18423b2 = this.dataSource;
                List<MediaEntity> list2 = c18423b2 != null ? c18423b2.f59568e : null;
                if (list2 == null || list2.isEmpty()) {
                    LibrarySections librarySections = this.detailTypeSection;
                    if (librarySections != null) {
                        C19412Y c19412y = C19412Y.f62180a;
                        c12582g2.f44904a = this;
                        c12582g2.f44907d = 1;
                        objM25759m = c19412y.m25759m(librarySections, c12582g2);
                        if (objM25759m == enumC18475a) {
                            return enumC18475a;
                        }
                        libraryDetailsViewModel = this;
                    } else {
                        libraryDetailsViewModel = this;
                    }
                    if (z10) {
                        libraryDetailsViewModel.showError(6);
                    }
                    return Unit.f64582a;
                }
                libraryDetailsViewModel.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
                return Unit.f64582a;
            }
            libraryDetailsViewModel = this;
            libraryDetailsViewModel.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
            return Unit.f64582a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        libraryDetailsViewModel = c12582g2.f44904a;
        C8541r.m11034b(objM25759m);
        if (((Boolean) objM25759m).booleanValue()) {
            z10 = true;
        }
        if (z10) {
            libraryDetailsViewModel.showError(6);
        } else {
            libraryDetailsViewModel.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
        }
        return Unit.f64582a;
    }

    private final void queryArtistForFavoriteStatusById() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12583h(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistFavoriteStatusDetailPage() {
        Artist artist = new Artist();
        artist.setId(this.librarySearchAdamId);
        artist.setType(Type.ARTISTS.getType());
        artist.setPersistentId(this.pidToDetail);
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new C3914b(new C3914b.a())).withSources(C10060L.m14334q(2)).withQueryOnlyEntityMetadata(true).withQueryResults(true);
        return builderForEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistFetchableDetailPage() {
        Artist artist = new Artist();
        artist.setId(this.librarySearchAdamId);
        artist.setType(Type.ARTISTS.getType());
        artist.setPersistentId(this.pidToDetail);
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new C3914b(new C3914b.a())).withUrlQueryParams(this.artistFetchableParams).withSources(C10060L.m14334q(1)).ignoreCache(false).withQueryResults(false);
        return builderForEntity;
    }

    private final void registerLibrarySectionSearchResultsListener() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.librarySectionSearchResultsJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.librarySectionSearchResultsJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.librarySectionSearchResultsJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12584i(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reinitializeLibrary$lambda$10(LibraryDetailsViewModel libraryDetailsViewModel, Throwable th2) {
        libraryDetailsViewModel.hideProgressLoader();
        libraryDetailsViewModel.showError(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reinitializeLibrary$lambda$9(LibraryDetailsViewModel libraryDetailsViewModel, SVMediaError initializeError) {
        C19981l.m26525g(initializeError, "initializeError");
        libraryDetailsViewModel.hideProgressLoader();
        if (initializeError.code() != SVMediaError.EnumC10513a.NoError) {
            Objects.toString(initializeError.code());
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
            C10521h c10521h = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38386v : null;
            if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || c10521h == null) {
                return;
            }
            if (c10521h.f38417a == C10521h.a.InitialLoadContainersFailed) {
                libraryDetailsViewModel.showError(4);
            }
        }
    }

    private final void setupAlbumsDetailsPageForType() {
        AbstractC25927m<AbstractC10525l> artistAlbums;
        int i10 = this.sectionToDetail;
        if (i10 == 6) {
            this.pageContentType = 3;
            LibraryQueryHelper libraryQueryHelper = this.queryHelper;
            artistAlbums = libraryQueryHelper != null ? libraryQueryHelper.getArtistAlbums(this.pidToDetail) : null;
            C12576a c12576a = new C12576a();
            c12576a.f44893a = this.pidToDetail;
            c12576a.f44894b = this.librarySearchAdamId;
            subscribeAndHandleAlbumSubsectionQueryResult(artistAlbums, c12576a);
            return;
        }
        if (i10 == 7) {
            this.pageContentType = 3;
            LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
            subscribeAndHandleAlbumSubsectionQueryResult(libraryQueryHelper2 != null ? libraryQueryHelper2.getComposerAlbums(this.pidToDetail) : null, new C12576a());
            return;
        }
        if (i10 == 8) {
            this.pageContentType = 3;
            LibraryQueryHelper libraryQueryHelper3 = this.queryHelper;
            subscribeAndHandleAlbumSubsectionQueryResult(libraryQueryHelper3 != null ? libraryQueryHelper3.getGenreAlbums(this.pidToDetail) : null, new C12576a());
            return;
        }
        if (i10 == 26) {
            this.pageContentType = 27;
            LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
            artistAlbums = libraryQueryHelper4 != null ? libraryQueryHelper4.getSeasonEpisodes(this.pidToDetail) : null;
            C12576a c12576a2 = new C12576a();
            c12576a2.f44893a = this.pidToDetail;
            c12576a2.f44894b = this.librarySearchAdamId;
            subscribeAndHandleAlbumSubsectionQueryResult(artistAlbums, c12576a2);
            return;
        }
        if (i10 != 33) {
            return;
        }
        this.pageContentType = 26;
        LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
        artistAlbums = libraryQueryHelper5 != null ? libraryQueryHelper5.getShowSeasons(this.pidToDetail) : null;
        C12576a c12576a3 = new C12576a();
        c12576a3.f44893a = this.pidToDetail;
        c12576a3.f44894b = this.librarySearchAdamId;
        subscribeAndHandleAlbumSubsectionQueryResult(artistAlbums, c12576a3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    private final void setupAlbumsDetailsPageForTypeWithSearchFilter() {
        C3651d c3651dM2311h;
        C3651d c3651d;
        String str;
        MediaApiSearchSession mediaApiSearchSession;
        int i10 = this.sectionToDetail;
        InterfaceC3919g artistAlbumsParams = null;
        if (i10 != 6) {
            if (i10 == 7) {
                this.pageContentType = 3;
                c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeComposer, C3651d.b.ID_TYPE_PID, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper = this.queryHelper;
                if (libraryQueryHelper != null) {
                    artistAlbumsParams = libraryQueryHelper.getComposerAlbumsParams();
                }
            } else if (i10 == 8) {
                this.pageContentType = 3;
                c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeGenre, C3651d.b.ID_TYPE_PID, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
                if (libraryQueryHelper2 != null) {
                    artistAlbumsParams = libraryQueryHelper2.getGenreAlbumsParams();
                }
            } else if (i10 == 26) {
                this.pageContentType = 27;
                c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper3 = this.queryHelper;
                if (libraryQueryHelper3 != null) {
                    artistAlbumsParams = libraryQueryHelper3.getSeasonEpisodesParams();
                }
            } else if (i10 != 33) {
                c3651d = null;
            } else {
                this.pageContentType = 26;
                c3651dM2311h = C1369o.m2311h(33, this.pidToDetail);
                LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
                if (libraryQueryHelper4 != null) {
                    artistAlbumsParams = libraryQueryHelper4.getShowSeasonsParams();
                }
            }
            Objects.toString(artistAlbumsParams);
            Objects.toString(c3651d);
            if (artistAlbumsParams != null) {
                InterfaceC3919g searchMediaParams = getSearchMediaParams();
                searchMediaParams.mo5999b(getSearchDownloadState(artistAlbumsParams));
                searchMediaParams.mo6005h(c3651d);
                str = this.searchWordFilter;
                if (str != null || (mediaApiSearchSession = this.searchSession) == null) {
                }
                mediaApiSearchSession.searchLibrary(str, searchMediaParams, MediaLibrary.EnumC10500e.EntityTypeAlbum);
                return;
            }
        }
        this.pageContentType = 3;
        c3651dM2311h = C1369o.m2311h(6, this.pidToDetail);
        LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
        if (libraryQueryHelper5 != null) {
            artistAlbumsParams = libraryQueryHelper5.getArtistAlbumsParams();
        }
        c3651d = c3651dM2311h;
        Objects.toString(artistAlbumsParams);
        Objects.toString(c3651d);
        if (artistAlbumsParams != null) {
            InterfaceC3919g searchMediaParams2 = getSearchMediaParams();
            searchMediaParams2.mo5999b(getSearchDownloadState(artistAlbumsParams));
            searchMediaParams2.mo6005h(c3651d);
            str = this.searchWordFilter;
            if (str != null) {
            }
        }
    }

    private final int setupDetailPage(LibrarySections detailTypeSection) {
        switch (C12578c.f44895a[detailTypeSection.ordinal()]) {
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
        MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeUnknown;
        LibrarySections librarySections = this.detailTypeSection;
        InterfaceC3919g libraryMadeForYouParams = null;
        switch (librarySections == null ? -1 : C12578c.f44895a[librarySections.ordinal()]) {
            case 1:
                LibraryQueryHelper libraryQueryHelper = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper != null ? libraryQueryHelper.getLibraryMadeForYouParams(this.parentPidForNewPlaylists, null) : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                break;
            case 2:
                if (this.isAddItemToPlaylistMode) {
                    LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
                    if (libraryQueryHelper2 != null) {
                        libraryMadeForYouParams = libraryQueryHelper2.getLibraryPlaylistsParams(this.parentPidForNewPlaylists, C0354c.m568l(C3921i.b.USER_CREATED_PLAYLISTS));
                    }
                } else {
                    LibraryQueryHelper libraryQueryHelper3 = this.queryHelper;
                    if (libraryQueryHelper3 != null) {
                        libraryMadeForYouParams = libraryQueryHelper3.getLibraryPlaylistsParams(this.parentPidForNewPlaylists, C0354c.m568l(null), isAddMusicToPlaylistMode());
                    }
                }
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                break;
            case 3:
                LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper4 != null ? libraryQueryHelper4.getLibraryAlbumsParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbum;
                break;
            case 4:
                LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper5 != null ? libraryQueryHelper5.getLibraryArtistsParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbumArtist;
                break;
            case 5:
                LibraryQueryHelper libraryQueryHelper6 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper6 != null ? libraryQueryHelper6.getLibrarySongsParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
                break;
            case 6:
                LibraryQueryHelper libraryQueryHelper7 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper7 != null ? libraryQueryHelper7.getLibraryMusicVideosParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
                break;
            case 7:
                LibraryQueryHelper libraryQueryHelper8 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper8 != null ? libraryQueryHelper8.getLibraryGenresParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeGenre;
                break;
            case 8:
                LibraryQueryHelper libraryQueryHelper9 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper9 != null ? libraryQueryHelper9.getLibraryCompilationsParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbum;
                break;
            case 9:
                LibraryQueryHelper libraryQueryHelper10 = this.queryHelper;
                libraryMadeForYouParams = libraryQueryHelper10 != null ? libraryQueryHelper10.getLibraryComposersParams() : null;
                enumC10500e = MediaLibrary.EnumC10500e.EntityTypeComposer;
                break;
            default:
                Objects.toString(this.detailTypeSection);
                break;
        }
        if (libraryMadeForYouParams != null) {
            InterfaceC3919g searchMediaParams = getSearchMediaParams();
            LibrarySections librarySections2 = this.detailTypeSection;
            int i10 = librarySections2 != null ? C12578c.f44895a[librarySections2.ordinal()] : -1;
            if (i10 == 1 || i10 == 2 || i10 == 6) {
                searchMediaParams = libraryMadeForYouParams;
            }
            searchMediaParams.mo5999b(getSearchDownloadState(libraryMadeForYouParams));
            searchMediaParams.mo6000c(libraryMadeForYouParams.mo6002e());
            String str = this.searchWordFilter;
            if (str == null || (mediaApiSearchSession = this.searchSession) == null) {
                return;
            }
            mediaApiSearchSession.searchLibrary(str, searchMediaParams, enumC10500e);
        }
    }

    private final void setupIndexListView(int count) {
        if (count >= 50) {
            enableDisableFastScroller(true);
        } else {
            enableDisableFastScroller(false);
        }
    }

    private final void setupResults(AbstractC10525l svQueryResults) {
        if (svQueryResults != null) {
            svQueryResults.addObserver(new C13324a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldLoadData() {
        String str = this.searchWordFilter;
        if ((str != null && !C1708A.m2860Q(str)) || this.forceReloadData) {
            this.forceReloadData = false;
            return true;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        int iM15135q0 = mediaLibraryM15114d0 != null ? (int) ((C10503a) mediaLibraryM15114d0).m15135q0() : -1;
        if (iM15135q0 != -1) {
            int i10 = this.svQueryResultVersionNumber;
            boolean z10 = (i10 == 0 || i10 == iM15135q0) ? false : true;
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

    private final void showCombinedResultForArtist(AbstractC10525l artistAlbumQueryResults, C12576a attributesBuilder, boolean emptyResults) {
        LibraryQueryHelper libraryQueryHelper = this.queryHelper;
        AbstractC25927m<AbstractC10525l> musicVideosForArtist = libraryQueryHelper != null ? libraryQueryHelper.getMusicVideosForArtist(attributesBuilder.f44893a, true) : null;
        C1973f c1973fM32295j = musicVideosForArtist != null ? musicVideosForArtist.m32294i(C25431a.m31570a()).m32295j(new C12586k(emptyResults, attributesBuilder, artistAlbumQueryResults), new C11497D0().m15767a()) : null;
        if (c1973fM32295j != null) {
            this.compositeDisposable.mo316c(c1973fM32295j);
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

    private final void subscribeAndHandleAlbumSubsectionQueryResult(AbstractC25927m<AbstractC10525l> queryResult, C12576a attributesBuilder) {
        C1973f c1973fM32295j = queryResult != null ? new C3751e(queryResult.m32294i(C25431a.m31570a()), new C11497D0().m15767a()).m32295j(new C12589n(attributesBuilder), C1434a.f4452e) : null;
        if (c1973fM32295j != null) {
            this.compositeDisposable.mo316c(c1973fM32295j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object subscribeAndHandleQueryResult(AbstractC25927m<AbstractC10525l> abstractC25927m, int i10, Continuation<? super Unit> continuation) throws Exception {
        C12590o c12590o;
        if (continuation instanceof C12590o) {
            c12590o = (C12590o) continuation;
            int i11 = c12590o.f44927e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12590o.f44927e = i11 - Integer.MIN_VALUE;
            } else {
                c12590o = new C12590o(continuation);
            }
        } else {
            c12590o = new C12590o(continuation);
        }
        Object objM19376a = c12590o.f44925c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c12590o.f44927e;
        if (i12 == 0) {
            C8541r.m11034b(objM19376a);
            if (abstractC25927m != null) {
                c12590o.f44923a = this;
                c12590o.f44924b = i10;
                c12590o.f44927e = 1;
                objM19376a = C15515P0.m19376a(abstractC25927m, c12590o);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i10 = c12590o.f44924b;
        this = c12590o.f44923a;
        C8541r.m11034b(objM19376a);
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
        abstractC10525l.getItemCount();
        this.onQueryResult(abstractC10525l, i10);
        return Unit.f64582a;
    }

    private final void updateDataSourceCurrentPlayingItem(C18423b dataSource) {
        Pair<Long, String> pair = this.reportedPlayingTrack.get();
        if (pair == null) {
            pair = new Pair<>(Long.valueOf(getCurrentPlaybackPersistentId()), getCurrentPlaybackId());
        }
        long jLongValue = pair.component1().longValue();
        String strComponent2 = pair.component2();
        if (dataSource != null) {
            dataSource.f59554H = jLongValue;
        }
        if (dataSource != null) {
            dataSource.f59555L = strComponent2;
        }
        if (dataSource != null) {
            boolean z10 = true;
            if (getCurrentPlaybackState() != 1 && getCurrentPlaybackState() != 0) {
                z10 = false;
            }
            dataSource.f59556M = z10;
        }
    }

    private final void updateStructureController(AbstractC10525l svQueryResults, int type, String artistId, long artistPid, String pageTitle) {
        updateStructureController(createDataSource(svQueryResults, type, artistId, artistPid, pageTitle), svQueryResults);
        this.svQueryResultVersionNumber = svQueryResults != null ? svQueryResults.m15166l() : 0;
        this.downloadsSvQueryResultVersionNumber = svQueryResults != null ? svQueryResults.m15165k() : 0;
    }

    public static /* synthetic */ void updateStructureController$default(LibraryDetailsViewModel libraryDetailsViewModel, AbstractC10525l abstractC10525l, int i10, String str, long j10, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            j10 = 0;
        }
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        libraryDetailsViewModel.updateStructureController(abstractC10525l, i10, str, j10, str2);
    }

    public final void favoriteArtist() {
        LibraryAttributes libraryAttributes;
        MediaEntity mediaEntity = this.detailPageArtist;
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
        if (collectionItemView != null) {
            C1369o.m2325v((BaseContentItem) collectionItemView, MediaLibrary.EnumC10501f.m15109a(2), 2, true);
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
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

    public final C1355a getFilterByEntity() {
        return this.filterByEntity;
    }

    public final boolean getForceReloadData() {
        return this.forceReloadData;
    }

    public final int getIndex(long persistentID) {
        AbstractC10525l abstractC10525l = this.songsSearchQueryResultsIndices;
        if (abstractC10525l == null || abstractC10525l == null) {
            return -1;
        }
        return abstractC10525l.mo15152c(persistentID);
    }

    public final MutableLiveData<Integer> getInvalidateOptionMenuLiveData() {
        return this.invalidateOptionMenuLiveData;
    }

    public final MutableLiveData<C11590T0<C18423b>> getLibraryResponse() {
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

    public final InterfaceC3919g getParams() {
        this.queryHelper = new LibraryQueryHelper(false);
        C3921i.a aVar = new C3921i.a();
        LibraryQueryHelper libraryQueryHelper = this.queryHelper;
        if (libraryQueryHelper != null) {
            libraryQueryHelper.setOfflineFilterParam(aVar);
        }
        if (this.isDownloadedMusicMode) {
            aVar.f13347f = false;
        }
        aVar.f13361m = this.parentPidForNewPlaylists;
        aVar.f13342a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.PLAYLISTS);
        return aVar.mo5990a();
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

    public final C18423b getPreviousDataSource() {
        return this.previousDataSource;
    }

    public final MutableLiveData<Boolean> getRefreshLayoutEnabledLiveData() {
        return this.refreshLayoutEnabledLiveData;
    }

    public final Resources getResources() {
        Resources resources = getContext().getResources();
        C19981l.m26524f(resources, "getResources(...)");
        return resources;
    }

    public final MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> getSearchResultsPageLiveData() {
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
            this.seeMoreCollectionItemView = new C12579d(this.seeMoreTitle);
        }
        return this.seeMoreCollectionItemView;
    }

    public final String getString(int id2, Object... args) {
        C19981l.m26525g(args, "args");
        String string = getContext().getString(id2, Arrays.copyOf(args, args.length));
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    public final int getSvQueryResultVersionNumber() {
        return this.svQueryResultVersionNumber;
    }

    public final void init(Bundle args) {
        C19981l.m26525g(args, "args");
        boolean z10 = args.getBoolean("intent_key_is_playlist_folder", false);
        LibrarySections librarySections = LibrarySections.ALBUMS;
        int i10 = args.getInt("intent_key_library_detail_pagetype_position", librarySections.getPosition());
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = getContext();
        c18715dM24829d.getClass();
        this.isHasConnectivity = C18715d.m24831f(context);
        this.isDownloadedMusicMode = isLibraryDownloadedMusicMode() && !args.getBoolean("intent_key_ignore_downloadd_mode", false);
        LibrarySections itemAtPosition = LibrarySections.getItemAtPosition(i10);
        setDetailTypeSection(itemAtPosition);
        C19981l.m26522d(itemAtPosition);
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
        this.filterByEntity = (C1355a) args.getParcelable("intent_key_filter_by_entity");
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
        ExtensionsKt.m19318x(mutableLiveData, Integer.valueOf(i10));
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
        C18423b c18423b;
        C11590T0<C18423b> value = this.libraryResponse.getValue();
        return (value == null || (c18423b = value.f41892c) == null || !c18423b.mo24581t(position)) ? false : true;
    }

    public final void loadData() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.loadDataErrorHandler), null, new C12581f(null), 2);
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1;
        InterfaceC4124r0 interfaceC4124r2;
        C11590T0<C18423b> value;
        C18423b c18423b;
        super.onCleared();
        this.compositeDisposable.m317d();
        if (!this.compositeDisposable.f464b) {
            this.compositeDisposable.dispose();
        }
        if (this.libraryResponse.getValue() != null && (value = this.libraryResponse.getValue()) != null && (c18423b = value.f41892c) != null) {
            c18423b.release();
        }
        AbstractC10525l abstractC10525l = this.songsSearchQueryResultsIndices;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        InterfaceC4124r0 interfaceC4124r3 = this.updateCurrentPlayingItemJob;
        if (interfaceC4124r3 != null && interfaceC4124r3.isActive() && (interfaceC4124r2 = this.updateCurrentPlayingItemJob) != null) {
            interfaceC4124r2.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r4 = this.updateCurrentPlayingItemStateJob;
        if (interfaceC4124r4 != null && interfaceC4124r4.isActive() && (interfaceC4124r1 = this.updateCurrentPlayingItemStateJob) != null) {
            interfaceC4124r1.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r5 = this.librarySectionSearchResultsJob;
        if (interfaceC4124r5 != null && interfaceC4124r5.isActive() && (interfaceC4124r0 = this.librarySectionSearchResultsJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C18423b c18423b2 = this.dataSource;
        if (c18423b2 != null) {
            c18423b2.release();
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
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = getContext();
        c18715dM24829d.getClass();
        boolean zM24831f = C18715d.m24831f(context);
        this.isHasConnectivity = zM24831f;
        this.isDisableNonOfflineContent = this.isDownloadedMusicMode || !zM24831f;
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
        this.compositeDisposable.mo316c(C1369o.m2315l(getUpdateLibraryObserver(), null).m32279j(new C1903d(2), new C11497D0().m15767a()));
        if (isArtistDetailPage()) {
            isLibraryArtistFetchable();
        }
    }

    public final void onUpdateLibraryEvent(UpdateLibraryEvent event) {
        int i10;
        C19981l.m26525g(event, "event");
        this.isRefreshingLiveData.postValue(Boolean.FALSE);
        int i11 = event.f38354a;
        if (i11 != 30) {
            if (i11 == 50) {
                if (this.detailTypeSection == LibrarySections.PLAYLISTS) {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
                    C10521h c10521h = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38386v : null;
                    if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || c10521h == null) {
                        return;
                    }
                    C10521h.a aVar = c10521h.f38417a;
                    Objects.toString(aVar);
                    int i12 = aVar != null ? C12578c.f44896b[aVar.ordinal()] : -1;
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
                MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                int iM15135q0 = mediaLibraryM15114d1 != null ? (int) ((C10503a) mediaLibraryM15114d1).m15135q0() : -1;
                int i13 = this.svQueryResultVersionNumber;
                if (i13 != 0 && i13 != iM15135q0) {
                    loadData();
                    return;
                }
                if (!this.isDownloadedMusicMode || (i10 = this.downloadsSvQueryResultVersionNumber) == -1) {
                    return;
                }
                MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
                if (i10 != (mediaLibraryM15114d2 != null ? (int) ((C10503a) mediaLibraryM15114d2).m15120a0() : -1)) {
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
        C3759m c3759mM32294i = getReinitializeInstanceSingle().m32294i(C25431a.m31570a());
        C1602w c1602w = new C1602w(this, 4);
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C2246u(this);
        c3759mM32294i.m32295j(c1602w, c11497d0.m15767a());
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        if (C10746b.c.m15430a(Integer.valueOf(this.pageContentType))) {
            loadData();
        }
    }

    public final void resetSearch() {
        C18423b c18423b;
        if (this.pageContentType == 1) {
            C11590T0<C18423b> value = this.libraryResponse.getValue();
            AbstractC10525l abstractC10525l = null;
            if ((value != null ? value.f41892c : null) != null) {
                AbstractC10525l abstractC10525l2 = this.songsSearchQueryResultsIndices;
                if (abstractC10525l2 != null) {
                    abstractC10525l2.release();
                }
                C11590T0<C18423b> value2 = this.libraryResponse.getValue();
                if (value2 != null && (c18423b = value2.f41892c) != null) {
                    c18423b.f59562X = false;
                    abstractC10525l = c18423b.f59566c;
                }
                this.songsSearchQueryResultsIndices = abstractC10525l;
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
        C19981l.m26525g(mutableLiveData, "<set-?>");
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
        C19981l.m26525g(mutableLiveData, "<set-?>");
        this.errorDescriptionLiveData = mutableLiveData;
    }

    public final void setErrorLayoutVisibleLiveData(MutableLiveData<Boolean> mutableLiveData) {
        C19981l.m26525g(mutableLiveData, "<set-?>");
        this.isErrorLayoutVisibleLiveData = mutableLiveData;
    }

    public final void setErrorTitleLiveData(MutableLiveData<String> mutableLiveData) {
        C19981l.m26525g(mutableLiveData, "<set-?>");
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
        C19981l.m26525g(mutableLiveData, "<set-?>");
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
        C19981l.m26525g(searchWordFilter, "searchWordFilter");
        if (C1708A.m2860Q(searchWordFilter) || !C19981l.m26521c(this.searchWordFilter, searchWordFilter)) {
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
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (i10 != (mediaLibraryM15114d0 != null ? (int) ((C10503a) mediaLibraryM15114d0).m15120a0() : -1)) {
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
        C19981l.m26525g(context, "context");
        MediaEntity mediaEntity = this.detailPageArtist;
        if (mediaEntity != null) {
            C13606L0.m17239n(context, mediaEntity.toCollectionItemView(null));
        }
    }

    public final void unfavoriteArtist() {
        LibraryAttributes libraryAttributes;
        MediaEntity mediaEntity = this.detailPageArtist;
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
        if (collectionItemView != null) {
            C1369o.m2325v((BaseContentItem) collectionItemView, MediaLibrary.EnumC10501f.m15109a(1), 1, true);
            MediaEntity mediaEntity2 = this.detailPageArtist;
            if (mediaEntity2 != null && (libraryAttributes = mediaEntity2.getLibraryAttributes()) != null) {
                libraryAttributes.setLikeState(1);
            }
            invalidateOptionsMenu();
        }
    }

    public final void updateAdapterAtPos(int pos, boolean isPlaying) {
        C18423b c18423b;
        CollectionItemView itemAtIndex;
        if (pos == -1 || (c18423b = this.dataSource) == null || (itemAtIndex = c18423b.getItemAtIndex(pos)) == null) {
            return;
        }
        itemAtIndex.setPlaying(isPlaying);
        itemAtIndex.getTitle();
        C18423b c18423b2 = this.dataSource;
        if (c18423b2 != null) {
            c18423b2.notifyPropertyChanged(C13449BR.isPlaying);
        }
        invalidateStructureController(this.dataSource);
    }

    public final void updateCurrentPlayingItem(long newCurrentPlayingPersistentIdId, String newCurrentPlayingId) {
        C19981l.m26525g(newCurrentPlayingId, "newCurrentPlayingId");
        this.reportedPlayingTrack.set(new Pair<>(Long.valueOf(newCurrentPlayingPersistentIdId), newCurrentPlayingId));
        if (this.dataSource != null) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            this.updateCurrentPlayingItemJob = C4101g.m6221c(c23408aM12808a, C6890q.f23247a.mo6852z0().plus(this.updateCurrentPlayingItemErrorHandler), null, new C12591p(newCurrentPlayingPersistentIdId, newCurrentPlayingId, null), 2);
        }
    }

    public final void updateCurrentPlayingItemState(boolean isPlaying) {
        if (this.dataSource != null) {
            C23408a c23408aM12808a = C9161c0.m12808a(this);
            C7858c c7858c = C4087Y.f13770a;
            this.updateCurrentPlayingItemStateJob = C4101g.m6221c(c23408aM12808a, C6890q.f23247a.mo6852z0().plus(this.updateCurrentPlayingItemErrorHandler), null, new C12592q(isPlaying, null), 2);
        }
    }

    public final void updateDownloadMusicMode(Bundle args) {
        C19981l.m26525g(args, "args");
        boolean z10 = false;
        if (isLibraryDownloadedMusicMode() && !args.getBoolean("intent_key_ignore_downloadd_mode", false)) {
            z10 = true;
        }
        this.isDownloadedMusicMode = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setupDetailPage(Continuation<? super Unit> continuation) throws Exception {
        String searchWordFilter = getSearchWordFilter();
        String string = searchWordFilter != null ? C1708A.m2880k0(searchWordFilter).toString() : null;
        if (string != null && !C1708A.m2860Q(string)) {
            setupDetailPageWithSearchFilter();
            return Unit.f64582a;
        }
        String str = TAG;
        LibrarySections librarySections = this.detailTypeSection;
        isAddMusicToPlaylistMode();
        Objects.toString(librarySections);
        if (!this.isShowAlbumsListForContentType) {
            LibrarySections librarySections2 = this.detailTypeSection;
            switch (librarySections2 == null ? -1 : C12578c.f44895a[librarySections2.ordinal()]) {
                case 1:
                    this.pageContentType = 4;
                    LibraryQueryHelper libraryQueryHelper = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult = subscribeAndHandleQueryResult(libraryQueryHelper != null ? libraryQueryHelper.getLibraryMadeForYou(this.parentPidForNewPlaylists, null) : null, 4, continuation);
                    return objSubscribeAndHandleQueryResult == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult : Unit.f64582a;
                case 2:
                    this.pageContentType = 4;
                    if (!this.isAddItemToPlaylistMode) {
                        LibraryQueryHelper libraryQueryHelper2 = this.queryHelper;
                        Object objSubscribeAndHandleQueryResult2 = subscribeAndHandleQueryResult(libraryQueryHelper2 != null ? libraryQueryHelper2.getLibraryPlaylists(this.parentPidForNewPlaylists, C0354c.m568l(null), isAddMusicToPlaylistMode()) : null, 4, continuation);
                        return objSubscribeAndHandleQueryResult2 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult2 : Unit.f64582a;
                    }
                    long j10 = this.parentPidForNewPlaylists;
                    LibraryQueryHelper libraryQueryHelper3 = new LibraryQueryHelper(false);
                    this.queryHelper = libraryQueryHelper3;
                    AbstractC25927m<AbstractC10525l> libraryRecentPlaylists = libraryQueryHelper3.getLibraryRecentPlaylists(this.parentPidForNewPlaylists, 1);
                    Object objSubscribeAndHandleQueryResult3 = subscribeAndHandleQueryResult(libraryRecentPlaylists != null ? libraryRecentPlaylists.m32292f(new C12585j(libraryQueryHelper3, j10)) : null, 4, continuation);
                    return objSubscribeAndHandleQueryResult3 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult3 : Unit.f64582a;
                case 3:
                    this.pageContentType = 3;
                    LibraryQueryHelper libraryQueryHelper4 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult4 = subscribeAndHandleQueryResult(libraryQueryHelper4 != null ? libraryQueryHelper4.getLibraryAlbums() : null, 3, continuation);
                    return objSubscribeAndHandleQueryResult4 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult4 : Unit.f64582a;
                case 4:
                    this.pageContentType = 6;
                    LibraryQueryHelper libraryQueryHelper5 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult5 = subscribeAndHandleQueryResult(libraryQueryHelper5 != null ? libraryQueryHelper5.getLibraryArtists() : null, 6, continuation);
                    return objSubscribeAndHandleQueryResult5 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult5 : Unit.f64582a;
                case 5:
                    this.pageContentType = 1;
                    LibraryQueryHelper libraryQueryHelper6 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult6 = subscribeAndHandleQueryResult(libraryQueryHelper6 != null ? libraryQueryHelper6.getLibrarySongs() : null, 1, continuation);
                    return objSubscribeAndHandleQueryResult6 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult6 : Unit.f64582a;
                case 6:
                    this.pageContentType = 2;
                    LibraryQueryHelper libraryQueryHelper7 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult7 = subscribeAndHandleQueryResult(libraryQueryHelper7 != null ? libraryQueryHelper7.getLibraryMusicVideos() : null, 2, continuation);
                    return objSubscribeAndHandleQueryResult7 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult7 : Unit.f64582a;
                case 7:
                    this.pageContentType = 8;
                    LibraryQueryHelper libraryQueryHelper8 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult8 = subscribeAndHandleQueryResult(libraryQueryHelper8 != null ? libraryQueryHelper8.getLibraryGenres() : null, 8, continuation);
                    return objSubscribeAndHandleQueryResult8 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult8 : Unit.f64582a;
                case 8:
                    this.pageContentType = 5;
                    LibraryQueryHelper libraryQueryHelper9 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult9 = subscribeAndHandleQueryResult(libraryQueryHelper9 != null ? libraryQueryHelper9.getLibraryCompilations() : null, 5, continuation);
                    return objSubscribeAndHandleQueryResult9 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult9 : Unit.f64582a;
                case 9:
                    this.pageContentType = 7;
                    LibraryQueryHelper libraryQueryHelper10 = this.queryHelper;
                    Object objSubscribeAndHandleQueryResult10 = subscribeAndHandleQueryResult(libraryQueryHelper10 != null ? libraryQueryHelper10.getLibraryComposers() : null, 7, continuation);
                    return objSubscribeAndHandleQueryResult10 == EnumC18475a.COROUTINE_SUSPENDED ? objSubscribeAndHandleQueryResult10 : Unit.f64582a;
                default:
                    C4060K.m6151c(Log.e(str, "setupDetailPage: err not implemented " + this.detailTypeSection));
                    break;
            }
        } else {
            setupAlbumsDetailsPageForType();
        }
        return Unit.f64582a;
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
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    private final void updateStructureController(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int type, String artistId, long artistPid, String pageTitle) {
        updateStructureController(createDataSource(mediaApiSearchResultsResponse, type, artistId, artistPid, pageTitle), mediaApiSearchResultsResponse);
    }

    private final void updateStructureController(C18423b dataSource, AbstractC10525l svQueryResults) {
        setupResults(svQueryResults);
        this.isLoadInProgress = false;
        invalidateStructureController(dataSource);
    }

    private final void updateStructureController(C18423b dataSource, MediaApiSearchResultsResponse mediaApiSearchResultsResponse) {
        this.isLoadInProgress = false;
        invalidateStructureController(dataSource);
    }

    private final void onQueryResult(AbstractC10525l svQueryResults, int contentType) {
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
        C18427f c18427f;
        int length = svQueryResults.length;
        if (svQueryResults.length < 2) {
            c18427f = new C18427f(getContext(), (List<MediaEntity>) svQueryResults[0], !isAddMusicToPlaylistMode(), true, true, this.pageTitle, type);
            this.isHasMixedContentTypes = false;
        } else {
            C18424c c18424c = new C18424c(getContext(), !isAddMusicToPlaylistMode(), this.pageTitle, type, (List[]) Arrays.copyOf(svQueryResults, svQueryResults.length));
            c18424c.f59557Q = isAddMusicToPlaylistMode();
            this.isHasMixedContentTypes = true;
            c18427f = c18424c;
        }
        if (artistId != null && artistId.length() != 0 && !"0".equals(artistId) && this.isHasConnectivity) {
            c18427f.f59590e0 = artistName;
            c18427f.f59588c0 = artistPid;
            c18427f.f59589d0 = artistId;
        }
        invalidateStructureController(c18427f);
    }

    private final C18423b createDataSource(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, int type, String artistId, long artistPid, String pageTitle) {
        C18423b c18425d;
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
                    c18425d = new C18425d(getContext(), getLibrarySection(mediaApiSearchResultsResponse, type), z10, true, pageTitle, type);
                    break;
                case 2:
                    List<MediaEntity> librarySection2 = getLibrarySection(mediaApiSearchResultsResponse, type);
                    if (!isAddMusicToPlaylistMode()) {
                        List<MediaEntity> list2 = librarySection2;
                        z10 = !(list2 == null || list2.isEmpty());
                    }
                    c18425d = new C18425d(getContext(), librarySection2, z10, false, pageTitle, type);
                    break;
                case 4:
                case 8:
                    c18425d = new C18423b(type, getContext(), this.pageTitle, getLibrarySection(mediaApiSearchResultsResponse, type));
                    break;
                case 6:
                case 7:
                    c18425d = new C18425d(getContext(), getLibrarySection(mediaApiSearchResultsResponse, type), false, true, pageTitle, type);
                    break;
                default:
                    c18425d = null;
                    break;
            }
        } else {
            C18427f c18427f = new C18427f(getContext(), getLibrarySection(mediaApiSearchResultsResponse, type), false, isAddMusicToPlaylistMode(), false, pageTitle, type);
            c18425d = c18427f;
            if (artistId != null) {
                c18425d = c18427f;
                if (artistId.length() > 0) {
                    c18425d = c18427f;
                    if (!"0".equals(artistId)) {
                        c18427f.f59590e0 = pageTitle;
                        c18427f.f59588c0 = artistPid;
                        c18427f.f59589d0 = artistId;
                        c18425d = c18427f;
                    }
                }
            }
        }
        List<MediaEntity> list3 = c18425d != null ? c18425d.f59568e : null;
        if (list3 != null && !list3.isEmpty() && type == 4 && this.detailTypeSection != LibrarySections.MADEFORYOU && !isAddMusicToPlaylistMode() && c18425d != null) {
            CollectionItemView collectionItemView = this.mostRecentlyEditedPlaylist;
            AbstractC10525l abstractC10525l = c18425d.f59566c;
            if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
                c18425d.f59573k = collectionItemView;
            }
        }
        if (c18425d != null) {
            c18425d.f59567d = new WeakReference<>(this.songsSearchQueryResultsIndices);
        }
        return c18425d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAlbumSubSectionQueryResult(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, C12576a attributesBuilder) {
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
                    createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f44893a, attributesBuilder.f44894b, i10, librarySection);
                }
                setupIndexListView(librarySection != null ? librarySection.size() : 0);
            } else if (attributesBuilder != null) {
                createDataSourceWithMultipleSubsections(this.pageTitle, attributesBuilder.f44893a, attributesBuilder.f44894b, i10, librarySection);
            }
        } else if (attributesBuilder != null) {
            long j10 = attributesBuilder.f44893a;
            List<MediaEntity> list5 = data;
            if (list5 != null && !list5.isEmpty()) {
                createDataSourceWithMultipleSubsections(this.pageTitle, j10, attributesBuilder.f44894b, this.sectionToDetail, data);
            } else {
                createDataSourceWithMultipleSubsections(this.pageTitle, j10, attributesBuilder.f44894b, this.sectionToDetail, list4);
            }
        }
        if (z10) {
            showError(3);
        }
    }
}

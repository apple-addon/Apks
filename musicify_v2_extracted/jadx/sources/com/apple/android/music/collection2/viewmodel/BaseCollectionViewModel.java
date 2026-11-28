package com.apple.android.music.collection2.viewmodel;

import Ba.C0966i;
import D7.u;
import E7.f;
import E7.s;
import F7.B;
import F7.C;
import F7.C1127f;
import F7.C1128g;
import F7.C1129h;
import F7.C1130i;
import F7.C1131j;
import F7.C1132k;
import F7.E;
import F7.I;
import F7.J;
import F7.K;
import F7.o;
import F7.q;
import F7.v;
import F7.x;
import K.C1550o;
import M0.C1640b;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.Y;
import Qj.C1822a0;
import Qj.C1824b0;
import Qj.C1829e;
import Qj.C1844t;
import Qj.C1846v;
import Qj.C1849y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.O;
import Qj.Z;
import Qj.f0;
import Qj.j0;
import Qj.k0;
import Qj.m0;
import Qj.n0;
import Qj.q0;
import Qj.t0;
import Qj.u0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import T4.C2357g;
import T4.C2358h;
import T4.C2359i;
import T4.C2360j;
import T4.C2361k;
import T4.C2370u;
import T4.C2372w;
import T4.o0;
import V0.C2558y;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.c0;
import androidx.paging.W;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.N;
import com.apple.android.music.common.v0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.storeapi.model.AccountFlags;
import com.apple.android.music.utils.F;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.z;
import p202ja.C5107c;
import p202ja.C5143u0;
import p202ja.a1;
import p308oi.p;
import p338q8.W2;
import p378s7.EnumC6282a;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ü\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010#\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0083\u0003*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0084\u0003\u0085\u0003B3\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010\"J\r\u0010+\u001a\u00020\u0013¢\u0006\u0004\b+\u0010\"J\u0015\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u001e¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J#\u00106\u001a\u00020\u00132\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001e\u0018\u000103¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u001e¢\u0006\u0004\b9\u0010.J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010;\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u0010\"J\u000f\u0010C\u001a\u00020\u0013H\u0016¢\u0006\u0004\bC\u0010\"J\u0012\u0010E\u001a\u0004\u0018\u00010DH\u0096@¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0014¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010J\u001a\u00028\u0000H\u0014¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000MH$¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\bU\u0010VJ'\u0010Y\u001a\u00020\u00192\u0006\u0010P\u001a\u00028\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010WH$¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\b]\u0010^J%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010P\u001a\u0004\u0018\u00010\u0001H$¢\u0006\u0004\b\u001a\u0010_J\u0017\u0010`\u001a\u00020\u001e2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bb\u0010\u0017J\r\u0010c\u001a\u00020\u0013¢\u0006\u0004\bc\u0010\"J\u0019\u0010f\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0013¢\u0006\u0004\bh\u0010\"J\r\u0010i\u001a\u00020\u0013¢\u0006\u0004\bi\u0010\"J\u000f\u0010j\u001a\u00020\u0013H\u0016¢\u0006\u0004\bj\u0010\"J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010.J\u000f\u0010l\u001a\u00020\u0013H\u0016¢\u0006\u0004\bl\u0010\"J'\u0010p\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u00192\u0006\u0010o\u001a\u00020\u001eH\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0013H\u0014¢\u0006\u0004\bt\u0010\"J\u000f\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u0019\u0010y\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0004\by\u0010zJ\u001b\u0010|\u001a\u0004\u0018\u00010\u00012\b\u0010{\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b|\u0010}J\"\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010~2\b\u0010{\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J&\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010[2\u000e\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010[¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u008a\u0001\u001a\u00030\u0089\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u001eH\u0004¢\u0006\u0005\b\u008c\u0001\u0010 J#\u0010\u008d\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008d\u0001\u0010sJ#\u0010\u008e\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008e\u0001\u0010sJ#\u0010\u008f\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008f\u0001\u0010sJ\u001c\u0010\u0091\u0001\u001a\u00020\u001e2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0091\u0001\u0010aJ\u0013\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0017J\u001b\u0010\u0093\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0093\u0001\u0010LJ\u001c\u0010\u0096\u0001\u001a\u00020\u00132\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\"J\u0015\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0014\u0010\u009c\u0001\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u009f\u0001\u0010&J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010¢\u0001J\u001c\u0010¥\u0001\u001a\u00020\u00132\b\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b§\u0001\u0010\"J\u001a\u0010©\u0001\u001a\u00020\u00132\u0007\u0010¨\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b©\u0001\u0010.J\u001b\u0010«\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010[H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0011\u0010¯\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b¯\u0001\u0010 J\u0011\u0010°\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b°\u0001\u0010\"J\u000f\u0010±\u0001\u001a\u00020\u0013¢\u0006\u0005\b±\u0001\u0010\"J\u0011\u0010²\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b²\u0001\u0010\"J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b³\u0001\u0010\"J\u0011\u0010´\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b´\u0001\u0010\"J\u0011\u0010µ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bµ\u0001\u0010\"J\u0011\u0010¶\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¶\u0001\u0010\"J\u0011\u0010·\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b·\u0001\u0010\"J6\u0010¼\u0001\u001a\u00030»\u00012\u0006\u0010P\u001a\u00020\u00012\u0007\u0010¸\u0001\u001a\u00020\u001e2\u0007\u0010¹\u0001\u001a\u00020\u001e2\u0007\u0010º\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J2\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010~2\r\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020\\0[2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001c\u0010Ã\u0001\u001a\u00020\u001e2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0002¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001d\u0010Ç\u0001\u001a\u00030\u0089\u00012\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001R)\u0010{\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b{\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R,\u0010Î\u0001\u001a\u0005\u0018\u00010 \u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R+\u0010Ô\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010É\u0001\u001a\u0006\bÕ\u0001\u0010Ë\u0001\"\u0006\bÖ\u0001\u0010Í\u0001R+\u0010×\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010É\u0001\u001a\u0006\bØ\u0001\u0010Ë\u0001\"\u0006\bÙ\u0001\u0010Í\u0001R&\u0010\u001c\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010Ú\u0001\u001a\u0005\bÛ\u0001\u0010\u001d\"\u0006\bÜ\u0001\u0010Ý\u0001R'\u0010Þ\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0005\bà\u0001\u0010 \"\u0005\bá\u0001\u0010.R#\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020#0â\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R'\u0010ç\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bç\u0001\u0010ß\u0001\u001a\u0005\bç\u0001\u0010 \"\u0005\bè\u0001\u0010.R+\u0010é\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010É\u0001\u001a\u0006\bê\u0001\u0010Ë\u0001\"\u0006\bë\u0001\u0010Í\u0001R'\u0010ì\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bì\u0001\u0010ß\u0001\u001a\u0005\bì\u0001\u0010 \"\u0005\bí\u0001\u0010.R'\u0010î\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bî\u0001\u0010ß\u0001\u001a\u0005\bï\u0001\u0010 \"\u0005\bð\u0001\u0010.R*\u0010ñ\u0001\u001a\u0004\u0018\u00010'8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0005\bó\u0001\u0010)\"\u0006\bô\u0001\u0010õ\u0001R(\u0010ö\u0001\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bö\u0001\u0010Ú\u0001\u001a\u0005\b÷\u0001\u0010\u001d\"\u0006\bø\u0001\u0010Ý\u0001R'\u0010ù\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bù\u0001\u0010ß\u0001\u001a\u0005\bù\u0001\u0010 \"\u0005\bú\u0001\u0010.R'\u0010û\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bû\u0001\u0010ß\u0001\u001a\u0005\bû\u0001\u0010 \"\u0005\bü\u0001\u0010.R4\u0010þ\u0001\u001a\u0004\u0018\u00018\u00002\t\u0010ý\u0001\u001a\u0004\u0018\u00018\u00008\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0005\b\u0080\u0002\u0010\u0017\"\u0005\b\u0081\u0002\u0010LR+\u0010\u0082\u0002\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010É\u0001\u001a\u0006\b\u0083\u0002\u0010Ë\u0001\"\u0006\b\u0084\u0002\u0010Í\u0001R&\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u0085\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001e\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R#\u0010\u008e\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0006¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u008e\u0002\u0010\u0090\u0002R \u0010\u0092\u0002\u001a\u00030\u0091\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0018\u0010\u0097\u0002\u001a\u00030\u0096\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0018\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001d\u0010 \u0002\u001a\u00030\u009f\u00028\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002R\u0018\u0010¥\u0002\u001a\u00030¤\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001d\u0010¨\u0002\u001a\u00030§\u00028\u0006¢\u0006\u0010\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002R$\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030£\u00010¬\u00028\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002R\u001e\u0010±\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010®\u0002R\u001f\u0010³\u0002\u001a\n\u0012\u0005\u0012\u00030²\u00020¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010®\u0002R$\u0010´\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010®\u0002R+\u0010\u009c\u0001\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010\u009d\u0001\"\u0006\b·\u0002\u0010¸\u0002R \u0010¹\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010\u008c\u0002R%\u0010º\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008d\u00028\u0006¢\u0006\u0010\n\u0006\bº\u0002\u0010\u008f\u0002\u001a\u0006\b»\u0002\u0010\u0090\u0002R*\u0010À\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¼\u00020\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010\u0090\u0002R$\u0010Â\u0002\u001a\n\u0012\u0005\u0012\u00030Á\u00020\u008d\u00028\u0006¢\u0006\u0010\n\u0006\bÂ\u0002\u0010\u008f\u0002\u001a\u0006\bÃ\u0002\u0010\u0090\u0002R\u001e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u008f\u0002R\u0017\u00108\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010ß\u0001R'\u0010Ç\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0002\u0010¾\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002R%\u0010,\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÈ\u0002\u0010¾\u0002\u001a\u0005\b,\u0010\u0090\u0002R)\u0010É\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÉ\u0002\u0010ÿ\u0001\u001a\u0005\bÊ\u0002\u0010\u0017\"\u0005\bË\u0002\u0010LR?\u0010Í\u0002\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00190â\u0001\u0018\u00010Ì\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0002\u0010Î\u0002\u001a\u0006\bÏ\u0002\u0010Ð\u0002\"\u0006\bÑ\u0002\u0010Ò\u0002R9\u0010Õ\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0\u00180M8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÓ\u0002\u0010¾\u0002\u001a\u0005\bÔ\u0002\u0010OR)\u0010Ø\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0002\u0010¾\u0002\u001a\u0006\b×\u0002\u0010Æ\u0002R)\u0010Û\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0002\u0010¾\u0002\u001a\u0006\bÚ\u0002\u0010\u0090\u0002R(\u0010Þ\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÜ\u0002\u0010¾\u0002\u001a\u0006\bÝ\u0002\u0010Æ\u0002R(\u0010à\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0002\u0010¾\u0002\u001a\u0006\b\u008a\u0001\u0010\u0090\u0002R-\u0010ã\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[0\u008d\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0002\u0010¾\u0002\u001a\u0006\bâ\u0002\u0010\u0090\u0002R/\u0010ê\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030æ\u00020å\u00020ä\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bç\u0002\u0010¾\u0002\u001a\u0006\bè\u0002\u0010é\u0002R\u001c\u0010ì\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u001c\u0010î\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010í\u0002R\u0018\u0010ð\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u001a\u0010ô\u0002\u001a\u0005\u0018\u00010»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bò\u0002\u0010ó\u0002R)\u0010÷\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0005\u0012\u00030õ\u00020Ì\u00020\u008d\u00028F¢\u0006\b\u001a\u0006\bö\u0002\u0010\u0090\u0002R\u001c\u0010ú\u0002\u001a\n\u0012\u0005\u0012\u00030ø\u00020\u008d\u00028F¢\u0006\b\u001a\u0006\bù\u0002\u0010\u0090\u0002R\u0018\u0010ü\u0002\u001a\u00030»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010ó\u0002R\u001f\u0010þ\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0M8F¢\u0006\u0007\u001a\u0005\bý\u0002\u0010OR \u0010\u0082\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0ÿ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003¨\u0006\u0086\u0003"}, d2 = {"Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "T", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "LF7/q;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "response", "", "recordPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "currentContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/Pair;", "", "getLibraryItemCounts", "()Lkotlin/Pair;", "launchMode", "()I", "", "hasNetworkConnection", "()Z", "reloadData", "()V", "", "trackId", "isTrackBlockedOffline", "(Ljava/lang/String;)Z", "LF9/a;", "buildPlayFilter", "()LF9/a;", "playInAddMusicMode", "clearUpsellBanner", "isAddMusicMode", "setAddMusicMode", "(Z)V", "LD7/d;", "action", "dispatchContainer", "(LD7/d;)Z", "LDh/b;", "Lt8/c;", "registerCallback", "reRegisterDownloadListener", "(LDh/b;)V", "isTablet", "onTabletChanged", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "onContainerRemovedFromLibrary", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "onTracksRemovedFromLibrary", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onTracksOfflineRemoved", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "onContainerOfflineRemoved", "onContainerDownloadsSettled", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "fetchLibraryAttributesFromSource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "buildResyncQueryCmd", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "fresh", "reconcileFromResync", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/H;", "loadDataFromRepo", "()Landroidx/lifecycle/H;", "entity", "LB7/d;", "transformToHeaderMetadata", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;", "LA7/a;", "transformToFooter", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;", "", "entityTracks", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "LD7/h;", "transformToTrackList", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;", "hasPlayableTracks", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "peekAutoPlay", "consumeAutoPlay", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "startLibraryStateMachine", "onNetworkConnectionChanged", "refreshData", "forceCatalogQuery", "refreshState", LookupType.ITEM, "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onPageDataSourceInitiated", "Ls7/a;", "getAppBarLayoutStyle", "()Ls7/a;", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "LD7/s;", "rowId", "trackPositionOf", "(LD7/s;)Ljava/lang/Integer;", "rowIds", "tracksOfGroup", "(Ljava/util/List;)Ljava/util/List;", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "hasValidData", "updateItemInViewModelWhenRemovedFromLibrary", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "newItem", "updateItemInViewModel", "getPreviewPlaybackItem", "updatePreviewPlaybackItem", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "collectionId", "isCurrentCollection", "", "collectionPid", "(J)Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "invalidateOptionsMenu", "offlineBannerVisible", "setOfflineBannerVisible", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "getSearchResultItems", "()Ljava/util/List;", "isUserCreatedPlaylist", "reloadFromCloudServiceEvent", "onUpsellBannerClick", "publishContainerState", "publishHeader", "refreshHeaderAndArtwork", "resolveLibraryArtworkIfNeeded", "publishFooter", "publishActionButton", "isUberHeader", "motionEnabled", "isConnected", "Lm7/f;", "computeColorScheme", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZZ)Lm7/f;", "rows", "Lcom/apple/android/music/player/a;", "playbackState", "findMatchingRowIds", "(Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;", "isPlayingFromThisCollection", "(Lcom/apple/android/music/player/a;)Z", "LB7/h;", "state", "actionButtonFor", "(LB7/h;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "persistentId", "Ljava/lang/Long;", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "url", "getUrl", "setUrl", "I", "getLaunchMode", "setLaunchMode", "(I)V", "forceCacheReload", "Z", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "filterByEntity", "LF9/a;", "getFilterByEntity", "setFilterByEntity", "(LF9/a;)V", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "isContainerSelected", "setContainerSelected", "isAutomaticPlay", "setAutomaticPlay", "container", "data", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "setData", "recommendationId", "getRecommendationId", "setRecommendationId", "LF7/J;", AccountFlags.FlagAutoPlay, "LF7/J;", "getAutoPlay", "()LF7/J;", "LQj/j0;", "_isPageSettled", "LQj/j0;", "LQj/x0;", "isPageSettled", "LQj/x0;", "()LQj/x0;", "LE7/i;", "playbackHelper", "LE7/i;", "getPlaybackHelper", "()LE7/i;", "LE7/g;", "libraryHelper", "LE7/g;", "LE7/c;", "artworkResolver", "LE7/c;", "LE7/f;", "colorSchemeHelper", "LE7/f;", "Lk7/d;", "classicalHelper", "Lk7/d;", "getClassicalHelper", "()Lk7/d;", "LF7/x;", "libraryStateMachine", "LF7/x;", "LB7/e;", "headerState", "LB7/e;", "getHeaderState", "()LB7/e;", "Landroidx/lifecycle/MutableLiveData;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "offlineBannerVisibleLiveData", "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;", "loadTrigger", "selectedItemStateLiveData", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "getMetricsPageRenderEvent", "setMetricsPageRenderEvent", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "_upsellBannerTitle", "upsellBannerTitle", "getUpsellBannerTitle", "LD7/e;", "nowPlaying$delegate", "Lai/k;", "getNowPlaying", "nowPlaying", "LD7/f;", "queueCapabilityState", "getQueueCapabilityState", "_isAddMusicMode$delegate", "get_isAddMusicMode", "()LQj/j0;", "_isAddMusicMode", "isAddMusicMode$delegate", "itemPreviewed", "getItemPreviewed", "setItemPreviewed", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "result$delegate", "getResult", "result", "_footerData$delegate", "get_footerData", "_footerData", "footerData$delegate", "getFooterData", "footerData", "_actionButtonState$delegate", "get_actionButtonState", "_actionButtonState", "actionButtonState$delegate", "actionButtonState", "trackDisplayItems$delegate", "getTrackDisplayItems", "trackDisplayItems", "LQj/g;", "Landroidx/paging/W;", "LD7/p;", "trackListFlow$delegate", "getTrackListFlow", "()LQj/g;", "trackListFlow", "LNj/r0;", "cloudResyncJob", "LNj/r0;", "libraryArtworkJob", "LNj/D;", "coroutineExceptionHandler", "LNj/D;", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "LD7/u;", "getTrackStates", "trackStates", "LB7/i;", "getContainerState", "containerState", "getColorScheme", "colorScheme", "getSelectedTrackIds", "selectedTrackIds", "LQj/n0;", "getContainerLibraryAttributes", "()LQj/n0;", "containerLibraryAttributes", "Companion", "g", "f", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseCollectionViewModel<T extends MediaEntity> extends BaseViewModel implements com.apple.android.music.collection.mediaapi.viewmodel.g, q {
    public static final int $stable = 8;
    private static final String TAG = "BaseCollectionViewModel";

    /* JADX INFO: renamed from: _actionButtonState$delegate, reason: from kotlin metadata */
    private final p020ai.k _actionButtonState;

    /* JADX INFO: renamed from: _footerData$delegate, reason: from kotlin metadata */
    private final p020ai.k _footerData;

    /* JADX INFO: renamed from: _isAddMusicMode$delegate, reason: from kotlin metadata */
    private final p020ai.k _isAddMusicMode;
    private final j0<Boolean> _isPageSettled;
    private final j0<String> _upsellBannerTitle;

    /* JADX INFO: renamed from: actionButtonState$delegate, reason: from kotlin metadata */
    private final p020ai.k actionButtonState;
    private final E7.c artworkResolver;
    private final J<Unit> autoPlay;
    private final p220k7.d classicalHelper;
    private String cloudId;
    private InterfaceC1721r0 cloudResyncJob;
    private final f colorSchemeHelper;
    private final D coroutineExceptionHandler;
    private T data;
    private final MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> errorLiveData;
    private F9.a filterByEntity;
    private int filteredOutItemCount;

    /* JADX INFO: renamed from: footerData$delegate, reason: from kotlin metadata */
    private final p020ai.k footerData;
    private boolean forceCacheReload;
    private final B7.e headerState;
    private String highlightedTrackId;
    private String id;
    private Map<String, ? extends Set<Integer>> idsToIndex;

    /* JADX INFO: renamed from: isAddMusicMode$delegate, reason: from kotlin metadata */
    private final p020ai.k isAddMusicMode;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private final x0<Boolean> isPageSettled;
    private boolean isPlayableOnLoad;
    private boolean isShowOfflineContentOnly;
    private boolean isTablet;
    private MediaEntity itemPreviewed;
    private int launchMode;
    private InterfaceC1721r0 libraryArtworkJob;
    private final E7.g libraryHelper;
    private final x libraryStateMachine;
    private final MutableLiveData<g> loadTrigger;
    private PageRenderEvent metricsPageRenderEvent;
    private final x0<Boolean> motionEnabled;

    /* JADX INFO: renamed from: nowPlaying$delegate, reason: from kotlin metadata */
    private final p020ai.k nowPlaying;
    private final MutableLiveData<Boolean> offlineBannerVisibleLiveData;
    private Long persistentId;
    private final E7.i playbackHelper;
    private final x0<D7.f> queueCapabilityState;
    private String recommendationId;

    /* JADX INFO: renamed from: result$delegate, reason: from kotlin metadata */
    private final p020ai.k result;
    private final Set<String> selectedItemIds;
    private final MutableLiveData<Set<String>> selectedItemStateLiveData;
    private boolean shouldSyncPlaylistToCloud;

    /* JADX INFO: renamed from: trackDisplayItems$delegate, reason: from kotlin metadata */
    private final p020ai.k trackDisplayItems;

    /* JADX INFO: renamed from: trackListFlow$delegate, reason: from kotlin metadata */
    private final p020ai.k trackListFlow;
    private final x0<String> upsellBannerTitle;
    private String url;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1", f = "BaseCollectionViewModel.kt", l = {BR.retryClickListener}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39847b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0469a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BaseCollectionViewModel<T> f39848a;

            public C0469a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f39848a = baseCollectionViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                BaseCollectionViewModel<T> baseCollectionViewModel = this.f39848a;
                baseCollectionViewModel.publishFooter();
                baseCollectionViewModel.publishActionButton();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<B7.i> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ x0 f39849a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0470a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f39850a;

                /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "BaseCollectionViewModel.kt", l = {50}, m = "emit")
                public static final class C0471a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f39851a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f39852b;

                    public C0471a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f39851a = obj;
                        this.f39852b |= Integer.MIN_VALUE;
                        return C0470a.this.emit(null, this);
                    }
                }

                public C0470a(InterfaceC1833h interfaceC1833h) {
                    this.f39850a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0471a c0471a;
                    if (continuation instanceof C0471a) {
                        c0471a = (C0471a) continuation;
                        int i10 = c0471a.f39852b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0471a.f39852b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0471a = new C0471a(continuation);
                        }
                    } else {
                        c0471a = new C0471a(continuation);
                    }
                    Object obj2 = c0471a.f39851a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0471a.f39852b;
                    if (i11 == 0) {
                        r.b(obj2);
                        if (!kotlin.jvm.internal.l.c(((B7.i) obj).f959a, B7.g.e.f953a)) {
                            c0471a.f39852b = 1;
                            if (this.f39850a.emit(obj, c0471a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(x0 x0Var) {
                this.f39849a = x0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super B7.i> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f39849a.collect(new C0470a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f39847b = baseCollectionViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f39847b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39846a;
            if (i10 == 0) {
                r.b(obj);
                BaseCollectionViewModel<T> baseCollectionViewModel = this.f39847b;
                InterfaceC1832g[] interfaceC1832gArr = {new b(baseCollectionViewModel.getContainerState()), baseCollectionViewModel.getContainerLibraryAttributes()};
                int i11 = O.f16010a;
                Rj.l lVar = new Rj.l(p042bi.n.K(interfaceC1832gArr), p108ei.f.f57341a, -2, Pj.a.SUSPEND);
                C0469a c0469a = new C0469a(baseCollectionViewModel);
                this.f39846a = 1;
                if (lVar.collect(c0469a, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$2", f = "BaseCollectionViewModel.kt", l = {BR.secondaryLabelColor}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39855b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BaseCollectionViewModel<T> f39856a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f39856a = baseCollectionViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                this.f39856a.refreshHeaderAndArtwork();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39855b = baseCollectionViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f39855b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39854a;
            if (i10 == 0) {
                r.b(obj);
                C5143u0.f60961a.getClass();
                InterfaceC1832g interfaceC1832gO = Q0.o(Q0.p(C5143u0.l(), 1));
                a aVar2 = new a(this.f39855b);
                this.f39854a = 1;
                if (interfaceC1832gO.collect(aVar2, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$3", f = "BaseCollectionViewModel.kt", l = {BR.seekBarHorizontalPadding}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39858b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BaseCollectionViewModel<T> f39859a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f39859a = baseCollectionViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                String str;
                Set<Integer> itemIndexesById;
                Object value;
                String str2;
                Set<Integer> itemIndexesById2;
                Object value2;
                String str3;
                Set<Integer> itemIndexesById3;
                LibraryAttributes libraryAttributes;
                LibraryAttributes libraryAttributes2;
                int i10 = 0;
                P9.d event = (P9.d) obj;
                x xVar = ((BaseCollectionViewModel) this.f39859a).libraryStateMachine;
                xVar.getClass();
                kotlin.jvm.internal.l.g(event, "event");
                Object obj2 = event.f15331b;
                E9.b bVar = obj2 instanceof E9.b ? (E9.b) obj2 : null;
                if (bVar != null) {
                    String str4 = bVar.f3287a;
                    long j10 = bVar.f3288b;
                    BaseCollectionViewModel baseCollectionViewModel = xVar.f4027b;
                    Object bVar2 = (baseCollectionViewModel.isCurrentCollection(str4) || baseCollectionViewModel.isCurrentCollection(j10)) ? I.a.f3983a : str4 != null ? new I.b(str4) : null;
                    if (bVar2 != null) {
                        bVar2.toString();
                        int i11 = event.f15330a;
                        if (i11 == 27) {
                            AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = bVar instanceof AddToLibrarySuccessMLEvent ? (AddToLibrarySuccessMLEvent) bVar : null;
                            if (addToLibrarySuccessMLEvent != null) {
                                if (bVar2.equals(I.a.f3983a)) {
                                    xVar.h(B7.g.d.f952a);
                                    xVar.g(D7.d.a.f2681a);
                                    y0 y0Var = xVar.f4033h;
                                    do {
                                        value = y0Var.getValue();
                                    } while (!y0Var.compareAndSet(value, B7.i.a((B7.i) value, null, null, null, null, false, true, 31)));
                                    xVar.e();
                                    xVar.f4029d.a();
                                } else {
                                    I.b bVar3 = bVar2 instanceof I.b ? (I.b) bVar2 : null;
                                    if (bVar3 != null && (str = bVar3.f3984a) != null && (itemIndexesById = xVar.f4027b.getItemIndexesById(str)) != null) {
                                        C1699g.c(xVar.f4026a, null, null, new B(itemIndexesById, xVar, str, addToLibrarySuccessMLEvent, null), 3);
                                    }
                                }
                            }
                        } else if (i11 == 29) {
                            RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent = bVar instanceof RemoveFromLibrarySuccessMLEvent ? (RemoveFromLibrarySuccessMLEvent) bVar : null;
                            if (removeFromLibrarySuccessMLEvent != null) {
                                boolean zEquals = bVar2.equals(I.a.f3983a);
                                BaseCollectionViewModel baseCollectionViewModel2 = xVar.f4027b;
                                if (zEquals) {
                                    y0 y0Var2 = xVar.f4033h;
                                    do {
                                        value2 = y0Var2.getValue();
                                    } while (!y0Var2.compareAndSet(value2, B7.i.a((B7.i) value2, null, null, null, null, false, false, 31)));
                                    xVar.g(D7.d.C0028d.f2684a);
                                    baseCollectionViewModel2.onContainerRemovedFromLibrary(removeFromLibrarySuccessMLEvent);
                                } else {
                                    I.b bVar4 = bVar2 instanceof I.b ? (I.b) bVar2 : null;
                                    if (bVar4 != null && (str2 = bVar4.f3984a) != null && (itemIndexesById2 = baseCollectionViewModel2.getItemIndexesById(str2)) != null) {
                                        Iterator<T> it = itemIndexesById2.iterator();
                                        while (it.hasNext()) {
                                            MediaEntity itemAtPos = baseCollectionViewModel2.getItemAtPos(((Number) it.next()).intValue());
                                            if (itemAtPos != null) {
                                                s.f3251a.getClass();
                                                LibraryAttributes libraryAttributes3 = itemAtPos.getLibraryAttributes();
                                                if (libraryAttributes3 != null) {
                                                    libraryAttributes3.setInMyLibrary(false);
                                                }
                                                LibraryAttributes libraryAttributes4 = itemAtPos.getLibraryAttributes();
                                                if (libraryAttributes4 != null) {
                                                    libraryAttributes4.setDownloaded(false);
                                                }
                                                LibraryAttributes libraryAttributes5 = itemAtPos.getLibraryAttributes();
                                                if (libraryAttributes5 != null) {
                                                    libraryAttributes5.setActionButtonState(0);
                                                }
                                                LibraryAttributes libraryAttributes6 = itemAtPos.getLibraryAttributes();
                                                if (libraryAttributes6 != null) {
                                                    libraryAttributes6.setPersistentId(0L);
                                                }
                                            }
                                        }
                                        J0 j0A = xVar.f4029d.a();
                                        xVar.d(str2);
                                        xVar.e();
                                        C1699g.c(xVar.f4026a, null, null, new C(j0A, xVar, removeFromLibrarySuccessMLEvent, null), 3);
                                    }
                                }
                            }
                        } else if (i11 == 41) {
                            Objects.toString(bVar2);
                            D7.d.a aVar = D7.d.a.f2681a;
                            v vVar = new v(xVar, i10);
                            xVar.getClass();
                            boolean zEquals2 = bVar2.equals(I.a.f3983a);
                            BaseCollectionViewModel baseCollectionViewModel3 = xVar.f4027b;
                            if (zEquals2) {
                                vVar.invoke();
                                xVar.g(aVar);
                                xVar.e();
                                baseCollectionViewModel3.reloadData();
                            } else {
                                if (!(bVar2 instanceof I.b)) {
                                    throw new p020ai.n();
                                }
                                String str5 = ((I.b) bVar2).f3984a;
                                if (baseCollectionViewModel3.getItemIndexesById(str5) != null) {
                                    xVar.d(str5);
                                    xVar.e();
                                }
                            }
                        } else if (i11 == 76) {
                            Objects.toString(bVar2);
                            if (bVar2.equals(I.a.f3983a)) {
                                xVar.f4027b.reloadData();
                            } else {
                                if (!(bVar2 instanceof I.b)) {
                                    throw new p020ai.n();
                                }
                                xVar.d(((I.b) bVar2).f3984a);
                                xVar.e();
                            }
                        } else if (i11 == 81) {
                            Objects.toString(bVar2);
                            if (bVar2.equals(I.a.f3983a)) {
                                MediaEntity mediaEntityCurrentContainer = xVar.f4027b.currentContainer();
                                xVar.l = false;
                                xVar.h(B7.g.d.f952a);
                                s sVar = s.f3251a;
                                p398t8.d dVar = p398t8.d.ERROR;
                                sVar.getClass();
                                s.b(mediaEntityCurrentContainer, dVar);
                                s.a(mediaEntityCurrentContainer, dVar);
                                xVar.k();
                                xVar.c();
                                xVar.j();
                                xVar.e();
                            }
                        } else if (i11 != 43) {
                            if (i11 != 44) {
                                switch (i11) {
                                    case 37:
                                        Objects.toString(bVar2);
                                        D7.d.c cVar = D7.d.c.f2683a;
                                        boolean zEquals3 = bVar2.equals(I.a.f3983a);
                                        BaseCollectionViewModel baseCollectionViewModel4 = xVar.f4027b;
                                        if (zEquals3) {
                                            Unit unit = Unit.f62964a;
                                            xVar.g(cVar);
                                            xVar.e();
                                            baseCollectionViewModel4.reloadData();
                                        } else {
                                            if (!(bVar2 instanceof I.b)) {
                                                throw new p020ai.n();
                                            }
                                            String str6 = ((I.b) bVar2).f3984a;
                                            if (baseCollectionViewModel4.getItemIndexesById(str6) != null) {
                                                xVar.d(str6);
                                                xVar.e();
                                            }
                                        }
                                        break;
                                    case 38:
                                        if (bVar2.equals(I.a.f3983a)) {
                                            xVar.h(B7.g.a.f949a);
                                            s sVar2 = s.f3251a;
                                            MediaEntity mediaEntityCurrentContainer2 = xVar.f4027b.currentContainer();
                                            p398t8.d dVar2 = p398t8.d.COMPLETE;
                                            sVar2.getClass();
                                            s.b(mediaEntityCurrentContainer2, dVar2);
                                            xVar.e();
                                        }
                                        break;
                                    case 39:
                                        Objects.toString(bVar2);
                                        D7.d.C0028d c0028d = D7.d.C0028d.f2684a;
                                        boolean zEquals4 = bVar2.equals(I.a.f3983a);
                                        BaseCollectionViewModel baseCollectionViewModel5 = xVar.f4027b;
                                        if (zEquals4) {
                                            Unit unit2 = Unit.f62964a;
                                            xVar.g(c0028d);
                                            xVar.e();
                                            baseCollectionViewModel5.reloadData();
                                        } else {
                                            if (!(bVar2 instanceof I.b)) {
                                                throw new p020ai.n();
                                            }
                                            String str7 = ((I.b) bVar2).f3984a;
                                            if (baseCollectionViewModel5.getItemIndexesById(str7) != null) {
                                                xVar.d(str7);
                                                xVar.e();
                                            }
                                        }
                                        break;
                                }
                            } else {
                                RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent = bVar instanceof RemoveOfflineAvailableSuccessMLEvent ? (RemoveOfflineAvailableSuccessMLEvent) bVar : null;
                                if (removeOfflineAvailableSuccessMLEvent != null) {
                                    BaseCollectionViewModel baseCollectionViewModel6 = xVar.f4027b;
                                    MediaEntity mediaEntityCurrentContainer3 = baseCollectionViewModel6.currentContainer();
                                    if (bVar2.equals(I.a.f3983a)) {
                                        xVar.h(B7.g.d.f952a);
                                        xVar.g(D7.d.c.f2683a);
                                        s sVar3 = s.f3251a;
                                        p398t8.d dVar3 = p398t8.d.CANCEL;
                                        sVar3.getClass();
                                        s.b(mediaEntityCurrentContainer3, dVar3);
                                        s.a(mediaEntityCurrentContainer3, dVar3);
                                        xVar.k();
                                        xVar.e();
                                        baseCollectionViewModel6.onContainerOfflineRemoved();
                                    } else {
                                        I.b bVar5 = bVar2 instanceof I.b ? (I.b) bVar2 : null;
                                        if (bVar5 != null && (str3 = bVar5.f3984a) != null && (itemIndexesById3 = baseCollectionViewModel6.getItemIndexesById(str3)) != null) {
                                            Iterator<T> it2 = itemIndexesById3.iterator();
                                            while (it2.hasNext()) {
                                                MediaEntity itemAtPos2 = baseCollectionViewModel6.getItemAtPos(((Number) it2.next()).intValue());
                                                if (itemAtPos2 != null) {
                                                    s.f3251a.getClass();
                                                    LibraryAttributes libraryAttributes7 = itemAtPos2.getLibraryAttributes();
                                                    if (libraryAttributes7 != null) {
                                                        libraryAttributes7.setDownloaded(false);
                                                    }
                                                    LibraryAttributes libraryAttributes8 = itemAtPos2.getLibraryAttributes();
                                                    if (libraryAttributes8 != null) {
                                                        libraryAttributes8.setActionButtonState(1);
                                                    }
                                                    if (mediaEntityCurrentContainer3 != null && (libraryAttributes2 = mediaEntityCurrentContainer3.getLibraryAttributes()) != null) {
                                                        libraryAttributes2.setDownloaded(false);
                                                    }
                                                    if (mediaEntityCurrentContainer3 != null && (libraryAttributes = mediaEntityCurrentContainer3.getLibraryAttributes()) != null) {
                                                        LibraryAttributes libraryAttributes9 = mediaEntityCurrentContainer3.getLibraryAttributes();
                                                        libraryAttributes.setActionButtonState((libraryAttributes9 == null || !libraryAttributes9.getInMyLibrary()) ? 0 : 1);
                                                    }
                                                }
                                            }
                                            if (kotlin.jvm.internal.l.c(((B7.i) xVar.f4034i.f16135a.getValue()).f959a, B7.g.a.f949a)) {
                                                xVar.h(B7.g.d.f952a);
                                            }
                                            xVar.d(str3);
                                            xVar.e();
                                            baseCollectionViewModel6.onTracksOfflineRemoved(removeOfflineAvailableSuccessMLEvent);
                                        }
                                    }
                                }
                            }
                        } else if (bVar2.equals(I.a.f3983a)) {
                            xVar.a(D7.d.c.f2683a);
                        }
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f39858b = baseCollectionViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f39858b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39857a;
            if (i10 == 0) {
                r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15343k;
                a aVar2 = new a(this.f39858b);
                this.f39857a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$4", f = "BaseCollectionViewModel.kt", l = {BR.sharedPlaylist}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39861b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ BaseCollectionViewModel<T> f39862a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f39862a = baseCollectionViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                Jj.a aVarS;
                LibraryAttributes libraryAttributes;
                P9.c cVar = (P9.c) obj;
                String str = cVar.f15329a.f41790a;
                if (str != null) {
                    x xVar = ((BaseCollectionViewModel) this.f39862a).libraryStateMachine;
                    v0 v0Var = cVar.f15329a;
                    xVar.getClass();
                    BaseCollectionViewModel baseCollectionViewModel = xVar.f4027b;
                    boolean zIsCurrentCollection = baseCollectionViewModel.isCurrentCollection(str);
                    int i10 = v0Var.f41791b;
                    boolean zIsFavorite = false;
                    if (zIsCurrentCollection) {
                        MediaEntity mediaEntityCurrentContainer = baseCollectionViewModel.currentContainer();
                        if (mediaEntityCurrentContainer != null && (libraryAttributes = mediaEntityCurrentContainer.getLibraryAttributes()) != null) {
                            libraryAttributes.setLikeState(i10);
                        }
                        MediaEntity mediaEntityCurrentContainer2 = baseCollectionViewModel.currentContainer();
                        if (mediaEntityCurrentContainer2 != null) {
                            zIsFavorite = mediaEntityCurrentContainer2.isFavorite();
                        } else if (i10 == 2) {
                            zIsFavorite = true;
                        }
                        xVar.i(zIsFavorite);
                        baseCollectionViewModel.onContainerFavoriteUpdated(i10);
                    } else {
                        MediaEntity itemById = baseCollectionViewModel.getItemById(str);
                        LibraryAttributes libraryAttributes2 = itemById != null ? itemById.getLibraryAttributes() : null;
                        if (libraryAttributes2 != null) {
                            libraryAttributes2.setLikeState(i10);
                        }
                        boolean z10 = i10 == 2;
                        if (itemById != null) {
                            itemById.getTitle();
                        }
                        K k10 = xVar.f4030e;
                        k10.getClass();
                        y0 y0Var = k10.f3987a;
                        if (((u.a) ((Jj.a) y0Var.getValue()).get(str)) != null) {
                            do {
                                value = y0Var.getValue();
                                aVarS = (Jj.a) value;
                                u.a aVar = (u.a) aVarS.get(str);
                                if (aVar != null) {
                                    u.a aVarA = u.a.a(aVar, null, null, false, z10, false, false, 55);
                                    if (!kotlin.jvm.internal.l.c(aVarA, aVar)) {
                                        aVarS = aVarS.S(str, aVarA);
                                    }
                                }
                            } while (!y0Var.compareAndSet(value, aVarS));
                        }
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f39861b = baseCollectionViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f39861b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39860a;
            if (i10 == 0) {
                r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.l;
                a aVar2 = new a(this.f39861b);
                this.f39860a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$5", f = "BaseCollectionViewModel.kt", l = {387}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f39863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39865c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f39865c = baseCollectionViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f39865c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            j0 j0Var;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39864b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    j0 j0Var2 = ((BaseCollectionViewModel) this.f39865c)._upsellBannerTitle;
                    Q7.n.a aVar2 = Q7.n.f15730a;
                    this.f39863a = j0Var2;
                    this.f39864b = 1;
                    Object objB = aVar2.b(this);
                    if (objB == aVar) {
                        return aVar;
                    }
                    obj = objB;
                    j0Var = j0Var2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j0Var = this.f39863a;
                    r.b(obj);
                }
                j0Var.setValue(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = BaseCollectionViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f39866a = new a();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public final int hashCode() {
                return -1245636109;
            }

            public final String toString() {
                return "InMemoryRefresh";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f39867a = new b();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public final int hashCode() {
                return -46321298;
            }

            public final String toString() {
                return "NetworkFetch";
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$nowPlaying$2$1", f = "BaseCollectionViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.q<C3882a, List<? extends D7.h>, Continuation<? super D7.e>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ C3882a f39868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ List f39869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39870c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super h> continuation) {
            super(3, continuation);
            this.f39870c = baseCollectionViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(C3882a c3882a, List<? extends D7.h> list, Continuation<? super D7.e> continuation) {
            h hVar = new h(this.f39870c, continuation);
            hVar.f39868a = c3882a;
            hVar.f39869b = list;
            return hVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            C3882a c3882a = this.f39868a;
            List list = this.f39869b;
            boolean z10 = c3882a.f46320b;
            BaseCollectionViewModel<T> baseCollectionViewModel = this.f39870c;
            if (z10 && baseCollectionViewModel.isPlayingFromThisCollection(c3882a)) {
                return new D7.e(baseCollectionViewModel.findMatchingRowIds(list, c3882a));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$queueCapabilityState$1", f = "BaseCollectionViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.q<Boolean, Boolean, Continuation<? super D7.f>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f39871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f39872b;

        @Override // p308oi.q
        public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super D7.f> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            i iVar = new i(3, continuation);
            iVar.f39871a = zBooleanValue;
            iVar.f39872b = zBooleanValue2;
            return iVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return new D7.f(this.f39871a, this.f39872b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$reloadFromCloudServiceEvent$1", f = "BaseCollectionViewModel.kt", l = {897}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaApiQueryCmd f39874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39875c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MediaApiQueryCmd mediaApiQueryCmd, BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f39874b = mediaApiQueryCmd;
            this.f39875c = baseCollectionViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f39874b, this.f39875c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objPrevious;
            MediaEntity[] data;
            Object objPrevious2;
            MediaEntity[] data2;
            BaseCollectionViewModel<T> baseCollectionViewModel = this.f39875c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39873a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    C1822a0 c1822a0 = new C1822a0(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(this.f39874b));
                    this.f39873a = 1;
                    obj = Q0.G(c1822a0, new ArrayList(), this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                List list = (List) obj;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) objPrevious;
                    Set<Integer> sources = mediaApiResponse.getSources();
                    if (sources != null && sources.contains(new Integer(1)) && (data2 = mediaApiResponse.getData()) != null && data2.length != 0) {
                        break;
                    }
                }
                MediaApiResponse mediaApiResponse2 = (MediaApiResponse) objPrevious;
                if (mediaApiResponse2 == null) {
                    ListIterator listIterator2 = list.listIterator(list.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator2.previous();
                        MediaEntity[] data3 = ((MediaApiResponse) objPrevious2).getData();
                        if (data3 != null && data3.length != 0) {
                            break;
                        }
                    }
                    mediaApiResponse2 = (MediaApiResponse) objPrevious2;
                }
                MediaEntity mediaEntity = (mediaApiResponse2 == null || (data = mediaApiResponse2.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
                MediaEntity mediaEntity2 = mediaEntity != null ? mediaEntity : null;
                if (mediaEntity2 == null) {
                    String unused = BaseCollectionViewModel.TAG;
                    return Unit.f62964a;
                }
                baseCollectionViewModel.reconcileFromResync(mediaEntity2);
                x xVar = ((BaseCollectionViewModel) baseCollectionViewModel).libraryStateMachine;
                xVar.f4029d.a();
                xVar.e();
                ((BaseCollectionViewModel) baseCollectionViewModel).loadTrigger.postValue(g.a.f39866a);
                baseCollectionViewModel.publishContainerState();
                String unused2 = BaseCollectionViewModel.TAG;
                mediaEntity2.getId();
                return Unit.f62964a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused3) {
                String unused4 = BaseCollectionViewModel.TAG;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1", f = "BaseCollectionViewModel.kt", l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f39878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel<T> f39879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ T f39880e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1$1$1", f = "BaseCollectionViewModel.kt", l = {FcKind.MULTIPLY_RADIO_LIST}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39881a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseCollectionViewModel<T> f39882b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ T f39883c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ ArtworkVariantType f39884d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseCollectionViewModel<T> baseCollectionViewModel, T t9, ArtworkVariantType artworkVariantType, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39882b = baseCollectionViewModel;
                this.f39883c = t9;
                this.f39884d = artworkVariantType;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f39882b, this.f39883c, this.f39884d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39881a;
                if (i10 == 0) {
                    r.b(obj);
                    E7.c cVar = ((BaseCollectionViewModel) this.f39882b).artworkResolver;
                    this.f39881a = 1;
                    if (cVar.b(this.f39883c, this.f39884d, this) == aVar) {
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
        public k(Set<? extends ArtworkVariantType> set, BaseCollectionViewModel<T> baseCollectionViewModel, T t9, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f39878c = set;
            this.f39879d = baseCollectionViewModel;
            this.f39880e = t9;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Set] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f39878c, this.f39879d, this.f39880e, continuation);
            kVar.f39877b = obj;
            return kVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39876a;
            T t9 = this.f39880e;
            BaseCollectionViewModel<T> baseCollectionViewModel = this.f39879d;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g10 = (G) this.f39877b;
                    Iterable iterable = (Iterable) this.f39878c;
                    ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C1699g.a(g10, null, null, new a(baseCollectionViewModel, t9, (ArtworkVariantType) it.next(), null), 3));
                    }
                    this.f39876a = 1;
                    obj = G.b.d(arrayList, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                if (baseCollectionViewModel.getData() != t9) {
                    return Unit.f62964a;
                }
                String unused = BaseCollectionViewModel.TAG;
                baseCollectionViewModel.publishHeader();
                return Unit.f62964a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = BaseCollectionViewModel.TAG;
                return Unit.f62964a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = BaseCollectionViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements InterfaceC1832g<Pair<? extends T, ? extends MediaEntity[]>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g f39885a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f39886a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$trackDisplayItems_delegate$lambda$14$$inlined$map$1$2", f = "BaseCollectionViewModel.kt", l = {50}, m = "emit")
            public static final class C0472a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f39887a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39888b;

                public C0472a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f39887a = obj;
                    this.f39888b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f39886a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0472a c0472a;
                Map<String, Relationship> relationships;
                Relationship relationship;
                if (continuation instanceof C0472a) {
                    c0472a = (C0472a) continuation;
                    int i10 = c0472a.f39888b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0472a.f39888b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0472a = new C0472a(continuation);
                    }
                } else {
                    c0472a = new C0472a(continuation);
                }
                Object obj2 = c0472a.f39887a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0472a.f39888b;
                if (i11 == 0) {
                    r.b(obj2);
                    MediaEntity mediaEntity = (MediaEntity) ((Pair) obj).component1();
                    Pair pair = new Pair(mediaEntity, (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities());
                    c0472a.f39888b = 1;
                    if (this.f39886a.emit(pair, c0472a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public m(InterfaceC1832g interfaceC1832g) {
            this.f39885a = interfaceC1832g;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f39885a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements InterfaceC1832g<List<? extends D7.h>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1829e f39890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionViewModel f39891b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f39892a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseCollectionViewModel f39893b;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$trackDisplayItems_delegate$lambda$14$$inlined$map$2$2", f = "BaseCollectionViewModel.kt", l = {50}, m = "emit")
            public static final class C0473a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f39894a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39895b;

                public C0473a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f39894a = obj;
                    this.f39895b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h, BaseCollectionViewModel baseCollectionViewModel) {
                this.f39892a = interfaceC1833h;
                this.f39893b = baseCollectionViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0473a c0473a;
                if (continuation instanceof C0473a) {
                    c0473a = (C0473a) continuation;
                    int i10 = c0473a.f39895b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0473a.f39895b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0473a = new C0473a(continuation);
                    }
                } else {
                    c0473a = new C0473a(continuation);
                }
                Object obj2 = c0473a.f39894a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0473a.f39895b;
                if (i11 == 0) {
                    r.b(obj2);
                    MediaEntity mediaEntity = (MediaEntity) ((Pair) obj).component1();
                    List<D7.h> listTransformToTrackList = mediaEntity != null ? this.f39893b.transformToTrackList(mediaEntity) : null;
                    if (listTransformToTrackList == null) {
                        listTransformToTrackList = p042bi.x.f36258a;
                    }
                    c0473a.f39895b = 1;
                    if (this.f39892a.emit(listTransformToTrackList, c0473a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public n(C1829e c1829e, BaseCollectionViewModel baseCollectionViewModel) {
            this.f39890a = c1829e;
            this.f39891b = baseCollectionViewModel;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super List<? extends D7.h>> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f39890a.collect(new a(interfaceC1833h, this.f39891b), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCollectionViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        int i10 = 0;
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.persistentId = 0L;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.selectedItemIds = linkedHashSet;
        this.autoPlay = new J<>();
        y0 y0VarA = z0.a(Boolean.FALSE);
        this._isPageSettled = y0VarA;
        this.isPageSettled = Q0.f(y0VarA);
        this.playbackHelper = new E7.i();
        this.libraryHelper = E7.g.f3220a;
        E7.c cVar = new E7.c(null);
        this.artworkResolver = cVar;
        this.colorSchemeHelper = new f(cVar);
        this.classicalHelper = new p220k7.e();
        this.libraryStateMachine = new x(c0.a(this), this);
        int i11 = p258m7.f.f65148k;
        this.headerState = new B7.e(m7.f.a.d());
        this.errorLiveData = new MutableLiveData<>();
        this.offlineBannerVisibleLiveData = new MutableLiveData<>();
        this.loadTrigger = new MutableLiveData<>(g.b.f39867a);
        this.selectedItemStateLiveData = new MutableLiveData<>(p042bi.v.R0(linkedHashSet));
        this.metricsPageRenderEvent = pageRenderEvent;
        y0 y0VarA2 = z0.a(null);
        this._upsellBannerTitle = y0VarA2;
        this.upsellBannerTitle = Q0.f(y0VarA2);
        this.nowPlaying = p020ai.l.b(new C1127f(this, i10));
        C3890e.f46359a.getClass();
        this.queueCapabilityState = Q0.E(Q0.o(Q0.z(new f0(C3890e.f46369k, C3890e.f46367i, new i(3, null)), Y.f13596a)), c0.a(this), u0.a.a(2), D7.f.f2686c);
        C5143u0.f60961a.getClass();
        this.motionEnabled = Q0.E(C5143u0.l(), c0.a(this), u0.a.a(2), Boolean.valueOf(C5143u0.c()));
        this._isAddMusicMode = p020ai.l.b(new C1130i(i10));
        this.isAddMusicMode = p020ai.l.b(new C1131j(this, i10));
        this.result = p020ai.l.b(new C0966i(this, 1));
        this._footerData = p020ai.l.b(new C1132k(i10));
        this.footerData = p020ai.l.b(new F7.l(this, i10));
        this._actionButtonState = p020ai.l.b(new F7.m(this, i10));
        this.actionButtonState = p020ai.l.b(new F7.n(this, i10));
        this.trackDisplayItems = p020ai.l.b(new o(this, i10));
        this.trackListFlow = p020ai.l.b(new F7.p(this, i10));
        l lVar = new l(D.a.f13561a);
        this.coroutineExceptionHandler = lVar;
        C1699g.c(c0.a(this), lVar, null, new a(this, null), 2);
        C1699g.c(c0.a(this), lVar, null, new b(this, null), 2);
        C1699g.c(c0.a(this), lVar, null, new c(this, null), 2);
        C1699g.c(c0.a(this), lVar, null, new d(this, null), 2);
        C1699g.c(c0.a(this), Xj.b.f26480b.plus(lVar), null, new e(this, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 _actionButtonState_delegate$lambda$8(BaseCollectionViewModel baseCollectionViewModel) {
        return z0.a(baseCollectionViewModel.getActionButtonState(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 _footerData_delegate$lambda$6() {
        return z0.a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 _isAddMusicMode_delegate$lambda$1() {
        return z0.a(Boolean.FALSE);
    }

    private final C3348b actionButtonFor(B7.h state) {
        C3348b c3348b;
        E7.g gVar = this.libraryHelper;
        MediaEntity data = getData();
        boolean isShowOfflineContentOnly = getIsShowOfflineContentOnly();
        gVar.getClass();
        kotlin.jvm.internal.l.g(state, "displayState");
        if (isShowOfflineContentOnly) {
            return new C3348b(EnumC3347a.ADD, R.string.ax_album_add_to_library_content_description, false, false);
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (!(mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady())) {
            return new C3348b(EnumC3347a.ADD, R.string.ax_album_add_to_library_content_description, true, true);
        }
        if (data == null) {
            return new C3348b(EnumC3347a.ADD, R.string.ax_album_add_to_library_content_description, false, true);
        }
        if (state.equals(B7.h.e.f958a)) {
            c3348b = new C3348b(EnumC3347a.ADD, R.string.ax_album_add_to_library_content_description, true, true);
        } else if (state.equals(B7.h.c.f956a)) {
            c3348b = new C3348b(EnumC3347a.DOWNLOAD, R.string.ax_album_download_album_content_description, true, true);
        } else if (state.equals(B7.h.b.f955a)) {
            c3348b = new C3348b(EnumC3347a.DOWNLOADING, R.string.ax_album_download_album_content_description, true, true);
        } else if (state.equals(B7.h.a.f954a)) {
            c3348b = new C3348b(EnumC3347a.DOWNLOADED, R.string.ax_album_downloaded_album_content_description, true, true);
        } else {
            if (!state.equals(B7.h.d.f957a)) {
                throw new p020ai.n();
            }
            c3348b = new C3348b(EnumC3347a.LOADING, R.string.ax_album_add_to_library_content_description, false, true);
        }
        data.getTitle();
        c3348b.toString();
        return c3348b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 actionButtonState_delegate$lambda$9(BaseCollectionViewModel baseCollectionViewModel) {
        return Q0.f(baseCollectionViewModel.get_actionButtonState());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    private final p258m7.f computeColorScheme(MediaEntity entity, boolean isUberHeader, boolean motionEnabled, boolean isConnected) {
        String color;
        Gradient editorialArtworkGradient;
        if (!isAddMusicMode().getValue().booleanValue()) {
            p258m7.c.f65114g.getClass();
            if (!((Boolean) ((x0) C5107c.f60728X.getValue()).getValue()).booleanValue()) {
                f fVar = this.colorSchemeHelper;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                fVar.getClass();
                kotlin.jvm.internal.l.g(entity, "entity");
                EditorialVideo editorialVideo = entity.getEditorialVideo(isUberHeader ? EditorialVideo.Flavor.DETAIL_TALL : EditorialVideo.Flavor.DETAIL_SQUARE);
                E7.c cVar = fVar.f3219a;
                if (isUberHeader) {
                    EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
                    EditorialVideo editorialVideo2 = entity.getEditorialVideo(flavor);
                    String str = cVar.d(entity, true, editorialVideo2, isConnected).f3209a;
                    if (str == null || !motionEnabled || str.length() <= 0) {
                        str = null;
                    }
                    if (str == null || editorialVideo2 == null || (editorialArtworkGradient = editorialVideo2.getPreviewFrameArtworkGradient()) == null) {
                        editorialArtworkGradient = entity.getEditorialArtworkGradient(flavor.getFallbackArt(), true);
                    }
                    if (editorialArtworkGradient != null) {
                        color = editorialArtworkGradient.getColor();
                    } else {
                        color = null;
                    }
                } else {
                    color = null;
                }
                boolean z10 = true ^ isUberHeader;
                if (color == null) {
                    EditorialVideo editorialVideo3 = entity.getEditorialVideo(!isUberHeader ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL);
                    E7.c.a aVarC = E7.c.c(entity, z10, editorialVideo3);
                    String str2 = cVar.d(entity, isUberHeader, editorialVideo3, isConnected).f3209a;
                    if (str2 == null || !motionEnabled || str2.length() <= 0) {
                        str2 = null;
                    }
                    color = str2 != null ? aVarC.f3207a : aVarC.f3208b;
                }
                if (color == null) {
                    int i10 = p258m7.f.f65148k;
                    return m7.f.a.d();
                }
                int i11 = p258m7.f.f65148k;
                return m7.f.a.c(contextA, color, editorialVideo != null ? editorialVideo.getPreviewFrame() : null);
            }
        }
        int i12 = p258m7.f.f65148k;
        return m7.f.a.d();
    }

    public static /* synthetic */ <T extends MediaEntity> Object fetchLibraryAttributesFromSource$suspendImpl(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super LibraryAttributes> continuation) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<D7.s> findMatchingRowIds(List<D7.h> rows, C3882a playbackState) {
        String str = playbackState.f46319a;
        HashSet hashSet = new HashSet();
        for (D7.h hVar : rows) {
            boolean z10 = false;
            boolean z11 = str != null && str.equals(hVar.f2691a.f2742a);
            Long l10 = playbackState.f46323e;
            if (l10 != null && l10.equals(hVar.f2693c.f2712b)) {
                z10 = true;
            }
            D7.s sVar = hVar.f2691a;
            if (!z11 && !z10) {
                sVar = null;
            }
            if (sVar != null) {
                hashSet.add(sVar);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 footerData_delegate$lambda$7(BaseCollectionViewModel baseCollectionViewModel) {
        return Q0.f(baseCollectionViewModel.get_footerData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n0<LibraryAttributes> getContainerLibraryAttributes() {
        return this.libraryStateMachine.f4035j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x0<List<D7.h>> getTrackDisplayItems() {
        return (x0) this.trackDisplayItems.getValue();
    }

    private final j0<C3348b> get_actionButtonState() {
        return (j0) this._actionButtonState.getValue();
    }

    private final j0<A7.a> get_footerData() {
        return (j0) this._footerData.getValue();
    }

    private final j0<Boolean> get_isAddMusicMode() {
        return (j0) this._isAddMusicMode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 isAddMusicMode_delegate$lambda$2(BaseCollectionViewModel baseCollectionViewModel) {
        return Q0.f(baseCollectionViewModel.get_isAddMusicMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPlayingFromThisCollection(C3882a playbackState) {
        MediaEntity data = getData();
        if (data == null) {
            return false;
        }
        String str = playbackState.f46321c;
        boolean z10 = str != null && (str.equals(data.getId()) || str.equals(data.getId()));
        Long l10 = playbackState.f46322d;
        return z10 || (l10 != null && l10.equals(data.getPersistentId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 nowPlaying_delegate$lambda$0(BaseCollectionViewModel baseCollectionViewModel) {
        return Q0.E(Q0.o(Q0.z(new f0(C3890e.f46365g, baseCollectionViewModel.getTrackDisplayItems(), new h(baseCollectionViewModel, null)), Y.f13596a)), c0.a(baseCollectionViewModel), u0.a.a(2), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishActionButton() {
        get_actionButtonState().setValue(getActionButtonState(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishContainerState() {
        publishHeader();
        publishFooter();
        publishActionButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishFooter() {
        j0<A7.a> j0Var = get_footerData();
        MediaEntity data = getData();
        j0Var.setValue(data != null ? transformToFooter(data) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x019a  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01af  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:146:0x021d  */
    /* JADX WARN: Code duplicated, block: B:149:0x023f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0242  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:89:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x0160  */
    /* JADX WARN: Code duplicated, block: B:93:0x016e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x0174  */
    /* JADX WARN: Code duplicated, block: B:98:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void publishHeader() {
        boolean zA;
        boolean z10;
        E7.c.C0035c c0035c;
        E7.c.C0035c c0035c2;
        boolean z11;
        E7.c.C0035c c0035cD;
        String str;
        E7.c.a aVarC;
        String str2;
        C2558y c2558y;
        E7.c.b bVar;
        Artwork editorialArtwork;
        boolean z12;
        String str3;
        W2 w10;
        int iB;
        B7.a bVar2;
        boolean z13;
        M0.g gVarJ;
        C1640b c1640b;
        C1640b c1640bC;
        String[] imageTraits;
        String str4;
        String previewFrameImageUrl;
        String strInvoke;
        String strInvoke2;
        MediaEntity data = getData();
        if (data == null) {
            return;
        }
        E7.c cVar = this.artworkResolver;
        boolean z14 = this.isTablet;
        cVar.getClass();
        if (z14) {
            zA = false;
        } else if ((data instanceof Playlist) && data.isUserCreatedPlaylist()) {
            if (!E7.c.a(data)) {
                EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
                boolean zHasEditorialVideo = data.hasEditorialVideo(flavor);
                boolean zHasEditorialArtwork = data.hasEditorialArtwork(flavor.getFallbackArt());
                if (!zHasEditorialVideo && !zHasEditorialArtwork) {
                    zA = false;
                }
            }
            zA = true;
        } else if ((data instanceof LibraryPlaylist) || (data instanceof LibraryAlbum)) {
            zA = E7.c.a(data);
        } else {
            EditorialVideo.Flavor flavor2 = EditorialVideo.Flavor.DETAIL_TALL;
            boolean zHasEditorialVideo2 = data.hasEditorialVideo(flavor2);
            boolean zHasEditorialArtwork2 = data.hasEditorialArtwork(flavor2.getFallbackArt());
            if (zHasEditorialVideo2 || zHasEditorialArtwork2) {
                zA = true;
            } else {
                zA = false;
            }
        }
        boolean zBooleanValue = this.motionEnabled.getValue().booleanValue();
        boolean hasNetworkConnection = getHasNetworkConnection();
        p258m7.f colorScheme = computeColorScheme(data, zA, zBooleanValue, hasNetworkConnection);
        B7.e eVar = this.headerState;
        B7.d dVarTransformToHeaderMetadata = transformToHeaderMetadata(data);
        E7.c cVar2 = this.artworkResolver;
        cVar2.getClass();
        kotlin.jvm.internal.l.g(colorScheme, "colorScheme");
        boolean z15 = !zA;
        EditorialVideo editorialVideo = data.getEditorialVideo(!zA ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL);
        ArtworkVariantType artworkVariantType = zA ? ArtworkVariantType.PORTRAIT : ArtworkVariantType.DEFAULT;
        if (E7.c.e(data)) {
            Long persistentId = data.getPersistentId();
            z10 = zA;
            if (persistentId != null) {
                long jLongValue = persistentId.longValue();
                LibraryAttributes libraryAttributes = data.getLibraryAttributes();
                Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
                String str5 = allArtworkTokens != null ? allArtworkTokens.get(artworkVariantType) : null;
                String str6 = allArtworkTokens != null ? allArtworkTokens.get(ArtworkVariantType.DEFAULT) : null;
                if ((str5 != null && str5.length() != 0) || (str6 != null && str6.length() != 0)) {
                    p308oi.l<String, String> lVar = cVar2.f3205a;
                    if (str5 == null || str5.length() == 0 || (strInvoke2 = lVar.invoke(N.q(jLongValue, str5, artworkVariantType))) == null) {
                        ArtworkVariantType artworkVariantType2 = ArtworkVariantType.DEFAULT;
                        if (artworkVariantType == artworkVariantType2 || str6 == null || str6.length() == 0 || (strInvoke = lVar.invoke(N.q(jLongValue, str6, artworkVariantType2))) == null) {
                            c0035c2 = new E7.c.C0035c(null, E7.c.b.LIBRARY);
                        } else {
                            c0035c = new E7.c.C0035c(strInvoke, E7.c.b.LIBRARY);
                        }
                    } else {
                        c0035c2 = new E7.c.C0035c(strInvoke2, E7.c.b.LIBRARY);
                    }
                }
                c0035c2 = c0035c;
            } else {
                c0035c2 = new E7.c.C0035c(null, E7.c.b.LIBRARY);
            }
            z11 = z10;
            c0035cD = cVar2.d(data, z11, editorialVideo, hasNetworkConnection);
            str = c0035cD.f3209a;
            if (str != null || !zBooleanValue || str.length() <= 0) {
                str = null;
            }
            aVarC = E7.c.c(data, z15, editorialVideo);
            str2 = aVarC.f3208b;
            if (str2 != null) {
                c2558y = new C2558y(F3.m.c(F.o(str2)));
            } else {
                c2558y = null;
            }
            if (str != null) {
                bVar = c0035cD.f3210b;
            } else {
                bVar = c0035c2.f3210b;
            }
            if (!z11) {
                editorialArtwork = null;
            } else if (str != null || editorialVideo == null || (editorialArtwork = editorialVideo.getPreviewFrame()) == null) {
            }
            z12 = colorScheme.f65118c;
            str3 = c0035c2.f3209a;
            if (str != null) {
                if (editorialVideo != null && (previewFrameImageUrl = editorialVideo.getPreviewFrameImageUrl()) != null) {
                    str3 = previewFrameImageUrl;
                }
                str4 = aVarC.f3207a;
                if (str4 != null) {
                    c2558y = new C2558y(F3.m.c(F.o(str4)));
                }
                bVar2 = new B7.a.C0013a(str, str3, c2558y);
            } else {
                w10 = cVar2.f3206b;
                if (z11) {
                    iB = w10.b(data);
                } else if (E7.c.a(data) && editorialVideo == null) {
                    if (editorialArtwork != null) {
                        Attributes attributes = data.getAttributes();
                        if (!editorialArtwork.equals(attributes != null ? attributes.getArtwork() : null)) {
                            if (str3 != null) {
                                w10.getClass();
                                iB = W2.O(data, z12);
                            } else {
                                w10.getClass();
                                iB = W2.O(data, z12);
                            }
                        }
                    }
                    iB = w10.b(data);
                } else if (str3 != null || str3.length() == 0) {
                    w10.getClass();
                    iB = W2.O(data, z12);
                } else {
                    iB = 0;
                }
                bVar2 = new B7.a.b(str3, iB, c2558y);
            }
            if (bVar == E7.c.b.CATALOG || editorialArtwork == null || (imageTraits = editorialArtwork.getImageTraits()) == null || !p042bi.n.N(imageTraits, Artwork.ImageTrait.HAS_TITLE)) {
                z13 = false;
            } else {
                z13 = true;
            }
            Objects.toString(artworkVariantType);
            Objects.toString(bVar);
            bVar2.toString();
            B7.b bVar3 = new B7.b(bVar2, z13);
            eVar.getClass();
            C0 c10 = eVar.f943d;
            C0 c11 = eVar.f942c;
            C0 c12 = eVar.f941b;
            C0 c13 = eVar.f940a;
            gVarJ = M0.n.j();
            if (gVarJ instanceof C1640b) {
                c1640b = (C1640b) gVarJ;
            } else {
                c1640b = null;
            }
            if (c1640b != null || (c1640bC = c1640b.C(null, null)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                M0.g gVarJ2 = c1640bC.j();
                try {
                    if (!kotlin.jvm.internal.l.c((B7.d) c13.getValue(), dVarTransformToHeaderMetadata)) {
                        c13.setValue(dVarTransformToHeaderMetadata);
                    }
                    if (((Boolean) c12.getValue()).booleanValue() != z11) {
                        c12.setValue(Boolean.valueOf(z11));
                    }
                    if (!kotlin.jvm.internal.l.c((B7.b) c11.getValue(), bVar3)) {
                        c11.setValue(bVar3);
                    }
                    p258m7.f other = (p258m7.f) c10.getValue();
                    kotlin.jvm.internal.l.g(other, "other");
                    if (z12 != other.f65118c || colorScheme.f65116a != other.f65116a || colorScheme.f65117b != other.f65117b || colorScheme.f65149i != other.f65149i || colorScheme.f65150j != other.f65150j) {
                        c10.setValue(colorScheme);
                    }
                    Unit unit = Unit.f62964a;
                    M0.g.q(gVarJ2);
                    c1640bC.w().a();
                    c1640bC.c();
                    return;
                } catch (Throwable th2) {
                    M0.g.q(gVarJ2);
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    c1640bC.c();
                    throw th4;
                }
            }
        }
        z10 = zA;
        c0035c = new E7.c.C0035c(data.getEditorialArtworkImageUrl((!z10 ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL).getFallbackArt(), true), E7.c.b.CATALOG);
        c0035c2 = c0035c;
        z11 = z10;
        c0035cD = cVar2.d(data, z11, editorialVideo, hasNetworkConnection);
        str = c0035cD.f3209a;
        if (str != null) {
            str = null;
        } else {
            str = null;
        }
        aVarC = E7.c.c(data, z15, editorialVideo);
        str2 = aVarC.f3208b;
        if (str2 != null) {
            c2558y = new C2558y(F3.m.c(F.o(str2)));
        } else {
            c2558y = null;
        }
        if (str != null) {
            bVar = c0035cD.f3210b;
        } else {
            bVar = c0035c2.f3210b;
        }
        if (!z11) {
            editorialArtwork = str != null ? data.getEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true) : data.getEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
        } else {
            editorialArtwork = null;
        }
        z12 = colorScheme.f65118c;
        str3 = c0035c2.f3209a;
        if (str != null) {
            if (editorialVideo != null) {
                str3 = previewFrameImageUrl;
            }
            str4 = aVarC.f3207a;
            if (str4 != null) {
                c2558y = new C2558y(F3.m.c(F.o(str4)));
            }
            bVar2 = new B7.a.C0013a(str, str3, c2558y);
        } else {
            w10 = cVar2.f3206b;
            if (z11) {
                iB = w10.b(data);
            } else if (E7.c.a(data)) {
                if (str3 != null) {
                    w10.getClass();
                    iB = W2.O(data, z12);
                } else {
                    w10.getClass();
                    iB = W2.O(data, z12);
                }
            } else if (str3 != null) {
                w10.getClass();
                iB = W2.O(data, z12);
            } else {
                w10.getClass();
                iB = W2.O(data, z12);
            }
            bVar2 = new B7.a.b(str3, iB, c2558y);
        }
        if (bVar == E7.c.b.CATALOG) {
            z13 = false;
        } else {
            z13 = false;
        }
        Objects.toString(artworkVariantType);
        Objects.toString(bVar);
        bVar2.toString();
        B7.b bVar4 = new B7.b(bVar2, z13);
        eVar.getClass();
        C0 c14 = eVar.f943d;
        C0 c15 = eVar.f942c;
        C0 c16 = eVar.f941b;
        C0 c17 = eVar.f940a;
        gVarJ = M0.n.j();
        if (gVarJ instanceof C1640b) {
            c1640b = (C1640b) gVarJ;
        } else {
            c1640b = null;
        }
        if (c1640b != null) {
        }
        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshHeaderAndArtwork() {
        publishHeader();
        resolveLibraryArtworkIfNeeded();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void resolveLibraryArtworkIfNeeded() {
        LibraryAttributes libraryAttributes;
        Map<ArtworkVariantType, String> allArtworkTokens;
        String str;
        List listU;
        String str2;
        MediaEntity data = getData();
        if (data == null) {
            return;
        }
        E7.c cVar = this.artworkResolver;
        boolean zBooleanValue = ((Boolean) this.headerState.f941b.getValue()).booleanValue();
        boolean zBooleanValue2 = this.motionEnabled.getValue().booleanValue();
        boolean hasNetworkConnection = getHasNetworkConnection();
        cVar.getClass();
        boolean zE = E7.c.e(data);
        Set linkedHashSet = z.f36260a;
        if (zE && (libraryAttributes = data.getLibraryAttributes()) != null && (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) != null) {
            ArtworkVariantType artworkVariantType = zBooleanValue ? ArtworkVariantType.PORTRAIT_MOTION : ArtworkVariantType.MOTION;
            ArtworkVariantType artworkVariantType2 = zBooleanValue ? ArtworkVariantType.PORTRAIT : ArtworkVariantType.DEFAULT;
            String str3 = allArtworkTokens.get(artworkVariantType2);
            if ((str3 == null || str3.length() == 0) && ((str = allArtworkTokens.get((artworkVariantType2 = ArtworkVariantType.DEFAULT))) == null || str.length() == 0)) {
                artworkVariantType2 = null;
            }
            if (!zBooleanValue2 || !hasNetworkConnection || (str2 = allArtworkTokens.get(artworkVariantType)) == null || str2.length() == 0) {
                if (artworkVariantType2 == null) {
                    artworkVariantType2 = ArtworkVariantType.DEFAULT;
                }
                listU = p042bi.o.u(artworkVariantType2);
            } else {
                listU = p042bi.n.P(new ArtworkVariantType[]{artworkVariantType, artworkVariantType2});
            }
            linkedHashSet = new LinkedHashSet();
            for (Object obj : listU) {
                ArtworkVariantType artworkVariantType3 = (ArtworkVariantType) obj;
                String str4 = allArtworkTokens.get(artworkVariantType3);
                Long persistentId = data.getPersistentId();
                if (persistentId != null && str4 != null && str4.length() != 0) {
                    String strInvoke = cVar.f3205a.invoke(N.q(persistentId.longValue(), str4, artworkVariantType3));
                    if (strInvoke == null || strInvoke.length() == 0) {
                        linkedHashSet.add(obj);
                    }
                }
            }
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        data.getPersistentId();
        Attributes attributes = data.getAttributes();
        if (attributes != null) {
            attributes.getName();
        }
        linkedHashSet.toString();
        InterfaceC1721r0 interfaceC1721r0 = this.libraryArtworkJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.libraryArtworkJob = C1699g.c(c0.a(this), this.coroutineExceptionHandler, null, new k(linkedHashSet, this, data, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H result_delegate$lambda$5(BaseCollectionViewModel baseCollectionViewModel) {
        return Transformations.b(baseCollectionViewModel.loadTrigger, new C9.k(baseCollectionViewModel, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H result_delegate$lambda$5$lambda$4(BaseCollectionViewModel baseCollectionViewModel, g gVar) {
        if (kotlin.jvm.internal.l.c(gVar, g.b.f39867a)) {
            return UtilsKt.e(baseCollectionViewModel.loadDataFromRepo(), baseCollectionViewModel.selectedItemStateLiveData);
        }
        if (kotlin.jvm.internal.l.c(gVar, g.a.f39866a)) {
            return UtilsKt.e(new MutableLiveData(baseCollectionViewModel.getData()), baseCollectionViewModel.selectedItemStateLiveData);
        }
        throw new p020ai.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 trackDisplayItems_delegate$lambda$14(BaseCollectionViewModel baseCollectionViewModel) {
        m mVar = new m(C2916n.a(baseCollectionViewModel.getResult()));
        C1129h c1129h = new C1129h(0);
        C1550o c1550o = C1844t.f16209a;
        kotlin.jvm.internal.J.d(2, c1129h);
        return Q0.E(Q0.z(new n(C1844t.a(mVar, c1550o, c1129h), baseCollectionViewModel), Y.f13596a), c0.a(baseCollectionViewModel), u0.a.a(2), p042bi.x.f36258a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trackDisplayItems_delegate$lambda$14$lambda$11(Pair pair, Pair pair2) {
        kotlin.jvm.internal.l.g(pair, "<destruct>");
        kotlin.jvm.internal.l.g(pair2, "<destruct>");
        return ((MediaEntity) pair.component1()) == ((MediaEntity) pair2.component1()) && ((MediaEntity[]) pair.component2()) == ((MediaEntity[]) pair2.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1832g trackListFlow_delegate$lambda$15(BaseCollectionViewModel baseCollectionViewModel) {
        x0<List<D7.h>> tracksFlow = baseCollectionViewModel.getTrackDisplayItems();
        kotlin.jvm.internal.l.g(tracksFlow, "tracksFlow");
        E7.l lVar = new E7.l(Q0.H(tracksFlow, new E7.j(3, null)));
        p413u3.a aVarA = c0.a(baseCollectionViewModel);
        InterfaceC1832g interfaceC1832gA = o0.a(new C2372w(lVar, new C2358h(null, aVarA), null));
        C2359i c2359i = new C2359i(3, null);
        kotlin.jvm.internal.l.g(interfaceC1832gA, "<this>");
        C1846v c1846v = new C1846v(new C1849y(new C2357g(new m0(new C2370u(interfaceC1832gA, c2359i, null)), 0), new C2360j(2, null)), new C2361k(3, null));
        Qj.v0 v0Var = u0.a.f16219b;
        t0 t0VarA = Z.a(c1846v, 1);
        Qj.o0 o0VarA = q0.a(1, t0VarA.f16212b, t0VarA.f16213c);
        return new k0(o0VarA, C1699g.b(aVarA, t0VarA.f16214d, v0Var.equals(u0.a.f16218a) ? Nj.I.DEFAULT : Nj.I.UNDISPATCHED, new Qj.Y(v0Var, t0VarA.f16211a, o0VarA, q0.f16186a, null)));
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void addItemToEntities(MediaEntity item, int uiIndex) {
        kotlin.jvm.internal.l.g(item, "item");
    }

    public final F9.a buildPlayFilter() {
        int launchMode = getLaunchMode();
        boolean isShowOfflineContentOnly = getIsShowOfflineContentOnly();
        F9.a aVar = this.filterByEntity;
        int i10 = aVar != null ? aVar.f4104b : 0;
        long j10 = aVar != null ? aVar.f4106d : 0L;
        F9.a.b bVar = new F9.a.b();
        bVar.f4110a = isShowOfflineContentOnly;
        bVar.f4114e = launchMode == 1;
        if (i10 > 0 && j10 > 0) {
            bVar.f4111b = i10;
            bVar.f4113d = j10;
        }
        return new F9.a(bVar);
    }

    public MediaApiQueryCmd buildResyncQueryCmd() {
        return null;
    }

    public final void clearUpsellBanner() {
        this._upsellBannerTitle.setValue(null);
    }

    public final void consumeAutoPlay() {
        J<Unit> j10 = this.autoPlay;
        if (j10.f3985a.getValue() == 0) {
            return;
        }
        j10.f3985a.setValue(null);
        j10.f3986b = true;
    }

    @Override // F7.q
    public MediaEntity currentContainer() {
        return getData();
    }

    public final boolean dispatchContainer(D7.d action) {
        kotlin.jvm.internal.l.g(action, "action");
        return this.libraryStateMachine.a(action);
    }

    public Object fetchLibraryAttributesFromSource(Continuation<? super LibraryAttributes> continuation) {
        return fetchLibraryAttributesFromSource$suspendImpl(this, continuation);
    }

    public final x0<C3348b> getActionButtonState() {
        return (x0) this.actionButtonState.getValue();
    }

    public EnumC6282a getAppBarLayoutStyle() {
        return EnumC6282a.Stacked;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: getArtworkColorScheme */
    public p258m7.f get_artworkColorScheme() {
        return null;
    }

    public final J<Unit> getAutoPlay() {
        return this.autoPlay;
    }

    public final p220k7.d getClassicalHelper() {
        return this.classicalHelper;
    }

    public String getCloudId() {
        return this.cloudId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getColorScheme() {
        return (p258m7.f) this.headerState.f943d.getValue();
    }

    public final x0<B7.i> getContainerState() {
        return this.libraryStateMachine.f4034i;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public T getData() {
        return this.data;
    }

    public final MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final F9.a getFilterByEntity() {
        return this.filterByEntity;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getFilteredOutItemCount() {
        return this.filteredOutItemCount;
    }

    public final x0<A7.a> getFooterData() {
        return (x0) this.footerData.getValue();
    }

    public boolean getForceCacheReload() {
        return this.forceCacheReload;
    }

    public final B7.e getHeaderState() {
        return this.headerState;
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public MediaEntity getItemAtPos(int pos) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity data = getData();
        if (data == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return (MediaEntity) p042bi.n.W(pos, entities);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public MediaEntity getItemById(String id2) {
        Map<String, ? extends Set<Integer>> map;
        Set<Integer> set;
        MediaEntity data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (id2 == null || getData() == null || (map = this.idsToIndex) == null || (set = map.get(id2)) == null || set.isEmpty() || (data = getData()) == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return (MediaEntity) p042bi.n.W(((Number) p042bi.v.a0(set)).intValue(), entities);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Set<Integer> getItemIndexesById(String id2) {
        Map<String, ? extends Set<Integer>> map;
        if (id2 == null || getData() == null || (map = this.idsToIndex) == null) {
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

    @Override // F7.q
    public Pair<Integer, Integer> getLibraryItemCounts() {
        return getLibraryItemCounts(getData());
    }

    public abstract Pair<Integer, Integer> getLibraryItemCounts(MediaEntity entity);

    public final PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    public final x0<D7.e> getNowPlaying() {
        return (x0) this.nowPlaying.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public Long getPersistentId() {
        return this.persistentId;
    }

    public final E7.i getPlaybackHelper() {
        return this.playbackHelper;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public MediaEntity getPreviewPlaybackItem() {
        return this.itemPreviewed;
    }

    public final x0<D7.f> getQueueCapabilityState() {
        return this.queueCapabilityState;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final H<Pair<T, Set<String>>> getResult() {
        return (H) this.result.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getSearchItemPos(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        return -1;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public List<MediaEntity> getSearchResultItems() {
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public final H<Set<String>> getSelectedTrackIds() {
        return this.selectedItemStateLiveData;
    }

    public boolean getShouldSyncPlaylistToCloud() {
        return this.shouldSyncPlaylistToCloud;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: getSuggestedSongsImpressionData */
    public PlaylistSuggestionData getSuggestionsDataImpressions() {
        return null;
    }

    public abstract int getTrackCount(T entity, MediaEntity[] entityTracks);

    public final InterfaceC1832g<W<D7.p>> getTrackListFlow() {
        return (InterfaceC1832g) this.trackListFlow.getValue();
    }

    public final x0<Map<String, u>> getTrackStates() {
        return this.libraryStateMachine.f4031f;
    }

    public final x0<String> getUpsellBannerTitle() {
        return this.upsellBannerTitle;
    }

    public String getUrl() {
        return this.url;
    }

    @Override // F7.q
    public boolean hasNetworkConnection() {
        return getHasNetworkConnection();
    }

    public abstract boolean hasPlayableTracks(T entity);

    public final boolean hasValidData() {
        MediaEntity data = getData();
        String id2 = data != null ? data.getId() : null;
        return !(id2 == null || id2.length() == 0);
    }

    public final x0<Boolean> isAddMusicMode() {
        return (x0) this.isAddMusicMode.getValue();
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
        String id2 = getId();
        return ((id2 == null || id2.length() == 0) || (collectionId == null || collectionId.length() == 0) || !kotlin.jvm.internal.l.c(getId(), collectionId) || getData() == null) ? false : true;
    }

    public abstract /* synthetic */ Boolean isDirectlyRelatedContent(String str);

    public final x0<Boolean> isPageSettled() {
        return this.isPageSettled;
    }

    /* JADX INFO: renamed from: isPlayableOnLoad, reason: from getter */
    public boolean getIsPlayableOnLoad() {
        return this.isPlayableOnLoad;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    public final boolean isTrackBlockedOffline(String trackId) {
        kotlin.jvm.internal.l.g(trackId, "trackId");
        u uVar = getTrackStates().getValue().get(trackId);
        if (uVar instanceof u.a) {
            return ((u.a) uVar).f2751f;
        }
        if (kotlin.jvm.internal.l.c(uVar, u.b.f2752a) || uVar == null) {
            return false;
        }
        throw new p020ai.n();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isUserCreatedPlaylist() {
        return false;
    }

    @Override // F7.q
    public int launchMode() {
        return getLaunchMode();
    }

    public abstract H<T> loadDataFromRepo();

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    /* JADX INFO: renamed from: metricsPageRenderEvent */
    public PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    public abstract /* synthetic */ void onCollectionAddedToMediaLibrary();

    public void onContainerRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public final void onNetworkConnectionChanged() {
        boolean hasNetworkConnection = getHasNetworkConnection();
        updateNetworkConnectionStatus();
        if (getHasNetworkConnection() == hasNetworkConnection) {
            return;
        }
        refreshHeaderAndArtwork();
        x xVar = this.libraryStateMachine;
        xVar.getClass();
        xVar.f4030e.a(null, new F7.s(xVar, 0));
    }

    public void onPageDataSourceInitiated() {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        Relationship relationship;
        LibraryAttributes libraryAttributes4;
        MediaEntity data = getData();
        setPersistentId(data != null ? data.getPersistentId() : null);
        MediaEntity data2 = getData();
        if (data2 != null) {
            data2.getId();
        }
        getPersistentId();
        getLaunchMode();
        x xVar = this.libraryStateMachine;
        MediaEntity data3 = getData();
        int launchMode = getLaunchMode();
        Long persistentId = getPersistentId();
        xVar.f4028c.getClass();
        if (launchMode == 1 && data3 != null && (libraryAttributes4 = data3.getLibraryAttributes()) != null) {
            libraryAttributes4.setInMyLibrary(true);
        }
        xVar.f4028c.getClass();
        if (data3 != null && (libraryAttributes2 = data3.getLibraryAttributes()) != null && libraryAttributes2.getInMyLibrary() && (libraryAttributes3 = data3.getLibraryAttributes()) != null && !libraryAttributes3.getIsDownloaded() && persistentId != null && persistentId.longValue() != 0) {
            CollectionItemView collectionItemView = data3.toCollectionItemView(null, false);
            if (com.apple.android.music.download.controller.a.n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null)) {
                LibraryAttributes libraryAttributes5 = data3.getLibraryAttributes();
                if (libraryAttributes5 != null) {
                    libraryAttributes5.setActionButtonState(2);
                }
                xVar.l = true;
                s sVar = s.f3251a;
                p398t8.d dVar = p398t8.d.START;
                sVar.getClass();
                s.a(data3, dVar);
                xVar.k();
                Map<String, Relationship> relationships = data3.getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
                if (entities != null) {
                    for (MediaEntity mediaEntity : entities) {
                        xVar.f(mediaEntity);
                    }
                }
            }
        }
        E7.r rVar = xVar.f4029d;
        LibraryAttributes libraryAttributes6 = data3 != null ? data3.getLibraryAttributes() : null;
        J0 j10 = rVar.f3250f;
        if (j10 != null) {
            j10.a(null);
        }
        rVar.f3250f = C1699g.c(rVar.f3245a, null, null, new E7.q(rVar, libraryAttributes6, null), 3);
        xVar.f4028c.getClass();
        xVar.h(E7.g.c(data3, launchMode));
        xVar.i(data3 != null ? data3.isFavorite() : false);
        xVar.e();
        if (data3 != null) {
            data3.getId();
        }
        if (data3 != null && (libraryAttributes = data3.getLibraryAttributes()) != null) {
            libraryAttributes.getInMyLibrary();
        }
        publishContainerState();
        resolveLibraryArtworkIfNeeded();
    }

    public final void onTabletChanged(boolean isTablet) {
        if (this.isTablet == isTablet) {
            return;
        }
        this.isTablet = isTablet;
        publishHeader();
    }

    public abstract /* synthetic */ Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation continuation);

    public void onTracksOfflineRemoved(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public void onTracksRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public final void onUpsellBannerClick() {
        boolean zE = C5107c.e();
        boolean z10 = a1.b() > 0;
        if (zE || z10) {
            p248lh.b.b().f(new ShowStorePageEvent());
        } else {
            p248lh.b.b().f(new CommerceUIPageEventPayload("subscribe", "", "banner"));
        }
    }

    public final T peekAutoPlay() {
        T t9;
        if (!this.isPageSettled.getValue().booleanValue() || this.autoPlay.f3985a.getValue() == 0 || (t9 = (T) getData()) == null || !hasPlayableTracks(t9)) {
            return null;
        }
        return t9;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void postError(com.apple.android.music.collection.mediaapi.viewmodel.i error) {
        kotlin.jvm.internal.l.g(error, "error");
        this.errorLiveData.postValue(error);
    }

    public final void reRegisterDownloadListener(Dh.b<p398t8.c, Boolean> registerCallback) throws Throwable {
        x xVar = this.libraryStateMachine;
        if (registerCallback == null) {
            xVar.getClass();
            return;
        }
        ConcurrentHashMap.KeySetView<p398t8.c, Boolean> keySetView = xVar.f4036k;
        keySetView.size();
        Iterator<p398t8.c> it = keySetView.iterator();
        while (it.hasNext()) {
            registerCallback.a(Boolean.TRUE, it.next());
        }
    }

    public void reconcileFromResync(T fresh) {
        Relationship relationship;
        kotlin.jvm.internal.l.g(fresh, "fresh");
        setData(fresh);
        Map<String, Relationship> relationships = fresh.getRelationships();
        this.idsToIndex = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getIdsToIndex();
    }

    public final void recordPageResponse(MediaApiResponse response) {
        kotlin.jvm.internal.l.g(response, "response");
        this._isPageSettled.setValue(Boolean.valueOf(response.isCommandCompleted()));
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshData() {
        this.loadTrigger.postValue(g.a.f39866a);
        publishFooter();
        publishActionButton();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshState() {
        this.selectedItemStateLiveData.postValue(p042bi.v.R0(this.selectedItemIds));
    }

    @Override // F7.q
    public void reloadData() {
        reloadData(false);
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        MediaApiQueryCmd mediaApiQueryCmdBuildResyncQueryCmd = buildResyncQueryCmd();
        if (mediaApiQueryCmdBuildResyncQueryCmd == null) {
            reloadData();
            return;
        }
        InterfaceC1721r0 interfaceC1721r0 = this.cloudResyncJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.cloudResyncJob = C1699g.c(c0.a(this), this.coroutineExceptionHandler, null, new j(mediaApiQueryCmdBuildResyncQueryCmd, this, null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void removeItemFromEntities(MediaEntity item, int uiIndex, boolean isPlaylistItemRemovedFromLibrary) {
        kotlin.jvm.internal.l.g(item, "item");
        refreshData();
    }

    public final void setAddMusicMode(boolean isAddMusicMode) {
        Boolean value;
        j0<Boolean> j0Var = get_isAddMusicMode();
        do {
            value = j0Var.getValue();
            value.getClass();
        } while (!j0Var.compareAndSet(value, Boolean.valueOf(isAddMusicMode)));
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

    public void setData(T t9) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (t9 != null && (relationships = t9.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                MediaEntity mediaEntity = entities[i10];
                if (mediaEntity.getId() != null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if ((attributes != null ? attributes.getName() : null) != null && mediaEntity.getContentType() != 35) {
                        arrayList.add(mediaEntity);
                    }
                }
                i10++;
            }
            MediaEntity[] mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
            relationship.setEntities(mediaEntityArr);
            relationship.setIdsToIndex(C9.G.h(mediaEntityArr, null));
        }
        this.data = t9;
    }

    public final void setFilterByEntity(F9.a aVar) {
        this.filterByEntity = aVar;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setFilteredOutItemCount(int i10) {
        this.filteredOutItemCount = i10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setForceCacheReload(boolean z10) {
        this.forceCacheReload = z10;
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

    public final void setMetricsPageRenderEvent(PageRenderEvent pageRenderEvent) {
        this.metricsPageRenderEvent = pageRenderEvent;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setOfflineBannerVisible(boolean offlineBannerVisible) {
        this.offlineBannerVisibleLiveData.postValue(Boolean.valueOf(offlineBannerVisible));
    }

    public void setPersistentId(Long l10) {
        this.persistentId = l10;
    }

    public void setPlayableOnLoad(boolean z10) {
        this.isPlayableOnLoad = z10;
    }

    public final void setRecommendationId(String str) {
        this.recommendationId = str;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShouldSyncPlaylistToCloud(boolean z10) {
        this.shouldSyncPlaylistToCloud = z10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public final void startLibraryStateMachine() {
        x xVar = this.libraryStateMachine;
        C1128g c1128g = new C1128g(this, 0);
        xVar.getClass();
        if (xVar.f4039o) {
            return;
        }
        xVar.f4039o = true;
        F7.D d10 = new F7.D(c1128g, xVar, null);
        p413u3.a aVar = xVar.f4026a;
        C1699g.c(aVar, null, null, d10, 3);
        Q0.B(new C1824b0(xVar.f4037m, new E(xVar, null)), aVar);
        Q0.B(new C1824b0(xVar.f4029d.f3249e, new F7.F(xVar, null)), aVar);
    }

    public final Integer trackPositionOf(D7.s rowId) {
        kotlin.jvm.internal.l.g(rowId, "rowId");
        Set<Integer> itemIndexesById = getItemIndexesById(rowId.f2742a);
        if (itemIndexesById != null) {
            return (Integer) p042bi.v.Y(itemIndexesById, rowId.f2743b);
        }
        return null;
    }

    public final List<MediaEntity> tracksOfGroup(List<D7.s> rowIds) {
        kotlin.jvm.internal.l.g(rowIds, "rowIds");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = rowIds.iterator();
        while (it.hasNext()) {
            Integer numTrackPositionOf = trackPositionOf((D7.s) it.next());
            MediaEntity itemAtPos = numTrackPositionOf != null ? getItemAtPos(numTrackPositionOf.intValue()) : null;
            if (itemAtPos != null) {
                arrayList.add(itemAtPos);
            }
        }
        return arrayList;
    }

    public abstract A7.a transformToFooter(T entity);

    public abstract B7.d transformToHeaderMetadata(T entity);

    public abstract List<D7.h> transformToTrackList(T entity);

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemAtPosition(MediaEntity item, int pos) {
        refreshData();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean updateItemInViewModel(MediaEntity newItem) {
        refreshData();
        return true;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemInViewModelWhenRemovedFromLibrary(MediaEntity item, int uiIndex) {
        refreshData();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemWithDownloadStateInViewModel(MediaEntity item, int pos) {
        refreshData();
    }

    public void updatePreviewPlayProgress(float progress) {
        Attributes attributes;
        Attributes attributes2;
        MediaEntity mediaEntity = this.itemPreviewed;
        if (mediaEntity != null) {
            float f10 = progress >= 1.0f ? progress : 1.0f;
            Attributes attributes3 = mediaEntity.getAttributes();
            if (attributes3 != null) {
                attributes3.setPreviewProgress(Float.valueOf(f10 / 100));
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
            if (isAddMusicMode().getValue().booleanValue()) {
                refreshData();
            }
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updatePreviewPlaybackItem(MediaEntity item) {
        this.itemPreviewed = item;
    }

    public void withArguments(Bundle arguments) {
        String string = arguments != null ? arguments.getString("adamId") : null;
        long j10 = arguments != null ? arguments.getLong("medialibrary_pid", 0L) : 0L;
        String string2 = arguments != null ? arguments.getString("url") : null;
        String string3 = arguments != null ? arguments.getString("cloudUId") : null;
        int i10 = arguments != null ? arguments.getInt("launchMode", 0) : 0;
        boolean z10 = arguments != null ? arguments.getBoolean("repo_cache_reload") : false;
        boolean z11 = arguments != null ? arguments.getBoolean("intent_key_library_downloaded_music") : false;
        boolean z12 = arguments != null ? arguments.getBoolean("playableOnLoad") : false;
        String string4 = arguments != null ? arguments.getString("highlightItemId") : null;
        boolean z13 = arguments != null ? arguments.getBoolean("intent_key_automatic_play", false) : false;
        String string5 = arguments != null ? arguments.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
        F9.a aVar = arguments != null ? (F9.a) p352r2.b.a(arguments, "intent_key_filter_by_entity", F9.a.class) : null;
        if (j10 == 0) {
            string = UtilsKt.d(string2, string);
        }
        setId(string);
        setPersistentId(Long.valueOf(j10));
        setCloudId(string3);
        setUrl(string2);
        setLaunchMode(i10);
        setForceCacheReload(z10);
        setShowOfflineContentOnly(z11);
        setPlayableOnLoad(z12);
        setHighlightedTrackId(string4);
        this.filterByEntity = aVar;
        J<Unit> j11 = this.autoPlay;
        Unit unit = Unit.f62964a;
        if (!z13) {
            unit = null;
        }
        if (!j11.f3986b) {
            j11.f3985a.setValue(unit);
        }
        this.recommendationId = string5;
        if (getIsShowOfflineContentOnly()) {
            this.offlineBannerVisibleLiveData.postValue(Boolean.TRUE);
        } else {
            this.offlineBannerVisibleLiveData.postValue(Boolean.FALSE);
        }
        getLaunchMode();
        getHighlightedTrackId();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public C3348b getActionButtonState(MediaEntity collection) {
        B7.i value = getContainerState().getValue();
        B7.h hVar = value.f961c;
        if (hVar == null) {
            hVar = value.f960b;
        }
        return actionButtonFor(hVar);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void reloadData(boolean forceCatalogQuery) {
        this.loadTrigger.postValue(g.b.f39867a);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(long collectionPid) {
        Long persistentId;
        Long persistentId2 = getPersistentId();
        return (persistentId2 == null || persistentId2.longValue() != 0) && (persistentId = getPersistentId()) != null && persistentId.longValue() == collectionPid && getData() != null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void invalidateOptionsMenu() {
    }

    public void onContainerDownloadsSettled() {
    }

    public void onContainerOfflineRemoved() {
    }

    public void playInAddMusicMode() {
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateCollectionPageExtraSection() {
    }

    public /* bridge */ /* synthetic */ void onContainerFavoriteUpdated(int i10) {
    }
}

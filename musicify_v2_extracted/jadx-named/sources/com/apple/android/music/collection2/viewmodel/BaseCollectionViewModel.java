package com.apple.android.music.collection2.viewmodel;

import ai.C8531h;
import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.paging.C9302W;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11147a;
import com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.storeapi.model.AccountFlags;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p007A7.InterfaceC0088a;
import p029B7.C0257b;
import p029B7.C0260e;
import p029B7.C0264i;
import p029B7.InterfaceC0256a;
import p029B7.InterfaceC0259d;
import p029B7.InterfaceC0262g;
import p029B7.InterfaceC0263h;
import p032Ba.C0319i;
import p053C9.C0584G;
import p053C9.C0595k;
import p073D7.C0799e;
import p073D7.C0800f;
import p073D7.C0802h;
import p073D7.C0813s;
import p073D7.InterfaceC0798d;
import p073D7.InterfaceC0810p;
import p073D7.InterfaceC0815u;
import p083Dh.InterfaceC0870b;
import p095E7.C1006c;
import p095E7.C1009f;
import p095E7.C1010g;
import p095E7.C1012i;
import p095E7.C1013j;
import p095E7.C1015l;
import p095E7.C1020q;
import p095E7.C1021r;
import p095E7.C1022s;
import p097E9.C1040b;
import p112F3.C1255m;
import p116F7.C1308B;
import p116F7.C1309C;
import p116F7.C1310D;
import p116F7.C1311E;
import p116F7.C1312F;
import p116F7.C1316J;
import p116F7.C1317K;
import p116F7.C1323f;
import p116F7.C1324g;
import p116F7.C1325h;
import p116F7.C1326i;
import p116F7.C1327j;
import p116F7.C1328k;
import p116F7.C1329l;
import p116F7.C1330m;
import p116F7.C1331n;
import p116F7.C1332o;
import p116F7.C1333p;
import p116F7.C1336s;
import p116F7.C1339v;
import p116F7.C1341x;
import p116F7.InterfaceC1315I;
import p116F7.InterfaceC1334q;
import p118F9.C1355a;
import p129G.C1477b;
import p211Jj.InterfaceC2940a;
import p212K.C3034o;
import p253M0.AbstractC3574g;
import p253M0.C3569b;
import p253M0.C3581n;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p324P9.C4591c;
import p324P9.C4592d;
import p324P9.C4594f;
import p334Pj.EnumC4675a;
import p343Q7.C4755n;
import p355Qj.C4841O;
import p355Qj.C4850Y;
import p355Qj.C4851Z;
import p355Qj.C4853a0;
import p355Qj.C4855b0;
import p355Qj.C4860e;
import p355Qj.C4863f0;
import p355Qj.C4873k0;
import p355Qj.C4877m0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4890t;
import p355Qj.C4891t0;
import p355Qj.C4894v;
import p355Qj.C4895v0;
import p355Qj.C4900y;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5497l;
import p402T4.C6319g;
import p402T4.C6321h;
import p402T4.C6323i;
import p402T4.C6325j;
import p402T4.C6327k;
import p402T4.C6336o0;
import p402T4.C6347u;
import p402T4.C6351w;
import p438V0.C7017y;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19465u0;
import p730k7.C19687e;
import p730k7.InterfaceC19686d;
import p753lh.C20390b;
import p763m7.C20584c;
import p763m7.C20587f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p829q8.C22245W2;
import p843r2.C22901b;
import p869s7.EnumC23093a;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p890u3.C23408a;
import p984z0.C25512C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Ü\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010#\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0083\u0003*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0084\u0003\u0085\u0003B3\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010\"J\r\u0010+\u001a\u00020\u0013¢\u0006\u0004\b+\u0010\"J\u0015\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u001e¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J#\u00106\u001a\u00020\u00132\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001e\u0018\u000103¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u001e¢\u0006\u0004\b9\u0010.J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010;\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u0010\"J\u000f\u0010C\u001a\u00020\u0013H\u0016¢\u0006\u0004\bC\u0010\"J\u0012\u0010E\u001a\u0004\u0018\u00010DH\u0096@¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0014¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010J\u001a\u00028\u0000H\u0014¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000MH$¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\bU\u0010VJ'\u0010Y\u001a\u00020\u00192\u0006\u0010P\u001a\u00028\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010WH$¢\u0006\u0004\bY\u0010ZJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\b]\u0010^J%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010P\u001a\u0004\u0018\u00010\u0001H$¢\u0006\u0004\b\u001a\u0010_J\u0017\u0010`\u001a\u00020\u001e2\u0006\u0010P\u001a\u00028\u0000H$¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bb\u0010\u0017J\r\u0010c\u001a\u00020\u0013¢\u0006\u0004\bc\u0010\"J\u0019\u0010f\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\u0013¢\u0006\u0004\bh\u0010\"J\r\u0010i\u001a\u00020\u0013¢\u0006\u0004\bi\u0010\"J\u000f\u0010j\u001a\u00020\u0013H\u0016¢\u0006\u0004\bj\u0010\"J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010.J\u000f\u0010l\u001a\u00020\u0013H\u0016¢\u0006\u0004\bl\u0010\"J'\u0010p\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u00192\u0006\u0010o\u001a\u00020\u001eH\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0013H\u0014¢\u0006\u0004\bt\u0010\"J\u000f\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u0019\u0010y\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0004\by\u0010zJ\u001b\u0010|\u001a\u0004\u0018\u00010\u00012\b\u0010{\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b|\u0010}J\"\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010~2\b\u0010{\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J&\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010[2\u000e\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010[¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u008a\u0001\u001a\u00030\u0089\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u001eH\u0004¢\u0006\u0005\b\u008c\u0001\u0010 J#\u0010\u008d\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008d\u0001\u0010sJ#\u0010\u008e\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008e\u0001\u0010sJ#\u0010\u008f\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008f\u0001\u0010sJ\u001c\u0010\u0091\u0001\u001a\u00020\u001e2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0091\u0001\u0010aJ\u0013\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0017J\u001b\u0010\u0093\u0001\u001a\u00020\u00132\b\u0010m\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0005\b\u0093\u0001\u0010LJ\u001c\u0010\u0096\u0001\u001a\u00020\u00132\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\"J\u0015\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0014\u0010\u009c\u0001\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b\u009f\u0001\u0010&J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010¢\u0001J\u001c\u0010¥\u0001\u001a\u00020\u00132\b\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0011\u0010§\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b§\u0001\u0010\"J\u001a\u0010©\u0001\u001a\u00020\u00132\u0007\u0010¨\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b©\u0001\u0010.J\u001b\u0010«\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010[H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0011\u0010¯\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b¯\u0001\u0010 J\u0011\u0010°\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b°\u0001\u0010\"J\u000f\u0010±\u0001\u001a\u00020\u0013¢\u0006\u0005\b±\u0001\u0010\"J\u0011\u0010²\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b²\u0001\u0010\"J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b³\u0001\u0010\"J\u0011\u0010´\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b´\u0001\u0010\"J\u0011\u0010µ\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\bµ\u0001\u0010\"J\u0011\u0010¶\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¶\u0001\u0010\"J\u0011\u0010·\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b·\u0001\u0010\"J6\u0010¼\u0001\u001a\u00030»\u00012\u0006\u0010P\u001a\u00020\u00012\u0007\u0010¸\u0001\u001a\u00020\u001e2\u0007\u0010¹\u0001\u001a\u00020\u001e2\u0007\u0010º\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J2\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010~2\r\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020\\0[2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001c\u0010Ã\u0001\u001a\u00020\u001e2\b\u0010À\u0001\u001a\u00030¿\u0001H\u0002¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001d\u0010Ç\u0001\u001a\u00030\u0089\u00012\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001R)\u0010{\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b{\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R,\u0010Î\u0001\u001a\u0005\u0018\u00010 \u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R+\u0010Ô\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010É\u0001\u001a\u0006\bÕ\u0001\u0010Ë\u0001\"\u0006\bÖ\u0001\u0010Í\u0001R+\u0010×\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010É\u0001\u001a\u0006\bØ\u0001\u0010Ë\u0001\"\u0006\bÙ\u0001\u0010Í\u0001R&\u0010\u001c\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010Ú\u0001\u001a\u0005\bÛ\u0001\u0010\u001d\"\u0006\bÜ\u0001\u0010Ý\u0001R'\u0010Þ\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0005\bà\u0001\u0010 \"\u0005\bá\u0001\u0010.R#\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020#0â\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R'\u0010ç\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bç\u0001\u0010ß\u0001\u001a\u0005\bç\u0001\u0010 \"\u0005\bè\u0001\u0010.R+\u0010é\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010É\u0001\u001a\u0006\bê\u0001\u0010Ë\u0001\"\u0006\bë\u0001\u0010Í\u0001R'\u0010ì\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bì\u0001\u0010ß\u0001\u001a\u0005\bì\u0001\u0010 \"\u0005\bí\u0001\u0010.R'\u0010î\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bî\u0001\u0010ß\u0001\u001a\u0005\bï\u0001\u0010 \"\u0005\bð\u0001\u0010.R*\u0010ñ\u0001\u001a\u0004\u0018\u00010'8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0005\bó\u0001\u0010)\"\u0006\bô\u0001\u0010õ\u0001R(\u0010ö\u0001\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bö\u0001\u0010Ú\u0001\u001a\u0005\b÷\u0001\u0010\u001d\"\u0006\bø\u0001\u0010Ý\u0001R'\u0010ù\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bù\u0001\u0010ß\u0001\u001a\u0005\bù\u0001\u0010 \"\u0005\bú\u0001\u0010.R'\u0010û\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bû\u0001\u0010ß\u0001\u001a\u0005\bû\u0001\u0010 \"\u0005\bü\u0001\u0010.R4\u0010þ\u0001\u001a\u0004\u0018\u00018\u00002\t\u0010ý\u0001\u001a\u0004\u0018\u00018\u00008\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0005\b\u0080\u0002\u0010\u0017\"\u0005\b\u0081\u0002\u0010LR+\u0010\u0082\u0002\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010É\u0001\u001a\u0006\b\u0083\u0002\u0010Ë\u0001\"\u0006\b\u0084\u0002\u0010Í\u0001R&\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u0085\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001e\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R#\u0010\u008e\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0006¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u008e\u0002\u0010\u0090\u0002R \u0010\u0092\u0002\u001a\u00030\u0091\u00028\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010\u0093\u0002\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0018\u0010\u0097\u0002\u001a\u00030\u0096\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0018\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001d\u0010 \u0002\u001a\u00030\u009f\u00028\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002R\u0018\u0010¥\u0002\u001a\u00030¤\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001d\u0010¨\u0002\u001a\u00030§\u00028\u0006¢\u0006\u0010\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002R$\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030£\u00010¬\u00028\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002R\u001e\u0010±\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010®\u0002R\u001f\u0010³\u0002\u001a\n\u0012\u0005\u0012\u00030²\u00020¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010®\u0002R$\u0010´\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010®\u0002R+\u0010\u009c\u0001\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010\u009d\u0001\"\u0006\b·\u0002\u0010¸\u0002R \u0010¹\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010\u008c\u0002R%\u0010º\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008d\u00028\u0006¢\u0006\u0010\n\u0006\bº\u0002\u0010\u008f\u0002\u001a\u0006\b»\u0002\u0010\u0090\u0002R*\u0010À\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¼\u00020\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010\u0090\u0002R$\u0010Â\u0002\u001a\n\u0012\u0005\u0012\u00030Á\u00020\u008d\u00028\u0006¢\u0006\u0010\n\u0006\bÂ\u0002\u0010\u008f\u0002\u001a\u0006\bÃ\u0002\u0010\u0090\u0002R\u001e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u008f\u0002R\u0017\u00108\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010ß\u0001R'\u0010Ç\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0002\u0010¾\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002R%\u0010,\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÈ\u0002\u0010¾\u0002\u001a\u0005\b,\u0010\u0090\u0002R)\u0010É\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÉ\u0002\u0010ÿ\u0001\u001a\u0005\bÊ\u0002\u0010\u0017\"\u0005\bË\u0002\u0010LR?\u0010Í\u0002\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00190â\u0001\u0018\u00010Ì\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0002\u0010Î\u0002\u001a\u0006\bÏ\u0002\u0010Ð\u0002\"\u0006\bÑ\u0002\u0010Ò\u0002R9\u0010Õ\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0\u00180M8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÓ\u0002\u0010¾\u0002\u001a\u0005\bÔ\u0002\u0010OR)\u0010Ø\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0002\u0010¾\u0002\u001a\u0006\b×\u0002\u0010Æ\u0002R)\u0010Û\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0002\u0010¾\u0002\u001a\u0006\bÚ\u0002\u0010\u0090\u0002R(\u0010Þ\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÜ\u0002\u0010¾\u0002\u001a\u0006\bÝ\u0002\u0010Æ\u0002R(\u0010à\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008d\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0002\u0010¾\u0002\u001a\u0006\b\u008a\u0001\u0010\u0090\u0002R-\u0010ã\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[0\u008d\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0002\u0010¾\u0002\u001a\u0006\bâ\u0002\u0010\u0090\u0002R/\u0010ê\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030æ\u00020å\u00020ä\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bç\u0002\u0010¾\u0002\u001a\u0006\bè\u0002\u0010é\u0002R\u001c\u0010ì\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u001c\u0010î\u0002\u001a\u0005\u0018\u00010ë\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010í\u0002R\u0018\u0010ð\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u001a\u0010ô\u0002\u001a\u0005\u0018\u00010»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bò\u0002\u0010ó\u0002R)\u0010÷\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0005\u0012\u00030õ\u00020Ì\u00020\u008d\u00028F¢\u0006\b\u001a\u0006\bö\u0002\u0010\u0090\u0002R\u001c\u0010ú\u0002\u001a\n\u0012\u0005\u0012\u00030ø\u00020\u008d\u00028F¢\u0006\b\u001a\u0006\bù\u0002\u0010\u0090\u0002R\u0018\u0010ü\u0002\u001a\u00030»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010ó\u0002R\u001f\u0010þ\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0~0M8F¢\u0006\u0007\u001a\u0005\bý\u0002\u0010OR \u0010\u0082\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0ÿ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003¨\u0006\u0086\u0003"}, m26487d2 = {"Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "T", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "LF7/q;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "response", "", "recordPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "currentContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/Pair;", "", "getLibraryItemCounts", "()Lkotlin/Pair;", "launchMode", "()I", "", "hasNetworkConnection", "()Z", "reloadData", "()V", "", "trackId", "isTrackBlockedOffline", "(Ljava/lang/String;)Z", "LF9/a;", "buildPlayFilter", "()LF9/a;", "playInAddMusicMode", "clearUpsellBanner", "isAddMusicMode", "setAddMusicMode", "(Z)V", "LD7/d;", "action", "dispatchContainer", "(LD7/d;)Z", "LDh/b;", "Lt8/c;", "registerCallback", "reRegisterDownloadListener", "(LDh/b;)V", "isTablet", "onTabletChanged", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "onContainerRemovedFromLibrary", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "onTracksRemovedFromLibrary", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onTracksOfflineRemoved", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "onContainerOfflineRemoved", "onContainerDownloadsSettled", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "fetchLibraryAttributesFromSource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "buildResyncQueryCmd", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "fresh", "reconcileFromResync", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/H;", "loadDataFromRepo", "()Landroidx/lifecycle/H;", "entity", "LB7/d;", "transformToHeaderMetadata", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;", "LA7/a;", "transformToFooter", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;", "", "entityTracks", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "LD7/h;", "transformToTrackList", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;", "hasPlayableTracks", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "peekAutoPlay", "consumeAutoPlay", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "startLibraryStateMachine", "onNetworkConnectionChanged", "refreshData", "forceCatalogQuery", "refreshState", LookupType.ITEM, "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onPageDataSourceInitiated", "Ls7/a;", "getAppBarLayoutStyle", "()Ls7/a;", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "LD7/s;", "rowId", "trackPositionOf", "(LD7/s;)Ljava/lang/Integer;", "rowIds", "tracksOfGroup", "(Ljava/util/List;)Ljava/util/List;", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "hasValidData", "updateItemInViewModelWhenRemovedFromLibrary", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "newItem", "updateItemInViewModel", "getPreviewPlaybackItem", "updatePreviewPlaybackItem", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "collectionId", "isCurrentCollection", "", "collectionPid", "(J)Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "invalidateOptionsMenu", "offlineBannerVisible", "setOfflineBannerVisible", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "getSearchResultItems", "()Ljava/util/List;", "isUserCreatedPlaylist", "reloadFromCloudServiceEvent", "onUpsellBannerClick", "publishContainerState", "publishHeader", "refreshHeaderAndArtwork", "resolveLibraryArtworkIfNeeded", "publishFooter", "publishActionButton", "isUberHeader", "motionEnabled", "isConnected", "Lm7/f;", "computeColorScheme", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZZ)Lm7/f;", "rows", "Lcom/apple/android/music/player/a;", "playbackState", "findMatchingRowIds", "(Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;", "isPlayingFromThisCollection", "(Lcom/apple/android/music/player/a;)Z", "LB7/h;", "state", "actionButtonFor", "(LB7/h;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "persistentId", "Ljava/lang/Long;", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "url", "getUrl", "setUrl", "I", "getLaunchMode", "setLaunchMode", "(I)V", "forceCacheReload", "Z", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "filterByEntity", "LF9/a;", "getFilterByEntity", "setFilterByEntity", "(LF9/a;)V", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "isContainerSelected", "setContainerSelected", "isAutomaticPlay", "setAutomaticPlay", "container", "data", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "setData", "recommendationId", "getRecommendationId", "setRecommendationId", "LF7/J;", AccountFlags.FlagAutoPlay, "LF7/J;", "getAutoPlay", "()LF7/J;", "LQj/j0;", "_isPageSettled", "LQj/j0;", "LQj/x0;", "isPageSettled", "LQj/x0;", "()LQj/x0;", "LE7/i;", "playbackHelper", "LE7/i;", "getPlaybackHelper", "()LE7/i;", "LE7/g;", "libraryHelper", "LE7/g;", "LE7/c;", "artworkResolver", "LE7/c;", "LE7/f;", "colorSchemeHelper", "LE7/f;", "Lk7/d;", "classicalHelper", "Lk7/d;", "getClassicalHelper", "()Lk7/d;", "LF7/x;", "libraryStateMachine", "LF7/x;", "LB7/e;", "headerState", "LB7/e;", "getHeaderState", "()LB7/e;", "Landroidx/lifecycle/MutableLiveData;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "offlineBannerVisibleLiveData", "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;", "loadTrigger", "selectedItemStateLiveData", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "getMetricsPageRenderEvent", "setMetricsPageRenderEvent", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "_upsellBannerTitle", "upsellBannerTitle", "getUpsellBannerTitle", "LD7/e;", "nowPlaying$delegate", "Lai/k;", "getNowPlaying", "nowPlaying", "LD7/f;", "queueCapabilityState", "getQueueCapabilityState", "_isAddMusicMode$delegate", "get_isAddMusicMode", "()LQj/j0;", "_isAddMusicMode", "isAddMusicMode$delegate", "itemPreviewed", "getItemPreviewed", "setItemPreviewed", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "result$delegate", "getResult", "result", "_footerData$delegate", "get_footerData", "_footerData", "footerData$delegate", "getFooterData", "footerData", "_actionButtonState$delegate", "get_actionButtonState", "_actionButtonState", "actionButtonState$delegate", "actionButtonState", "trackDisplayItems$delegate", "getTrackDisplayItems", "trackDisplayItems", "LQj/g;", "Landroidx/paging/W;", "LD7/p;", "trackListFlow$delegate", "getTrackListFlow", "()LQj/g;", "trackListFlow", "LNj/r0;", "cloudResyncJob", "LNj/r0;", "libraryArtworkJob", "LNj/D;", "coroutineExceptionHandler", "LNj/D;", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "LD7/u;", "getTrackStates", "trackStates", "LB7/i;", "getContainerState", "containerState", "getColorScheme", "colorScheme", "getSelectedTrackIds", "selectedTrackIds", "LQj/n0;", "getContainerLibraryAttributes", "()LQj/n0;", "containerLibraryAttributes", "Companion", "g", "f", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BaseCollectionViewModel<T extends MediaEntity> extends BaseViewModel implements InterfaceC11153g, InterfaceC1334q {
    public static final int $stable = 8;
    private static final String TAG = "BaseCollectionViewModel";

    /* JADX INFO: renamed from: _actionButtonState$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _actionButtonState;

    /* JADX INFO: renamed from: _footerData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _footerData;

    /* JADX INFO: renamed from: _isAddMusicMode$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _isAddMusicMode;
    private final InterfaceC4871j0<Boolean> _isPageSettled;
    private final InterfaceC4871j0<String> _upsellBannerTitle;

    /* JADX INFO: renamed from: actionButtonState$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k actionButtonState;
    private final C1006c artworkResolver;
    private final C1316J<Unit> autoPlay;
    private final InterfaceC19686d classicalHelper;
    private String cloudId;
    private InterfaceC4124r0 cloudResyncJob;
    private final C1009f colorSchemeHelper;
    private final InterfaceC4046D coroutineExceptionHandler;
    private T data;
    private final MutableLiveData<C11155i> errorLiveData;
    private C1355a filterByEntity;
    private int filteredOutItemCount;

    /* JADX INFO: renamed from: footerData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k footerData;
    private boolean forceCacheReload;
    private final C0260e headerState;
    private String highlightedTrackId;
    private String id;
    private Map<String, ? extends Set<Integer>> idsToIndex;

    /* JADX INFO: renamed from: isAddMusicMode$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k isAddMusicMode;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private final InterfaceC4899x0<Boolean> isPageSettled;
    private boolean isPlayableOnLoad;
    private boolean isShowOfflineContentOnly;
    private boolean isTablet;
    private MediaEntity itemPreviewed;
    private int launchMode;
    private InterfaceC4124r0 libraryArtworkJob;
    private final C1010g libraryHelper;
    private final C1341x libraryStateMachine;
    private final MutableLiveData<InterfaceC11228g> loadTrigger;
    private PageRenderEvent metricsPageRenderEvent;
    private final InterfaceC4899x0<Boolean> motionEnabled;

    /* JADX INFO: renamed from: nowPlaying$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k nowPlaying;
    private final MutableLiveData<Boolean> offlineBannerVisibleLiveData;
    private Long persistentId;
    private final C1012i playbackHelper;
    private final InterfaceC4899x0<C0800f> queueCapabilityState;
    private String recommendationId;

    /* JADX INFO: renamed from: result$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k result;
    private final Set<String> selectedItemIds;
    private final MutableLiveData<Set<String>> selectedItemStateLiveData;
    private boolean shouldSyncPlaylistToCloud;

    /* JADX INFO: renamed from: trackDisplayItems$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k trackDisplayItems;

    /* JADX INFO: renamed from: trackListFlow$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k trackListFlow;
    private final InterfaceC4899x0<String> upsellBannerTitle;
    private String url;

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1", m24904f = "BaseCollectionViewModel.kt", m24905l = {C13449BR.retryClickListener}, m24906m = "invokeSuspend")
    public static final class C11222a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41026a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionViewModel<T> f41027b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BaseCollectionViewModel<T> f41028a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f41028a = baseCollectionViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                BaseCollectionViewModel<T> baseCollectionViewModel = this.f41028a;
                baseCollectionViewModel.publishFooter();
                baseCollectionViewModel.publishActionButton();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<C0264i> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4899x0 f41029a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f41030a;

                /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1$invokeSuspend$$inlined$filter$1$2", m24904f = "BaseCollectionViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26142a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f41031a;

                    /* JADX INFO: renamed from: b */
                    public int f41032b;

                    public C26142a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f41031a = obj;
                        this.f41032b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f41030a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26142a c26142a;
                    if (continuation instanceof C26142a) {
                        c26142a = (C26142a) continuation;
                        int i10 = c26142a.f41032b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26142a.f41032b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26142a = new C26142a(continuation);
                        }
                    } else {
                        c26142a = new C26142a(continuation);
                    }
                    Object obj2 = c26142a.f41031a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26142a.f41032b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        if (!C19981l.m26521c(((C0264i) obj).f941a, InterfaceC0262g.e.f935a)) {
                            c26142a.f41032b = 1;
                            if (this.f41030a.emit(obj, c26142a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4899x0 interfaceC4899x0) {
                this.f41029a = interfaceC4899x0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super C0264i> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f41029a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11222a(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11222a> continuation) {
            super(2, continuation);
            this.f41027b = baseCollectionViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11222a(this.f41027b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11222a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41026a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                BaseCollectionViewModel<T> baseCollectionViewModel = this.f41027b;
                InterfaceC4864g[] interfaceC4864gArr = {new b(baseCollectionViewModel.getContainerState()), baseCollectionViewModel.getContainerLibraryAttributes()};
                int i11 = C4841O.f16209a;
                C5497l c5497l = new C5497l(C10075n.m14351K(interfaceC4864gArr), C18311f.f58862a, -2, EnumC4675a.SUSPEND);
                a aVar = new a(baseCollectionViewModel);
                this.f41026a = 1;
                if (c5497l.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$2", m24904f = "BaseCollectionViewModel.kt", m24905l = {C13449BR.secondaryLabelColor}, m24906m = "invokeSuspend")
    public static final class C11223b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41034a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionViewModel<T> f41035b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BaseCollectionViewModel<T> f41036a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f41036a = baseCollectionViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                this.f41036a.refreshHeaderAndArtwork();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11223b(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11223b> continuation) {
            super(2, continuation);
            this.f41035b = baseCollectionViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11223b(this.f41035b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11223b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41034a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19465u0.f62547a.getClass();
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(C12947Q0.m16686p(C19465u0.m25830l(), 1));
                a aVar = new a(this.f41035b);
                this.f41034a = 1;
                if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$3", m24904f = "BaseCollectionViewModel.kt", m24905l = {C13449BR.seekBarHorizontalPadding}, m24906m = "invokeSuspend")
    public static final class C11224c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41037a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionViewModel<T> f41038b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BaseCollectionViewModel<T> f41039a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f41039a = baseCollectionViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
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
                C4592d event = (C4592d) obj;
                C1341x c1341x = ((BaseCollectionViewModel) this.f41039a).libraryStateMachine;
                c1341x.getClass();
                C19981l.m26525g(event, "event");
                Object obj2 = event.f15520b;
                C1040b c1040b = obj2 instanceof C1040b ? (C1040b) obj2 : null;
                if (c1040b != null) {
                    String str4 = c1040b.f3293a;
                    long j10 = c1040b.f3294b;
                    BaseCollectionViewModel baseCollectionViewModel = c1341x.f4040b;
                    Object bVar = (baseCollectionViewModel.isCurrentCollection(str4) || baseCollectionViewModel.isCurrentCollection(j10)) ? InterfaceC1315I.a.f3996a : str4 != null ? new InterfaceC1315I.b(str4) : null;
                    if (bVar != null) {
                        bVar.toString();
                        int i11 = event.f15519a;
                        if (i11 == 27) {
                            AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = c1040b instanceof AddToLibrarySuccessMLEvent ? (AddToLibrarySuccessMLEvent) c1040b : null;
                            if (addToLibrarySuccessMLEvent != null) {
                                if (bVar.equals(InterfaceC1315I.a.f3996a)) {
                                    c1341x.m2261h(InterfaceC0262g.d.f934a);
                                    c1341x.m2260g(InterfaceC0798d.a.f2683a);
                                    C4901y0 c4901y0 = c1341x.f4046h;
                                    do {
                                        value = c4901y0.getValue();
                                    } while (!c4901y0.compareAndSet(value, C0264i.m520a((C0264i) value, null, null, null, null, false, true, 31)));
                                    c1341x.m2258e();
                                    c1341x.f4042d.m1736a();
                                } else {
                                    InterfaceC1315I.b bVar2 = bVar instanceof InterfaceC1315I.b ? (InterfaceC1315I.b) bVar : null;
                                    if (bVar2 != null && (str = bVar2.f3997a) != null && (itemIndexesById = c1341x.f4040b.getItemIndexesById(str)) != null) {
                                        C4101g.m6221c(c1341x.f4039a, null, null, new C1308B(itemIndexesById, c1341x, str, addToLibrarySuccessMLEvent, null), 3);
                                    }
                                }
                            }
                        } else if (i11 == 29) {
                            RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent = c1040b instanceof RemoveFromLibrarySuccessMLEvent ? (RemoveFromLibrarySuccessMLEvent) c1040b : null;
                            if (removeFromLibrarySuccessMLEvent != null) {
                                boolean zEquals = bVar.equals(InterfaceC1315I.a.f3996a);
                                BaseCollectionViewModel baseCollectionViewModel2 = c1341x.f4040b;
                                if (zEquals) {
                                    C4901y0 c4901y1 = c1341x.f4046h;
                                    do {
                                        value2 = c4901y1.getValue();
                                    } while (!c4901y1.compareAndSet(value2, C0264i.m520a((C0264i) value2, null, null, null, null, false, false, 31)));
                                    c1341x.m2260g(InterfaceC0798d.d.f2686a);
                                    baseCollectionViewModel2.onContainerRemovedFromLibrary(removeFromLibrarySuccessMLEvent);
                                } else {
                                    InterfaceC1315I.b bVar3 = bVar instanceof InterfaceC1315I.b ? (InterfaceC1315I.b) bVar : null;
                                    if (bVar3 != null && (str2 = bVar3.f3997a) != null && (itemIndexesById2 = baseCollectionViewModel2.getItemIndexesById(str2)) != null) {
                                        Iterator<T> it = itemIndexesById2.iterator();
                                        while (it.hasNext()) {
                                            MediaEntity itemAtPos = baseCollectionViewModel2.getItemAtPos(((Number) it.next()).intValue());
                                            if (itemAtPos != null) {
                                                C1022s.f3256a.getClass();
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
                                        C4059J0 c4059j0M1736a = c1341x.f4042d.m1736a();
                                        c1341x.m2257d(str2);
                                        c1341x.m2258e();
                                        C4101g.m6221c(c1341x.f4039a, null, null, new C1309C(c4059j0M1736a, c1341x, removeFromLibrarySuccessMLEvent, null), 3);
                                    }
                                }
                            }
                        } else if (i11 == 41) {
                            Objects.toString(bVar);
                            InterfaceC0798d.a aVar = InterfaceC0798d.a.f2683a;
                            C1339v c1339v = new C1339v(c1341x, i10);
                            c1341x.getClass();
                            boolean zEquals2 = bVar.equals(InterfaceC1315I.a.f3996a);
                            BaseCollectionViewModel baseCollectionViewModel3 = c1341x.f4040b;
                            if (zEquals2) {
                                c1339v.invoke();
                                c1341x.m2260g(aVar);
                                c1341x.m2258e();
                                baseCollectionViewModel3.reloadData();
                            } else {
                                if (!(bVar instanceof InterfaceC1315I.b)) {
                                    throw new C8537n();
                                }
                                String str5 = ((InterfaceC1315I.b) bVar).f3997a;
                                if (baseCollectionViewModel3.getItemIndexesById(str5) != null) {
                                    c1341x.m2257d(str5);
                                    c1341x.m2258e();
                                }
                            }
                        } else if (i11 == 76) {
                            Objects.toString(bVar);
                            if (bVar.equals(InterfaceC1315I.a.f3996a)) {
                                c1341x.f4040b.reloadData();
                            } else {
                                if (!(bVar instanceof InterfaceC1315I.b)) {
                                    throw new C8537n();
                                }
                                c1341x.m2257d(((InterfaceC1315I.b) bVar).f3997a);
                                c1341x.m2258e();
                            }
                        } else if (i11 == 81) {
                            Objects.toString(bVar);
                            if (bVar.equals(InterfaceC1315I.a.f3996a)) {
                                MediaEntity mediaEntityCurrentContainer = c1341x.f4040b.currentContainer();
                                c1341x.f4050l = false;
                                c1341x.m2261h(InterfaceC0262g.d.f934a);
                                C1022s c1022s = C1022s.f3256a;
                                EnumC23303d enumC23303d = EnumC23303d.ERROR;
                                c1022s.getClass();
                                C1022s.m1738b(mediaEntityCurrentContainer, enumC23303d);
                                C1022s.m1737a(mediaEntityCurrentContainer, enumC23303d);
                                c1341x.m2264k();
                                c1341x.m2256c();
                                c1341x.m2263j();
                                c1341x.m2258e();
                            }
                        } else if (i11 != 43) {
                            if (i11 != 44) {
                                switch (i11) {
                                    case 37:
                                        Objects.toString(bVar);
                                        InterfaceC0798d.c cVar = InterfaceC0798d.c.f2685a;
                                        boolean zEquals3 = bVar.equals(InterfaceC1315I.a.f3996a);
                                        BaseCollectionViewModel baseCollectionViewModel4 = c1341x.f4040b;
                                        if (zEquals3) {
                                            Unit unit = Unit.f64582a;
                                            c1341x.m2260g(cVar);
                                            c1341x.m2258e();
                                            baseCollectionViewModel4.reloadData();
                                        } else {
                                            if (!(bVar instanceof InterfaceC1315I.b)) {
                                                throw new C8537n();
                                            }
                                            String str6 = ((InterfaceC1315I.b) bVar).f3997a;
                                            if (baseCollectionViewModel4.getItemIndexesById(str6) != null) {
                                                c1341x.m2257d(str6);
                                                c1341x.m2258e();
                                            }
                                        }
                                        break;
                                    case 38:
                                        if (bVar.equals(InterfaceC1315I.a.f3996a)) {
                                            c1341x.m2261h(InterfaceC0262g.a.f931a);
                                            C1022s c1022s2 = C1022s.f3256a;
                                            MediaEntity mediaEntityCurrentContainer2 = c1341x.f4040b.currentContainer();
                                            EnumC23303d enumC23303d2 = EnumC23303d.COMPLETE;
                                            c1022s2.getClass();
                                            C1022s.m1738b(mediaEntityCurrentContainer2, enumC23303d2);
                                            c1341x.m2258e();
                                        }
                                        break;
                                    case 39:
                                        Objects.toString(bVar);
                                        InterfaceC0798d.d dVar = InterfaceC0798d.d.f2686a;
                                        boolean zEquals4 = bVar.equals(InterfaceC1315I.a.f3996a);
                                        BaseCollectionViewModel baseCollectionViewModel5 = c1341x.f4040b;
                                        if (zEquals4) {
                                            Unit unit2 = Unit.f64582a;
                                            c1341x.m2260g(dVar);
                                            c1341x.m2258e();
                                            baseCollectionViewModel5.reloadData();
                                        } else {
                                            if (!(bVar instanceof InterfaceC1315I.b)) {
                                                throw new C8537n();
                                            }
                                            String str7 = ((InterfaceC1315I.b) bVar).f3997a;
                                            if (baseCollectionViewModel5.getItemIndexesById(str7) != null) {
                                                c1341x.m2257d(str7);
                                                c1341x.m2258e();
                                            }
                                        }
                                        break;
                                }
                            } else {
                                RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent = c1040b instanceof RemoveOfflineAvailableSuccessMLEvent ? (RemoveOfflineAvailableSuccessMLEvent) c1040b : null;
                                if (removeOfflineAvailableSuccessMLEvent != null) {
                                    BaseCollectionViewModel baseCollectionViewModel6 = c1341x.f4040b;
                                    MediaEntity mediaEntityCurrentContainer3 = baseCollectionViewModel6.currentContainer();
                                    if (bVar.equals(InterfaceC1315I.a.f3996a)) {
                                        c1341x.m2261h(InterfaceC0262g.d.f934a);
                                        c1341x.m2260g(InterfaceC0798d.c.f2685a);
                                        C1022s c1022s3 = C1022s.f3256a;
                                        EnumC23303d enumC23303d3 = EnumC23303d.CANCEL;
                                        c1022s3.getClass();
                                        C1022s.m1738b(mediaEntityCurrentContainer3, enumC23303d3);
                                        C1022s.m1737a(mediaEntityCurrentContainer3, enumC23303d3);
                                        c1341x.m2264k();
                                        c1341x.m2258e();
                                        baseCollectionViewModel6.onContainerOfflineRemoved();
                                    } else {
                                        InterfaceC1315I.b bVar4 = bVar instanceof InterfaceC1315I.b ? (InterfaceC1315I.b) bVar : null;
                                        if (bVar4 != null && (str3 = bVar4.f3997a) != null && (itemIndexesById3 = baseCollectionViewModel6.getItemIndexesById(str3)) != null) {
                                            Iterator<T> it2 = itemIndexesById3.iterator();
                                            while (it2.hasNext()) {
                                                MediaEntity itemAtPos2 = baseCollectionViewModel6.getItemAtPos(((Number) it2.next()).intValue());
                                                if (itemAtPos2 != null) {
                                                    C1022s.f3256a.getClass();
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
                                            if (C19981l.m26521c(((C0264i) c1341x.f4047i.f16334a.getValue()).f941a, InterfaceC0262g.a.f931a)) {
                                                c1341x.m2261h(InterfaceC0262g.d.f934a);
                                            }
                                            c1341x.m2257d(str3);
                                            c1341x.m2258e();
                                            baseCollectionViewModel6.onTracksOfflineRemoved(removeOfflineAvailableSuccessMLEvent);
                                        }
                                    }
                                }
                            }
                        } else if (bVar.equals(InterfaceC1315I.a.f3996a)) {
                            c1341x.m2254a(InterfaceC0798d.c.f2685a);
                        }
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11224c(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11224c> continuation) {
            super(2, continuation);
            this.f41038b = baseCollectionViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11224c(this.f41038b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11224c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41037a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15532k;
                a aVar = new a(this.f41038b);
                this.f41037a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$4", m24904f = "BaseCollectionViewModel.kt", m24905l = {C13449BR.sharedPlaylist}, m24906m = "invokeSuspend")
    public static final class C11225d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41040a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionViewModel<T> f41041b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BaseCollectionViewModel<T> f41042a;

            public a(BaseCollectionViewModel<T> baseCollectionViewModel) {
                this.f41042a = baseCollectionViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                InterfaceC2940a interfaceC2940aMo4776S;
                LibraryAttributes libraryAttributes;
                C4591c c4591c = (C4591c) obj;
                String str = c4591c.f15518a.f42984a;
                if (str != null) {
                    C1341x c1341x = ((BaseCollectionViewModel) this.f41042a).libraryStateMachine;
                    C11954v0 c11954v0 = c4591c.f15518a;
                    c1341x.getClass();
                    BaseCollectionViewModel baseCollectionViewModel = c1341x.f4040b;
                    boolean zIsCurrentCollection = baseCollectionViewModel.isCurrentCollection(str);
                    int i10 = c11954v0.f42985b;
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
                        c1341x.m2262i(zIsFavorite);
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
                        C1317K c1317k = c1341x.f4043e;
                        c1317k.getClass();
                        C4901y0 c4901y0 = c1317k.f4000a;
                        if (((InterfaceC0815u.a) ((InterfaceC2940a) c4901y0.getValue()).get(str)) != null) {
                            do {
                                value = c4901y0.getValue();
                                interfaceC2940aMo4776S = (InterfaceC2940a) value;
                                InterfaceC0815u.a aVar = (InterfaceC0815u.a) interfaceC2940aMo4776S.get(str);
                                if (aVar != null) {
                                    InterfaceC0815u.a aVarM1461a = InterfaceC0815u.a.m1461a(aVar, null, null, false, z10, false, false, 55);
                                    if (!C19981l.m26521c(aVarM1461a, aVar)) {
                                        interfaceC2940aMo4776S = interfaceC2940aMo4776S.mo4776S(str, aVarM1461a);
                                    }
                                }
                            } while (!c4901y0.compareAndSet(value, interfaceC2940aMo4776S));
                        }
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11225d(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11225d> continuation) {
            super(2, continuation);
            this.f41041b = baseCollectionViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11225d(this.f41041b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11225d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41040a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15533l;
                a aVar = new a(this.f41041b);
                this.f41040a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$5", m24904f = "BaseCollectionViewModel.kt", m24905l = {387}, m24906m = "invokeSuspend")
    public static final class C11226e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4871j0 f41043a;

        /* JADX INFO: renamed from: b */
        public int f41044b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BaseCollectionViewModel<T> f41045c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11226e(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11226e> continuation) {
            super(2, continuation);
            this.f41045c = baseCollectionViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11226e(this.f41045c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11226e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4871j0 interfaceC4871j0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41044b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4871j0 interfaceC4871j1 = ((BaseCollectionViewModel) this.f41045c)._upsellBannerTitle;
                    C4755n.a aVar = C4755n.f15926a;
                    this.f41043a = interfaceC4871j1;
                    this.f41044b = 1;
                    Object objM7040b = aVar.m7040b(this);
                    if (objM7040b == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM7040b;
                    interfaceC4871j0 = interfaceC4871j1;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4871j0 = this.f41043a;
                    C8541r.m11034b(obj);
                }
                interfaceC4871j0.setValue(obj);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = BaseCollectionViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC11228g {

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC11228g {

            /* JADX INFO: renamed from: a */
            public static final a f41046a = new a();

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

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC11228g {

            /* JADX INFO: renamed from: a */
            public static final b f41047a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$nowPlaying$2$1", m24904f = "BaseCollectionViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11229h extends AbstractC18781i implements InterfaceC21238q<C13641a, List<? extends C0802h>, Continuation<? super C0799e>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ C13641a f41048a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ List f41049b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BaseCollectionViewModel<T> f41050c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11229h(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11229h> continuation) {
            super(3, continuation);
            this.f41050c = baseCollectionViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(C13641a c13641a, List<? extends C0802h> list, Continuation<? super C0799e> continuation) {
            C11229h c11229h = new C11229h(this.f41050c, continuation);
            c11229h.f41048a = c13641a;
            c11229h.f41049b = list;
            return c11229h.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C13641a c13641a = this.f41048a;
            List list = this.f41049b;
            boolean z10 = c13641a.f47591b;
            BaseCollectionViewModel<T> baseCollectionViewModel = this.f41050c;
            if (z10 && baseCollectionViewModel.isPlayingFromThisCollection(c13641a)) {
                return new C0799e(baseCollectionViewModel.findMatchingRowIds(list, c13641a));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$queueCapabilityState$1", m24904f = "BaseCollectionViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11230i extends AbstractC18781i implements InterfaceC21238q<Boolean, Boolean, Continuation<? super C0800f>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f41051a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean f41052b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super C0800f> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            C11230i c11230i = new C11230i(3, continuation);
            c11230i.f41051a = zBooleanValue;
            c11230i.f41052b = zBooleanValue2;
            return c11230i.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return new C0800f(this.f41051a, this.f41052b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$reloadFromCloudServiceEvent$1", m24904f = "BaseCollectionViewModel.kt", m24905l = {897}, m24906m = "invokeSuspend")
    public static final class C11231j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41053a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaApiQueryCmd f41054b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BaseCollectionViewModel<T> f41055c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11231j(MediaApiQueryCmd mediaApiQueryCmd, BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super C11231j> continuation) {
            super(2, continuation);
            this.f41054b = mediaApiQueryCmd;
            this.f41055c = baseCollectionViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11231j(this.f41054b, this.f41055c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11231j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objPrevious;
            MediaEntity[] data;
            Object objPrevious2;
            MediaEntity[] data2;
            BaseCollectionViewModel<T> baseCollectionViewModel = this.f41055c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41053a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C4853a0 c4853a0 = new C4853a0(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(this.f41054b));
                    this.f41053a = 1;
                    obj = C12947Q0.m16669G(c4853a0, new ArrayList(), this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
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
                MediaEntity mediaEntity = (mediaApiResponse2 == null || (data = mediaApiResponse2.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                MediaEntity mediaEntity2 = mediaEntity != null ? mediaEntity : null;
                if (mediaEntity2 == null) {
                    String unused = BaseCollectionViewModel.TAG;
                    return Unit.f64582a;
                }
                baseCollectionViewModel.reconcileFromResync(mediaEntity2);
                C1341x c1341x = ((BaseCollectionViewModel) baseCollectionViewModel).libraryStateMachine;
                c1341x.f4042d.m1736a();
                c1341x.m2258e();
                ((BaseCollectionViewModel) baseCollectionViewModel).loadTrigger.postValue(InterfaceC11228g.a.f41046a);
                baseCollectionViewModel.publishContainerState();
                String unused2 = BaseCollectionViewModel.TAG;
                mediaEntity2.getId();
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused3) {
                String unused4 = BaseCollectionViewModel.TAG;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1", m24904f = "BaseCollectionViewModel.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m24906m = "invokeSuspend")
    public static final class C11232k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41056a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41057b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f41058c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ BaseCollectionViewModel<T> f41059d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ T f41060e;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$k$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1$1$1", m24904f = "BaseCollectionViewModel.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIST}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f41061a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BaseCollectionViewModel<T> f41062b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ T f41063c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ ArtworkVariantType f41064d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseCollectionViewModel<T> baseCollectionViewModel, T t9, ArtworkVariantType artworkVariantType, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41062b = baseCollectionViewModel;
                this.f41063c = t9;
                this.f41064d = artworkVariantType;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41062b, this.f41063c, this.f41064d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f41061a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C1006c c1006c = ((BaseCollectionViewModel) this.f41062b).artworkResolver;
                    this.f41061a = 1;
                    if (c1006c.m1731b(this.f41063c, this.f41064d, this) == enumC18475a) {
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
        public C11232k(Set<? extends ArtworkVariantType> set, BaseCollectionViewModel<T> baseCollectionViewModel, T t9, Continuation<? super C11232k> continuation) {
            super(2, continuation);
            this.f41058c = set;
            this.f41059d = baseCollectionViewModel;
            this.f41060e = t9;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Set] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11232k c11232k = new C11232k(this.f41058c, this.f41059d, this.f41060e, continuation);
            c11232k.f41057b = obj;
            return c11232k;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11232k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41056a;
            T t9 = this.f41060e;
            BaseCollectionViewModel<T> baseCollectionViewModel = this.f41059d;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f41057b;
                    Iterable iterable = (Iterable) this.f41058c;
                    ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C4101g.m6219a(interfaceC4052G, null, null, new a(baseCollectionViewModel, t9, (ArtworkVariantType) it.next(), null), 3));
                    }
                    this.f41056a = 1;
                    obj = C1477b.m2530d(arrayList, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                if (baseCollectionViewModel.getData() != t9) {
                    return Unit.f64582a;
                }
                String unused = BaseCollectionViewModel.TAG;
                baseCollectionViewModel.publishHeader();
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = BaseCollectionViewModel.TAG;
                return Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11233l extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = BaseCollectionViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11234m implements InterfaceC4864g<Pair<? extends T, ? extends MediaEntity[]>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4864g f41065a;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f41066a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$trackDisplayItems_delegate$lambda$14$$inlined$map$1$2", m24904f = "BaseCollectionViewModel.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26143a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f41067a;

                /* JADX INFO: renamed from: b */
                public int f41068b;

                public C26143a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f41067a = obj;
                    this.f41068b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f41066a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26143a c26143a;
                Map<String, Relationship> relationships;
                Relationship relationship;
                if (continuation instanceof C26143a) {
                    c26143a = (C26143a) continuation;
                    int i10 = c26143a.f41068b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26143a.f41068b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26143a = new C26143a(continuation);
                    }
                } else {
                    c26143a = new C26143a(continuation);
                }
                Object obj2 = c26143a.f41067a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26143a.f41068b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    MediaEntity mediaEntity = (MediaEntity) ((Pair) obj).component1();
                    Pair pair = new Pair(mediaEntity, (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities());
                    c26143a.f41068b = 1;
                    if (this.f41066a.emit(pair, c26143a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public C11234m(InterfaceC4864g interfaceC4864g) {
            this.f41065a = interfaceC4864g;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f41065a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11235n implements InterfaceC4864g<List<? extends C0802h>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4860e f41070a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionViewModel f41071b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f41072a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BaseCollectionViewModel f41073b;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$trackDisplayItems_delegate$lambda$14$$inlined$map$2$2", m24904f = "BaseCollectionViewModel.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26144a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f41074a;

                /* JADX INFO: renamed from: b */
                public int f41075b;

                public C26144a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f41074a = obj;
                    this.f41075b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h, BaseCollectionViewModel baseCollectionViewModel) {
                this.f41072a = interfaceC4866h;
                this.f41073b = baseCollectionViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26144a c26144a;
                if (continuation instanceof C26144a) {
                    c26144a = (C26144a) continuation;
                    int i10 = c26144a.f41075b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26144a.f41075b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26144a = new C26144a(continuation);
                    }
                } else {
                    c26144a = new C26144a(continuation);
                }
                Object obj2 = c26144a.f41074a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26144a.f41075b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    MediaEntity mediaEntity = (MediaEntity) ((Pair) obj).component1();
                    List<C0802h> listTransformToTrackList = mediaEntity != null ? this.f41073b.transformToTrackList(mediaEntity) : null;
                    if (listTransformToTrackList == null) {
                        listTransformToTrackList = C10085x.f36819a;
                    }
                    c26144a.f41075b = 1;
                    if (this.f41072a.emit(listTransformToTrackList, c26144a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public C11235n(C4860e c4860e, BaseCollectionViewModel baseCollectionViewModel) {
            this.f41070a = c4860e;
            this.f41071b = baseCollectionViewModel;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super List<? extends C0802h>> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f41070a.collect(new a(interfaceC4866h, this.f41071b), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCollectionViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        int i10 = 0;
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.persistentId = 0L;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.selectedItemIds = linkedHashSet;
        this.autoPlay = new C1316J<>();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(Boolean.FALSE);
        this._isPageSettled = c4901y0M7132a;
        this.isPageSettled = C12947Q0.m16676f(c4901y0M7132a);
        this.playbackHelper = new C1012i();
        this.libraryHelper = C1010g.f3225a;
        C1006c c1006c = new C1006c(null);
        this.artworkResolver = c1006c;
        this.colorSchemeHelper = new C1009f(c1006c);
        this.classicalHelper = new C19687e();
        this.libraryStateMachine = new C1341x(C9161c0.m12808a(this), this);
        int i11 = C20587f.f66800k;
        this.headerState = new C0260e(C20587f.a.m27135d());
        this.errorLiveData = new MutableLiveData<>();
        this.offlineBannerVisibleLiveData = new MutableLiveData<>();
        this.loadTrigger = new MutableLiveData<>(InterfaceC11228g.b.f41047a);
        this.selectedItemStateLiveData = new MutableLiveData<>(C10083v.m14433R0(linkedHashSet));
        this.metricsPageRenderEvent = pageRenderEvent;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._upsellBannerTitle = c4901y0M7132a2;
        this.upsellBannerTitle = C12947Q0.m16676f(c4901y0M7132a2);
        this.nowPlaying = C8535l.m11031b(new C1323f(this, i10));
        C13653e.f47630a.getClass();
        this.queueCapabilityState = C12947Q0.m16667E(C12947Q0.m16685o(C12947Q0.m16696z(new C4863f0(C13653e.f47640k, C13653e.f47638i, new C11230i(3, null)), C4087Y.f13770a)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), C0800f.f2688c);
        C19465u0.f62547a.getClass();
        this.motionEnabled = C12947Q0.m16667E(C19465u0.m25830l(), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), Boolean.valueOf(C19465u0.m25821c()));
        this._isAddMusicMode = C8535l.m11031b(new C1326i(i10));
        this.isAddMusicMode = C8535l.m11031b(new C1327j(this, i10));
        this.result = C8535l.m11031b(new C0319i(this, 1));
        this._footerData = C8535l.m11031b(new C1328k(i10));
        this.footerData = C8535l.m11031b(new C1329l(this, i10));
        this._actionButtonState = C8535l.m11031b(new C1330m(this, i10));
        this.actionButtonState = C8535l.m11031b(new C1331n(this, i10));
        this.trackDisplayItems = C8535l.m11031b(new C1332o(this, i10));
        this.trackListFlow = C8535l.m11031b(new C1333p(this, i10));
        C11233l c11233l = new C11233l(InterfaceC4046D.a.f13735a);
        this.coroutineExceptionHandler = c11233l;
        C4101g.m6221c(C9161c0.m12808a(this), c11233l, null, new C11222a(this, null), 2);
        C4101g.m6221c(C9161c0.m12808a(this), c11233l, null, new C11223b(this, null), 2);
        C4101g.m6221c(C9161c0.m12808a(this), c11233l, null, new C11224c(this, null), 2);
        C4101g.m6221c(C9161c0.m12808a(this), c11233l, null, new C11225d(this, null), 2);
        C4101g.m6221c(C9161c0.m12808a(this), ExecutorC7857b.f26834b.plus(c11233l), null, new C11226e(this, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4871j0 _actionButtonState_delegate$lambda$8(BaseCollectionViewModel baseCollectionViewModel) {
        return C4903z0.m7132a(baseCollectionViewModel.getActionButtonState(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4871j0 _footerData_delegate$lambda$6() {
        return C4903z0.m7132a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4871j0 _isAddMusicMode_delegate$lambda$1() {
        return C4903z0.m7132a(Boolean.FALSE);
    }

    private final C11148b actionButtonFor(InterfaceC0263h state) {
        C11148b c11148b;
        C1010g c1010g = this.libraryHelper;
        MediaEntity data = getData();
        boolean isShowOfflineContentOnly = getIsShowOfflineContentOnly();
        c1010g.getClass();
        C19981l.m26525g(state, "displayState");
        if (isShowOfflineContentOnly) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, false, false);
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (!(mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady())) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, true, true);
        }
        if (data == null) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, false, true);
        }
        if (state.equals(InterfaceC0263h.e.f940a)) {
            c11148b = new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, true, true);
        } else if (state.equals(InterfaceC0263h.c.f938a)) {
            c11148b = new C11148b(EnumC11147a.DOWNLOAD, R.string.ax_album_download_album_content_description, true, true);
        } else if (state.equals(InterfaceC0263h.b.f937a)) {
            c11148b = new C11148b(EnumC11147a.DOWNLOADING, R.string.ax_album_download_album_content_description, true, true);
        } else if (state.equals(InterfaceC0263h.a.f936a)) {
            c11148b = new C11148b(EnumC11147a.DOWNLOADED, R.string.ax_album_downloaded_album_content_description, true, true);
        } else {
            if (!state.equals(InterfaceC0263h.d.f939a)) {
                throw new C8537n();
            }
            c11148b = new C11148b(EnumC11147a.LOADING, R.string.ax_album_add_to_library_content_description, false, true);
        }
        data.getTitle();
        c11148b.toString();
        return c11148b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 actionButtonState_delegate$lambda$9(BaseCollectionViewModel baseCollectionViewModel) {
        return C12947Q0.m16676f(baseCollectionViewModel.get_actionButtonState());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    private final C20587f computeColorScheme(MediaEntity entity, boolean isUberHeader, boolean motionEnabled, boolean isConnected) {
        String color;
        Gradient editorialArtworkGradient;
        if (!isAddMusicMode().getValue().booleanValue()) {
            C20584c.f66765g.getClass();
            if (!((Boolean) ((InterfaceC4899x0) C19422c.f62308X.getValue()).getValue()).booleanValue()) {
                C1009f c1009f = this.colorSchemeHelper;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                c1009f.getClass();
                C19981l.m26525g(entity, "entity");
                EditorialVideo editorialVideo = entity.getEditorialVideo(isUberHeader ? EditorialVideo.Flavor.DETAIL_TALL : EditorialVideo.Flavor.DETAIL_SQUARE);
                C1006c c1006c = c1009f.f3224a;
                if (isUberHeader) {
                    EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
                    EditorialVideo editorialVideo2 = entity.getEditorialVideo(flavor);
                    String str = c1006c.m1732d(entity, true, editorialVideo2, isConnected).f3214a;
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
                    C1006c.a aVarM1729c = C1006c.m1729c(entity, z10, editorialVideo3);
                    String str2 = c1006c.m1732d(entity, isUberHeader, editorialVideo3, isConnected).f3214a;
                    if (str2 == null || !motionEnabled || str2.length() <= 0) {
                        str2 = null;
                    }
                    color = str2 != null ? aVarM1729c.f3212a : aVarM1729c.f3213b;
                }
                if (color == null) {
                    int i10 = C20587f.f66800k;
                    return C20587f.a.m27135d();
                }
                int i11 = C20587f.f66800k;
                return C20587f.a.m27134c(contextM15193a, color, editorialVideo != null ? editorialVideo.getPreviewFrame() : null);
            }
        }
        int i12 = C20587f.f66800k;
        return C20587f.a.m27135d();
    }

    public static /* synthetic */ <T extends MediaEntity> Object fetchLibraryAttributesFromSource$suspendImpl(BaseCollectionViewModel<T> baseCollectionViewModel, Continuation<? super LibraryAttributes> continuation) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<C0813s> findMatchingRowIds(List<C0802h> rows, C13641a playbackState) {
        String str = playbackState.f47590a;
        HashSet hashSet = new HashSet();
        for (C0802h c0802h : rows) {
            boolean z10 = false;
            boolean z11 = str != null && str.equals(c0802h.f2693a.f2744a);
            Long l = playbackState.f47594e;
            if (l != null && l.equals(c0802h.f2695c.f2714b)) {
                z10 = true;
            }
            C0813s c0813s = c0802h.f2693a;
            if (!z11 && !z10) {
                c0813s = null;
            }
            if (c0813s != null) {
                hashSet.add(c0813s);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 footerData_delegate$lambda$7(BaseCollectionViewModel baseCollectionViewModel) {
        return C12947Q0.m16676f(baseCollectionViewModel.get_footerData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4879n0<LibraryAttributes> getContainerLibraryAttributes() {
        return this.libraryStateMachine.f4048j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4899x0<List<C0802h>> getTrackDisplayItems() {
        return (InterfaceC4899x0) this.trackDisplayItems.getValue();
    }

    private final InterfaceC4871j0<C11148b> get_actionButtonState() {
        return (InterfaceC4871j0) this._actionButtonState.getValue();
    }

    private final InterfaceC4871j0<InterfaceC0088a> get_footerData() {
        return (InterfaceC4871j0) this._footerData.getValue();
    }

    private final InterfaceC4871j0<Boolean> get_isAddMusicMode() {
        return (InterfaceC4871j0) this._isAddMusicMode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 isAddMusicMode_delegate$lambda$2(BaseCollectionViewModel baseCollectionViewModel) {
        return C12947Q0.m16676f(baseCollectionViewModel.get_isAddMusicMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPlayingFromThisCollection(C13641a playbackState) {
        MediaEntity data = getData();
        if (data == null) {
            return false;
        }
        String str = playbackState.f47592c;
        boolean z10 = str != null && (str.equals(data.getId()) || str.equals(data.getId()));
        Long l = playbackState.f47593d;
        return z10 || (l != null && l.equals(data.getPersistentId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 nowPlaying_delegate$lambda$0(BaseCollectionViewModel baseCollectionViewModel) {
        return C12947Q0.m16667E(C12947Q0.m16685o(C12947Q0.m16696z(new C4863f0(C13653e.f47636g, baseCollectionViewModel.getTrackDisplayItems(), new C11229h(baseCollectionViewModel, null)), C4087Y.f13770a)), C9161c0.m12808a(baseCollectionViewModel), InterfaceC4893u0.a.m7129a(2), null);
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
        InterfaceC4871j0<InterfaceC0088a> interfaceC4871j0 = get_footerData();
        MediaEntity data = getData();
        interfaceC4871j0.setValue(data != null ? transformToFooter(data) : null);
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
        boolean zM1728a;
        boolean z10;
        C1006c.c cVar;
        C1006c.c cVar2;
        boolean z11;
        C1006c.c cVarM1732d;
        String str;
        C1006c.a aVarM1729c;
        String str2;
        C7017y c7017y;
        C1006c.b bVar;
        Artwork editorialArtwork;
        boolean z12;
        String str3;
        C22245W2 c22245w2;
        int iMo16509b;
        InterfaceC0256a bVar2;
        boolean z13;
        AbstractC3574g abstractC3574gM5537j;
        C3569b c3569b;
        C3569b c3569bMo5481C;
        String[] imageTraits;
        String str4;
        String previewFrameImageUrl;
        String strInvoke;
        String strInvoke2;
        MediaEntity data = getData();
        if (data == null) {
            return;
        }
        C1006c c1006c = this.artworkResolver;
        boolean z14 = this.isTablet;
        c1006c.getClass();
        if (z14) {
            zM1728a = false;
        } else if ((data instanceof Playlist) && data.isUserCreatedPlaylist()) {
            if (!C1006c.m1728a(data)) {
                EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
                boolean zHasEditorialVideo = data.hasEditorialVideo(flavor);
                boolean zHasEditorialArtwork = data.hasEditorialArtwork(flavor.getFallbackArt());
                if (!zHasEditorialVideo && !zHasEditorialArtwork) {
                    zM1728a = false;
                }
            }
            zM1728a = true;
        } else if ((data instanceof LibraryPlaylist) || (data instanceof LibraryAlbum)) {
            zM1728a = C1006c.m1728a(data);
        } else {
            EditorialVideo.Flavor flavor2 = EditorialVideo.Flavor.DETAIL_TALL;
            boolean zHasEditorialVideo2 = data.hasEditorialVideo(flavor2);
            boolean zHasEditorialArtwork2 = data.hasEditorialArtwork(flavor2.getFallbackArt());
            if (zHasEditorialVideo2 || zHasEditorialArtwork2) {
                zM1728a = true;
            } else {
                zM1728a = false;
            }
        }
        boolean zBooleanValue = this.motionEnabled.getValue().booleanValue();
        boolean hasNetworkConnection = getHasNetworkConnection();
        C20587f colorScheme = computeColorScheme(data, zM1728a, zBooleanValue, hasNetworkConnection);
        C0260e c0260e = this.headerState;
        InterfaceC0259d interfaceC0259dTransformToHeaderMetadata = transformToHeaderMetadata(data);
        C1006c c1006c2 = this.artworkResolver;
        c1006c2.getClass();
        C19981l.m26525g(colorScheme, "colorScheme");
        boolean z15 = !zM1728a;
        EditorialVideo editorialVideo = data.getEditorialVideo(!zM1728a ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL);
        ArtworkVariantType artworkVariantType = zM1728a ? ArtworkVariantType.PORTRAIT : ArtworkVariantType.DEFAULT;
        if (C1006c.m1730e(data)) {
            Long persistentId = data.getPersistentId();
            z10 = zM1728a;
            if (persistentId != null) {
                long jLongValue = persistentId.longValue();
                LibraryAttributes libraryAttributes = data.getLibraryAttributes();
                Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
                String str5 = allArtworkTokens != null ? allArtworkTokens.get(artworkVariantType) : null;
                String str6 = allArtworkTokens != null ? allArtworkTokens.get(ArtworkVariantType.DEFAULT) : null;
                if ((str5 != null && str5.length() != 0) || (str6 != null && str6.length() != 0)) {
                    InterfaceC21233l<String, String> interfaceC21233l = c1006c2.f3210a;
                    if (str5 == null || str5.length() == 0 || (strInvoke2 = interfaceC21233l.invoke(EnumC11551N.m15823q(jLongValue, str5, artworkVariantType))) == null) {
                        ArtworkVariantType artworkVariantType2 = ArtworkVariantType.DEFAULT;
                        if (artworkVariantType == artworkVariantType2 || str6 == null || str6.length() == 0 || (strInvoke = interfaceC21233l.invoke(EnumC11551N.m15823q(jLongValue, str6, artworkVariantType2))) == null) {
                            cVar2 = new C1006c.c(null, C1006c.b.LIBRARY);
                        } else {
                            cVar = new C1006c.c(strInvoke, C1006c.b.LIBRARY);
                        }
                    } else {
                        cVar2 = new C1006c.c(strInvoke2, C1006c.b.LIBRARY);
                    }
                }
                cVar2 = cVar;
            } else {
                cVar2 = new C1006c.c(null, C1006c.b.LIBRARY);
            }
            z11 = z10;
            cVarM1732d = c1006c2.m1732d(data, z11, editorialVideo, hasNetworkConnection);
            str = cVarM1732d.f3214a;
            if (str != null || !zBooleanValue || str.length() <= 0) {
                str = null;
            }
            aVarM1729c = C1006c.m1729c(data, z15, editorialVideo);
            str2 = aVarM1729c.f3213b;
            if (str2 != null) {
                c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(str2)));
            } else {
                c7017y = null;
            }
            if (str != null) {
                bVar = cVarM1732d.f3215b;
            } else {
                bVar = cVar2.f3215b;
            }
            if (!z11) {
                editorialArtwork = null;
            } else if (str != null || editorialVideo == null || (editorialArtwork = editorialVideo.getPreviewFrame()) == null) {
            }
            z12 = colorScheme.f66769c;
            str3 = cVar2.f3214a;
            if (str != null) {
                if (editorialVideo != null && (previewFrameImageUrl = editorialVideo.getPreviewFrameImageUrl()) != null) {
                    str3 = previewFrameImageUrl;
                }
                str4 = aVarM1729c.f3212a;
                if (str4 != null) {
                    c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(str4)));
                }
                bVar2 = new InterfaceC0256a.a(str, str3, c7017y);
            } else {
                c22245w2 = c1006c2.f3211b;
                if (z11) {
                    iMo16509b = c22245w2.mo16509b(data);
                } else if (C1006c.m1728a(data) && editorialVideo == null) {
                    if (editorialArtwork != null) {
                        Attributes attributes = data.getAttributes();
                        if (!editorialArtwork.equals(attributes != null ? attributes.getArtwork() : null)) {
                            if (str3 != null) {
                                c22245w2.getClass();
                                iMo16509b = C22245W2.m28824O(data, z12);
                            } else {
                                c22245w2.getClass();
                                iMo16509b = C22245W2.m28824O(data, z12);
                            }
                        }
                    }
                    iMo16509b = c22245w2.mo16509b(data);
                } else if (str3 != null || str3.length() == 0) {
                    c22245w2.getClass();
                    iMo16509b = C22245W2.m28824O(data, z12);
                } else {
                    iMo16509b = 0;
                }
                bVar2 = new InterfaceC0256a.b(str3, iMo16509b, c7017y);
            }
            if (bVar == C1006c.b.CATALOG || editorialArtwork == null || (imageTraits = editorialArtwork.getImageTraits()) == null || !C10075n.m14354N(imageTraits, Artwork.ImageTrait.HAS_TITLE)) {
                z13 = false;
            } else {
                z13 = true;
            }
            Objects.toString(artworkVariantType);
            Objects.toString(bVar);
            bVar2.toString();
            C0257b c0257b = new C0257b(bVar2, z13);
            c0260e.getClass();
            C25512C0 c25512c0 = c0260e.f925d;
            C25512C0 c25512c1 = c0260e.f924c;
            C25512C0 c25512c2 = c0260e.f923b;
            C25512C0 c25512c3 = c0260e.f922a;
            abstractC3574gM5537j = C3581n.m5537j();
            if (abstractC3574gM5537j instanceof C3569b) {
                c3569b = (C3569b) abstractC3574gM5537j;
            } else {
                c3569b = null;
            }
            if (c3569b != null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                try {
                    if (!C19981l.m26521c((InterfaceC0259d) c25512c3.getValue(), interfaceC0259dTransformToHeaderMetadata)) {
                        c25512c3.setValue(interfaceC0259dTransformToHeaderMetadata);
                    }
                    if (((Boolean) c25512c2.getValue()).booleanValue() != z11) {
                        c25512c2.setValue(Boolean.valueOf(z11));
                    }
                    if (!C19981l.m26521c((C0257b) c25512c1.getValue(), c0257b)) {
                        c25512c1.setValue(c0257b);
                    }
                    C20587f other = (C20587f) c25512c0.getValue();
                    C19981l.m26525g(other, "other");
                    if (z12 != other.f66769c || colorScheme.f66767a != other.f66767a || colorScheme.f66768b != other.f66768b || colorScheme.f66801i != other.f66801i || colorScheme.f66802j != other.f66802j) {
                        c25512c0.setValue(colorScheme);
                    }
                    Unit unit = Unit.f64582a;
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    c3569bMo5481C.mo5498w().mo5515a();
                    c3569bMo5481C.mo5483c();
                    return;
                } catch (Throwable th2) {
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    c3569bMo5481C.mo5483c();
                    throw th4;
                }
            }
        }
        z10 = zM1728a;
        cVar = new C1006c.c(data.getEditorialArtworkImageUrl((!z10 ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL).getFallbackArt(), true), C1006c.b.CATALOG);
        cVar2 = cVar;
        z11 = z10;
        cVarM1732d = c1006c2.m1732d(data, z11, editorialVideo, hasNetworkConnection);
        str = cVarM1732d.f3214a;
        if (str != null) {
            str = null;
        } else {
            str = null;
        }
        aVarM1729c = C1006c.m1729c(data, z15, editorialVideo);
        str2 = aVarM1729c.f3213b;
        if (str2 != null) {
            c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(str2)));
        } else {
            c7017y = null;
        }
        if (str != null) {
            bVar = cVarM1732d.f3215b;
        } else {
            bVar = cVar2.f3215b;
        }
        if (!z11) {
            editorialArtwork = str != null ? data.getEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true) : data.getEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
        } else {
            editorialArtwork = null;
        }
        z12 = colorScheme.f66769c;
        str3 = cVar2.f3214a;
        if (str != null) {
            if (editorialVideo != null) {
                str3 = previewFrameImageUrl;
            }
            str4 = aVarM1729c.f3212a;
            if (str4 != null) {
                c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(str4)));
            }
            bVar2 = new InterfaceC0256a.a(str, str3, c7017y);
        } else {
            c22245w2 = c1006c2.f3211b;
            if (z11) {
                iMo16509b = c22245w2.mo16509b(data);
            } else if (C1006c.m1728a(data)) {
                if (str3 != null) {
                    c22245w2.getClass();
                    iMo16509b = C22245W2.m28824O(data, z12);
                } else {
                    c22245w2.getClass();
                    iMo16509b = C22245W2.m28824O(data, z12);
                }
            } else if (str3 != null) {
                c22245w2.getClass();
                iMo16509b = C22245W2.m28824O(data, z12);
            } else {
                c22245w2.getClass();
                iMo16509b = C22245W2.m28824O(data, z12);
            }
            bVar2 = new InterfaceC0256a.b(str3, iMo16509b, c7017y);
        }
        if (bVar == C1006c.b.CATALOG) {
            z13 = false;
        } else {
            z13 = false;
        }
        Objects.toString(artworkVariantType);
        Objects.toString(bVar);
        bVar2.toString();
        C0257b c0257b2 = new C0257b(bVar2, z13);
        c0260e.getClass();
        C25512C0 c25512c4 = c0260e.f925d;
        C25512C0 c25512c5 = c0260e.f924c;
        C25512C0 c25512c6 = c0260e.f923b;
        C25512C0 c25512c7 = c0260e.f922a;
        abstractC3574gM5537j = C3581n.m5537j();
        if (abstractC3574gM5537j instanceof C3569b) {
            c3569b = (C3569b) abstractC3574gM5537j;
        } else {
            c3569b = null;
        }
        if (c3569b != null) {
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
        List listM14391u;
        String str2;
        MediaEntity data = getData();
        if (data == null) {
            return;
        }
        C1006c c1006c = this.artworkResolver;
        boolean zBooleanValue = ((Boolean) this.headerState.f923b.getValue()).booleanValue();
        boolean zBooleanValue2 = this.motionEnabled.getValue().booleanValue();
        boolean hasNetworkConnection = getHasNetworkConnection();
        c1006c.getClass();
        boolean zM1730e = C1006c.m1730e(data);
        Set linkedHashSet = C10087z.f36821a;
        if (zM1730e && (libraryAttributes = data.getLibraryAttributes()) != null && (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) != null) {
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
                listM14391u = C10076o.m14391u(artworkVariantType2);
            } else {
                listM14391u = C10075n.m14356P(new ArtworkVariantType[]{artworkVariantType, artworkVariantType2});
            }
            linkedHashSet = new LinkedHashSet();
            for (Object obj : listM14391u) {
                ArtworkVariantType artworkVariantType3 = (ArtworkVariantType) obj;
                String str4 = allArtworkTokens.get(artworkVariantType3);
                Long persistentId = data.getPersistentId();
                if (persistentId != null && str4 != null && str4.length() != 0) {
                    String strInvoke = c1006c.f3210a.invoke(EnumC11551N.m15823q(persistentId.longValue(), str4, artworkVariantType3));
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
        InterfaceC4124r0 interfaceC4124r0 = this.libraryArtworkJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.libraryArtworkJob = C4101g.m6221c(C9161c0.m12808a(this), this.coroutineExceptionHandler, null, new C11232k(linkedHashSet, this, data, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H result_delegate$lambda$5(BaseCollectionViewModel baseCollectionViewModel) {
        return Transformations.m12795b(baseCollectionViewModel.loadTrigger, new C0595k(baseCollectionViewModel, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H result_delegate$lambda$5$lambda$4(BaseCollectionViewModel baseCollectionViewModel, InterfaceC11228g interfaceC11228g) {
        if (C19981l.m26521c(interfaceC11228g, InterfaceC11228g.b.f41047a)) {
            return UtilsKt.m15596e(baseCollectionViewModel.loadDataFromRepo(), baseCollectionViewModel.selectedItemStateLiveData);
        }
        if (C19981l.m26521c(interfaceC11228g, InterfaceC11228g.a.f41046a)) {
            return UtilsKt.m15596e(new MutableLiveData(baseCollectionViewModel.getData()), baseCollectionViewModel.selectedItemStateLiveData);
        }
        throw new C8537n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 trackDisplayItems_delegate$lambda$14(BaseCollectionViewModel baseCollectionViewModel) {
        C11234m c11234m = new C11234m(C9180n.m12818a(baseCollectionViewModel.getResult()));
        C1325h c1325h = new C1325h(0);
        C3034o c3034o = C4890t.f16409a;
        C19968J.m26506d(2, c1325h);
        return C12947Q0.m16667E(C12947Q0.m16696z(new C11235n(C4890t.m7128a(c11234m, c3034o, c1325h), baseCollectionViewModel), C4087Y.f13770a), C9161c0.m12808a(baseCollectionViewModel), InterfaceC4893u0.a.m7129a(2), C10085x.f36819a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean trackDisplayItems_delegate$lambda$14$lambda$11(Pair pair, Pair pair2) {
        C19981l.m26525g(pair, "<destruct>");
        C19981l.m26525g(pair2, "<destruct>");
        return ((MediaEntity) pair.component1()) == ((MediaEntity) pair2.component1()) && ((MediaEntity[]) pair.component2()) == ((MediaEntity[]) pair2.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4864g trackListFlow_delegate$lambda$15(BaseCollectionViewModel baseCollectionViewModel) {
        InterfaceC4899x0<List<C0802h>> tracksFlow = baseCollectionViewModel.getTrackDisplayItems();
        C19981l.m26525g(tracksFlow, "tracksFlow");
        C1015l c1015l = new C1015l(C12947Q0.m16670H(tracksFlow, new C1013j(3, null)));
        C23408a c23408aM12808a = C9161c0.m12808a(baseCollectionViewModel);
        InterfaceC4864g interfaceC4864gM8641a = C6336o0.m8641a(new C6351w(c1015l, new C6321h(null, c23408aM12808a), null));
        C6323i c6323i = new C6323i(3, null);
        C19981l.m26525g(interfaceC4864gM8641a, "<this>");
        C4894v c4894v = new C4894v(new C4900y(new C6319g(new C4877m0(new C6347u(interfaceC4864gM8641a, c6323i, null)), 0), new C6325j(2, null)), new C6327k(3, null));
        C4895v0 c4895v0 = InterfaceC4893u0.a.f16419b;
        C4891t0 c4891t0M7098a = C4851Z.m7098a(c4894v, 1);
        C4881o0 c4881o0M7124a = C4885q0.m7124a(1, c4891t0M7098a.f16412b, c4891t0M7098a.f16413c);
        return new C4873k0(c4881o0M7124a, C4101g.m6220b(c23408aM12808a, c4891t0M7098a.f16414d, c4895v0.equals(InterfaceC4893u0.a.f16418a) ? EnumC4056I.DEFAULT : EnumC4056I.UNDISPATCHED, new C4850Y(c4895v0, c4891t0M7098a.f16411a, c4881o0M7124a, C4885q0.f16386a, null)));
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void addItemToEntities(MediaEntity item, int uiIndex) {
        C19981l.m26525g(item, "item");
    }

    public final C1355a buildPlayFilter() {
        int launchMode = getLaunchMode();
        boolean isShowOfflineContentOnly = getIsShowOfflineContentOnly();
        C1355a c1355a = this.filterByEntity;
        int i10 = c1355a != null ? c1355a.f4119b : 0;
        long j10 = c1355a != null ? c1355a.f4121d : 0L;
        C1355a.b bVar = new C1355a.b();
        bVar.f4125a = isShowOfflineContentOnly;
        bVar.f4129e = launchMode == 1;
        if (i10 > 0 && j10 > 0) {
            bVar.f4126b = i10;
            bVar.f4128d = j10;
        }
        return new C1355a(bVar);
    }

    public MediaApiQueryCmd buildResyncQueryCmd() {
        return null;
    }

    public final void clearUpsellBanner() {
        this._upsellBannerTitle.setValue(null);
    }

    public final void consumeAutoPlay() {
        C1316J<Unit> c1316j = this.autoPlay;
        if (c1316j.f3998a.getValue() == 0) {
            return;
        }
        c1316j.f3998a.setValue(null);
        c1316j.f3999b = true;
    }

    @Override // p116F7.InterfaceC1334q
    public MediaEntity currentContainer() {
        return getData();
    }

    public final boolean dispatchContainer(InterfaceC0798d action) {
        C19981l.m26525g(action, "action");
        return this.libraryStateMachine.m2254a(action);
    }

    public Object fetchLibraryAttributesFromSource(Continuation<? super LibraryAttributes> continuation) {
        return fetchLibraryAttributesFromSource$suspendImpl(this, continuation);
    }

    public final InterfaceC4899x0<C11148b> getActionButtonState() {
        return (InterfaceC4899x0) this.actionButtonState.getValue();
    }

    public EnumC23093a getAppBarLayoutStyle() {
        return EnumC23093a.Stacked;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: getArtworkColorScheme */
    public C20587f get_artworkColorScheme() {
        return null;
    }

    public final C1316J<Unit> getAutoPlay() {
        return this.autoPlay;
    }

    public final InterfaceC19686d getClassicalHelper() {
        return this.classicalHelper;
    }

    public String getCloudId() {
        return this.cloudId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public C20587f getColorScheme() {
        return (C20587f) this.headerState.f925d.getValue();
    }

    public final InterfaceC4899x0<C0264i> getContainerState() {
        return this.libraryStateMachine.f4047i;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public T getData() {
        return this.data;
    }

    public final MutableLiveData<C11155i> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final C1355a getFilterByEntity() {
        return this.filterByEntity;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getFilteredOutItemCount() {
        return this.filteredOutItemCount;
    }

    public final InterfaceC4899x0<InterfaceC0088a> getFooterData() {
        return (InterfaceC4899x0) this.footerData.getValue();
    }

    public boolean getForceCacheReload() {
        return this.forceCacheReload;
    }

    public final C0260e getHeaderState() {
        return this.headerState;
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getItemAtPos(int pos) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity data = getData();
        if (data == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return (MediaEntity) C10075n.m14363W(pos, entities);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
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
        return (MediaEntity) C10075n.m14363W(((Number) C10083v.m14445a0(set)).intValue(), entities);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getLaunchMode() {
        return this.launchMode;
    }

    @Override // p116F7.InterfaceC1334q
    public Pair<Integer, Integer> getLibraryItemCounts() {
        return getLibraryItemCounts(getData());
    }

    public abstract Pair<Integer, Integer> getLibraryItemCounts(MediaEntity entity);

    public final PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    public final InterfaceC4899x0<C0799e> getNowPlaying() {
        return (InterfaceC4899x0) this.nowPlaying.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Long getPersistentId() {
        return this.persistentId;
    }

    public final C1012i getPlaybackHelper() {
        return this.playbackHelper;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getPreviewPlaybackItem() {
        return this.itemPreviewed;
    }

    public final InterfaceC4899x0<C0800f> getQueueCapabilityState() {
        return this.queueCapabilityState;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final AbstractC9138H<Pair<T, Set<String>>> getResult() {
        return (AbstractC9138H) this.result.getValue();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getSearchItemPos(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        return -1;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public List<MediaEntity> getSearchResultItems() {
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public final AbstractC9138H<Set<String>> getSelectedTrackIds() {
        return this.selectedItemStateLiveData;
    }

    public boolean getShouldSyncPlaylistToCloud() {
        return this.shouldSyncPlaylistToCloud;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: getSuggestedSongsImpressionData */
    public PlaylistSuggestionData getSuggestionsDataImpressions() {
        return null;
    }

    public abstract int getTrackCount(T entity, MediaEntity[] entityTracks);

    public final InterfaceC4864g<C9302W<InterfaceC0810p>> getTrackListFlow() {
        return (InterfaceC4864g) this.trackListFlow.getValue();
    }

    public final InterfaceC4899x0<Map<String, InterfaceC0815u>> getTrackStates() {
        return this.libraryStateMachine.f4044f;
    }

    public final InterfaceC4899x0<String> getUpsellBannerTitle() {
        return this.upsellBannerTitle;
    }

    public String getUrl() {
        return this.url;
    }

    @Override // p116F7.InterfaceC1334q
    public boolean hasNetworkConnection() {
        return getHasNetworkConnection();
    }

    public abstract boolean hasPlayableTracks(T entity);

    public final boolean hasValidData() {
        MediaEntity data = getData();
        String id2 = data != null ? data.getId() : null;
        return !(id2 == null || id2.length() == 0);
    }

    public final InterfaceC4899x0<Boolean> isAddMusicMode() {
        return (InterfaceC4899x0) this.isAddMusicMode.getValue();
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
        String id2 = getId();
        return ((id2 == null || id2.length() == 0) || (collectionId == null || collectionId.length() == 0) || !C19981l.m26521c(getId(), collectionId) || getData() == null) ? false : true;
    }

    public abstract /* synthetic */ Boolean isDirectlyRelatedContent(String str);

    public final InterfaceC4899x0<Boolean> isPageSettled() {
        return this.isPageSettled;
    }

    /* JADX INFO: renamed from: isPlayableOnLoad, reason: from getter */
    public boolean getIsPlayableOnLoad() {
        return this.isPlayableOnLoad;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    public final boolean isTrackBlockedOffline(String trackId) {
        C19981l.m26525g(trackId, "trackId");
        InterfaceC0815u interfaceC0815u = getTrackStates().getValue().get(trackId);
        if (interfaceC0815u instanceof InterfaceC0815u.a) {
            return ((InterfaceC0815u.a) interfaceC0815u).f2753f;
        }
        if (C19981l.m26521c(interfaceC0815u, InterfaceC0815u.b.f2754a) || interfaceC0815u == null) {
            return false;
        }
        throw new C8537n();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isUserCreatedPlaylist() {
        return false;
    }

    @Override // p116F7.InterfaceC1334q
    public int launchMode() {
        return getLaunchMode();
    }

    public abstract AbstractC9138H<T> loadDataFromRepo();

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: metricsPageRenderEvent */
    public PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    public abstract /* synthetic */ void onCollectionAddedToMediaLibrary();

    public void onContainerRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    public final void onNetworkConnectionChanged() {
        boolean hasNetworkConnection = getHasNetworkConnection();
        updateNetworkConnectionStatus();
        if (getHasNetworkConnection() == hasNetworkConnection) {
            return;
        }
        refreshHeaderAndArtwork();
        C1341x c1341x = this.libraryStateMachine;
        c1341x.getClass();
        c1341x.f4043e.m2253a(null, new C1336s(c1341x, 0));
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
        C1341x c1341x = this.libraryStateMachine;
        MediaEntity data3 = getData();
        int launchMode = getLaunchMode();
        Long persistentId = getPersistentId();
        c1341x.f4041c.getClass();
        if (launchMode == 1 && data3 != null && (libraryAttributes4 = data3.getLibraryAttributes()) != null) {
            libraryAttributes4.setInMyLibrary(true);
        }
        c1341x.f4041c.getClass();
        if (data3 != null && (libraryAttributes2 = data3.getLibraryAttributes()) != null && libraryAttributes2.getInMyLibrary() && (libraryAttributes3 = data3.getLibraryAttributes()) != null && !libraryAttributes3.getIsDownloaded() && persistentId != null && persistentId.longValue() != 0) {
            CollectionItemView collectionItemView = data3.toCollectionItemView(null, false);
            if (C12357a.m16318n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null)) {
                LibraryAttributes libraryAttributes5 = data3.getLibraryAttributes();
                if (libraryAttributes5 != null) {
                    libraryAttributes5.setActionButtonState(2);
                }
                c1341x.f4050l = true;
                C1022s c1022s = C1022s.f3256a;
                EnumC23303d enumC23303d = EnumC23303d.START;
                c1022s.getClass();
                C1022s.m1737a(data3, enumC23303d);
                c1341x.m2264k();
                Map<String, Relationship> relationships = data3.getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
                if (entities != null) {
                    for (MediaEntity mediaEntity : entities) {
                        c1341x.m2259f(mediaEntity);
                    }
                }
            }
        }
        C1021r c1021r = c1341x.f4042d;
        LibraryAttributes libraryAttributes6 = data3 != null ? data3.getLibraryAttributes() : null;
        C4059J0 c4059j0 = c1021r.f3255f;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        c1021r.f3255f = C4101g.m6221c(c1021r.f3250a, null, null, new C1020q(c1021r, libraryAttributes6, null), 3);
        c1341x.f4041c.getClass();
        c1341x.m2261h(C1010g.m1735c(data3, launchMode));
        c1341x.m2262i(data3 != null ? data3.isFavorite() : false);
        c1341x.m2258e();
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
        C19981l.m26525g(e10, "e");
    }

    public void onTracksRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    public final void onUpsellBannerClick() {
        boolean zM25779e = C19422c.m25779e();
        boolean z10 = C19418a1.m25761b() > 0;
        if (zM25779e || z10) {
            C20390b.m26863b().m26867f(new ShowStorePageEvent());
        } else {
            C20390b.m26863b().m26867f(new CommerceUIPageEventPayload("subscribe", "", "banner"));
        }
    }

    public final T peekAutoPlay() {
        T t9;
        if (!this.isPageSettled.getValue().booleanValue() || this.autoPlay.f3998a.getValue() == 0 || (t9 = (T) getData()) == null || !hasPlayableTracks(t9)) {
            return null;
        }
        return t9;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void postError(C11155i error) {
        C19981l.m26525g(error, "error");
        this.errorLiveData.postValue(error);
    }

    public final void reRegisterDownloadListener(InterfaceC0870b<InterfaceC23302c, Boolean> registerCallback) throws Throwable {
        C1341x c1341x = this.libraryStateMachine;
        if (registerCallback == null) {
            c1341x.getClass();
            return;
        }
        ConcurrentHashMap.KeySetView<InterfaceC23302c, Boolean> keySetView = c1341x.f4049k;
        keySetView.size();
        Iterator<InterfaceC23302c> it = keySetView.iterator();
        while (it.hasNext()) {
            registerCallback.mo1534a(Boolean.TRUE, it.next());
        }
    }

    public void reconcileFromResync(T fresh) {
        Relationship relationship;
        C19981l.m26525g(fresh, "fresh");
        setData(fresh);
        Map<String, Relationship> relationships = fresh.getRelationships();
        this.idsToIndex = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getIdsToIndex();
    }

    public final void recordPageResponse(MediaApiResponse response) {
        C19981l.m26525g(response, "response");
        this._isPageSettled.setValue(Boolean.valueOf(response.isCommandCompleted()));
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void refreshData() {
        this.loadTrigger.postValue(InterfaceC11228g.a.f41046a);
        publishFooter();
        publishActionButton();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void refreshState() {
        this.selectedItemStateLiveData.postValue(C10083v.m14433R0(this.selectedItemIds));
    }

    @Override // p116F7.InterfaceC1334q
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
        InterfaceC4124r0 interfaceC4124r0 = this.cloudResyncJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.cloudResyncJob = C4101g.m6221c(C9161c0.m12808a(this), this.coroutineExceptionHandler, null, new C11231j(mediaApiQueryCmdBuildResyncQueryCmd, this, null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void removeItemFromEntities(MediaEntity item, int uiIndex, boolean isPlaylistItemRemovedFromLibrary) {
        C19981l.m26525g(item, "item");
        refreshData();
    }

    public final void setAddMusicMode(boolean isAddMusicMode) {
        Boolean value;
        InterfaceC4871j0<Boolean> interfaceC4871j0 = get_isAddMusicMode();
        do {
            value = interfaceC4871j0.getValue();
            value.getClass();
        } while (!interfaceC4871j0.compareAndSet(value, Boolean.valueOf(isAddMusicMode)));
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
            relationship.setIdsToIndex(C0584G.m1150h(mediaEntityArr, null));
        }
        this.data = t9;
    }

    public final void setFilterByEntity(C1355a c1355a) {
        this.filterByEntity = c1355a;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setFilteredOutItemCount(int i10) {
        this.filteredOutItemCount = i10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setLaunchMode(int i10) {
        this.launchMode = i10;
    }

    public final void setMetricsPageRenderEvent(PageRenderEvent pageRenderEvent) {
        this.metricsPageRenderEvent = pageRenderEvent;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setOfflineBannerVisible(boolean offlineBannerVisible) {
        this.offlineBannerVisibleLiveData.postValue(Boolean.valueOf(offlineBannerVisible));
    }

    public void setPersistentId(Long l) {
        this.persistentId = l;
    }

    public void setPlayableOnLoad(boolean z10) {
        this.isPlayableOnLoad = z10;
    }

    public final void setRecommendationId(String str) {
        this.recommendationId = str;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setShouldSyncPlaylistToCloud(boolean z10) {
        this.shouldSyncPlaylistToCloud = z10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public final void startLibraryStateMachine() {
        C1341x c1341x = this.libraryStateMachine;
        C1324g c1324g = new C1324g(this, 0);
        c1341x.getClass();
        if (c1341x.f4053o) {
            return;
        }
        c1341x.f4053o = true;
        C1310D c1310d = new C1310D(c1324g, c1341x, null);
        C23408a c23408a = c1341x.f4039a;
        C4101g.m6221c(c23408a, null, null, c1310d, 3);
        C12947Q0.m16664B(new C4855b0(c1341x.f4051m, new C1311E(c1341x, null)), c23408a);
        C12947Q0.m16664B(new C4855b0(c1341x.f4042d.f3254e, new C1312F(c1341x, null)), c23408a);
    }

    public final Integer trackPositionOf(C0813s rowId) {
        C19981l.m26525g(rowId, "rowId");
        Set<Integer> itemIndexesById = getItemIndexesById(rowId.f2744a);
        if (itemIndexesById != null) {
            return (Integer) C10083v.m14443Y(itemIndexesById, rowId.f2745b);
        }
        return null;
    }

    public final List<MediaEntity> tracksOfGroup(List<C0813s> rowIds) {
        C19981l.m26525g(rowIds, "rowIds");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = rowIds.iterator();
        while (it.hasNext()) {
            Integer numTrackPositionOf = trackPositionOf((C0813s) it.next());
            MediaEntity itemAtPos = numTrackPositionOf != null ? getItemAtPos(numTrackPositionOf.intValue()) : null;
            if (itemAtPos != null) {
                arrayList.add(itemAtPos);
            }
        }
        return arrayList;
    }

    public abstract InterfaceC0088a transformToFooter(T entity);

    public abstract InterfaceC0259d transformToHeaderMetadata(T entity);

    public abstract List<C0802h> transformToTrackList(T entity);

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateItemAtPosition(MediaEntity item, int pos) {
        refreshData();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean updateItemInViewModel(MediaEntity newItem) {
        refreshData();
        return true;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateItemInViewModelWhenRemovedFromLibrary(MediaEntity item, int uiIndex) {
        refreshData();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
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
        C1355a c1355a = arguments != null ? (C1355a) C22901b.m29227a(arguments, "intent_key_filter_by_entity", C1355a.class) : null;
        if (j10 == 0) {
            string = UtilsKt.m15595d(string2, string);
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
        this.filterByEntity = c1355a;
        C1316J<Unit> c1316j = this.autoPlay;
        Unit unit = Unit.f64582a;
        if (!z13) {
            unit = null;
        }
        if (!c1316j.f3999b) {
            c1316j.f3998a.setValue(unit);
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public C11148b getActionButtonState(MediaEntity collection) {
        C0264i value = getContainerState().getValue();
        InterfaceC0263h interfaceC0263h = value.f943c;
        if (interfaceC0263h == null) {
            interfaceC0263h = value.f942b;
        }
        return actionButtonFor(interfaceC0263h);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void reloadData(boolean forceCatalogQuery) {
        this.loadTrigger.postValue(InterfaceC11228g.b.f41047a);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isCurrentCollection(long collectionPid) {
        Long persistentId;
        Long persistentId2 = getPersistentId();
        return (persistentId2 == null || persistentId2.longValue() != 0) && (persistentId = getPersistentId()) != null && persistentId.longValue() == collectionPid && getData() != null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void invalidateOptionsMenu() {
    }

    public void onContainerDownloadsSettled() {
    }

    public void onContainerOfflineRemoved() {
    }

    public void playInAddMusicMode() {
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateCollectionPageExtraSection() {
    }

    public /* bridge */ /* synthetic */ void onContainerFavoriteUpdated(int i10) {
    }
}

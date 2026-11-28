package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p1000zh.AbstractC25927m;
import p118F9.C1355a;
import p118F9.C1369o;
import p201J9.InterfaceC2854a;
import p259M6.C3650c;
import p259M6.C3651d;
import p280N6.C3918f;
import p280N6.C3922j;
import p280N6.InterfaceC3919g;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p457W.C7340n;
import p467W9.C7430b;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19403T0;
import p712ja.C19422c;
import p763m7.C20584c;
import p763m7.C20587f;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010#\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ÿ\u00012\u00020\u00012\u00020\u0002:\u0002\u0080\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0010J\u0017\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u0010J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0*¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u001b¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010:\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\b:\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016¢\u0006\u0004\bD\u0010EJ\u001b\u0010G\u001a\u0004\u0018\u00010\u00192\b\u0010F\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010I2\b\u0010F\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\bJ\u0010KJ\"\u0010L\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bL\u0010MJ!\u0010N\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bN\u0010!J!\u0010O\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016¢\u0006\u0004\bO\u0010!J!\u0010P\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016¢\u0006\u0004\bP\u0010!J\u0019\u0010R\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u000eH\u0016¢\u0006\u0004\bT\u0010\u0010J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010\u0014J\u0017\u0010X\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u0019H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010ZH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\u0011¢\u0006\u0004\b_\u0010^J\u000f\u0010`\u001a\u00020\u000eH\u0016¢\u0006\u0004\b`\u0010\u0010J\r\u0010a\u001a\u00020\u0011¢\u0006\u0004\ba\u0010^J\u0011\u0010b\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u000eH\u0016¢\u0006\u0004\bj\u0010\u0010J\u0011\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u000eH\u0016¢\u0006\u0004\bn\u0010\u0010J\u0019\u0010p\u001a\u0004\u0018\u00010\u00112\u0006\u0010o\u001a\u000200H\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u00020s2\b\u0010r\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u000eH\u0014¢\u0006\u0004\bv\u0010\u0010J\u000f\u0010w\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010^J\u0010\u0010x\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u000eH\u0002¢\u0006\u0004\bz\u0010\u0010J\u000f\u0010{\u001a\u00020\u000eH\u0002¢\u0006\u0004\b{\u0010\u0010J\u0019\u0010}\u001a\u00020\u000e2\b\u0010|\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b}\u0010eR(\u0010~\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\u0084\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0084\u0001\u0010^\"\u0005\b\u0086\u0001\u0010\u0014R(\u0010F\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0004\bF\u0010\u007f\u001a\u0006\b\u0087\u0001\u0010\u0081\u0001\"\u0006\b\u0088\u0001\u0010\u0083\u0001R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010@8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u008f\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u008f\u0001\u0010\u007f\u001a\u0006\b\u0090\u0001\u0010\u0081\u0001\"\u0006\b\u0091\u0001\u0010\u0083\u0001R*\u0010\u0092\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u0092\u0001\u0010\u007f\u001a\u0006\b\u0093\u0001\u0010\u0081\u0001\"\u0006\b\u0094\u0001\u0010\u0083\u0001R0\u0010\u0095\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u0012\u0005\b\u009b\u0001\u0010\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010\u009c\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u009c\u0001\u0010\u0085\u0001\u001a\u0005\b\u009d\u0001\u0010^\"\u0005\b\u009e\u0001\u0010\u0014R&\u0010 \u0001\u001a\t\u0012\u0004\u0012\u0002000\u009f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R'\u0010¤\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¤\u0001\u0010\u0085\u0001\u001a\u0005\b¤\u0001\u0010^\"\u0005\b¥\u0001\u0010\u0014R*\u0010¦\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b¦\u0001\u0010\u007f\u001a\u0006\b§\u0001\u0010\u0081\u0001\"\u0006\b¨\u0001\u0010\u0083\u0001R'\u0010©\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b©\u0001\u0010\u0085\u0001\u001a\u0005\b©\u0001\u0010^\"\u0005\bª\u0001\u0010\u0014R'\u0010«\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b«\u0001\u0010\u0085\u0001\u001a\u0005\b¬\u0001\u0010^\"\u0005\b\u00ad\u0001\u0010\u0014R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R)\u0010±\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010\u0096\u0001\u001a\u0006\b²\u0001\u0010\u0098\u0001\"\u0006\b³\u0001\u0010\u009a\u0001R'\u0010´\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b´\u0001\u0010\u0085\u0001\u001a\u0005\b´\u0001\u0010^\"\u0005\bµ\u0001\u0010\u0014R'\u0010¶\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010\u0085\u0001\u001a\u0005\b¶\u0001\u0010^\"\u0005\b·\u0001\u0010\u0014R\u001d\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001d\u0010º\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010¹\u0001R\u001d\u0010»\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¹\u0001R\u001d\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010¹\u0001R$\u0010¾\u0001\u001a\u000f\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R8\u0010Â\u0001\u001a\u0005\u0018\u00010À\u00012\n\u0010Á\u0001\u001a\u0005\u0018\u00010À\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R!\u0010É\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010À\u00010È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R$\u0010Ë\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010À\u00010*8\u0006¢\u0006\u000f\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0005\bÍ\u0001\u0010,R,\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R?\u0010Ö\u0001\u001a\u0018\u0012\u0004\u0012\u000200\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001b0\u009f\u0001\u0018\u00010Õ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÖ\u0001\u0010¿\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\"\u0010Û\u0001R#\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020<0È\u00018\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010Ê\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R0\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110È\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010Ê\u0001\u001a\u0006\bà\u0001\u0010Þ\u0001\"\u0006\bá\u0001\u0010â\u0001R#\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110È\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010Ê\u0001\u001a\u0006\bä\u0001\u0010Þ\u0001R#\u0010å\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110È\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010Ê\u0001\u001a\u0006\bæ\u0001\u0010Þ\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001c\u0010ê\u0001\u001a\u0005\u0018\u00010é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010ë\u0001R'\u0010î\u0001\u001a\u0012\u0012\r\u0012\u000b í\u0001*\u0004\u0018\u00010\u00110\u00110È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010Ê\u0001R$\u0010ï\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002000I0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010Ê\u0001R)\u0010ð\u0001\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0005\bò\u0001\u0010c\"\u0005\bó\u0001\u0010eR7\u0010õ\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0007\u0012\u0005\u0018\u00010À\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002000I0ô\u00010*8\u0006¢\u0006\u000f\n\u0006\bõ\u0001\u0010Ì\u0001\u001a\u0005\bö\u0001\u0010,R*\u0010÷\u0001\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b÷\u0001\u0010\u007f\u001a\u0006\bø\u0001\u0010\u0081\u0001\"\u0006\bù\u0001\u0010\u0083\u0001R\u0019\u0010ü\u0001\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010û\u0001R\u0019\u0010þ\u0001\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\b\u001a\u0006\bý\u0001\u0010û\u0001¨\u0006\u0081\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "refreshData", "()V", "", "forceCatalogQuery", "reloadData", "(Z)V", "Lm7/f;", "scheme", "updateColorScheme", "(Lm7/f;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "", "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "refreshState", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "loadAlbumData", "Landroidx/lifecycle/H;", "loadAlbumBySong", "()Landroidx/lifecycle/H;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "", "storeId", "playbackState", "updatePlaybackItemState", "(Ljava/lang/String;I)Z", "Lcom/apple/android/medialibrary/library/MediaLibrary$f;", "likeState", "updateLikeState", "(Lcom/apple/android/medialibrary/library/MediaLibrary$f;)V", "collectionId", "isCurrentCollection", "(Ljava/lang/String;)Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "", "collectionPid", "(J)Z", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemInViewModelWhenRemovedFromLibrary", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "newItem", "updateItemInViewModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "invalidateOptionsMenu", "offlineBannerVisible", "setOfflineBannerVisible", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getSearchResultItems", "()Ljava/util/List;", "isUserCreatedPlaylist", "()Z", "isExplicitAlbum", "reloadFromCloudServiceEvent", "hasValidAlbumData", "getPreviewPlaybackItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "updatePreviewPlaybackItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "onCollectionAddedToMediaLibrary", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "onCleared", "isAutomaticPlayAlbum", "loadDataFromRepo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitResponse", "onPageDataSourceInitiated", "contentItem", "isDownloadingCollection", "upsellBannerTitle", "Ljava/lang/String;", "getUpsellBannerTitle", "()Ljava/lang/String;", "setUpsellBannerTitle", "(Ljava/lang/String;)V", "isAddMusicMode", "Z", "setAddMusicMode", "getId", "setId", "persistentId", "Ljava/lang/Long;", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "url", "getUrl", "setUrl", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "forceCacheReload", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "LF9/a;", "filterByEntity", "LF9/a;", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "isContainerSelected", "setContainerSelected", "isAutomaticPlay", "setAutomaticPlay", "views", "Ljava/util/List;", "viewsAddedToMusic", "viewsAMF", "viewsDirectlyRelatedContent", "", "extraMap", "Ljava/util/Map;", "Lcom/apple/android/music/mediaapi/models/Album;", "value", "data", "Lcom/apple/android/music/mediaapi/models/Album;", "getData", "()Lcom/apple/android/music/mediaapi/models/Album;", "setData", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "Landroidx/lifecycle/MutableLiveData;", "albumLiveData", "Landroidx/lifecycle/MutableLiveData;", "observableAlbum", "Landroidx/lifecycle/H;", "getObservableAlbum", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "", "idsToIndex", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "errorLiveData", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "invalidateOptionsMenuLiveData", "getInvalidateOptionsMenuLiveData", "setInvalidateOptionsMenuLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "offlineBannerVisibleLiveData", "getOfflineBannerVisibleLiveData", "saveRecyclerViewStatusLiveData", "getSaveRecyclerViewStatusLiveData", "_artworkColorScheme", "Lm7/f;", "LNj/r0;", "populateLibraryArtwork", "LNj/r0;", "loadAlbumJob", "kotlin.jvm.PlatformType", "reloadTrigger", "selectedItemSateLiveData", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "setItemPreviewed", "Lkotlin/Pair;", "result", "getResult", "playbackStoreId", "getPlaybackStoreId", "setPlaybackStoreId", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "getColorScheme", "colorScheme", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AlbumViewModel extends BaseViewModel implements InterfaceC11153g {
    public static final int $stable = 8;
    private static final String TAG = "AlbumViewModel";
    private C20587f _artworkColorScheme;
    private final MutableLiveData<Album> albumLiveData;
    private String cloudId;
    private Album data;
    private final MutableLiveData<C11155i> errorLiveData;
    private final Map<String, String> extraMap;
    private C1355a filterByEntity;
    private int filteredOutItemCount;
    private boolean forceCacheReload;
    private String highlightedTrackId;
    private String id;
    private Map<String, ? extends Set<Integer>> idsToIndex;
    private MutableLiveData<Boolean> invalidateOptionsMenuLiveData;
    private boolean isAddMusicMode;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private boolean isPlayableOnLoad;
    private boolean isShowOfflineContentOnly;
    private MediaEntity itemPreviewed;
    private int launchMode;
    private InterfaceC4124r0 loadAlbumJob;
    private PageRenderEvent metricsPageRenderEvent;
    private final AbstractC9138H<Album> observableAlbum;
    private final MutableLiveData<Boolean> offlineBannerVisibleLiveData;
    private MediaApiResponse pageResponse;
    private Long persistentId;
    private String playbackStoreId;
    private InterfaceC4124r0 populateLibraryArtwork;
    private final MutableLiveData<Boolean> reloadTrigger;
    private final AbstractC9138H<Pair<Album, Set<String>>> result;
    private final MutableLiveData<Boolean> saveRecyclerViewStatusLiveData;
    private final Set<String> selectedItemIds;
    private final MutableLiveData<Set<String>> selectedItemSateLiveData;
    private boolean shouldSyncPlaylistToCloud;
    private String upsellBannerTitle;
    private String url;
    private final List<String> views;
    private final List<String> viewsAMF;
    private final List<String> viewsAddedToMusic;
    private final List<String> viewsDirectlyRelatedContent;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$loadAlbumData$1", m24904f = "AlbumViewModel.kt", m24905l = {C13449BR.isGreyedOut}, m24906m = "invokeSuspend")
    public static final class C11057b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40554a;

        public C11057b(Continuation<? super C11057b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumViewModel.this.new C11057b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11057b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40554a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f40554a = 1;
                if (AlbumViewModel.this.loadDataFromRepo(this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel", m24904f = "AlbumViewModel.kt", m24905l = {C13449BR.isUberHeader, 318}, m24906m = "loadDataFromRepo")
    public static final class C11058c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AlbumViewModel f40556a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40557b;

        /* JADX INFO: renamed from: d */
        public int f40559d;

        public C11058c(Continuation<? super C11058c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40557b = obj;
            this.f40559d |= Integer.MIN_VALUE;
            return AlbumViewModel.this.loadDataFromRepo(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11059d<T> implements InterfaceC4866h {
        public C11059d() {
        }

        /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:67:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:79:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:85:0x0100  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v23 */
        /* JADX WARN: Type inference failed for: r1v2, types: [bi.x] */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            ?? arrayList;
            Attributes attributes;
            Boolean hasExtendedUrls;
            MediaLibrary mediaLibraryM15114d0;
            LibraryAttributes libraryAttributes;
            MediaEntity[] trackEntities;
            LibraryAttributes libraryAttributes2;
            ItemLibraryAttributes itemLibraryAttributes;
            boolean isAvailable;
            Attributes attributes2;
            boolean zContainsKey;
            Attributes attributes3;
            PlayParams playParams;
            boolean z10;
            Map<String, Offer> offers;
            Relationship relationship;
            Boolean fromCache;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused = AlbumViewModel.TAG;
            Objects.toString(mediaApiResponse);
            AlbumViewModel albumViewModel = AlbumViewModel.this;
            if (mediaApiResponse != null) {
                albumViewModel.setPageResponse(mediaApiResponse);
            }
            MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
            if (data == null || data.length == 0) {
                if (albumViewModel.getData() == null) {
                    albumViewModel.getErrorLiveData().postValue(new C11155i(EnumC11154h.GENERIC_ERROR_WITH_RETRY));
                    albumViewModel.setData(new Album());
                } else {
                    C4060K.m6151c(Log.w(AlbumViewModel.TAG, "MediaApi response is null or empty. Displaying previously cached album data instead.", new Throwable().fillInStackTrace()));
                }
                albumViewModel.submitResponse();
            } else {
                PageRenderEvent pageRenderEvent = albumViewModel.metricsPageRenderEvent;
                boolean zBooleanValue = false;
                if (pageRenderEvent != null) {
                    pageRenderEvent.setPrimaryDataResponseCached((mediaApiResponse == null || (fromCache = mediaApiResponse.getFromCache()) == null) ? false : fromCache.booleanValue());
                }
                MediaEntity mediaEntity = data[0];
                albumViewModel.setData(mediaEntity instanceof Album ? (Album) mediaEntity : null);
                Map<String, Relationship> relationships = data[0].getRelationships();
                albumViewModel.setIdsToIndex((relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getIdsToIndex());
                if (albumViewModel.getUrl() == null) {
                    Album data2 = albumViewModel.getData();
                    albumViewModel.setUrl(data2 != null ? data2.getUrl() : null);
                }
                Album data3 = albumViewModel.getData();
                if (data3 == null || (libraryAttributes = data3.getLibraryAttributes()) == null || !libraryAttributes.getInMyLibrary()) {
                    arrayList = C10085x.f36819a;
                } else {
                    Album data4 = albumViewModel.getData();
                    if (data4 == null || (trackEntities = data4.getTrackEntities()) == null) {
                        arrayList = 0;
                    } else {
                        arrayList = new ArrayList();
                        for (MediaEntity mediaEntity2 : trackEntities) {
                            C19981l.m26525g(mediaEntity2, "<this>");
                            Attributes attributes4 = mediaEntity2.getAttributes();
                            if ((attributes4 != null ? attributes4.getOffers() : null) != null) {
                                libraryAttributes2 = mediaEntity2.getLibraryAttributes();
                                if (libraryAttributes2 instanceof ItemLibraryAttributes) {
                                    itemLibraryAttributes = (ItemLibraryAttributes) libraryAttributes2;
                                } else {
                                    itemLibraryAttributes = null;
                                }
                                if (itemLibraryAttributes != null) {
                                    isAvailable = itemLibraryAttributes.getIsAvailable();
                                } else {
                                    isAvailable = false;
                                }
                                attributes2 = mediaEntity2.getAttributes();
                                if (attributes2 != null || (offers = attributes2.getOffers()) == null) {
                                    zContainsKey = false;
                                } else {
                                    zContainsKey = offers.containsKey(OfferKt.SUBSCRIPTION_OFFER);
                                }
                                attributes3 = mediaEntity2.getAttributes();
                                if (attributes3 != null) {
                                    playParams = attributes3.getPlayParams();
                                } else {
                                    playParams = null;
                                }
                                if (playParams != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if ((zContainsKey && !z10) || isAvailable) {
                                    mediaEntity2 = null;
                                }
                            } else {
                                Attributes attributes5 = mediaEntity2.getAttributes();
                                if ((attributes5 != null ? attributes5.getPlayParams() : null) == null) {
                                    mediaEntity2 = null;
                                } else {
                                    libraryAttributes2 = mediaEntity2.getLibraryAttributes();
                                    if (libraryAttributes2 instanceof ItemLibraryAttributes) {
                                        itemLibraryAttributes = (ItemLibraryAttributes) libraryAttributes2;
                                    } else {
                                        itemLibraryAttributes = null;
                                    }
                                    if (itemLibraryAttributes != null) {
                                        isAvailable = itemLibraryAttributes.getIsAvailable();
                                    } else {
                                        isAvailable = false;
                                    }
                                    attributes2 = mediaEntity2.getAttributes();
                                    if (attributes2 != null) {
                                        zContainsKey = false;
                                    } else {
                                        zContainsKey = false;
                                    }
                                    attributes3 = mediaEntity2.getAttributes();
                                    if (attributes3 != null) {
                                        playParams = attributes3.getPlayParams();
                                    } else {
                                        playParams = null;
                                    }
                                    if (playParams != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (zContainsKey) {
                                        mediaEntity2 = null;
                                    } else {
                                        mediaEntity2 = null;
                                    }
                                }
                            }
                            if (mediaEntity2 != null) {
                                arrayList.add(mediaEntity2);
                            }
                        }
                    }
                }
                if (arrayList != 0 && (!((Collection) arrayList).isEmpty()) && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                    C4101g.m6221c(C9161c0.m12808a(albumViewModel), null, null, new C11151e(arrayList, albumViewModel, null), 3);
                }
                PageRenderEvent pageRenderEvent2 = albumViewModel.metricsPageRenderEvent;
                if (pageRenderEvent2 != null) {
                    pageRenderEvent2.setPrimaryDataParseEndTime(System.currentTimeMillis());
                }
                albumViewModel.onPageDataSourceInitiated();
                Album data5 = albumViewModel.getData();
                if (data5 != null && (attributes = data5.getAttributes()) != null && (hasExtendedUrls = attributes.getHasExtendedUrls()) != null) {
                    zBooleanValue = hasExtendedUrls.booleanValue();
                }
                if (zBooleanValue && albumViewModel.getData() != null) {
                    FastPlaybackCache fastPlaybackCache = C7430b.f25161a;
                    C23408a c23408aM12808a = C9161c0.m12808a(albumViewModel);
                    Album data6 = albumViewModel.getData();
                    C19981l.m26522d(data6);
                    C7430b.m9877b(c23408aM12808a, data6);
                }
                albumViewModel.submitResponse();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel", m24904f = "AlbumViewModel.kt", m24905l = {509}, m24906m = "onTrackAddedToLibrary")
    public static final class C11060e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public MediaEntity f40561a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40562b;

        /* JADX INFO: renamed from: d */
        public int f40564d;

        public C11060e(Continuation<? super C11060e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40562b = obj;
            this.f40564d |= Integer.MIN_VALUE;
            return AlbumViewModel.this.onTrackAddedToLibrary(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11061f extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AlbumViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$submitResponse$2", m24904f = "AlbumViewModel.kt", m24905l = {C13449BR.softKeyboardHeight}, m24906m = "invokeSuspend")
    public static final class C11062g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40565a;

        public C11062g(Continuation<? super C11062g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumViewModel.this.new C11062g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11062g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40565a;
            AlbumViewModel albumViewModel = AlbumViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    String unused = AlbumViewModel.TAG;
                    Album data = albumViewModel.getData();
                    this.f40565a = 1;
                    if (albumViewModel.fetchLibraryArtworksIfNeeded(data, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = AlbumViewModel.TAG;
            }
            String unused4 = AlbumViewModel.TAG;
            albumViewModel.getIsCatalogSubmitted().get();
            if (albumViewModel.getIsCatalogSubmitted().get()) {
                C4060K.m6151c(Log.d(AlbumViewModel.TAG, "submitResponse()() Ignoring library album response. Catalog album already submitted.}"));
            } else {
                String unused5 = AlbumViewModel.TAG;
                C15564i c15564i = C15564i.f52666a;
                AbstractC9138H<Pair<Album, Set<String>>> result = albumViewModel.getResult();
                Album data2 = albumViewModel.getData();
                Object obj2 = (Set) albumViewModel.selectedItemSateLiveData.getValue();
                if (obj2 == null) {
                    obj2 = C10087z.f36821a;
                }
                Pair pair = new Pair(data2, obj2);
                c15564i.getClass();
                C15564i.m19413B(result, pair);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.persistentId = 0L;
        this.selectedItemIds = new LinkedHashSet();
        this.views = C10076o.m14390t("appears-on", "you-might-also-like", "more-by-artist", "other-versions", "related-videos", "video-extras", "audio-extras");
        this.viewsAddedToMusic = C0354c.m568l("other-versions");
        this.viewsAMF = C10076o.m14390t("appears-on", "you-might-also-like", "more-by-artist", "friends-who-listened", "other-versions", "related-videos", "video-extras", "audio-extras");
        this.viewsDirectlyRelatedContent = C10076o.m14390t("other-versions", "friends-who-listened", "related-videos");
        this.extraMap = C10056H.m14325t(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, C10083v.m14454j0(C10076o.m14390t("extendedAssetUrls", "popularity", "offers", "editorialArtwork", "editorialVideo", "pushNotificationChannelId"), ",", null, null, null, 62)), new Pair("include", C10083v.m14454j0(C10076o.m14390t(Relationship.RECORD_LABEL_RELATIONSHIP_KEY, Relationship.WORKS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[works]", "tracks"));
        MutableLiveData<Album> mutableLiveData = new MutableLiveData<>();
        this.albumLiveData = mutableLiveData;
        this.observableAlbum = mutableLiveData;
        this.metricsPageRenderEvent = pageRenderEvent;
        this.errorLiveData = new MutableLiveData<>();
        this.invalidateOptionsMenuLiveData = new MutableLiveData<>();
        this.offlineBannerVisibleLiveData = new MutableLiveData<>();
        this.saveRecyclerViewStatusLiveData = new MutableLiveData<>();
        setId(UtilsKt.m15595d(getUrl(), getId()));
        this.reloadTrigger = new MutableLiveData<>(Boolean.TRUE);
        this.selectedItemSateLiveData = new MutableLiveData<>(getSelectedItemIds());
        this.result = new MutableLiveData();
    }

    private final boolean isAutomaticPlayAlbum() {
        String queryParameter;
        String url = getUrl();
        return (url == null || url.length() == 0 || (queryParameter = Uri.parse(getUrl()).getQueryParameter("autoplay")) == null || !queryParameter.equalsIgnoreCase("true")) ? false : true;
    }

    private final void isDownloadingCollection(MediaEntity contentItem) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadAlbumBySong$lambda$2(AlbumViewModel albumViewModel, MediaApiResponse mediaApiResponse) {
        MediaEntity[] data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            if (!(data.length == 0)) {
                MediaEntity mediaEntity = (MediaEntity) C10075n.m14359S(data);
                MediaEntity mediaEntity2 = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.ALBUMS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : entities[0];
                albumViewModel.setId(mediaEntity2 != null ? mediaEntity2.getId() : null);
                albumViewModel.setUrl(mediaEntity2 != null ? mediaEntity2.getUrl() : null);
            }
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0140  */
    /* JADX WARN: Code duplicated, block: B:45:0x0183  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r13 == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01ad, code lost:
    
        if (r13.collect(r2, r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadDataFromRepo(Continuation<? super Unit> continuation) {
        C11058c c11058c;
        Album album;
        Long persistentId;
        MediaApiQueryCmd.Builder builderWithUrlQueryParams;
        C3918f.a aVar;
        PageRenderEvent pageRenderEvent;
        C3651d c3651dM2306c;
        if (continuation instanceof C11058c) {
            c11058c = (C11058c) continuation;
            int i10 = c11058c.f40559d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11058c.f40559d = i10 - Integer.MIN_VALUE;
            } else {
                c11058c = new C11058c(continuation);
            }
        } else {
            c11058c = new C11058c(continuation);
        }
        Object objM25719g = c11058c.f40557b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11058c.f40559d;
        if (i11 != 0) {
            if (i11 == 1) {
                this = c11058c.f40556a;
                C8541r.m11034b(objM25719g);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25719g);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(objM25719g);
        if (this.isAddMusicMode) {
            this.extraMap.put("views", C10083v.m14454j0(this.viewsAddedToMusic, ",", null, null, null, 62));
            album = new Album();
            album.setId(this.getId());
            persistentId = this.getPersistentId();
            if (persistentId != null) {
                album.setPersistentId(persistentId.longValue());
            }
            album.setType(Type.ALBUMS.getType());
            builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(album).withUrlQueryParams(this.extraMap);
            aVar = new C3918f.a();
            aVar.f13343b = new C3922j(500);
            if (this.getLaunchMode() == 1 || this.isAddMusicMode) {
                aVar.f13347f = false;
                builderWithUrlQueryParams.withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C10060L.m14334q(new Integer(1), new Integer(2))).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)})).withQueryResults(true);
            } else {
                if (this.getIsShowOfflineContentOnly()) {
                    aVar.f13344c = InterfaceC3919g.a.Downloaded;
                }
                C1355a c1355a = this.filterByEntity;
                if (c1355a != null && (c3651dM2306c = C1369o.m2306c(c1355a)) != null) {
                    List listSingletonList = Collections.singletonList(c3651dM2306c);
                    C19981l.m26524f(listSingletonList, "singletonList(...)");
                    aVar.f13324q = new C3650c(listSingletonList);
                }
                builderWithUrlQueryParams.withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C10060L.m14334q(new Integer(2), new Integer(1))).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(8)})).withQueryResults(true);
            }
            pageRenderEvent = this.metricsPageRenderEvent;
            if (pageRenderEvent != null) {
                pageRenderEvent.setPrimaryDataRequestStartTime(System.currentTimeMillis());
            }
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            this.getIsCatalogSubmitted().set(false);
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = companion.queryEntityWithFlow(builderWithUrlQueryParams.build());
            C11059d c11059d = this.new C11059d();
            c11058c.f40556a = null;
            c11058c.f40559d = 2;
        } else {
            c11058c.f40556a = this;
            c11058c.f40559d = 1;
            objM25719g = C19403T0.m25719g(c11058c);
        }
        return enumC18475a;
        if (((Boolean) objM25719g).booleanValue()) {
            this.extraMap.put("views", C10083v.m14454j0(this.viewsAMF, ",", null, null, null, 62));
        } else {
            this.extraMap.put("views", C10083v.m14454j0(this.views, ",", null, null, null, 62));
        }
        album = new Album();
        album.setId(this.getId());
        persistentId = this.getPersistentId();
        if (persistentId != null) {
            album.setPersistentId(persistentId.longValue());
        }
        album.setType(Type.ALBUMS.getType());
        builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(album).withUrlQueryParams(this.extraMap);
        aVar = new C3918f.a();
        aVar.f13343b = new C3922j(500);
        if (this.getLaunchMode() == 1) {
            aVar.f13347f = false;
            builderWithUrlQueryParams.withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C10060L.m14334q(new Integer(1), new Integer(2))).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)})).withQueryResults(true);
        } else {
            aVar.f13347f = false;
            builderWithUrlQueryParams.withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C10060L.m14334q(new Integer(1), new Integer(2))).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)})).withQueryResults(true);
        }
        pageRenderEvent = this.metricsPageRenderEvent;
        if (pageRenderEvent != null) {
            pageRenderEvent.setPrimaryDataRequestStartTime(System.currentTimeMillis());
        }
        MediaApiRepository companion2 = MediaApiRepositoryHolder.INSTANCE.getInstance();
        this.getIsCatalogSubmitted().set(false);
        InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow2 = companion2.queryEntityWithFlow(builderWithUrlQueryParams.build());
        C11059d c11059d2 = this.new C11059d();
        c11058c.f40556a = null;
        c11058c.f40559d = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPageDataSourceInitiated() {
        Album data = getData();
        setPersistentId(data != null ? data.getPersistentId() : null);
        this.playbackStoreId = getCurrentPlaybackId();
        isDownloadingCollection(getData());
        updatePlaybackItemState(this.playbackStoreId, getCurrentPlaybackState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitResponse() {
        MediaApiResponse mediaApiResponse = this.pageResponse;
        boolean zIsCommandCompleted = mediaApiResponse != null ? mediaApiResponse.isCommandCompleted() : false;
        Objects.toString(getData());
        if ((getData() instanceof LibraryAlbum) && !zIsCommandCompleted) {
            InterfaceC4124r0 interfaceC4124r0 = this.populateLibraryArtwork;
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            this.populateLibraryArtwork = C4101g.m6221c(C9161c0.m12808a(this), new C11061f(InterfaceC4046D.a.f13735a), null, new C11062g(null), 2);
            return;
        }
        getIsCatalogSubmitted().set(true);
        C15564i c15564i = C15564i.f52666a;
        AbstractC9138H<Pair<Album, Set<String>>> abstractC9138H = this.result;
        Album data = getData();
        Set<String> value = this.selectedItemSateLiveData.getValue();
        if (value == null) {
            value = C10087z.f36821a;
        }
        Pair pair = new Pair(data, value);
        c15564i.getClass();
        C15564i.m19413B(abstractC9138H, pair);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void addItemToEntities(MediaEntity item, int uiIndex) {
        C19981l.m26525g(item, "item");
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public C11148b getActionButtonState(MediaEntity collection) {
        C11148b c11148b;
        Integer trackCount;
        if (getIsShowOfflineContentOnly()) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, false, false);
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, true, true);
        }
        if (collection == null && (collection = getData()) == null) {
            return new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, false, true);
        }
        LibraryAttributes libraryAttributes = collection.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        LibraryAttributes libraryAttributes2 = collection.getLibraryAttributes();
        boolean z10 = libraryAttributes2 != null && libraryAttributes2.getActionButtonState() == 2;
        if (albumLibraryAttributes != null) {
            albumLibraryAttributes.getIsDownloaded();
        }
        int downloadedItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getDownloadedItemCount() : 0;
        Attributes attributes = collection.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        LibraryAttributes libraryAttributes3 = collection.getLibraryAttributes();
        if (libraryAttributes3 != null) {
            libraryAttributes3.getInMyLibrary();
        }
        LibraryAttributes libraryAttributes4 = collection.getLibraryAttributes();
        boolean z11 = libraryAttributes4 != null && libraryAttributes4.getActionButtonState() == 4;
        boolean z12 = (libraryItemCount > 0 && downloadedItemCount > 0 && libraryItemCount == downloadedItemCount && getLaunchMode() == 1 && libraryItemCount < iIntValue) || getIsShowOfflineContentOnly();
        boolean z13 = downloadedItemCount > 0 && downloadedItemCount == iIntValue && libraryItemCount == iIntValue;
        boolean z14 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount < iIntValue && getLaunchMode() == 1;
        boolean z15 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount == iIntValue;
        if (z13 || (z12 && getLaunchMode() == 1)) {
            c11148b = new C11148b(EnumC11147a.DOWNLOADED, R.string.ax_album_downloaded_album_content_description, true, true);
        } else if (z10) {
            c11148b = new C11148b(EnumC11147a.DOWNLOADING, R.string.ax_album_download_album_content_description, true, true);
        } else if (z14 || z15) {
            c11148b = new C11148b(EnumC11147a.DOWNLOAD, R.string.ax_album_download_album_content_description, true, true);
        } else {
            c11148b = z11 ? new C11148b(EnumC11147a.LOADING, R.string.ax_album_add_to_library_content_description, false, true) : new C11148b(EnumC11147a.ADD, R.string.ax_album_add_to_library_content_description, true, true);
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public int getFilteredOutItemCount() {
        return this.filteredOutItemCount;
    }

    public boolean getForceCacheReload() {
        return this.forceCacheReload;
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

    public final MutableLiveData<Boolean> getInvalidateOptionsMenuLiveData() {
        return this.invalidateOptionsMenuLiveData;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getItemAtPos(int pos) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Album data = getData();
        if (data == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return entities[pos];
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getItemById(String id2) {
        Map<String, ? extends Set<Integer>> map;
        Set<Integer> set;
        Album data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (id2 == null || getData() == null || (map = this.idsToIndex) == null || (set = map.get(id2)) == null || set.isEmpty() || (data = getData()) == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return entities[((Number) C10083v.m14445a0(set)).intValue()];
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

    public final AbstractC9138H<Album> getObservableAlbum() {
        return this.observableAlbum;
    }

    public final MutableLiveData<Boolean> getOfflineBannerVisibleLiveData() {
        return this.offlineBannerVisibleLiveData;
    }

    public final MediaApiResponse getPageResponse() {
        return this.pageResponse;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Long getPersistentId() {
        return this.persistentId;
    }

    public final String getPlaybackStoreId() {
        return this.playbackStoreId;
    }

    public final InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public MediaEntity getPreviewPlaybackItem() {
        return this.itemPreviewed;
    }

    public final AbstractC9138H<Pair<Album, Set<String>>> getResult() {
        return this.result;
    }

    public final MutableLiveData<Boolean> getSaveRecyclerViewStatusLiveData() {
        return this.saveRecyclerViewStatusLiveData;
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
    public Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public boolean getShouldSyncPlaylistToCloud() {
        return this.shouldSyncPlaylistToCloud;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: getSuggestedSongsImpressionData */
    public PlaylistSuggestionData getSuggestionsDataImpressions() {
        return null;
    }

    public final String getUpsellBannerTitle() {
        return this.upsellBannerTitle;
    }

    public String getUrl() {
        return this.url;
    }

    public final boolean hasValidAlbumData() {
        Album data = getData();
        String id2 = data != null ? data.getId() : null;
        return !(id2 == null || id2.length() == 0);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void invalidateOptionsMenu() {
        this.invalidateOptionsMenuLiveData.postValue(Boolean.TRUE);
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
        String id2 = getId();
        return ((id2 == null || id2.length() == 0) || (collectionId == null || collectionId.length() == 0) || !C19981l.m26521c(getId(), collectionId) || getData() == null) ? false : true;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Boolean isDirectlyRelatedContent(String viewKey) {
        C19981l.m26525g(viewKey, "viewKey");
        if (this.isAddMusicMode) {
            return null;
        }
        if (this.viewsDirectlyRelatedContent.contains(viewKey)) {
            return Boolean.TRUE;
        }
        if (this.viewsAMF.contains(viewKey)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final boolean isExplicitAlbum() {
        Album data = getData();
        return data != null && data.isExplicit();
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isUserCreatedPlaylist() {
        return false;
    }

    public final AbstractC9138H<Unit> loadAlbumBySong() {
        Song song = new Song();
        song.setId(getHighlightedTrackId());
        song.setType(Type.SONGS.getType());
        return Transformations.m12794a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(song).build()), new C7340n(this, 6));
    }

    public final void loadAlbumData() {
        InterfaceC4124r0 interfaceC4124r0 = this.loadAlbumJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.loadAlbumJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11057b(null), 2);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    /* JADX INFO: renamed from: metricsPageRenderEvent, reason: from getter */
    public PageRenderEvent getMetricsPageRenderEvent() {
        return this.metricsPageRenderEvent;
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r0 = this.loadAlbumJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r1 = this.populateLibraryArtwork;
        if (interfaceC4124r1 != null) {
            interfaceC4124r1.mo6132a(null);
        }
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void onCollectionAddedToMediaLibrary() {
        Objects.toString(getData());
        updateLibraryAttributesForItem(getData());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation) throws Exception {
        C11060e c11060e;
        LibraryAttributes libraryAttributes;
        if (continuation instanceof C11060e) {
            c11060e = (C11060e) continuation;
            int i11 = c11060e.f40564d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11060e.f40564d = i11 - Integer.MIN_VALUE;
            } else {
                c11060e = new C11060e(continuation);
            }
        } else {
            c11060e = new C11060e(continuation);
        }
        Object objM19376a = c11060e.f40562b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c11060e.f40564d;
        if (i12 == 0) {
            C8541r.m11034b(objM19376a);
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
            AbstractC25927m<Long> abstractC25927mM2317n = C1369o.m2317n(collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null);
            c11060e.f40561a = mediaEntity;
            c11060e.f40564d = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mM2317n, c11060e);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaEntity = c11060e.f40561a;
            C8541r.m11034b(objM19376a);
        }
        Long l = (Long) objM19376a;
        if (l != null && mediaEntity != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
            libraryAttributes.setPersistentId(l.longValue());
        }
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void postError(C11155i error) {
        C19981l.m26525g(error, "error");
        this.errorLiveData.postValue(error);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void refreshData() {
        C15564i c15564i = C15564i.f52666a;
        AbstractC9138H<Pair<Album, Set<String>>> abstractC9138H = this.result;
        Album data = getData();
        Set<String> value = this.selectedItemSateLiveData.getValue();
        if (value == null) {
            value = C10087z.f36821a;
        }
        Pair pair = new Pair(data, value);
        c15564i.getClass();
        C15564i.m19413B(abstractC9138H, pair);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void refreshState() {
        this.selectedItemSateLiveData.postValue(getSelectedItemIds());
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void reloadData(boolean forceCatalogQuery) {
        this.saveRecyclerViewStatusLiveData.postValue(Boolean.TRUE);
        loadAlbumData();
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        reloadData(false);
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void removeItemFromEntities(MediaEntity item, int uiIndex, boolean isPlaylistItemRemovedFromLibrary) {
        C19981l.m26525g(item, "item");
        refreshData();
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

    public void setData(Album album) {
        this.data = album;
        ExtensionsKt.m19318x(this.albumLiveData, album);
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

    public final void setInvalidateOptionsMenuLiveData(MutableLiveData<Boolean> mutableLiveData) {
        C19981l.m26525g(mutableLiveData, "<set-?>");
        this.invalidateOptionsMenuLiveData = mutableLiveData;
    }

    public final void setItemPreviewed(MediaEntity mediaEntity) {
        this.itemPreviewed = mediaEntity;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setLaunchMode(int i10) {
        this.launchMode = i10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setOfflineBannerVisible(boolean offlineBannerVisible) {
        this.offlineBannerVisibleLiveData.postValue(Boolean.valueOf(offlineBannerVisible));
    }

    public final void setPageResponse(MediaApiResponse mediaApiResponse) {
        this.pageResponse = mediaApiResponse;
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

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setShouldSyncPlaylistToCloud(boolean z10) {
        this.shouldSyncPlaylistToCloud = z10;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    public final void setUpsellBannerTitle(String str) {
        this.upsellBannerTitle = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public final void updateColorScheme(C20587f scheme) {
        C19981l.m26525g(scheme, "scheme");
        this._artworkColorScheme = scheme;
    }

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

    public final void updateLikeState(MediaLibrary.EnumC10501f likeState) {
        C19981l.m26525g(likeState, "likeState");
        Album data = getData();
        LibraryAttributes libraryAttributes = data != null ? data.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes != null) {
            albumLibraryAttributes.setLikedState(likeState.m15110e());
        }
    }

    public final boolean updatePlaybackItemState(String storeId, int playbackState) {
        Map<String, ? extends Set<Integer>> map;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (storeId != null && (map = this.idsToIndex) != null && map.containsKey(storeId)) {
            Map<String, ? extends Set<Integer>> map2 = this.idsToIndex;
            C19981l.m26522d(map2);
            Set<Integer> set = map2.get(storeId);
            if (set == null) {
                throw new IllegalStateException("-1");
            }
            int iIntValue = ((Number) C10083v.m14445a0(set)).intValue();
            Album data = getData();
            MediaEntity mediaEntity = (data == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : entities[iIntValue];
            if (mediaEntity != null) {
                boolean z10 = playbackState == 1 || playbackState == 0;
                Attributes attributes = mediaEntity.getAttributes();
                if (!(attributes != null ? Boolean.valueOf(z10).equals(attributes.getIsPlaying()) : false)) {
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (attributes2 != null) {
                        attributes2.setPlaying(Boolean.valueOf(z10));
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void updatePreviewPlayProgress(float progress) {
        Attributes attributes;
        Attributes attributes2;
        Attributes attributes3;
        MediaEntity mediaEntity = this.itemPreviewed;
        if (mediaEntity != null) {
            float f10 = progress >= 1.0f ? progress : 1.0f;
            if (mediaEntity != null && (attributes3 = mediaEntity.getAttributes()) != null) {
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
            if (this.isAddMusicMode) {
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
        Long persistentId = getPersistentId();
        if (persistentId != null && persistentId.longValue() == 0) {
            setId(UtilsKt.m15595d(getUrl(), getId()));
        }
        setPlayableOnLoad(arguments != null ? arguments.getBoolean("playableOnLoad") : false);
        setHighlightedTrackId(arguments != null ? arguments.getString("highlightItemId") : null);
        this.filterByEntity = arguments != null ? (C1355a) arguments.getParcelable("intent_key_filter_by_entity") : null;
        if (getIsShowOfflineContentOnly()) {
            this.offlineBannerVisibleLiveData.postValue(Boolean.TRUE);
        } else {
            this.offlineBannerVisibleLiveData.postValue(Boolean.FALSE);
        }
        setAutomaticPlay(isAutomaticPlayAlbum());
        getIsAutomaticPlay();
        getLaunchMode();
        getHighlightedTrackId();
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Album getData() {
        return this.data;
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public boolean isCurrentCollection(long collectionPid) {
        Long persistentId;
        Long persistentId2 = getPersistentId();
        return (persistentId2 == null || persistentId2.longValue() != 0) && (persistentId = getPersistentId()) != null && persistentId.longValue() == collectionPid && getData() != null;
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void updateCollectionPageExtraSection() {
    }
}

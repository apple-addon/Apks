package com.apple.android.music.library2;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import bi.AbstractC10064c;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10596U0;
import com.apple.android.music.C10598V0;
import com.apple.android.music.C10600W0;
import com.apple.android.music.C10602X0;
import com.apple.android.music.R;
import com.apple.android.music.download.C12349b;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library3.C12889G;
import com.apple.android.music.library3.C12891H;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.EnumC15620g;
import com.apple.android.music.viewmodel.InterfaceC15615b;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p035Bd.C0354c;
import p048C4.C0558f;
import p053C9.C0589e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p118F9.C1371q;
import p259M6.C3651d;
import p262M9.C3671p;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p324P9.C4593e;
import p324P9.C4594f;
import p355Qj.C4837K;
import p355Qj.C4862f;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p494Xh.C7847c;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p679hi.C18962b;
import p712ja.C19383J;
import p712ja.C19412Y;
import p712ja.C19422c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25506A0;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ç\u00012\u00020\u0001:\u0002è\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\"¢\u0006\u0004\b&\u0010$J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\"¢\u0006\u0004\b(\u0010$J\u0010\u0010\u0018\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0018\u0010)J#\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b+\u0010,J3\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020-2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010/\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u00020-H\u0080@¢\u0006\u0004\b2\u0010)J\u0010\u00105\u001a\u00020-H\u0080@¢\u0006\u0004\b4\u0010)J,\u00109\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0080@¢\u0006\u0004\b7\u00108J\u0010\u0010<\u001a\u00020:H\u0080@¢\u0006\u0004\b;\u0010)J\u001a\u0010B\u001a\u0004\u0018\u00010?2\u0006\u0010>\u001a\u00020=H\u0080@¢\u0006\u0004\b@\u0010AJ\u0010\u0010D\u001a\u00020:H\u0080@¢\u0006\u0004\bC\u0010)J\u001b\u0010G\u001a\u00020\n2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001b0E¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\n¢\u0006\u0004\bI\u0010\u0017J\u0015\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010E¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\n2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\bM\u0010HJ\u0015\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ/\u0010P\u001a\u00020\n2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\b\b\u0002\u0010U\u001a\u00020\b¢\u0006\u0004\bP\u0010VJ\u001b\u0010Y\u001a\u00020\n2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001a¢\u0006\u0004\bY\u0010HJ\u0017\u0010\\\u001a\u00020\n2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\n2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\n2\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\u00020\n2\u0006\u0010f\u001a\u00020W¢\u0006\u0004\bg\u0010hJ\u001b\u0010j\u001a\u00020\n2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020W0\u001a¢\u0006\u0004\bj\u0010HJ\r\u0010k\u001a\u00020\n¢\u0006\u0004\bk\u0010\u0017J3\u0010o\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\b\b\u0002\u0010l\u001a\u00020\b2\u0012\b\u0002\u0010n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010m¢\u0006\u0004\bo\u0010pJ\u001d\u0010s\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\u0006\u0010r\u001a\u00020q¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020\b¢\u0006\u0004\bu\u0010\u001fJ\u0015\u0010w\u001a\u00020\n2\u0006\u0010v\u001a\u00020\b¢\u0006\u0004\bw\u0010\fJ\u000f\u0010x\u001a\u00020\nH\u0014¢\u0006\u0004\bx\u0010\u0017J\u001d\u0010}\u001a\u00020\n2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\u007f\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J<\u0010\u0085\u0001\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J7\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0E2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\b2\u0007\u0010\u0087\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J \u0010\u008b\u0001\u001a\u00020\n2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0EH\u0002¢\u0006\u0005\b\u008b\u0001\u0010HJ \u0010\u008d\u0001\u001a\u00020\n2\r\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u001aH\u0002¢\u0006\u0005\b\u008d\u0001\u0010HJ2\u0010\u0091\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J2\u0010\u0093\u0001\u001a\u00028\u0001\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R0\u0010\u009a\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u009a\u0001\u0010\u0096\u0001\u001a\u0005\b\u009b\u0001\u0010\u001f\"\u0005\b\u009c\u0001\u0010\fR\u0017\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0096\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0096\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0096\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¦\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001R\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R.\u0010¬\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\b0\u0090\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010°\u0001\u001a\u0012\u0012\r\u0012\u000b ¯\u0001*\u0004\u0018\u00010\u00130\u00130®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R$\u0010²\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0E0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010±\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010±\u0001R$\u0010µ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010±\u0001R \u0010¶\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010±\u0001R\u001e\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\n0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010±\u0001R1\u0010»\u0001\u001a\u00020\b2\u0007\u0010¸\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\b»\u0001\u0010\u001f\"\u0005\b¼\u0001\u0010\fR3\u0010Ã\u0001\u001a\u00020q2\u0007\u0010¸\u0001\u001a\u00020q8F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R)\u0010Æ\u0001\u001a\u0014\u0012\u0004\u0012\u00020W0Ä\u0001j\t\u0012\u0004\u0012\u00020W`Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R$\u0010É\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R(\u0010Ì\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0Ë\u00018\u0006¢\u0006\u000f\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0005\b5\u0010Î\u0001R\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ê\u0001R \u0010v\u001a\t\u0012\u0004\u0012\u00020\b0Ë\u00018\u0006¢\u0006\u000e\n\u0005\bv\u0010Í\u0001\u001a\u0005\bv\u0010Î\u0001R \u0010Ð\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ê\u0001R%\u0010Ñ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Í\u0001\u001a\u0006\bÒ\u0001\u0010Î\u0001R \u0010Ó\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ê\u0001R%\u0010Ô\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Í\u0001\u001a\u0006\bÕ\u0001\u0010Î\u0001R\u001e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020\b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010Ê\u0001R#\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\b0Ë\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010Í\u0001\u001a\u0006\bØ\u0001\u0010Î\u0001R\u001b\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130Ù\u00018F¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R!\u0010Þ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0E0Ù\u00018F¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Û\u0001R!\u0010à\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0Ù\u00018F¢\u0006\b\u001a\u0006\bß\u0001\u0010Û\u0001R\u001c\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ù\u00018F¢\u0006\b\u001a\u0006\bá\u0001\u0010Û\u0001R\u001d\u0010ä\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0Ù\u00018F¢\u0006\b\u001a\u0006\bã\u0001\u0010Û\u0001R\u001b\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\n0Ù\u00018F¢\u0006\b\u001a\u0006\bå\u0001\u0010Û\u0001¨\u0006é\u0001"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedState", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "isRefreshing", "", "updatePullToRefreshState", "(Z)V", "Lcom/apple/android/music/viewmodel/b;", "activityAttributesReaderWriter", "Lcom/apple/android/music/viewmodel/c;", "activityChangesNotifier", "init", "(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "forceNextLibraryRecentsRequery", "()V", "isLibraryEmpty", "isTablet", "", "Lcom/apple/android/music/library/model/LibrarySections;", "getUserSelectedSectionHeaders", "(ZZ)Ljava/util/List;", "hasDownloadedContent", "()Z", "isAddMusicToPlaylistMode", "isDownloadedMusicMode", "LQj/g;", "getMediaLibraryCreationFlow", "()LQj/g;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "getMediaLibraryInitializedFlow", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "getMediaLibraryUpdateFlow", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "librarySections", "initializeEmptyLibraryPage", "(Ljava/util/List;Z)V", "Lcom/apple/android/medialibrary/results/l;", "svPinQueryResults", "svQueryResults", "loadEntirePageContents", "(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Z)V", "getLibraryRecents$app_fuseRelease", "getLibraryRecents", "getLibraryPins$app_fuseRelease", "getLibraryPins", "currentSectionHeaders", "getSectionHeaderList$app_fuseRelease", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSectionHeaderList", "Lcom/apple/android/medialibrary/results/SVMediaError;", "reinitializeMediaLibraryInstance$app_fuseRelease", "reinitializeMediaLibraryInstance", "Lcom/apple/android/music/mediaapi/models/Album;", LookupType.ITEM, "Lcom/apple/android/music/model/CollectionItemView;", "queryRepresentativeAlbumContent$app_fuseRelease", "(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRepresentativeAlbumContent", "recreateMediaLibraryInstance$app_fuseRelease", "recreateMediaLibraryInstance", "", "displayHeaders", "notifyHeadersChanged", "(Ljava/util/List;)V", "refreshHeaders", "getCurrentSectionHeaders", "()Ljava/util/List;", "list", "commitChangesToLibrarySections", "Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;", "interpreterState", "notifyModeChanged", "(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V", "isEditCategoryMode", "isAddMusicMode", "isDownloadMode", "isLibraryPinEditMode", "(ZZZZ)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pins", "notifyPinItemsChanged", "Lcom/apple/android/music/library2/a;", "bannerProgress", "notifyProgressBannerChanged", "(Lcom/apple/android/music/library2/a;)V", "Lcom/apple/android/music/library3/G;", "libraryLoaderData", "notifyLibraryLoaderDataChanged", "(Lcom/apple/android/music/library3/G;)V", "Lcom/apple/android/music/library3/H;", "libraryLoadingError", "notifyLibraryLoadingErrorChanged", "(Lcom/apple/android/music/library3/H;)V", "mediaEntity", "removePinItemFromCache", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "newLibItemPositions", "cacheNewItemPositions", "updatePinItemNewPositions", "inEditMode", "Lkotlin/Function0;", "onSuccess", "unpinItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V", "", "newPinAction", "updatePinItemAction", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "isCommitingEditPinChanges", "isSubscriberEnabled", "setSubscriberEnabled", "onCleared", "Landroid/content/Context;", "context", "", "parentPid", "createNewPlaylist", "(Landroid/content/Context;J)V", "section", "showDownloadedSection", "(Lcom/apple/android/music/library/model/LibrarySections;)Z", "Lzh/m;", "createInstance", "()Lzh/m;", "updatePage", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V", "isLibraryPinsEmpty", "generateHeadersToDisplay", "(Ljava/util/List;ZZ)Ljava/util/List;", "sectionsList", "commitPersistedSections", "recents", "notifyRecentItemsChanged", "F", "S", "Landroid/util/Pair;", "component1", "(Landroid/util/Pair;)Ljava/lang/Object;", "component2", "Landroidx/lifecycle/SavedStateHandle;", "forceRequeryRecentDownloads", "Z", "previousLibraryStateObserved", "Lcom/apple/android/music/library/model/LibraryState;", "value", "ignoreAllLibraryImportUpdates", "getIgnoreAllLibraryImportUpdates", "setIgnoreAllLibraryImportUpdates", "isDownloadsEmpty", "userStatusUpdatedDirtyFlag", "activityLevelAttributesReaderWriterInterface", "Lcom/apple/android/music/viewmodel/b;", "notifyActivityOfChanges", "Lcom/apple/android/music/viewmodel/c;", "svQueryResultVersionNumber", "I", "recentsQueryResult", "Lcom/apple/android/medialibrary/results/l;", "pinsQueryResult", "recentsQueryResultToRelease", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCommitingEditChanges", "Ljava/util/concurrent/atomic/AtomicBoolean;", "userSelectedSections", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "libraryStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "headersLiveData", "Lcom/apple/android/music/library2/I;", "titlesLiveData", "recentItemsLiveData", "bannerProgressLiveData", "showLibraryBottomSheetEditMenuLiveData", "<set-?>", "isServiceDownloading$delegate", "Lz0/t0;", "isServiceDownloading", "setServiceDownloading", "remainingDownloadsCount$delegate", "Lz0/r0;", "getRemainingDownloadsCount", "()I", "setRemainingDownloadsCount", "(I)V", "remainingDownloadsCount", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originalPinnedItemList", "Ljava/util/ArrayList;", "LQj/j0;", "_libraryPins", "LQj/j0;", "LQj/x0;", "libraryPins", "LQj/x0;", "()LQj/x0;", "_isSubscriberEnabled", "_libraryLoaderState", "libraryLoaderState", "getLibraryLoaderState", "_libraryLoadingErrorState", "libraryLoadingErrorState", "getLibraryLoadingErrorState", "_libraryRefreshingSate", "libraryRefreshingState", "getLibraryRefreshingState", "Landroidx/lifecycle/H;", "getLibraryStateLiveResult", "()Landroidx/lifecycle/H;", "libraryStateLiveResult", "getHeadersLiveResult", "headersLiveResult", "getRecentItemsLiveResult", "recentItemsLiveResult", "getTitlesLiveResult", "titlesLiveResult", "getBannerProgressLiveResult", "bannerProgressLiveResult", "getShowLibraryBottomSheetEditMenuLiveResult", "showLibraryBottomSheetEditMenuLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryViewModel extends AndroidViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final String LOG_DOUBLE_LINE_SEPARATOR = "======================================";
    public static final int RECENTLY_ADDED_LIST_SIZE = 66;
    private static final String SAVED_LIBRARY_STATE = "LibraryViewModel.SAVED_LIBRARY_STATE";
    private static final String TAG = "LibraryViewModel";
    private final InterfaceC4871j0<Boolean> _isSubscriberEnabled;
    private final InterfaceC4871j0<C12889G> _libraryLoaderState;
    private final InterfaceC4871j0<C12891H> _libraryLoadingErrorState;
    private final InterfaceC4871j0<List<MediaEntity>> _libraryPins;
    private final InterfaceC4871j0<Boolean> _libraryRefreshingSate;
    private InterfaceC15615b activityLevelAttributesReaderWriterInterface;
    private final MutableLiveData<C12851a> bannerProgressLiveData;
    private boolean forceRequeryRecentDownloads;
    private final MutableLiveData<List<LibrarySections>> headersLiveData;
    private boolean ignoreAllLibraryImportUpdates;
    private final AtomicBoolean isCommitingEditChanges;
    private boolean isDownloadsEmpty;
    private boolean isLibraryEmpty;

    /* JADX INFO: renamed from: isServiceDownloading$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isServiceDownloading;
    private final InterfaceC4899x0<Boolean> isSubscriberEnabled;
    private final InterfaceC4899x0<C12889G> libraryLoaderState;
    private final InterfaceC4899x0<C12891H> libraryLoadingErrorState;
    private final InterfaceC4899x0<List<MediaEntity>> libraryPins;
    private final InterfaceC4899x0<Boolean> libraryRefreshingState;
    private final MutableLiveData<LibraryState> libraryStateLiveData;
    private InterfaceC15616c notifyActivityOfChanges;
    private final ArrayList<MediaEntity> originalPinnedItemList;
    private AbstractC10525l pinsQueryResult;
    private LibraryState previousLibraryStateObserved;
    private final MutableLiveData<List<MediaEntity>> recentItemsLiveData;
    private AbstractC10525l recentsQueryResult;
    private AbstractC10525l recentsQueryResultToRelease;

    /* JADX INFO: renamed from: remainingDownloadsCount$delegate, reason: from kotlin metadata */
    private final InterfaceC25617r0 remainingDownloadsCount;
    private final SavedStateHandle savedState;
    private final MutableLiveData<Unit> showLibraryBottomSheetEditMenuLiveData;
    private int svQueryResultVersionNumber;
    private final MutableLiveData<C12783I> titlesLiveData;
    private List<? extends Pair<Integer, Boolean>> userSelectedSections;
    private boolean userStatusUpdatedDirtyFlag;

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:21:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x0062  */
        /* JADX WARN: Code duplicated, block: B:25:0x006c  */
        /* JADX WARN: Code duplicated, block: B:26:0x006f  */
        /* JADX WARN: Code duplicated, block: B:28:0x0072  */
        /* JADX WARN: Code duplicated, block: B:30:0x0078  */
        /* JADX WARN: Code duplicated, block: B:32:0x0082  */
        /* JADX WARN: Code duplicated, block: B:33:0x0087  */
        /* JADX WARN: Code duplicated, block: B:36:0x009d  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0076 -> B:48:0x00d4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:45:0x00c6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d0 -> B:47:0x00d1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:43:0x00c2
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: a */
        public final java.lang.Object m16640a(java.util.List r12, gi.AbstractC18775c r13) {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.library2.LibraryViewModel.Companion.m16640a(java.util.List, gi.c):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12823b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ C18962b f45399a = C17167h0.m21477e(LibrarySections.values());
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel", m24904f = "LibraryViewModel.kt", m24905l = {598}, m24906m = "getLibraryPins$app_fuseRelease")
    public static final class C12824c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45400a;

        /* JADX INFO: renamed from: c */
        public int f45402c;

        public C12824c(Continuation<? super C12824c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f45400a = obj;
            this.f45402c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.getLibraryPins$app_fuseRelease(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel", m24904f = "LibraryViewModel.kt", m24905l = {591}, m24906m = "getLibraryRecents$app_fuseRelease")
    public static final class C12825d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45403a;

        /* JADX INFO: renamed from: c */
        public int f45405c;

        public C12825d(Continuation<? super C12825d> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f45403a = obj;
            this.f45405c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.getLibraryRecents$app_fuseRelease(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$getMediaLibraryCreationFlow$1", m24904f = "LibraryViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12826e extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45406a;

        public C12826e() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12826e c12826e = new C12826e(2, continuation);
            c12826e.f45406a = obj;
            return c12826e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return ((C12826e) create(bool, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Boolean bool = (Boolean) this.f45406a;
            String unused = LibraryViewModel.TAG;
            return Boolean.valueOf(!bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$getMediaLibraryInitializedFlow$1", m24904f = "LibraryViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12827f extends AbstractC18781i implements InterfaceC21237p<MediaLibrary.MediaLibraryState, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45407a;

        public C12827f() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12827f c12827f = new C12827f(2, continuation);
            c12827f.f45407a = obj;
            return c12827f;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaLibrary.MediaLibraryState mediaLibraryState, Continuation<? super Boolean> continuation) {
            return ((C12827f) create(mediaLibraryState, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(((MediaLibrary.MediaLibraryState) this.f45407a) != MediaLibrary.MediaLibraryState.INITIALIZED);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel", m24904f = "LibraryViewModel.kt", m24905l = {608}, m24906m = "getSectionHeaderList$app_fuseRelease")
    public static final class C12828g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45408a;

        /* JADX INFO: renamed from: c */
        public int f45410c;

        public C12828g(Continuation<? super C12828g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f45408a = obj;
            this.f45410c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.getSectionHeaderList$app_fuseRelease(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel", m24904f = "LibraryViewModel.kt", m24905l = {C13449BR.widthPercent, 464}, m24906m = "isLibraryEmpty")
    public static final class C12829h extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public LibraryViewModel f45411a;

        /* JADX INFO: renamed from: b */
        public LibraryViewModel f45412b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f45413c;

        /* JADX INFO: renamed from: e */
        public int f45415e;

        public C12829h(Continuation<? super C12829h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f45413c = obj;
            this.f45415e |= Integer.MIN_VALUE;
            return LibraryViewModel.this.isLibraryEmpty(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12830i extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$notifyPinItemsChanged$2", m24904f = "LibraryViewModel.kt", m24905l = {930}, m24906m = "invokeSuspend")
    public static final class C12831j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45416a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<MediaEntity> f45417b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LibraryViewModel f45418c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12831j(List<? extends MediaEntity> list, LibraryViewModel libraryViewModel, Continuation<? super C12831j> continuation) {
            super(2, continuation);
            this.f45417b = list;
            this.f45418c = libraryViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12831j(this.f45417b, this.f45418c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12831j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45416a;
            List<MediaEntity> list = this.f45417b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Companion companion = LibraryViewModel.INSTANCE;
                    this.f45416a = 1;
                    if (companion.m16640a(list, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (C0076b unused) {
                String unused2 = LibraryViewModel.TAG;
            }
            String unused3 = LibraryViewModel.TAG;
            String unused4 = LibraryViewModel.TAG;
            String unused5 = LibraryViewModel.TAG;
            int i11 = 0;
            for (Object obj2 : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                MediaEntity mediaEntity = (MediaEntity) obj2;
                String unused6 = LibraryViewModel.TAG;
                mediaEntity.getTitle();
                mediaEntity.getPersistentId();
                mediaEntity.getId();
                i11 = i12;
            }
            String unused7 = LibraryViewModel.TAG;
            this.f45418c._libraryPins.setValue(list);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel", m24904f = "LibraryViewModel.kt", m24905l = {635}, m24906m = "queryRepresentativeAlbumContent$app_fuseRelease")
    public static final class C12832k extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45419a;

        /* JADX INFO: renamed from: c */
        public int f45421c;

        public C12832k(Continuation<? super C12832k> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f45419a = obj;
            this.f45421c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.queryRepresentativeAlbumContent$app_fuseRelease(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12833l<T, R> implements InterfaceC0875g {
        public C12833l() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            SVMediaError svMediaError = (SVMediaError) obj;
            C19981l.m26525g(svMediaError, "svMediaError");
            String unused = LibraryViewModel.TAG;
            SVMediaError.EnumC10513a enumC10513aCode = svMediaError.code();
            C19383J.m25692h();
            Objects.toString(enumC10513aCode);
            return LibraryViewModel.this.createInstance();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel", m24904f = "LibraryViewModel.kt", m24905l = {618}, m24906m = "reinitializeMediaLibraryInstance$app_fuseRelease")
    public static final class C12834m extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f45423a;

        /* JADX INFO: renamed from: c */
        public int f45425c;

        public C12834m(Continuation<? super C12834m> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f45423a = obj;
            this.f45425c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.reinitializeMediaLibraryInstance$app_fuseRelease(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12835n extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$unpinItem$2", m24904f = "LibraryViewModel.kt", m24905l = {1081}, m24906m = "invokeSuspend")
    public static final class C12836o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public CollectionItemView f45426a;

        /* JADX INFO: renamed from: b */
        public int f45427b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f45428c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f45429d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a<Unit> f45430e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12836o(MediaEntity mediaEntity, boolean z10, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C12836o> continuation) {
            super(2, continuation);
            this.f45428c = mediaEntity;
            this.f45429d = z10;
            this.f45430e = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12836o(this.f45428c, this.f45429d, this.f45430e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12836o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            CollectionItemView collectionItemView;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45427b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                System.currentTimeMillis();
                CollectionItemView collectionItemView2 = this.f45428c.toCollectionItemView(null, false);
                C3651d c3651dM5646a = C3651d.m5646a(collectionItemView2);
                if (c3651dM5646a != null) {
                    c3651dM5646a.m5651f(0);
                    c3651dM5646a.m5652g(3);
                    if (this.f45429d) {
                        c3651dM5646a.f12459a.get().setPinEditMode(true);
                    }
                }
                if (collectionItemView2 != null) {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 == null) {
                        return Unit.f64582a;
                    }
                    AbstractC25927m<C10516c> abstractC25927mMo15095s = ((C10503a) mediaLibraryM15114d0).mo15095s(C0354c.m568l(c3651dM5646a), C0354c.m568l(collectionItemView2));
                    this.f45426a = collectionItemView2;
                    this.f45427b = 1;
                    Object objM19376a = C15515P0.m19376a(abstractC25927mMo15095s, this);
                    if (objM19376a == enumC18475a) {
                        return enumC18475a;
                    }
                    collectionItemView = collectionItemView2;
                    obj = objM19376a;
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collectionItemView = this.f45426a;
            C8541r.m11034b(obj);
            C19981l.m26524f(obj, "toSuspendable(...)");
            if (((C10516c) obj).f38411a.code() == SVMediaError.EnumC10513a.NoError) {
                String unused = LibraryViewModel.TAG;
                collectionItemView.getTitle();
                collectionItemView.getId();
                System.currentTimeMillis();
                InterfaceC21222a<Unit> interfaceC21222a = this.f45430e;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
            } else {
                C4060K.m6151c(Log.e(LibraryViewModel.TAG, "Unpinned item failed!! Title: " + collectionItemView.getTitle() + " Id: " + collectionItemView.getId()));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12837p extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemAction$2", m24904f = "LibraryViewModel.kt", m24905l = {1125}, m24906m = "invokeSuspend")
    public static final class C12838q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public CollectionItemView f45431a;

        /* JADX INFO: renamed from: b */
        public int f45432b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f45433c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f45434d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12838q(MediaEntity mediaEntity, int i10, Continuation<? super C12838q> continuation) {
            super(2, continuation);
            this.f45433c = mediaEntity;
            this.f45434d = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12838q(this.f45433c, this.f45434d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12838q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            CollectionItemView collectionItemView;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45432b;
            MediaEntity mediaEntity = this.f45433c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null, false);
                C3651d c3651dM5646a = C3651d.m5646a(collectionItemView2);
                if (c3651dM5646a != null) {
                    c3651dM5646a.m5651f(this.f45434d);
                    c3651dM5646a.m5652g(4);
                }
                if (collectionItemView2 != null) {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 == null) {
                        return Unit.f64582a;
                    }
                    AbstractC25927m<C10516c> abstractC25927mMo15095s = ((C10503a) mediaLibraryM15114d0).mo15095s(C0354c.m568l(c3651dM5646a), C0354c.m568l(collectionItemView2));
                    this.f45431a = collectionItemView2;
                    this.f45432b = 1;
                    Object objM19376a = C15515P0.m19376a(abstractC25927mMo15095s, this);
                    if (objM19376a == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM19376a;
                    collectionItemView = collectionItemView2;
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collectionItemView = this.f45431a;
            C8541r.m11034b(obj);
            C19981l.m26524f(obj, "toSuspendable(...)");
            if (((C10516c) obj).f38411a.code() == SVMediaError.EnumC10513a.NoError) {
                String unused = LibraryViewModel.TAG;
                collectionItemView.getTitle();
                collectionItemView.getId();
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes != null) {
                    new Integer(libraryAttributes.getPinAction());
                }
                C4594f.m6896a(new C4593e(EnumC15620g.LIBRARY_PINS_FORCE_NEW_QUERY, 0));
            } else {
                C4060K.m6151c(Log.e(LibraryViewModel.TAG, "Updated pin status item failed!! Title: " + collectionItemView.getTitle() + " Id: " + collectionItemView.getId()));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12839r extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryViewModel$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemNewPositions$2", m24904f = "LibraryViewModel.kt", m24905l = {1025}, m24906m = "invokeSuspend")
    public static final class C12840s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45435a;

        public C12840s(Continuation<? super C12840s> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryViewModel.this.new C12840s(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12840s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45435a;
            LibraryViewModel libraryViewModel = LibraryViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    libraryViewModel.isCommitingEditChanges.set(true);
                    String unused = LibraryViewModel.TAG;
                    String unused2 = LibraryViewModel.TAG;
                    String unused3 = LibraryViewModel.TAG;
                    int i11 = 0;
                    for (Object obj2 : (Iterable) libraryViewModel._libraryPins.getValue()) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        MediaEntity mediaEntity = (MediaEntity) obj2;
                        String unused4 = LibraryViewModel.TAG;
                        mediaEntity.getTitle();
                        mediaEntity.getPersistentId();
                        mediaEntity.getId();
                        i11 = i12;
                    }
                    C1371q c1371q = C1371q.f4149a;
                    ArrayList arrayList = libraryViewModel.originalPinnedItemList;
                    List<MediaEntity> value = libraryViewModel.getLibraryPins().getValue();
                    this.f45435a = 1;
                    if (c1371q.m2331b(arrayList, value, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                String unused5 = LibraryViewModel.TAG;
                libraryViewModel.originalPinnedItemList.size();
                Objects.toString(libraryViewModel.originalPinnedItemList);
                libraryViewModel.originalPinnedItemList.clear();
                libraryViewModel.isCommitingEditChanges.set(false);
                return Unit.f64582a;
            } catch (Throwable th2) {
                libraryViewModel.isCommitingEditChanges.set(false);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryViewModel(Application application, SavedStateHandle savedState) {
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedState, "savedState");
        this.savedState = savedState;
        LibraryState libraryState = LibraryState.NORMAL;
        this.previousLibraryStateObserved = libraryState;
        this.isCommitingEditChanges = new AtomicBoolean(false);
        LibraryState libraryState2 = (LibraryState) savedState.m12790a(SAVED_LIBRARY_STATE);
        this.libraryStateLiveData = new MutableLiveData<>(libraryState2 != null ? libraryState2 : libraryState);
        this.headersLiveData = new MutableLiveData<>();
        this.titlesLiveData = new MutableLiveData<>();
        this.recentItemsLiveData = new MutableLiveData<>();
        this.bannerProgressLiveData = new MutableLiveData<>();
        this.showLibraryBottomSheetEditMenuLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.isServiceDownloading = C0558f.m1093h(bool);
        this.remainingDownloadsCount = new C25506A0(0);
        this.originalPinnedItemList = new ArrayList<>();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(C10085x.f36819a);
        this._libraryPins = c4901y0M7132a;
        this.libraryPins = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(bool);
        this._isSubscriberEnabled = c4901y0M7132a2;
        this.isSubscriberEnabled = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(null);
        this._libraryLoaderState = c4901y0M7132a3;
        this.libraryLoaderState = C12947Q0.m16676f(c4901y0M7132a3);
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(null);
        this._libraryLoadingErrorState = c4901y0M7132a4;
        this.libraryLoadingErrorState = C12947Q0.m16676f(c4901y0M7132a4);
        C4901y0 c4901y0M7132a5 = C4903z0.m7132a(bool);
        this._libraryRefreshingSate = c4901y0M7132a5;
        this.libraryRefreshingState = C12947Q0.m16676f(c4901y0M7132a5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void commitChangesToLibrarySections$default(LibraryViewModel libraryViewModel, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        libraryViewModel.commitChangesToLibrarySections(list);
    }

    private final void commitPersistedSections(List<LibrarySections> sectionsList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : sectionsList) {
            if (((LibrarySections) obj).isEnabled()) {
                arrayList.add(obj);
            }
        }
        C19412Y.m25748r(arrayList, LibraryState.NORMAL);
    }

    private final <F, S> F component1(Pair<F, S> pair) {
        C19981l.m26525g(pair, "<this>");
        return (F) pair.first;
    }

    private final <F, S> S component2(Pair<F, S> pair) {
        C19981l.m26525g(pair, "<this>");
        return (S) pair.second;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC25927m<SVMediaError> createInstance() {
        SVMediaError sVMediaError;
        boolean zM25692h = C19383J.m25692h();
        boolean zM25745o = C19412Y.m25745o();
        try {
            if (C19422c.m25781g()) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                C10503a.m15113Z(AppleMusicApplication.C10541a.m15193a(), new C12349b(), zM25692h, AppleMusicApplication.C10541a.m15194b(), zM25745o, AppleMusicApplication.C10541a.m15195c().f38474L, new C10602X0(), new C10598V0(), new C10596U0(), new C10600W0(), AppleMusicApplication.C10541a.m15196d());
            } else {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C12349b c12349b = new C12349b();
                AppleMusicApplication.C10544d c10544d = AppleMusicApplication.C10541a.m15195c().f38474L;
                C10602X0 c10602x0 = new C10602X0();
                C10598V0 c10598v0 = new C10598V0();
                C10596U0 c10596u0 = new C10596U0();
                C10600W0 c10600w0 = new C10600W0();
                PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlinM15196d = AppleMusicApplication.C10541a.m15196d();
                C10503a c10503a = C10503a.f38359E;
                synchronized (C10503a.class) {
                    C10503a.m15113Z(contextM15193a, c12349b, zM25692h, null, zM25745o, c10544d, c10602x0, c10598v0, c10596u0, c10600w0, playlistDialogJNIConnectorKotlinM15196d);
                }
            }
            sVMediaError = new SVMediaError(SVMediaError.EnumC10513a.NoError);
        } catch (C0076b e10) {
            sVMediaError = e10.f291a;
        }
        return AbstractC25927m.m32287g(sVMediaError);
    }

    private final List<LibrarySections> generateHeadersToDisplay(List<? extends LibrarySections> currentSectionHeaders, boolean isTablet, boolean isLibraryPinsEmpty) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(currentSectionHeaders);
        LibraryState currentLibraryState = getCurrentLibraryState();
        LibraryState libraryState = LibraryState.LIBRARY_EDIT_CATEGORIES;
        if (currentLibraryState == libraryState && !isTablet) {
            LibrarySections librarySections = LibrarySections.DOWNLOADED;
            if (!arrayList.contains(librarySections)) {
                arrayList.add(librarySections);
            }
        }
        if (isTablet) {
            arrayList.remove(LibrarySections.DOWNLOADED);
            LibrarySections librarySections2 = LibrarySections.RECENTLY_ADDED;
            if ((librarySections2.isEnabled() || getCurrentLibraryState() == libraryState) && !arrayList.contains(librarySections2)) {
                arrayList.add(0, librarySections2);
            }
            LibrarySections librarySections3 = LibrarySections.PINS;
            arrayList.remove(librarySections3);
            if (!isLibraryPinsEmpty && getCurrentLibraryState() != libraryState) {
                arrayList.add(0, librarySections3);
            }
        } else {
            arrayList.remove(LibrarySections.PINS);
            arrayList.remove(LibrarySections.RECENTLY_ADDED);
        }
        if (!MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) {
            arrayList.remove(LibrarySections.MUSICVIDEOS);
        }
        return arrayList;
    }

    public static /* synthetic */ void notifyModeChanged$default(LibraryViewModel libraryViewModel, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z13 = false;
        }
        libraryViewModel.notifyModeChanged(z10, z11, z12, z13);
    }

    private static final LibraryState notifyModeChanged$lambda$12(boolean z10, boolean z11, boolean z12, boolean z13, LibraryViewModel libraryViewModel) {
        if (z10) {
            return LibraryState.LIBRARY_EDIT_PINS;
        }
        if (z11) {
            return LibraryState.LIBRARY_EDIT_CATEGORIES;
        }
        if (z12) {
            return z13 ? LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC : LibraryState.ADD_MUSIC_TO_PLAYLIST;
        }
        LibraryState libraryState = z13 ? LibraryState.DOWNLOADED_MUSIC : LibraryState.NORMAL;
        libraryViewModel.savedState.m12792c(SAVED_LIBRARY_STATE, libraryState);
        return libraryState;
    }

    private final void notifyRecentItemsChanged(List<? extends MediaEntity> recents) {
        ExtensionsKt.m19318x(this.recentItemsLiveData, recents);
    }

    private final boolean showDownloadedSection(LibrarySections section) {
        if (section != LibrarySections.DOWNLOADED) {
            return false;
        }
        C19412Y.f62180a.getClass();
        return (((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62182c, Boolean.FALSE)).booleanValue() || this.isDownloadsEmpty || this.isLibraryEmpty) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void unpinItem$default(LibraryViewModel libraryViewModel, MediaEntity mediaEntity, boolean z10, InterfaceC21222a interfaceC21222a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            interfaceC21222a = null;
        }
        libraryViewModel.unpinItem(mediaEntity, z10, interfaceC21222a);
    }

    private final void updatePage(AbstractC10525l svPinQueryResults, AbstractC10525l svQueryResults, List<? extends LibrarySections> currentSectionHeaders, boolean isTablet) {
        notifyHeadersChanged(generateHeadersToDisplay(currentSectionHeaders, isTablet, svPinQueryResults != null && svPinQueryResults.getItemCount() == 0));
        ArrayList arrayList = new ArrayList();
        if (svPinQueryResults != null && svPinQueryResults.getItemCount() > 0) {
            int itemCount = svPinQueryResults.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = svPinQueryResults.getItemAtIndex(i10);
                if (itemAtIndex != null) {
                    arrayList.add(C0589e.m1173i(itemAtIndex));
                }
            }
        }
        arrayList.size();
        this.originalPinnedItemList.clear();
        this.originalPinnedItemList.addAll(arrayList);
        notifyPinItemsChanged(arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (svQueryResults != null && svQueryResults.getItemCount() > 0) {
            int itemCount2 = svQueryResults.getItemCount();
            for (int i11 = 0; i11 < itemCount2; i11++) {
                CollectionItemView itemAtIndex2 = svQueryResults.getItemAtIndex(i11);
                if (itemAtIndex2 != null) {
                    arrayList2.add(C0589e.m1173i(itemAtIndex2));
                }
            }
        }
        notifyRecentItemsChanged(arrayList2);
    }

    public final void cacheNewItemPositions(List<? extends MediaEntity> newLibItemPositions) {
        C19981l.m26525g(newLibItemPositions, "newLibItemPositions");
        newLibItemPositions.size();
        this._libraryPins.setValue(C10083v.m14428O0(newLibItemPositions));
    }

    public final void commitChangesToLibrarySections(List<? extends LibrarySections> list) {
        if (list == null) {
            list = (List) this.headersLiveData.getValue();
        }
        if (list != null) {
            ArrayList<LibrarySections> arrayListM14428O0 = C10083v.m14428O0(list);
            LibrarySections librarySections = LibrarySections.DOWNLOADED;
            if (!arrayListM14428O0.contains(librarySections)) {
                arrayListM14428O0.add(librarySections);
            }
            ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM14428O0, 10));
            for (LibrarySections librarySections2 : arrayListM14428O0) {
                arrayList.add(new Pair(Integer.valueOf(librarySections2.getPosition()), Boolean.valueOf(librarySections2.isEnabled())));
            }
            C19412Y.m25755y(arrayList);
            commitPersistedSections(arrayListM14428O0);
        }
    }

    public final void createNewPlaylist(Context context, long parentPid) {
        C19981l.m26525g(context, "context");
        Bundle bundle = new Bundle();
        ExtensionsKt.m19305k(bundle, EnumC15594w0.NEW_PLAYLIST);
        bundle.putInt("launchMode", 2);
        bundle.putLong("intent_key_new_playlist_parent_pid", parentPid);
        C3671p.m5687d(context, bundle.getInt("intent_destination_id", R.id.destination_none), bundle, 4);
    }

    public final void forceNextLibraryRecentsRequery() {
        this.forceRequeryRecentDownloads = true;
    }

    public final AbstractC9138H<C12851a> getBannerProgressLiveResult() {
        return this.bannerProgressLiveData;
    }

    public final LibraryState getCurrentLibraryState() {
        return this.libraryStateLiveData.getValue();
    }

    public final List<LibrarySections> getCurrentSectionHeaders() {
        return this.headersLiveData.getValue();
    }

    public final AbstractC9138H<List<LibrarySections>> getHeadersLiveResult() {
        return this.headersLiveData;
    }

    public final boolean getIgnoreAllLibraryImportUpdates() {
        return this.ignoreAllLibraryImportUpdates;
    }

    public final InterfaceC4899x0<C12889G> getLibraryLoaderState() {
        return this.libraryLoaderState;
    }

    public final InterfaceC4899x0<C12891H> getLibraryLoadingErrorState() {
        return this.libraryLoadingErrorState;
    }

    public final InterfaceC4899x0<List<MediaEntity>> getLibraryPins() {
        return this.libraryPins;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLibraryPins$app_fuseRelease(Continuation<? super AbstractC10525l> continuation) throws Exception {
        C12824c c12824c;
        if (continuation instanceof C12824c) {
            c12824c = (C12824c) continuation;
            int i10 = c12824c.f45402c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12824c.f45402c = i10 - Integer.MIN_VALUE;
            } else {
                c12824c = new C12824c(continuation);
            }
        } else {
            c12824c = new C12824c(continuation);
        }
        Object objM19376a = c12824c.f45400a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12824c.f45402c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            AbstractC25927m<AbstractC10525l> libraryPins = new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryPins();
            c12824c.f45402c = 1;
            objM19376a = C15515P0.m19376a(libraryPins, c12824c);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLibraryRecents$app_fuseRelease(Continuation<? super AbstractC10525l> continuation) throws Exception {
        C12825d c12825d;
        AbstractC25927m<AbstractC10525l> libraryRecentlyAdded;
        if (continuation instanceof C12825d) {
            c12825d = (C12825d) continuation;
            int i10 = c12825d.f45405c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12825d.f45405c = i10 - Integer.MIN_VALUE;
            } else {
                c12825d = new C12825d(continuation);
            }
        } else {
            c12825d = new C12825d(continuation);
        }
        Object objM19376a = c12825d.f45403a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12825d.f45405c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            AbstractC10525l abstractC10525l = this.recentsQueryResult;
            if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES || abstractC10525l == null || abstractC10525l.m15162h()) {
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                int iM15135q0 = mediaLibraryM15114d0 != null ? (int) ((C10503a) mediaLibraryM15114d0).m15135q0() : -1;
                if (getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC) {
                    MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                    if ((mediaLibraryM15114d1 != null ? ((C10503a) mediaLibraryM15114d1).m15120a0() : -1L) > (abstractC10525l != null ? abstractC10525l.m15165k() : com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF)) {
                        this.forceRequeryRecentDownloads = true;
                    }
                }
                LibraryState currentLibraryState = getCurrentLibraryState();
                LibraryState libraryState = this.previousLibraryStateObserved;
                Objects.toString(currentLibraryState);
                Objects.toString(libraryState);
                if (this.forceRequeryRecentDownloads || iM15135q0 == 0 || this.svQueryResultVersionNumber != iM15135q0 || abstractC10525l == null || abstractC10525l.m15162h() || this.previousLibraryStateObserved != getCurrentLibraryState()) {
                    isDownloadedMusicMode();
                    this.forceRequeryRecentDownloads = false;
                    if (isDownloadedMusicMode()) {
                        this.previousLibraryStateObserved = getCurrentLibraryState();
                        libraryRecentlyAdded = new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyDownloaded(getCurrentLibraryState());
                    } else {
                        this.previousLibraryStateObserved = getCurrentLibraryState();
                        libraryRecentlyAdded = new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyAdded(getCurrentLibraryState());
                    }
                } else {
                    isDownloadedMusicMode();
                    libraryRecentlyAdded = AbstractC25927m.m32287g(abstractC10525l);
                }
            } else {
                libraryRecentlyAdded = AbstractC25927m.m32287g(abstractC10525l);
            }
            c12825d.f45405c = 1;
            objM19376a = C15515P0.m19376a(libraryRecentlyAdded, c12825d);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    public final InterfaceC4899x0<Boolean> getLibraryRefreshingState() {
        return this.libraryRefreshingState;
    }

    public final AbstractC9138H<LibraryState> getLibraryStateLiveResult() {
        return this.libraryStateLiveData;
    }

    public final InterfaceC4864g<Boolean> getMediaLibraryCreationFlow() {
        C7847c c7847c = C10503a.f38360F;
        C19981l.m26524f(c7847c, "libraryCreationObservable(...)");
        return new C4837K(C25772j.m32193a(c7847c), new C12826e(2, null));
    }

    public final InterfaceC4864g<MediaLibrary.MediaLibraryState> getMediaLibraryInitializedFlow() {
        C7847c c7847c;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return (mediaLibraryM15114d0 == null || (c7847c = ((C10503a) mediaLibraryM15114d0).f38380p) == null) ? C4862f.f16307a : new C4837K(C25772j.m32193a(c7847c), new C12827f(2, null));
    }

    public final InterfaceC4864g<UpdateLibraryEvent> getMediaLibraryUpdateFlow() {
        C7847c c7847c;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return (mediaLibraryM15114d0 == null || (c7847c = ((C10503a) mediaLibraryM15114d0).f38381q) == null) ? C4862f.f16307a : C25772j.m32193a(c7847c);
    }

    public final AbstractC9138H<List<MediaEntity>> getRecentItemsLiveResult() {
        return this.recentItemsLiveData;
    }

    public final int getRemainingDownloadsCount() {
        return this.remainingDownloadsCount.mo31950p();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSectionHeaderList$app_fuseRelease(List<? extends LibrarySections> list, boolean z10, Continuation<? super List<? extends LibrarySections>> continuation) throws Exception {
        C12828g c12828g;
        if (continuation instanceof C12828g) {
            c12828g = (C12828g) continuation;
            int i10 = c12828g.f45410c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12828g.f45410c = i10 - Integer.MIN_VALUE;
            } else {
                c12828g = new C12828g(continuation);
            }
        } else {
            c12828g = new C12828g(continuation);
        }
        Object objM19376a = c12828g.f45408a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12828g.f45410c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            AbstractC25927m<List<LibrarySections>> abstractC25927mM32287g = (z10 && getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC) ? AbstractC25927m.m32287g(list) : new LibraryQueryHelper(false).getSectionsToShow(list, getCurrentLibraryState());
            c12828g.f45410c = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mM32287g, c12828g);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    public final AbstractC9138H<Unit> getShowLibraryBottomSheetEditMenuLiveResult() {
        return this.showLibraryBottomSheetEditMenuLiveData;
    }

    public final AbstractC9138H<C12783I> getTitlesLiveResult() {
        return this.titlesLiveData;
    }

    public final List<LibrarySections> getUserSelectedSectionHeaders(boolean isLibraryEmpty, boolean isTablet) {
        this.userSelectedSections = C19412Y.m25743l();
        LibraryState currentLibraryState = getCurrentLibraryState();
        List<? extends Pair<Integer, Boolean>> list = this.userSelectedSections;
        Objects.toString(currentLibraryState);
        Objects.toString(list);
        List<? extends Pair<Integer, Boolean>> list2 = this.userSelectedSections;
        if (list2 == null) {
            ArrayList arrayList = new ArrayList();
            Set<LibrarySections> defaultEnabledSections = LibrarySections.getDefaultEnabledSections(isTablet);
            C18962b c18962b = C12823b.f45399a;
            c18962b.getClass();
            AbstractC10064c.b bVar = new AbstractC10064c.b();
            while (bVar.hasNext()) {
                LibrarySections librarySections = (LibrarySections) bVar.next();
                if (!defaultEnabledSections.contains(librarySections)) {
                    librarySections.setEnabled(false);
                } else if (librarySections == LibrarySections.DOWNLOADED) {
                    if (isLibraryEmpty || this.isDownloadsEmpty || isDownloadedMusicMode()) {
                        librarySections.setEnabled(false);
                    } else if (!this.isDownloadsEmpty) {
                        librarySections.setEnabled(true);
                    }
                }
                if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    if (librarySections == LibrarySections.MADEFORYOU) {
                        librarySections.setEnabled(false);
                    }
                    if (!librarySections.isHidden()) {
                        arrayList.add(librarySections);
                    }
                } else if (librarySections.isEnabled() && !librarySections.isHidden()) {
                    arrayList.add(librarySections);
                }
            }
            return arrayList;
        }
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            ArrayList arrayList2 = new ArrayList();
            boolean z10 = getCurrentLibraryState() == LibraryState.NORMAL || getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC || getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_PINS;
            for (Pair<Integer, Boolean> pair : list2) {
                int iIntValue = ((Number) component1(pair)).intValue();
                boolean zBooleanValue = ((Boolean) component2(pair)).booleanValue();
                LibrarySections itemAtPosition = LibrarySections.getItemAtPosition(iIntValue);
                if (itemAtPosition != null) {
                    if ((z10 && zBooleanValue) || !z10) {
                        itemAtPosition.setEnabled(zBooleanValue);
                        arrayList2.add(itemAtPosition);
                    } else if (itemAtPosition == LibrarySections.DOWNLOADED && showDownloadedSection(itemAtPosition)) {
                        itemAtPosition.setEnabled(true);
                        arrayList2.add(itemAtPosition);
                    }
                }
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        List<? extends Pair<Integer, Boolean>> list3 = list2;
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList4.add((Integer) ((Pair) it.next()).first);
        }
        Set setM14433R0 = C10083v.m14433R0(arrayList4);
        for (Pair<Integer, Boolean> pair2 : list2) {
            int iIntValue2 = ((Number) component1(pair2)).intValue();
            boolean zBooleanValue2 = ((Boolean) component2(pair2)).booleanValue();
            LibrarySections itemAtPosition2 = LibrarySections.getItemAtPosition(iIntValue2);
            if (itemAtPosition2 != null) {
                if (itemAtPosition2 == LibrarySections.DOWNLOADED && showDownloadedSection(itemAtPosition2)) {
                    itemAtPosition2.setEnabled(true);
                } else {
                    itemAtPosition2.setEnabled(zBooleanValue2);
                }
                arrayList3.add(itemAtPosition2);
            }
        }
        C18962b c18962b2 = C12823b.f45399a;
        c18962b2.getClass();
        AbstractC10064c.b bVar2 = new AbstractC10064c.b();
        while (bVar2.hasNext()) {
            LibrarySections librarySections2 = (LibrarySections) bVar2.next();
            if (!setM14433R0.contains(Integer.valueOf(librarySections2.getPosition())) && !librarySections2.isHidden()) {
                librarySections2.setEnabled(false);
                arrayList3.add(librarySections2);
            }
        }
        return arrayList3;
    }

    public final boolean hasDownloadedContent() {
        return !this.isDownloadsEmpty;
    }

    public final LibraryViewModel init(InterfaceC15615b activityAttributesReaderWriter, InterfaceC15616c activityChangesNotifier) {
        C19981l.m26525g(activityAttributesReaderWriter, "activityAttributesReaderWriter");
        C19981l.m26525g(activityChangesNotifier, "activityChangesNotifier");
        this.activityLevelAttributesReaderWriterInterface = activityAttributesReaderWriter;
        this.notifyActivityOfChanges = activityChangesNotifier;
        return this;
    }

    public final void initializeEmptyLibraryPage(List<? extends LibrarySections> librarySections, boolean isTablet) {
        AbstractC10525l abstractC10525l;
        C19981l.m26525g(librarySections, "librarySections");
        AbstractC10525l abstractC10525l2 = this.recentsQueryResult;
        if ((abstractC10525l2 != null ? abstractC10525l2.getItemCount() : 0) > 0) {
            AbstractC10525l abstractC10525l3 = this.recentsQueryResultToRelease;
            if (abstractC10525l3 != null) {
                abstractC10525l3.release();
            }
            this.recentsQueryResultToRelease = this.recentsQueryResult;
            this.recentsQueryResult = null;
        }
        LibraryState currentLibraryState = getCurrentLibraryState();
        if (currentLibraryState != null) {
            if (!(currentLibraryState != LibraryState.LIBRARY_EDIT_CATEGORIES)) {
                currentLibraryState = null;
            }
            if (currentLibraryState != null) {
                C19412Y.m25748r(librarySections, currentLibraryState);
            }
        }
        if (!isTablet && this.userStatusUpdatedDirtyFlag && (abstractC10525l = this.recentsQueryResultToRelease) != null) {
            abstractC10525l.release();
        }
        updatePage(null, null, librarySections, isTablet);
    }

    public final boolean isAddMusicToPlaylistMode() {
        if (this.activityLevelAttributesReaderWriterInterface == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    public final boolean isCommitingEditPinChanges() {
        return this.isCommitingEditChanges.get();
    }

    public final boolean isDownloadedMusicMode() {
        if (this.activityLevelAttributesReaderWriterInterface == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isLibraryEmpty(Continuation<? super Boolean> continuation) throws Exception {
        C12829h c12829h;
        LibraryViewModel libraryViewModel;
        LibraryViewModel libraryViewModel2;
        LibraryViewModel libraryViewModel3;
        if (continuation instanceof C12829h) {
            c12829h = (C12829h) continuation;
            int i10 = c12829h.f45415e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12829h.f45415e = i10 - Integer.MIN_VALUE;
            } else {
                c12829h = new C12829h(continuation);
            }
        } else {
            c12829h = new C12829h(continuation);
        }
        Object objM19376a = c12829h.f45413c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12829h.f45415e;
        if (i11 != 0) {
            if (i11 == 1) {
                this = c12829h.f45412b;
                libraryViewModel = c12829h.f45411a;
                C8541r.m11034b(objM19376a);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                libraryViewModel2 = c12829h.f45412b;
                libraryViewModel3 = c12829h.f45411a;
                C8541r.m11034b(objM19376a);
            }
            libraryViewModel2.isDownloadsEmpty = ((Boolean) objM19376a).booleanValue();
            this = libraryViewModel3;
            return Boolean.valueOf(this.isLibraryEmpty);
        }
        C8541r.m11034b(objM19376a);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).mo15094r()) {
            AbstractC25927m<Boolean> abstractC25927mIsRecentlyAddedEmpty = LibraryQueryHelper.isRecentlyAddedEmpty();
            c12829h.f45411a = this;
            c12829h.f45412b = this;
            c12829h.f45415e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mIsRecentlyAddedEmpty, c12829h);
            if (objM19376a != enumC18475a) {
                libraryViewModel = this;
            }
            return enumC18475a;
        }
        return Boolean.valueOf(this.isLibraryEmpty);
        this.isLibraryEmpty = ((Boolean) objM19376a).booleanValue();
        AbstractC25927m<Boolean> abstractC25927mIsEntityEmpty = LibraryQueryHelper.isEntityEmpty(LibrarySections.DOWNLOADED, libraryViewModel.getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC);
        c12829h.f45411a = libraryViewModel;
        c12829h.f45412b = libraryViewModel;
        c12829h.f45415e = 2;
        objM19376a = C15515P0.m19376a(abstractC25927mIsEntityEmpty, c12829h);
        if (objM19376a != enumC18475a) {
            libraryViewModel2 = libraryViewModel;
            libraryViewModel3 = libraryViewModel2;
            libraryViewModel2.isDownloadsEmpty = ((Boolean) objM19376a).booleanValue();
            this = libraryViewModel3;
            return Boolean.valueOf(this.isLibraryEmpty);
        }
        return enumC18475a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isServiceDownloading() {
        return ((Boolean) this.isServiceDownloading.getValue()).booleanValue();
    }

    public final InterfaceC4899x0<Boolean> isSubscriberEnabled() {
        return this.isSubscriberEnabled;
    }

    public final void loadEntirePageContents(AbstractC10525l svPinQueryResults, List<? extends LibrarySections> librarySections, AbstractC10525l svQueryResults, boolean isTablet) {
        AbstractC10525l abstractC10525l;
        C19981l.m26525g(svPinQueryResults, "svPinQueryResults");
        C19981l.m26525g(librarySections, "librarySections");
        C19981l.m26525g(svQueryResults, "svQueryResults");
        LibraryState currentLibraryState = getCurrentLibraryState();
        svQueryResults.getItemCount();
        Objects.toString(currentLibraryState);
        if (!svQueryResults.m15162h() && svQueryResults != (abstractC10525l = this.recentsQueryResult)) {
            this.recentsQueryResultToRelease = abstractC10525l;
            this.recentsQueryResult = svQueryResults;
            this.svQueryResultVersionNumber = svQueryResults.m15166l();
        }
        LibraryState currentLibraryState2 = getCurrentLibraryState();
        if (currentLibraryState2 != null) {
            if (currentLibraryState2 == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                currentLibraryState2 = null;
            }
            if (currentLibraryState2 != null) {
                C19412Y.m25748r(librarySections, currentLibraryState2);
            }
        }
        boolean z10 = this.userStatusUpdatedDirtyFlag;
        if (!isTablet && z10) {
            AbstractC10525l abstractC10525l2 = this.recentsQueryResultToRelease;
            if (abstractC10525l2 != null) {
                abstractC10525l2.release();
            }
            this.userStatusUpdatedDirtyFlag = false;
        }
        updatePage(svPinQueryResults, svQueryResults, librarySections, isTablet);
    }

    public final void notifyHeadersChanged(List<LibrarySections> displayHeaders) {
        C19981l.m26525g(displayHeaders, "displayHeaders");
        ExtensionsKt.m19318x(this.headersLiveData, displayHeaders);
    }

    public final void notifyLibraryLoaderDataChanged(C12889G libraryLoaderData) {
        this._libraryLoaderState.setValue(libraryLoaderData);
    }

    public final void notifyLibraryLoadingErrorChanged(C12891H libraryLoadingError) {
        this._libraryLoadingErrorState.setValue(libraryLoadingError);
    }

    public final void notifyModeChanged(LibraryStateInterpretor.State interpreterState) {
        C19981l.m26525g(interpreterState, "interpreterState");
        notifyModeChanged$default(this, interpreterState.isLibrarySectionEditMode(), interpreterState.isAddMusicMode(), interpreterState.isDownloadMode(), false, 8, null);
    }

    public final void notifyPinItemsChanged(List<? extends MediaEntity> pins) {
        C19981l.m26525g(pins, "pins");
        C4101g.m6221c(C9161c0.m12808a(this), new C12830i(InterfaceC4046D.a.f13735a), null, new C12831j(pins, this, null), 2);
    }

    public final void notifyProgressBannerChanged(C12851a bannerProgress) {
        ExtensionsKt.m19318x(this.bannerProgressLiveData, bannerProgress);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        AbstractC10525l abstractC10525l = this.recentsQueryResult;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        this.recentsQueryResult = null;
        AbstractC10525l abstractC10525l2 = this.recentsQueryResultToRelease;
        if (abstractC10525l2 != null) {
            abstractC10525l2.release();
        }
        this.recentsQueryResultToRelease = null;
        AbstractC10525l abstractC10525l3 = this.pinsQueryResult;
        if (abstractC10525l3 != null) {
            abstractC10525l3.release();
        }
        this.pinsQueryResult = null;
        this.activityLevelAttributesReaderWriterInterface = null;
        this.notifyActivityOfChanges = null;
        this.userSelectedSections = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryRepresentativeAlbumContent$app_fuseRelease(Album album, Continuation<? super CollectionItemView> continuation) throws Exception {
        C12832k c12832k;
        if (continuation instanceof C12832k) {
            c12832k = (C12832k) continuation;
            int i10 = c12832k.f45421c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12832k.f45421c = i10 - Integer.MIN_VALUE;
            } else {
                c12832k = new C12832k(continuation);
            }
        } else {
            c12832k = new C12832k(continuation);
        }
        Object objM19376a = c12832k.f45419a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12832k.f45421c;
        CollectionItemView itemAtIndex = null;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).mo15094r()) {
                    MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
                    C3651d.b bVar = C3651d.b.ID_TYPE_PID;
                    LibraryAttributes libraryAttributes = album.getLibraryAttributes();
                    AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = ((C10503a) mediaLibraryM15114d0).mo15063C(new C3651d(enumC10500e, bVar, albumLibraryAttributes != null ? albumLibraryAttributes.getRepresentativeItemPersistentId() : 0L), null);
                    c12832k.f45421c = 1;
                    objM19376a = C15515P0.m19376a(abstractC25927mMo15063C, c12832k);
                    if (objM19376a == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return itemAtIndex;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
            C19981l.m26522d(objM19376a);
            AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
            itemAtIndex = abstractC10525l.getItemCount() == 1 ? abstractC10525l.getItemAtIndex(0) : null;
            abstractC10525l.release();
        } catch (C0076b unused) {
        }
        return itemAtIndex;
    }

    public final Object recreateMediaLibraryInstance$app_fuseRelease(Continuation<? super SVMediaError> continuation) {
        AbstractC25927m<SVMediaError> abstractC25927mM32292f;
        if (C10503a.m15114d0() == null) {
            abstractC25927mM32292f = createInstance();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            abstractC25927mM32292f = C10503a.m15112Y(AppleMusicApplication.C10541a.m15193a()).m32292f(new C12833l());
        }
        return C15515P0.m19376a(abstractC25927mM32292f, continuation);
    }

    public final void refreshHeaders() {
        List<LibrarySections> value = this.headersLiveData.getValue();
        if (value != null) {
            ExtensionsKt.m19318x(this.headersLiveData, value);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object reinitializeMediaLibraryInstance$app_fuseRelease(Continuation<? super SVMediaError> continuation) throws Exception {
        C12834m c12834m;
        if (continuation instanceof C12834m) {
            c12834m = (C12834m) continuation;
            int i10 = c12834m.f45425c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12834m.f45425c = i10 - Integer.MIN_VALUE;
            } else {
                c12834m = new C12834m(continuation);
            }
        } else {
            c12834m = new C12834m(continuation);
        }
        Object objM19376a = c12834m.f45423a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12834m.f45425c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return new SVMediaError(SVMediaError.EnumC10513a.InvalidMLInstance);
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AbstractC25927m<SVMediaError> abstractC25927mM15122c0 = ((C10503a) mediaLibraryM15114d0).m15122c0(AppleMusicApplication.C10541a.m15193a());
            c12834m.f45425c = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mM15122c0, c12834m);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    public final void removePinItemFromCache(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        InterfaceC4871j0<List<MediaEntity>> interfaceC4871j0 = this._libraryPins;
        ArrayList arrayListM14428O0 = C10083v.m14428O0(interfaceC4871j0.getValue());
        arrayListM14428O0.remove(mediaEntity);
        interfaceC4871j0.setValue(arrayListM14428O0);
    }

    public final void setIgnoreAllLibraryImportUpdates(boolean z10) {
        if (this.ignoreAllLibraryImportUpdates != z10) {
            this.ignoreAllLibraryImportUpdates = z10;
        }
    }

    public final void setRemainingDownloadsCount(int i10) {
        this.remainingDownloadsCount.mo31949f(i10);
    }

    public final void setServiceDownloading(boolean z10) {
        this.isServiceDownloading.setValue(Boolean.valueOf(z10));
    }

    public final void setSubscriberEnabled(boolean isSubscriberEnabled) {
        this._isSubscriberEnabled.setValue(Boolean.valueOf(isSubscriberEnabled));
    }

    public final void unpinItem(MediaEntity mediaEntity, boolean inEditMode, InterfaceC21222a<Unit> onSuccess) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), new C12835n(InterfaceC4046D.a.f13735a), null, new C12836o(mediaEntity, inEditMode, onSuccess, null), 2);
    }

    public final void updatePinItemAction(MediaEntity mediaEntity, int newPinAction) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), new C12837p(InterfaceC4046D.a.f13735a), null, new C12838q(mediaEntity, newPinAction, null), 2);
    }

    public final void updatePinItemNewPositions() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || ((C10503a) mediaLibraryM15114d0).isReady()) {
            C4101g.m6221c(C9161c0.m12808a(this), new C12839r(InterfaceC4046D.a.f13735a), null, new C12840s(null), 2);
        }
    }

    public final void updatePullToRefreshState(boolean isRefreshing) {
        this._libraryRefreshingSate.setValue(Boolean.valueOf(isRefreshing));
    }

    public final void notifyModeChanged(boolean isEditCategoryMode, boolean isAddMusicMode, boolean isDownloadMode, boolean isLibraryPinEditMode) {
        ExtensionsKt.m19318x(this.titlesLiveData, new C12783I(isEditCategoryMode, isAddMusicMode, isLibraryPinEditMode));
        ExtensionsKt.m19318x(this.libraryStateLiveData, notifyModeChanged$lambda$12(isLibraryPinEditMode, isEditCategoryMode, isAddMusicMode, isDownloadMode, this));
    }
}

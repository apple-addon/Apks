package com.apple.android.music.library2;

import C9.C1012e;
import Nj.C1699g;
import Qj.C1831f;
import Qj.InterfaceC1832g;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.U0;
import com.apple.android.music.V0;
import com.apple.android.music.W0;
import com.apple.android.music.X0;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.AbstractC3139c;
import p202ja.C5107c;
import p202ja.Y;
import p506z0.A0;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ç\u00012\u00020\u0001:\u0002è\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\"¢\u0006\u0004\b&\u0010$J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\"¢\u0006\u0004\b(\u0010$J\u0010\u0010\u0018\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0018\u0010)J#\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b+\u0010,J3\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020-2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010/\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u00020-H\u0080@¢\u0006\u0004\b2\u0010)J\u0010\u00105\u001a\u00020-H\u0080@¢\u0006\u0004\b4\u0010)J,\u00109\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0080@¢\u0006\u0004\b7\u00108J\u0010\u0010<\u001a\u00020:H\u0080@¢\u0006\u0004\b;\u0010)J\u001a\u0010B\u001a\u0004\u0018\u00010?2\u0006\u0010>\u001a\u00020=H\u0080@¢\u0006\u0004\b@\u0010AJ\u0010\u0010D\u001a\u00020:H\u0080@¢\u0006\u0004\bC\u0010)J\u001b\u0010G\u001a\u00020\n2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001b0E¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\n¢\u0006\u0004\bI\u0010\u0017J\u0015\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010E¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\n2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\bM\u0010HJ\u0015\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ/\u0010P\u001a\u00020\n2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\b\b\u0002\u0010U\u001a\u00020\b¢\u0006\u0004\bP\u0010VJ\u001b\u0010Y\u001a\u00020\n2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001a¢\u0006\u0004\bY\u0010HJ\u0017\u0010\\\u001a\u00020\n2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\n2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\n2\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\u00020\n2\u0006\u0010f\u001a\u00020W¢\u0006\u0004\bg\u0010hJ\u001b\u0010j\u001a\u00020\n2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020W0\u001a¢\u0006\u0004\bj\u0010HJ\r\u0010k\u001a\u00020\n¢\u0006\u0004\bk\u0010\u0017J3\u0010o\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\b\b\u0002\u0010l\u001a\u00020\b2\u0012\b\u0002\u0010n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010m¢\u0006\u0004\bo\u0010pJ\u001d\u0010s\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\u0006\u0010r\u001a\u00020q¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020\b¢\u0006\u0004\bu\u0010\u001fJ\u0015\u0010w\u001a\u00020\n2\u0006\u0010v\u001a\u00020\b¢\u0006\u0004\bw\u0010\fJ\u000f\u0010x\u001a\u00020\nH\u0014¢\u0006\u0004\bx\u0010\u0017J\u001d\u0010}\u001a\u00020\n2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\u007f\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J<\u0010\u0085\u0001\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J7\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0E2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\b2\u0007\u0010\u0087\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J \u0010\u008b\u0001\u001a\u00020\n2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0EH\u0002¢\u0006\u0005\b\u008b\u0001\u0010HJ \u0010\u008d\u0001\u001a\u00020\n2\r\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u001aH\u0002¢\u0006\u0005\b\u008d\u0001\u0010HJ2\u0010\u0091\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J2\u0010\u0093\u0001\u001a\u00028\u0001\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R0\u0010\u009a\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u009a\u0001\u0010\u0096\u0001\u001a\u0005\b\u009b\u0001\u0010\u001f\"\u0005\b\u009c\u0001\u0010\fR\u0017\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0096\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0096\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0096\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¦\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001R\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R.\u0010¬\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\b0\u0090\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010°\u0001\u001a\u0012\u0012\r\u0012\u000b ¯\u0001*\u0004\u0018\u00010\u00130\u00130®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R$\u0010²\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0E0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010±\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010±\u0001R$\u0010µ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010±\u0001R \u0010¶\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010±\u0001R\u001e\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\n0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010±\u0001R1\u0010»\u0001\u001a\u00020\b2\u0007\u0010¸\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\b»\u0001\u0010\u001f\"\u0005\b¼\u0001\u0010\fR3\u0010Ã\u0001\u001a\u00020q2\u0007\u0010¸\u0001\u001a\u00020q8F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R)\u0010Æ\u0001\u001a\u0014\u0012\u0004\u0012\u00020W0Ä\u0001j\t\u0012\u0004\u0012\u00020W`Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R$\u0010É\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R(\u0010Ì\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0Ë\u00018\u0006¢\u0006\u000f\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0005\b5\u0010Î\u0001R\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ê\u0001R \u0010v\u001a\t\u0012\u0004\u0012\u00020\b0Ë\u00018\u0006¢\u0006\u000e\n\u0005\bv\u0010Í\u0001\u001a\u0005\bv\u0010Î\u0001R \u0010Ð\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ê\u0001R%\u0010Ñ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Í\u0001\u001a\u0006\bÒ\u0001\u0010Î\u0001R \u0010Ó\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ê\u0001R%\u0010Ô\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Í\u0001\u001a\u0006\bÕ\u0001\u0010Î\u0001R\u001e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020\b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010Ê\u0001R#\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\b0Ë\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010Í\u0001\u001a\u0006\bØ\u0001\u0010Î\u0001R\u001b\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130Ù\u00018F¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R!\u0010Þ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0E0Ù\u00018F¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Û\u0001R!\u0010à\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0Ù\u00018F¢\u0006\b\u001a\u0006\bß\u0001\u0010Û\u0001R\u001c\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ù\u00018F¢\u0006\b\u001a\u0006\bá\u0001\u0010Û\u0001R\u001d\u0010ä\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0Ù\u00018F¢\u0006\b\u001a\u0006\bã\u0001\u0010Û\u0001R\u001b\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\n0Ù\u00018F¢\u0006\b\u001a\u0006\bå\u0001\u0010Û\u0001¨\u0006é\u0001"}, d2 = {"Lcom/apple/android/music/library2/LibraryViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedState", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "isRefreshing", "", "updatePullToRefreshState", "(Z)V", "Lcom/apple/android/music/viewmodel/b;", "activityAttributesReaderWriter", "Lcom/apple/android/music/viewmodel/c;", "activityChangesNotifier", "init", "(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "forceNextLibraryRecentsRequery", "()V", "isLibraryEmpty", "isTablet", "", "Lcom/apple/android/music/library/model/LibrarySections;", "getUserSelectedSectionHeaders", "(ZZ)Ljava/util/List;", "hasDownloadedContent", "()Z", "isAddMusicToPlaylistMode", "isDownloadedMusicMode", "LQj/g;", "getMediaLibraryCreationFlow", "()LQj/g;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "getMediaLibraryInitializedFlow", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "getMediaLibraryUpdateFlow", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "librarySections", "initializeEmptyLibraryPage", "(Ljava/util/List;Z)V", "Lcom/apple/android/medialibrary/results/l;", "svPinQueryResults", "svQueryResults", "loadEntirePageContents", "(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Z)V", "getLibraryRecents$app_fuseRelease", "getLibraryRecents", "getLibraryPins$app_fuseRelease", "getLibraryPins", "currentSectionHeaders", "getSectionHeaderList$app_fuseRelease", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSectionHeaderList", "Lcom/apple/android/medialibrary/results/SVMediaError;", "reinitializeMediaLibraryInstance$app_fuseRelease", "reinitializeMediaLibraryInstance", "Lcom/apple/android/music/mediaapi/models/Album;", LookupType.ITEM, "Lcom/apple/android/music/model/CollectionItemView;", "queryRepresentativeAlbumContent$app_fuseRelease", "(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRepresentativeAlbumContent", "recreateMediaLibraryInstance$app_fuseRelease", "recreateMediaLibraryInstance", "", "displayHeaders", "notifyHeadersChanged", "(Ljava/util/List;)V", "refreshHeaders", "getCurrentSectionHeaders", "()Ljava/util/List;", "list", "commitChangesToLibrarySections", "Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;", "interpreterState", "notifyModeChanged", "(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V", "isEditCategoryMode", "isAddMusicMode", "isDownloadMode", "isLibraryPinEditMode", "(ZZZZ)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pins", "notifyPinItemsChanged", "Lcom/apple/android/music/library2/a;", "bannerProgress", "notifyProgressBannerChanged", "(Lcom/apple/android/music/library2/a;)V", "Lcom/apple/android/music/library3/G;", "libraryLoaderData", "notifyLibraryLoaderDataChanged", "(Lcom/apple/android/music/library3/G;)V", "Lcom/apple/android/music/library3/H;", "libraryLoadingError", "notifyLibraryLoadingErrorChanged", "(Lcom/apple/android/music/library3/H;)V", "mediaEntity", "removePinItemFromCache", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "newLibItemPositions", "cacheNewItemPositions", "updatePinItemNewPositions", "inEditMode", "Lkotlin/Function0;", "onSuccess", "unpinItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V", "", "newPinAction", "updatePinItemAction", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "isCommitingEditPinChanges", "isSubscriberEnabled", "setSubscriberEnabled", "onCleared", "Landroid/content/Context;", "context", "", "parentPid", "createNewPlaylist", "(Landroid/content/Context;J)V", "section", "showDownloadedSection", "(Lcom/apple/android/music/library/model/LibrarySections;)Z", "Lzh/m;", "createInstance", "()Lzh/m;", "updatePage", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V", "isLibraryPinsEmpty", "generateHeadersToDisplay", "(Ljava/util/List;ZZ)Ljava/util/List;", "sectionsList", "commitPersistedSections", "recents", "notifyRecentItemsChanged", "F", "S", "Landroid/util/Pair;", "component1", "(Landroid/util/Pair;)Ljava/lang/Object;", "component2", "Landroidx/lifecycle/SavedStateHandle;", "forceRequeryRecentDownloads", "Z", "previousLibraryStateObserved", "Lcom/apple/android/music/library/model/LibraryState;", "value", "ignoreAllLibraryImportUpdates", "getIgnoreAllLibraryImportUpdates", "setIgnoreAllLibraryImportUpdates", "isDownloadsEmpty", "userStatusUpdatedDirtyFlag", "activityLevelAttributesReaderWriterInterface", "Lcom/apple/android/music/viewmodel/b;", "notifyActivityOfChanges", "Lcom/apple/android/music/viewmodel/c;", "svQueryResultVersionNumber", "I", "recentsQueryResult", "Lcom/apple/android/medialibrary/results/l;", "pinsQueryResult", "recentsQueryResultToRelease", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCommitingEditChanges", "Ljava/util/concurrent/atomic/AtomicBoolean;", "userSelectedSections", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "libraryStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "headersLiveData", "Lcom/apple/android/music/library2/I;", "titlesLiveData", "recentItemsLiveData", "bannerProgressLiveData", "showLibraryBottomSheetEditMenuLiveData", "<set-?>", "isServiceDownloading$delegate", "Lz0/t0;", "isServiceDownloading", "setServiceDownloading", "remainingDownloadsCount$delegate", "Lz0/r0;", "getRemainingDownloadsCount", "()I", "setRemainingDownloadsCount", "(I)V", "remainingDownloadsCount", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originalPinnedItemList", "Ljava/util/ArrayList;", "LQj/j0;", "_libraryPins", "LQj/j0;", "LQj/x0;", "libraryPins", "LQj/x0;", "()LQj/x0;", "_isSubscriberEnabled", "_libraryLoaderState", "libraryLoaderState", "getLibraryLoaderState", "_libraryLoadingErrorState", "libraryLoadingErrorState", "getLibraryLoadingErrorState", "_libraryRefreshingSate", "libraryRefreshingState", "getLibraryRefreshingState", "Landroidx/lifecycle/H;", "getLibraryStateLiveResult", "()Landroidx/lifecycle/H;", "libraryStateLiveResult", "getHeadersLiveResult", "headersLiveResult", "getRecentItemsLiveResult", "recentItemsLiveResult", "getTitlesLiveResult", "titlesLiveResult", "getBannerProgressLiveResult", "bannerProgressLiveResult", "getShowLibraryBottomSheetEditMenuLiveResult", "showLibraryBottomSheetEditMenuLiveResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryViewModel extends AndroidViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final String LOG_DOUBLE_LINE_SEPARATOR = "======================================";
    public static final int RECENTLY_ADDED_LIST_SIZE = 66;
    private static final String SAVED_LIBRARY_STATE = "LibraryViewModel.SAVED_LIBRARY_STATE";
    private static final String TAG = "LibraryViewModel";
    private final j0<Boolean> _isSubscriberEnabled;
    private final j0<com.apple.android.music.library3.G> _libraryLoaderState;
    private final j0<com.apple.android.music.library3.H> _libraryLoadingErrorState;
    private final j0<List<MediaEntity>> _libraryPins;
    private final j0<Boolean> _libraryRefreshingSate;
    private com.apple.android.music.viewmodel.b activityLevelAttributesReaderWriterInterface;
    private final MutableLiveData<C3643a> bannerProgressLiveData;
    private boolean forceRequeryRecentDownloads;
    private final MutableLiveData<List<LibrarySections>> headersLiveData;
    private boolean ignoreAllLibraryImportUpdates;
    private final AtomicBoolean isCommitingEditChanges;
    private boolean isDownloadsEmpty;
    private boolean isLibraryEmpty;

    /* JADX INFO: renamed from: isServiceDownloading$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isServiceDownloading;
    private final x0<Boolean> isSubscriberEnabled;
    private final x0<com.apple.android.music.library3.G> libraryLoaderState;
    private final x0<com.apple.android.music.library3.H> libraryLoadingErrorState;
    private final x0<List<MediaEntity>> libraryPins;
    private final x0<Boolean> libraryRefreshingState;
    private final MutableLiveData<LibraryState> libraryStateLiveData;
    private com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    private final ArrayList<MediaEntity> originalPinnedItemList;
    private com.apple.android.medialibrary.results.l pinsQueryResult;
    private LibraryState previousLibraryStateObserved;
    private final MutableLiveData<List<MediaEntity>> recentItemsLiveData;
    private com.apple.android.medialibrary.results.l recentsQueryResult;
    private com.apple.android.medialibrary.results.l recentsQueryResultToRelease;

    /* JADX INFO: renamed from: remainingDownloadsCount$delegate, reason: from kotlin metadata */
    private final InterfaceC6996r0 remainingDownloadsCount;
    private final SavedStateHandle savedState;
    private final MutableLiveData<Unit> showLibraryBottomSheetEditMenuLiveData;
    private int svQueryResultVersionNumber;
    private final MutableLiveData<I> titlesLiveData;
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
        public final java.lang.Object a(java.util.List r12, p150gi.c r13) {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.library2.LibraryViewModel.Companion.a(java.util.List, gi.c):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f44170a = C4609h0.e(LibrarySections.values());
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {598}, m = "getLibraryPins$app_fuseRelease")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44171a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44173c;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f44171a = obj;
            this.f44173c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.getLibraryPins$app_fuseRelease(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {591}, m = "getLibraryRecents$app_fuseRelease")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44174a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44176c;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f44174a = obj;
            this.f44176c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.getLibraryRecents$app_fuseRelease(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$getMediaLibraryCreationFlow$1", f = "LibraryViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44177a;

        public e() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(2, continuation);
            eVar.f44177a = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return ((e) create(bool, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            Boolean bool = (Boolean) this.f44177a;
            String unused = LibraryViewModel.TAG;
            return Boolean.valueOf(!bool.booleanValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$getMediaLibraryInitializedFlow$1", f = "LibraryViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<MediaLibrary.MediaLibraryState, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44178a;

        public f() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(2, continuation);
            fVar.f44178a = obj;
            return fVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaLibrary.MediaLibraryState mediaLibraryState, Continuation<? super Boolean> continuation) {
            return ((f) create(mediaLibraryState, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(((MediaLibrary.MediaLibraryState) this.f44178a) != MediaLibrary.MediaLibraryState.INITIALIZED);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {608}, m = "getSectionHeaderList$app_fuseRelease")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44179a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44181c;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f44179a = obj;
            this.f44181c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.getSectionHeaderList$app_fuseRelease(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {BR.widthPercent, 464}, m = "isLibraryEmpty")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LibraryViewModel f44182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LibraryViewModel f44183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f44184c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f44186e;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f44184c = obj;
            this.f44186e |= Integer.MIN_VALUE;
            return LibraryViewModel.this.isLibraryEmpty(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$notifyPinItemsChanged$2", f = "LibraryViewModel.kt", l = {930}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<MediaEntity> f44188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LibraryViewModel f44189c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(List<? extends MediaEntity> list, LibraryViewModel libraryViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f44188b = list;
            this.f44189c = libraryViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f44188b, this.f44189c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44187a;
            List<MediaEntity> list = this.f44188b;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    Companion companion = LibraryViewModel.INSTANCE;
                    this.f44187a = 1;
                    if (companion.a(list, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
            } catch (A6.b unused) {
                String unused2 = LibraryViewModel.TAG;
            }
            String unused3 = LibraryViewModel.TAG;
            String unused4 = LibraryViewModel.TAG;
            String unused5 = LibraryViewModel.TAG;
            int i11 = 0;
            for (Object obj2 : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p042bi.o.z();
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
            this.f44189c._libraryPins.setValue(list);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {635}, m = "queryRepresentativeAlbumContent$app_fuseRelease")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44190a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44192c;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f44190a = obj;
            this.f44192c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.queryRepresentativeAlbumContent$app_fuseRelease(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l<T, R> implements Dh.g {
        public l() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            SVMediaError svMediaError = (SVMediaError) obj;
            kotlin.jvm.internal.l.g(svMediaError, "svMediaError");
            String unused = LibraryViewModel.TAG;
            SVMediaError.a aVarCode = svMediaError.code();
            p202ja.J.h();
            Objects.toString(aVarCode);
            return LibraryViewModel.this.createInstance();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {618}, m = "reinitializeMediaLibraryInstance$app_fuseRelease")
    public static final class m extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f44194a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44196c;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f44194a = obj;
            this.f44196c |= Integer.MIN_VALUE;
            return LibraryViewModel.this.reinitializeMediaLibraryInstance$app_fuseRelease(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$unpinItem$2", f = "LibraryViewModel.kt", l = {1081}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CollectionItemView f44197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f44198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f44200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f44201e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(MediaEntity mediaEntity, boolean z10, p308oi.a<Unit> aVar, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f44199c = mediaEntity;
            this.f44200d = z10;
            this.f44201e = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.f44199c, this.f44200d, this.f44201e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            CollectionItemView collectionItemView;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44198b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                System.currentTimeMillis();
                CollectionItemView collectionItemView2 = this.f44199c.toCollectionItemView(null, false);
                M6.d dVarA = M6.d.a(collectionItemView2);
                if (dVarA != null) {
                    dVarA.f(0);
                    dVarA.g(3);
                    if (this.f44200d) {
                        dVarA.f12307a.get().setPinEditMode(true);
                    }
                }
                if (collectionItemView2 != null) {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 == null) {
                        return Unit.f62964a;
                    }
                    p522zh.m<com.apple.android.medialibrary.results.c> mVarS = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).s(Bd.c.l(dVarA), Bd.c.l(collectionItemView2));
                    this.f44197a = collectionItemView2;
                    this.f44198b = 1;
                    Object objA = P0.a(mVarS, this);
                    if (objA == aVar) {
                        return aVar;
                    }
                    collectionItemView = collectionItemView2;
                    obj = objA;
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collectionItemView = this.f44197a;
            p020ai.r.b(obj);
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            if (((com.apple.android.medialibrary.results.c) obj).f37816a.code() == SVMediaError.a.NoError) {
                String unused = LibraryViewModel.TAG;
                collectionItemView.getTitle();
                collectionItemView.getId();
                System.currentTimeMillis();
                p308oi.a<Unit> aVar2 = this.f44201e;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
            } else {
                Nj.K.c(Log.e(LibraryViewModel.TAG, "Unpinned item failed!! Title: " + collectionItemView.getTitle() + " Id: " + collectionItemView.getId()));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemAction$2", f = "LibraryViewModel.kt", l = {1125}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CollectionItemView f44202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f44203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f44205d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(MediaEntity mediaEntity, int i10, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f44204c = mediaEntity;
            this.f44205d = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f44204c, this.f44205d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            CollectionItemView collectionItemView;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44203b;
            MediaEntity mediaEntity = this.f44204c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                CollectionItemView collectionItemView2 = mediaEntity.toCollectionItemView(null, false);
                M6.d dVarA = M6.d.a(collectionItemView2);
                if (dVarA != null) {
                    dVarA.f(this.f44205d);
                    dVarA.g(4);
                }
                if (collectionItemView2 != null) {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 == null) {
                        return Unit.f62964a;
                    }
                    p522zh.m<com.apple.android.medialibrary.results.c> mVarS = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).s(Bd.c.l(dVarA), Bd.c.l(collectionItemView2));
                    this.f44202a = collectionItemView2;
                    this.f44203b = 1;
                    Object objA = P0.a(mVarS, this);
                    if (objA == aVar) {
                        return aVar;
                    }
                    obj = objA;
                    collectionItemView = collectionItemView2;
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collectionItemView = this.f44202a;
            p020ai.r.b(obj);
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            if (((com.apple.android.medialibrary.results.c) obj).f37816a.code() == SVMediaError.a.NoError) {
                String unused = LibraryViewModel.TAG;
                collectionItemView.getTitle();
                collectionItemView.getId();
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes != null) {
                    new Integer(libraryAttributes.getPinAction());
                }
                P9.f.a(new P9.e(com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY, 0));
            } else {
                Nj.K.c(Log.e(LibraryViewModel.TAG, "Updated pin status item failed!! Title: " + collectionItemView.getTitle() + " Id: " + collectionItemView.getId()));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = LibraryViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemNewPositions$2", f = "LibraryViewModel.kt", l = {1025}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44206a;

        public s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryViewModel.this.new s(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44206a;
            LibraryViewModel libraryViewModel = LibraryViewModel.this;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    libraryViewModel.isCommitingEditChanges.set(true);
                    String unused = LibraryViewModel.TAG;
                    String unused2 = LibraryViewModel.TAG;
                    String unused3 = LibraryViewModel.TAG;
                    int i11 = 0;
                    for (Object obj2 : (Iterable) libraryViewModel._libraryPins.getValue()) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            p042bi.o.z();
                            throw null;
                        }
                        MediaEntity mediaEntity = (MediaEntity) obj2;
                        String unused4 = LibraryViewModel.TAG;
                        mediaEntity.getTitle();
                        mediaEntity.getPersistentId();
                        mediaEntity.getId();
                        i11 = i12;
                    }
                    F9.q qVar = F9.q.f4134a;
                    ArrayList arrayList = libraryViewModel.originalPinnedItemList;
                    List<MediaEntity> value = libraryViewModel.getLibraryPins().getValue();
                    this.f44206a = 1;
                    if (qVar.b(arrayList, value, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                String unused5 = LibraryViewModel.TAG;
                libraryViewModel.originalPinnedItemList.size();
                Objects.toString(libraryViewModel.originalPinnedItemList);
                libraryViewModel.originalPinnedItemList.clear();
                libraryViewModel.isCommitingEditChanges.set(false);
                return Unit.f62964a;
            } catch (Throwable th2) {
                libraryViewModel.isCommitingEditChanges.set(false);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryViewModel(Application application, SavedStateHandle savedState) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        kotlin.jvm.internal.l.g(savedState, "savedState");
        this.savedState = savedState;
        LibraryState libraryState = LibraryState.NORMAL;
        this.previousLibraryStateObserved = libraryState;
        this.isCommitingEditChanges = new AtomicBoolean(false);
        LibraryState libraryState2 = (LibraryState) savedState.a(SAVED_LIBRARY_STATE);
        this.libraryStateLiveData = new MutableLiveData<>(libraryState2 != null ? libraryState2 : libraryState);
        this.headersLiveData = new MutableLiveData<>();
        this.titlesLiveData = new MutableLiveData<>();
        this.recentItemsLiveData = new MutableLiveData<>();
        this.bannerProgressLiveData = new MutableLiveData<>();
        this.showLibraryBottomSheetEditMenuLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.isServiceDownloading = C4.f.h(bool);
        this.remainingDownloadsCount = new A0(0);
        this.originalPinnedItemList = new ArrayList<>();
        y0 y0VarA = z0.a(p042bi.x.f36258a);
        this._libraryPins = y0VarA;
        this.libraryPins = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(bool);
        this._isSubscriberEnabled = y0VarA2;
        this.isSubscriberEnabled = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a(null);
        this._libraryLoaderState = y0VarA3;
        this.libraryLoaderState = Q0.f(y0VarA3);
        y0 y0VarA4 = z0.a(null);
        this._libraryLoadingErrorState = y0VarA4;
        this.libraryLoadingErrorState = Q0.f(y0VarA4);
        y0 y0VarA5 = z0.a(bool);
        this._libraryRefreshingSate = y0VarA5;
        this.libraryRefreshingState = Q0.f(y0VarA5);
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
        Y.r(arrayList, LibraryState.NORMAL);
    }

    private final <F, S> F component1(Pair<F, S> pair) {
        kotlin.jvm.internal.l.g(pair, "<this>");
        return (F) pair.first;
    }

    private final <F, S> S component2(Pair<F, S> pair) {
        kotlin.jvm.internal.l.g(pair, "<this>");
        return (S) pair.second;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p522zh.m<SVMediaError> createInstance() {
        SVMediaError sVMediaError;
        boolean zH = p202ja.J.h();
        boolean zO = Y.o();
        try {
            if (C5107c.g()) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                com.apple.android.medialibrary.library.a.Z(AppleMusicApplication.a.a(), new com.apple.android.music.download.b(), zH, AppleMusicApplication.a.b(), zO, AppleMusicApplication.a.c().f37877L, new X0(), new V0(), new U0(), new W0(), AppleMusicApplication.a.d());
            } else {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                com.apple.android.music.download.b bVar = new com.apple.android.music.download.b();
                AppleMusicApplication.d dVar = AppleMusicApplication.a.c().f37877L;
                X0 x10 = new X0();
                V0 v9 = new V0();
                U0 u9 = new U0();
                W0 w10 = new W0();
                PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlinD = AppleMusicApplication.a.d();
                com.apple.android.medialibrary.library.a aVar = com.apple.android.medialibrary.library.a.f37766E;
                synchronized (com.apple.android.medialibrary.library.a.class) {
                    com.apple.android.medialibrary.library.a.Z(contextA, bVar, zH, null, zO, dVar, x10, v9, u9, w10, playlistDialogJNIConnectorKotlinD);
                }
            }
            sVMediaError = new SVMediaError(SVMediaError.a.NoError);
        } catch (A6.b e10) {
            sVMediaError = e10.f328a;
        }
        return p522zh.m.g(sVMediaError);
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
        libraryViewModel.savedState.c(SAVED_LIBRARY_STATE, libraryState);
        return libraryState;
    }

    private final void notifyRecentItemsChanged(List<? extends MediaEntity> recents) {
        ExtensionsKt.x(this.recentItemsLiveData, recents);
    }

    private final boolean showDownloadedSection(LibrarySections section) {
        if (section != LibrarySections.DOWNLOADED) {
            return false;
        }
        Y.f60604a.getClass();
        return (((Boolean) Y.j().d(Y.f60606c, Boolean.FALSE)).booleanValue() || this.isDownloadsEmpty || this.isLibraryEmpty) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void unpinItem$default(LibraryViewModel libraryViewModel, MediaEntity mediaEntity, boolean z10, p308oi.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        libraryViewModel.unpinItem(mediaEntity, z10, aVar);
    }

    private final void updatePage(com.apple.android.medialibrary.results.l svPinQueryResults, com.apple.android.medialibrary.results.l svQueryResults, List<? extends LibrarySections> currentSectionHeaders, boolean isTablet) {
        notifyHeadersChanged(generateHeadersToDisplay(currentSectionHeaders, isTablet, svPinQueryResults != null && svPinQueryResults.getItemCount() == 0));
        ArrayList arrayList = new ArrayList();
        if (svPinQueryResults != null && svPinQueryResults.getItemCount() > 0) {
            int itemCount = svPinQueryResults.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = svPinQueryResults.getItemAtIndex(i10);
                if (itemAtIndex != null) {
                    arrayList.add(C1012e.i(itemAtIndex));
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
                    arrayList2.add(C1012e.i(itemAtIndex2));
                }
            }
        }
        notifyRecentItemsChanged(arrayList2);
    }

    public final void cacheNewItemPositions(List<? extends MediaEntity> newLibItemPositions) {
        kotlin.jvm.internal.l.g(newLibItemPositions, "newLibItemPositions");
        newLibItemPositions.size();
        this._libraryPins.setValue(p042bi.v.O0(newLibItemPositions));
    }

    public final void commitChangesToLibrarySections(List<? extends LibrarySections> list) {
        if (list == null) {
            list = (List) this.headersLiveData.getValue();
        }
        if (list != null) {
            ArrayList<LibrarySections> arrayListO0 = p042bi.v.O0(list);
            LibrarySections librarySections = LibrarySections.DOWNLOADED;
            if (!arrayListO0.contains(librarySections)) {
                arrayListO0.add(librarySections);
            }
            ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListO0, 10));
            for (LibrarySections librarySections2 : arrayListO0) {
                arrayList.add(new Pair(Integer.valueOf(librarySections2.getPosition()), Boolean.valueOf(librarySections2.isEnabled())));
            }
            Y.y(arrayList);
            commitPersistedSections(arrayListO0);
        }
    }

    public final void createNewPlaylist(Context context, long parentPid) {
        kotlin.jvm.internal.l.g(context, "context");
        Bundle bundle = new Bundle();
        ExtensionsKt.k(bundle, EnumC4181w0.NEW_PLAYLIST);
        bundle.putInt("launchMode", 2);
        bundle.putLong("intent_key_new_playlist_parent_pid", parentPid);
        M9.p.d(context, bundle.getInt("intent_destination_id", R.id.destination_none), bundle, 4);
    }

    public final void forceNextLibraryRecentsRequery() {
        this.forceRequeryRecentDownloads = true;
    }

    public final androidx.lifecycle.H<C3643a> getBannerProgressLiveResult() {
        return this.bannerProgressLiveData;
    }

    public final LibraryState getCurrentLibraryState() {
        return this.libraryStateLiveData.getValue();
    }

    public final List<LibrarySections> getCurrentSectionHeaders() {
        return this.headersLiveData.getValue();
    }

    public final androidx.lifecycle.H<List<LibrarySections>> getHeadersLiveResult() {
        return this.headersLiveData;
    }

    public final boolean getIgnoreAllLibraryImportUpdates() {
        return this.ignoreAllLibraryImportUpdates;
    }

    public final x0<com.apple.android.music.library3.G> getLibraryLoaderState() {
        return this.libraryLoaderState;
    }

    public final x0<com.apple.android.music.library3.H> getLibraryLoadingErrorState() {
        return this.libraryLoadingErrorState;
    }

    public final x0<List<MediaEntity>> getLibraryPins() {
        return this.libraryPins;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLibraryPins$app_fuseRelease(Continuation<? super com.apple.android.medialibrary.results.l> continuation) throws Exception {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f44173c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f44173c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.f44171a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f44173c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            p522zh.m<com.apple.android.medialibrary.results.l> libraryPins = new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryPins();
            cVar.f44173c = 1;
            objA = P0.a(libraryPins, cVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getLibraryRecents$app_fuseRelease(Continuation<? super com.apple.android.medialibrary.results.l> continuation) throws Exception {
        d dVar;
        p522zh.m<com.apple.android.medialibrary.results.l> libraryRecentlyAdded;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f44176c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f44176c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objA = dVar.f44174a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f44176c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            com.apple.android.medialibrary.results.l lVar = this.recentsQueryResult;
            if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES || lVar == null || lVar.h()) {
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                int iQ0 = mediaLibraryD0 != null ? (int) ((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0() : -1;
                if (getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC) {
                    MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                    if ((mediaLibraryD1 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD1).a0() : -1L) > (lVar != null ? lVar.k() : com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF)) {
                        this.forceRequeryRecentDownloads = true;
                    }
                }
                LibraryState currentLibraryState = getCurrentLibraryState();
                LibraryState libraryState = this.previousLibraryStateObserved;
                Objects.toString(currentLibraryState);
                Objects.toString(libraryState);
                if (this.forceRequeryRecentDownloads || iQ0 == 0 || this.svQueryResultVersionNumber != iQ0 || lVar == null || lVar.h() || this.previousLibraryStateObserved != getCurrentLibraryState()) {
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
                    libraryRecentlyAdded = p522zh.m.g(lVar);
                }
            } else {
                libraryRecentlyAdded = p522zh.m.g(lVar);
            }
            dVar.f44176c = 1;
            objA = P0.a(libraryRecentlyAdded, dVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        return objA;
    }

    public final x0<Boolean> getLibraryRefreshingState() {
        return this.libraryRefreshingState;
    }

    public final androidx.lifecycle.H<LibraryState> getLibraryStateLiveResult() {
        return this.libraryStateLiveData;
    }

    public final InterfaceC1832g<Boolean> getMediaLibraryCreationFlow() {
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        kotlin.jvm.internal.l.f(cVar, "libraryCreationObservable(...)");
        return new Qj.K(p515z9.j.a(cVar), new e(2, null));
    }

    public final InterfaceC1832g<MediaLibrary.MediaLibraryState> getMediaLibraryInitializedFlow() {
        Xh.c cVar;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return (mediaLibraryD0 == null || (cVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p) == null) ? C1831f.f16108a : new Qj.K(p515z9.j.a(cVar), new f(2, null));
    }

    public final InterfaceC1832g<UpdateLibraryEvent> getMediaLibraryUpdateFlow() {
        Xh.c cVar;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return (mediaLibraryD0 == null || (cVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37787q) == null) ? C1831f.f16108a : p515z9.j.a(cVar);
    }

    public final androidx.lifecycle.H<List<MediaEntity>> getRecentItemsLiveResult() {
        return this.recentItemsLiveData;
    }

    public final int getRemainingDownloadsCount() {
        return this.remainingDownloadsCount.p();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSectionHeaderList$app_fuseRelease(List<? extends LibrarySections> list, boolean z10, Continuation<? super List<? extends LibrarySections>> continuation) throws Exception {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f44181c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f44181c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objA = gVar.f44179a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f44181c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            p522zh.m<List<LibrarySections>> mVarG = (z10 && getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC) ? p522zh.m.g(list) : new LibraryQueryHelper(false).getSectionsToShow(list, getCurrentLibraryState());
            gVar.f44181c = 1;
            objA = P0.a(mVarG, gVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        return objA;
    }

    public final androidx.lifecycle.H<Unit> getShowLibraryBottomSheetEditMenuLiveResult() {
        return this.showLibraryBottomSheetEditMenuLiveData;
    }

    public final androidx.lifecycle.H<I> getTitlesLiveResult() {
        return this.titlesLiveData;
    }

    public final List<LibrarySections> getUserSelectedSectionHeaders(boolean isLibraryEmpty, boolean isTablet) {
        this.userSelectedSections = Y.l();
        LibraryState currentLibraryState = getCurrentLibraryState();
        List<? extends Pair<Integer, Boolean>> list = this.userSelectedSections;
        Objects.toString(currentLibraryState);
        Objects.toString(list);
        List<? extends Pair<Integer, Boolean>> list2 = this.userSelectedSections;
        if (list2 == null) {
            ArrayList arrayList = new ArrayList();
            Set<LibrarySections> defaultEnabledSections = LibrarySections.getDefaultEnabledSections(isTablet);
            p169hi.b bVar = b.f44170a;
            bVar.getClass();
            AbstractC3139c.b bVar2 = new AbstractC3139c.b();
            while (bVar2.hasNext()) {
                LibrarySections librarySections = (LibrarySections) bVar2.next();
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
        ArrayList arrayList4 = new ArrayList(p042bi.p.A(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList4.add((Integer) ((Pair) it.next()).first);
        }
        Set setR0 = p042bi.v.R0(arrayList4);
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
        p169hi.b bVar3 = b.f44170a;
        bVar3.getClass();
        AbstractC3139c.b bVar4 = new AbstractC3139c.b();
        while (bVar4.hasNext()) {
            LibrarySections librarySections2 = (LibrarySections) bVar4.next();
            if (!setR0.contains(Integer.valueOf(librarySections2.getPosition())) && !librarySections2.isHidden()) {
                librarySections2.setEnabled(false);
                arrayList3.add(librarySections2);
            }
        }
        return arrayList3;
    }

    public final boolean hasDownloadedContent() {
        return !this.isDownloadsEmpty;
    }

    public final LibraryViewModel init(com.apple.android.music.viewmodel.b activityAttributesReaderWriter, com.apple.android.music.viewmodel.c activityChangesNotifier) {
        kotlin.jvm.internal.l.g(activityAttributesReaderWriter, "activityAttributesReaderWriter");
        kotlin.jvm.internal.l.g(activityChangesNotifier, "activityChangesNotifier");
        this.activityLevelAttributesReaderWriterInterface = activityAttributesReaderWriter;
        this.notifyActivityOfChanges = activityChangesNotifier;
        return this;
    }

    public final void initializeEmptyLibraryPage(List<? extends LibrarySections> librarySections, boolean isTablet) {
        com.apple.android.medialibrary.results.l lVar;
        kotlin.jvm.internal.l.g(librarySections, "librarySections");
        com.apple.android.medialibrary.results.l lVar2 = this.recentsQueryResult;
        if ((lVar2 != null ? lVar2.getItemCount() : 0) > 0) {
            com.apple.android.medialibrary.results.l lVar3 = this.recentsQueryResultToRelease;
            if (lVar3 != null) {
                lVar3.release();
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
                Y.r(librarySections, currentLibraryState);
            }
        }
        if (!isTablet && this.userStatusUpdatedDirtyFlag && (lVar = this.recentsQueryResultToRelease) != null) {
            lVar.release();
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
        h hVar;
        LibraryViewModel libraryViewModel;
        LibraryViewModel libraryViewModel2;
        LibraryViewModel libraryViewModel3;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f44186e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f44186e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objA = hVar.f44184c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f44186e;
        if (i11 != 0) {
            if (i11 == 1) {
                this = hVar.f44183b;
                libraryViewModel = hVar.f44182a;
                p020ai.r.b(objA);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                libraryViewModel2 = hVar.f44183b;
                libraryViewModel3 = hVar.f44182a;
                p020ai.r.b(objA);
            }
            libraryViewModel2.isDownloadsEmpty = ((Boolean) objA).booleanValue();
            this = libraryViewModel3;
            return Boolean.valueOf(this.isLibraryEmpty);
        }
        p020ai.r.b(objA);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r()) {
            p522zh.m<Boolean> mVarIsRecentlyAddedEmpty = LibraryQueryHelper.isRecentlyAddedEmpty();
            hVar.f44182a = this;
            hVar.f44183b = this;
            hVar.f44186e = 1;
            objA = P0.a(mVarIsRecentlyAddedEmpty, hVar);
            if (objA != aVar) {
                libraryViewModel = this;
            }
            return aVar;
        }
        return Boolean.valueOf(this.isLibraryEmpty);
        this.isLibraryEmpty = ((Boolean) objA).booleanValue();
        p522zh.m<Boolean> mVarIsEntityEmpty = LibraryQueryHelper.isEntityEmpty(LibrarySections.DOWNLOADED, libraryViewModel.getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC);
        hVar.f44182a = libraryViewModel;
        hVar.f44183b = libraryViewModel;
        hVar.f44186e = 2;
        objA = P0.a(mVarIsEntityEmpty, hVar);
        if (objA != aVar) {
            libraryViewModel2 = libraryViewModel;
            libraryViewModel3 = libraryViewModel2;
            libraryViewModel2.isDownloadsEmpty = ((Boolean) objA).booleanValue();
            this = libraryViewModel3;
            return Boolean.valueOf(this.isLibraryEmpty);
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isServiceDownloading() {
        return ((Boolean) this.isServiceDownloading.getValue()).booleanValue();
    }

    public final x0<Boolean> isSubscriberEnabled() {
        return this.isSubscriberEnabled;
    }

    public final void loadEntirePageContents(com.apple.android.medialibrary.results.l svPinQueryResults, List<? extends LibrarySections> librarySections, com.apple.android.medialibrary.results.l svQueryResults, boolean isTablet) {
        com.apple.android.medialibrary.results.l lVar;
        kotlin.jvm.internal.l.g(svPinQueryResults, "svPinQueryResults");
        kotlin.jvm.internal.l.g(librarySections, "librarySections");
        kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
        LibraryState currentLibraryState = getCurrentLibraryState();
        svQueryResults.getItemCount();
        Objects.toString(currentLibraryState);
        if (!svQueryResults.h() && svQueryResults != (lVar = this.recentsQueryResult)) {
            this.recentsQueryResultToRelease = lVar;
            this.recentsQueryResult = svQueryResults;
            this.svQueryResultVersionNumber = svQueryResults.l();
        }
        LibraryState currentLibraryState2 = getCurrentLibraryState();
        if (currentLibraryState2 != null) {
            if (currentLibraryState2 == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                currentLibraryState2 = null;
            }
            if (currentLibraryState2 != null) {
                Y.r(librarySections, currentLibraryState2);
            }
        }
        boolean z10 = this.userStatusUpdatedDirtyFlag;
        if (!isTablet && z10) {
            com.apple.android.medialibrary.results.l lVar2 = this.recentsQueryResultToRelease;
            if (lVar2 != null) {
                lVar2.release();
            }
            this.userStatusUpdatedDirtyFlag = false;
        }
        updatePage(svPinQueryResults, svQueryResults, librarySections, isTablet);
    }

    public final void notifyHeadersChanged(List<LibrarySections> displayHeaders) {
        kotlin.jvm.internal.l.g(displayHeaders, "displayHeaders");
        ExtensionsKt.x(this.headersLiveData, displayHeaders);
    }

    public final void notifyLibraryLoaderDataChanged(com.apple.android.music.library3.G libraryLoaderData) {
        this._libraryLoaderState.setValue(libraryLoaderData);
    }

    public final void notifyLibraryLoadingErrorChanged(com.apple.android.music.library3.H libraryLoadingError) {
        this._libraryLoadingErrorState.setValue(libraryLoadingError);
    }

    public final void notifyModeChanged(LibraryStateInterpretor.State interpreterState) {
        kotlin.jvm.internal.l.g(interpreterState, "interpreterState");
        notifyModeChanged$default(this, interpreterState.isLibrarySectionEditMode(), interpreterState.isAddMusicMode(), interpreterState.isDownloadMode(), false, 8, null);
    }

    public final void notifyPinItemsChanged(List<? extends MediaEntity> pins) {
        kotlin.jvm.internal.l.g(pins, "pins");
        C1699g.c(c0.a(this), new i(Nj.D.a.f13561a), null, new j(pins, this, null), 2);
    }

    public final void notifyProgressBannerChanged(C3643a bannerProgress) {
        ExtensionsKt.x(this.bannerProgressLiveData, bannerProgress);
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        com.apple.android.medialibrary.results.l lVar = this.recentsQueryResult;
        if (lVar != null) {
            lVar.release();
        }
        this.recentsQueryResult = null;
        com.apple.android.medialibrary.results.l lVar2 = this.recentsQueryResultToRelease;
        if (lVar2 != null) {
            lVar2.release();
        }
        this.recentsQueryResultToRelease = null;
        com.apple.android.medialibrary.results.l lVar3 = this.pinsQueryResult;
        if (lVar3 != null) {
            lVar3.release();
        }
        this.pinsQueryResult = null;
        this.activityLevelAttributesReaderWriterInterface = null;
        this.notifyActivityOfChanges = null;
        this.userSelectedSections = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryRepresentativeAlbumContent$app_fuseRelease(Album album, Continuation<? super CollectionItemView> continuation) throws Exception {
        k kVar;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i10 = kVar.f44192c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f44192c = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objA = kVar.f44190a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f44192c;
        CollectionItemView itemAtIndex = null;
        try {
            if (i11 == 0) {
                p020ai.r.b(objA);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r()) {
                    MediaLibrary.e eVar = MediaLibrary.e.EntityTypeTrack;
                    M6.d.b bVar = M6.d.b.ID_TYPE_PID;
                    LibraryAttributes libraryAttributes = album.getLibraryAttributes();
                    AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                    p522zh.m<com.apple.android.medialibrary.results.l> mVarC = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(new M6.d(eVar, bVar, albumLibraryAttributes != null ? albumLibraryAttributes.getRepresentativeItemPersistentId() : 0L), null);
                    kVar.f44192c = 1;
                    objA = P0.a(mVarC, kVar);
                    if (objA == aVar) {
                        return aVar;
                    }
                }
                return itemAtIndex;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
            kotlin.jvm.internal.l.d(objA);
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objA;
            itemAtIndex = lVar.getItemCount() == 1 ? lVar.getItemAtIndex(0) : null;
            lVar.release();
        } catch (A6.b unused) {
        }
        return itemAtIndex;
    }

    public final Object recreateMediaLibraryInstance$app_fuseRelease(Continuation<? super SVMediaError> continuation) {
        p522zh.m<SVMediaError> mVarF;
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            mVarF = createInstance();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            mVarF = com.apple.android.medialibrary.library.a.Y(AppleMusicApplication.a.a()).f(new l());
        }
        return P0.a(mVarF, continuation);
    }

    public final void refreshHeaders() {
        List<LibrarySections> value = this.headersLiveData.getValue();
        if (value != null) {
            ExtensionsKt.x(this.headersLiveData, value);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object reinitializeMediaLibraryInstance$app_fuseRelease(Continuation<? super SVMediaError> continuation) throws Exception {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f44196c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f44196c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objA = mVar.f44194a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f44196c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return new SVMediaError(SVMediaError.a.InvalidMLInstance);
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            p522zh.m<SVMediaError> mVarC0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).c0(AppleMusicApplication.a.a());
            mVar.f44196c = 1;
            objA = P0.a(mVarC0, mVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        return objA;
    }

    public final void removePinItemFromCache(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        j0<List<MediaEntity>> j0Var = this._libraryPins;
        ArrayList arrayListO0 = p042bi.v.O0(j0Var.getValue());
        arrayListO0.remove(mediaEntity);
        j0Var.setValue(arrayListO0);
    }

    public final void setIgnoreAllLibraryImportUpdates(boolean z10) {
        if (this.ignoreAllLibraryImportUpdates != z10) {
            this.ignoreAllLibraryImportUpdates = z10;
        }
    }

    public final void setRemainingDownloadsCount(int i10) {
        this.remainingDownloadsCount.f(i10);
    }

    public final void setServiceDownloading(boolean z10) {
        this.isServiceDownloading.setValue(Boolean.valueOf(z10));
    }

    public final void setSubscriberEnabled(boolean isSubscriberEnabled) {
        this._isSubscriberEnabled.setValue(Boolean.valueOf(isSubscriberEnabled));
    }

    public final void unpinItem(MediaEntity mediaEntity, boolean inEditMode, p308oi.a<Unit> onSuccess) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            return;
        }
        C1699g.c(c0.a(this), new n(Nj.D.a.f13561a), null, new o(mediaEntity, inEditMode, onSuccess, null), 2);
    }

    public final void updatePinItemAction(MediaEntity mediaEntity, int newPinAction) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            return;
        }
        C1699g.c(c0.a(this), new p(Nj.D.a.f13561a), null, new q(mediaEntity, newPinAction, null), 2);
    }

    public final void updatePinItemNewPositions() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            C1699g.c(c0.a(this), new r(Nj.D.a.f13561a), null, new s(null), 2);
        }
    }

    public final void updatePullToRefreshState(boolean isRefreshing) {
        this._libraryRefreshingSate.setValue(Boolean.valueOf(isRefreshing));
    }

    public final void notifyModeChanged(boolean isEditCategoryMode, boolean isAddMusicMode, boolean isDownloadMode, boolean isLibraryPinEditMode) {
        ExtensionsKt.x(this.titlesLiveData, new I(isEditCategoryMode, isAddMusicMode, isLibraryPinEditMode));
        ExtensionsKt.x(this.libraryStateLiveData, notifyModeChanged$lambda$12(isLibraryPinEditMode, isEditCategoryMode, isAddMusicMode, isDownloadMode, this));
    }
}

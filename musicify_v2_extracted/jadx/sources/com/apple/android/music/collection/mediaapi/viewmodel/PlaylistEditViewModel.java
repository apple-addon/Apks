package com.apple.android.music.collection.mediaapi.viewmodel;

import C3.C0993k;
import C9.C1012e;
import H.C1151a;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.Y;
import O4.C1812w;
import Qj.C1824b0;
import Qj.C1828d0;
import Qj.C1849y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.f0;
import Qj.g0;
import Qj.h0;
import Qj.i0;
import Qj.j0;
import Qj.l0;
import Qj.m0;
import Qj.o0;
import Qj.q0;
import Qj.u0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Rb.H;
import Rb.I;
import Sb.C2243n;
import Sb.C2307w1;
import Ta.C2393s;
import Ta.n0;
import Ua.EnumC2454e;
import V0.C2558y;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.AttributeSet;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.N;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.anthem.Edits;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.network.adapters.TargetContent;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import jk.C;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p042bi.J;
import p202ja.C5107c;
import p202ja.C5143u0;
import p202ja.T0;
import p453w7.C6569f;
import p506z0.C0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 é\u00022\u00020\u0001:\u0002ê\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u00152\b\b\u0002\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJI\u0010'\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0013J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010*J\u0015\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020\u001f¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\b¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\r\u0010;\u001a\u00020\b¢\u0006\u0004\b;\u0010\nJ\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\nJ\u0015\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0010¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\b¢\u0006\u0004\bD\u00109J&\u0010G\u001a\u00020\r2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010F\u001a\u00020\bH\u0086@¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020I2\b\u00104\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\r¢\u0006\u0004\bL\u0010*J\u0015\u0010N\u001a\u00020\r2\u0006\u0010M\u001a\u00020\b¢\u0006\u0004\bN\u00109J\u0015\u0010Q\u001a\u00020\r2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\r¢\u0006\u0004\bS\u0010*J\r\u0010T\u001a\u00020\r¢\u0006\u0004\bT\u0010*J\r\u0010U\u001a\u00020\b¢\u0006\u0004\bU\u0010\nJ\u000f\u0010V\u001a\u00020\bH\u0007¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\b¢\u0006\u0004\bX\u0010\nJ\u001d\u0010[\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020\u0010¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\r2\u0006\u0010]\u001a\u00020\u0010¢\u0006\u0004\b^\u0010\u0013J\r\u0010_\u001a\u00020\b¢\u0006\u0004\b_\u0010\nJ\r\u0010`\u001a\u00020\b¢\u0006\u0004\b`\u0010\nJ\u0010\u0010b\u001a\u00020aH\u0086@¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\r¢\u0006\u0004\bd\u0010*J\u001d\u0010f\u001a\u00020\r2\u0006\u0010e\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\r2\u0006\u0010e\u001a\u00020\b¢\u0006\u0004\bh\u00109J\u001f\u0010m\u001a\u00020\r2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\r¢\u0006\u0004\bq\u0010*J\u000f\u0010r\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\br\u0010pJ\u000f\u0010s\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bs\u0010pJ\u0015\u0010u\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001f¢\u0006\u0004\bu\u00106J\r\u0010v\u001a\u00020\u001f¢\u0006\u0004\bv\u0010pJ\u0015\u0010x\u001a\u00020\r2\u0006\u0010w\u001a\u00020\b¢\u0006\u0004\bx\u00109J\u0015\u0010{\u001a\u00020\r2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u000f\u0010~\u001a\u0004\u0018\u00010}¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0081\u0001\u001a\u00020\r2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0005\b\u0081\u0001\u00106J\u001c\u0010\u0084\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0086\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u008a\u0001\u0010*J\u0019\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0085\u0001J\u0014\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0015\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001fH\u0002¢\u0006\u0005\b\u0093\u0001\u00106J\u0011\u0010\u0094\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0094\u0001\u0010*J\u0011\u0010\u0095\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0095\u0001\u0010*J\u001b\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0096\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\r2\u0007\u0010\u0099\u0001\u001a\u00020}H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009d\u0001\u001a\u00020\r2\u0007\u0010\u009c\u0001\u001a\u00020\u000bH\u0082@¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u009f\u0001\u0010*J(\u0010¢\u0001\u001a\u00020\r2\t\b\u0002\u0010 \u0001\u001a\u00020\b2\t\b\u0002\u0010¡\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0019\u0010¤\u0001\u001a\u00020\r2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0005\b¤\u0001\u0010RJ\u001b\u0010¦\u0001\u001a\u00020\u001f2\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010©\u0001\u001a\u00020\r2\u0007\u0010¨\u0001\u001a\u00020\u001fH\u0002¢\u0006\u0005\b©\u0001\u00106J\u0011\u0010ª\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\bª\u0001\u0010*J\u0011\u0010«\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b«\u0001\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001e\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u001e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u001e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010°\u0001R#\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020\b0´\u00018\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R$\u0010º\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010¶\u0001\u001a\u0006\b»\u0001\u0010¸\u0001R#\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0¼\u00018\u0006¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u0010Â\u0001\u001a\u00030Á\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010\u0092\u0001R\u001f\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R$\u0010È\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010¶\u0001\u001a\u0006\bÉ\u0001\u0010¸\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R(\u0010Í\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Ç\u0001R+\u0010Î\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160´\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010¶\u0001\u001a\u0006\bÏ\u0001\u0010¸\u0001R'\u0010Ð\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0005\bÐ\u0001\u0010\n\"\u0005\bÒ\u0001\u00109R \u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ç\u0001R#\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\bÔ\u0001\u0010¶\u0001\u001a\u0006\bÕ\u0001\u0010¸\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R)\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0005\bÚ\u0001\u0010p\"\u0005\bÛ\u0001\u00106R)\u0010Ü\u0001\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ã\u0001\u001a\u0006\bÝ\u0001\u0010\u0092\u0001\"\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010à\u0001\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Ã\u0001R\u0019\u0010á\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ñ\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R*\u0010æ\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R+\u0010î\u0001\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010ô\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R \u0010û\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R \u0010ý\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010ü\u0001R!\u0010ÿ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010Ç\u0001R&\u0010\u0080\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010¶\u0001\u001a\u0006\b\u0081\u0002\u0010¸\u0001R!\u0010\u0083\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010Ç\u0001R&\u0010\u0084\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010¶\u0001\u001a\u0006\b\u0085\u0002\u0010¸\u0001R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010Ù\u0001R!\u0010\u0087\u0002\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010Ñ\u0001R\u001f\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0088\u0002R\u001b\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010Ù\u0001R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001c\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u008f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0092\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001f\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0088\u0002R7\u0010\u0096\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001f0\u0095\u00020ú\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010ü\u0001\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R#\u0010\u009b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010Ç\u0001\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010\u009e\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010Ñ\u0001R#\u0010\u009f\u0002\u001a\t\u0012\u0004\u0012\u00020\b0¼\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010¾\u0001\u001a\u0006\b \u0002\u0010À\u0001R \u0010¡\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010Ç\u0001R#\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100´\u00018\u0006¢\u0006\u0010\n\u0006\b¢\u0002\u0010¶\u0001\u001a\u0006\b£\u0002\u0010¸\u0001R \u0010¤\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010Ç\u0001R#\u0010¥\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010¶\u0001\u001a\u0006\b¦\u0002\u0010¸\u0001R \u0010§\u0002\u001a\t\u0012\u0004\u0012\u00020\"0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010Ç\u0001R\u0019\u0010¨\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010\u0093\u0002R \u0010©\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010Ç\u0001R#\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0´\u00018\u0006¢\u0006\u0010\n\u0006\bª\u0002\u0010¶\u0001\u001a\u0006\b«\u0002\u0010¸\u0001R \u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010Ç\u0001R#\u0010\u00ad\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100´\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010¶\u0001\u001a\u0006\b®\u0002\u0010¸\u0001R\"\u0010¯\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010Ç\u0001R%\u0010°\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b°\u0002\u0010¶\u0001\u001a\u0006\b±\u0002\u0010¸\u0001R \u0010²\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010Ç\u0001R#\u0010³\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0002\u0010¶\u0001\u001a\u0006\b´\u0002\u0010¸\u0001R!\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010Ç\u0001R$\u0010·\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0002\u0010¶\u0001\u001a\u0006\b¸\u0002\u0010¸\u0001R2\u0010¹\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0002\u0010¾\u0001\u001a\u0006\bº\u0002\u0010À\u0001\"\u0006\b»\u0002\u0010¼\u0002R \u0010¾\u0002\u001a\t\u0012\u0005\u0012\u00030½\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010\u0088\u0002R1\u0010Á\u0002\u001a\n\u0012\u0005\u0012\u00030À\u00020¿\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002\"\u0006\bÅ\u0002\u0010Æ\u0002R'\u0010Ç\u0002\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÇ\u0002\u0010\u0093\u0002\u001a\u0005\bÈ\u0002\u0010B\"\u0005\bÉ\u0002\u0010\u0013R!\u0010Ë\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00020Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0002\u0010Ç\u0001R&\u0010Ì\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010¶\u0001\u001a\u0006\bÍ\u0002\u0010¸\u0001R \u0010Ï\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170Î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R%\u0010Ò\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170Ñ\u00028\u0006¢\u0006\u0010\n\u0006\bÒ\u0002\u0010Ó\u0002\u001a\u0006\bÔ\u0002\u0010Õ\u0002R\u001e\u0010Ö\u0002\u001a\t\u0012\u0004\u0012\u00020\b0Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0002\u0010Ç\u0001R#\u0010×\u0002\u001a\t\u0012\u0004\u0012\u00020\b0´\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0002\u0010¶\u0001\u001a\u0006\bØ\u0002\u0010¸\u0001R\u001b\u0010Ù\u0002\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010ï\u0001R%\u0010M\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bM\u0010Ñ\u0001\u001a\u0005\bÚ\u0002\u0010\n\"\u0005\bÛ\u0002\u00109R!\u0010Þ\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ý\u00020Ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u001f\u0010ã\u0002\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bà\u0002\u0010á\u0002\u001a\u0005\bâ\u0002\u0010\nR\u001c\u0010æ\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F¢\u0006\b\u001a\u0006\bä\u0002\u0010å\u0002R\u001c\u0010è\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F¢\u0006\b\u001a\u0006\bç\u0002\u0010å\u0002¨\u0006ë\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "hideUndoRedoButtons", "()Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;", "state", "", "setEditState", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V", "", "speed", "setTypingSpeed", "(I)V", "refreshButtonClicked", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSuggestedSongs", "(Z)Landroidx/lifecycle/H;", "isPlaylistTitleEmpty", "", "Ls7/z;", "getQuickActionData", "(Z)Ljava/util/List;", "", "queryText", "displayString", "LK9/a;", "action", "indexOfQuerySelected", "Lkotlin/Function0;", "onCollapseSheet", "doAnthemQuery", "(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V", "onCleared", "()V", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "posToRemove", "removeItemAtIndex", "itemPosition", "isTrackSelectedForDeletion", "(I)Z", "removeSelectedTracks", AMSException.ErrorDescription, "playlistDescriptionUpdated", "(Ljava/lang/String;)V", "isPublic", "playlistPublicStateUpdated", "(Z)V", "isPlaylistCollaborated", "isPlaylistHost", "isPlaylistCollaborator", "Landroid/content/Context;", "context", "goToEditCoverFragment", "(Landroid/content/Context;)V", "getCurrentCoverIndex", "()I", "customArtworkSet", "populateCoversData", "selectedArtwork", "finalSaveFromCovers", "savePlaylist", "(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "onSavePlaylist", "(Ljava/lang/String;)LNj/r0;", "endSession", "endTriggeredExternally", "setEndSessionTriggeredExternally", "Landroid/net/Uri;", "customArtworkUri", "updatePlaylistWithCroppedImage", "(Landroid/net/Uri;)V", "redo", "undo", "isNewPlaylist", "isEmptyState", "(Lz0/n;I)Z", "isEmpty", Constants.MessagePayloadKeys.FROM, "to", "moveItem", "(II)V", "position", "onSuggestedSongClicked", "isAnthemEnabled", "isFeatureInBeta", "", "getPlaylistDuration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSelectedIdsForDeletion", "isSelected", "selectTrackIndexForDeletion", "(ZI)V", "selectAllForDeletion", "Landroid/os/Bundle;", "arguments", "LO4/w;", "navCtrl", "startAddMusicMode", "(Landroid/os/Bundle;LO4/w;)V", "getMetricsPageId", "()Ljava/lang/String;", "resetErrorAfterDisplay", "getSessionId", "getRevisionId", "title", "setTitleToShow", "getDismissDialogTitle", "hasFocus", "onEditTextFocusChanged", "Lw7/q0;", "trackInfo", "onFirstTrackInfoChanged", "(Lw7/q0;)V", "Ln7/a$a;", "getDefaultCover", "()Ln7/a$a;", "url", "setFirstTrackArtwork", "LQj/g;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPlaylistData", "()LQj/g;", "persistentId", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "getQueryCommand", "(J)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "loadPlaylistAndSession", "loadEditSession", "createMediaEntityToAdd", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getExistingPlaylist", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "getPlaylistPersistentId", "()J", "playlistTitleUpdated", "saveDescriptionToPlaylistSession", "savePlaylistPublicState", "recipeId", "getCoverPositionForRecipeId", "(I)I", "artworkCover", "savePlaylistExpression", "(Ln7/a$a;)V", "editPlaylistState", "onEditPlaylistStateChanged", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEditStateOnQuerySubmissionEvent", "isAnimationInProgress", "isDataLoaded", "updateEditStateOnQueryProcessingEvent", "(ZZ)V", "updateCustomArtworkInPlaylistSession", "stage", "getGenerationLoadingMessage", "(I)Ljava/lang/String;", "message", "setGenerationLoadingMessage", "startGeneratingLoadingMessages", "resetGenerationLoadingMessage", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "increaseContrast", "LQj/g;", "appMotionEnabled", "reduceMotionEnabled", "systemMotionEnabledFlow", "LQj/x0;", "motionEnabled", "LQj/x0;", "getMotionEnabled", "()LQj/x0;", "LTa/n0;", "shaderState", "getShaderState", "Lz0/t0;", "firstTrackArtwork", "Lz0/t0;", "getFirstTrackArtwork", "()Lz0/t0;", "LV0/y;", "initialBackgroundColor", "J", "getInitialBackgroundColor-0d7_KjU", "LQj/j0;", "_firstTrackColor", "LQj/j0;", "firstTrackColor", "getFirstTrackColor", "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;", "suggestedSongsRepo", "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;", "_artworkCovers", "artworkCovers", "getArtworkCovers", "isEditMetaDataOnly", "Z", "setEditMetaDataOnly", "_titleToShow", "titleToShow", "getTitleToShow", "playlistBeingEdited", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "newDescription", "Ljava/lang/String;", "getNewDescription", "setNewDescription", "pid", "getPid", "setPid", "(J)V", "parentPid", "isAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/utils/w0;", "launchMode", "Lcom/apple/android/music/utils/w0;", "getLaunchMode", "()Lcom/apple/android/music/utils/w0;", "setLaunchMode", "(Lcom/apple/android/music/utils/w0;)V", "playlistEditSession", "LJ9/a;", "playlistSaveJob", "LNj/r0;", "getPlaylistSaveJob", "()LNj/r0;", "setPlaylistSaveJob", "(LNj/r0;)V", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Landroidx/lifecycle/MutableLiveData;", "_startEditSessionLiveData", "Landroidx/lifecycle/MutableLiveData;", "_endEditSessionLiveData", "Lcom/apple/android/medialibrary/playlist/events/b;", "_errorEventFlow", "errorEventFlow", "getErrorEventFlow", "LK6/b;", "_safetyMessage", "safetyMessage", "getSafetyMessage", "playlistImageUrl", "playlistImageUrls", "Ljava/util/List;", "isCollaboratedPlaylist", "coversColors", "firstItemId", "Ln7/a$d;", "initState", "Ln7/a$d;", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "currentGeneratedArtRecipeId", "I", "indicesSelectedForDeletion", "", "liveImageUrls", "getLiveImageUrls", "()Landroidx/lifecycle/MutableLiveData;", "setLiveImageUrls", "(Landroidx/lifecycle/MutableLiveData;)V", "numTrackSelectedForDeletion", "getNumTrackSelectedForDeletion", "()LQj/j0;", "initPlaylistPublicState", "playlistPublicSwitchState", "getPlaylistPublicSwitchState", "_numOfItemsInSession", "numOfItemsInSession", "getNumOfItemsInSession", "_anthemUpdate", "anthemUpdate", "getAnthemUpdate", "_anthemAction", "containerCollaboratorStatus", "_editState", "editState", "getEditState", "_typingSpeed", "typingSpeed", "getTypingSpeed", "_rationaleState", "rationaleState", "getRationaleState", "_generationMessage", "generationMessage", "getGenerationMessage", "LUa/e;", "_cpuLoadState", "cpuLoadState", "getCpuLoadState", "loadingText", "getLoadingText", "setLoadingText", "(Lz0/t0;)V", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "anthemSuggestions", "LM0/q;", "Lw7/f;", "ideasList", "LM0/q;", "getIdeasList", "()LM0/q;", "setIdeasList", "(LM0/q;)V", "coverSelected", "getCoverSelected", "setCoverSelected", "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;", "_queryEventForMetrics", "queryEventForMetrics", "getQueryEventForMetrics", "LQj/i0;", "_suggestedSongsMetrics", "LQj/i0;", "LQj/n0;", "suggestedSongsMetrics", "LQj/n0;", "getSuggestedSongsMetrics", "()LQj/n0;", "_data", "data", "getData", "generationMessageJob", "getEndTriggeredExternally", "setEndTriggeredExternally", "Landroidx/lifecycle/K;", "Lcom/apple/android/medialibrary/playlist/events/f;", "sessionObserver", "Landroidx/lifecycle/K;", "hidePublicSwitch$delegate", "Lai/k;", "getHidePublicSwitch", "hidePublicSwitch", "getStartEditSessionLiveData", "()Landroidx/lifecycle/H;", "startEditSessionLiveData", "getEndEditSessionLiveData", "endEditSessionLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistEditViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final String CLIENT_NETWORKISSUE_IDENTIFIED = "client_network";
    public static final String CLIENT_REFRESH_ALL_NO_MIN_COUNT = "no_min_count_to_refresh";
    private static final long GENERATION_MESSAGE_DURATION = 3000;
    private static final long GENERATION_MESSAGE_DURATION_2 = 7000;
    private static final String METRICS_PLAYLISTEDIT_NEWPLAYLIST_PAGE_ID = "NewPlaylist";
    public static final int REFRESH_ALL_MIN_COUNT = 1;
    private static final String TAG = "PlaylistEditViewModel";
    private j0<K9.a> _anthemAction;
    private j0<String> _anthemUpdate;
    private j0<List<p277n7.a.C0776a>> _artworkCovers;
    private j0<EnumC2454e> _cpuLoadState;
    private final j0<Boolean> _data;
    private j0<com.apple.android.music.collection.mediaapi.viewmodel.j> _editState;
    private final MutableLiveData<J9.a> _endEditSessionLiveData;
    private final j0<com.apple.android.medialibrary.playlist.events.b> _errorEventFlow;
    private final j0<C2558y> _firstTrackColor;
    private j0<String> _generationMessage;
    private j0<Integer> _numOfItemsInSession;
    private final j0<t> _queryEventForMetrics;
    private j0<String> _rationaleState;
    private final j0<K6.b> _safetyMessage;
    private final MutableLiveData<J9.a> _startEditSessionLiveData;
    private final i0<MediaEntity> _suggestedSongsMetrics;
    private j0<String> _titleToShow;
    private j0<Integer> _typingSpeed;
    private List<Edits> anthemSuggestions;
    private final x0<String> anthemUpdate;
    private final Application app;
    private final InterfaceC1832g<Boolean> appMotionEnabled;
    private final x0<List<p277n7.a.C0776a>> artworkCovers;
    private int containerCollaboratorStatus;
    private CoverArtworkRecipe coverArtworkRecipe;
    private int coverSelected;
    private List<String> coversColors;
    private final x0<EnumC2454e> cpuLoadState;
    private int currentGeneratedArtRecipeId;
    private final x0<Boolean> data;
    private final x0<com.apple.android.music.collection.mediaapi.viewmodel.j> editState;
    private boolean endTriggeredExternally;
    private final x0<com.apple.android.medialibrary.playlist.events.b> errorEventFlow;
    private String firstItemId;
    private final InterfaceC7000t0<String> firstTrackArtwork;
    private final x0<C2558y> firstTrackColor;
    private final x0<String> generationMessage;
    private InterfaceC1721r0 generationMessageJob;

    /* JADX INFO: renamed from: hidePublicSwitch$delegate, reason: from kotlin metadata */
    private final p020ai.k hidePublicSwitch;
    private M0.q<C6569f> ideasList;
    private final InterfaceC1832g<Boolean> increaseContrast;
    private List<Integer> indicesSelectedForDeletion;
    private boolean initPlaylistPublicState;
    private n7.a.d initState;
    private final long initialBackgroundColor;
    private boolean isAddItemToPlaylist;
    private boolean isCollaboratedPlaylist;
    private boolean isEditMetaDataOnly;
    private CollectionItemView itemToAddToPlaylist;
    private EnumC4181w0 launchMode;
    private MutableLiveData<String[]> liveImageUrls;
    private InterfaceC7000t0<String> loadingText;
    private final x0<Boolean> motionEnabled;
    private String newDescription;
    private final x0<Integer> numOfItemsInSession;
    private final j0<Integer> numTrackSelectedForDeletion;
    public MediaApiResponse pageResponse;
    private long parentPid;
    private long pid;
    private MediaEntity playlistBeingEdited;
    private J9.a playlistEditSession;
    private String playlistImageUrl;
    private List<String> playlistImageUrls;
    private final InterfaceC7000t0<Boolean> playlistPublicSwitchState;
    private InterfaceC1721r0 playlistSaveJob;
    private final x0<t> queryEventForMetrics;
    private final x0<String> rationaleState;
    private final InterfaceC1832g<Boolean> reduceMotionEnabled;
    private final x0<K6.b> safetyMessage;
    private final K<com.apple.android.medialibrary.playlist.events.f> sessionObserver;
    private final x0<n0> shaderState;
    private final Qj.n0<MediaEntity> suggestedSongsMetrics;
    private z suggestedSongsRepo;
    private final InterfaceC1832g<Boolean> systemMotionEnabledFlow;
    private final x0<String> titleToShow;
    private final x0<Integer> typingSpeed;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f39447b;

        static {
            int[] iArr = new int[K9.b.values().length];
            try {
                iArr[K9.b.IDEAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K9.b.UNDO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[K9.b.REDO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[K9.b.QUERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[K9.b.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[K9.b.MOVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f39446a = iArr;
            int[] iArr2 = new int[com.apple.android.music.collection.mediaapi.viewmodel.j.values().length];
            try {
                iArr2[com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f39447b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$doAnthemQuery$1", f = "PlaylistEditViewModel.kt", l = {719}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PlaylistEditViewModel f39448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K9.a f39449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f39451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ K9.a f39452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f39453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ PlaylistEditViewModel f39454g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, K9.a aVar, String str2, PlaylistEditViewModel playlistEditViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f39451d = str;
            this.f39452e = aVar;
            this.f39453f = str2;
            this.f39454g = playlistEditViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f39451d, this.f39452e, this.f39453f, this.f39454g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            K9.a aVar;
            PlaylistEditViewModel playlistEditViewModel;
            K9.a aVar2;
            PlaylistEditViewModel playlistEditViewModel2;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39450c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                aVar = this.f39452e;
                String title = this.f39451d;
                if (title == null) {
                    title = aVar != K9.a.QUERY ? aVar.getTitle() : null;
                }
                String unused = PlaylistEditViewModel.TAG;
                Objects.toString(aVar);
                if (title != null) {
                    playlistEditViewModel = this.f39454g;
                    J9.a aVar4 = playlistEditViewModel.playlistEditSession;
                    if (aVar4 != null) {
                        this.f39448a = playlistEditViewModel;
                        this.f39449b = aVar;
                        this.f39450c = 1;
                        if (aVar4.j(title, aVar) == aVar3) {
                            return aVar3;
                        }
                        aVar2 = aVar;
                        playlistEditViewModel2 = playlistEditViewModel;
                    }
                    playlistEditViewModel._anthemAction.setValue(aVar);
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar2 = this.f39449b;
            playlistEditViewModel2 = this.f39448a;
            p020ai.r.b(obj);
            playlistEditViewModel = playlistEditViewModel2;
            aVar = aVar2;
            playlistEditViewModel._anthemAction.setValue(aVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$firstTrackColor$1", f = "PlaylistEditViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.q<C2558y, n0, Continuation<? super C2558y>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ long f39455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ n0 f39456b;

        @Override // p308oi.q
        public final Object invoke(C2558y c2558y, n0 n0Var, Continuation<? super C2558y> continuation) {
            long j10 = c2558y.f23313a;
            d dVar = new d(3, continuation);
            dVar.f39455a = j10;
            dVar.f39456b = n0Var;
            return dVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            long j10 = this.f39455a;
            if (kotlin.jvm.internal.l.c(this.f39456b, n0.c.f21363a)) {
                j10 = C2558y.f23310h;
            }
            return new C2558y(j10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel", f = "PlaylistEditViewModel.kt", l = {1305}, m = "getPlaylistDuration")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39457a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39459c;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39457a = obj;
            this.f39459c |= Integer.MIN_VALUE;
            return PlaylistEditViewModel.this.getPlaylistDuration(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$getSuggestedSongs$1", f = "PlaylistEditViewModel.kt", l = {555}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39460a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39460a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                i0 i0Var = PlaylistEditViewModel.this._suggestedSongsMetrics;
                this.f39460a = 1;
                if (i0Var.emit(null, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadEditSession$1", f = "PlaylistEditViewModel.kt", l = {582, 585, 625, 631}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaEntity f39462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MediaLibrary f39463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f39465d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h<Boolean> f39467a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC1833h<? super Boolean> interfaceC1833h) {
                this.f39467a = interfaceC1833h;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                Object objEmit = this.f39467a.emit(bool, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = PlaylistEditViewModel.this.new g(continuation);
            gVar.f39465d = obj;
            return gVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00f5, code lost:
        
            if (r3.emit(r1, r22) == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0160, code lost:
        
            if (r1.collect(r4, r22) == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x016e, code lost:
        
            if (r3.emit(r4, r22) == r2) goto L47;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 372
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1", f = "PlaylistEditViewModel.kt", l = {538}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39468a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1$1", f = "PlaylistEditViewModel.kt", l = {530}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<MediaApiResponse, Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39470a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ MediaApiResponse f39471b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ boolean f39472c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ PlaylistEditViewModel f39473d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PlaylistEditViewModel playlistEditViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f39473d = playlistEditViewModel;
            }

            @Override // p308oi.q
            public final Object invoke(MediaApiResponse mediaApiResponse, Boolean bool, Continuation<? super Boolean> continuation) {
                boolean zBooleanValue = bool.booleanValue();
                a aVar = new a(this.f39473d, continuation);
                aVar.f39471b = mediaApiResponse;
                aVar.f39472c = zBooleanValue;
                return aVar.invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                boolean z10;
                J9.a aVar;
                String playlistProperty;
                boolean z11;
                MediaEntity[] data;
                J9.a aVar2;
                MutableLiveData mutableLiveDataSessionLiveData;
                p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39470a;
                PlaylistEditViewModel playlistEditViewModel = this.f39473d;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    MediaApiResponse mediaApiResponse = this.f39471b;
                    z10 = this.f39472c;
                    boolean z12 = false;
                    playlistEditViewModel.playlistBeingEdited = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.W(0, data);
                    MediaEntity mediaEntity = playlistEditViewModel.playlistBeingEdited;
                    LibraryAttributes libraryAttributes = mediaEntity != null ? mediaEntity.getLibraryAttributes() : null;
                    PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
                    if (playlistLibraryAttributes != null) {
                        playlistEditViewModel.containerCollaboratorStatus = playlistLibraryAttributes.getContainerCollaboratorStatus();
                        playlistEditViewModel.isCollaboratedPlaylist = playlistLibraryAttributes.getIsCollaborative();
                    }
                    if (playlistEditViewModel.isNewPlaylist() || ((aVar = playlistEditViewModel.playlistEditSession) != null && aVar.isPlaylistVisible())) {
                        z12 = true;
                    }
                    playlistEditViewModel.initPlaylistPublicState = z12;
                    j0 j0Var = playlistEditViewModel._titleToShow;
                    J9.a aVar4 = playlistEditViewModel.playlistEditSession;
                    if (aVar4 == null || (playlistProperty = aVar4.getPlaylistProperty(J6.f.a.PLAYLIST_NAME)) == null) {
                        playlistProperty = "";
                    }
                    j0Var.setValue(playlistProperty);
                    p262mb.a aVarA = p080dc.d.a();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    if (aVarA.g(AppleMusicApplication.a.a())) {
                        J9.a aVar5 = playlistEditViewModel.playlistEditSession;
                        if (aVar5 != null) {
                            this.f39472c = z10;
                            this.f39470a = 1;
                            if (aVar5.c() == aVar3) {
                                return aVar3;
                            }
                            z11 = z10;
                        }
                    } else {
                        String unused = PlaylistEditViewModel.TAG;
                        playlistEditViewModel._errorEventFlow.setValue(new com.apple.android.medialibrary.playlist.events.b(K6.a.ANTHEM_NETWORK, PlaylistEditViewModel.CLIENT_NETWORKISSUE_IDENTIFIED));
                    }
                    aVar2 = playlistEditViewModel.playlistEditSession;
                    if (aVar2 != null && (mutableLiveDataSessionLiveData = aVar2.sessionLiveData()) != null) {
                        mutableLiveDataSessionLiveData.observeForever(playlistEditViewModel.sessionObserver);
                    }
                    return Boolean.valueOf(z10);
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z11 = this.f39472c;
                p020ai.r.b(obj);
                z10 = z11;
                aVar2 = playlistEditViewModel.playlistEditSession;
                if (aVar2 != null) {
                    mutableLiveDataSessionLiveData.observeForever(playlistEditViewModel.sessionObserver);
                }
                return Boolean.valueOf(z10);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlaylistEditViewModel f39474a;

            public b(PlaylistEditViewModel playlistEditViewModel) {
                this.f39474a = playlistEditViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f39474a._data.setValue(bool);
                return Unit.f62964a;
            }
        }

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39468a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
                InterfaceC1832g playlistData = playlistEditViewModel.getPlaylistData();
                InterfaceC1832g interfaceC1832gLoadEditSession = playlistEditViewModel.loadEditSession();
                a aVar = new a(playlistEditViewModel, null);
                b bVar = new b(playlistEditViewModel);
                this.f39468a = 1;
                Object objA = Rj.n.a(bVar, this, h0.f16116a, new g0(aVar, null), new InterfaceC1832g[]{playlistData, interfaceC1832gLoadEditSession});
                if (objA != p129fi.a.COROUTINE_SUSPENDED) {
                    objA = Unit.f62964a;
                }
                if (objA == obj2) {
                    return obj2;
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$motionEnabled$1", f = "PlaylistEditViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.q<Boolean, Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f39475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f39476b;

        @Override // p308oi.q
        public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            i iVar = new i(3, continuation);
            iVar.f39475a = zBooleanValue;
            iVar.f39476b = zBooleanValue2;
            return iVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(this.f39475a && this.f39476b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel", f = "PlaylistEditViewModel.kt", l = {1062}, m = "onEditPlaylistStateChanged")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PlaylistEditViewModel f39477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.j f39478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f39479c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39481e;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39479c = obj;
            this.f39481e |= Integer.MIN_VALUE;
            return PlaylistEditViewModel.this.onEditPlaylistStateChanged(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$onSavePlaylist$1", f = "PlaylistEditViewModel.kt", l = {1013}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39482a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f39484c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f39484c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new k(this.f39484c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39482a;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                playlistEditViewModel.playlistTitleUpdated((String) playlistEditViewModel._titleToShow.getValue());
                String str = this.f39484c;
                if (str != null) {
                    playlistEditViewModel.playlistDescriptionUpdated(str);
                }
                Integer num = new Integer(playlistEditViewModel.getCoverSelected());
                this.f39482a = 1;
                if (PlaylistEditViewModel.savePlaylist$default(playlistEditViewModel, num, false, this, 2, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            if (playlistEditViewModel.getIsEditMetaDataOnly()) {
                playlistEditViewModel.endSession();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$onSuggestedSongClicked$1$1", f = "PlaylistEditViewModel.kt", l = {1269, 1273}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39485a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f39487c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(MediaEntity mediaEntity, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f39487c = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new l(this.f39487c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        
            if (r8.emit(r2, r7) == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39485a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f39487c
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.this
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L20
                if (r1 == r5) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r8)
                goto L64
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                goto L32
            L20:
                p020ai.r.b(r8)
                J9.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                if (r8 == 0) goto L32
                r7.f39485a = r5
                java.lang.Object r8 = r8.l(r2, r7)
                if (r8 != r0) goto L32
                goto L63
            L32:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                J9.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                if (r8 == 0) goto L3e
                r8.a()
            L3e:
                Qj.j0 r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_anthemUpdate$p(r3)
                java.lang.String r1 = r2.getId()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "add_item:"
                r5.<init>(r6)
                r5.append(r1)
                java.lang.String r1 = r5.toString()
                r8.setValue(r1)
                Qj.i0 r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_suggestedSongsMetrics$p(r3)
                r7.f39485a = r4
                java.lang.Object r7 = r8.emit(r2, r7)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$redo$1", f = "PlaylistEditViewModel.kt", l = {1218}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39488a;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new m(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39488a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                J9.a aVar2 = PlaylistEditViewModel.this.playlistEditSession;
                if (aVar2 != null) {
                    this.f39488a = 1;
                    if (aVar2.r(this) == aVar) {
                        return aVar;
                    }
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$sessionObserver$1$1", f = "PlaylistEditViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
        public n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new n(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            j0 j0Var = playlistEditViewModel._numOfItemsInSession;
            J9.a aVar2 = playlistEditViewModel.playlistEditSession;
            j0Var.setValue(new Integer(aVar2 != null ? aVar2.numOfItems() : 0));
            String unused = PlaylistEditViewModel.TAG;
            J9.a aVar3 = playlistEditViewModel.playlistEditSession;
            if (aVar3 != null) {
                new Integer(aVar3.numOfItems());
            }
            PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, false, 3, null);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$sessionObserver$1$3", f = "PlaylistEditViewModel.kt", l = {BR.sharedPlaylist}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39491a;

        public o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new o(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39491a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                J9.a aVar2 = PlaylistEditViewModel.this.playlistEditSession;
                if (aVar2 != null) {
                    this.f39491a = 1;
                    if (aVar2.b() == aVar) {
                        return aVar;
                    }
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$setEditState$1", f = "PlaylistEditViewModel.kt", l = {463}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39493a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.j f39495c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(com.apple.android.music.collection.mediaapi.viewmodel.j jVar, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f39495c = jVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new p(this.f39495c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39493a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f39493a = 1;
                if (PlaylistEditViewModel.this.onEditPlaylistStateChanged(this.f39495c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$shaderState$1", f = "PlaylistEditViewModel.kt", l = {BR.hasCollab}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.r<Boolean, Boolean, Boolean, Continuation<? super n0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f39497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f39498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ boolean f39499d;

        public q(Continuation<? super q> continuation) {
            super(4, continuation);
        }

        @Override // p308oi.r
        public final Object invoke(Boolean bool, Boolean bool2, Boolean bool3, Continuation<? super n0> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            boolean zBooleanValue3 = bool3.booleanValue();
            q qVar = PlaylistEditViewModel.this.new q(continuation);
            qVar.f39497b = zBooleanValue;
            qVar.f39498c = zBooleanValue2;
            qVar.f39499d = zBooleanValue3;
            return qVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            boolean z11;
            boolean z12;
            int intProperty;
            Object obj2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39496a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                z10 = this.f39497b;
                z11 = this.f39498c;
                boolean z13 = this.f39499d;
                p202ja.B b10 = p202ja.B.f60375a;
                this.f39497b = z10;
                this.f39498c = z11;
                this.f39499d = z13;
                this.f39496a = 1;
                Object objE = p202ja.B.b().e(p202ja.B.f60383i, Boolean.FALSE, this);
                if (objE == aVar) {
                    return aVar;
                }
                z12 = z13;
                obj = objE;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z12 = this.f39499d;
                z11 = this.f39498c;
                z10 = this.f39497b;
                p020ai.r.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean z14 = Build.VERSION.SDK_INT >= 31;
            Context applicationContext = PlaylistEditViewModel.this.getApp().getApplicationContext();
            kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
            List<String> list = I.f16989a;
            Object systemService = applicationContext.getApplicationContext().getSystemService("batterymanager");
            BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
            boolean z15 = (batteryManager == null || (intProperty = batteryManager.getIntProperty(4)) == Integer.MIN_VALUE || intProperty > 15) ? false : true;
            if (!z11 || z10) {
                obj2 = n0.c.f21363a;
            } else {
                obj2 = (!z14 || z12 || z15 || zBooleanValue) ? n0.a.f21361a : n0.b.f21362a;
            }
            String unused = PlaylistEditViewModel.TAG;
            Objects.toString(obj2);
            return obj2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$startGeneratingLoadingMessages$1", f = "PlaylistEditViewModel.kt", l = {1447, 1451}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39501a;

        public r(Continuation<? super r> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new r(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (Nj.S.b(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.GENERATION_MESSAGE_DURATION_2, r7) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39501a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r8)
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                p020ai.r.b(r8)
                goto L37
            L1e:
                p020ai.r.b(r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                r8 = 0
                java.lang.String r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getGenerationLoadingMessage(r2, r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setGenerationLoadingMessage(r2, r8)
                r7.f39501a = r4
                r5 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L37
                goto L56
            L37:
                java.lang.String r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getGenerationLoadingMessage(r2, r4)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setGenerationLoadingMessage(r2, r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                Qj.x0 r8 = r2.getGenerationMessage()
                java.lang.Object r8 = r8.getValue()
                java.util.Objects.toString(r8)
                r7.f39501a = r3
                r4 = 7000(0x1b58, double:3.4585E-320)
                java.lang.Object r7 = Nj.S.b(r4, r7)
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.lang.String r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getGenerationLoadingMessage(r2, r3)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setGenerationLoadingMessage(r2, r7)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                Qj.x0 r7 = r2.getGenerationMessage()
                java.lang.Object r7 = r7.getValue()
                java.util.Objects.toString(r7)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$undo$1", f = "PlaylistEditViewModel.kt", l = {1227}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39503a;

        public s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new s(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39503a;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                J9.a aVar2 = playlistEditViewModel.playlistEditSession;
                if (aVar2 != null) {
                    this.f39503a = 1;
                    if (aVar2.u(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            playlistEditViewModel._safetyMessage.setValue(null);
            playlistEditViewModel._rationaleState.setValue(null);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlaylistEditViewModel(Application app, SavedStateHandle savedStateHandle) {
        super(app);
        int i10 = 3;
        kotlin.jvm.internal.l.g(app, "app");
        kotlin.jvm.internal.l.g(savedStateHandle, "savedStateHandle");
        this.app = app;
        x0 x0Var = (x0) C5107c.f60728X.getValue();
        this.increaseContrast = x0Var;
        C5143u0.f60961a.getClass();
        C1824b0 c1824b0L = C5143u0.l();
        this.appMotionEnabled = c1824b0L;
        C1824b0 c1824b0K = C5143u0.k();
        this.reduceMotionEnabled = c1824b0K;
        Context applicationContext = app.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        List<String> list = I.f16989a;
        Context applicationContext2 = applicationContext.getApplicationContext();
        InterfaceC1832g<Boolean> interfaceC1832gG = Q0.g(new C1849y(Q0.h(new Rb.G(applicationContext2, null)), new H(applicationContext2, null)), -1);
        this.systemMotionEnabledFlow = interfaceC1832gG;
        f0 f0Var = new f0(c1824b0L, interfaceC1832gG, new i(3, null));
        p413u3.a aVarA = c0.a(this);
        E5.c cVar = u0.a.f16218a;
        l0 l0VarE = Q0.E(f0Var, aVarA, cVar, Boolean.TRUE);
        this.motionEnabled = l0VarE;
        l0 l0VarE2 = Q0.E(new C1828d0(new InterfaceC1832g[]{x0Var, l0VarE, c1824b0K}, new q(null)), c0.a(this), cVar, n0.c.f21363a);
        this.shaderState = l0VarE2;
        C0 c0H = C4.f.h("");
        this.firstTrackArtwork = c0H;
        long jB = C2558y.b(C2558y.f23304b, 0.6f);
        this.initialBackgroundColor = jB;
        y0 y0VarA = z0.a(new C2558y(jB));
        this._firstTrackColor = y0VarA;
        this.firstTrackColor = Q0.E(new f0(y0VarA, l0VarE2, new d(3, null)), c0.a(this), cVar, new C2558y(jB));
        y0 y0VarA2 = z0.a(null);
        this._artworkCovers = y0VarA2;
        this.artworkCovers = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a("");
        this._titleToShow = y0VarA3;
        this.titleToShow = Q0.f(y0VarA3);
        EnumC4181w0 enumC4181w0 = EnumC4181w0.NEW_PLAYLIST;
        this.launchMode = enumC4181w0;
        this._startEditSessionLiveData = new MutableLiveData<>();
        this._endEditSessionLiveData = new MutableLiveData<>();
        y0 y0VarA4 = z0.a(null);
        this._errorEventFlow = y0VarA4;
        this.errorEventFlow = Q0.f(y0VarA4);
        y0 y0VarA5 = z0.a(null);
        this._safetyMessage = y0VarA5;
        this.safetyMessage = Q0.f(y0VarA5);
        this.coversColors = p042bi.x.f36258a;
        this.initState = n7.a.d.NONE;
        this.currentGeneratedArtRecipeId = -1;
        this.indicesSelectedForDeletion = new ArrayList();
        this.liveImageUrls = new MutableLiveData<>();
        this.numTrackSelectedForDeletion = z0.a(Integer.valueOf(this.indicesSelectedForDeletion.size()));
        this.playlistPublicSwitchState = C4.f.h(Boolean.valueOf(this.initPlaylistPublicState));
        y0 y0VarA6 = z0.a(0);
        this._numOfItemsInSession = y0VarA6;
        this.numOfItemsInSession = Q0.f(y0VarA6);
        y0 y0VarA7 = z0.a("");
        this._anthemUpdate = y0VarA7;
        this.anthemUpdate = Q0.f(y0VarA7);
        this._anthemAction = z0.a(K9.a.QUERY);
        this.containerCollaboratorStatus = B6.a.Undefined.a();
        y0 y0VarA8 = z0.a(com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED);
        this._editState = y0VarA8;
        this.editState = Q0.f(y0VarA8);
        y0 y0VarA9 = z0.a(1);
        this._typingSpeed = y0VarA9;
        this.typingSpeed = Q0.f(y0VarA9);
        y0 y0VarA10 = z0.a(null);
        this._rationaleState = y0VarA10;
        this.rationaleState = Q0.f(y0VarA10);
        y0 y0VarA11 = z0.a("");
        this._generationMessage = y0VarA11;
        this.generationMessage = Q0.f(y0VarA11);
        y0 y0VarA12 = z0.a(EnumC2454e.FULL);
        this._cpuLoadState = y0VarA12;
        this.cpuLoadState = Q0.f(y0VarA12);
        this.loadingText = C4.f.h(null);
        this.anthemSuggestions = new ArrayList();
        this.ideasList = new M0.q<>();
        y0 y0VarA13 = z0.a(null);
        this._queryEventForMetrics = y0VarA13;
        this.queryEventForMetrics = Q0.f(y0VarA13);
        o0 o0VarB = q0.b(1, 0, null, 6);
        this._suggestedSongsMetrics = o0VarB;
        this.suggestedSongsMetrics = Q0.e(o0VarB);
        y0 y0VarA14 = z0.a(Boolean.FALSE);
        this._data = y0VarA14;
        this.data = Q0.f(y0VarA14);
        this.sessionObserver = new com.apple.android.music.collection.mediaapi.viewmodel.n(this, null == true ? 1 : 0);
        Long l10 = (Long) savedStateHandle.a("intent_key_edit_playlist_item_id");
        this.pid = l10 != null ? l10.longValue() : 0L;
        EnumC4181w0 enumC4181w1 = (EnumC4181w0) savedStateHandle.a("pl_edit_launchMode");
        this.launchMode = enumC4181w1 != null ? enumC4181w1 : enumC4181w0;
        this.playlistImageUrl = (String) savedStateHandle.a("artwork_url");
        String[] strArr = (String[]) savedStateHandle.a("artworks_url");
        this.playlistImageUrls = strArr != null ? p042bi.n.m0(strArr) : null;
        Long l11 = (Long) savedStateHandle.a("intent_key_new_playlist_parent_pid");
        this.parentPid = l11 != null ? l11.longValue() : 0L;
        Boolean bool = (Boolean) savedStateHandle.a("intent_key_is_editing_collaboration_playlist");
        this.isCollaboratedPlaylist = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) savedStateHandle.a("intent_key_add_item_to_playlist_in_mode");
        this.isAddItemToPlaylist = bool2 != null ? bool2.booleanValue() : false;
        this.itemToAddToPlaylist = (CollectionItemView) savedStateHandle.a("intent_key_add_item_to_playlist");
        Boolean bool3 = (Boolean) savedStateHandle.a("intent_key_edit_title");
        this.isEditMetaDataOnly = bool3 != null ? bool3.booleanValue() : false;
        String str = (String) savedStateHandle.a("artwork_background_color");
        c0H.setValue(str != null ? str : "");
        loadPlaylistAndSession();
        this.hidePublicSwitch = p020ai.l.b(new F5.j(this, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public final MediaEntity createMediaEntityToAdd() {
        boolean z10;
        CollectionItemView collectionItemView = this.itemToAddToPlaylist;
        if (collectionItemView != null) {
            try {
                MediaEntity mediaEntityI = C1012e.i(collectionItemView);
                LibraryAttributes libraryAttributes = mediaEntityI.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                if (albumLibraryAttributes != null) {
                    LibraryAttributes libraryAttributes2 = mediaEntityI.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        z10 = true;
                        if (!libraryAttributes2.getInMyLibrary() || !this.isAddItemToPlaylist) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    albumLibraryAttributes.setStrictLibraryInstance(z10);
                }
                return mediaEntityI;
            } catch (RuntimeException e10) {
                e10.getStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doAnthemQuery$default(PlaylistEditViewModel playlistEditViewModel, String str, String str2, K9.a aVar, Integer num, p308oi.a aVar2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = K9.a.QUERY;
        }
        playlistEditViewModel.doAnthemQuery(str, str2, aVar, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : aVar2);
    }

    private final int getCoverPositionForRecipeId(int recipeId) {
        List<p277n7.a.C0776a> value = this.artworkCovers.getValue();
        Object obj = null;
        if (value != null) {
            for (Object obj2 : value) {
                if (((p277n7.a.C0776a) obj2).f65765b == recipeId) {
                    obj = obj2;
                    break;
                }
            }
            obj = (p277n7.a.C0776a) obj;
        }
        if (obj == null) {
            return 0;
        }
        return value.indexOf(obj);
    }

    private final Playlist getExistingPlaylist() {
        MediaEntity mediaEntity = this.playlistBeingEdited;
        if (mediaEntity instanceof Playlist) {
            return (Playlist) mediaEntity;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getGenerationLoadingMessage(int stage) {
        Context applicationContext = this.app.getApplicationContext();
        if (stage == 0) {
            return "";
        }
        if (stage == 1) {
            String string = applicationContext.getResources().getString(((Number) p042bi.v.w0(p042bi.o.t(Integer.valueOf(R.string.loading_finding_song_matches), Integer.valueOf(R.string.loading_matching_songs), Integer.valueOf(R.string.loading_searching_for_songs), Integer.valueOf(R.string.loading_finding_related_songs)), p387si.c.f75702a)).intValue());
            kotlin.jvm.internal.l.d(string);
            return string;
        }
        if (stage != 2) {
            return "";
        }
        String string2 = applicationContext.getResources().getString(((Number) p042bi.v.w0(p042bi.o.t(Integer.valueOf(R.string.loading_putting_your_playlist_together), Integer.valueOf(R.string.loading_putting_it_all_together), Integer.valueOf(R.string.loading_creating_your_playlist), Integer.valueOf(R.string.loading_building_your_playlist)), p387si.c.f75702a)).intValue());
        kotlin.jvm.internal.l.d(string2);
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1832g<MediaApiResponse> getPlaylistData() {
        if (this.pid != 0) {
            return C2916n.a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(getQueryCommand(this.pid)));
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(null);
        return C2916n.a(mutableLiveData);
    }

    /* JADX INFO: renamed from: getPlaylistPersistentId, reason: from getter */
    private final long getPid() {
        return this.pid;
    }

    private final MediaApiQueryCmd getQueryCommand(long persistentId) {
        LibraryPlaylist libraryPlaylist = new LibraryPlaylist(persistentId);
        libraryPlaylist.setType(Type.PLAYLISTS.getType());
        N6.f.a aVar = new N6.f.a();
        aVar.f13181f = true;
        return new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new N6.f(aVar)).withSources(G.b.m(2)).withQueryResults(false).withQueryOnlyEntityMetadata(true).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getQuickActionData$lambda$4(PlaylistEditViewModel playlistEditViewModel, K9.a action, String displayString) {
        kotlin.jvm.internal.l.g(action, "action");
        kotlin.jvm.internal.l.g(displayString, "displayString");
        doAnthemQuery$default(playlistEditViewModel, null, displayString, action, null, null, 24, null);
        return Unit.f62964a;
    }

    public static /* synthetic */ androidx.lifecycle.H getSuggestedSongs$default(PlaylistEditViewModel playlistEditViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return playlistEditViewModel.getSuggestedSongs(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hidePublicSwitch_delegate$lambda$13(PlaylistEditViewModel playlistEditViewModel) {
        MediaEntity mediaEntity = playlistEditViewModel.playlistBeingEdited;
        LibraryAttributes libraryAttributes = mediaEntity != null ? mediaEntity.getLibraryAttributes() : null;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return (T0.a() && T0.d() && (playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsSmart()) && ((playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsSmartGenius()) && (playlistLibraryAttributes == null || playlistLibraryAttributes.getIsOwner()))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1832g<Boolean> loadEditSession() {
        return new m0(new g(null));
    }

    private final void loadPlaylistAndSession() {
        C1699g.c(c0.a(this), null, null, new h(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onEditPlaylistStateChanged(com.apple.android.music.collection.mediaapi.viewmodel.j jVar, Continuation<? super Unit> continuation) {
        j jVar2;
        if (continuation instanceof j) {
            jVar2 = (j) continuation;
            int i10 = jVar2.f39481e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar2.f39481e = i10 - Integer.MIN_VALUE;
            } else {
                jVar2 = new j(continuation);
            }
        } else {
            jVar2 = new j(continuation);
        }
        Object obj = jVar2.f39479c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar2.f39481e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            Objects.toString(jVar);
            resetGenerationLoadingMessage();
            C2393s c2393s = C2393s.f21386a;
            C2307w1 c2307w1 = new C2307w1(this, 3);
            jVar2.f39477a = this;
            jVar2.f39478b = jVar;
            jVar2.f39481e = 1;
            if (c2393s.m(jVar, c2307w1, jVar2) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = jVar2.f39478b;
            this = jVar2.f39477a;
            p020ai.r.b(obj);
        }
        int i12 = b.f39447b[jVar.ordinal()];
        if (i12 == 1) {
            this.startGeneratingLoadingMessages();
        } else if (i12 == 2) {
            com.apple.android.music.metrics.c.i(this, PlaylistEditFragment.f38862f);
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 2, null);
        } else if (i12 == 3) {
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 3, null);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onEditPlaylistStateChanged$lambda$10(PlaylistEditViewModel playlistEditViewModel) {
        n0 value = playlistEditViewModel.shaderState.getValue();
        value.getClass();
        return value instanceof n0.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playlistTitleUpdated(String title) {
        this._titleToShow.setValue(title);
    }

    public static /* synthetic */ void populateCoversData$default(PlaylistEditViewModel playlistEditViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        playlistEditViewModel.populateCoversData(z10);
    }

    private final void resetGenerationLoadingMessage() {
        InterfaceC1721r0 interfaceC1721r0 = this.generationMessageJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.generationMessageJob = null;
        setGenerationLoadingMessage("");
    }

    private final void saveDescriptionToPlaylistSession() {
        J9.a aVar;
        String str = this.newDescription;
        if (str == null || str.length() == 0 || (aVar = this.playlistEditSession) == null) {
            return;
        }
        aVar.setPlaylistProperty(J6.f.a.PLAYLIST_DESCRIPTION, this.newDescription);
    }

    public static /* synthetic */ Object savePlaylist$default(PlaylistEditViewModel playlistEditViewModel, Integer num, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return playlistEditViewModel.savePlaylist(num, z10, continuation);
    }

    private final void savePlaylistExpression(p277n7.a.C0776a artworkCover) {
        J9.a aVar;
        int i10 = artworkCover.f65765b;
        if (i10 >= n7.a.b.EXPRESSION_1.a()) {
            p277n7.a aVar2 = p277n7.a.f65763a;
            List<String> adapterColors = this.coversColors;
            aVar2.getClass();
            kotlin.jvm.internal.l.g(adapterColors, "adapterColors");
            Integer numValueOf = Integer.valueOf(artworkCover.f65765b);
            ColorInfo colorInfo = new ColorInfo(Gj.B.m0(1, adapterColors.get(0)), Gj.B.m0(1, adapterColors.get(1)), Gj.B.m0(1, adapterColors.get(2)), Gj.B.m0(1, adapterColors.get(3)));
            Integer num = artworkCover.f65767d;
            this.coverArtworkRecipe = new CoverArtworkRecipe((String) null, numValueOf, colorInfo, num != null ? Gj.B.m0(1, p277n7.a.a(num.intValue())) : null, 1, (C5263g) null);
        } else if (i10 != n7.a.b.EXPRESSION_0.a()) {
            this.coverArtworkRecipe = null;
        } else if (artworkCover.f65772i != null) {
            this.coverArtworkRecipe = new CoverArtworkRecipe("0.0", (Integer) null, (ColorInfo) null, (String) null, 12, (C5263g) null);
        } else {
            this.coverArtworkRecipe = new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C5263g) null);
        }
        Objects.toString(this.coverArtworkRecipe);
        CoverArtworkRecipe coverArtworkRecipe = this.coverArtworkRecipe;
        if (coverArtworkRecipe == null || (aVar = this.playlistEditSession) == null) {
            return;
        }
        aVar.w(coverArtworkRecipe);
    }

    private final void savePlaylistPublicState() {
        boolean zBooleanValue = this.playlistPublicSwitchState.getValue().booleanValue();
        J9.a aVar = this.playlistEditSession;
        if (aVar != null) {
            aVar.makePlaylistVisible(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sessionObserver$lambda$2(PlaylistEditViewModel playlistEditViewModel, com.apple.android.medialibrary.playlist.events.f fVar) {
        String value;
        Objects.toString(fVar);
        if (fVar instanceof com.apple.android.medialibrary.playlist.events.d) {
            C1699g.c(c0.a(playlistEditViewModel), null, null, playlistEditViewModel.new n(null), 3);
            return;
        }
        if (!(fVar instanceof G9.t)) {
            if (fVar instanceof com.apple.android.medialibrary.playlist.events.b) {
                com.apple.android.medialibrary.playlist.events.b bVar = (com.apple.android.medialibrary.playlist.events.b) fVar;
                Objects.toString(bVar.f37811c);
                playlistEditViewModel.setEditState(com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR);
                playlistEditViewModel.loadingText.setValue(null);
                playlistEditViewModel._safetyMessage.setValue(null);
                if (playlistEditViewModel._safetyMessage.getValue() == null) {
                    playlistEditViewModel._errorEventFlow.setValue(fVar);
                }
                playlistEditViewModel._rationaleState.setValue(bVar.f37810b);
                return;
            }
            return;
        }
        G9.t tVar = (G9.t) fVar;
        playlistEditViewModel._rationaleState.setValue(tVar.f5226e);
        playlistEditViewModel._safetyMessage.setValue(tVar.f5228g);
        K9.b bVar2 = tVar.f5223b;
        Objects.toString(bVar2);
        String value2 = playlistEditViewModel._titleToShow.getValue();
        J9.a aVar = playlistEditViewModel.playlistEditSession;
        if (!kotlin.jvm.internal.l.c(value2, aVar != null ? aVar.s() : null)) {
            j0<String> j0Var = playlistEditViewModel._titleToShow;
            J9.a aVar2 = playlistEditViewModel.playlistEditSession;
            if (aVar2 == null || (value = aVar2.s()) == null) {
                value = playlistEditViewModel._titleToShow.getValue();
            }
            j0Var.setValue(value);
        }
        int i10 = b.f39446a[bVar2.ordinal()];
        String str = tVar.f5227f;
        int i11 = 0;
        switch (i10) {
            case 1:
                M0.q<C6569f> qVar = playlistEditViewModel.ideasList;
                List<G9.c> list = tVar.f5224c;
                ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
                for (Object obj : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    G9.c cVar = (G9.c) obj;
                    arrayList.add(new C6569f(cVar.f5150a, cVar.f5151b, new com.apple.android.music.collection.mediaapi.viewmodel.o(playlistEditViewModel, cVar, i11)));
                    i11 = i12;
                }
                qVar.addAll(arrayList);
                break;
            case 2:
                playlistEditViewModel._anthemUpdate.setValue(str + "_" + System.currentTimeMillis());
                updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, false, 3, null);
                break;
            case 3:
                playlistEditViewModel._anthemUpdate.setValue(str + "_" + System.currentTimeMillis());
                updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, false, 3, null);
                break;
            case 4:
                J9.a aVar3 = playlistEditViewModel.playlistEditSession;
                if (aVar3 != null) {
                    aVar3.numOfItems();
                }
                InterfaceC7000t0<String> interfaceC7000t0 = playlistEditViewModel.loadingText;
                Objects.toString(fVar);
                Objects.toString(interfaceC7000t0);
                playlistEditViewModel._anthemUpdate.setValue(str + "_" + System.currentTimeMillis());
                playlistEditViewModel.loadingText.setValue(null);
                updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, true, 1, null);
                break;
            case 5:
                playlistEditViewModel.anthemSuggestions = tVar.f5225d;
                C1699g.c(c0.a(playlistEditViewModel), null, null, playlistEditViewModel.new o(null), 3);
                break;
            case 6:
                playlistEditViewModel._anthemUpdate.setValue(str + "_" + System.currentTimeMillis());
                break;
            default:
                throw new p020ai.n();
        }
        Objects.toString(playlistEditViewModel.rationaleState.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sessionObserver$lambda$2$lambda$1$lambda$0(PlaylistEditViewModel playlistEditViewModel, G9.c cVar, int i10) {
        doAnthemQuery$default(playlistEditViewModel, cVar.f5151b, cVar.f5150a, null, Integer.valueOf(i10), null, 20, null);
        return Unit.f62964a;
    }

    private final void setFirstTrackArtwork(String url) {
        if (url == null || url.equals(this.firstTrackArtwork.getValue())) {
            return;
        }
        this.firstTrackArtwork.setValue(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGenerationLoadingMessage(String message) {
        this._generationMessage.setValue(message);
    }

    private final void startGeneratingLoadingMessages() {
        InterfaceC1721r0 interfaceC1721r0 = this.generationMessageJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.generationMessageJob = C1699g.c(c0.a(this), null, null, new r(null), 3);
    }

    private final void updateCustomArtworkInPlaylistSession(Uri customArtworkUri) {
        String path;
        J9.a aVar;
        if (!"mounted".equals(Environment.getExternalStorageState()) || (path = customArtworkUri.getPath()) == null || !new File(path).exists() || (aVar = this.playlistEditSession) == null) {
            return;
        }
        aVar.setPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL, customArtworkUri.toString());
    }

    private final void updateEditStateOnQueryProcessingEvent(boolean isAnimationInProgress, boolean isDataLoaded) {
        com.apple.android.music.collection.mediaapi.viewmodel.j jVar;
        J9.a aVar = this.playlistEditSession;
        int iNumOfItems = aVar != null ? aVar.numOfItems() : 0;
        com.apple.android.music.collection.mediaapi.viewmodel.j value = this._editState.getValue();
        Objects.toString(value);
        if (iNumOfItems == 0) {
            jVar = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE;
        } else if (value == com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING && isDataLoaded) {
            jVar = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED;
        } else if (value != com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED || isAnimationInProgress) {
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar2 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING;
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar3 = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE;
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar4 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT;
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar5 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT;
            com.apple.android.music.collection.mediaapi.viewmodel.j jVar6 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED;
            jVar = p042bi.n.q0(new com.apple.android.music.collection.mediaapi.viewmodel.j[]{jVar2, jVar3, jVar4, jVar5, jVar6, com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR}).contains(value) ? jVar6 : value;
        } else {
            jVar = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED;
        }
        if (jVar != value) {
            Objects.toString(value);
            Objects.toString(jVar);
            setEditState(jVar);
        }
    }

    public static /* synthetic */ void updateEditStateOnQueryProcessingEvent$default(PlaylistEditViewModel playlistEditViewModel, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        playlistEditViewModel.updateEditStateOnQueryProcessingEvent(z10, z11);
    }

    private final void updateEditStateOnQuerySubmissionEvent() {
        isEmpty();
        if (isEmpty()) {
            setEditState(com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING);
        } else {
            setEditState(com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING);
        }
    }

    public final void clearSelectedIdsForDeletion() {
        this.indicesSelectedForDeletion.clear();
        this.numTrackSelectedForDeletion.setValue(0);
    }

    public final void doAnthemQuery(String queryText, String displayString, K9.a action, Integer indexOfQuerySelected, p308oi.a<Unit> onCollapseSheet) {
        kotlin.jvm.internal.l.g(action, "action");
        p262mb.a aVarA = p080dc.d.a();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (!aVarA.g(AppleMusicApplication.a.a())) {
            this._errorEventFlow.setValue(new com.apple.android.medialibrary.playlist.events.b(K6.a.ANTHEM_NETWORK, CLIENT_NETWORKISSUE_IDENTIFIED));
            return;
        }
        if (action == K9.a.REFRESH) {
            J9.a aVar = this.playlistEditSession;
            if ((aVar != null ? aVar.numOfItems() : 0) < 1) {
                this._errorEventFlow.setValue(new com.apple.android.medialibrary.playlist.events.b(K6.a.ANTHEM_QUICK_ACTION_REFRESH, CLIENT_REFRESH_ALL_NO_MIN_COUNT));
                return;
            }
        }
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60707C, Boolean.TRUE);
        this.loadingText.setValue(displayString);
        this._safetyMessage.setValue(null);
        if (onCollapseSheet != null) {
            onCollapseSheet.invoke();
        }
        Objects.toString(this.loadingText.getValue());
        C1699g.c(c0.a(this), null, null, new c(queryText, action, displayString, this, null), 3);
        updateEditStateOnQuerySubmissionEvent();
        this._queryEventForMetrics.setValue(new t(queryText, action, indexOfQuerySelected));
    }

    public final void endSession() {
        this._endEditSessionLiveData.setValue(this.playlistEditSession);
    }

    public final x0<String> getAnthemUpdate() {
        return this.anthemUpdate;
    }

    public final Application getApp() {
        return this.app;
    }

    public final x0<List<p277n7.a.C0776a>> getArtworkCovers() {
        return this.artworkCovers;
    }

    public final int getCoverSelected() {
        return this.coverSelected;
    }

    public final x0<EnumC2454e> getCpuLoadState() {
        return this.cpuLoadState;
    }

    public final int getCurrentCoverIndex() {
        int i10 = this.coverSelected;
        if (i10 > 0) {
            return i10;
        }
        n7.a.d dVar = this.initState;
        if (dVar == n7.a.d.FOUR_UP) {
            return 1;
        }
        if (dVar != n7.a.d.GENERATED_ARTWORK || this.currentGeneratedArtRecipeId == n7.a.b.EXPRESSION_0.a()) {
            return 0;
        }
        p277n7.a aVar = p277n7.a.f65763a;
        List<p277n7.a.C0776a> value = this._artworkCovers.getValue();
        int i11 = this.currentGeneratedArtRecipeId;
        aVar.getClass();
        return p277n7.a.c(i11, value);
    }

    public final x0<Boolean> getData() {
        return this.data;
    }

    public final p277n7.a.C0776a getDefaultCover() {
        MediaEntity mediaEntityK;
        J9.a aVar = this.playlistEditSession;
        int i10 = 0;
        if (aVar != null && (mediaEntityK = aVar.k(0)) != null) {
            if (mediaEntityK.getPersistentId() == null) {
                mediaEntityK.getId();
            } else {
                mediaEntityK.getPersistentId();
            }
            this.coversColors = p277n7.a.b(mediaEntityK);
        }
        p277n7.a aVar2 = p277n7.a.f65763a;
        Context applicationContext = this.app.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        String value = this._titleToShow.getValue();
        List<String> colors = this.coversColors;
        aVar2.getClass();
        kotlin.jvm.internal.l.g(colors, "colors");
        AttributeSet attributeSet = null;
        if (colors.isEmpty()) {
            return null;
        }
        p123fc.d dVar = new p123fc.d(applicationContext, attributeSet, 6, i10);
        dVar.setIncomingColors(colors);
        return new p277n7.a.C0776a(value, n7.a.b.EXPRESSION_9.a(), colors, -1, null, null, null, dVar, null, 880);
    }

    public final String getDismissDialogTitle() {
        String value = this._titleToShow.getValue();
        if (value.length() == 0) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            value = J3.r.e(R.string.playlist, "getString(...)");
        }
        return value;
    }

    public final x0<com.apple.android.music.collection.mediaapi.viewmodel.j> getEditState() {
        return this.editState;
    }

    public final androidx.lifecycle.H<J9.a> getEndEditSessionLiveData() {
        return this._endEditSessionLiveData;
    }

    public final boolean getEndTriggeredExternally() {
        return this.endTriggeredExternally;
    }

    public final x0<com.apple.android.medialibrary.playlist.events.b> getErrorEventFlow() {
        return this.errorEventFlow;
    }

    public final InterfaceC7000t0<String> getFirstTrackArtwork() {
        return this.firstTrackArtwork;
    }

    public final x0<C2558y> getFirstTrackColor() {
        return this.firstTrackColor;
    }

    public final x0<String> getGenerationMessage() {
        return this.generationMessage;
    }

    public final boolean getHidePublicSwitch() {
        return ((Boolean) this.hidePublicSwitch.getValue()).booleanValue();
    }

    public final M0.q<C6569f> getIdeasList() {
        return this.ideasList;
    }

    /* JADX INFO: renamed from: getInitialBackgroundColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getInitialBackgroundColor() {
        return this.initialBackgroundColor;
    }

    public final EnumC4181w0 getLaunchMode() {
        return this.launchMode;
    }

    public final MutableLiveData<String[]> getLiveImageUrls() {
        return this.liveImageUrls;
    }

    public final InterfaceC7000t0<String> getLoadingText() {
        return this.loadingText;
    }

    public final String getMetricsPageId() {
        MediaEntity mediaEntity;
        if (this.pid == 0 || (mediaEntity = this.playlistBeingEdited) == null) {
            return METRICS_PLAYLISTEDIT_NEWPLAYLIST_PAGE_ID;
        }
        if (mediaEntity != null) {
            return mediaEntity.getId();
        }
        return null;
    }

    public final x0<Boolean> getMotionEnabled() {
        return this.motionEnabled;
    }

    public final String getNewDescription() {
        return this.newDescription;
    }

    public final x0<Integer> getNumOfItemsInSession() {
        return this.numOfItemsInSession;
    }

    public final j0<Integer> getNumTrackSelectedForDeletion() {
        return this.numTrackSelectedForDeletion;
    }

    public final MediaApiResponse getPageResponse() {
        MediaApiResponse mediaApiResponse = this.pageResponse;
        if (mediaApiResponse != null) {
            return mediaApiResponse;
        }
        kotlin.jvm.internal.l.m("pageResponse");
        throw null;
    }

    public final long getPid() {
        return this.pid;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPlaylistDuration(Continuation<? super Long> continuation) {
        e eVar;
        long jLongValue;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f39459c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f39459c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objI = eVar.f39457a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f39459c;
        if (i11 == 0) {
            p020ai.r.b(objI);
            J9.a aVar = this.playlistEditSession;
            if (aVar != null) {
                eVar.f39459c = 1;
                objI = aVar.i();
                if (objI == obj) {
                    return obj;
                }
            } else {
                jLongValue = 0;
            }
            return new Long(jLongValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(objI);
        jLongValue = ((Number) objI).longValue();
        return new Long(jLongValue);
    }

    public final InterfaceC7000t0<Boolean> getPlaylistPublicSwitchState() {
        return this.playlistPublicSwitchState;
    }

    public final InterfaceC1721r0 getPlaylistSaveJob() {
        return this.playlistSaveJob;
    }

    /* JADX INFO: renamed from: getPlaylistSession, reason: from getter */
    public final J9.a getPlaylistEditSession() {
        return this.playlistEditSession;
    }

    public final x0<t> getQueryEventForMetrics() {
        return this.queryEventForMetrics;
    }

    public final List<p378s7.z> getQuickActionData(boolean isPlaylistTitleEmpty) {
        ArrayList arrayList = new ArrayList();
        BagConfig bagConfigB = C1151a.b();
        List<String> disabledQuickActionsDictionary = bagConfigB != null ? bagConfigB.getDisabledQuickActionsDictionary() : null;
        if (disabledQuickActionsDictionary == null || disabledQuickActionsDictionary.size() < 4) {
            Context applicationContext = this.app.getApplicationContext();
            C2243n c2243n = new C2243n(this, 1);
            if (disabledQuickActionsDictionary == null || !disabledQuickActionsDictionary.contains(K9.a.ADD.getTitle())) {
                String string = applicationContext.getString(R.string.quick_action_add_more_songs);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                arrayList.add(new p378s7.z(string, R.drawable.quickactions_addmusic, K9.a.ADD, c2243n));
            }
            if (disabledQuickActionsDictionary == null || !disabledQuickActionsDictionary.contains(K9.a.REFRESH.getTitle())) {
                String string2 = applicationContext.getString(R.string.quick_action_refresh_playlist);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                arrayList.add(new p378s7.z(string2, R.drawable.quickactions_refresh, K9.a.REFRESH, c2243n));
            }
            if (disabledQuickActionsDictionary == null || !disabledQuickActionsDictionary.contains(K9.a.REORDER.getTitle())) {
                String string3 = applicationContext.getString(R.string.quick_action_smart_reorder);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                K9.a aVar = K9.a.REORDER;
                J9.a aVar2 = this.playlistEditSession;
                arrayList.add(new p378s7.z(string3, R.drawable.playlist_editing_quickaction_reorder, aVar, (aVar2 != null ? aVar2.numOfItems() : 0) > 1 ? c2243n : null));
            }
            if (!(disabledQuickActionsDictionary != null && disabledQuickActionsDictionary.contains(K9.a.TITLE.getTitle()))) {
                String string4 = isPlaylistTitleEmpty ? applicationContext.getString(R.string.quick_action_generate_title) : applicationContext.getString(R.string.quick_action_refresh_title);
                kotlin.jvm.internal.l.d(string4);
                arrayList.add(new p378s7.z(string4, R.drawable.playlist_editing_quickaction_refreshtitle, K9.a.TITLE, c2243n));
            }
        }
        return arrayList;
    }

    public final x0<String> getRationaleState() {
        return this.rationaleState;
    }

    public final String getRevisionId() {
        J9.a aVar = this.playlistEditSession;
        if (aVar != null) {
            return aVar.h();
        }
        return null;
    }

    public final x0<K6.b> getSafetyMessage() {
        return this.safetyMessage;
    }

    public final String getSessionId() {
        J9.a aVar = this.playlistEditSession;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public final x0<n0> getShaderState() {
        return this.shaderState;
    }

    public final androidx.lifecycle.H<J9.a> getStartEditSessionLiveData() {
        return this._startEditSessionLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    public final androidx.lifecycle.H<List<MediaEntity>> getSuggestedSongs(boolean refreshButtonClicked) {
        String name;
        String requestBodyWithImpressions;
        Attributes attributes;
        if (this.suggestedSongsRepo == null) {
            this.suggestedSongsRepo = new z(c0.a(this), this.playlistBeingEdited, this.playlistEditSession);
        }
        if (refreshButtonClicked) {
            C1699g.c(c0.a(this), null, null, new f(null), 3);
        }
        z zVar = this.suggestedSongsRepo;
        kotlin.jvm.internal.l.d(zVar);
        LinkedHashMap linkedHashMapT = p042bi.H.t(new Pair("limit", "25"), new Pair("types", "songs"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        if (zVar.a().getValue() != null && !refreshButtonClicked) {
            return zVar.a();
        }
        MediaEntity mediaEntity = zVar.f39663b;
        String universalCloudLibraryId = mediaEntity != null ? mediaEntity.getUniversalCloudLibraryId() : null;
        if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (name = attributes.getName()) == null) {
            name = " ";
        } else {
            if (name.length() <= 0) {
                name = null;
            }
            if (name == null) {
                name = " ";
            }
        }
        if (zVar.f39666e == null) {
            zVar.f39666e = new PlaylistSuggestionData(name, new TargetContent(universalCloudLibraryId, "playlists"));
        }
        PlaylistSuggestionData playlistSuggestionData = zVar.f39666e;
        if (playlistSuggestionData == null || (requestBodyWithImpressions = playlistSuggestionData.getRequestBodyWithImpressions()) == null) {
            return zVar.a();
        }
        Pattern pattern = jk.w.f61470e;
        jk.B b10 = C.a.b(requestBodyWithImpressions, jk.w.a.b(AppleHeaderName.ContentTypeApplicationJson));
        Xj.c cVar = Y.f13596a;
        C1699g.c(zVar.f39662a, Xj.b.f26480b, null, new y(zVar, linkedHashMapT, b10, refreshButtonClicked, null), 2);
        return zVar.a();
    }

    public final Qj.n0<MediaEntity> getSuggestedSongsMetrics() {
        return this.suggestedSongsMetrics;
    }

    public final x0<String> getTitleToShow() {
        return this.titleToShow;
    }

    public final x0<Integer> getTypingSpeed() {
        return this.typingSpeed;
    }

    public final void goToEditCoverFragment(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        Bundle bundle = new Bundle();
        ExtensionsKt.k(bundle, EnumC4181w0.COVER_ONLY);
        M9.p.c(context, bundle.getInt("intent_destination_id", R.id.destination_none), bundle, false);
    }

    public final boolean hideUndoRedoButtons() {
        if (this.numOfItemsInSession.getValue().intValue() <= 0) {
            J9.a aVar = this.playlistEditSession;
            if ((aVar != null ? aVar.numOfItems() : 0) <= 0 && this.playlistBeingEdited == null) {
                J9.a aVar2 = this.playlistEditSession;
                if ((aVar2 == null || aVar2.B()) ? false : true) {
                    J9.a aVar3 = this.playlistEditSession;
                    if ((aVar3 == null || aVar3.p()) ? false : true) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isAnthemEnabled() {
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || !bagConfigB.getIsAnthemEnabled()) {
            return false;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return !C4153i.y(AppleMusicApplication.a.a());
    }

    /* JADX INFO: renamed from: isEditMetaDataOnly, reason: from getter */
    public final boolean getIsEditMetaDataOnly() {
        return this.isEditMetaDataOnly;
    }

    public final boolean isEmpty() {
        return this.numOfItemsInSession.getValue().intValue() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isEmptyState(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1679005123);
        boolean z10 = ((Number) C4.f.c(this.numOfItemsInSession, interfaceC6988n).getValue()).intValue() == 0;
        interfaceC6988n.J();
        return z10;
    }

    public final boolean isFeatureInBeta() {
        BagConfig bagConfigB = C1151a.b();
        return bagConfigB != null && bagConfigB.getIsPlaylistEditFeatureInBeta();
    }

    public final boolean isNewPlaylist() {
        return this.playlistBeingEdited == null;
    }

    /* JADX INFO: renamed from: isPlaylistCollaborated, reason: from getter */
    public final boolean getIsCollaboratedPlaylist() {
        return this.isCollaboratedPlaylist;
    }

    public final boolean isPlaylistCollaborator() {
        return this.isCollaboratedPlaylist && this.containerCollaboratorStatus == B6.a.ActiveCollaborator.a();
    }

    public final boolean isPlaylistHost() {
        return this.containerCollaboratorStatus == B6.a.Host.a();
    }

    public final boolean isTrackSelectedForDeletion(int itemPosition) {
        return this.indicesSelectedForDeletion.contains(Integer.valueOf(itemPosition));
    }

    public final void moveItem(int from, int to) {
        J9.a aVar = this.playlistEditSession;
        if (aVar != null) {
            aVar.moveItemToIdx(from, to);
        }
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        MutableLiveData mutableLiveDataSessionLiveData;
        J9.a aVar = this.playlistEditSession;
        if (aVar == null || (mutableLiveDataSessionLiveData = aVar.sessionLiveData()) == null) {
            return;
        }
        mutableLiveDataSessionLiveData.removeObserver(this.sessionObserver);
    }

    public final void onEditTextFocusChanged(boolean hasFocus) {
        com.apple.android.music.collection.mediaapi.viewmodel.j value = this.editState.getValue();
        boolean zIsEmpty = isEmpty();
        Objects.toString(value);
        com.apple.android.music.collection.mediaapi.viewmodel.j jVar = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE;
        com.apple.android.music.collection.mediaapi.viewmodel.j jVar2 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT;
        com.apple.android.music.collection.mediaapi.viewmodel.j jVar3 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT;
        boolean zContains = p042bi.n.q0(new com.apple.android.music.collection.mediaapi.viewmodel.j[]{jVar, jVar2, jVar3}).contains(value);
        if (zIsEmpty && zContains) {
            if (hasFocus) {
                jVar = jVar2;
            } else if (value != jVar2 && value != jVar3) {
                jVar = value;
            }
            if (jVar != value) {
                setEditState(jVar);
            }
        }
    }

    public final void onFirstTrackInfoChanged(p453w7.q0 trackInfo) {
        kotlin.jvm.internal.l.g(trackInfo, "trackInfo");
        setFirstTrackArtwork(trackInfo.f80540b);
        j0<C2558y> j0Var = this._firstTrackColor;
        String str = trackInfo.f80541c;
        j0Var.setValue(new C2558y(F3.m.A(C2558y.b(str != null ? ExtensionsKt.y(str) : C2558y.f23304b, 0.4f), C2558y.b(C2558y.f23304b, 0.6f))));
    }

    public final InterfaceC1721r0 onSavePlaylist(String description) {
        J0 j0C = C1699g.c(c0.a(this), null, null, new k(description, null), 3);
        this.playlistSaveJob = j0C;
        return j0C;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    public final void onSuggestedSongClicked(int position) {
        MediaEntity mediaEntityRemove;
        z zVar = this.suggestedSongsRepo;
        if (zVar == null) {
            mediaEntityRemove = null;
        } else {
            List<MediaEntity> value = zVar.a().getValue();
            ArrayList arrayListO0 = value != null ? p042bi.v.O0(value) : new ArrayList();
            if (position >= arrayListO0.size()) {
                mediaEntityRemove = null;
            } else {
                arrayListO0.size();
                mediaEntityRemove = arrayListO0.remove(position);
                zVar.a().postValue(arrayListO0);
            }
        }
        if (mediaEntityRemove != null) {
            mediaEntityRemove.toString();
            C1699g.c(c0.a(this), null, null, new l(mediaEntityRemove, null), 3);
        }
    }

    public final void playlistDescriptionUpdated(String description) {
        kotlin.jvm.internal.l.g(description, "description");
        this.newDescription = description;
    }

    public final void playlistPublicStateUpdated(boolean isPublic) {
        this.playlistPublicSwitchState.setValue(Boolean.valueOf(isPublic));
    }

    public final void populateCoversData(boolean customArtworkSet) {
        EnumC4181w0 enumC4181w0;
        String str;
        CoverArtworkRecipe coverArtworkRecipeV;
        Integer id2;
        CoverArtworkRecipe coverArtworkRecipeV2;
        MediaEntity mediaEntityK;
        J9.a aVar = this.playlistEditSession;
        if (aVar != null && (mediaEntityK = aVar.k(0)) != null) {
            this.coversColors = p277n7.a.b(mediaEntityK);
        }
        String str2 = this.playlistImageUrl;
        if ((str2 != null && str2.length() != 0 && !kotlin.jvm.internal.l.c(this.playlistImageUrl, "error url")) || (enumC4181w0 = this.launchMode) == EnumC4181w0.NEW_PLAYLIST || enumC4181w0 == EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS) {
            J9.a aVar2 = this.playlistEditSession;
            String version = (aVar2 == null || (coverArtworkRecipeV2 = aVar2.v()) == null) ? null : coverArtworkRecipeV2.getVersion();
            if (version == null || !version.equals("1.0") || customArtworkSet) {
                this.initState = n7.a.d.CUSTOM_ARTWORK;
            } else {
                J9.a aVar3 = this.playlistEditSession;
                this.currentGeneratedArtRecipeId = (aVar3 == null || (coverArtworkRecipeV = aVar3.v()) == null || (id2 = coverArtworkRecipeV.getId()) == null) ? -1 : id2.intValue();
                this.initState = n7.a.d.GENERATED_ARTWORK;
            }
        } else {
            List<String> list = this.playlistImageUrls;
            if (list != null && !kotlin.jvm.internal.l.c((String) p042bi.v.e0(0, list), "error url")) {
                this.initState = n7.a.d.FOUR_UP;
            }
        }
        J9.a aVar4 = this.playlistEditSession;
        String playlistProperty = (customArtworkSet || (str = this.playlistImageUrl) == null) ? aVar4 != null ? aVar4.getPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL) : null : str;
        j0<List<p277n7.a.C0776a>> j0Var = this._artworkCovers;
        p277n7.a aVar5 = p277n7.a.f65763a;
        Context applicationContext = this.app.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        String value = this._titleToShow.getValue();
        List<String> list2 = this.coversColors;
        J9.a aVar6 = this.playlistEditSession;
        n7.a.d dVar = this.initState;
        List<String> list3 = this.playlistImageUrls;
        boolean zIsPlaylistCollaborator = isPlaylistCollaborator();
        aVar5.getClass();
        j0Var.setValue(p277n7.a.d(applicationContext, value, list2, aVar6, dVar, playlistProperty, list3, zIsPlaylistCollaborator));
        CoverArtworkRecipe coverArtworkRecipe = this.coverArtworkRecipe;
        n7.a.d dVar2 = this.initState;
        Objects.toString(coverArtworkRecipe);
        Objects.toString(dVar2);
    }

    public final void redo() {
        C1699g.c(c0.a(this), null, null, new m(null), 3);
    }

    public final void removeItemAtIndex(int posToRemove) {
        J9.a aVar = this.playlistEditSession;
        if (posToRemove < (aVar != null ? aVar.numOfItems() : 0)) {
            J9.a aVar2 = this.playlistEditSession;
            if (aVar2 != null) {
                aVar2.removeItemAtIdx(posToRemove);
            }
            j0<Integer> j0Var = this._numOfItemsInSession;
            J9.a aVar3 = this.playlistEditSession;
            j0Var.setValue(Integer.valueOf(aVar3 != null ? aVar3.numOfItems() : 0));
        } else {
            J9.a aVar4 = this.playlistEditSession;
            if (aVar4 != null) {
                aVar4.numOfItems();
            }
        }
        if (posToRemove == 0) {
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 3, null);
        }
    }

    public final void removeSelectedTracks() {
        J jF = p042bi.s.F(p042bi.v.D0(this.indicesSelectedForDeletion));
        J9.a aVar = this.playlistEditSession;
        if (aVar != null) {
            aVar.q(jF);
        }
        j0<Integer> j0Var = this._numOfItemsInSession;
        J9.a aVar2 = this.playlistEditSession;
        j0Var.setValue(Integer.valueOf(aVar2 != null ? aVar2.numOfItems() : 0));
        if (this.indicesSelectedForDeletion.contains(0)) {
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 3, null);
        }
        this.indicesSelectedForDeletion.clear();
        this.numTrackSelectedForDeletion.setValue(0);
    }

    public final void resetErrorAfterDisplay() {
        this._errorEventFlow.setValue(null);
    }

    public final Object savePlaylist(Integer num, boolean z10, Continuation<? super Unit> continuation) {
        p277n7.a.C0776a defaultCover;
        if (z10) {
            J9.a aVar = this.playlistEditSession;
            if (aVar != null) {
                aVar.F(this._titleToShow.getValue());
            }
            saveDescriptionToPlaylistSession();
            savePlaylistPublicState();
            if (num != null) {
                List<p277n7.a.C0776a> value = this.artworkCovers.getValue();
                defaultCover = value != null ? (p277n7.a.C0776a) p042bi.v.e0(num.intValue(), value) : null;
            } else {
                defaultCover = getDefaultCover();
            }
            if (defaultCover != null) {
                savePlaylistExpression(defaultCover);
            } else {
                J9.a aVar2 = this.playlistEditSession;
                if (aVar2 != null) {
                    aVar2.w(new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C5263g) null));
                }
            }
            J9.a aVar3 = this.playlistEditSession;
            if (aVar3 != null) {
                Object objX = aVar3.x(continuation);
                return objX == p129fi.a.COROUTINE_SUSPENDED ? objX : Unit.f62964a;
            }
        }
        return Unit.f62964a;
    }

    public final void selectAllForDeletion(boolean isSelected) {
        List<Integer> listP0 = isSelected ? p042bi.v.P0(p425ui.j.n(0, this.numOfItemsInSession.getValue().intValue())) : new ArrayList<>();
        this.indicesSelectedForDeletion = listP0;
        this.numTrackSelectedForDeletion.setValue(Integer.valueOf(listP0.size()));
    }

    public final void selectTrackIndexForDeletion(boolean isSelected, int itemPosition) {
        if (isSelected) {
            this.indicesSelectedForDeletion.add(Integer.valueOf(itemPosition));
        } else {
            this.indicesSelectedForDeletion.remove(Integer.valueOf(itemPosition));
        }
        this.numTrackSelectedForDeletion.setValue(Integer.valueOf(this.indicesSelectedForDeletion.size()));
    }

    public final void setCoverSelected(int i10) {
        this.coverSelected = i10;
    }

    public final void setEditMetaDataOnly(boolean z10) {
        this.isEditMetaDataOnly = z10;
    }

    public final void setEditState(com.apple.android.music.collection.mediaapi.viewmodel.j state) {
        kotlin.jvm.internal.l.g(state, "state");
        if (state != this.editState.getValue()) {
            state.toString();
            this._editState.setValue(state);
            C1699g.c(c0.a(this), null, null, new p(state, null), 3);
        }
    }

    public final void setEndSessionTriggeredExternally(boolean endTriggeredExternally) {
        this.endTriggeredExternally = endTriggeredExternally;
    }

    public final void setEndTriggeredExternally(boolean z10) {
        this.endTriggeredExternally = z10;
    }

    public final void setIdeasList(M0.q<C6569f> qVar) {
        kotlin.jvm.internal.l.g(qVar, "<set-?>");
        this.ideasList = qVar;
    }

    public final void setLaunchMode(EnumC4181w0 enumC4181w0) {
        kotlin.jvm.internal.l.g(enumC4181w0, "<set-?>");
        this.launchMode = enumC4181w0;
    }

    public final void setLiveImageUrls(MutableLiveData<String[]> mutableLiveData) {
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.liveImageUrls = mutableLiveData;
    }

    public final void setLoadingText(InterfaceC7000t0<String> interfaceC7000t0) {
        kotlin.jvm.internal.l.g(interfaceC7000t0, "<set-?>");
        this.loadingText = interfaceC7000t0;
    }

    public final void setNewDescription(String str) {
        this.newDescription = str;
    }

    public final void setPageResponse(MediaApiResponse mediaApiResponse) {
        kotlin.jvm.internal.l.g(mediaApiResponse, "<set-?>");
        this.pageResponse = mediaApiResponse;
    }

    public final void setPid(long j10) {
        this.pid = j10;
    }

    public final void setPlaylistSaveJob(InterfaceC1721r0 interfaceC1721r0) {
        this.playlistSaveJob = interfaceC1721r0;
    }

    public final void setTitleToShow(String title) {
        kotlin.jvm.internal.l.g(title, "title");
        this._titleToShow.setValue(title);
    }

    public final void setTypingSpeed(int speed) {
        int iH = p425ui.j.h(speed, 0, 4);
        if (iH != this._typingSpeed.getValue().intValue()) {
            this._typingSpeed.setValue(Integer.valueOf(iH));
            Objects.toString(this._typingSpeed.getValue());
        }
    }

    public final void startAddMusicMode(Bundle arguments, C1812w navCtrl) {
        Bundle bundle;
        kotlin.jvm.internal.l.g(navCtrl, "navCtrl");
        if (arguments == null || (bundle = arguments.deepCopy()) == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        bundle2.putBoolean("intent_key_is_dialog_flow", true);
        bundle2.putLong("intent_key_edit_playlist_item_id", getPid());
        MediaEntity mediaEntity = this.playlistBeingEdited;
        if (mediaEntity != null) {
            bundle2.putSerializable("intent_key_edit_playlist_item", mediaEntity.toCollectionItemView(null, false));
            bundle2.putBoolean("intent_key_is_editing_collaboration_playlist", this.isCollaboratedPlaylist);
        }
        J9.a aVar = this.playlistEditSession;
        if (aVar != null) {
            bundle2.putInt("intent_key_playlist_track_count", aVar.numOfItems());
        }
        M9.p.p(navCtrl, R.id.action_add_music, bundle2, null, null, 12);
    }

    public final void undo() {
        C1699g.c(c0.a(this), null, null, new s(null), 3);
    }

    public final void updatePlaylistWithCroppedImage(Uri customArtworkUri) {
        Attributes attributes;
        LibraryAttributes libraryAttributes;
        kotlin.jvm.internal.l.g(customArtworkUri, "customArtworkUri");
        customArtworkUri.toString();
        updateCustomArtworkInPlaylistSession(customArtworkUri);
        long j10 = this.pid;
        if (j10 != 0) {
            p179i7.j jVar = p179i7.j.INSTANCE;
            jVar.s(j10);
            jVar.u(this.pid);
            MediaEntity mediaEntity = this.playlistBeingEdited;
            String strQ = N.q(this.pid, (mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? null : libraryAttributes.getFetchableArtworkToken(), ArtworkVariantType.DEFAULT);
            if (strQ != null) {
                jVar.v(strQ);
            } else {
                C0993k.e();
            }
        }
        MediaEntity mediaEntity2 = this.playlistBeingEdited;
        if (mediaEntity2 != null && (attributes = mediaEntity2.getAttributes()) != null) {
            String string = customArtworkUri.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            attributes.setArtwork(new Artwork(string));
        }
        populateCoversData(true);
    }
}

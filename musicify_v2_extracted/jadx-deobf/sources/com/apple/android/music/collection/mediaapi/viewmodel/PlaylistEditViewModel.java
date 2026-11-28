package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.AttributeSet;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.Transformations;
import bi.C10056H;
import bi.C10058J;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.C10508b;
import com.apple.android.medialibrary.playlist.events.C10510d;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library3.C12947Q0;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.messaging.Constants;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p028B6.EnumC0244a;
import p047C3.C0532k;
import p048C4.C0558f;
import p053C9.C0589e;
import p066D0.C0737g;
import p093E5.C1001c;
import p112F3.C1255m;
import p114F5.C1288j;
import p129G.C1477b;
import p139G9.C1608c;
import p139G9.C1625t;
import p149Gj.C1709B;
import p150H.C1787a;
import p180I9.C2322d;
import p195J3.C2521r;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p219K6.C3241b;
import p219K6.EnumC3240a;
import p222K9.EnumC3244a;
import p222K9.EnumC3245b;
import p253M0.C3584q;
import p262M9.C3671p;
import p280N6.C3918f;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p298O4.C4390w;
import p355Qj.C4855b0;
import p355Qj.C4859d0;
import p355Qj.C4863f0;
import p355Qj.C4865g0;
import p355Qj.C4867h0;
import p355Qj.C4875l0;
import p355Qj.C4877m0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4900y;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p368Rb.C5052G;
import p368Rb.C5053H;
import p368Rb.C5054I;
import p376Rj.C5499n;
import p389Sb.C6101n;
import p389Sb.C6166w1;
import p408Ta.AbstractC6424n0;
import p408Ta.C6429s;
import p429Ua.EnumC6708e;
import p438V0.C7017y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18089d;
import p641fc.C18447d;
import p689i7.EnumC19125j;
import p712ja.C19367B;
import p712ja.C19403T0;
import p712ja.C19422c;
import p712ja.C19465u0;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p766mb.InterfaceC20601a;
import p776n7.C20765a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p869s7.C23118z;
import p890u3.C23408a;
import p902ui.C23539j;
import p927w7.C24356f;
import p927w7.C24379q0;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import si.AbstractC23209c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 é\u00022\u00020\u0001:\u0002ê\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u00152\b\b\u0002\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJI\u0010'\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0013J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010*J\u0015\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020\u001f¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\b¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\r\u0010;\u001a\u00020\b¢\u0006\u0004\b;\u0010\nJ\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\nJ\u0015\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0010¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\b¢\u0006\u0004\bD\u00109J&\u0010G\u001a\u00020\r2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010F\u001a\u00020\bH\u0086@¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020I2\b\u00104\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\r¢\u0006\u0004\bL\u0010*J\u0015\u0010N\u001a\u00020\r2\u0006\u0010M\u001a\u00020\b¢\u0006\u0004\bN\u00109J\u0015\u0010Q\u001a\u00020\r2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\r¢\u0006\u0004\bS\u0010*J\r\u0010T\u001a\u00020\r¢\u0006\u0004\bT\u0010*J\r\u0010U\u001a\u00020\b¢\u0006\u0004\bU\u0010\nJ\u000f\u0010V\u001a\u00020\bH\u0007¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\b¢\u0006\u0004\bX\u0010\nJ\u001d\u0010[\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020\u0010¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\r2\u0006\u0010]\u001a\u00020\u0010¢\u0006\u0004\b^\u0010\u0013J\r\u0010_\u001a\u00020\b¢\u0006\u0004\b_\u0010\nJ\r\u0010`\u001a\u00020\b¢\u0006\u0004\b`\u0010\nJ\u0010\u0010b\u001a\u00020aH\u0086@¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\r¢\u0006\u0004\bd\u0010*J\u001d\u0010f\u001a\u00020\r2\u0006\u0010e\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\r2\u0006\u0010e\u001a\u00020\b¢\u0006\u0004\bh\u00109J\u001f\u0010m\u001a\u00020\r2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\r¢\u0006\u0004\bq\u0010*J\u000f\u0010r\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\br\u0010pJ\u000f\u0010s\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bs\u0010pJ\u0015\u0010u\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001f¢\u0006\u0004\bu\u00106J\r\u0010v\u001a\u00020\u001f¢\u0006\u0004\bv\u0010pJ\u0015\u0010x\u001a\u00020\r2\u0006\u0010w\u001a\u00020\b¢\u0006\u0004\bx\u00109J\u0015\u0010{\u001a\u00020\r2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u000f\u0010~\u001a\u0004\u0018\u00010}¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0081\u0001\u001a\u00020\r2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0005\b\u0081\u0001\u00106J\u001c\u0010\u0084\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0086\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u008a\u0001\u0010*J\u0019\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0085\u0001J\u0014\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0015\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001fH\u0002¢\u0006\u0005\b\u0093\u0001\u00106J\u0011\u0010\u0094\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0094\u0001\u0010*J\u0011\u0010\u0095\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0095\u0001\u0010*J\u001b\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0096\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\r2\u0007\u0010\u0099\u0001\u001a\u00020}H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009d\u0001\u001a\u00020\r2\u0007\u0010\u009c\u0001\u001a\u00020\u000bH\u0082@¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u009f\u0001\u0010*J(\u0010¢\u0001\u001a\u00020\r2\t\b\u0002\u0010 \u0001\u001a\u00020\b2\t\b\u0002\u0010¡\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0019\u0010¤\u0001\u001a\u00020\r2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0005\b¤\u0001\u0010RJ\u001b\u0010¦\u0001\u001a\u00020\u001f2\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010©\u0001\u001a\u00020\r2\u0007\u0010¨\u0001\u001a\u00020\u001fH\u0002¢\u0006\u0005\b©\u0001\u00106J\u0011\u0010ª\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\bª\u0001\u0010*J\u0011\u0010«\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b«\u0001\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001e\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u001e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u001e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010°\u0001R#\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020\b0´\u00018\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R$\u0010º\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010¶\u0001\u001a\u0006\b»\u0001\u0010¸\u0001R#\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0¼\u00018\u0006¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u0010Â\u0001\u001a\u00030Á\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010\u0092\u0001R\u001f\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R$\u0010È\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010¶\u0001\u001a\u0006\bÉ\u0001\u0010¸\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R(\u0010Í\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Ç\u0001R+\u0010Î\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160´\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010¶\u0001\u001a\u0006\bÏ\u0001\u0010¸\u0001R'\u0010Ð\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0005\bÐ\u0001\u0010\n\"\u0005\bÒ\u0001\u00109R \u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ç\u0001R#\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\bÔ\u0001\u0010¶\u0001\u001a\u0006\bÕ\u0001\u0010¸\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R)\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0005\bÚ\u0001\u0010p\"\u0005\bÛ\u0001\u00106R)\u0010Ü\u0001\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ã\u0001\u001a\u0006\bÝ\u0001\u0010\u0092\u0001\"\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010à\u0001\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Ã\u0001R\u0019\u0010á\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ñ\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R*\u0010æ\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R+\u0010î\u0001\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010ô\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R \u0010û\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R \u0010ý\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010ü\u0001R!\u0010ÿ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010Ç\u0001R&\u0010\u0080\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010¶\u0001\u001a\u0006\b\u0081\u0002\u0010¸\u0001R!\u0010\u0083\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010Ç\u0001R&\u0010\u0084\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010¶\u0001\u001a\u0006\b\u0085\u0002\u0010¸\u0001R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010Ù\u0001R!\u0010\u0087\u0002\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010Ñ\u0001R\u001f\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0088\u0002R\u001b\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010Ù\u0001R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001c\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u008f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0092\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001f\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0088\u0002R7\u0010\u0096\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001f0\u0095\u00020ú\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010ü\u0001\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R#\u0010\u009b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010Ç\u0001\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010\u009e\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010Ñ\u0001R#\u0010\u009f\u0002\u001a\t\u0012\u0004\u0012\u00020\b0¼\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010¾\u0001\u001a\u0006\b \u0002\u0010À\u0001R \u0010¡\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010Ç\u0001R#\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100´\u00018\u0006¢\u0006\u0010\n\u0006\b¢\u0002\u0010¶\u0001\u001a\u0006\b£\u0002\u0010¸\u0001R \u0010¤\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010Ç\u0001R#\u0010¥\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010¶\u0001\u001a\u0006\b¦\u0002\u0010¸\u0001R \u0010§\u0002\u001a\t\u0012\u0004\u0012\u00020\"0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010Ç\u0001R\u0019\u0010¨\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010\u0093\u0002R \u0010©\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010Ç\u0001R#\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0´\u00018\u0006¢\u0006\u0010\n\u0006\bª\u0002\u0010¶\u0001\u001a\u0006\b«\u0002\u0010¸\u0001R \u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010Ç\u0001R#\u0010\u00ad\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100´\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010¶\u0001\u001a\u0006\b®\u0002\u0010¸\u0001R\"\u0010¯\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010Ç\u0001R%\u0010°\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b°\u0002\u0010¶\u0001\u001a\u0006\b±\u0002\u0010¸\u0001R \u0010²\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010Ç\u0001R#\u0010³\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0002\u0010¶\u0001\u001a\u0006\b´\u0002\u0010¸\u0001R!\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010Ç\u0001R$\u0010·\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0002\u0010¶\u0001\u001a\u0006\b¸\u0002\u0010¸\u0001R2\u0010¹\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0002\u0010¾\u0001\u001a\u0006\bº\u0002\u0010À\u0001\"\u0006\b»\u0002\u0010¼\u0002R \u0010¾\u0002\u001a\t\u0012\u0005\u0012\u00030½\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010\u0088\u0002R1\u0010Á\u0002\u001a\n\u0012\u0005\u0012\u00030À\u00020¿\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002\"\u0006\bÅ\u0002\u0010Æ\u0002R'\u0010Ç\u0002\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÇ\u0002\u0010\u0093\u0002\u001a\u0005\bÈ\u0002\u0010B\"\u0005\bÉ\u0002\u0010\u0013R!\u0010Ë\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00020Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0002\u0010Ç\u0001R&\u0010Ì\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010¶\u0001\u001a\u0006\bÍ\u0002\u0010¸\u0001R \u0010Ï\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170Î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R%\u0010Ò\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170Ñ\u00028\u0006¢\u0006\u0010\n\u0006\bÒ\u0002\u0010Ó\u0002\u001a\u0006\bÔ\u0002\u0010Õ\u0002R\u001e\u0010Ö\u0002\u001a\t\u0012\u0004\u0012\u00020\b0Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0002\u0010Ç\u0001R#\u0010×\u0002\u001a\t\u0012\u0004\u0012\u00020\b0´\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0002\u0010¶\u0001\u001a\u0006\bØ\u0002\u0010¸\u0001R\u001b\u0010Ù\u0002\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010ï\u0001R%\u0010M\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bM\u0010Ñ\u0001\u001a\u0005\bÚ\u0002\u0010\n\"\u0005\bÛ\u0002\u00109R!\u0010Þ\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ý\u00020Ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u001f\u0010ã\u0002\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bà\u0002\u0010á\u0002\u001a\u0005\bâ\u0002\u0010\nR\u001c\u0010æ\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F¢\u0006\b\u001a\u0006\bä\u0002\u0010å\u0002R\u001c\u0010è\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F¢\u0006\b\u001a\u0006\bç\u0002\u0010å\u0002¨\u0006ë\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "hideUndoRedoButtons", "()Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;", "state", "", "setEditState", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V", "", "speed", "setTypingSpeed", "(I)V", "refreshButtonClicked", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSuggestedSongs", "(Z)Landroidx/lifecycle/H;", "isPlaylistTitleEmpty", "", "Ls7/z;", "getQuickActionData", "(Z)Ljava/util/List;", "", "queryText", "displayString", "LK9/a;", "action", "indexOfQuerySelected", "Lkotlin/Function0;", "onCollapseSheet", "doAnthemQuery", "(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V", "onCleared", "()V", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "posToRemove", "removeItemAtIndex", "itemPosition", "isTrackSelectedForDeletion", "(I)Z", "removeSelectedTracks", AMSException.ErrorDescription, "playlistDescriptionUpdated", "(Ljava/lang/String;)V", "isPublic", "playlistPublicStateUpdated", "(Z)V", "isPlaylistCollaborated", "isPlaylistHost", "isPlaylistCollaborator", "Landroid/content/Context;", "context", "goToEditCoverFragment", "(Landroid/content/Context;)V", "getCurrentCoverIndex", "()I", "customArtworkSet", "populateCoversData", "selectedArtwork", "finalSaveFromCovers", "savePlaylist", "(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "onSavePlaylist", "(Ljava/lang/String;)LNj/r0;", "endSession", "endTriggeredExternally", "setEndSessionTriggeredExternally", "Landroid/net/Uri;", "customArtworkUri", "updatePlaylistWithCroppedImage", "(Landroid/net/Uri;)V", "redo", "undo", "isNewPlaylist", "isEmptyState", "(Lz0/n;I)Z", "isEmpty", Constants.MessagePayloadKeys.FROM, "to", "moveItem", "(II)V", "position", "onSuggestedSongClicked", "isAnthemEnabled", "isFeatureInBeta", "", "getPlaylistDuration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSelectedIdsForDeletion", "isSelected", "selectTrackIndexForDeletion", "(ZI)V", "selectAllForDeletion", "Landroid/os/Bundle;", "arguments", "LO4/w;", "navCtrl", "startAddMusicMode", "(Landroid/os/Bundle;LO4/w;)V", "getMetricsPageId", "()Ljava/lang/String;", "resetErrorAfterDisplay", "getSessionId", "getRevisionId", "title", "setTitleToShow", "getDismissDialogTitle", "hasFocus", "onEditTextFocusChanged", "Lw7/q0;", "trackInfo", "onFirstTrackInfoChanged", "(Lw7/q0;)V", "Ln7/a$a;", "getDefaultCover", "()Ln7/a$a;", "url", "setFirstTrackArtwork", "LQj/g;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPlaylistData", "()LQj/g;", "persistentId", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "getQueryCommand", "(J)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "loadPlaylistAndSession", "loadEditSession", "createMediaEntityToAdd", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getExistingPlaylist", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "getPlaylistPersistentId", "()J", "playlistTitleUpdated", "saveDescriptionToPlaylistSession", "savePlaylistPublicState", "recipeId", "getCoverPositionForRecipeId", "(I)I", "artworkCover", "savePlaylistExpression", "(Ln7/a$a;)V", "editPlaylistState", "onEditPlaylistStateChanged", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEditStateOnQuerySubmissionEvent", "isAnimationInProgress", "isDataLoaded", "updateEditStateOnQueryProcessingEvent", "(ZZ)V", "updateCustomArtworkInPlaylistSession", "stage", "getGenerationLoadingMessage", "(I)Ljava/lang/String;", "message", "setGenerationLoadingMessage", "startGeneratingLoadingMessages", "resetGenerationLoadingMessage", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "increaseContrast", "LQj/g;", "appMotionEnabled", "reduceMotionEnabled", "systemMotionEnabledFlow", "LQj/x0;", "motionEnabled", "LQj/x0;", "getMotionEnabled", "()LQj/x0;", "LTa/n0;", "shaderState", "getShaderState", "Lz0/t0;", "firstTrackArtwork", "Lz0/t0;", "getFirstTrackArtwork", "()Lz0/t0;", "LV0/y;", "initialBackgroundColor", "J", "getInitialBackgroundColor-0d7_KjU", "LQj/j0;", "_firstTrackColor", "LQj/j0;", "firstTrackColor", "getFirstTrackColor", "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;", "suggestedSongsRepo", "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;", "_artworkCovers", "artworkCovers", "getArtworkCovers", "isEditMetaDataOnly", "Z", "setEditMetaDataOnly", "_titleToShow", "titleToShow", "getTitleToShow", "playlistBeingEdited", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "newDescription", "Ljava/lang/String;", "getNewDescription", "setNewDescription", "pid", "getPid", "setPid", "(J)V", "parentPid", "isAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/utils/w0;", "launchMode", "Lcom/apple/android/music/utils/w0;", "getLaunchMode", "()Lcom/apple/android/music/utils/w0;", "setLaunchMode", "(Lcom/apple/android/music/utils/w0;)V", "playlistEditSession", "LJ9/a;", "playlistSaveJob", "LNj/r0;", "getPlaylistSaveJob", "()LNj/r0;", "setPlaylistSaveJob", "(LNj/r0;)V", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Landroidx/lifecycle/MutableLiveData;", "_startEditSessionLiveData", "Landroidx/lifecycle/MutableLiveData;", "_endEditSessionLiveData", "Lcom/apple/android/medialibrary/playlist/events/b;", "_errorEventFlow", "errorEventFlow", "getErrorEventFlow", "LK6/b;", "_safetyMessage", "safetyMessage", "getSafetyMessage", "playlistImageUrl", "playlistImageUrls", "Ljava/util/List;", "isCollaboratedPlaylist", "coversColors", "firstItemId", "Ln7/a$d;", "initState", "Ln7/a$d;", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "currentGeneratedArtRecipeId", "I", "indicesSelectedForDeletion", "", "liveImageUrls", "getLiveImageUrls", "()Landroidx/lifecycle/MutableLiveData;", "setLiveImageUrls", "(Landroidx/lifecycle/MutableLiveData;)V", "numTrackSelectedForDeletion", "getNumTrackSelectedForDeletion", "()LQj/j0;", "initPlaylistPublicState", "playlistPublicSwitchState", "getPlaylistPublicSwitchState", "_numOfItemsInSession", "numOfItemsInSession", "getNumOfItemsInSession", "_anthemUpdate", "anthemUpdate", "getAnthemUpdate", "_anthemAction", "containerCollaboratorStatus", "_editState", "editState", "getEditState", "_typingSpeed", "typingSpeed", "getTypingSpeed", "_rationaleState", "rationaleState", "getRationaleState", "_generationMessage", "generationMessage", "getGenerationMessage", "LUa/e;", "_cpuLoadState", "cpuLoadState", "getCpuLoadState", "loadingText", "getLoadingText", "setLoadingText", "(Lz0/t0;)V", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "anthemSuggestions", "LM0/q;", "Lw7/f;", "ideasList", "LM0/q;", "getIdeasList", "()LM0/q;", "setIdeasList", "(LM0/q;)V", "coverSelected", "getCoverSelected", "setCoverSelected", "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;", "_queryEventForMetrics", "queryEventForMetrics", "getQueryEventForMetrics", "LQj/i0;", "_suggestedSongsMetrics", "LQj/i0;", "LQj/n0;", "suggestedSongsMetrics", "LQj/n0;", "getSuggestedSongsMetrics", "()LQj/n0;", "_data", "data", "getData", "generationMessageJob", "getEndTriggeredExternally", "setEndTriggeredExternally", "Landroidx/lifecycle/K;", "Lcom/apple/android/medialibrary/playlist/events/f;", "sessionObserver", "Landroidx/lifecycle/K;", "hidePublicSwitch$delegate", "Lai/k;", "getHidePublicSwitch", "hidePublicSwitch", "getStartEditSessionLiveData", "()Landroidx/lifecycle/H;", "startEditSessionLiveData", "getEndEditSessionLiveData", "endEditSessionLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistEditViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final String CLIENT_NETWORKISSUE_IDENTIFIED = "client_network";
    public static final String CLIENT_REFRESH_ALL_NO_MIN_COUNT = "no_min_count_to_refresh";
    private static final long GENERATION_MESSAGE_DURATION = 3000;
    private static final long GENERATION_MESSAGE_DURATION_2 = 7000;
    private static final String METRICS_PLAYLISTEDIT_NEWPLAYLIST_PAGE_ID = "NewPlaylist";
    public static final int REFRESH_ALL_MIN_COUNT = 1;
    private static final String TAG = "PlaylistEditViewModel";
    private InterfaceC4871j0<EnumC3244a> _anthemAction;
    private InterfaceC4871j0<String> _anthemUpdate;
    private InterfaceC4871j0<List<C20765a.a>> _artworkCovers;
    private InterfaceC4871j0<EnumC6708e> _cpuLoadState;
    private final InterfaceC4871j0<Boolean> _data;
    private InterfaceC4871j0<EnumC11156j> _editState;
    private final MutableLiveData<InterfaceC2854a> _endEditSessionLiveData;
    private final InterfaceC4871j0<C10508b> _errorEventFlow;
    private final InterfaceC4871j0<C7017y> _firstTrackColor;
    private InterfaceC4871j0<String> _generationMessage;
    private InterfaceC4871j0<Integer> _numOfItemsInSession;
    private final InterfaceC4871j0<C11166t> _queryEventForMetrics;
    private InterfaceC4871j0<String> _rationaleState;
    private final InterfaceC4871j0<C3241b> _safetyMessage;
    private final MutableLiveData<InterfaceC2854a> _startEditSessionLiveData;
    private final InterfaceC4869i0<MediaEntity> _suggestedSongsMetrics;
    private InterfaceC4871j0<String> _titleToShow;
    private InterfaceC4871j0<Integer> _typingSpeed;
    private List<Edits> anthemSuggestions;
    private final InterfaceC4899x0<String> anthemUpdate;
    private final Application app;
    private final InterfaceC4864g<Boolean> appMotionEnabled;
    private final InterfaceC4899x0<List<C20765a.a>> artworkCovers;
    private int containerCollaboratorStatus;
    private CoverArtworkRecipe coverArtworkRecipe;
    private int coverSelected;
    private List<String> coversColors;
    private final InterfaceC4899x0<EnumC6708e> cpuLoadState;
    private int currentGeneratedArtRecipeId;
    private final InterfaceC4899x0<Boolean> data;
    private final InterfaceC4899x0<EnumC11156j> editState;
    private boolean endTriggeredExternally;
    private final InterfaceC4899x0<C10508b> errorEventFlow;
    private String firstItemId;
    private final InterfaceC25623t0<String> firstTrackArtwork;
    private final InterfaceC4899x0<C7017y> firstTrackColor;
    private final InterfaceC4899x0<String> generationMessage;
    private InterfaceC4124r0 generationMessageJob;

    /* JADX INFO: renamed from: hidePublicSwitch$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k hidePublicSwitch;
    private C3584q<C24356f> ideasList;
    private final InterfaceC4864g<Boolean> increaseContrast;
    private List<Integer> indicesSelectedForDeletion;
    private boolean initPlaylistPublicState;
    private C20765a.d initState;
    private final long initialBackgroundColor;
    private boolean isAddItemToPlaylist;
    private boolean isCollaboratedPlaylist;
    private boolean isEditMetaDataOnly;
    private CollectionItemView itemToAddToPlaylist;
    private EnumC15594w0 launchMode;
    private MutableLiveData<String[]> liveImageUrls;
    private InterfaceC25623t0<String> loadingText;
    private final InterfaceC4899x0<Boolean> motionEnabled;
    private String newDescription;
    private final InterfaceC4899x0<Integer> numOfItemsInSession;
    private final InterfaceC4871j0<Integer> numTrackSelectedForDeletion;
    public MediaApiResponse pageResponse;
    private long parentPid;
    private long pid;
    private MediaEntity playlistBeingEdited;
    private InterfaceC2854a playlistEditSession;
    private String playlistImageUrl;
    private List<String> playlistImageUrls;
    private final InterfaceC25623t0<Boolean> playlistPublicSwitchState;
    private InterfaceC4124r0 playlistSaveJob;
    private final InterfaceC4899x0<C11166t> queryEventForMetrics;
    private final InterfaceC4899x0<String> rationaleState;
    private final InterfaceC4864g<Boolean> reduceMotionEnabled;
    private final InterfaceC4899x0<C3241b> safetyMessage;
    private final InterfaceC9141K<C10512f> sessionObserver;
    private final InterfaceC4899x0<AbstractC6424n0> shaderState;
    private final InterfaceC4879n0<MediaEntity> suggestedSongsMetrics;
    private C11172z suggestedSongsRepo;
    private final InterfaceC4864g<Boolean> systemMotionEnabledFlow;
    private final InterfaceC4899x0<String> titleToShow;
    private final InterfaceC4899x0<Integer> typingSpeed;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11090b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40624a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f40625b;

        static {
            int[] iArr = new int[EnumC3245b.values().length];
            try {
                iArr[EnumC3245b.IDEAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3245b.UNDO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3245b.REDO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3245b.QUERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3245b.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC3245b.MOVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f40624a = iArr;
            int[] iArr2 = new int[EnumC11156j.values().length];
            try {
                iArr2[EnumC11156j.GENERATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC11156j.GENERATED_TRACKS_LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC11156j.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f40625b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$doAnthemQuery$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {719}, m24906m = "invokeSuspend")
    public static final class C11091c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public PlaylistEditViewModel f40626a;

        /* JADX INFO: renamed from: b */
        public EnumC3244a f40627b;

        /* JADX INFO: renamed from: c */
        public int f40628c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f40629d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnumC3244a f40630e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f40631f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ PlaylistEditViewModel f40632g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11091c(String str, EnumC3244a enumC3244a, String str2, PlaylistEditViewModel playlistEditViewModel, Continuation<? super C11091c> continuation) {
            super(2, continuation);
            this.f40629d = str;
            this.f40630e = enumC3244a;
            this.f40631f = str2;
            this.f40632g = playlistEditViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11091c(this.f40629d, this.f40630e, this.f40631f, this.f40632g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11091c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC3244a enumC3244a;
            PlaylistEditViewModel playlistEditViewModel;
            EnumC3244a enumC3244a2;
            PlaylistEditViewModel playlistEditViewModel2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40628c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                enumC3244a = this.f40630e;
                String title = this.f40629d;
                if (title == null) {
                    title = enumC3244a != EnumC3244a.QUERY ? enumC3244a.getTitle() : null;
                }
                String unused = PlaylistEditViewModel.TAG;
                Objects.toString(enumC3244a);
                if (title != null) {
                    playlistEditViewModel = this.f40632g;
                    InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
                    if (interfaceC2854a != null) {
                        this.f40626a = playlistEditViewModel;
                        this.f40627b = enumC3244a;
                        this.f40628c = 1;
                        if (interfaceC2854a.mo3685j(title, enumC3244a) == enumC18475a) {
                            return enumC18475a;
                        }
                        enumC3244a2 = enumC3244a;
                        playlistEditViewModel2 = playlistEditViewModel;
                    }
                    playlistEditViewModel._anthemAction.setValue(enumC3244a);
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC3244a2 = this.f40627b;
            playlistEditViewModel2 = this.f40626a;
            C8541r.m11034b(obj);
            playlistEditViewModel = playlistEditViewModel2;
            enumC3244a = enumC3244a2;
            playlistEditViewModel._anthemAction.setValue(enumC3244a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$firstTrackColor$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11092d extends AbstractC18781i implements InterfaceC21238q<C7017y, AbstractC6424n0, Continuation<? super C7017y>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ long f40633a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ AbstractC6424n0 f40634b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(C7017y c7017y, AbstractC6424n0 abstractC6424n0, Continuation<? super C7017y> continuation) {
            long j10 = c7017y.f23614a;
            C11092d c11092d = new C11092d(3, continuation);
            c11092d.f40633a = j10;
            c11092d.f40634b = abstractC6424n0;
            return c11092d.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            long j10 = this.f40633a;
            if (C19981l.m26521c(this.f40634b, AbstractC6424n0.c.f21629a)) {
                j10 = C7017y.f23611h;
            }
            return new C7017y(j10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel", m24904f = "PlaylistEditViewModel.kt", m24905l = {1305}, m24906m = "getPlaylistDuration")
    public static final class C11093e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f40635a;

        /* JADX INFO: renamed from: c */
        public int f40637c;

        public C11093e(Continuation<? super C11093e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40635a = obj;
            this.f40637c |= Integer.MIN_VALUE;
            return PlaylistEditViewModel.this.getPlaylistDuration(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$getSuggestedSongs$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {555}, m24906m = "invokeSuspend")
    public static final class C11094f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40638a;

        public C11094f(Continuation<? super C11094f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11094f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11094f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40638a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0 interfaceC4869i0 = PlaylistEditViewModel.this._suggestedSongsMetrics;
                this.f40638a = 1;
                if (interfaceC4869i0.emit(null, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadEditSession$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {582, 585, 625, 631}, m24906m = "invokeSuspend")
    public static final class C11095g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaEntity f40640a;

        /* JADX INFO: renamed from: b */
        public MediaLibrary f40641b;

        /* JADX INFO: renamed from: c */
        public int f40642c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f40643d;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h<Boolean> f40645a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC4866h<? super Boolean> interfaceC4866h) {
                this.f40645a = interfaceC4866h;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                Object objEmit = this.f40645a.emit(bool, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C11095g(Continuation<? super C11095g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11095g c11095g = PlaylistEditViewModel.this.new C11095g(continuation);
            c11095g.f40643d = obj;
            return c11095g;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C11095g) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            MediaLibrary mediaLibrary;
            MediaEntity mediaEntity;
            InterfaceC4866h interfaceC4866h2;
            MediaEntity mediaEntity2;
            int i10 = 4;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f40642c;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i11 != 0) {
                if (i11 == 1) {
                    mediaLibrary = this.f40641b;
                    mediaEntity2 = this.f40640a;
                    interfaceC4866h2 = (InterfaceC4866h) this.f40643d;
                    C8541r.m11034b(obj);
                    mediaEntity = mediaEntity2;
                    interfaceC4866h = interfaceC4866h2;
                } else {
                    if (i11 != 2 && i11 != 3 && i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f40643d;
            String unused = PlaylistEditViewModel.TAG;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Objects.toString(AppleMusicApplication.C10541a.m15195c().f38473H);
            if (AppleMusicApplication.C10541a.m15195c().f38473H != null) {
                playlistEditViewModel.playlistEditSession = AppleMusicApplication.C10541a.m15195c().f38473H;
            }
            if (playlistEditViewModel.playlistEditSession == null) {
                if (playlistEditViewModel.getLaunchMode() == EnumC15594w0.NEW_PLAYLIST) {
                    MediaEntity mediaEntityCreateMediaEntityToAdd = playlistEditViewModel.createMediaEntityToAdd();
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
                        mediaLibrary = mediaLibraryM15114d0;
                        mediaEntity = mediaEntityCreateMediaEntityToAdd;
                    } else {
                        mediaLibrary = mediaLibraryM15114d0;
                        playlistEditViewModel.playlistEditSession = new C2322d(InterfaceC2854a.b.NEW, C9161c0.m12808a(playlistEditViewModel), null, playlistEditViewModel.parentPid, mediaEntityCreateMediaEntityToAdd, null, mediaLibraryM15114d0, 36);
                        playlistEditViewModel._startEditSessionLiveData.setValue(playlistEditViewModel.playlistEditSession);
                        InterfaceC4871j0 interfaceC4871j0 = playlistEditViewModel._numOfItemsInSession;
                        InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
                        interfaceC4871j0.setValue(new Integer(interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0));
                        PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, false, 3, null);
                        Boolean bool = Boolean.TRUE;
                        this.f40643d = interfaceC4866h;
                        this.f40640a = mediaEntityCreateMediaEntityToAdd;
                        this.f40641b = mediaLibrary;
                        this.f40642c = 1;
                        if (interfaceC4866h.emit(bool, this) != enumC18475a) {
                            interfaceC4866h2 = interfaceC4866h;
                            mediaEntity2 = mediaEntityCreateMediaEntityToAdd;
                            mediaEntity = mediaEntity2;
                            interfaceC4866h = interfaceC4866h2;
                        }
                    }
                } else {
                    LibraryPlaylist libraryPlaylist = new LibraryPlaylist(playlistEditViewModel.getPid());
                    C3918f.a aVar = new C3918f.a();
                    aVar.f13347f = false;
                    aVar.f13325r = true;
                    InterfaceC4864g interfaceC4864gM12818a = C9180n.m12818a(Transformations.m12794a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C1477b.m2539m(new Integer(2))).withMergeStrategy(C1477b.m2539m(new Integer(1))).withQueryResults(true).build()), new C0737g(playlistEditViewModel, i10)));
                    a aVar2 = new a(interfaceC4866h);
                    this.f40642c = 3;
                }
                return enumC18475a;
            }
            PlaylistEditViewModel.populateCoversData$default(playlistEditViewModel, false, 1, null);
            Boolean bool2 = Boolean.TRUE;
            this.f40642c = 4;
            MediaLibrary mediaLibrary2 = mediaLibrary;
            if ((playlistEditViewModel.itemToAddToPlaylist != null && mediaEntity == null) || mediaLibrary2 == null) {
                Boolean bool3 = Boolean.FALSE;
                this.f40643d = null;
                this.f40640a = null;
                this.f40641b = null;
                this.f40642c = 2;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {538}, m24906m = "invokeSuspend")
    public static final class C11096h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40646a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {530}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21238q<MediaApiResponse, Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public int f40648a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ MediaApiResponse f40649b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ boolean f40650c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ PlaylistEditViewModel f40651d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PlaylistEditViewModel playlistEditViewModel, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f40651d = playlistEditViewModel;
            }

            @Override // p803oi.InterfaceC21238q
            public final Object invoke(MediaApiResponse mediaApiResponse, Boolean bool, Continuation<? super Boolean> continuation) {
                boolean zBooleanValue = bool.booleanValue();
                a aVar = new a(this.f40651d, continuation);
                aVar.f40649b = mediaApiResponse;
                aVar.f40650c = zBooleanValue;
                return aVar.invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                boolean z10;
                InterfaceC2854a interfaceC2854a;
                String playlistProperty;
                boolean z11;
                MediaEntity[] data;
                InterfaceC2854a interfaceC2854a2;
                MutableLiveData mutableLiveDataSessionLiveData;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f40648a;
                PlaylistEditViewModel playlistEditViewModel = this.f40651d;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    MediaApiResponse mediaApiResponse = this.f40649b;
                    z10 = this.f40650c;
                    boolean z12 = false;
                    playlistEditViewModel.playlistBeingEdited = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14363W(0, data);
                    MediaEntity mediaEntity = playlistEditViewModel.playlistBeingEdited;
                    LibraryAttributes libraryAttributes = mediaEntity != null ? mediaEntity.getLibraryAttributes() : null;
                    PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
                    if (playlistLibraryAttributes != null) {
                        playlistEditViewModel.containerCollaboratorStatus = playlistLibraryAttributes.getContainerCollaboratorStatus();
                        playlistEditViewModel.isCollaboratedPlaylist = playlistLibraryAttributes.getIsCollaborative();
                    }
                    if (playlistEditViewModel.isNewPlaylist() || ((interfaceC2854a = playlistEditViewModel.playlistEditSession) != null && interfaceC2854a.isPlaylistVisible())) {
                        z12 = true;
                    }
                    playlistEditViewModel.initPlaylistPublicState = z12;
                    InterfaceC4871j0 interfaceC4871j0 = playlistEditViewModel._titleToShow;
                    InterfaceC2854a interfaceC2854a3 = playlistEditViewModel.playlistEditSession;
                    if (interfaceC2854a3 == null || (playlistProperty = interfaceC2854a3.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME)) == null) {
                        playlistProperty = "";
                    }
                    interfaceC4871j0.setValue(playlistProperty);
                    InterfaceC20601a interfaceC20601aM24080a = C18089d.m24080a();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    if (interfaceC20601aM24080a.mo27164g(AppleMusicApplication.C10541a.m15193a())) {
                        InterfaceC2854a interfaceC2854a4 = playlistEditViewModel.playlistEditSession;
                        if (interfaceC2854a4 != null) {
                            this.f40650c = z10;
                            this.f40648a = 1;
                            if (interfaceC2854a4.mo3679c() == enumC18475a) {
                                return enumC18475a;
                            }
                            z11 = z10;
                        }
                    } else {
                        String unused = PlaylistEditViewModel.TAG;
                        playlistEditViewModel._errorEventFlow.setValue(new C10508b(EnumC3240a.ANTHEM_NETWORK, PlaylistEditViewModel.CLIENT_NETWORKISSUE_IDENTIFIED));
                    }
                    interfaceC2854a2 = playlistEditViewModel.playlistEditSession;
                    if (interfaceC2854a2 != null && (mutableLiveDataSessionLiveData = interfaceC2854a2.sessionLiveData()) != null) {
                        mutableLiveDataSessionLiveData.observeForever(playlistEditViewModel.sessionObserver);
                    }
                    return Boolean.valueOf(z10);
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z11 = this.f40650c;
                C8541r.m11034b(obj);
                z10 = z11;
                interfaceC2854a2 = playlistEditViewModel.playlistEditSession;
                if (interfaceC2854a2 != null) {
                    mutableLiveDataSessionLiveData.observeForever(playlistEditViewModel.sessionObserver);
                }
                return Boolean.valueOf(z10);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlaylistEditViewModel f40652a;

            public b(PlaylistEditViewModel playlistEditViewModel) {
                this.f40652a = playlistEditViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f40652a._data.setValue(bool);
                return Unit.f64582a;
            }
        }

        public C11096h(Continuation<? super C11096h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11096h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11096h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40646a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
                InterfaceC4864g playlistData = playlistEditViewModel.getPlaylistData();
                InterfaceC4864g interfaceC4864gLoadEditSession = playlistEditViewModel.loadEditSession();
                a aVar = new a(playlistEditViewModel, null);
                b bVar = new b(playlistEditViewModel);
                this.f40646a = 1;
                Object objM8118a = C5499n.m8118a(bVar, this, C4867h0.f16315a, new C4865g0(aVar, null), new InterfaceC4864g[]{playlistData, interfaceC4864gLoadEditSession});
                if (objM8118a != EnumC18475a.COROUTINE_SUSPENDED) {
                    objM8118a = Unit.f64582a;
                }
                if (objM8118a == obj2) {
                    return obj2;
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$motionEnabled$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11097i extends AbstractC18781i implements InterfaceC21238q<Boolean, Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f40653a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean f40654b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            C11097i c11097i = new C11097i(3, continuation);
            c11097i.f40653a = zBooleanValue;
            c11097i.f40654b = zBooleanValue2;
            return c11097i.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(this.f40653a && this.f40654b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel", m24904f = "PlaylistEditViewModel.kt", m24905l = {1062}, m24906m = "onEditPlaylistStateChanged")
    public static final class C11098j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public PlaylistEditViewModel f40655a;

        /* JADX INFO: renamed from: b */
        public EnumC11156j f40656b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f40657c;

        /* JADX INFO: renamed from: e */
        public int f40659e;

        public C11098j(Continuation<? super C11098j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40657c = obj;
            this.f40659e |= Integer.MIN_VALUE;
            return PlaylistEditViewModel.this.onEditPlaylistStateChanged(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$onSavePlaylist$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {1013}, m24906m = "invokeSuspend")
    public static final class C11099k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40660a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f40662c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11099k(String str, Continuation<? super C11099k> continuation) {
            super(2, continuation);
            this.f40662c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11099k(this.f40662c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11099k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40660a;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                playlistEditViewModel.playlistTitleUpdated((String) playlistEditViewModel._titleToShow.getValue());
                String str = this.f40662c;
                if (str != null) {
                    playlistEditViewModel.playlistDescriptionUpdated(str);
                }
                Integer num = new Integer(playlistEditViewModel.getCoverSelected());
                this.f40660a = 1;
                if (PlaylistEditViewModel.savePlaylist$default(playlistEditViewModel, num, false, this, 2, null) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (playlistEditViewModel.getIsEditMetaDataOnly()) {
                playlistEditViewModel.endSession();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$onSuggestedSongClicked$1$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {1269, 1273}, m24906m = "invokeSuspend")
    public static final class C11100l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40663a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f40665c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11100l(MediaEntity mediaEntity, Continuation<? super C11100l> continuation) {
            super(2, continuation);
            this.f40665c = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11100l(this.f40665c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11100l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        
            if (r8.emit(r2, r7) == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40663a;
            MediaEntity mediaEntity = this.f40665c;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
            if (interfaceC2854a != null) {
                this.f40663a = 1;
                if (interfaceC2854a.mo3687l(mediaEntity, this) != enumC18475a) {
                }
            }
            return enumC18475a;
            String unused = PlaylistEditViewModel.TAG;
            InterfaceC2854a interfaceC2854a2 = playlistEditViewModel.playlistEditSession;
            if (interfaceC2854a2 != null) {
                interfaceC2854a2.mo3677a();
            }
            playlistEditViewModel._anthemUpdate.setValue("add_item:" + mediaEntity.getId());
            InterfaceC4869i0 interfaceC4869i0 = playlistEditViewModel._suggestedSongsMetrics;
            this.f40663a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$redo$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {1218}, m24906m = "invokeSuspend")
    public static final class C11101m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40666a;

        public C11101m(Continuation<? super C11101m> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11101m(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11101m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40666a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC2854a interfaceC2854a = PlaylistEditViewModel.this.playlistEditSession;
                if (interfaceC2854a != null) {
                    this.f40666a = 1;
                    if (interfaceC2854a.mo3693r(this) == enumC18475a) {
                        return enumC18475a;
                    }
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$sessionObserver$1$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11102n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C11102n(Continuation<? super C11102n> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11102n(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11102n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            InterfaceC4871j0 interfaceC4871j0 = playlistEditViewModel._numOfItemsInSession;
            InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
            interfaceC4871j0.setValue(new Integer(interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0));
            String unused = PlaylistEditViewModel.TAG;
            InterfaceC2854a interfaceC2854a2 = playlistEditViewModel.playlistEditSession;
            if (interfaceC2854a2 != null) {
                new Integer(interfaceC2854a2.numOfItems());
            }
            PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, false, 3, null);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$sessionObserver$1$3", m24904f = "PlaylistEditViewModel.kt", m24905l = {C13449BR.sharedPlaylist}, m24906m = "invokeSuspend")
    public static final class C11103o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40669a;

        public C11103o(Continuation<? super C11103o> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11103o(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11103o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40669a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC2854a interfaceC2854a = PlaylistEditViewModel.this.playlistEditSession;
                if (interfaceC2854a != null) {
                    this.f40669a = 1;
                    if (interfaceC2854a.mo3678b() == enumC18475a) {
                        return enumC18475a;
                    }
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$setEditState$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {463}, m24906m = "invokeSuspend")
    public static final class C11104p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40671a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EnumC11156j f40673c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11104p(EnumC11156j enumC11156j, Continuation<? super C11104p> continuation) {
            super(2, continuation);
            this.f40673c = enumC11156j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11104p(this.f40673c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11104p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40671a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f40671a = 1;
                if (PlaylistEditViewModel.this.onEditPlaylistStateChanged(this.f40673c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$shaderState$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {C13449BR.hasCollab}, m24906m = "invokeSuspend")
    public static final class C11105q extends AbstractC18781i implements InterfaceC21239r<Boolean, Boolean, Boolean, Continuation<? super AbstractC6424n0>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40674a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean f40675b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ boolean f40676c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ boolean f40677d;

        public C11105q(Continuation<? super C11105q> continuation) {
            super(4, continuation);
        }

        @Override // p803oi.InterfaceC21239r
        public final Object invoke(Boolean bool, Boolean bool2, Boolean bool3, Continuation<? super AbstractC6424n0> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            boolean zBooleanValue3 = bool3.booleanValue();
            C11105q c11105q = PlaylistEditViewModel.this.new C11105q(continuation);
            c11105q.f40675b = zBooleanValue;
            c11105q.f40676c = zBooleanValue2;
            c11105q.f40677d = zBooleanValue3;
            return c11105q.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            boolean z11;
            boolean z12;
            int intProperty;
            Object obj2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40674a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                z10 = this.f40675b;
                z11 = this.f40676c;
                boolean z13 = this.f40677d;
                C19367B c19367b = C19367B.f61946a;
                this.f40675b = z10;
                this.f40676c = z11;
                this.f40677d = z13;
                this.f40674a = 1;
                Object objM25680e = C19367B.m25674b().m25680e(C19367B.f61954i, Boolean.FALSE, this);
                if (objM25680e == enumC18475a) {
                    return enumC18475a;
                }
                z12 = z13;
                obj = objM25680e;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z12 = this.f40677d;
                z11 = this.f40676c;
                z10 = this.f40675b;
                C8541r.m11034b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean z14 = Build.VERSION.SDK_INT >= 31;
            Context applicationContext = PlaylistEditViewModel.this.getApp().getApplicationContext();
            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
            List<String> list = C5054I.f17205a;
            Object systemService = applicationContext.getApplicationContext().getSystemService("batterymanager");
            BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
            boolean z15 = (batteryManager == null || (intProperty = batteryManager.getIntProperty(4)) == Integer.MIN_VALUE || intProperty > 15) ? false : true;
            if (!z11 || z10) {
                obj2 = AbstractC6424n0.c.f21629a;
            } else {
                obj2 = (!z14 || z12 || z15 || zBooleanValue) ? AbstractC6424n0.a.f21627a : AbstractC6424n0.b.f21628a;
            }
            String unused = PlaylistEditViewModel.TAG;
            Objects.toString(obj2);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$startGeneratingLoadingMessages$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {1447, 1451}, m24906m = "invokeSuspend")
    public static final class C11106r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40679a;

        public C11106r(Continuation<? super C11106r> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11106r(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11106r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (p292Nj.C4075S.m6178b(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.GENERATION_MESSAGE_DURATION_2, r7) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40679a;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = PlaylistEditViewModel.TAG;
                playlistEditViewModel.setGenerationLoadingMessage(playlistEditViewModel.getGenerationLoadingMessage(0));
                this.f40679a = 1;
                if (C4075S.m6178b(PlaylistEditViewModel.GENERATION_MESSAGE_DURATION, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            playlistEditViewModel.setGenerationLoadingMessage(playlistEditViewModel.getGenerationLoadingMessage(2));
            String unused2 = PlaylistEditViewModel.TAG;
            Objects.toString(playlistEditViewModel.getGenerationMessage().getValue());
            return Unit.f64582a;
            playlistEditViewModel.setGenerationLoadingMessage(playlistEditViewModel.getGenerationLoadingMessage(1));
            String unused3 = PlaylistEditViewModel.TAG;
            Objects.toString(playlistEditViewModel.getGenerationMessage().getValue());
            this.f40679a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$undo$1", m24904f = "PlaylistEditViewModel.kt", m24905l = {1227}, m24906m = "invokeSuspend")
    public static final class C11107s extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40681a;

        public C11107s(Continuation<? super C11107s> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditViewModel.this.new C11107s(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11107s) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40681a;
            PlaylistEditViewModel playlistEditViewModel = PlaylistEditViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
                if (interfaceC2854a != null) {
                    this.f40681a = 1;
                    if (interfaceC2854a.mo3696u(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            playlistEditViewModel._safetyMessage.setValue(null);
            playlistEditViewModel._rationaleState.setValue(null);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlaylistEditViewModel(Application app, SavedStateHandle savedStateHandle) {
        super(app);
        int i10 = 3;
        C19981l.m26525g(app, "app");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.app = app;
        InterfaceC4899x0 interfaceC4899x0 = (InterfaceC4899x0) C19422c.f62308X.getValue();
        this.increaseContrast = interfaceC4899x0;
        C19465u0.f62547a.getClass();
        C4855b0 c4855b0M25830l = C19465u0.m25830l();
        this.appMotionEnabled = c4855b0M25830l;
        C4855b0 c4855b0M25829k = C19465u0.m25829k();
        this.reduceMotionEnabled = c4855b0M25829k;
        Context applicationContext = app.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        List<String> list = C5054I.f17205a;
        Context applicationContext2 = applicationContext.getApplicationContext();
        InterfaceC4864g<Boolean> interfaceC4864gM16677g = C12947Q0.m16677g(new C4900y(C12947Q0.m16678h(new C5052G(applicationContext2, null)), new C5053H(applicationContext2, null)), -1);
        this.systemMotionEnabledFlow = interfaceC4864gM16677g;
        C4863f0 c4863f0 = new C4863f0(c4855b0M25830l, interfaceC4864gM16677g, new C11097i(3, null));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C1001c c1001c = InterfaceC4893u0.a.f16418a;
        C4875l0 c4875l0M16667E = C12947Q0.m16667E(c4863f0, c23408aM12808a, c1001c, Boolean.TRUE);
        this.motionEnabled = c4875l0M16667E;
        C4875l0 c4875l0M16667E2 = C12947Q0.m16667E(new C4859d0(new InterfaceC4864g[]{interfaceC4899x0, c4875l0M16667E, c4855b0M25829k}, new C11105q(null)), C9161c0.m12808a(this), c1001c, AbstractC6424n0.c.f21629a);
        this.shaderState = c4875l0M16667E2;
        C25512C0 c25512c0M1093h = C0558f.m1093h("");
        this.firstTrackArtwork = c25512c0M1093h;
        long jM9469b = C7017y.m9469b(C7017y.f23605b, 0.6f);
        this.initialBackgroundColor = jM9469b;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C7017y(jM9469b));
        this._firstTrackColor = c4901y0M7132a;
        this.firstTrackColor = C12947Q0.m16667E(new C4863f0(c4901y0M7132a, c4875l0M16667E2, new C11092d(3, null)), C9161c0.m12808a(this), c1001c, new C7017y(jM9469b));
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._artworkCovers = c4901y0M7132a2;
        this.artworkCovers = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a("");
        this._titleToShow = c4901y0M7132a3;
        this.titleToShow = C12947Q0.m16676f(c4901y0M7132a3);
        EnumC15594w0 enumC15594w0 = EnumC15594w0.NEW_PLAYLIST;
        this.launchMode = enumC15594w0;
        this._startEditSessionLiveData = new MutableLiveData<>();
        this._endEditSessionLiveData = new MutableLiveData<>();
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(null);
        this._errorEventFlow = c4901y0M7132a4;
        this.errorEventFlow = C12947Q0.m16676f(c4901y0M7132a4);
        C4901y0 c4901y0M7132a5 = C4903z0.m7132a(null);
        this._safetyMessage = c4901y0M7132a5;
        this.safetyMessage = C12947Q0.m16676f(c4901y0M7132a5);
        this.coversColors = C10085x.f36819a;
        this.initState = C20765a.d.NONE;
        this.currentGeneratedArtRecipeId = -1;
        this.indicesSelectedForDeletion = new ArrayList();
        this.liveImageUrls = new MutableLiveData<>();
        this.numTrackSelectedForDeletion = C4903z0.m7132a(Integer.valueOf(this.indicesSelectedForDeletion.size()));
        this.playlistPublicSwitchState = C0558f.m1093h(Boolean.valueOf(this.initPlaylistPublicState));
        C4901y0 c4901y0M7132a6 = C4903z0.m7132a(0);
        this._numOfItemsInSession = c4901y0M7132a6;
        this.numOfItemsInSession = C12947Q0.m16676f(c4901y0M7132a6);
        C4901y0 c4901y0M7132a7 = C4903z0.m7132a("");
        this._anthemUpdate = c4901y0M7132a7;
        this.anthemUpdate = C12947Q0.m16676f(c4901y0M7132a7);
        this._anthemAction = C4903z0.m7132a(EnumC3244a.QUERY);
        this.containerCollaboratorStatus = EnumC0244a.Undefined.m508a();
        C4901y0 c4901y0M7132a8 = C4903z0.m7132a(EnumC11156j.LOADED);
        this._editState = c4901y0M7132a8;
        this.editState = C12947Q0.m16676f(c4901y0M7132a8);
        C4901y0 c4901y0M7132a9 = C4903z0.m7132a(1);
        this._typingSpeed = c4901y0M7132a9;
        this.typingSpeed = C12947Q0.m16676f(c4901y0M7132a9);
        C4901y0 c4901y0M7132a10 = C4903z0.m7132a(null);
        this._rationaleState = c4901y0M7132a10;
        this.rationaleState = C12947Q0.m16676f(c4901y0M7132a10);
        C4901y0 c4901y0M7132a11 = C4903z0.m7132a("");
        this._generationMessage = c4901y0M7132a11;
        this.generationMessage = C12947Q0.m16676f(c4901y0M7132a11);
        C4901y0 c4901y0M7132a12 = C4903z0.m7132a(EnumC6708e.FULL);
        this._cpuLoadState = c4901y0M7132a12;
        this.cpuLoadState = C12947Q0.m16676f(c4901y0M7132a12);
        this.loadingText = C0558f.m1093h(null);
        this.anthemSuggestions = new ArrayList();
        this.ideasList = new C3584q<>();
        C4901y0 c4901y0M7132a13 = C4903z0.m7132a(null);
        this._queryEventForMetrics = c4901y0M7132a13;
        this.queryEventForMetrics = C12947Q0.m16676f(c4901y0M7132a13);
        C4881o0 c4881o0M7125b = C4885q0.m7125b(1, 0, null, 6);
        this._suggestedSongsMetrics = c4881o0M7125b;
        this.suggestedSongsMetrics = C12947Q0.m16675e(c4881o0M7125b);
        C4901y0 c4901y0M7132a14 = C4903z0.m7132a(Boolean.FALSE);
        this._data = c4901y0M7132a14;
        this.data = C12947Q0.m16676f(c4901y0M7132a14);
        this.sessionObserver = new C11160n(this, null == true ? 1 : 0);
        Long l = (Long) savedStateHandle.m12790a("intent_key_edit_playlist_item_id");
        this.pid = l != null ? l.longValue() : 0L;
        EnumC15594w0 enumC15594w1 = (EnumC15594w0) savedStateHandle.m12790a("pl_edit_launchMode");
        this.launchMode = enumC15594w1 != null ? enumC15594w1 : enumC15594w0;
        this.playlistImageUrl = (String) savedStateHandle.m12790a("artwork_url");
        String[] strArr = (String[]) savedStateHandle.m12790a("artworks_url");
        this.playlistImageUrls = strArr != null ? C10075n.m14379m0(strArr) : null;
        Long l10 = (Long) savedStateHandle.m12790a("intent_key_new_playlist_parent_pid");
        this.parentPid = l10 != null ? l10.longValue() : 0L;
        Boolean bool = (Boolean) savedStateHandle.m12790a("intent_key_is_editing_collaboration_playlist");
        this.isCollaboratedPlaylist = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) savedStateHandle.m12790a("intent_key_add_item_to_playlist_in_mode");
        this.isAddItemToPlaylist = bool2 != null ? bool2.booleanValue() : false;
        this.itemToAddToPlaylist = (CollectionItemView) savedStateHandle.m12790a("intent_key_add_item_to_playlist");
        Boolean bool3 = (Boolean) savedStateHandle.m12790a("intent_key_edit_title");
        this.isEditMetaDataOnly = bool3 != null ? bool3.booleanValue() : false;
        String str = (String) savedStateHandle.m12790a("artwork_background_color");
        c25512c0M1093h.setValue(str != null ? str : "");
        loadPlaylistAndSession();
        this.hidePublicSwitch = C8535l.m11031b(new C1288j(this, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public final MediaEntity createMediaEntityToAdd() {
        boolean z10;
        CollectionItemView collectionItemView = this.itemToAddToPlaylist;
        if (collectionItemView != null) {
            try {
                MediaEntity mediaEntityM1173i = C0589e.m1173i(collectionItemView);
                LibraryAttributes libraryAttributes = mediaEntityM1173i.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                if (albumLibraryAttributes != null) {
                    LibraryAttributes libraryAttributes2 = mediaEntityM1173i.getLibraryAttributes();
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
                return mediaEntityM1173i;
            } catch (RuntimeException e10) {
                e10.getStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doAnthemQuery$default(PlaylistEditViewModel playlistEditViewModel, String str, String str2, EnumC3244a enumC3244a, Integer num, InterfaceC21222a interfaceC21222a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            enumC3244a = EnumC3244a.QUERY;
        }
        playlistEditViewModel.doAnthemQuery(str, str2, enumC3244a, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : interfaceC21222a);
    }

    private final int getCoverPositionForRecipeId(int recipeId) {
        List<C20765a.a> value = this.artworkCovers.getValue();
        Object obj = null;
        if (value != null) {
            for (Object obj2 : value) {
                if (((C20765a.a) obj2).f67421b == recipeId) {
                    obj = obj2;
                    break;
                }
            }
            obj = (C20765a.a) obj;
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
            String string = applicationContext.getResources().getString(((Number) C10083v.m14467w0(C10076o.m14390t(Integer.valueOf(R.string.loading_finding_song_matches), Integer.valueOf(R.string.loading_matching_songs), Integer.valueOf(R.string.loading_searching_for_songs), Integer.valueOf(R.string.loading_finding_related_songs)), AbstractC23209c.f77436a)).intValue());
            C19981l.m26522d(string);
            return string;
        }
        if (stage != 2) {
            return "";
        }
        String string2 = applicationContext.getResources().getString(((Number) C10083v.m14467w0(C10076o.m14390t(Integer.valueOf(R.string.loading_putting_your_playlist_together), Integer.valueOf(R.string.loading_putting_it_all_together), Integer.valueOf(R.string.loading_creating_your_playlist), Integer.valueOf(R.string.loading_building_your_playlist)), AbstractC23209c.f77436a)).intValue());
        C19981l.m26522d(string2);
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4864g<MediaApiResponse> getPlaylistData() {
        if (this.pid != 0) {
            return C9180n.m12818a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(getQueryCommand(this.pid)));
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(null);
        return C9180n.m12818a(mutableLiveData);
    }

    /* JADX INFO: renamed from: getPlaylistPersistentId, reason: from getter */
    private final long getPid() {
        return this.pid;
    }

    private final MediaApiQueryCmd getQueryCommand(long persistentId) {
        LibraryPlaylist libraryPlaylist = new LibraryPlaylist(persistentId);
        libraryPlaylist.setType(Type.PLAYLISTS.getType());
        C3918f.a aVar = new C3918f.a();
        aVar.f13347f = true;
        return new MediaApiQueryCmd.Builder().forEntity(libraryPlaylist).withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C1477b.m2539m(2)).withQueryResults(false).withQueryOnlyEntityMetadata(true).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getQuickActionData$lambda$4(PlaylistEditViewModel playlistEditViewModel, EnumC3244a action, String displayString) {
        C19981l.m26525g(action, "action");
        C19981l.m26525g(displayString, "displayString");
        doAnthemQuery$default(playlistEditViewModel, null, displayString, action, null, null, 24, null);
        return Unit.f64582a;
    }

    public static /* synthetic */ AbstractC9138H getSuggestedSongs$default(PlaylistEditViewModel playlistEditViewModel, boolean z10, int i10, Object obj) {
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
        return (C19403T0.m25713a() && C19403T0.m25716d() && (playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsSmart()) && ((playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsSmartGenius()) && (playlistLibraryAttributes == null || playlistLibraryAttributes.getIsOwner()))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC4864g<Boolean> loadEditSession() {
        return new C4877m0(new C11095g(null));
    }

    private final void loadPlaylistAndSession() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11096h(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onEditPlaylistStateChanged(EnumC11156j enumC11156j, Continuation<? super Unit> continuation) {
        C11098j c11098j;
        if (continuation instanceof C11098j) {
            c11098j = (C11098j) continuation;
            int i10 = c11098j.f40659e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11098j.f40659e = i10 - Integer.MIN_VALUE;
            } else {
                c11098j = new C11098j(continuation);
            }
        } else {
            c11098j = new C11098j(continuation);
        }
        Object obj = c11098j.f40657c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11098j.f40659e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(enumC11156j);
            resetGenerationLoadingMessage();
            C6429s c6429s = C6429s.f21652a;
            C6166w1 c6166w1 = new C6166w1(this, 3);
            c11098j.f40655a = this;
            c11098j.f40656b = enumC11156j;
            c11098j.f40659e = 1;
            if (c6429s.m8681m(enumC11156j, c6166w1, c11098j) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC11156j = c11098j.f40656b;
            this = c11098j.f40655a;
            C8541r.m11034b(obj);
        }
        int i12 = C11090b.f40625b[enumC11156j.ordinal()];
        if (i12 == 1) {
            this.startGeneratingLoadingMessages();
        } else if (i12 == 2) {
            C13332c.m16938i(this, PlaylistEditFragment.f40033f);
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 2, null);
        } else if (i12 == 3) {
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 3, null);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onEditPlaylistStateChanged$lambda$10(PlaylistEditViewModel playlistEditViewModel) {
        AbstractC6424n0 value = playlistEditViewModel.shaderState.getValue();
        value.getClass();
        return value instanceof AbstractC6424n0.b;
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
        InterfaceC4124r0 interfaceC4124r0 = this.generationMessageJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.generationMessageJob = null;
        setGenerationLoadingMessage("");
    }

    private final void saveDescriptionToPlaylistSession() {
        InterfaceC2854a interfaceC2854a;
        String str = this.newDescription;
        if (str == null || str.length() == 0 || (interfaceC2854a = this.playlistEditSession) == null) {
            return;
        }
        interfaceC2854a.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_DESCRIPTION, this.newDescription);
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

    private final void savePlaylistExpression(C20765a.a artworkCover) {
        InterfaceC2854a interfaceC2854a;
        int i10 = artworkCover.f67421b;
        if (i10 >= C20765a.b.EXPRESSION_1.m27361a()) {
            C20765a c20765a = C20765a.f67419a;
            List<String> adapterColors = this.coversColors;
            c20765a.getClass();
            C19981l.m26525g(adapterColors, "adapterColors");
            Integer numValueOf = Integer.valueOf(artworkCover.f67421b);
            ColorInfo colorInfo = new ColorInfo(C1709B.m2882m0(1, adapterColors.get(0)), C1709B.m2882m0(1, adapterColors.get(1)), C1709B.m2882m0(1, adapterColors.get(2)), C1709B.m2882m0(1, adapterColors.get(3)));
            Integer num = artworkCover.f67423d;
            this.coverArtworkRecipe = new CoverArtworkRecipe((String) null, numValueOf, colorInfo, num != null ? C1709B.m2882m0(1, C20765a.m27357a(num.intValue())) : null, 1, (C19976g) null);
        } else if (i10 != C20765a.b.EXPRESSION_0.m27361a()) {
            this.coverArtworkRecipe = null;
        } else if (artworkCover.f67428i != null) {
            this.coverArtworkRecipe = new CoverArtworkRecipe("0.0", (Integer) null, (ColorInfo) null, (String) null, 12, (C19976g) null);
        } else {
            this.coverArtworkRecipe = new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C19976g) null);
        }
        Objects.toString(this.coverArtworkRecipe);
        CoverArtworkRecipe coverArtworkRecipe = this.coverArtworkRecipe;
        if (coverArtworkRecipe == null || (interfaceC2854a = this.playlistEditSession) == null) {
            return;
        }
        interfaceC2854a.mo3698w(coverArtworkRecipe);
    }

    private final void savePlaylistPublicState() {
        boolean zBooleanValue = this.playlistPublicSwitchState.getValue().booleanValue();
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null) {
            interfaceC2854a.makePlaylistVisible(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sessionObserver$lambda$2(PlaylistEditViewModel playlistEditViewModel, C10512f c10512f) {
        String value;
        Objects.toString(c10512f);
        if (c10512f instanceof C10510d) {
            C4101g.m6221c(C9161c0.m12808a(playlistEditViewModel), null, null, playlistEditViewModel.new C11102n(null), 3);
            return;
        }
        if (!(c10512f instanceof C1625t)) {
            if (c10512f instanceof C10508b) {
                C10508b c10508b = (C10508b) c10512f;
                Objects.toString(c10508b.f38406c);
                playlistEditViewModel.setEditState(EnumC11156j.ERROR);
                playlistEditViewModel.loadingText.setValue(null);
                playlistEditViewModel._safetyMessage.setValue(null);
                if (playlistEditViewModel._safetyMessage.getValue() == null) {
                    playlistEditViewModel._errorEventFlow.setValue(c10512f);
                }
                playlistEditViewModel._rationaleState.setValue(c10508b.f38405b);
                return;
            }
            return;
        }
        C1625t c1625t = (C1625t) c10512f;
        playlistEditViewModel._rationaleState.setValue(c1625t.f5264e);
        playlistEditViewModel._safetyMessage.setValue(c1625t.f5266g);
        EnumC3245b enumC3245b = c1625t.f5261b;
        Objects.toString(enumC3245b);
        String value2 = playlistEditViewModel._titleToShow.getValue();
        InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
        if (!C19981l.m26521c(value2, interfaceC2854a != null ? interfaceC2854a.mo3694s() : null)) {
            InterfaceC4871j0<String> interfaceC4871j0 = playlistEditViewModel._titleToShow;
            InterfaceC2854a interfaceC2854a2 = playlistEditViewModel.playlistEditSession;
            if (interfaceC2854a2 == null || (value = interfaceC2854a2.mo3694s()) == null) {
                value = playlistEditViewModel._titleToShow.getValue();
            }
            interfaceC4871j0.setValue(value);
        }
        int i10 = C11090b.f40624a[enumC3245b.ordinal()];
        String str = c1625t.f5265f;
        int i11 = 0;
        switch (i10) {
            case 1:
                C3584q<C24356f> c3584q = playlistEditViewModel.ideasList;
                List<C1608c> list = c1625t.f5262c;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                for (Object obj : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    C1608c c1608c = (C1608c) obj;
                    arrayList.add(new C24356f(c1608c.f5188a, c1608c.f5189b, new C11161o(playlistEditViewModel, c1608c, i11)));
                    i11 = i12;
                }
                c3584q.addAll(arrayList);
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
                InterfaceC2854a interfaceC2854a3 = playlistEditViewModel.playlistEditSession;
                if (interfaceC2854a3 != null) {
                    interfaceC2854a3.numOfItems();
                }
                InterfaceC25623t0<String> interfaceC25623t0 = playlistEditViewModel.loadingText;
                Objects.toString(c10512f);
                Objects.toString(interfaceC25623t0);
                playlistEditViewModel._anthemUpdate.setValue(str + "_" + System.currentTimeMillis());
                playlistEditViewModel.loadingText.setValue(null);
                updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, true, 1, null);
                break;
            case 5:
                playlistEditViewModel.anthemSuggestions = c1625t.f5263d;
                C4101g.m6221c(C9161c0.m12808a(playlistEditViewModel), null, null, playlistEditViewModel.new C11103o(null), 3);
                break;
            case 6:
                playlistEditViewModel._anthemUpdate.setValue(str + "_" + System.currentTimeMillis());
                break;
            default:
                throw new C8537n();
        }
        Objects.toString(playlistEditViewModel.rationaleState.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sessionObserver$lambda$2$lambda$1$lambda$0(PlaylistEditViewModel playlistEditViewModel, C1608c c1608c, int i10) {
        doAnthemQuery$default(playlistEditViewModel, c1608c.f5189b, c1608c.f5188a, null, Integer.valueOf(i10), null, 20, null);
        return Unit.f64582a;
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
        InterfaceC4124r0 interfaceC4124r0 = this.generationMessageJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.generationMessageJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11106r(null), 3);
    }

    private final void updateCustomArtworkInPlaylistSession(Uri customArtworkUri) {
        String path;
        InterfaceC2854a interfaceC2854a;
        if (!"mounted".equals(Environment.getExternalStorageState()) || (path = customArtworkUri.getPath()) == null || !new File(path).exists() || (interfaceC2854a = this.playlistEditSession) == null) {
            return;
        }
        interfaceC2854a.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL, customArtworkUri.toString());
    }

    private final void updateEditStateOnQueryProcessingEvent(boolean isAnimationInProgress, boolean isDataLoaded) {
        EnumC11156j enumC11156j;
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        int iNumOfItems = interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0;
        EnumC11156j value = this._editState.getValue();
        Objects.toString(value);
        if (iNumOfItems == 0) {
            enumC11156j = EnumC11156j.IDLE;
        } else if (value == EnumC11156j.GENERATING && isDataLoaded) {
            enumC11156j = EnumC11156j.GENERATED_TRACKS_LOADED;
        } else if (value != EnumC11156j.GENERATED_TRACKS_LOADED || isAnimationInProgress) {
            EnumC11156j enumC11156j2 = EnumC11156j.REFINING;
            EnumC11156j enumC11156j3 = EnumC11156j.IDLE;
            EnumC11156j enumC11156j4 = EnumC11156j.PRE_INPUT;
            EnumC11156j enumC11156j5 = EnumC11156j.INPUT;
            EnumC11156j enumC11156j6 = EnumC11156j.LOADED;
            enumC11156j = C10075n.m14383q0(new EnumC11156j[]{enumC11156j2, enumC11156j3, enumC11156j4, enumC11156j5, enumC11156j6, EnumC11156j.ERROR}).contains(value) ? enumC11156j6 : value;
        } else {
            enumC11156j = EnumC11156j.LOADED;
        }
        if (enumC11156j != value) {
            Objects.toString(value);
            Objects.toString(enumC11156j);
            setEditState(enumC11156j);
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
            setEditState(EnumC11156j.GENERATING);
        } else {
            setEditState(EnumC11156j.REFINING);
        }
    }

    public final void clearSelectedIdsForDeletion() {
        this.indicesSelectedForDeletion.clear();
        this.numTrackSelectedForDeletion.setValue(0);
    }

    public final void doAnthemQuery(String queryText, String displayString, EnumC3244a action, Integer indexOfQuerySelected, InterfaceC21222a<Unit> onCollapseSheet) {
        C19981l.m26525g(action, "action");
        InterfaceC20601a interfaceC20601aM24080a = C18089d.m24080a();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (!interfaceC20601aM24080a.mo27164g(AppleMusicApplication.C10541a.m15193a())) {
            this._errorEventFlow.setValue(new C10508b(EnumC3240a.ANTHEM_NETWORK, CLIENT_NETWORKISSUE_IDENTIFIED));
            return;
        }
        if (action == EnumC3244a.REFRESH) {
            InterfaceC2854a interfaceC2854a = this.playlistEditSession;
            if ((interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0) < 1) {
                this._errorEventFlow.setValue(new C10508b(EnumC3240a.ANTHEM_QUICK_ACTION_REFRESH, CLIENT_REFRESH_ALL_NO_MIN_COUNT));
                return;
            }
        }
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62287C, Boolean.TRUE);
        this.loadingText.setValue(displayString);
        this._safetyMessage.setValue(null);
        if (onCollapseSheet != null) {
            onCollapseSheet.invoke();
        }
        Objects.toString(this.loadingText.getValue());
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11091c(queryText, action, displayString, this, null), 3);
        updateEditStateOnQuerySubmissionEvent();
        this._queryEventForMetrics.setValue(new C11166t(queryText, action, indexOfQuerySelected));
    }

    public final void endSession() {
        this._endEditSessionLiveData.setValue(this.playlistEditSession);
    }

    public final InterfaceC4899x0<String> getAnthemUpdate() {
        return this.anthemUpdate;
    }

    public final Application getApp() {
        return this.app;
    }

    public final InterfaceC4899x0<List<C20765a.a>> getArtworkCovers() {
        return this.artworkCovers;
    }

    public final int getCoverSelected() {
        return this.coverSelected;
    }

    public final InterfaceC4899x0<EnumC6708e> getCpuLoadState() {
        return this.cpuLoadState;
    }

    public final int getCurrentCoverIndex() {
        int i10 = this.coverSelected;
        if (i10 > 0) {
            return i10;
        }
        C20765a.d dVar = this.initState;
        if (dVar == C20765a.d.FOUR_UP) {
            return 1;
        }
        if (dVar != C20765a.d.GENERATED_ARTWORK || this.currentGeneratedArtRecipeId == C20765a.b.EXPRESSION_0.m27361a()) {
            return 0;
        }
        C20765a c20765a = C20765a.f67419a;
        List<C20765a.a> value = this._artworkCovers.getValue();
        int i11 = this.currentGeneratedArtRecipeId;
        c20765a.getClass();
        return C20765a.m27359c(i11, value);
    }

    public final InterfaceC4899x0<Boolean> getData() {
        return this.data;
    }

    public final C20765a.a getDefaultCover() {
        MediaEntity mediaEntityMo3686k;
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        int i10 = 0;
        if (interfaceC2854a != null && (mediaEntityMo3686k = interfaceC2854a.mo3686k(0)) != null) {
            if (mediaEntityMo3686k.getPersistentId() == null) {
                mediaEntityMo3686k.getId();
            } else {
                mediaEntityMo3686k.getPersistentId();
            }
            this.coversColors = C20765a.m27358b(mediaEntityMo3686k);
        }
        C20765a c20765a = C20765a.f67419a;
        Context applicationContext = this.app.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        String value = this._titleToShow.getValue();
        List<String> colors = this.coversColors;
        c20765a.getClass();
        C19981l.m26525g(colors, "colors");
        AttributeSet attributeSet = null;
        if (colors.isEmpty()) {
            return null;
        }
        C18447d c18447d = new C18447d(applicationContext, attributeSet, 6, i10);
        c18447d.setIncomingColors(colors);
        return new C20765a.a(value, C20765a.b.EXPRESSION_9.m27361a(), colors, -1, null, null, null, c18447d, null, 880);
    }

    public final String getDismissDialogTitle() {
        String value = this._titleToShow.getValue();
        if (value.length() == 0) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            value = C2521r.m4026e(R.string.playlist, "getString(...)");
        }
        return value;
    }

    public final InterfaceC4899x0<EnumC11156j> getEditState() {
        return this.editState;
    }

    public final AbstractC9138H<InterfaceC2854a> getEndEditSessionLiveData() {
        return this._endEditSessionLiveData;
    }

    public final boolean getEndTriggeredExternally() {
        return this.endTriggeredExternally;
    }

    public final InterfaceC4899x0<C10508b> getErrorEventFlow() {
        return this.errorEventFlow;
    }

    public final InterfaceC25623t0<String> getFirstTrackArtwork() {
        return this.firstTrackArtwork;
    }

    public final InterfaceC4899x0<C7017y> getFirstTrackColor() {
        return this.firstTrackColor;
    }

    public final InterfaceC4899x0<String> getGenerationMessage() {
        return this.generationMessage;
    }

    public final boolean getHidePublicSwitch() {
        return ((Boolean) this.hidePublicSwitch.getValue()).booleanValue();
    }

    public final C3584q<C24356f> getIdeasList() {
        return this.ideasList;
    }

    /* JADX INFO: renamed from: getInitialBackgroundColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getInitialBackgroundColor() {
        return this.initialBackgroundColor;
    }

    public final EnumC15594w0 getLaunchMode() {
        return this.launchMode;
    }

    public final MutableLiveData<String[]> getLiveImageUrls() {
        return this.liveImageUrls;
    }

    public final InterfaceC25623t0<String> getLoadingText() {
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

    public final InterfaceC4899x0<Boolean> getMotionEnabled() {
        return this.motionEnabled;
    }

    public final String getNewDescription() {
        return this.newDescription;
    }

    public final InterfaceC4899x0<Integer> getNumOfItemsInSession() {
        return this.numOfItemsInSession;
    }

    public final InterfaceC4871j0<Integer> getNumTrackSelectedForDeletion() {
        return this.numTrackSelectedForDeletion;
    }

    public final MediaApiResponse getPageResponse() {
        MediaApiResponse mediaApiResponse = this.pageResponse;
        if (mediaApiResponse != null) {
            return mediaApiResponse;
        }
        C19981l.m26531m("pageResponse");
        throw null;
    }

    public final long getPid() {
        return this.pid;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPlaylistDuration(Continuation<? super Long> continuation) {
        C11093e c11093e;
        long jLongValue;
        if (continuation instanceof C11093e) {
            c11093e = (C11093e) continuation;
            int i10 = c11093e.f40637c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11093e.f40637c = i10 - Integer.MIN_VALUE;
            } else {
                c11093e = new C11093e(continuation);
            }
        } else {
            c11093e = new C11093e(continuation);
        }
        Object objMo3684i = c11093e.f40635a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11093e.f40637c;
        if (i11 == 0) {
            C8541r.m11034b(objMo3684i);
            InterfaceC2854a interfaceC2854a = this.playlistEditSession;
            if (interfaceC2854a != null) {
                c11093e.f40637c = 1;
                objMo3684i = interfaceC2854a.mo3684i();
                if (objMo3684i == obj) {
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
        C8541r.m11034b(objMo3684i);
        jLongValue = ((Number) objMo3684i).longValue();
        return new Long(jLongValue);
    }

    public final InterfaceC25623t0<Boolean> getPlaylistPublicSwitchState() {
        return this.playlistPublicSwitchState;
    }

    public final InterfaceC4124r0 getPlaylistSaveJob() {
        return this.playlistSaveJob;
    }

    /* JADX INFO: renamed from: getPlaylistSession, reason: from getter */
    public final InterfaceC2854a getPlaylistEditSession() {
        return this.playlistEditSession;
    }

    public final InterfaceC4899x0<C11166t> getQueryEventForMetrics() {
        return this.queryEventForMetrics;
    }

    public final List<C23118z> getQuickActionData(boolean isPlaylistTitleEmpty) {
        ArrayList arrayList = new ArrayList();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        List<String> disabledQuickActionsDictionary = bagConfigM3016b != null ? bagConfigM3016b.getDisabledQuickActionsDictionary() : null;
        if (disabledQuickActionsDictionary == null || disabledQuickActionsDictionary.size() < 4) {
            Context applicationContext = this.app.getApplicationContext();
            C6101n c6101n = new C6101n(this, 1);
            if (disabledQuickActionsDictionary == null || !disabledQuickActionsDictionary.contains(EnumC3244a.ADD.getTitle())) {
                String string = applicationContext.getString(R.string.quick_action_add_more_songs);
                C19981l.m26524f(string, "getString(...)");
                arrayList.add(new C23118z(string, R.drawable.quickactions_addmusic, EnumC3244a.ADD, c6101n));
            }
            if (disabledQuickActionsDictionary == null || !disabledQuickActionsDictionary.contains(EnumC3244a.REFRESH.getTitle())) {
                String string2 = applicationContext.getString(R.string.quick_action_refresh_playlist);
                C19981l.m26524f(string2, "getString(...)");
                arrayList.add(new C23118z(string2, R.drawable.quickactions_refresh, EnumC3244a.REFRESH, c6101n));
            }
            if (disabledQuickActionsDictionary == null || !disabledQuickActionsDictionary.contains(EnumC3244a.REORDER.getTitle())) {
                String string3 = applicationContext.getString(R.string.quick_action_smart_reorder);
                C19981l.m26524f(string3, "getString(...)");
                EnumC3244a enumC3244a = EnumC3244a.REORDER;
                InterfaceC2854a interfaceC2854a = this.playlistEditSession;
                arrayList.add(new C23118z(string3, R.drawable.playlist_editing_quickaction_reorder, enumC3244a, (interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0) > 1 ? c6101n : null));
            }
            if (!(disabledQuickActionsDictionary != null && disabledQuickActionsDictionary.contains(EnumC3244a.TITLE.getTitle()))) {
                String string4 = isPlaylistTitleEmpty ? applicationContext.getString(R.string.quick_action_generate_title) : applicationContext.getString(R.string.quick_action_refresh_title);
                C19981l.m26522d(string4);
                arrayList.add(new C23118z(string4, R.drawable.playlist_editing_quickaction_refreshtitle, EnumC3244a.TITLE, c6101n));
            }
        }
        return arrayList;
    }

    public final InterfaceC4899x0<String> getRationaleState() {
        return this.rationaleState;
    }

    public final String getRevisionId() {
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null) {
            return interfaceC2854a.mo3683h();
        }
        return null;
    }

    public final InterfaceC4899x0<C3241b> getSafetyMessage() {
        return this.safetyMessage;
    }

    public final String getSessionId() {
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null) {
            return interfaceC2854a.mo3680d();
        }
        return null;
    }

    public final InterfaceC4899x0<AbstractC6424n0> getShaderState() {
        return this.shaderState;
    }

    public final AbstractC9138H<InterfaceC2854a> getStartEditSessionLiveData() {
        return this._startEditSessionLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    public final AbstractC9138H<List<MediaEntity>> getSuggestedSongs(boolean refreshButtonClicked) {
        String name;
        String requestBodyWithImpressions;
        Attributes attributes;
        if (this.suggestedSongsRepo == null) {
            this.suggestedSongsRepo = new C11172z(C9161c0.m12808a(this), this.playlistBeingEdited, this.playlistEditSession);
        }
        if (refreshButtonClicked) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11094f(null), 3);
        }
        C11172z c11172z = this.suggestedSongsRepo;
        C19981l.m26522d(c11172z);
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("limit", "25"), new Pair("types", "songs"), new Pair("contexts", "playlist-suggested-songs"), new Pair("platform", "android"));
        if (c11172z.m15598a().getValue() != null && !refreshButtonClicked) {
            return c11172z.m15598a();
        }
        MediaEntity mediaEntity = c11172z.f40841b;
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
        if (c11172z.f40844e == null) {
            c11172z.f40844e = new PlaylistSuggestionData(name, new TargetContent(universalCloudLibraryId, "playlists"));
        }
        PlaylistSuggestionData playlistSuggestionData = c11172z.f40844e;
        if (playlistSuggestionData == null || (requestBodyWithImpressions = playlistSuggestionData.getRequestBodyWithImpressions()) == null) {
            return c11172z.m15598a();
        }
        Pattern pattern = C19602w.f63065e;
        C19573B c19573bM25972b = AbstractC19574C.a.m25972b(requestBodyWithImpressions, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c11172z.f40840a, ExecutorC7857b.f26834b, null, new C11171y(c11172z, linkedHashMapM14325t, c19573bM25972b, refreshButtonClicked, null), 2);
        return c11172z.m15598a();
    }

    public final InterfaceC4879n0<MediaEntity> getSuggestedSongsMetrics() {
        return this.suggestedSongsMetrics;
    }

    public final InterfaceC4899x0<String> getTitleToShow() {
        return this.titleToShow;
    }

    public final InterfaceC4899x0<Integer> getTypingSpeed() {
        return this.typingSpeed;
    }

    public final void goToEditCoverFragment(Context context) {
        C19981l.m26525g(context, "context");
        Bundle bundle = new Bundle();
        ExtensionsKt.m19305k(bundle, EnumC15594w0.COVER_ONLY);
        C3671p.m5686c(context, bundle.getInt("intent_destination_id", R.id.destination_none), bundle, false);
    }

    public final boolean hideUndoRedoButtons() {
        if (this.numOfItemsInSession.getValue().intValue() <= 0) {
            InterfaceC2854a interfaceC2854a = this.playlistEditSession;
            if ((interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0) <= 0 && this.playlistBeingEdited == null) {
                InterfaceC2854a interfaceC2854a2 = this.playlistEditSession;
                if ((interfaceC2854a2 == null || interfaceC2854a2.mo3664B()) ? false : true) {
                    InterfaceC2854a interfaceC2854a3 = this.playlistEditSession;
                    if ((interfaceC2854a3 == null || interfaceC2854a3.mo3691p()) ? false : true) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isAnthemEnabled() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || !bagConfigM3016b.getIsAnthemEnabled()) {
            return false;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return !C15564i.m19442y(AppleMusicApplication.C10541a.m15193a());
    }

    /* JADX INFO: renamed from: isEditMetaDataOnly, reason: from getter */
    public final boolean getIsEditMetaDataOnly() {
        return this.isEditMetaDataOnly;
    }

    public final boolean isEmpty() {
        return this.numOfItemsInSession.getValue().intValue() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isEmptyState(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1679005123);
        boolean z10 = ((Number) C0558f.m1089c(this.numOfItemsInSession, interfaceC25604n).getValue()).intValue() == 0;
        interfaceC25604n.mo31804J();
        return z10;
    }

    public final boolean isFeatureInBeta() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return bagConfigM3016b != null && bagConfigM3016b.getIsPlaylistEditFeatureInBeta();
    }

    public final boolean isNewPlaylist() {
        return this.playlistBeingEdited == null;
    }

    /* JADX INFO: renamed from: isPlaylistCollaborated, reason: from getter */
    public final boolean getIsCollaboratedPlaylist() {
        return this.isCollaboratedPlaylist;
    }

    public final boolean isPlaylistCollaborator() {
        return this.isCollaboratedPlaylist && this.containerCollaboratorStatus == EnumC0244a.ActiveCollaborator.m508a();
    }

    public final boolean isPlaylistHost() {
        return this.containerCollaboratorStatus == EnumC0244a.Host.m508a();
    }

    public final boolean isTrackSelectedForDeletion(int itemPosition) {
        return this.indicesSelectedForDeletion.contains(Integer.valueOf(itemPosition));
    }

    public final void moveItem(int from, int to) {
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null) {
            interfaceC2854a.moveItemToIdx(from, to);
        }
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        MutableLiveData mutableLiveDataSessionLiveData;
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a == null || (mutableLiveDataSessionLiveData = interfaceC2854a.sessionLiveData()) == null) {
            return;
        }
        mutableLiveDataSessionLiveData.removeObserver(this.sessionObserver);
    }

    public final void onEditTextFocusChanged(boolean hasFocus) {
        EnumC11156j value = this.editState.getValue();
        boolean zIsEmpty = isEmpty();
        Objects.toString(value);
        EnumC11156j enumC11156j = EnumC11156j.IDLE;
        EnumC11156j enumC11156j2 = EnumC11156j.PRE_INPUT;
        EnumC11156j enumC11156j3 = EnumC11156j.INPUT;
        boolean zContains = C10075n.m14383q0(new EnumC11156j[]{enumC11156j, enumC11156j2, enumC11156j3}).contains(value);
        if (zIsEmpty && zContains) {
            if (hasFocus) {
                enumC11156j = enumC11156j2;
            } else if (value != enumC11156j2 && value != enumC11156j3) {
                enumC11156j = value;
            }
            if (enumC11156j != value) {
                setEditState(enumC11156j);
            }
        }
    }

    public final void onFirstTrackInfoChanged(C24379q0 trackInfo) {
        C19981l.m26525g(trackInfo, "trackInfo");
        setFirstTrackArtwork(trackInfo.f82375b);
        InterfaceC4871j0<C7017y> interfaceC4871j0 = this._firstTrackColor;
        String str = trackInfo.f82376c;
        interfaceC4871j0.setValue(new C7017y(C1255m.m2176A(C7017y.m9469b(str != null ? ExtensionsKt.m19319y(str) : C7017y.f23605b, 0.4f), C7017y.m9469b(C7017y.f23605b, 0.6f))));
    }

    public final InterfaceC4124r0 onSavePlaylist(String description) {
        C4059J0 c4059j0M6221c = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11099k(description, null), 3);
        this.playlistSaveJob = c4059j0M6221c;
        return c4059j0M6221c;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    public final void onSuggestedSongClicked(int position) {
        MediaEntity mediaEntityRemove;
        C11172z c11172z = this.suggestedSongsRepo;
        if (c11172z == null) {
            mediaEntityRemove = null;
        } else {
            List<MediaEntity> value = c11172z.m15598a().getValue();
            ArrayList arrayListM14428O0 = value != null ? C10083v.m14428O0(value) : new ArrayList();
            if (position >= arrayListM14428O0.size()) {
                mediaEntityRemove = null;
            } else {
                arrayListM14428O0.size();
                mediaEntityRemove = arrayListM14428O0.remove(position);
                c11172z.m15598a().postValue(arrayListM14428O0);
            }
        }
        if (mediaEntityRemove != null) {
            mediaEntityRemove.toString();
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11100l(mediaEntityRemove, null), 3);
        }
    }

    public final void playlistDescriptionUpdated(String description) {
        C19981l.m26525g(description, "description");
        this.newDescription = description;
    }

    public final void playlistPublicStateUpdated(boolean isPublic) {
        this.playlistPublicSwitchState.setValue(Boolean.valueOf(isPublic));
    }

    public final void populateCoversData(boolean customArtworkSet) {
        EnumC15594w0 enumC15594w0;
        String str;
        CoverArtworkRecipe coverArtworkRecipeMo3697v;
        Integer id2;
        CoverArtworkRecipe coverArtworkRecipeMo3697v2;
        MediaEntity mediaEntityMo3686k;
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null && (mediaEntityMo3686k = interfaceC2854a.mo3686k(0)) != null) {
            this.coversColors = C20765a.m27358b(mediaEntityMo3686k);
        }
        String str2 = this.playlistImageUrl;
        if ((str2 != null && str2.length() != 0 && !C19981l.m26521c(this.playlistImageUrl, "error url")) || (enumC15594w0 = this.launchMode) == EnumC15594w0.NEW_PLAYLIST || enumC15594w0 == EnumC15594w0.NEW_PLAYLIST_WITH_TRACKS) {
            InterfaceC2854a interfaceC2854a2 = this.playlistEditSession;
            String version = (interfaceC2854a2 == null || (coverArtworkRecipeMo3697v2 = interfaceC2854a2.mo3697v()) == null) ? null : coverArtworkRecipeMo3697v2.getVersion();
            if (version == null || !version.equals("1.0") || customArtworkSet) {
                this.initState = C20765a.d.CUSTOM_ARTWORK;
            } else {
                InterfaceC2854a interfaceC2854a3 = this.playlistEditSession;
                this.currentGeneratedArtRecipeId = (interfaceC2854a3 == null || (coverArtworkRecipeMo3697v = interfaceC2854a3.mo3697v()) == null || (id2 = coverArtworkRecipeMo3697v.getId()) == null) ? -1 : id2.intValue();
                this.initState = C20765a.d.GENERATED_ARTWORK;
            }
        } else {
            List<String> list = this.playlistImageUrls;
            if (list != null && !C19981l.m26521c((String) C10083v.m14449e0(0, list), "error url")) {
                this.initState = C20765a.d.FOUR_UP;
            }
        }
        InterfaceC2854a interfaceC2854a4 = this.playlistEditSession;
        String playlistProperty = (customArtworkSet || (str = this.playlistImageUrl) == null) ? interfaceC2854a4 != null ? interfaceC2854a4.getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL) : null : str;
        InterfaceC4871j0<List<C20765a.a>> interfaceC4871j0 = this._artworkCovers;
        C20765a c20765a = C20765a.f67419a;
        Context applicationContext = this.app.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        String value = this._titleToShow.getValue();
        List<String> list2 = this.coversColors;
        InterfaceC2854a interfaceC2854a5 = this.playlistEditSession;
        C20765a.d dVar = this.initState;
        List<String> list3 = this.playlistImageUrls;
        boolean zIsPlaylistCollaborator = isPlaylistCollaborator();
        c20765a.getClass();
        interfaceC4871j0.setValue(C20765a.m27360d(applicationContext, value, list2, interfaceC2854a5, dVar, playlistProperty, list3, zIsPlaylistCollaborator));
        CoverArtworkRecipe coverArtworkRecipe = this.coverArtworkRecipe;
        C20765a.d dVar2 = this.initState;
        Objects.toString(coverArtworkRecipe);
        Objects.toString(dVar2);
    }

    public final void redo() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11101m(null), 3);
    }

    public final void removeItemAtIndex(int posToRemove) {
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (posToRemove < (interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0)) {
            InterfaceC2854a interfaceC2854a2 = this.playlistEditSession;
            if (interfaceC2854a2 != null) {
                interfaceC2854a2.removeItemAtIdx(posToRemove);
            }
            InterfaceC4871j0<Integer> interfaceC4871j0 = this._numOfItemsInSession;
            InterfaceC2854a interfaceC2854a3 = this.playlistEditSession;
            interfaceC4871j0.setValue(Integer.valueOf(interfaceC2854a3 != null ? interfaceC2854a3.numOfItems() : 0));
        } else {
            InterfaceC2854a interfaceC2854a4 = this.playlistEditSession;
            if (interfaceC2854a4 != null) {
                interfaceC2854a4.numOfItems();
            }
        }
        if (posToRemove == 0) {
            updateEditStateOnQueryProcessingEvent$default(this, false, false, 3, null);
        }
    }

    public final void removeSelectedTracks() {
        C10058J c10058jM14402F = C10080s.m14402F(C10083v.m14417D0(this.indicesSelectedForDeletion));
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null) {
            interfaceC2854a.mo3692q(c10058jM14402F);
        }
        InterfaceC4871j0<Integer> interfaceC4871j0 = this._numOfItemsInSession;
        InterfaceC2854a interfaceC2854a2 = this.playlistEditSession;
        interfaceC4871j0.setValue(Integer.valueOf(interfaceC2854a2 != null ? interfaceC2854a2.numOfItems() : 0));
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
        C20765a.a defaultCover;
        if (z10) {
            InterfaceC2854a interfaceC2854a = this.playlistEditSession;
            if (interfaceC2854a != null) {
                interfaceC2854a.mo3668F(this._titleToShow.getValue());
            }
            saveDescriptionToPlaylistSession();
            savePlaylistPublicState();
            if (num != null) {
                List<C20765a.a> value = this.artworkCovers.getValue();
                defaultCover = value != null ? (C20765a.a) C10083v.m14449e0(num.intValue(), value) : null;
            } else {
                defaultCover = getDefaultCover();
            }
            if (defaultCover != null) {
                savePlaylistExpression(defaultCover);
            } else {
                InterfaceC2854a interfaceC2854a2 = this.playlistEditSession;
                if (interfaceC2854a2 != null) {
                    interfaceC2854a2.mo3698w(new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C19976g) null));
                }
            }
            InterfaceC2854a interfaceC2854a3 = this.playlistEditSession;
            if (interfaceC2854a3 != null) {
                Object objMo3699x = interfaceC2854a3.mo3699x(continuation);
                return objMo3699x == EnumC18475a.COROUTINE_SUSPENDED ? objMo3699x : Unit.f64582a;
            }
        }
        return Unit.f64582a;
    }

    public final void selectAllForDeletion(boolean isSelected) {
        List<Integer> listM14429P0 = isSelected ? C10083v.m14429P0(C23539j.m29866n(0, this.numOfItemsInSession.getValue().intValue())) : new ArrayList<>();
        this.indicesSelectedForDeletion = listM14429P0;
        this.numTrackSelectedForDeletion.setValue(Integer.valueOf(listM14429P0.size()));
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

    public final void setEditState(EnumC11156j state) {
        C19981l.m26525g(state, "state");
        if (state != this.editState.getValue()) {
            state.toString();
            this._editState.setValue(state);
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11104p(state, null), 3);
        }
    }

    public final void setEndSessionTriggeredExternally(boolean endTriggeredExternally) {
        this.endTriggeredExternally = endTriggeredExternally;
    }

    public final void setEndTriggeredExternally(boolean z10) {
        this.endTriggeredExternally = z10;
    }

    public final void setIdeasList(C3584q<C24356f> c3584q) {
        C19981l.m26525g(c3584q, "<set-?>");
        this.ideasList = c3584q;
    }

    public final void setLaunchMode(EnumC15594w0 enumC15594w0) {
        C19981l.m26525g(enumC15594w0, "<set-?>");
        this.launchMode = enumC15594w0;
    }

    public final void setLiveImageUrls(MutableLiveData<String[]> mutableLiveData) {
        C19981l.m26525g(mutableLiveData, "<set-?>");
        this.liveImageUrls = mutableLiveData;
    }

    public final void setLoadingText(InterfaceC25623t0<String> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.loadingText = interfaceC25623t0;
    }

    public final void setNewDescription(String str) {
        this.newDescription = str;
    }

    public final void setPageResponse(MediaApiResponse mediaApiResponse) {
        C19981l.m26525g(mediaApiResponse, "<set-?>");
        this.pageResponse = mediaApiResponse;
    }

    public final void setPid(long j10) {
        this.pid = j10;
    }

    public final void setPlaylistSaveJob(InterfaceC4124r0 interfaceC4124r0) {
        this.playlistSaveJob = interfaceC4124r0;
    }

    public final void setTitleToShow(String title) {
        C19981l.m26525g(title, "title");
        this._titleToShow.setValue(title);
    }

    public final void setTypingSpeed(int speed) {
        int iM29860h = C23539j.m29860h(speed, 0, 4);
        if (iM29860h != this._typingSpeed.getValue().intValue()) {
            this._typingSpeed.setValue(Integer.valueOf(iM29860h));
            Objects.toString(this._typingSpeed.getValue());
        }
    }

    public final void startAddMusicMode(Bundle arguments, C4390w navCtrl) {
        Bundle bundle;
        C19981l.m26525g(navCtrl, "navCtrl");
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
        InterfaceC2854a interfaceC2854a = this.playlistEditSession;
        if (interfaceC2854a != null) {
            bundle2.putInt("intent_key_playlist_track_count", interfaceC2854a.numOfItems());
        }
        C3671p.m5699p(navCtrl, R.id.action_add_music, bundle2, null, null, 12);
    }

    public final void undo() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11107s(null), 3);
    }

    public final void updatePlaylistWithCroppedImage(Uri customArtworkUri) {
        Attributes attributes;
        LibraryAttributes libraryAttributes;
        C19981l.m26525g(customArtworkUri, "customArtworkUri");
        customArtworkUri.toString();
        updateCustomArtworkInPlaylistSession(customArtworkUri);
        long j10 = this.pid;
        if (j10 != 0) {
            EnumC19125j enumC19125j = EnumC19125j.INSTANCE;
            enumC19125j.m25365s(j10);
            enumC19125j.m25367u(this.pid);
            MediaEntity mediaEntity = this.playlistBeingEdited;
            String strM15823q = EnumC11551N.m15823q(this.pid, (mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? null : libraryAttributes.getFetchableArtworkToken(), ArtworkVariantType.DEFAULT);
            if (strM15823q != null) {
                enumC19125j.m25368v(strM15823q);
            } else {
                C0532k.m1028e();
            }
        }
        MediaEntity mediaEntity2 = this.playlistBeingEdited;
        if (mediaEntity2 != null && (attributes = mediaEntity2.getAttributes()) != null) {
            String string = customArtworkUri.toString();
            C19981l.m26524f(string, "toString(...)");
            attributes.setArtwork(new Artwork(string));
        }
        populateCoversData(true);
    }
}

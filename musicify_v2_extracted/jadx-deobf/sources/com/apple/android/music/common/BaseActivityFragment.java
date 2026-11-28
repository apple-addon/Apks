package com.apple.android.music.common;

import ai.C8531h;
import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import com.apple.android.medialibrary.playlist.events.C10507a;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.events.StoreFrontUpdateEvent;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.C11762H;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.fragment.NavHostContainerFragment;
import com.apple.android.music.common.views.C12144l0;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.events.NoNetworkEvent;
import com.apple.android.music.events.PlayerFragmentCollapsedEvent;
import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import com.apple.android.music.events.PlayerFragmentSlideEvent;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.ImpressionEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent;
import com.apple.android.music.profiles.C14080b;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.EnumC15621h;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15615b;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p010Aa.C0095a;
import p025B3.C0230b;
import p032Ba.C0326l0;
import p037Bf.C0384f;
import p037Bf.InterfaceC0392n;
import p087E.C0911a;
import p089E1.C0953M;
import p116F7.C1335r;
import p145Gf.ViewOnClickListenerC1673a;
import p177I6.C2282P;
import p178I7.C2315b;
import p195J3.C2460I;
import p195J3.C2495e;
import p196J4.C2806x;
import p201J9.InterfaceC2854a;
import p262M9.C3675t;
import p282N8.C3932d;
import p282N8.C3938j;
import p282N8.InterfaceC3945q;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4214g1;
import p298O4.C4347D;
import p324P9.C4592d;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p377S.C5516B0;
import p377S.C5546M0;
import p388Sa.C5775L;
import p424U5.C6630N;
import p445V7.C7048a;
import p609e.AbstractC18209t;
import p609e.C18214y;
import p658gc.C18715d;
import p669h8.C18884a;
import p669h8.InterfaceC18885b;
import p712ja.C19404U;
import p712ja.C19412Y;
import p735kc.C19913a;
import p735kc.C19914b;
import p753lh.C20390b;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0088\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000 ô\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002õ\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0014¢\u0006\u0004\b!\u0010\bJ#\u0010$\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\b$\u0010%J5\u0010)\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010&*\u0004\u0018\u00010\u00032\b\b\u0001\u0010\"\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0004¢\u0006\u0004\b)\u0010*J=\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010&2\b\b\u0001\u0010\"\u001a\u00020\f2\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b)\u0010,J-\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u0010\bJ\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u0010\bJ\u000f\u00105\u001a\u00020\u0011H\u0015¢\u0006\u0004\b5\u0010\bJ\u000f\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u0010 J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\bJ\u0017\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010\bJ\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00112\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00112\u0006\u0010B\u001a\u00020EH\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010B\u001a\u00020HH\u0014¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00112\u0006\u0010>\u001a\u00020KH\u0014¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00112\u0006\u0010>\u001a\u00020NH\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010>\u001a\u00020QH\u0014¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010>\u001a\u00020TH\u0014¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010>\u001a\u00020WH\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0011H\u0014¢\u0006\u0004\bZ\u0010\bJ\u000f\u0010[\u001a\u00020\u0011H\u0014¢\u0006\u0004\b[\u0010\bJ\u000f\u0010\\\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\\\u0010\bJ\u0017\u0010_\u001a\u00020\u00112\u0006\u0010^\u001a\u00020]H\u0014¢\u0006\u0004\b_\u0010`J!\u0010b\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0003H\u0014¢\u0006\u0004\bb\u0010%J#\u0010c\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\bc\u0010%J\u0017\u0010d\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f¢\u0006\u0004\bd\u0010eJ#\u0010d\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\bd\u0010%J\u0019\u0010f\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\fH\u0004¢\u0006\u0004\bf\u0010eJ#\u0010g\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\bg\u0010%J\u000f\u0010h\u001a\u00020\u0019H\u0014¢\u0006\u0004\bh\u0010 J\u0017\u0010k\u001a\u00020\u00112\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bk\u0010lJ\u0015\u0010n\u001a\u00020\u00112\u0006\u0010m\u001a\u00020\u0019¢\u0006\u0004\bn\u0010\u001cJ\u0017\u0010p\u001a\u00020\u00112\b\u0010m\u001a\u0004\u0018\u00010o¢\u0006\u0004\bp\u0010qJ\u0011\u0010r\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00112\b\u0010t\u001a\u0004\u0018\u00010i¢\u0006\u0004\bu\u0010lJ\r\u0010v\u001a\u00020\u0019¢\u0006\u0004\bv\u0010 J\u000f\u0010x\u001a\u0004\u0018\u00010w¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u0011H\u0016¢\u0006\u0004\bz\u0010\bJ\u000f\u0010{\u001a\u00020\u0011H\u0016¢\u0006\u0004\b{\u0010\bJ\u000f\u0010|\u001a\u00020\u0011H\u0016¢\u0006\u0004\b|\u0010\bJ\u001a\u0010\u007f\u001a\u00020\u00112\b\u0010~\u001a\u0004\u0018\u00010}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0081\u0001\u001a\u00020\u00112\b\u0010t\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0081\u0001\u0010lJ\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0082\u0001\u0010sJ\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0083\u0001\u0010sJ\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0084\u0001\u0010sJ\u0013\u0010\u0085\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0085\u0001\u0010sJ\u0013\u0010\u0086\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0086\u0001\u0010sJ4\u0010\u0089\u0001\u001a$\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0087\u0001j\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008b\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008b\u0001\u0010sJ\u0013\u0010\u008c\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008c\u0001\u0010sJ\u0013\u0010\u008d\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008d\u0001\u0010sJ\u0011\u0010\u008e\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008e\u0001\u0010 J\u001a\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u001cJ\u0015\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0094\u0001\u0010 J\u0011\u0010\u0095\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0095\u0001\u0010 J\u0013\u0010\u0096\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0096\u0001\u0010sJ\u001a\u0010\u0098\u0001\u001a\u00020\u00112\u0007\u0010\u0097\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u001cJ\u001a\u0010\u009a\u0001\u001a\u00020\u00112\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u001cJ2\u0010\u009a\u0001\u001a\u00020\u00112\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0006\b\u009a\u0001\u0010\u009e\u0001J%\u0010¢\u0001\u001a\u00020\u00112\b\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010.\u001a\u00030¡\u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\b¤\u0001\u0010\u000eJ\u0011\u0010¥\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b¥\u0001\u0010\bJ\u001e\u0010¨\u0001\u001a\u00020\u00112\n\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0004¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bª\u0001\u0010\bJ\u0011\u0010«\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b«\u0001\u0010\bJ\u001b\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010>\u001a\u00030¬\u0001H\u0014¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010±\u0001\u001a\u00020\u00112\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001d\u0010´\u0001\u001a\u00020\u00112\t\u0010B\u001a\u0005\u0018\u00010³\u0001H\u0014¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001b\u0010¶\u0001\u001a\u00020\u00112\b\u0010j\u001a\u0004\u0018\u00010iH\u0007¢\u0006\u0005\b¶\u0001\u0010lJ\u0011\u0010·\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b·\u0001\u0010\bJ\u000f\u0010¸\u0001\u001a\u00020\u0011¢\u0006\u0005\b¸\u0001\u0010\bJ\u0015\u0010º\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0014\u0010¼\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J&\u0010À\u0001\u001a\u00020\u00112\t\b\u0001\u0010¾\u0001\u001a\u00020\f2\u0007\u0010¿\u0001\u001a\u00020]H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010Â\u0001H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001b\u0010Æ\u0001\u001a\u00020\u00112\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J'\u0010Ë\u0001\u001a\u00020\u00112\u0007\u0010È\u0001\u001a\u00020\f2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u0001H\u0016¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Í\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÍ\u0001\u0010 J\u001e\u0010Ð\u0001\u001a\u00020\u00112\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0014¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0011\u0010Ò\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÒ\u0001\u0010\bJ\u0011\u0010Ó\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bÓ\u0001\u0010 J&\u0010Ö\u0001\u001a\u00020\u00112\t\u0010Ô\u0001\u001a\u0004\u0018\u00010}2\u0007\u0010Õ\u0001\u001a\u00020\fH\u0004¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0011\u0010Ø\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bØ\u0001\u0010 J\u0018\u0010Ú\u0001\u001a\u00020\u00112\u0007\u0010Ù\u0001\u001a\u00020\u0019¢\u0006\u0005\bÚ\u0001\u0010\u001cJ\u0011\u0010Û\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÛ\u0001\u0010 J\u001a\u0010Ý\u0001\u001a\u00020\u00112\u0007\u0010Ü\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÝ\u0001\u0010\u001cJ\u0015\u0010ß\u0001\u001a\u0005\u0018\u00010Þ\u0001H\u0016¢\u0006\u0006\bß\u0001\u0010à\u0001J\u0011\u0010á\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bá\u0001\u0010 J\u001a\u0010ã\u0001\u001a\u00020\u00112\u0007\u0010â\u0001\u001a\u00020\u0019H\u0004¢\u0006\u0005\bã\u0001\u0010\u001cJ\u0013\u0010å\u0001\u001a\u00030ä\u0001H\u0014¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u000f\u0010ç\u0001\u001a\u00020\u0011¢\u0006\u0005\bç\u0001\u0010\bJ\u0018\u0010é\u0001\u001a\u00020\u00112\u0007\u0010è\u0001\u001a\u00020\u0019¢\u0006\u0005\bé\u0001\u0010\u001cJ\u0011\u0010ê\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bê\u0001\u0010 J\u001c\u0010ë\u0001\u001a\u00020\u00192\b\u0010t\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u001a\u0010î\u0001\u001a\u00020\u00112\u0007\u0010í\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\bî\u0001\u0010eJ&\u0010ñ\u0001\u001a\u00020\u00112\t\u0010ï\u0001\u001a\u0004\u0018\u00010i2\u0007\u0010ð\u0001\u001a\u00020wH\u0014¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u001d\u0010ô\u0001\u001a\u00020\u00112\t\u0010>\u001a\u0005\u0018\u00010ó\u0001H\u0016¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u001b\u0010÷\u0001\u001a\u00020\u00112\u0007\u0010B\u001a\u00030ö\u0001H\u0014¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u0011\u0010ù\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bù\u0001\u0010\bJ\u001c\u0010ü\u0001\u001a\u00020\u00112\b\u0010û\u0001\u001a\u00030ú\u0001H\u0016¢\u0006\u0006\bü\u0001\u0010ý\u0001J'\u0010\u0081\u0002\u001a\u00020\u00112\n\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\fH\u0004¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u0011\u0010\u0083\u0002\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0083\u0002\u0010\bJD\u0010\u008a\u0002\u001a\u00020\u00112\n\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0084\u00022\t\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00142\u000b\b\u0002\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u00142\f\b\u0002\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0088\u0002H\u0005¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u001e\u0010\u008c\u0002\u001a\u00020\u00192\n\u0010Ê\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0004¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u0011\u0010\u008e\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\bJ\u0011\u0010\u008f\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u008f\u0002\u0010\bJ\u0011\u0010\u0090\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0090\u0002\u0010\bJ\u0011\u0010\u0091\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0091\u0002\u0010\bJ\u001b\u0010\u0092\u0002\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0005\b\u0092\u0002\u0010;J\u0015\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0002¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u0096\u0002R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R,\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u0099\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002\"\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010 \u0002R\u001c\u0010¡\u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010 \u0002R,\u0010¢\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R,\u0010¨\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010£\u0002\u001a\u0006\b©\u0002\u0010¥\u0002\"\u0006\bª\u0002\u0010§\u0002R\u0019\u0010«\u0002\u001a\u00020\u00198\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R!\u0010²\u0002\u001a\u00030\u00ad\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R!\u0010·\u0002\u001a\u00030³\u00028DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0002\u0010¯\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R!\u0010¼\u0002\u001a\u00030¸\u00028DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0002\u0010¯\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u0019\u0010t\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bt\u0010½\u0002R\u0018\u0010¾\u0002\u001a\u00030\u0091\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u001b\u0010À\u0002\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010½\u0002R\u0019\u0010\u008e\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010¬\u0002R'\u0010Á\u0002\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÁ\u0002\u0010¬\u0002\u001a\u0005\bÂ\u0002\u0010 \"\u0005\bÃ\u0002\u0010\u001cR\u001b\u0010Ä\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001b\u0010Æ\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010Å\u0002R\u001b\u0010Ç\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010Å\u0002R%\u0010Ê\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010É\u0002\u0018\u00010È\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001c\u0010Í\u0002\u001a\u0005\u0018\u00010Ì\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010Ï\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ñ\u0002R\u0019\u0010Ò\u0002\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010Ó\u0002R\u0019\u0010Ô\u0002\u001a\u00020\f8\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010Ó\u0002R0\u0010×\u0002\u001a\u0005\u0018\u00010Õ\u00022\n\u0010Ö\u0002\u001a\u0005\u0018\u00010Õ\u00028\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b×\u0002\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010Ú\u0002R\u001b\u0010Û\u0002\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R8\u0010Þ\u0002\u001a\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010Ý\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÞ\u0002\u0010ß\u0002\u001a\u0006\bà\u0002\u0010á\u0002\"\u0006\bâ\u0002\u0010ã\u0002R\u001c\u0010å\u0002\u001a\u0005\u0018\u00010ä\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0002\u0010æ\u0002R\u0015\u0010è\u0002\u001a\u0004\u0018\u00010i8F¢\u0006\u0007\u001a\u0005\bç\u0002\u0010sR\u0013\u0010ê\u0002\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\bé\u0002\u0010\u000eR\u0016\u0010ì\u0002\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bë\u0002\u0010 R\u001e\u0010ð\u0002\u001a\t\u0012\u0002\b\u0003\u0018\u00010í\u00028DX\u0084\u0004¢\u0006\b\u001a\u0006\bî\u0002\u0010ï\u0002R\u0017\u0010ó\u0002\u001a\u00020o8BX\u0082\u0004¢\u0006\b\u001a\u0006\bñ\u0002\u0010ò\u0002¨\u0006û\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010ù\u0002\u001a\u00030ø\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010²\u0002\u001a\u00030ú\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010²\u0002\u001a\u00030\u00ad\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010ù\u0002\u001a\u00030ø\u00028\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/common/fragment/a;", "LN8/q;", "", "Lh8/b;", "Lcom/apple/android/music/common/I0$b;", "Lcom/apple/android/music/common/P0;", "<init>", "()V", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "()Lcom/apple/android/music/viewmodel/c;", "", "getEditPlaylistSessionTrackCount", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "outState", "onSaveInstanceState", "isCurrentNavigationDestination", "()Z", "initViewModels", "attributeCode", "payload", "writeAttribute", "(ILjava/lang/Object;)V", "T", "Ljava/lang/Class;", "expectedValue", "getAttribute", "(ILjava/lang/Class;)Ljava/lang/Object;", "defaultValue", "(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onDestroy", "observeChangesForNavigationFragment", "isProcessEditPlEvents", "onNetworkConnectionStateChangeEvent", "Lcom/apple/android/medialibrary/playlist/events/f;", "svPlaylistSessionEvent", "onSVPlaylistSessionEvent", "(Lcom/apple/android/medialibrary/playlist/events/f;)V", "onStop", "Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;", "e", "onRemoveOfflineAvailableFailedMLEvent", "(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;", "event", "onUndoRemoveFromLibraryEvent", "(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;", "onRemoveItemFromPlaylistSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;", "onAddToLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;", "onSetOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V", "autoPlayContent", "onBottomSheetExpanded", "onBottomSheetCollapsed", "", "slideOffset", "onBottomSheetSlide", "(F)V", "code", "postAndNotifyActivityAttributeChange", "setAndNotifyActivityAttributeChange", "notifyActivityOfEvent", "(I)V", "notifyStickyEvent", "notifyActivityStickyEvent", "shouldNotify", "", "featureName", "setPlayActivityFeatureName", "(Ljava/lang/String;)V", "isToolbarCollapseViewVisible", "setToolbarCollapseViewVisible", "Lkc/a;", "initializeToolbarCollapseViewVisible", "(Lkc/a;)V", "getPageUrl", "()Ljava/lang/String;", Event.PAGE_URL, "setPageUrl", "isAutoPlay", "", "getCurrentPlaybackPersistentId", "()Ljava/lang/Long;", "scrollToTop", "onSignInSuccessful", "onSignInCancelled", "Landroid/content/Intent;", "newIntent", "onNewIntent", "(Landroid/content/Intent;)V", "onPageContentReady", "getMetricPageId", "getMetricPage", "getMetricPageUrl", "getMetricPageContext", "getMetricPageType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getMetricPageDetails", "()Ljava/util/HashMap;", "getOpenUrl", "getRefApp", "getRefUrl", "isPageReadyForMetric", "isReady", "setPageReadyForMetric", "LN8/d;", "getMetricImpressionLogger", "()LN8/d;", "isMetricEnabled", "isMetricImpressionEnabled", "getMetricPageSearchTerm", "isHidden", "onFragmentHidden", "isHiddenStateChange", "onFragmentChange", "Lcom/apple/android/music/viewmodel/a;", "fragmentAttributesReaderWriterInterface", "callback", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "getOptionsMenuLayout", "showUpsell", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "showContextualUpsell", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "refreshViews", "reloadViews", "LI7/b;", "onSubscriptionStatusUpdateEvent", "(LI7/b;)V", "LJ4/x;", "mediaBrowser", "onBrowserConnected", "(LJ4/x;)V", "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;", "onStoreFrontUpdateEvent", "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V", "pushPlayActivityFeatureName", "invalidateOptionsMenu", "invalidateSocialProfile", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "targetViewId", "percentage", "onTitleViewScrolled", "(IF)V", "", "Lh8/a;", "getTitleScrollListenerViewBundles", "()Ljava/util/List;", "setTitleScrollCallback", "(Lcom/apple/android/music/common/I0$b;)V", "position", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "updateItemAt", "(ILcom/apple/android/music/model/CollectionItemView;)V", "adapterAllowsExternalRefresh", "Lcom/apple/android/music/commerce/fragments/b$c;", "builder", "showCommonDialog", "(Lcom/apple/android/music/commerce/fragments/b$c;)V", "onSupportNavigateUp", "onBackPressed", "intent", "resultCode", "startActivityOrFragment", "(Landroid/content/Intent;I)V", "isAddMusicMode", "isPlaylistAddToMusicMode", "setAddMusicMode", "isAddMusicToPlaylistMode", "editMode", "setIsShowLibrarySectionEditMode", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "isDownloadedMusicMode", "downloadedMusicMode", "setDownloadedMusicMode", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "setEditSessionBannerText", "offlineBannerDisplay", "setDisplayOfflineBanner", "useWidescreenLayout", "logPageEvent", "(Ljava/lang/String;)Z", "newPlaybackState", "updatePlaybackState", "storeId", "persistentId", "updatePlaybackTrack", "(Ljava/lang/String;J)V", "Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;", "onBookKeeperUpdateEvent", "(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V", "Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;", "updateLikedState", "(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V", "dismissKeyboard", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "Landroid/content/Context;", "context", "count", "popFragmentsInAddToPlaylist", "(Landroid/content/Context;I)V", "popUntilAddMusicFragment", "LBf/n;", "tooltipShape", "tooltipRootView", "anchorView", "Lm1/A;", "anchorCoordinates", "configureTooltipPointer", "(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V", "shouldAllowPreviewPlayForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "parseInitialBundleArguments", "refreshFloatingElementsState", "registerFavoriteUpdateListener", "startListeningAppEvents", "handleEditSessionEvent", "Lcom/apple/android/music/common/z;", "findContainingBottomTab", "()Lcom/apple/android/music/common/z;", "Lcom/apple/android/music/viewmodel/c;", "Lcom/apple/android/music/viewmodel/d;", "observeChangesFromActivity", "Lcom/apple/android/music/viewmodel/d;", "observeChangesFromPlayer", "getObserveChangesFromPlayer", "()Lcom/apple/android/music/viewmodel/d;", "setObserveChangesFromPlayer", "(Lcom/apple/android/music/viewmodel/d;)V", "Lcom/apple/android/music/viewmodel/b;", "Lcom/apple/android/music/viewmodel/b;", "parentFragmentAttributesReaderWriterInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/viewmodel/a;", "getPlayerLevelAttributesReaderInterface", "()Lcom/apple/android/music/viewmodel/a;", "setPlayerLevelAttributesReaderInterface", "(Lcom/apple/android/music/viewmodel/a;)V", "activityLevelAttributesReaderInterface", "getActivityLevelAttributesReaderInterface", "setActivityLevelAttributesReaderInterface", "areMusicVideosAllowed", "Z", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel$delegate", "Lai/k;", "getLibraryViewModel", "()Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel$delegate", "getMainViewModel", "()Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel$delegate", "getFloatingElementsViewModel", "()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Ljava/lang/String;", "impressionLogger", "LN8/d;", "openUrl", "showOfflineBanner", "getShowOfflineBanner", "setShowOfflineBanner", "mPlayerExpandedSubscriber", "Ljava/lang/Object;", "mPlayerCollapsedSubscriber", "mPlayerSlideSubscriber", "Landroidx/lifecycle/K;", "Ljava/lang/Runnable;", "playOnLaunchObserver", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/utils/J0;", "storeHelper", "Lcom/apple/android/music/utils/J0;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "editPlaylistSessionTrackCount", "I", "numOfFragmentsToPop", "Lcom/apple/android/music/common/views/l0;", "value", "scrollStateHolder", "Lcom/apple/android/music/common/views/l0;", "getScrollStateHolder", "()Lcom/apple/android/music/common/views/l0;", "titleScrollCallback", "Lcom/apple/android/music/common/I0$b;", "", "pageEventExtraFields", "Ljava/util/Map;", "getPageEventExtraFields", "()Ljava/util/Map;", "setPageEventExtraFields", "(Ljava/util/Map;)V", "LNj/r0;", "notificationCenterJob", "LNj/r0;", "getCurrentPlaybackId", "currentPlaybackId", "getCurrentPlaybackState", "currentPlaybackState", "getOfflineBannerVisible", "offlineBannerVisible", "Landroidx/recyclerview/widget/RecyclerView$f;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "getDefaultConfigCollapsingToolbarPayload", "()Lkc/a;", "defaultConfigCollapsingToolbarPayload", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;", "playerViewModel", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "Lcom/apple/android/music/library/model/LibraryViewModel;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BaseActivityFragment extends C11883a implements InterfaceC3945q, InterfaceC18885b, C11507I0.b, InterfaceC11560P0 {
    public static final int $stable = 8;
    private static List<C18884a> DEFAULT_TITLE_SCROLL_LIST = C10076o.m14392v(new C18884a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
    private static final String TAG = "BaseActivityFragment";
    private InterfaceC15614a activityLevelAttributesReaderInterface;
    protected boolean areMusicVideosAllowed;
    public int editPlaylistSessionTrackCount;

    /* JADX INFO: renamed from: floatingElementsViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k floatingElementsViewModel;
    private InterfaceC15615b fragmentAttributesReaderWriterInterface;
    public final C3932d impressionLogger;
    private boolean isPageReadyForMetric;

    /* JADX INFO: renamed from: libraryViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k libraryViewModel;
    private Object mPlayerCollapsedSubscriber;
    private Object mPlayerExpandedSubscriber;
    private Object mPlayerSlideSubscriber;

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mainViewModel;
    protected PageRenderEvent metricsPageRenderEvent;
    private InterfaceC4124r0 notificationCenterJob;
    private InterfaceC15616c notifyActivityOfChanges;
    protected int numOfFragmentsToPop;
    protected InterfaceC15617d observeChangesFromActivity;
    private InterfaceC15617d observeChangesFromPlayer;
    private String openUrl;
    private Map<String, ? extends Object> pageEventExtraFields;
    public String pageUrl;
    private InterfaceC15615b parentFragmentAttributesReaderWriterInterface;
    private InterfaceC9141K<Runnable> playOnLaunchObserver;
    private InterfaceC15614a playerLevelAttributesReaderInterface;
    private C12144l0 scrollStateHolder;
    private boolean showOfflineBanner;
    protected C15502J0 storeHelper;
    protected C11507I0.b titleScrollCallback;

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11424A extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11424A() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11425B extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11425B() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11426C extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11426C() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11427D extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11427D() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11428E extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11428E() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11429F extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11429F() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$G */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11430G extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11430G() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$H */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11431H extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11431H() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return BaseActivityFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$I */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11432I extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11431H f41534a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11432I(C11431H c11431h) {
            super(0);
            this.f41534a = c11431h;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41534a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$J */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11433J extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41535a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11433J(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41535a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41535a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$K */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11434K extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41536a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11434K(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41536a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41536a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$L */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11435L extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41538b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11435L(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41538b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41538b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = BaseActivityFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$M */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.BaseActivityFragment$startListeningAppEvents$1", m24904f = "BaseActivityFragment.kt", m24905l = {570}, m24906m = "invokeSuspend")
    public static final class C11436M extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41539a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41540b;

        /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$M$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4052G f41542a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BaseActivityFragment f41543b;

            public a(InterfaceC4052G interfaceC4052G, BaseActivityFragment baseActivityFragment) {
                this.f41542a = interfaceC4052G;
                this.f41543b = baseActivityFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C4592d c4592d = (C4592d) obj;
                String unused = BaseActivityFragment.TAG;
                int i10 = c4592d.f15519a;
                C4054H.m6148g(this.f41542a);
                BaseActivityFragment baseActivityFragment = this.f41543b;
                baseActivityFragment.isHidden();
                baseActivityFragment.isDetached();
                if (baseActivityFragment.isHidden() || baseActivityFragment.isFragmentFinishing()) {
                    return Unit.f64582a;
                }
                String unused2 = BaseActivityFragment.TAG;
                Object obj2 = c4592d.f15520b;
                Objects.toString(obj2);
                int i11 = c4592d.f15519a;
                if (i11 != 27) {
                    if (i11 != 29) {
                        if (i11 != 33) {
                            if (i11 != 41) {
                                if (i11 != 44) {
                                    if (i11 != 73) {
                                        if (i11 != 76) {
                                            switch (i11) {
                                                case 37:
                                                    if (obj2 instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                                                        baseActivityFragment.onRemoveOfflineAvailableFailedMLEvent((RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) obj2);
                                                    }
                                                    break;
                                                case 38:
                                                    if (obj2 instanceof SetOfflineAvailableSuccessMLEvent) {
                                                        baseActivityFragment.onSetOfflineAvailableSuccessMLEvent((SetOfflineAvailableSuccessMLEvent) obj2);
                                                    }
                                                    break;
                                                case 39:
                                                    if (obj2 instanceof RemoveFromLibraryFailedMLEvent) {
                                                        baseActivityFragment.onRemoveFromLibraryFailedMLEvent((RemoveFromLibraryFailedMLEvent) obj2);
                                                    }
                                                    break;
                                                default:
                                                    C4060K.m6151c(Log.d(BaseActivityFragment.TAG, "No handling event"));
                                                    break;
                                            }
                                        } else if (obj2 instanceof UndoRemoveFromLibraryEvent) {
                                            baseActivityFragment.onUndoRemoveFromLibraryEvent((UndoRemoveFromLibraryEvent) obj2);
                                        }
                                    } else if (obj2 instanceof RemoveFromPlaylistSuccessMLEvent) {
                                        baseActivityFragment.onRemoveItemFromPlaylistSuccessMLEvent((RemoveFromPlaylistSuccessMLEvent) obj2);
                                    }
                                } else if (obj2 instanceof RemoveOfflineAvailableSuccessMLEvent) {
                                    baseActivityFragment.onRemoveOfflineAvailableSuccessMLEvent((RemoveOfflineAvailableSuccessMLEvent) obj2);
                                }
                            } else if (obj2 instanceof AddToLibraryFailedMLEvent) {
                                baseActivityFragment.onAddToLibraryFailedMLEvent((AddToLibraryFailedMLEvent) obj2);
                            }
                        } else if (obj2 instanceof ItemLoveSuccessMLEvent) {
                            baseActivityFragment.updateLikedState((ItemLoveSuccessMLEvent) obj2);
                        }
                    } else if (obj2 instanceof RemoveFromLibrarySuccessMLEvent) {
                        baseActivityFragment.onRemoveFromLibrarySuccessMLEvent((RemoveFromLibrarySuccessMLEvent) obj2);
                    }
                } else if (obj2 instanceof AddToLibrarySuccessMLEvent) {
                    baseActivityFragment.onAddToLibrarySuccessMLEvent((AddToLibrarySuccessMLEvent) obj2);
                }
                return Unit.f64582a;
            }
        }

        public C11436M(Continuation<? super C11436M> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11436M c11436m = BaseActivityFragment.this.new C11436M(continuation);
            c11436m.f41540b = obj;
            return c11436m;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11436M) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41539a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f41540b;
                String unused = BaseActivityFragment.TAG;
                C4054H.m6148g(interfaceC4052G);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15532k;
                a aVar = new a(interfaceC4052G, BaseActivityFragment.this);
                this.f41539a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11438b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41544a;

        static {
            int[] iArr = new int[C10512f.a.values().length];
            try {
                iArr[C10512f.a.DUPLICATES_DIALOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C10512f.a.ITEMS_PROCESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C10512f.a.PROCESSING_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C10512f.a.ITEM_UNDO_SELECT_PROCESSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f41544a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11439c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11439c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11440d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11440d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11441e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11441e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11442f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11442f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11443g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11443g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11444h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11444h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11445i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11445i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11446j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11446j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11447k extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11447k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11448l extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11448l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11449m extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11449m() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11450n extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11450n() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11451o {
        public C11451o() {
        }

        public final void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
            BaseActivityFragment.this.onBottomSheetExpanded();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11471p {
        public C11471p() {
        }

        public final void onEventMainThread(PlayerFragmentCollapsedEvent playerFragmentCollapsedEvent) {
            BaseActivityFragment.this.onBottomSheetCollapsed();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11473q {
        public C11473q() {
        }

        public final void onEventMainThread(PlayerFragmentSlideEvent event) {
            C19981l.m26525g(event, "event");
            BaseActivityFragment.this.onBottomSheetSlide(event.f44297a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11474r extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11474r() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11475s extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11475s() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11477t extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11477t() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11478u extends AbstractC18209t {
        public C11478u() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            ActivityC9033t activity;
            C8990H c8990hM12337M;
            BaseActivityFragment baseActivityFragment = BaseActivityFragment.this;
            ActivityC9033t activity2 = baseActivityFragment.getActivity();
            if ((activity2 != null && activity2.isFinishing()) || ((activity = baseActivityFragment.getActivity()) != null && (c8990hM12337M = activity.m12337M()) != null && c8990hM12337M.m12166Q())) {
                String unused = BaseActivityFragment.TAG;
                return;
            }
            boolean zOnBackPressed = baseActivityFragment.onBackPressed();
            m24230f(zOnBackPressed);
            if (zOnBackPressed) {
                return;
            }
            String unused2 = BaseActivityFragment.TAG;
            ActivityC9033t activity3 = baseActivityFragment.getActivity();
            if (activity3 != null) {
                activity3.onBackPressed();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11479v extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11479v() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11480w extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11480w() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11481x extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11481x() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11482y extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11482y() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11483z extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11483z() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    public BaseActivityFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.libraryViewModel = C9009a0.m12306a(this, c19966h.mo26494b(LibraryViewModel.class), new C11425B(), new C11426C(), new C11427D());
        this.mainViewModel = C9009a0.m12306a(this, c19966h.mo26494b(MainActivityViewModel.class), new C11428E(), new C11429F(), new C11430G());
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11432I(new C11431H()));
        this.floatingElementsViewModel = C9009a0.m12306a(this, c19966h.mo26494b(FloatingElementsViewModel.class), new C11433J(interfaceC8534kM11030a), new C11434K(interfaceC8534kM11030a), new C11435L(interfaceC8534kM11030a));
        this.impressionLogger = new C3932d();
        this.isPageReadyForMetric = true;
    }

    public static /* synthetic */ void configureTooltipPointer$default(BaseActivityFragment baseActivityFragment, InterfaceC0392n interfaceC0392n, View view, View view2, InterfaceC20458A interfaceC20458A, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configureTooltipPointer");
        }
        if ((i10 & 4) != 0) {
            view2 = null;
        }
        if ((i10 & 8) != 0) {
            interfaceC20458A = null;
        }
        baseActivityFragment.configureTooltipPointer(interfaceC0392n, view, view2, interfaceC20458A);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.o] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    private final EnumC12179z findContainingBottomTab() {
        for (?? parentFragment = this; parentFragment != 0; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof NavHostContainerFragment) {
                return ((NavHostContainerFragment) parentFragment).f42701b;
            }
        }
        return null;
    }

    private static final LibraryViewModel getCurrentLibraryState$lambda$16(InterfaceC8534k<LibraryViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    private final C19913a getDefaultConfigCollapsingToolbarPayload() {
        C19913a c19913a = new C19913a();
        c19913a.f64430f = false;
        return c19913a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEditSessionEvent(C10512f payload) {
        if (isProcessEditPlEvents()) {
            C10512f.a aVar = payload != null ? payload.f38408a : null;
            int i10 = aVar == null ? -1 : C11438b.f41544a[aVar.ordinal()];
            if (i10 == 1) {
                onSVPlaylistSessionEvent(payload);
                return;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    onSVPlaylistSessionEvent(payload);
                    return;
                } else {
                    if (i10 != 4) {
                        Objects.toString(payload != null ? payload.f38408a : null);
                        return;
                    }
                    C19981l.m26523e(payload, "null cannot be cast to non-null type com.apple.android.medialibrary.playlist.events.ItemUndoSelectProcessedEvent");
                    C10507a c10507a = (C10507a) payload;
                    uncheckCheckboxItemAtPosition(c10507a.f38403b, c10507a.f38404c);
                    return;
                }
            }
            C9167f0 store = getViewModelStore();
            C9165e0.c factory = getDefaultViewModelProviderFactory();
            AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
            C19981l.m26525g(store, "store");
            C19981l.m26525g(factory, "factory");
            C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PLSkipViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            PLSkipViewModel pLSkipViewModel = (PLSkipViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
            if (pLSkipViewModel.isSkipEvent()) {
                pLSkipViewModel.setSkipEvent(false);
                refreshAdapter(-1);
            }
            onSVPlaylistSessionEvent(payload);
        }
    }

    private static final ActivityViewModel initViewModels$lambda$8(InterfaceC8534k<? extends ActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    private static final PlayerActivityViewModel initViewModels$lambda$9(InterfaceC8534k<? extends PlayerActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    private static final com.apple.android.music.library.model.LibraryViewModel observeChangesForNavigationFragment$lambda$12(InterfaceC8534k<? extends com.apple.android.music.library.model.LibraryViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    private static final PlayerActivityViewModel onCreateView$lambda$10(InterfaceC8534k<? extends PlayerActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSVPlaylistSessionEvent$lambda$14(OnDuplicatesDialogEvent onDuplicatesDialogEvent, View view) {
        onDuplicatesDialogEvent.f38402d.mo3650a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSVPlaylistSessionEvent$lambda$15(OnDuplicatesDialogEvent onDuplicatesDialogEvent, BaseActivityFragment baseActivityFragment, View view) {
        onDuplicatesDialogEvent.f38402d.mo3650a(false);
        if (baseActivityFragment.isAddMusicMode()) {
            C9167f0 store = baseActivityFragment.getViewModelStore();
            C9165e0.c factory = baseActivityFragment.getDefaultViewModelProviderFactory();
            AbstractC23015a defaultViewModelCreationExtras = baseActivityFragment.getDefaultViewModelCreationExtras();
            C19981l.m26525g(store, "store");
            C19981l.m26525g(factory, "factory");
            C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PLSkipViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((PLSkipViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).setSkipEvent(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(BaseActivityFragment baseActivityFragment, Boolean bool) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && !C19981l.m26521c(bool, baseActivityFragment.getMainViewModel().isTopGradientVisible().getValue()))) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().isTopGradientVisible(), bool);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(BaseActivityFragment baseActivityFragment, Boolean bool) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && !C19981l.m26521c(bool, baseActivityFragment.getMainViewModel().isBottomGradientVisible().getValue()))) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().isBottomGradientVisible(), bool);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(BaseActivityFragment baseActivityFragment, Integer num) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && !C19981l.m26521c(num, baseActivityFragment.getMainViewModel().getMusicContentContainerGradientsBaseColor().getValue()))) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().getMusicContentContainerGradientsBaseColor(), num);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(BaseActivityFragment baseActivityFragment, Integer num) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && !C19981l.m26521c(num, baseActivityFragment.getMainViewModel().getMusicContentContainerTopGradientOverlayColor().getValue()))) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().getMusicContentContainerTopGradientOverlayColor(), num);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(BaseActivityFragment baseActivityFragment, Integer num) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && !C19981l.m26521c(num, baseActivityFragment.getMainViewModel().getMusicContentContainerBottomGradientOverlayColor().getValue()))) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().getMusicContentContainerBottomGradientOverlayColor(), num);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(BaseActivityFragment baseActivityFragment, C0326l0 c0326l0) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && !C19981l.m26521c(c0326l0, baseActivityFragment.getMainViewModel().getFloatingElementColorScheme().getValue()))) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().getFloatingElementColorScheme(), c0326l0);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(BaseActivityFragment baseActivityFragment, EnumC15621h enumC15621h) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) && enumC15621h != baseActivityFragment.getMainViewModel().getSystemBarAppearance().getValue())) {
            ExtensionsKt.m19318x(baseActivityFragment.getMainViewModel().getSystemBarAppearance(), enumC15621h);
        }
        return Unit.f64582a;
    }

    private final void parseInitialBundleArguments() {
        Bundle arguments = getArguments();
        if ((arguments != null ? arguments.getString("url") : null) != null) {
            Bundle arguments2 = getArguments();
            this.pageUrl = arguments2 != null ? arguments2.getString("url") : null;
        }
        Bundle arguments3 = getArguments();
        if ("*/lyrics/*".equals(arguments3 != null ? arguments3.getString("com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI") : null)) {
            Bundle arguments4 = getArguments();
            if ((arguments4 != null ? arguments4.getString("metrics_page_url") : null) != null) {
                Bundle arguments5 = getArguments();
                this.pageUrl = arguments5 != null ? arguments5.getString("metrics_page_url") : null;
                if (this.playOnLaunchObserver == null) {
                    final C9163d0 c9163d0M12306a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlayerActivityViewModel.class), new C11479v(), new C11480w(), new C11481x());
                    this.playOnLaunchObserver = new InterfaceC9141K<Runnable>() { // from class: com.apple.android.music.common.BaseActivityFragment.parseInitialBundleArguments.1
                        @Override // androidx.lifecycle.InterfaceC9141K
                        public void onChanged(Runnable playAction) {
                            if (playAction != null) {
                                BaseActivityFragment.parseInitialBundleArguments$lambda$0(c9163d0M12306a).getLivePlayAction().removeObserver(this);
                                playAction.run();
                                BaseActivityFragment.parseInitialBundleArguments$lambda$0(c9163d0M12306a).clearPlayAction();
                            }
                        }
                    };
                }
            }
        }
        Bundle arguments6 = getArguments();
        if ((arguments6 != null ? arguments6.getString("content_uri") : null) != null) {
            Bundle arguments7 = getArguments();
            this.openUrl = arguments7 != null ? arguments7.getString("content_uri") : null;
        } else {
            Bundle arguments8 = getArguments();
            if ((arguments8 != null ? arguments8.getString("original_url") : null) != null) {
                Bundle arguments9 = getArguments();
                this.openUrl = arguments9 != null ? arguments9.getString("original_url") : null;
            }
        }
        Bundle arguments10 = getArguments();
        boolean z10 = false;
        this.editPlaylistSessionTrackCount = arguments10 != null ? arguments10.getInt("intent_key_playlist_track_count", 0) : 0;
        Bundle arguments11 = getArguments();
        if (arguments11 != null && arguments11.getBoolean("intent_key_show_offline_banner", false)) {
            z10 = true;
        }
        this.showOfflineBanner = z10;
        setDisplayOfflineBanner(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerActivityViewModel parseInitialBundleArguments$lambda$0(InterfaceC8534k<? extends PlayerActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    private final void refreshFloatingElementsState() {
        FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
        Boolean value = getFloatingElementsViewModel().isTopGradientVisible().getValue();
        Boolean bool = Boolean.TRUE;
        floatingElementsViewModel.setTopGradientVisible(C19981l.m26521c(value, bool));
        getFloatingElementsViewModel().setBottomGradientVisible(C19981l.m26521c(getFloatingElementsViewModel().isBottomGradientVisible().getValue(), bool));
        FloatingElementsViewModel floatingElementsViewModel2 = getFloatingElementsViewModel();
        Integer value2 = getFloatingElementsViewModel().getContainerGradientsBaseColor().getValue();
        floatingElementsViewModel2.setContainerGradientsBaseColor(value2 != null ? value2.intValue() : requireContext().getColor(R.color.background_color));
        FloatingElementsViewModel floatingElementsViewModel3 = getFloatingElementsViewModel();
        Integer value3 = getFloatingElementsViewModel().getContainerTopGradientOverlayColor().getValue();
        floatingElementsViewModel3.setContainerTopGradientOverlayColor(value3 != null ? value3.intValue() : 0);
        FloatingElementsViewModel floatingElementsViewModel4 = getFloatingElementsViewModel();
        Integer value4 = getFloatingElementsViewModel().getContainerBottomGradientOverlayColor().getValue();
        floatingElementsViewModel4.setContainerBottomGradientOverlayColor(value4 != null ? value4.intValue() : 0);
        FloatingElementsViewModel floatingElementsViewModel5 = getFloatingElementsViewModel();
        C0326l0 value5 = getFloatingElementsViewModel().getFloatingElementColorScheme().getValue();
        if (value5 == null) {
            value5 = C0326l0.f1142c;
        }
        floatingElementsViewModel5.setFloatingElementColorScheme(value5);
        FloatingElementsViewModel floatingElementsViewModel6 = getFloatingElementsViewModel();
        EnumC15621h value6 = getFloatingElementsViewModel().getSystemBarAppearance().getValue();
        if (value6 == null) {
            value6 = EnumC15621h.AUTO;
        }
        floatingElementsViewModel6.setSystemBarAppearance(value6);
    }

    private final void registerFavoriteUpdateListener() {
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C11762H.a.m15985a(C0911a.m1575g(viewLifecycleOwner), new C5516B0(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerFavoriteUpdateListener$lambda$11(BaseActivityFragment baseActivityFragment, C11954v0 newEntityLikeState) {
        C19981l.m26525g(newEntityLikeState, "newEntityLikeState");
        if (!baseActivityFragment.isFragmentFinishing()) {
            baseActivityFragment.reloadFromFavoriteUpdateEvent(newEntityLikeState);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDisplayOfflineBanner$lambda$17(BaseActivityFragment baseActivityFragment, boolean z10) {
        baseActivityFragment.setAndNotifyActivityAttributeChange(47, Boolean.valueOf(z10));
        baseActivityFragment.writeAttribute(47, Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    private static final ActivityViewModel shouldAllowPreviewPlayForItem$lambda$18(InterfaceC8534k<? extends ActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    private final void startListeningAppEvents() {
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.notificationCenterJob = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11436M(null), 3);
    }

    public boolean adapterAllowsExternalRefresh() {
        return true;
    }

    public final void configureTooltipPointer(InterfaceC0392n interfaceC0392n, View view) {
        configureTooltipPointer$default(this, interfaceC0392n, view, null, null, 12, null);
    }

    public void dismissKeyboard() {
        if (isAdded()) {
            ActivityC9033t activity = getActivity();
            View currentFocus = activity != null ? activity.getCurrentFocus() : null;
            if (currentFocus != null) {
                ActivityC9033t activity2 = getActivity();
                Object systemService = activity2 != null ? activity2.getSystemService("input_method") : null;
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
            }
        }
    }

    @Override // p669h8.InterfaceC18885b
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return getActivity();
    }

    public final InterfaceC15614a getActivityLevelAttributesReaderInterface() {
        return this.activityLevelAttributesReaderInterface;
    }

    public final RecyclerView.AbstractC9405f<?> getAdapter() {
        RecyclerView recyclerView;
        if (getRecyclerView() == null || (recyclerView = getRecyclerView()) == null) {
            return null;
        }
        return recyclerView.getAdapter();
    }

    public final <T> T getAttribute(int attributeCode, Class<T> expectedValue) {
        C19981l.m26525g(expectedValue, "expectedValue");
        InterfaceC15615b interfaceC15615b = this.fragmentAttributesReaderWriterInterface;
        if (interfaceC15615b == null || interfaceC15615b == null) {
            return null;
        }
        return (T) interfaceC15615b.getAttributeValue(attributeCode, expectedValue);
    }

    public C11507I0.b getCallback() {
        return null;
    }

    public LibraryState getCurrentLibraryState() {
        ActivityC9033t activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return LibraryState.NORMAL;
        }
        LibraryState currentLibraryState = getCurrentLibraryState$lambda$16(C9009a0.m12306a(this, C19965G.f64588a.mo26494b(LibraryViewModel.class), new C11439c(), new C11440d(), new C11441e())).getCurrentLibraryState();
        return currentLibraryState == null ? LibraryState.NORMAL : currentLibraryState;
    }

    public final String getCurrentPlaybackId() {
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (String) interfaceC15614a.getAttributeValue(41, String.class);
        }
        return null;
    }

    public final Long getCurrentPlaybackPersistentId() {
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (Long) interfaceC15614a.getAttributeValue(39, Long.TYPE);
        }
        return null;
    }

    public final int getCurrentPlaybackState() {
        Integer num;
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a == null || (num = (Integer) interfaceC15614a.getAttributeValue(40, Integer.class)) == null) {
            num = 0;
        }
        return num.intValue();
    }

    public int getEditPlaylistSessionTrackCount() {
        return this.editPlaylistSessionTrackCount;
    }

    public final FloatingElementsViewModel getFloatingElementsViewModel() {
        return (FloatingElementsViewModel) this.floatingElementsViewModel.getValue();
    }

    public final LibraryViewModel getLibraryViewModel() {
        return (LibraryViewModel) this.libraryViewModel.getValue();
    }

    public final MainActivityViewModel getMainViewModel() {
        return (MainActivityViewModel) this.mainViewModel.getValue();
    }

    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public C3932d getF27290a() {
        if (getF50353g0()) {
            return this.impressionLogger;
        }
        return null;
    }

    public String getMetricPage() {
        if (getMetricPageType() == null && getMetricPageId() == null) {
            return null;
        }
        return C2495e.m3980a(getMetricPageType(), "_", getMetricPageId());
    }

    public String getMetricPageContext() {
        EnumC12179z enumC12179zFindContainingBottomTab = findContainingBottomTab();
        String strName = enumC12179zFindContainingBottomTab != null ? enumC12179zFindContainingBottomTab.name() : null;
        C15564i c15564i = C15564i.f52666a;
        if (strName == null) {
            return "";
        }
        switch (strName.hashCode()) {
            case -1853007448:
                return !strName.equals("SEARCH") ? "" : "Search";
            case 77184:
                return !strName.equals("NEW") ? "" : "New";
            case 2223327:
                return strName.equals("HOME") ? "Home" : "";
            case 77732827:
                return !strName.equals("RADIO") ? "" : "Radio";
            case 884191387:
                return !strName.equals("LIBRARY") ? "" : "Library";
            default:
                return "";
        }
    }

    public HashMap<String, Object> getMetricPageDetails() {
        if (getActivity() == null || !(getActivity() instanceof TopNavigationActivity)) {
            return null;
        }
        ActivityC9033t activity = getActivity();
        C19981l.m26523e(activity, "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity");
        return new HashMap<>();
    }

    public String getMetricPageId() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageSearchTerm() {
        return null;
    }

    public String getMetricPageType() {
        return null;
    }

    public String getMetricPageUrl() {
        String str = this.pageUrl;
        return str != null ? str : "";
    }

    public final InterfaceC15617d getObserveChangesFromPlayer() {
        return this.observeChangesFromPlayer;
    }

    public final boolean getOfflineBannerVisible() {
        InterfaceC15615b interfaceC15615b = this.fragmentAttributesReaderWriterInterface;
        if (interfaceC15615b == null) {
            return false;
        }
        return C19981l.m26521c(interfaceC15615b.getAttributeValue(47, Boolean.TYPE, Boolean.FALSE), Boolean.TRUE);
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public int getOptionsMenuLayout() {
        return 0;
    }

    public final Map<String, Object> getPageEventExtraFields() {
        return this.pageEventExtraFields;
    }

    /* JADX INFO: renamed from: getPageUrl, reason: from getter */
    public String getPath() {
        return this.pageUrl;
    }

    public final InterfaceC15614a getPlayerLevelAttributesReaderInterface() {
        return this.playerLevelAttributesReaderInterface;
    }

    public InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    public RecyclerView getRecyclerView() {
        return null;
    }

    public String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getRefUrl() {
        return null;
    }

    public final C12144l0 getScrollStateHolder() {
        return this.scrollStateHolder;
    }

    public final boolean getShowOfflineBanner() {
        return this.showOfflineBanner;
    }

    public List<C18884a> getTitleScrollListenerViewBundles() {
        return DEFAULT_TITLE_SCROLL_LIST;
    }

    public void initViewModels() {
        C19966H c19966h = C19965G.f64588a;
        C9163d0 c9163d0M12306a = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C11442f(), new C11443g(), new C11444h());
        this.notifyActivityOfChanges = initViewModels$lambda$8(c9163d0M12306a);
        this.activityLevelAttributesReaderInterface = initViewModels$lambda$8(c9163d0M12306a);
        C9163d0 c9163d0M12306a2 = C9009a0.m12306a(this, c19966h.mo26494b(PlayerActivityViewModel.class), new C11445i(), new C11446j(), new C11447k());
        this.playerLevelAttributesReaderInterface = initViewModels$lambda$9(c9163d0M12306a2);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(BaseActivityFragmentViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        BaseActivityFragmentViewModel baseActivityFragmentViewModel = (BaseActivityFragmentViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.fragmentAttributesReaderWriterInterface = baseActivityFragmentViewModel;
        ComponentCallbacksC9028o owner = getParentFragment();
        if (owner instanceof BaseActivityFragment) {
            C19981l.m26525g(owner, "owner");
            C9167f0 store2 = owner.getViewModelStore();
            C9165e0.c factory2 = owner.getDefaultViewModelProviderFactory();
            AbstractC23015a defaultViewModelCreationExtras2 = owner.getDefaultViewModelCreationExtras();
            C19981l.m26525g(store2, "store");
            C19981l.m26525g(factory2, "factory");
            C23411d c23411dM480b2 = C0230b.m480b(defaultViewModelCreationExtras2, "defaultCreationExtras", store2, factory2, defaultViewModelCreationExtras2);
            InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(BaseActivityFragmentViewModel.class);
            String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
            if (strMo26514h2 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.parentFragmentAttributesReaderWriterInterface = (InterfaceC15615b) c23411dM480b2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        }
        this.observeChangesFromActivity = baseActivityFragmentViewModel;
        this.observeChangesFromPlayer = initViewModels$lambda$9(c9163d0M12306a2);
    }

    public final void initializeToolbarCollapseViewVisible(C19913a isToolbarCollapseViewVisible) {
        setAndNotifyActivityAttributeChange(29, isToolbarCollapseViewVisible);
        writeAttribute(29, isToolbarCollapseViewVisible);
    }

    public void invalidateOptionsMenu() {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            interfaceC15616c.notifyEvent(22);
        }
    }

    public final void invalidateSocialProfile() {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            interfaceC15616c.notifyEvent(72);
        }
    }

    public boolean isAddMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    public boolean isAddMusicToPlaylistMode() {
        return isAddMusicMode();
    }

    public final boolean isAutoPlay() {
        InterfaceC15614a interfaceC15614a = this.playerLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return C19981l.m26521c(interfaceC15614a.getAttributeValue(30, Boolean.TYPE), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isCurrentNavigationDestination() {
        return isAdded() && getParentFragmentManager().f31362y == this;
    }

    public boolean isDownloadedMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF50353g0() {
        return true;
    }

    public boolean isMetricImpressionEnabled() {
        return false;
    }

    /* JADX INFO: renamed from: isPageReadyForMetric, reason: from getter */
    public boolean getF27291b() {
        return this.isPageReadyForMetric;
    }

    public boolean isProcessEditPlEvents() {
        return isAddMusicMode();
    }

    public boolean logPageEvent(String pageUrl) {
        return false;
    }

    /* JADX INFO: renamed from: notifyActivityOfChanges, reason: from getter */
    public final InterfaceC15616c getNotifyActivityOfChanges() {
        return this.notifyActivityOfChanges;
    }

    public final void notifyActivityOfEvent(int code) {
        notifyActivityOfEvent(code, null);
    }

    public final void notifyActivityStickyEvent(int code, Object payload) {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            interfaceC15616c.notifyStickyEvent(code, payload);
        }
    }

    public final void notifyStickyEvent(int code) {
        notifyActivityStickyEvent(code, null);
    }

    public void observeChangesForNavigationFragment() {
        startListeningAppEvents();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d != null) {
            interfaceC15617d.observeEvent(1, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.scrollToTop();
                }
            });
        }
        InterfaceC15617d interfaceC15617d2 = this.observeChangesFromActivity;
        if (interfaceC15617d2 != null) {
            interfaceC15617d2.observeEvent(2, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.2
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.onSignInSuccessful();
                }
            });
        }
        InterfaceC15617d interfaceC15617d3 = this.observeChangesFromActivity;
        if (interfaceC15617d3 != null) {
            interfaceC15617d3.observeEvent(3, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.3
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    String unused = BaseActivityFragment.TAG;
                    BaseActivityFragment.this.onSignInCancelled();
                }
            });
        }
        InterfaceC15617d interfaceC15617d4 = this.observeChangesFromActivity;
        if (interfaceC15617d4 != null) {
            interfaceC15617d4.observeEvent(4, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.4
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.onNewIntent((Intent) payload);
                }
            });
        }
        InterfaceC15617d interfaceC15617d5 = this.observeChangesFromActivity;
        if (interfaceC15617d5 != null) {
            interfaceC15617d5.observeEvent(8, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.5
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.refreshViews();
                }
            });
        }
        InterfaceC15617d interfaceC15617d6 = this.observeChangesFromActivity;
        if (interfaceC15617d6 != null) {
            interfaceC15617d6.observeEvent(83, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.6
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.reloadViews();
                }
            });
        }
        InterfaceC15617d interfaceC15617d7 = this.observeChangesFromActivity;
        if (interfaceC15617d7 != null) {
            interfaceC15617d7.observeEvent(10, new BasePropertiesChangeViewModelObserver<C2315b>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.7
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(C2315b payload) {
                    C19981l.m26525g(payload, "payload");
                    BaseActivityFragment.this.onSubscriptionStatusUpdateEvent(payload);
                }
            });
        }
        InterfaceC15617d interfaceC15617d8 = this.observeChangesFromActivity;
        if (interfaceC15617d8 != null) {
            interfaceC15617d8.observeEvent(7, new BasePropertiesChangeViewModelObserver<StoreFrontUpdateEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.8
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(StoreFrontUpdateEvent payload) {
                    BaseActivityFragment.this.onStoreFrontUpdateEvent(payload);
                }
            });
        }
        InterfaceC15617d interfaceC15617d9 = this.observeChangesFromActivity;
        if (interfaceC15617d9 != null) {
            interfaceC15617d9.observeEvent(11, new BasePropertiesChangeViewModelObserver<C2806x>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.9
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(C2806x payload) {
                    C19981l.m26525g(payload, "payload");
                    BaseActivityFragment.this.onBrowserConnected(payload);
                }
            });
        }
        InterfaceC15617d interfaceC15617d10 = this.observeChangesFromActivity;
        if (interfaceC15617d10 != null) {
            interfaceC15617d10.observeEvent(46, new BasePropertiesChangeViewModelObserver<NoNetworkEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.10
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(NoNetworkEvent event) {
                    BaseActivityFragment.this.onNetworkConnectionStateChangeEvent();
                }
            });
        }
        InterfaceC15617d interfaceC15617d11 = this.observeChangesFromActivity;
        if (interfaceC15617d11 != null) {
            interfaceC15617d11.observeEvent(65, new BasePropertiesChangeViewModelObserver<ConnectedToCellularEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.11
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(ConnectedToCellularEvent event) {
                    BaseActivityFragment.this.onNetworkConnectionStateChangeEvent();
                }
            });
        }
        InterfaceC15617d interfaceC15617d12 = this.observeChangesFromActivity;
        if (interfaceC15617d12 != null) {
            interfaceC15617d12.observeEvent(66, new BasePropertiesChangeViewModelObserver<ConnectedToWifiEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.12
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(ConnectedToWifiEvent e10) {
                    BaseActivityFragment.this.onNetworkConnectionStateChangeEvent();
                }
            });
        }
        InterfaceC15617d interfaceC15617d13 = this.observeChangesFromActivity;
        if (interfaceC15617d13 != null) {
            interfaceC15617d13.observeEvent(74, new BasePropertiesChangeViewModelObserver<RecentlyPlayedUpdateEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.13
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(RecentlyPlayedUpdateEvent payload) {
                    BaseActivityFragment.this.updatePlaybackTrack(null, 0L);
                }
            });
        }
        InterfaceC15617d interfaceC15617d14 = this.observeChangesFromActivity;
        if (interfaceC15617d14 != null) {
            interfaceC15617d14.observeEvent(64, new BasePropertiesChangeViewModelObserver<BookKeeperUpdateEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.14
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(BookKeeperUpdateEvent event) {
                    BaseActivityFragment.this.onBookKeeperUpdateEvent(event);
                }
            });
        }
        InterfaceC15617d interfaceC15617d15 = this.observeChangesFromPlayer;
        if (interfaceC15617d15 == null) {
            return;
        }
        interfaceC15617d15.observeAttribute(39, new BasePropertiesChangeViewModelObserver<Long>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.15
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Long payload) {
                InterfaceC15614a playerLevelAttributesReaderInterface = BaseActivityFragment.this.getPlayerLevelAttributesReaderInterface();
                BaseActivityFragment.this.updatePlaybackTrack(playerLevelAttributesReaderInterface != null ? (String) playerLevelAttributesReaderInterface.getAttributeValue(41, String.class) : null, payload != null ? payload.longValue() : -1L);
            }
        });
        InterfaceC15617d interfaceC15617d16 = this.observeChangesFromPlayer;
        if (interfaceC15617d16 != null) {
            interfaceC15617d16.observeAttribute(40, new BasePropertiesChangeViewModelObserver<Integer>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.16
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public /* bridge */ /* synthetic */ void onUpdate(Integer num) {
                    onUpdate(num.intValue());
                }

                public void onUpdate(int payload) {
                    BaseActivityFragment.this.updatePlaybackState(payload);
                }
            });
        }
        InterfaceC15617d interfaceC15617d17 = this.observeChangesFromPlayer;
        if (interfaceC15617d17 != null) {
            interfaceC15617d17.observeAttribute(41, new BasePropertiesChangeViewModelObserver<String>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.17
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(String payload) {
                    InterfaceC15614a playerLevelAttributesReaderInterface = BaseActivityFragment.this.getPlayerLevelAttributesReaderInterface();
                    Long l = playerLevelAttributesReaderInterface != null ? (Long) playerLevelAttributesReaderInterface.getAttributeValue(39, Long.class) : null;
                    BaseActivityFragment baseActivityFragment = BaseActivityFragment.this;
                    C19981l.m26523e(l, "null cannot be cast to non-null type kotlin.Long");
                    baseActivityFragment.updatePlaybackTrack(payload, l.longValue());
                }
            });
        }
        observeChangesForNavigationFragment$lambda$12(C9009a0.m12306a(this, C19965G.f64588a.mo26494b(com.apple.android.music.library.model.LibraryViewModel.class), new C11448l(), new C11449m(), new C11450n())).getPlaylistSessionEventMutableLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.common.d
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                this.f42612a.handleEditSessionEvent((C10512f) obj);
            }
        });
        InterfaceC15617d interfaceC15617d18 = this.observeChangesFromActivity;
        if (interfaceC15617d18 != null) {
            interfaceC15617d18.observeEvent(58, new BasePropertiesChangeViewModelObserver<C10512f>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.19
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(C10512f payload) {
                    BaseActivityFragment.this.handleEditSessionEvent(payload);
                }
            });
        }
        InterfaceC15617d interfaceC15617d19 = this.observeChangesFromActivity;
        if (interfaceC15617d19 != null) {
            interfaceC15617d19.observeAttribute(45, new BasePropertiesChangeViewModelObserver<Boolean>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.20
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Boolean newExplicitSetting) {
                    BaseActivityFragment owner = BaseActivityFragment.this;
                    C19981l.m26525g(owner, "owner");
                    C9167f0 store = owner.getViewModelStore();
                    C9165e0.c factory = owner.getDefaultViewModelProviderFactory();
                    AbstractC23015a defaultViewModelCreationExtras = owner.getDefaultViewModelCreationExtras();
                    C19981l.m26525g(store, "store");
                    C19981l.m26525g(factory, "factory");
                    C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
                    InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ExplicitSettingViewModel.class);
                    String strMo26514h = interfaceC23815dM27454k.mo26514h();
                    if (strMo26514h == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    ExplicitSettingViewModel explicitSettingViewModel = (ExplicitSettingViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
                    boolean zM25731c = C19404U.m25731c();
                    if (explicitSettingViewModel.getCurrentExplicitSettingUsed() == null || !C19981l.m26521c(explicitSettingViewModel.getCurrentExplicitSettingUsed(), Boolean.valueOf(zM25731c))) {
                        String unused = BaseActivityFragment.TAG;
                        explicitSettingViewModel.getCurrentExplicitSettingUsed();
                        explicitSettingViewModel.setCurrentExplicitSettingUsed(zM25731c);
                        BaseActivityFragment.this.refreshViews();
                    }
                }
            });
        }
    }

    public void onAddToLibraryFailedMLEvent(AddToLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    public void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public boolean onBackPressed() {
        if (isFragmentFinishing() || getChildFragmentManager().m12166Q() || getChildFragmentManager().m12160H() == 0) {
            return false;
        }
        getChildFragmentManager().m12169T();
        return true;
    }

    public void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundle;
        super.onCreate(savedInstanceState);
        getFloatingElementsViewModel().setContainerGradientsBaseColor(getFloatingElementsViewModel().getDefaultGradientBaseColor());
        this.mPlayerExpandedSubscriber = new C11451o();
        this.mPlayerCollapsedSubscriber = new C11471p();
        this.mPlayerSlideSubscriber = new C11473q();
        initViewModels();
        parseInitialBundleArguments();
        this.storeHelper = new C15502J0();
        C12144l0 c12144l0 = new C12144l0();
        c12144l0.f43816a = new HashSet();
        c12144l0.f43817b = new HashMap();
        c12144l0.f43818c = new Bundle();
        if (savedInstanceState != null && (bundle = savedInstanceState.getBundle("scroll_state_bundle")) != null) {
            for (String str : bundle.keySet()) {
                c12144l0.f43817b.put(str, bundle.getParcelable(str));
            }
        }
        this.scrollStateHolder = c12144l0;
        this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        C19981l.m26525g(menu, "menu");
        C19981l.m26525g(inflater, "inflater");
        menu.clear();
        if (getOptionsMenuLayout() != 0) {
            inflater.inflate(getOptionsMenuLayout(), menu);
        }
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C18214y c18214yMo12349m0;
        Bundle bundle;
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        C20390b.m26863b().m26871j(0, this.mPlayerExpandedSubscriber, false);
        C20390b.m26863b().m26871j(0, this.mPlayerCollapsedSubscriber, false);
        C20390b.m26863b().m26871j(0, this.mPlayerSlideSubscriber, false);
        if (this.playOnLaunchObserver != null) {
            AbstractC9138H<Runnable> livePlayAction = onCreateView$lambda$10(C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlayerActivityViewModel.class), new C11474r(), new C11475s(), new C11477t())).getLivePlayAction();
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            InterfaceC9141K<Runnable> interfaceC9141K = this.playOnLaunchObserver;
            C19981l.m26522d(interfaceC9141K);
            livePlayAction.observe(viewLifecycleOwner, interfaceC9141K);
        }
        if (getOptionsMenuLayout() != 0) {
            setHasOptionsMenu(true);
        }
        C12144l0 c12144l0 = this.scrollStateHolder;
        if (c12144l0 != null && (bundle = c12144l0.f43818c) != null) {
            for (String str : bundle.keySet()) {
                c12144l0.f43817b.put(str, bundle.getParcelable(str));
            }
        }
        C11478u c11478u = new C11478u();
        ActivityC9033t activity = getActivity();
        if (activity != null && (c18214yMo12349m0 = activity.mo12349m0()) != null) {
            InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c18214yMo12349m0.m24231a(viewLifecycleOwner2, c11478u);
        }
        registerFavoriteUpdateListener();
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroy() {
        this.observeChangesFromActivity = null;
        this.fragmentAttributesReaderWriterInterface = null;
        this.activityLevelAttributesReaderInterface = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC4124r0 interfaceC4124r0 = this.notificationCenterJob;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "fragment view destroyed");
        }
        this.notificationCenterJob = null;
        if (this.mPlayerExpandedSubscriber != null) {
            C20390b.m26863b().m26873l(this.mPlayerExpandedSubscriber);
        }
        if (this.mPlayerCollapsedSubscriber != null) {
            C20390b.m26863b().m26873l(this.mPlayerCollapsedSubscriber);
        }
        if (this.mPlayerSlideSubscriber != null) {
            C20390b.m26863b().m26873l(this.mPlayerSlideSubscriber);
        }
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d != null && interfaceC15617d != null) {
            interfaceC15617d.clearAllObservers(this);
        }
        C12144l0 c12144l0 = this.scrollStateHolder;
        if (c12144l0 == null || c12144l0 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        c12144l0.f43818c = bundle;
        c12144l0.m16197b(bundle);
    }

    public void onFragmentChange(boolean isHiddenStateChange) {
        if (getParentFragment() == null || (getParentFragment() instanceof NavHostFragment)) {
            onFragmentChange(this.fragmentAttributesReaderWriterInterface, getCallback(), isHiddenStateChange);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden || !isVisible()) {
            return;
        }
        refreshFloatingElementsState();
    }

    public void onNetworkConnectionStateChangeEvent() {
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(BaseViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((BaseViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).updateNetworkConnectionStatus();
        View view = this.errorPage;
        if (view == null || !C19981l.m26521c(view.getTag(), "NETWORK_ERROR_TAG")) {
            refreshViews();
        } else {
            reload();
        }
    }

    public void onPageContentReady(String pageUrl) {
        this.pageUrl = pageUrl;
        C13332c.m16938i(this, this.pageEventExtraFields);
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c == null || interfaceC15616c == null) {
            return;
        }
        interfaceC15616c.notifyEvent(6);
    }

    public void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    public void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    public void onRemoveItemFromPlaylistSuccessMLEvent(RemoveFromPlaylistSuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    public void onRemoveOfflineAvailableFailedMLEvent(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onResume() {
        super.onResume();
        if (isHidden() || !isVisible()) {
            return;
        }
        refreshFloatingElementsState();
    }

    public void onSVPlaylistSessionEvent(C10512f svPlaylistSessionEvent) {
        String string;
        C19981l.m26525g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        if (svPlaylistSessionEvent.f38408a == C10512f.a.DUPLICATES_DIALOG) {
            final OnDuplicatesDialogEvent onDuplicatesDialogEvent = (OnDuplicatesDialogEvent) svPlaylistSessionEvent;
            if (onDuplicatesDialogEvent.f38401c == 1) {
                string = getString(R.string.duplicates_message_one_of_one_dupe);
            } else {
                string = onDuplicatesDialogEvent.f38400b == 1 ? getString(R.string.duplicates_message_one_of_many_dupe) : getString(R.string.duplicates_message_many_of_many_dupe);
            }
            C19981l.m26522d(string);
            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C11378b.d(getString(R.string.button_add_again), new ViewOnClickListenerC1673a(onDuplicatesDialogEvent, 1)));
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.button_skip), new View.OnClickListener() { // from class: com.apple.android.music.common.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseActivityFragment.onSVPlaylistSessionEvent$lambda$15(onDuplicatesDialogEvent, this, view);
                }
            }));
            cVarM3638d.f41406a = null;
            cVarM3638d.f41407b = string;
            cVarM3638d.f41408c = arrayList;
            cVarM3638d.f41409d = false;
            showCommonDialog(cVarM3638d);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        C12144l0 c12144l0 = this.scrollStateHolder;
        if (c12144l0 == null || c12144l0 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        c12144l0.m16197b(bundle);
        outState.putBundle("scroll_state_bundle", bundle);
    }

    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        if (getF50353g0()) {
            C3932d metricImpressionLogger = getF27290a();
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            if (metricImpressionLogger == null) {
                return;
            }
            ArrayList arrayListMo6033f = metricImpressionLogger.mo6033f();
            if (arrayListMo6033f.isEmpty()) {
                return;
            }
            C3938j.m6044c().m6046d(new ImpressionEvent(this, arrayListMo6033f));
        }
    }

    public void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
    }

    public void onTitleViewScrolled(int targetViewId, float percentage) {
        C11507I0.b bVar = this.titleScrollCallback;
        if (bVar == null || bVar == null) {
            return;
        }
        bVar.onTitleViewScrolled(targetViewId, percentage);
    }

    public void onUndoRemoveFromLibraryEvent(UndoRemoveFromLibraryEvent event) {
        C19981l.m26525g(event, "event");
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeChangesForNavigationFragment();
        getFloatingElementsViewModel().isTopGradientVisible().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C1335r(this, 6)));
        getFloatingElementsViewModel().isBottomGradientVisible().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C4214g1(this, 5)));
        getFloatingElementsViewModel().getContainerGradientsBaseColor().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C5775L(this, 4)));
        getFloatingElementsViewModel().getContainerTopGradientOverlayColor().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C0095a(this, 7)));
        getFloatingElementsViewModel().getContainerBottomGradientOverlayColor().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C5546M0(this, 7)));
        getFloatingElementsViewModel().getFloatingElementColorScheme().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C4347D(this, 4)));
        getFloatingElementsViewModel().getSystemBarAppearance().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new C6630N(this, 3)));
    }

    public final void popFragmentsInAddToPlaylist(Context context, int count) {
        for (int i10 = 0; i10 < count; i10++) {
            C0953M.m1666g(this).m6721f();
        }
    }

    public final void popUntilAddMusicFragment() {
        C0953M.m1666g(this).m6722g(R.id.action_add_music, false);
    }

    public void postAndNotifyActivityAttributeChange(int code, Object payload) {
        InterfaceC15616c interfaceC15616c;
        C19981l.m26525g(payload, "payload");
        if (shouldNotify() && (interfaceC15616c = this.notifyActivityOfChanges) != null) {
            interfaceC15616c.setAndPostAttributeChange(code, payload);
        }
    }

    @InterfaceC8527d
    public final void pushPlayActivityFeatureName(String featureName) {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("playActivityFeatureName")) {
            return;
        }
        arguments.getString("playActivityFeatureName");
    }

    public void refreshViews() {
        RecyclerView.AbstractC9405f<?> adapter;
        if (getAdapter() == null || !adapterAllowsExternalRefresh() || (adapter = getAdapter()) == null) {
            return;
        }
        adapter.m13533g();
    }

    public void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
    }

    public void reloadViews() {
        RecyclerView.AbstractC9405f<?> adapter;
        if (getAdapter() == null || !adapterAllowsExternalRefresh() || (adapter = getAdapter()) == null) {
            return;
        }
        adapter.m13533g();
    }

    public final void setActivityLevelAttributesReaderInterface(InterfaceC15614a interfaceC15614a) {
        this.activityLevelAttributesReaderInterface = interfaceC15614a;
    }

    public final void setAddMusicMode(boolean isPlaylistAddToMusicMode) {
        notifyActivityOfEvent(69, Boolean.valueOf(isPlaylistAddToMusicMode));
    }

    public void setAndNotifyActivityAttributeChange(int code, Object payload) {
        InterfaceC15616c interfaceC15616c;
        if (shouldNotify() && (interfaceC15616c = this.notifyActivityOfChanges) != null) {
            interfaceC15616c.setAndNotifyAttributeChange(code, payload);
        }
    }

    public final void setDisplayOfflineBanner(final boolean offlineBannerDisplay) {
        final InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.common.e
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return BaseActivityFragment.setDisplayOfflineBanner$lambda$17(this.f42614a, offlineBannerDisplay);
            }
        };
        if (getViewLifecycleOwnerLiveData().getValue() != null) {
            interfaceC21222a.invoke();
        } else {
            getViewLifecycleOwnerLiveData().observe(this, new InterfaceC9141K<InterfaceC9131C>() { // from class: com.apple.android.music.common.BaseActivityFragment.setDisplayOfflineBanner.1
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(InterfaceC9131C value) {
                    C19981l.m26525g(value, "value");
                    BaseActivityFragment.this.getViewLifecycleOwnerLiveData().removeObserver(this);
                    interfaceC21222a.invoke();
                }
            });
        }
    }

    public final void setDownloadedMusicMode(boolean downloadedMusicMode) {
        notifyActivityOfEvent(70, Boolean.valueOf(downloadedMusicMode));
    }

    public final void setEditSessionBannerText() {
        if (getPlaylistSession() != null) {
            InterfaceC2854a playlistSession = getPlaylistSession();
            setAndNotifyActivityAttributeChange(46, playlistSession != null ? Integer.valueOf(playlistSession.mo3701z().m5103a()) : null);
            InterfaceC2854a playlistSession2 = getPlaylistSession();
            writeAttribute(46, playlistSession2 != null ? Integer.valueOf(playlistSession2.mo3701z().m5103a()) : null);
        }
    }

    public void setIsShowLibrarySectionEditMode(boolean editMode) {
        notifyActivityOfEvent(71, Boolean.valueOf(editMode));
    }

    public final void setObserveChangesFromPlayer(InterfaceC15617d interfaceC15617d) {
        this.observeChangesFromPlayer = interfaceC15617d;
    }

    public final void setPageEventExtraFields(Map<String, ? extends Object> map) {
        this.pageEventExtraFields = map;
    }

    public void setPageReadyForMetric(boolean isReady) {
        this.isPageReadyForMetric = isReady;
    }

    public final void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    @InterfaceC8527d
    public final void setPlayActivityFeatureName(String featureName) {
        C19981l.m26525g(featureName, "featureName");
    }

    public final void setPlayerLevelAttributesReaderInterface(InterfaceC15614a interfaceC15614a) {
        this.playerLevelAttributesReaderInterface = interfaceC15614a;
    }

    public final void setShowOfflineBanner(boolean z10) {
        this.showOfflineBanner = z10;
    }

    public final void setTitleScrollCallback(C11507I0.b callback) {
        this.titleScrollCallback = callback;
    }

    public final void setToolbarCollapseViewVisible(boolean isToolbarCollapseViewVisible) {
        setAndNotifyActivityAttributeChange(28, Boolean.valueOf(isToolbarCollapseViewVisible));
        writeAttribute(28, Boolean.valueOf(isToolbarCollapseViewVisible));
    }

    public final boolean shouldAllowPreviewPlayForItem(MediaEntity item) {
        if (item != null) {
            if (!canLoadContent()) {
                item.getTitle();
                item.getId();
                C18715d c18715dM24829d = C18715d.m24829d();
                Context context = getContext();
                c18715dM24829d.getClass();
                C18715d.m24834i(context);
                return false;
            }
            if (!item.isExplicit() || C19404U.m25731c()) {
                return true;
            }
            item.getTitle();
            item.getId();
            ActivityC9033t activity = getActivity();
            if (activity != null && !activity.isFinishing()) {
                shouldAllowPreviewPlayForItem$lambda$18(C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ActivityViewModel.class), new C11482y(), new C11483z(), new C11424A())).notifyEvent(14, Boolean.TRUE);
            }
        }
        return false;
    }

    public boolean shouldNotify() {
        if (getActivity() == null || !(getActivity() instanceof TopNavigationActivity)) {
            return false;
        }
        ActivityC9033t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if ((topNavigationActivity != null ? topNavigationActivity.mo15793Z0() : null) != this) {
            ActivityC9033t activity2 = getActivity();
            TopNavigationActivity topNavigationActivity2 = activity2 instanceof TopNavigationActivity ? (TopNavigationActivity) activity2 : null;
            if ((topNavigationActivity2 != null ? topNavigationActivity2.mo15792Y0() : null) != this) {
                return false;
            }
        }
        Bundle arguments = getArguments();
        return arguments == null || !DialogHostFragmentKt.m15260c(arguments);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public void showCommonDialog(C11378b.c builder) {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            interfaceC15616c.notifyEvent(17, builder);
        }
    }

    public final void showContextualUpsell(MediaEntity entity) {
        CommerceUIPageEventPayload commerceUIPageEventPayload = new CommerceUIPageEventPayload();
        commerceUIPageEventPayload.f52936a = "contextualUpsell";
        commerceUIPageEventPayload.f52937b = null;
        commerceUIPageEventPayload.f52938c = null;
        commerceUIPageEventPayload.f52939d = entity;
        notifyActivityOfEvent(15, commerceUIPageEventPayload);
    }

    public final void showUpsell() {
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    public final void startActivityOrFragment(Intent intent, int resultCode) {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            C19914b c19914b = new C19914b();
            c19914b.f64432a = resultCode;
            c19914b.f64433b = intent;
            interfaceC15616c.notifyEvent(52, c19914b);
        }
    }

    public void updateItemAt(int position, CollectionItemView item) {
        Objects.toString(item);
        if (item instanceof C3675t) {
            Objects.toString(((C3675t) item).f12521a.getProfileImage());
        }
    }

    public void updateLikedState(ItemLoveSuccessMLEvent event) {
        C19981l.m26525g(event, "event");
    }

    public boolean useWidescreenLayout() {
        return getResources().getBoolean(R.bool.is_tablet);
    }

    /* JADX INFO: renamed from: v0 */
    public void m15755v0() {
        isDownloadedMusicMode();
    }

    public final void writeAttribute(int attributeCode, Object payload) {
        InterfaceC15615b interfaceC15615b = this.fragmentAttributesReaderWriterInterface;
        if (interfaceC15615b == null || interfaceC15615b == null) {
            return;
        }
        interfaceC15615b.setAttributeValue(attributeCode, payload);
    }

    public final void configureTooltipPointer(InterfaceC0392n interfaceC0392n, View view, View view2) {
        configureTooltipPointer$default(this, interfaceC0392n, view, view2, null, 8, null);
    }

    public final void notifyActivityOfEvent(int code, Object payload) {
        InterfaceC15616c interfaceC15616c = this.notifyActivityOfChanges;
        if (interfaceC15616c != null) {
            interfaceC15616c.notifyEvent(code, payload);
        }
    }

    public final void configureTooltipPointer(InterfaceC0392n tooltipShape, View tooltipRootView, View anchorView, InterfaceC20458A anchorCoordinates) {
        float f10;
        float fMo26997a;
        if (tooltipShape == null || tooltipRootView == null) {
            return;
        }
        if (anchorView == null && anchorCoordinates == null) {
            return;
        }
        C0384f c0384f = tooltipShape.getShapeAppearanceModel().f1341i;
        C19981l.m26524f(c0384f, "getTopEdge(...)");
        boolean z10 = c0384f instanceof C7048a;
        if (z10) {
            f10 = ((C7048a) c0384f).f23817b;
        } else {
            f10 = c0384f instanceof C14080b ? ((C14080b) c0384f).f48987a : 0.0f;
        }
        if (f10 < 0.0f) {
            if (anchorView != null) {
                int[] iArr = new int[2];
                anchorView.getLocationOnScreen(iArr);
                fMo26997a = (((anchorView.getWidth() - anchorView.getPaddingStart()) - anchorView.getPaddingEnd()) / 2.0f) + iArr[0] + anchorView.getPaddingLeft();
            } else if (anchorCoordinates == null) {
                return;
            } else {
                fMo26997a = (((int) (anchorCoordinates.mo26997a() >> 32)) / 2.0f) + Float.intBitsToFloat((int) (anchorCoordinates.mo27004y(0L) >> 32));
            }
            float fMo650a = tooltipShape.getShapeAppearanceModel().f1337e.mo650a(new RectF());
            int paddingLeft = tooltipRootView.getPaddingLeft();
            int[] iArr2 = new int[2];
            tooltipRootView.getLocationOnScreen(iArr2);
            float f11 = ((fMo26997a - fMo650a) - paddingLeft) - iArr2[0];
            if (z10) {
                ((C7048a) c0384f).f23817b = f11;
            } else if (c0384f instanceof C14080b) {
                ((C14080b) c0384f).f48987a = f11;
            }
            tooltipShape.setShapeAppearanceModel(tooltipShape.getShapeAppearanceModel());
        }
    }

    public final <T> T getAttribute(int attributeCode, Class<T> expectedValue, T defaultValue) {
        InterfaceC15615b interfaceC15615b = this.fragmentAttributesReaderWriterInterface;
        if (interfaceC15615b != null) {
            return (T) interfaceC15615b.getAttributeValue(attributeCode, expectedValue, defaultValue);
        }
        return null;
    }

    public void onFragmentChange(InterfaceC15614a fragmentAttributesReaderWriterInterface, C11507I0.b callback, boolean isHiddenStateChange) {
        if (fragmentAttributesReaderWriterInterface == null) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        Object attributeValue = fragmentAttributesReaderWriterInterface.getAttributeValue(28, Boolean.class, bool);
        C19981l.m26523e(attributeValue, "null cannot be cast to non-null type kotlin.Boolean");
        setToolbarCollapseViewVisible(((Boolean) attributeValue).booleanValue());
        Object attributeValue2 = fragmentAttributesReaderWriterInterface.getAttributeValue(47, Boolean.class, bool);
        C19981l.m26524f(attributeValue2, "getAttributeValue(...)");
        setDisplayOfflineBanner(((Boolean) attributeValue2).booleanValue());
        C19913a c19913a = (C19913a) fragmentAttributesReaderWriterInterface.getAttributeValue(29, C19913a.class, getDefaultConfigCollapsingToolbarPayload());
        c19913a.f64430f = C19412Y.m25738f();
        initializeToolbarCollapseViewVisible(c19913a);
        if (isHiddenStateChange) {
            C13332c.m16938i(this, null);
        }
    }

    public void autoPlayContent() {
    }

    public void onBottomSheetCollapsed() {
    }

    public void onBottomSheetExpanded() {
    }

    public void onSignInCancelled() {
    }

    public void onSignInSuccessful() {
    }

    public void onSupportNavigateUp() {
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public void scrollToTop() {
    }

    public void onBookKeeperUpdateEvent(BookKeeperUpdateEvent e10) {
    }

    public void onBottomSheetSlide(float slideOffset) {
    }

    public void onFragmentHidden(boolean isHidden) {
    }

    public void onNewIntent(Intent newIntent) {
    }

    public void onStoreFrontUpdateEvent(StoreFrontUpdateEvent event) {
    }

    public void updatePlaybackState(int newPlaybackState) {
    }

    public void updatePlaybackTrack(String storeId, long persistentId) {
    }
}

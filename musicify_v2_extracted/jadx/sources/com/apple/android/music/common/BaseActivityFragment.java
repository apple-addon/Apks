package com.apple.android.music.common;

import Gf.ViewOnClickListenerC1148a;
import J3.C1334e;
import J4.C1483x;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import O.g1;
import Qj.InterfaceC1833h;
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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.events.StoreFrontUpdateEvent;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.fragment.NavHostContainerFragment;
import com.apple.android.music.common.views.C3551l0;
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
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent;
import com.apple.android.music.profiles.C4010b;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000 ô\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002õ\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0014¢\u0006\u0004\b!\u0010\bJ#\u0010$\u001a\u00020\u00112\b\b\u0001\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\b$\u0010%J5\u0010)\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010&*\u0004\u0018\u00010\u00032\b\b\u0001\u0010\"\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'H\u0004¢\u0006\u0004\b)\u0010*J=\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010&2\b\b\u0001\u0010\"\u001a\u00020\f2\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010'2\b\u0010+\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b)\u0010,J-\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u0010\bJ\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u0010\bJ\u000f\u00105\u001a\u00020\u0011H\u0015¢\u0006\u0004\b5\u0010\bJ\u000f\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u0010 J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\bJ\u0017\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010\bJ\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00112\u0006\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00112\u0006\u0010B\u001a\u00020EH\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010B\u001a\u00020HH\u0014¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00112\u0006\u0010>\u001a\u00020KH\u0014¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00112\u0006\u0010>\u001a\u00020NH\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010>\u001a\u00020QH\u0014¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010>\u001a\u00020TH\u0014¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010>\u001a\u00020WH\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0011H\u0014¢\u0006\u0004\bZ\u0010\bJ\u000f\u0010[\u001a\u00020\u0011H\u0014¢\u0006\u0004\b[\u0010\bJ\u000f\u0010\\\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\\\u0010\bJ\u0017\u0010_\u001a\u00020\u00112\u0006\u0010^\u001a\u00020]H\u0014¢\u0006\u0004\b_\u0010`J!\u0010b\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0003H\u0014¢\u0006\u0004\bb\u0010%J#\u0010c\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\bc\u0010%J\u0017\u0010d\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f¢\u0006\u0004\bd\u0010eJ#\u0010d\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\bd\u0010%J\u0019\u0010f\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\fH\u0004¢\u0006\u0004\bf\u0010eJ#\u0010g\u001a\u00020\u00112\b\b\u0001\u0010a\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0004¢\u0006\u0004\bg\u0010%J\u000f\u0010h\u001a\u00020\u0019H\u0014¢\u0006\u0004\bh\u0010 J\u0017\u0010k\u001a\u00020\u00112\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bk\u0010lJ\u0015\u0010n\u001a\u00020\u00112\u0006\u0010m\u001a\u00020\u0019¢\u0006\u0004\bn\u0010\u001cJ\u0017\u0010p\u001a\u00020\u00112\b\u0010m\u001a\u0004\u0018\u00010o¢\u0006\u0004\bp\u0010qJ\u0011\u0010r\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00112\b\u0010t\u001a\u0004\u0018\u00010i¢\u0006\u0004\bu\u0010lJ\r\u0010v\u001a\u00020\u0019¢\u0006\u0004\bv\u0010 J\u000f\u0010x\u001a\u0004\u0018\u00010w¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u0011H\u0016¢\u0006\u0004\bz\u0010\bJ\u000f\u0010{\u001a\u00020\u0011H\u0016¢\u0006\u0004\b{\u0010\bJ\u000f\u0010|\u001a\u00020\u0011H\u0016¢\u0006\u0004\b|\u0010\bJ\u001a\u0010\u007f\u001a\u00020\u00112\b\u0010~\u001a\u0004\u0018\u00010}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0081\u0001\u001a\u00020\u00112\b\u0010t\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0081\u0001\u0010lJ\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0082\u0001\u0010sJ\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0083\u0001\u0010sJ\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0084\u0001\u0010sJ\u0013\u0010\u0085\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0085\u0001\u0010sJ\u0013\u0010\u0086\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0086\u0001\u0010sJ4\u0010\u0089\u0001\u001a$\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0087\u0001j\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008b\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008b\u0001\u0010sJ\u0013\u0010\u008c\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008c\u0001\u0010sJ\u0013\u0010\u008d\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u008d\u0001\u0010sJ\u0011\u0010\u008e\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u008e\u0001\u0010 J\u001a\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u001cJ\u0015\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0094\u0001\u0010 J\u0011\u0010\u0095\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0095\u0001\u0010 J\u0013\u0010\u0096\u0001\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0005\b\u0096\u0001\u0010sJ\u001a\u0010\u0098\u0001\u001a\u00020\u00112\u0007\u0010\u0097\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u001cJ\u001a\u0010\u009a\u0001\u001a\u00020\u00112\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u001cJ2\u0010\u009a\u0001\u001a\u00020\u00112\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0006\b\u009a\u0001\u0010\u009e\u0001J%\u0010¢\u0001\u001a\u00020\u00112\b\u0010 \u0001\u001a\u00030\u009f\u00012\u0007\u0010.\u001a\u00030¡\u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\b¤\u0001\u0010\u000eJ\u0011\u0010¥\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b¥\u0001\u0010\bJ\u001e\u0010¨\u0001\u001a\u00020\u00112\n\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0004¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bª\u0001\u0010\bJ\u0011\u0010«\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b«\u0001\u0010\bJ\u001b\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010>\u001a\u00030¬\u0001H\u0014¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010±\u0001\u001a\u00020\u00112\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001d\u0010´\u0001\u001a\u00020\u00112\t\u0010B\u001a\u0005\u0018\u00010³\u0001H\u0014¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001b\u0010¶\u0001\u001a\u00020\u00112\b\u0010j\u001a\u0004\u0018\u00010iH\u0007¢\u0006\u0005\b¶\u0001\u0010lJ\u0011\u0010·\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b·\u0001\u0010\bJ\u000f\u0010¸\u0001\u001a\u00020\u0011¢\u0006\u0005\b¸\u0001\u0010\bJ\u0015\u0010º\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0014\u0010¼\u0001\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J&\u0010À\u0001\u001a\u00020\u00112\t\b\u0001\u0010¾\u0001\u001a\u00020\f2\u0007\u0010¿\u0001\u001a\u00020]H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010Â\u0001H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001b\u0010Æ\u0001\u001a\u00020\u00112\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J'\u0010Ë\u0001\u001a\u00020\u00112\u0007\u0010È\u0001\u001a\u00020\f2\n\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u0001H\u0016¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Í\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÍ\u0001\u0010 J\u001e\u0010Ð\u0001\u001a\u00020\u00112\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0014¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0011\u0010Ò\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÒ\u0001\u0010\bJ\u0011\u0010Ó\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bÓ\u0001\u0010 J&\u0010Ö\u0001\u001a\u00020\u00112\t\u0010Ô\u0001\u001a\u0004\u0018\u00010}2\u0007\u0010Õ\u0001\u001a\u00020\fH\u0004¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0011\u0010Ø\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bØ\u0001\u0010 J\u0018\u0010Ú\u0001\u001a\u00020\u00112\u0007\u0010Ù\u0001\u001a\u00020\u0019¢\u0006\u0005\bÚ\u0001\u0010\u001cJ\u0011\u0010Û\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÛ\u0001\u0010 J\u001a\u0010Ý\u0001\u001a\u00020\u00112\u0007\u0010Ü\u0001\u001a\u00020\u0019H\u0014¢\u0006\u0005\bÝ\u0001\u0010\u001cJ\u0015\u0010ß\u0001\u001a\u0005\u0018\u00010Þ\u0001H\u0016¢\u0006\u0006\bß\u0001\u0010à\u0001J\u0011\u0010á\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bá\u0001\u0010 J\u001a\u0010ã\u0001\u001a\u00020\u00112\u0007\u0010â\u0001\u001a\u00020\u0019H\u0004¢\u0006\u0005\bã\u0001\u0010\u001cJ\u0013\u0010å\u0001\u001a\u00030ä\u0001H\u0014¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u000f\u0010ç\u0001\u001a\u00020\u0011¢\u0006\u0005\bç\u0001\u0010\bJ\u0018\u0010é\u0001\u001a\u00020\u00112\u0007\u0010è\u0001\u001a\u00020\u0019¢\u0006\u0005\bé\u0001\u0010\u001cJ\u0011\u0010ê\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bê\u0001\u0010 J\u001c\u0010ë\u0001\u001a\u00020\u00192\b\u0010t\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u001a\u0010î\u0001\u001a\u00020\u00112\u0007\u0010í\u0001\u001a\u00020\fH\u0014¢\u0006\u0005\bî\u0001\u0010eJ&\u0010ñ\u0001\u001a\u00020\u00112\t\u0010ï\u0001\u001a\u0004\u0018\u00010i2\u0007\u0010ð\u0001\u001a\u00020wH\u0014¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u001d\u0010ô\u0001\u001a\u00020\u00112\t\u0010>\u001a\u0005\u0018\u00010ó\u0001H\u0016¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u001b\u0010÷\u0001\u001a\u00020\u00112\u0007\u0010B\u001a\u00030ö\u0001H\u0014¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u0011\u0010ù\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bù\u0001\u0010\bJ\u001c\u0010ü\u0001\u001a\u00020\u00112\b\u0010û\u0001\u001a\u00030ú\u0001H\u0016¢\u0006\u0006\bü\u0001\u0010ý\u0001J'\u0010\u0081\u0002\u001a\u00020\u00112\n\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\fH\u0004¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u0011\u0010\u0083\u0002\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0083\u0002\u0010\bJD\u0010\u008a\u0002\u001a\u00020\u00112\n\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0084\u00022\t\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00142\u000b\b\u0002\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u00142\f\b\u0002\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0088\u0002H\u0005¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u001e\u0010\u008c\u0002\u001a\u00020\u00192\n\u0010Ê\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0004¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u0011\u0010\u008e\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\bJ\u0011\u0010\u008f\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u008f\u0002\u0010\bJ\u0011\u0010\u0090\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0090\u0002\u0010\bJ\u0011\u0010\u0091\u0002\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0091\u0002\u0010\bJ\u001b\u0010\u0092\u0002\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0005\b\u0092\u0002\u0010;J\u0015\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0002¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\n\u0010\u0096\u0002R\u001c\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R,\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0097\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u0099\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002\"\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010 \u0002R\u001c\u0010¡\u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010 \u0002R,\u0010¢\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¢\u0002\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R,\u0010¨\u0002\u001a\u0005\u0018\u00010\u009b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¨\u0002\u0010£\u0002\u001a\u0006\b©\u0002\u0010¥\u0002\"\u0006\bª\u0002\u0010§\u0002R\u0019\u0010«\u0002\u001a\u00020\u00198\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R!\u0010²\u0002\u001a\u00030\u00ad\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0002\u0010¯\u0002\u001a\u0006\b°\u0002\u0010±\u0002R!\u0010·\u0002\u001a\u00030³\u00028DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0002\u0010¯\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R!\u0010¼\u0002\u001a\u00030¸\u00028DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0002\u0010¯\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u0019\u0010t\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\bt\u0010½\u0002R\u0018\u0010¾\u0002\u001a\u00030\u0091\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u001b\u0010À\u0002\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010½\u0002R\u0019\u0010\u008e\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010¬\u0002R'\u0010Á\u0002\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\bÁ\u0002\u0010¬\u0002\u001a\u0005\bÂ\u0002\u0010 \"\u0005\bÃ\u0002\u0010\u001cR\u001b\u0010Ä\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001b\u0010Æ\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010Å\u0002R\u001b\u0010Ç\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010Å\u0002R%\u0010Ê\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010É\u0002\u0018\u00010È\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001c\u0010Í\u0002\u001a\u0005\u0018\u00010Ì\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010Ï\u00028\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ñ\u0002R\u0019\u0010Ò\u0002\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010Ó\u0002R\u0019\u0010Ô\u0002\u001a\u00020\f8\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010Ó\u0002R0\u0010×\u0002\u001a\u0005\u0018\u00010Õ\u00022\n\u0010Ö\u0002\u001a\u0005\u0018\u00010Õ\u00028\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b×\u0002\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010Ú\u0002R\u001b\u0010Û\u0002\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R8\u0010Þ\u0002\u001a\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0003\u0018\u00010Ý\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÞ\u0002\u0010ß\u0002\u001a\u0006\bà\u0002\u0010á\u0002\"\u0006\bâ\u0002\u0010ã\u0002R\u001c\u0010å\u0002\u001a\u0005\u0018\u00010ä\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0002\u0010æ\u0002R\u0015\u0010è\u0002\u001a\u0004\u0018\u00010i8F¢\u0006\u0007\u001a\u0005\bç\u0002\u0010sR\u0013\u0010ê\u0002\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\bé\u0002\u0010\u000eR\u0016\u0010ì\u0002\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bë\u0002\u0010 R\u001e\u0010ð\u0002\u001a\t\u0012\u0002\b\u0003\u0018\u00010í\u00028DX\u0084\u0004¢\u0006\b\u001a\u0006\bî\u0002\u0010ï\u0002R\u0017\u0010ó\u0002\u001a\u00020o8BX\u0082\u0004¢\u0006\b\u001a\u0006\bñ\u0002\u0010ò\u0002¨\u0006û\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010ù\u0002\u001a\u00030ø\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010÷\u0002\u001a\u00030ö\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010²\u0002\u001a\u00030ú\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010²\u0002\u001a\u00030\u00ad\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010ù\u0002\u001a\u00030ø\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/common/fragment/a;", "LN8/q;", "", "Lh8/b;", "Lcom/apple/android/music/common/I0$b;", "Lcom/apple/android/music/common/P0;", "<init>", "()V", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "()Lcom/apple/android/music/viewmodel/c;", "", "getEditPlaylistSessionTrackCount", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "outState", "onSaveInstanceState", "isCurrentNavigationDestination", "()Z", "initViewModels", "attributeCode", "payload", "writeAttribute", "(ILjava/lang/Object;)V", "T", "Ljava/lang/Class;", "expectedValue", "getAttribute", "(ILjava/lang/Class;)Ljava/lang/Object;", "defaultValue", "(ILjava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onDestroy", "observeChangesForNavigationFragment", "isProcessEditPlEvents", "onNetworkConnectionStateChangeEvent", "Lcom/apple/android/medialibrary/playlist/events/f;", "svPlaylistSessionEvent", "onSVPlaylistSessionEvent", "(Lcom/apple/android/medialibrary/playlist/events/f;)V", "onStop", "Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;", "e", "onRemoveOfflineAvailableFailedMLEvent", "(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;", "event", "onUndoRemoveFromLibraryEvent", "(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;", "onRemoveItemFromPlaylistSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;", "onAddToLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;", "onSetOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V", "autoPlayContent", "onBottomSheetExpanded", "onBottomSheetCollapsed", "", "slideOffset", "onBottomSheetSlide", "(F)V", "code", "postAndNotifyActivityAttributeChange", "setAndNotifyActivityAttributeChange", "notifyActivityOfEvent", "(I)V", "notifyStickyEvent", "notifyActivityStickyEvent", "shouldNotify", "", "featureName", "setPlayActivityFeatureName", "(Ljava/lang/String;)V", "isToolbarCollapseViewVisible", "setToolbarCollapseViewVisible", "Lkc/a;", "initializeToolbarCollapseViewVisible", "(Lkc/a;)V", "getPageUrl", "()Ljava/lang/String;", Event.PAGE_URL, "setPageUrl", "isAutoPlay", "", "getCurrentPlaybackPersistentId", "()Ljava/lang/Long;", "scrollToTop", "onSignInSuccessful", "onSignInCancelled", "Landroid/content/Intent;", "newIntent", "onNewIntent", "(Landroid/content/Intent;)V", "onPageContentReady", "getMetricPageId", "getMetricPage", "getMetricPageUrl", "getMetricPageContext", "getMetricPageType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getMetricPageDetails", "()Ljava/util/HashMap;", "getOpenUrl", "getRefApp", "getRefUrl", "isPageReadyForMetric", "isReady", "setPageReadyForMetric", "LN8/d;", "getMetricImpressionLogger", "()LN8/d;", "isMetricEnabled", "isMetricImpressionEnabled", "getMetricPageSearchTerm", "isHidden", "onFragmentHidden", "isHiddenStateChange", "onFragmentChange", "Lcom/apple/android/music/viewmodel/a;", "fragmentAttributesReaderWriterInterface", "callback", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "getOptionsMenuLayout", "showUpsell", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "showContextualUpsell", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "refreshViews", "reloadViews", "LI7/b;", "onSubscriptionStatusUpdateEvent", "(LI7/b;)V", "LJ4/x;", "mediaBrowser", "onBrowserConnected", "(LJ4/x;)V", "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;", "onStoreFrontUpdateEvent", "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V", "pushPlayActivityFeatureName", "invalidateOptionsMenu", "invalidateSocialProfile", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "targetViewId", "percentage", "onTitleViewScrolled", "(IF)V", "", "Lh8/a;", "getTitleScrollListenerViewBundles", "()Ljava/util/List;", "setTitleScrollCallback", "(Lcom/apple/android/music/common/I0$b;)V", "position", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "updateItemAt", "(ILcom/apple/android/music/model/CollectionItemView;)V", "adapterAllowsExternalRefresh", "Lcom/apple/android/music/commerce/fragments/b$c;", "builder", "showCommonDialog", "(Lcom/apple/android/music/commerce/fragments/b$c;)V", "onSupportNavigateUp", "onBackPressed", "intent", "resultCode", "startActivityOrFragment", "(Landroid/content/Intent;I)V", "isAddMusicMode", "isPlaylistAddToMusicMode", "setAddMusicMode", "isAddMusicToPlaylistMode", "editMode", "setIsShowLibrarySectionEditMode", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "isDownloadedMusicMode", "downloadedMusicMode", "setDownloadedMusicMode", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "setEditSessionBannerText", "offlineBannerDisplay", "setDisplayOfflineBanner", "useWidescreenLayout", "logPageEvent", "(Ljava/lang/String;)Z", "newPlaybackState", "updatePlaybackState", "storeId", "persistentId", "updatePlaybackTrack", "(Ljava/lang/String;J)V", "Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;", "onBookKeeperUpdateEvent", "(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V", "Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;", "updateLikedState", "(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V", "dismissKeyboard", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "Landroid/content/Context;", "context", "count", "popFragmentsInAddToPlaylist", "(Landroid/content/Context;I)V", "popUntilAddMusicFragment", "LBf/n;", "tooltipShape", "tooltipRootView", "anchorView", "Lm1/A;", "anchorCoordinates", "configureTooltipPointer", "(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V", "shouldAllowPreviewPlayForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "parseInitialBundleArguments", "refreshFloatingElementsState", "registerFavoriteUpdateListener", "startListeningAppEvents", "handleEditSessionEvent", "Lcom/apple/android/music/common/z;", "findContainingBottomTab", "()Lcom/apple/android/music/common/z;", "Lcom/apple/android/music/viewmodel/c;", "Lcom/apple/android/music/viewmodel/d;", "observeChangesFromActivity", "Lcom/apple/android/music/viewmodel/d;", "observeChangesFromPlayer", "getObserveChangesFromPlayer", "()Lcom/apple/android/music/viewmodel/d;", "setObserveChangesFromPlayer", "(Lcom/apple/android/music/viewmodel/d;)V", "Lcom/apple/android/music/viewmodel/b;", "Lcom/apple/android/music/viewmodel/b;", "parentFragmentAttributesReaderWriterInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/viewmodel/a;", "getPlayerLevelAttributesReaderInterface", "()Lcom/apple/android/music/viewmodel/a;", "setPlayerLevelAttributesReaderInterface", "(Lcom/apple/android/music/viewmodel/a;)V", "activityLevelAttributesReaderInterface", "getActivityLevelAttributesReaderInterface", "setActivityLevelAttributesReaderInterface", "areMusicVideosAllowed", "Z", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel$delegate", "Lai/k;", "getLibraryViewModel", "()Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel$delegate", "getMainViewModel", "()Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel$delegate", "getFloatingElementsViewModel", "()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Ljava/lang/String;", "impressionLogger", "LN8/d;", "openUrl", "showOfflineBanner", "getShowOfflineBanner", "setShowOfflineBanner", "mPlayerExpandedSubscriber", "Ljava/lang/Object;", "mPlayerCollapsedSubscriber", "mPlayerSlideSubscriber", "Landroidx/lifecycle/K;", "Ljava/lang/Runnable;", "playOnLaunchObserver", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/utils/J0;", "storeHelper", "Lcom/apple/android/music/utils/J0;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "editPlaylistSessionTrackCount", "I", "numOfFragmentsToPop", "Lcom/apple/android/music/common/views/l0;", "value", "scrollStateHolder", "Lcom/apple/android/music/common/views/l0;", "getScrollStateHolder", "()Lcom/apple/android/music/common/views/l0;", "titleScrollCallback", "Lcom/apple/android/music/common/I0$b;", "", "pageEventExtraFields", "Ljava/util/Map;", "getPageEventExtraFields", "()Ljava/util/Map;", "setPageEventExtraFields", "(Ljava/util/Map;)V", "LNj/r0;", "notificationCenterJob", "LNj/r0;", "getCurrentPlaybackId", "currentPlaybackId", "getCurrentPlaybackState", "currentPlaybackState", "getOfflineBannerVisible", "offlineBannerVisible", "Landroidx/recyclerview/widget/RecyclerView$f;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "getDefaultConfigCollapsingToolbarPayload", "()Lkc/a;", "defaultConfigCollapsingToolbarPayload", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;", "playerViewModel", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "Lcom/apple/android/music/library/model/LibraryViewModel;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseActivityFragment extends C3464a implements N8.q, p160h8.b, I0.b, P0 {
    public static final int $stable = 8;
    private static List<p160h8.a> DEFAULT_TITLE_SCROLL_LIST = p042bi.o.v(new p160h8.a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
    private static final String TAG = "BaseActivityFragment";
    private com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface;
    protected boolean areMusicVideosAllowed;
    public int editPlaylistSessionTrackCount;

    /* JADX INFO: renamed from: floatingElementsViewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k floatingElementsViewModel;
    private com.apple.android.music.viewmodel.b fragmentAttributesReaderWriterInterface;
    public final N8.d impressionLogger;
    private boolean isPageReadyForMetric;

    /* JADX INFO: renamed from: libraryViewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k libraryViewModel;
    private Object mPlayerCollapsedSubscriber;
    private Object mPlayerExpandedSubscriber;
    private Object mPlayerSlideSubscriber;

    /* JADX INFO: renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    private final p020ai.k mainViewModel;
    protected PageRenderEvent metricsPageRenderEvent;
    private InterfaceC1721r0 notificationCenterJob;
    private com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    protected int numOfFragmentsToPop;
    protected com.apple.android.music.viewmodel.d observeChangesFromActivity;
    private com.apple.android.music.viewmodel.d observeChangesFromPlayer;
    private String openUrl;
    private Map<String, ? extends Object> pageEventExtraFields;
    public String pageUrl;
    private com.apple.android.music.viewmodel.b parentFragmentAttributesReaderWriterInterface;
    private androidx.lifecycle.K<Runnable> playOnLaunchObserver;
    private com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface;
    private C3551l0 scrollStateHolder;
    private boolean showOfflineBanner;
    protected com.apple.android.music.utils.J0 storeHelper;
    protected I0.b titleScrollCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public A() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public B() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public C() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public D() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public E() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public F() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public G() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public H() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return BaseActivityFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H f40351a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(H h3) {
            super(0);
            this.f40351a = h3;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f40351a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40352a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(p020ai.k kVar) {
            super(0);
            this.f40352a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f40352a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class K extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40353a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(p020ai.k kVar) {
            super(0);
            this.f40353a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40353a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class L extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40355b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(p020ai.k kVar) {
            super(0);
            this.f40355b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40355b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = BaseActivityFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseActivityFragment$startListeningAppEvents$1", f = "BaseActivityFragment.kt", l = {570}, m = "invokeSuspend")
    public static final class M extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f40357b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Nj.G f40359a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BaseActivityFragment f40360b;

            public a(Nj.G g10, BaseActivityFragment baseActivityFragment) {
                this.f40359a = g10;
                this.f40360b = baseActivityFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                P9.d dVar = (P9.d) obj;
                String unused = BaseActivityFragment.TAG;
                int i10 = dVar.f15330a;
                Nj.H.g(this.f40359a);
                BaseActivityFragment baseActivityFragment = this.f40360b;
                baseActivityFragment.isHidden();
                baseActivityFragment.isDetached();
                if (baseActivityFragment.isHidden() || baseActivityFragment.isFragmentFinishing()) {
                    return Unit.f62964a;
                }
                String unused2 = BaseActivityFragment.TAG;
                Object obj2 = dVar.f15331b;
                Objects.toString(obj2);
                int i11 = dVar.f15330a;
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
                                                    Nj.K.c(Log.d(BaseActivityFragment.TAG, "No handling event"));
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
                return Unit.f62964a;
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m10 = BaseActivityFragment.this.new M(continuation);
            m10.f40357b = obj;
            return m10;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((M) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40356a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f40357b;
                String unused = BaseActivityFragment.TAG;
                Nj.H.g(g10);
                P9.f.f15333a.getClass();
                Qj.k0 k0Var = P9.f.f15343k;
                a aVar2 = new a(g10, BaseActivityFragment.this);
                this.f40356a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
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

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C3393b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40361a;

        static {
            int[] iArr = new int[com.apple.android.medialibrary.playlist.events.f.a.values().length];
            try {
                iArr[com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.medialibrary.playlist.events.f.a.ITEM_UNDO_SELECT_PROCESSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40361a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3394c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public C3394c() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3395d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public C3395d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3396e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public C3396e() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3397f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public C3397f() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3398g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public C3398g() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3399h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public C3399h() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3400i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public C3400i() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3401j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public C3401j() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3402k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public C3402k() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3403l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public C3403l() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.BaseActivityFragment$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3404m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public C3404m() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public n() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o {
        public o() {
        }

        public final void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
            BaseActivityFragment.this.onBottomSheetExpanded();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p {
        public p() {
        }

        public final void onEventMainThread(PlayerFragmentCollapsedEvent playerFragmentCollapsedEvent) {
            BaseActivityFragment.this.onBottomSheetCollapsed();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q {
        public q() {
        }

        public final void onEventMainThread(PlayerFragmentSlideEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            BaseActivityFragment.this.onBottomSheetSlide(event.f43085a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public r() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public s() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public t() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends p089e.t {
        public u() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            ActivityC2871t activity;
            androidx.fragment.app.H hM;
            BaseActivityFragment baseActivityFragment = BaseActivityFragment.this;
            ActivityC2871t activity2 = baseActivityFragment.getActivity();
            if ((activity2 != null && activity2.isFinishing()) || ((activity = baseActivityFragment.getActivity()) != null && (hM = activity.M()) != null && hM.Q())) {
                String unused = BaseActivityFragment.TAG;
                return;
            }
            boolean zOnBackPressed = baseActivityFragment.onBackPressed();
            f(zOnBackPressed);
            if (zOnBackPressed) {
                return;
            }
            String unused2 = BaseActivityFragment.TAG;
            ActivityC2871t activity3 = baseActivityFragment.getActivity();
            if (activity3 != null) {
                activity3.onBackPressed();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public v() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public w() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public x() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = BaseActivityFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public y() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return BaseActivityFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public z() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseActivityFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    public BaseActivityFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.libraryViewModel = androidx.fragment.app.a0.a(this, h3.b(LibraryViewModel.class), new B(), new C(), new D());
        this.mainViewModel = androidx.fragment.app.a0.a(this, h3.b(MainActivityViewModel.class), new E(), new F(), new G());
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new I(new H()));
        this.floatingElementsViewModel = androidx.fragment.app.a0.a(this, h3.b(FloatingElementsViewModel.class), new J(kVarA), new K(kVarA), new L(kVarA));
        this.impressionLogger = new N8.d();
        this.isPageReadyForMetric = true;
    }

    public static /* synthetic */ void configureTooltipPointer$default(BaseActivityFragment baseActivityFragment, Bf.n nVar, View view, View view2, p252m1.A a10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configureTooltipPointer");
        }
        if ((i10 & 4) != 0) {
            view2 = null;
        }
        if ((i10 & 8) != 0) {
            a10 = null;
        }
        baseActivityFragment.configureTooltipPointer(nVar, view, view2, a10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.o] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    private final EnumC3570z findContainingBottomTab() {
        for (?? parentFragment = this; parentFragment != 0; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof NavHostContainerFragment) {
                return ((NavHostContainerFragment) parentFragment).f41508b;
            }
        }
        return null;
    }

    private static final LibraryViewModel getCurrentLibraryState$lambda$16(p020ai.k<LibraryViewModel> kVar) {
        return kVar.getValue();
    }

    private final p225kc.a getDefaultConfigCollapsingToolbarPayload() {
        p225kc.a aVar = new p225kc.a();
        aVar.f62815f = false;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEditSessionEvent(com.apple.android.medialibrary.playlist.events.f payload) {
        if (isProcessEditPlEvents()) {
            com.apple.android.medialibrary.playlist.events.f.a aVar = payload != null ? payload.f37813a : null;
            int i10 = aVar == null ? -1 : C3393b.f40361a[aVar.ordinal()];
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
                        Objects.toString(payload != null ? payload.f37813a : null);
                        return;
                    }
                    kotlin.jvm.internal.l.e(payload, "null cannot be cast to non-null type com.apple.android.medialibrary.playlist.events.ItemUndoSelectProcessedEvent");
                    com.apple.android.medialibrary.playlist.events.a aVar2 = (com.apple.android.medialibrary.playlist.events.a) payload;
                    uncheckCheckboxItemAtPosition(aVar2.f37808b, aVar2.f37809c);
                    return;
                }
            }
            androidx.lifecycle.f0 store = getViewModelStore();
            androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
            p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(store, "store");
            kotlin.jvm.internal.l.g(factory, "factory");
            p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            p445vi.d dVarK = p287ni.a.k(PLSkipViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            PLSkipViewModel pLSkipViewModel = (PLSkipViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
            if (pLSkipViewModel.isSkipEvent()) {
                pLSkipViewModel.setSkipEvent(false);
                refreshAdapter(-1);
            }
            onSVPlaylistSessionEvent(payload);
        }
    }

    private static final ActivityViewModel initViewModels$lambda$8(p020ai.k<? extends ActivityViewModel> kVar) {
        return kVar.getValue();
    }

    private static final PlayerActivityViewModel initViewModels$lambda$9(p020ai.k<? extends PlayerActivityViewModel> kVar) {
        return kVar.getValue();
    }

    private static final com.apple.android.music.library.model.LibraryViewModel observeChangesForNavigationFragment$lambda$12(p020ai.k<? extends com.apple.android.music.library.model.LibraryViewModel> kVar) {
        return kVar.getValue();
    }

    private static final PlayerActivityViewModel onCreateView$lambda$10(p020ai.k<? extends PlayerActivityViewModel> kVar) {
        return kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSVPlaylistSessionEvent$lambda$14(OnDuplicatesDialogEvent onDuplicatesDialogEvent, View view) {
        onDuplicatesDialogEvent.f37807d.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSVPlaylistSessionEvent$lambda$15(OnDuplicatesDialogEvent onDuplicatesDialogEvent, BaseActivityFragment baseActivityFragment, View view) {
        onDuplicatesDialogEvent.f37807d.a(false);
        if (baseActivityFragment.isAddMusicMode()) {
            androidx.lifecycle.f0 store = baseActivityFragment.getViewModelStore();
            androidx.lifecycle.e0.c factory = baseActivityFragment.getDefaultViewModelProviderFactory();
            p374s3.a defaultViewModelCreationExtras = baseActivityFragment.getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(store, "store");
            kotlin.jvm.internal.l.g(factory, "factory");
            p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
            p445vi.d dVarK = p287ni.a.k(PLSkipViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ((PLSkipViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).setSkipEvent(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(BaseActivityFragment baseActivityFragment, Boolean bool) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && !kotlin.jvm.internal.l.c(bool, baseActivityFragment.getMainViewModel().isTopGradientVisible().getValue()))) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().isTopGradientVisible(), bool);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(BaseActivityFragment baseActivityFragment, Boolean bool) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && !kotlin.jvm.internal.l.c(bool, baseActivityFragment.getMainViewModel().isBottomGradientVisible().getValue()))) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().isBottomGradientVisible(), bool);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(BaseActivityFragment baseActivityFragment, Integer num) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && !kotlin.jvm.internal.l.c(num, baseActivityFragment.getMainViewModel().getMusicContentContainerGradientsBaseColor().getValue()))) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().getMusicContentContainerGradientsBaseColor(), num);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(BaseActivityFragment baseActivityFragment, Integer num) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && !kotlin.jvm.internal.l.c(num, baseActivityFragment.getMainViewModel().getMusicContentContainerTopGradientOverlayColor().getValue()))) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().getMusicContentContainerTopGradientOverlayColor(), num);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(BaseActivityFragment baseActivityFragment, Integer num) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && !kotlin.jvm.internal.l.c(num, baseActivityFragment.getMainViewModel().getMusicContentContainerBottomGradientOverlayColor().getValue()))) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().getMusicContentContainerBottomGradientOverlayColor(), num);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(BaseActivityFragment baseActivityFragment, Ba.l0 l0Var) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && !kotlin.jvm.internal.l.c(l0Var, baseActivityFragment.getMainViewModel().getFloatingElementColorScheme().getValue()))) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().getFloatingElementColorScheme(), l0Var);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(BaseActivityFragment baseActivityFragment, com.apple.android.music.viewmodel.h hVar) {
        Bundle arguments;
        if (!baseActivityFragment.isHidden() && (((arguments = baseActivityFragment.getArguments()) == null || !DialogHostFragmentKt.c(arguments)) && hVar != baseActivityFragment.getMainViewModel().getSystemBarAppearance().getValue())) {
            ExtensionsKt.x(baseActivityFragment.getMainViewModel().getSystemBarAppearance(), hVar);
        }
        return Unit.f62964a;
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
                    final androidx.lifecycle.d0 d0VarA = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(PlayerActivityViewModel.class), new v(), new w(), new x());
                    this.playOnLaunchObserver = new androidx.lifecycle.K<Runnable>() { // from class: com.apple.android.music.common.BaseActivityFragment.parseInitialBundleArguments.1
                        @Override // androidx.lifecycle.K
                        public void onChanged(Runnable playAction) {
                            if (playAction != null) {
                                BaseActivityFragment.parseInitialBundleArguments$lambda$0(d0VarA).getLivePlayAction().removeObserver(this);
                                playAction.run();
                                BaseActivityFragment.parseInitialBundleArguments$lambda$0(d0VarA).clearPlayAction();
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
    public static final PlayerActivityViewModel parseInitialBundleArguments$lambda$0(p020ai.k<? extends PlayerActivityViewModel> kVar) {
        return kVar.getValue();
    }

    private final void refreshFloatingElementsState() {
        FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
        Boolean value = getFloatingElementsViewModel().isTopGradientVisible().getValue();
        Boolean bool = Boolean.TRUE;
        floatingElementsViewModel.setTopGradientVisible(kotlin.jvm.internal.l.c(value, bool));
        getFloatingElementsViewModel().setBottomGradientVisible(kotlin.jvm.internal.l.c(getFloatingElementsViewModel().isBottomGradientVisible().getValue(), bool));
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
        Ba.l0 value5 = getFloatingElementsViewModel().getFloatingElementColorScheme().getValue();
        if (value5 == null) {
            value5 = Ba.l0.f1160c;
        }
        floatingElementsViewModel5.setFloatingElementColorScheme(value5);
        FloatingElementsViewModel floatingElementsViewModel6 = getFloatingElementsViewModel();
        com.apple.android.music.viewmodel.h value6 = getFloatingElementsViewModel().getSystemBarAppearance().getValue();
        if (value6 == null) {
            value6 = com.apple.android.music.viewmodel.h.AUTO;
        }
        floatingElementsViewModel6.setSystemBarAppearance(value6);
    }

    private final void registerFavoriteUpdateListener() {
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.apple.android.music.common.activity.H.a.a(E.a.g(viewLifecycleOwner), new S.B0(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerFavoriteUpdateListener$lambda$11(BaseActivityFragment baseActivityFragment, v0 newEntityLikeState) {
        kotlin.jvm.internal.l.g(newEntityLikeState, "newEntityLikeState");
        if (!baseActivityFragment.isFragmentFinishing()) {
            baseActivityFragment.reloadFromFavoriteUpdateEvent(newEntityLikeState);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDisplayOfflineBanner$lambda$17(BaseActivityFragment baseActivityFragment, boolean z10) {
        baseActivityFragment.setAndNotifyActivityAttributeChange(47, Boolean.valueOf(z10));
        baseActivityFragment.writeAttribute(47, Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    private static final ActivityViewModel shouldAllowPreviewPlayForItem$lambda$18(p020ai.k<? extends ActivityViewModel> kVar) {
        return kVar.getValue();
    }

    private final void startListeningAppEvents() {
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.notificationCenterJob = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new M(null), 3);
    }

    public boolean adapterAllowsExternalRefresh() {
        return true;
    }

    public final void configureTooltipPointer(Bf.n nVar, View view) {
        configureTooltipPointer$default(this, nVar, view, null, null, 12, null);
    }

    public void dismissKeyboard() {
        if (isAdded()) {
            ActivityC2871t activity = getActivity();
            View currentFocus = activity != null ? activity.getCurrentFocus() : null;
            if (currentFocus != null) {
                ActivityC2871t activity2 = getActivity();
                Object systemService = activity2 != null ? activity2.getSystemService("input_method") : null;
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
            }
        }
    }

    @Override // p160h8.b
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return getActivity();
    }

    public final com.apple.android.music.viewmodel.a getActivityLevelAttributesReaderInterface() {
        return this.activityLevelAttributesReaderInterface;
    }

    public final RecyclerView.f<?> getAdapter() {
        RecyclerView recyclerView;
        if (getRecyclerView() == null || (recyclerView = getRecyclerView()) == null) {
            return null;
        }
        return recyclerView.getAdapter();
    }

    public final <T> T getAttribute(int attributeCode, Class<T> expectedValue) {
        kotlin.jvm.internal.l.g(expectedValue, "expectedValue");
        com.apple.android.music.viewmodel.b bVar = this.fragmentAttributesReaderWriterInterface;
        if (bVar == null || bVar == null) {
            return null;
        }
        return (T) bVar.getAttributeValue(attributeCode, expectedValue);
    }

    public I0.b getCallback() {
        return null;
    }

    public LibraryState getCurrentLibraryState() {
        ActivityC2871t activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return LibraryState.NORMAL;
        }
        LibraryState currentLibraryState = getCurrentLibraryState$lambda$16(androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(LibraryViewModel.class), new C3394c(), new C3395d(), new C3396e())).getCurrentLibraryState();
        return currentLibraryState == null ? LibraryState.NORMAL : currentLibraryState;
    }

    public final String getCurrentPlaybackId() {
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar != null) {
            return (String) aVar.getAttributeValue(41, String.class);
        }
        return null;
    }

    public final Long getCurrentPlaybackPersistentId() {
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar != null) {
            return (Long) aVar.getAttributeValue(39, Long.TYPE);
        }
        return null;
    }

    public final int getCurrentPlaybackState() {
        Integer num;
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar == null || (num = (Integer) aVar.getAttributeValue(40, Integer.class)) == null) {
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
    public N8.d getF26924a() {
        if (getF48986g0()) {
            return this.impressionLogger;
        }
        return null;
    }

    public String getMetricPage() {
        if (getMetricPageType() == null && getMetricPageId() == null) {
            return null;
        }
        return C1334e.a(getMetricPageType(), "_", getMetricPageId());
    }

    public String getMetricPageContext() {
        EnumC3570z enumC3570zFindContainingBottomTab = findContainingBottomTab();
        String strName = enumC3570zFindContainingBottomTab != null ? enumC3570zFindContainingBottomTab.name() : null;
        C4153i c4153i = C4153i.f51285a;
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
        ActivityC2871t activity = getActivity();
        kotlin.jvm.internal.l.e(activity, "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity");
        return new HashMap<>();
    }

    public String getMetricPageId() {
        return null;
    }

    @Override // N8.q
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

    public final com.apple.android.music.viewmodel.d getObserveChangesFromPlayer() {
        return this.observeChangesFromPlayer;
    }

    public final boolean getOfflineBannerVisible() {
        com.apple.android.music.viewmodel.b bVar = this.fragmentAttributesReaderWriterInterface;
        if (bVar == null) {
            return false;
        }
        return kotlin.jvm.internal.l.c(bVar.getAttributeValue(47, Boolean.TYPE, Boolean.FALSE), Boolean.TRUE);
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

    public final com.apple.android.music.viewmodel.a getPlayerLevelAttributesReaderInterface() {
        return this.playerLevelAttributesReaderInterface;
    }

    public J9.a getPlaylistSession() {
        com.apple.android.music.viewmodel.a aVar = this.activityLevelAttributesReaderInterface;
        if (aVar != null) {
            return (J9.a) aVar.getAttributeValue(32, J9.a.class);
        }
        return null;
    }

    public RecyclerView getRecyclerView() {
        return null;
    }

    public String getRefApp() {
        return null;
    }

    @Override // N8.q
    public String getRefUrl() {
        return null;
    }

    public final C3551l0 getScrollStateHolder() {
        return this.scrollStateHolder;
    }

    public final boolean getShowOfflineBanner() {
        return this.showOfflineBanner;
    }

    public List<p160h8.a> getTitleScrollListenerViewBundles() {
        return DEFAULT_TITLE_SCROLL_LIST;
    }

    public void initViewModels() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        androidx.lifecycle.d0 d0VarA = androidx.fragment.app.a0.a(this, h3.b(ActivityViewModel.class), new C3397f(), new C3398g(), new C3399h());
        this.notifyActivityOfChanges = initViewModels$lambda$8(d0VarA);
        this.activityLevelAttributesReaderInterface = initViewModels$lambda$8(d0VarA);
        androidx.lifecycle.d0 d0VarA2 = androidx.fragment.app.a0.a(this, h3.b(PlayerActivityViewModel.class), new C3400i(), new C3401j(), new C3402k());
        this.playerLevelAttributesReaderInterface = initViewModels$lambda$9(d0VarA2);
        androidx.lifecycle.f0 store = getViewModelStore();
        androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(BaseActivityFragmentViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        BaseActivityFragmentViewModel baseActivityFragmentViewModel = (BaseActivityFragmentViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.fragmentAttributesReaderWriterInterface = baseActivityFragmentViewModel;
        ComponentCallbacksC2867o owner = getParentFragment();
        if (owner instanceof BaseActivityFragment) {
            kotlin.jvm.internal.l.g(owner, "owner");
            androidx.lifecycle.f0 store2 = owner.getViewModelStore();
            androidx.lifecycle.e0.c factory2 = owner.getDefaultViewModelProviderFactory();
            p374s3.a defaultViewModelCreationExtras2 = owner.getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(store2, "store");
            kotlin.jvm.internal.l.g(factory2, "factory");
            p413u3.d dVarB2 = B3.b.b(defaultViewModelCreationExtras2, "defaultCreationExtras", store2, factory2, defaultViewModelCreationExtras2);
            p445vi.d dVarK2 = p287ni.a.k(BaseActivityFragmentViewModel.class);
            String strH2 = dVarK2.h();
            if (strH2 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.parentFragmentAttributesReaderWriterInterface = (com.apple.android.music.viewmodel.b) dVarB2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        }
        this.observeChangesFromActivity = baseActivityFragmentViewModel;
        this.observeChangesFromPlayer = initViewModels$lambda$9(d0VarA2);
    }

    public final void initializeToolbarCollapseViewVisible(p225kc.a isToolbarCollapseViewVisible) {
        setAndNotifyActivityAttributeChange(29, isToolbarCollapseViewVisible);
        writeAttribute(29, isToolbarCollapseViewVisible);
    }

    public void invalidateOptionsMenu() {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            cVar.notifyEvent(22);
        }
    }

    public final void invalidateSocialProfile() {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            cVar.notifyEvent(72);
        }
    }

    public boolean isAddMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    public boolean isAddMusicToPlaylistMode() {
        return isAddMusicMode();
    }

    public final boolean isAutoPlay() {
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar != null) {
            return kotlin.jvm.internal.l.c(aVar.getAttributeValue(30, Boolean.TYPE), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isCurrentNavigationDestination() {
        return isAdded() && getParentFragmentManager().f30903y == this;
    }

    public boolean isDownloadedMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF48986g0() {
        return true;
    }

    public boolean isMetricImpressionEnabled() {
        return false;
    }

    /* JADX INFO: renamed from: isPageReadyForMetric, reason: from getter */
    public boolean getF26925b() {
        return this.isPageReadyForMetric;
    }

    public boolean isProcessEditPlEvents() {
        return isAddMusicMode();
    }

    public boolean logPageEvent(String pageUrl) {
        return false;
    }

    /* JADX INFO: renamed from: notifyActivityOfChanges, reason: from getter */
    public final com.apple.android.music.viewmodel.c getNotifyActivityOfChanges() {
        return this.notifyActivityOfChanges;
    }

    public final void notifyActivityOfEvent(int code) {
        notifyActivityOfEvent(code, null);
    }

    public final void notifyActivityStickyEvent(int code, Object payload) {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            cVar.notifyStickyEvent(code, payload);
        }
    }

    public final void notifyStickyEvent(int code) {
        notifyActivityStickyEvent(code, null);
    }

    public void observeChangesForNavigationFragment() {
        startListeningAppEvents();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar != null) {
            dVar.observeEvent(1, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.scrollToTop();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar2 = this.observeChangesFromActivity;
        if (dVar2 != null) {
            dVar2.observeEvent(2, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.2
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.onSignInSuccessful();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar3 = this.observeChangesFromActivity;
        if (dVar3 != null) {
            dVar3.observeEvent(3, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.3
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    String unused = BaseActivityFragment.TAG;
                    BaseActivityFragment.this.onSignInCancelled();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar4 = this.observeChangesFromActivity;
        if (dVar4 != null) {
            dVar4.observeEvent(4, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.4
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.onNewIntent((Intent) payload);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar5 = this.observeChangesFromActivity;
        if (dVar5 != null) {
            dVar5.observeEvent(8, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.5
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.refreshViews();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar6 = this.observeChangesFromActivity;
        if (dVar6 != null) {
            dVar6.observeEvent(83, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.6
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Object payload) {
                    BaseActivityFragment.this.reloadViews();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar7 = this.observeChangesFromActivity;
        if (dVar7 != null) {
            dVar7.observeEvent(10, new BasePropertiesChangeViewModelObserver<I7.b>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.7
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(I7.b payload) {
                    kotlin.jvm.internal.l.g(payload, "payload");
                    BaseActivityFragment.this.onSubscriptionStatusUpdateEvent(payload);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar8 = this.observeChangesFromActivity;
        if (dVar8 != null) {
            dVar8.observeEvent(7, new BasePropertiesChangeViewModelObserver<StoreFrontUpdateEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.8
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(StoreFrontUpdateEvent payload) {
                    BaseActivityFragment.this.onStoreFrontUpdateEvent(payload);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar9 = this.observeChangesFromActivity;
        if (dVar9 != null) {
            dVar9.observeEvent(11, new BasePropertiesChangeViewModelObserver<C1483x>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.9
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(C1483x payload) {
                    kotlin.jvm.internal.l.g(payload, "payload");
                    BaseActivityFragment.this.onBrowserConnected(payload);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar10 = this.observeChangesFromActivity;
        if (dVar10 != null) {
            dVar10.observeEvent(46, new BasePropertiesChangeViewModelObserver<NoNetworkEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.10
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(NoNetworkEvent event) {
                    BaseActivityFragment.this.onNetworkConnectionStateChangeEvent();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar11 = this.observeChangesFromActivity;
        if (dVar11 != null) {
            dVar11.observeEvent(65, new BasePropertiesChangeViewModelObserver<ConnectedToCellularEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.11
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(ConnectedToCellularEvent event) {
                    BaseActivityFragment.this.onNetworkConnectionStateChangeEvent();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar12 = this.observeChangesFromActivity;
        if (dVar12 != null) {
            dVar12.observeEvent(66, new BasePropertiesChangeViewModelObserver<ConnectedToWifiEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.12
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(ConnectedToWifiEvent e10) {
                    BaseActivityFragment.this.onNetworkConnectionStateChangeEvent();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar13 = this.observeChangesFromActivity;
        if (dVar13 != null) {
            dVar13.observeEvent(74, new BasePropertiesChangeViewModelObserver<RecentlyPlayedUpdateEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.13
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(RecentlyPlayedUpdateEvent payload) {
                    BaseActivityFragment.this.updatePlaybackTrack(null, 0L);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar14 = this.observeChangesFromActivity;
        if (dVar14 != null) {
            dVar14.observeEvent(64, new BasePropertiesChangeViewModelObserver<BookKeeperUpdateEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.14
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(BookKeeperUpdateEvent event) {
                    BaseActivityFragment.this.onBookKeeperUpdateEvent(event);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar15 = this.observeChangesFromPlayer;
        if (dVar15 == null) {
            return;
        }
        dVar15.observeAttribute(39, new BasePropertiesChangeViewModelObserver<Long>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.15
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Long payload) {
                com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface = BaseActivityFragment.this.getPlayerLevelAttributesReaderInterface();
                BaseActivityFragment.this.updatePlaybackTrack(playerLevelAttributesReaderInterface != null ? (String) playerLevelAttributesReaderInterface.getAttributeValue(41, String.class) : null, payload != null ? payload.longValue() : -1L);
            }
        });
        com.apple.android.music.viewmodel.d dVar16 = this.observeChangesFromPlayer;
        if (dVar16 != null) {
            dVar16.observeAttribute(40, new BasePropertiesChangeViewModelObserver<Integer>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.16
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public /* bridge */ /* synthetic */ void onUpdate(Integer num) {
                    onUpdate(num.intValue());
                }

                public void onUpdate(int payload) {
                    BaseActivityFragment.this.updatePlaybackState(payload);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar17 = this.observeChangesFromPlayer;
        if (dVar17 != null) {
            dVar17.observeAttribute(41, new BasePropertiesChangeViewModelObserver<String>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.17
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(String payload) {
                    com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface = BaseActivityFragment.this.getPlayerLevelAttributesReaderInterface();
                    Long l = playerLevelAttributesReaderInterface != null ? (Long) playerLevelAttributesReaderInterface.getAttributeValue(39, Long.class) : null;
                    BaseActivityFragment baseActivityFragment = BaseActivityFragment.this;
                    kotlin.jvm.internal.l.e(l, "null cannot be cast to non-null type kotlin.Long");
                    baseActivityFragment.updatePlaybackTrack(payload, l.longValue());
                }
            });
        }
        observeChangesForNavigationFragment$lambda$12(androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(com.apple.android.music.library.model.LibraryViewModel.class), new C3403l(), new C3404m(), new n())).getPlaylistSessionEventMutableLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.common.d
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                this.f41420a.handleEditSessionEvent((com.apple.android.medialibrary.playlist.events.f) obj);
            }
        });
        com.apple.android.music.viewmodel.d dVar18 = this.observeChangesFromActivity;
        if (dVar18 != null) {
            dVar18.observeEvent(58, new BasePropertiesChangeViewModelObserver<com.apple.android.medialibrary.playlist.events.f>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.19
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(com.apple.android.medialibrary.playlist.events.f payload) {
                    BaseActivityFragment.this.handleEditSessionEvent(payload);
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar19 = this.observeChangesFromActivity;
        if (dVar19 != null) {
            dVar19.observeAttribute(45, new BasePropertiesChangeViewModelObserver<Boolean>(getViewLifecycleOwner()) { // from class: com.apple.android.music.common.BaseActivityFragment.observeChangesForNavigationFragment.20
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(Boolean newExplicitSetting) {
                    BaseActivityFragment owner = BaseActivityFragment.this;
                    kotlin.jvm.internal.l.g(owner, "owner");
                    androidx.lifecycle.f0 store = owner.getViewModelStore();
                    androidx.lifecycle.e0.c factory = owner.getDefaultViewModelProviderFactory();
                    p374s3.a defaultViewModelCreationExtras = owner.getDefaultViewModelCreationExtras();
                    kotlin.jvm.internal.l.g(store, "store");
                    kotlin.jvm.internal.l.g(factory, "factory");
                    p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
                    p445vi.d dVarK = p287ni.a.k(ExplicitSettingViewModel.class);
                    String strH = dVarK.h();
                    if (strH == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    ExplicitSettingViewModel explicitSettingViewModel = (ExplicitSettingViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
                    boolean zC = p202ja.U.c();
                    if (explicitSettingViewModel.getCurrentExplicitSettingUsed() == null || !kotlin.jvm.internal.l.c(explicitSettingViewModel.getCurrentExplicitSettingUsed(), Boolean.valueOf(zC))) {
                        String unused = BaseActivityFragment.TAG;
                        explicitSettingViewModel.getCurrentExplicitSettingUsed();
                        explicitSettingViewModel.setCurrentExplicitSettingUsed(zC);
                        BaseActivityFragment.this.refreshViews();
                    }
                }
            });
        }
    }

    public void onAddToLibraryFailedMLEvent(AddToLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
        if (isFragmentFinishing() || getChildFragmentManager().Q() || getChildFragmentManager().H() == 0) {
            return false;
        }
        getChildFragmentManager().T();
        return true;
    }

    public void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundle;
        super.onCreate(savedInstanceState);
        getFloatingElementsViewModel().setContainerGradientsBaseColor(getFloatingElementsViewModel().getDefaultGradientBaseColor());
        this.mPlayerExpandedSubscriber = new o();
        this.mPlayerCollapsedSubscriber = new p();
        this.mPlayerSlideSubscriber = new q();
        initViewModels();
        parseInitialBundleArguments();
        this.storeHelper = new com.apple.android.music.utils.J0();
        C3551l0 c3551l0 = new C3551l0();
        c3551l0.f42610a = new HashSet();
        c3551l0.f42611b = new HashMap();
        c3551l0.f42612c = new Bundle();
        if (savedInstanceState != null && (bundle = savedInstanceState.getBundle("scroll_state_bundle")) != null) {
            for (String str : bundle.keySet()) {
                c3551l0.f42611b.put(str, bundle.getParcelable(str));
            }
        }
        this.scrollStateHolder = c3551l0;
        this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        kotlin.jvm.internal.l.g(menu, "menu");
        kotlin.jvm.internal.l.g(inflater, "inflater");
        menu.clear();
        if (getOptionsMenuLayout() != 0) {
            inflater.inflate(getOptionsMenuLayout(), menu);
        }
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        p089e.y yVarM0;
        Bundle bundle;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        p248lh.b.b().j(0, this.mPlayerExpandedSubscriber, false);
        p248lh.b.b().j(0, this.mPlayerCollapsedSubscriber, false);
        p248lh.b.b().j(0, this.mPlayerSlideSubscriber, false);
        if (this.playOnLaunchObserver != null) {
            androidx.lifecycle.H<Runnable> livePlayAction = onCreateView$lambda$10(androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(PlayerActivityViewModel.class), new r(), new s(), new t())).getLivePlayAction();
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            androidx.lifecycle.K<Runnable> k10 = this.playOnLaunchObserver;
            kotlin.jvm.internal.l.d(k10);
            livePlayAction.observe(viewLifecycleOwner, k10);
        }
        if (getOptionsMenuLayout() != 0) {
            setHasOptionsMenu(true);
        }
        C3551l0 c3551l0 = this.scrollStateHolder;
        if (c3551l0 != null && (bundle = c3551l0.f42612c) != null) {
            for (String str : bundle.keySet()) {
                c3551l0.f42611b.put(str, bundle.getParcelable(str));
            }
        }
        u uVar = new u();
        ActivityC2871t activity = getActivity();
        if (activity != null && (yVarM0 = activity.m0()) != null) {
            androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            yVarM0.a(viewLifecycleOwner2, uVar);
        }
        registerFavoriteUpdateListener();
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroy() {
        this.observeChangesFromActivity = null;
        this.fragmentAttributesReaderWriterInterface = null;
        this.activityLevelAttributesReaderInterface = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC1721r0 interfaceC1721r0 = this.notificationCenterJob;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "fragment view destroyed");
        }
        this.notificationCenterJob = null;
        if (this.mPlayerExpandedSubscriber != null) {
            p248lh.b.b().l(this.mPlayerExpandedSubscriber);
        }
        if (this.mPlayerCollapsedSubscriber != null) {
            p248lh.b.b().l(this.mPlayerCollapsedSubscriber);
        }
        if (this.mPlayerSlideSubscriber != null) {
            p248lh.b.b().l(this.mPlayerSlideSubscriber);
        }
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar != null && dVar != null) {
            dVar.clearAllObservers(this);
        }
        C3551l0 c3551l0 = this.scrollStateHolder;
        if (c3551l0 == null || c3551l0 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        c3551l0.f42612c = bundle;
        c3551l0.b(bundle);
    }

    public void onFragmentChange(boolean isHiddenStateChange) {
        if (getParentFragment() == null || (getParentFragment() instanceof NavHostFragment)) {
            onFragmentChange(this.fragmentAttributesReaderWriterInterface, getCallback(), isHiddenStateChange);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden || !isVisible()) {
            return;
        }
        refreshFloatingElementsState();
    }

    public void onNetworkConnectionStateChangeEvent() {
        androidx.lifecycle.f0 store = getViewModelStore();
        androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(BaseViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ((BaseViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).updateNetworkConnectionStatus();
        View view = this.errorPage;
        if (view == null || !kotlin.jvm.internal.l.c(view.getTag(), "NETWORK_ERROR_TAG")) {
            refreshViews();
        } else {
            reload();
        }
    }

    public void onPageContentReady(String pageUrl) {
        this.pageUrl = pageUrl;
        com.apple.android.music.metrics.c.i(this, this.pageEventExtraFields);
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar == null || cVar == null) {
            return;
        }
        cVar.notifyEvent(6);
    }

    public void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public void onRemoveItemFromPlaylistSuccessMLEvent(RemoveFromPlaylistSuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    public void onRemoveOfflineAvailableFailedMLEvent(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onResume() {
        super.onResume();
        if (isHidden() || !isVisible()) {
            return;
        }
        refreshFloatingElementsState();
    }

    public void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f svPlaylistSessionEvent) {
        String string;
        kotlin.jvm.internal.l.g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        if (svPlaylistSessionEvent.f37813a == com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG) {
            final OnDuplicatesDialogEvent onDuplicatesDialogEvent = (OnDuplicatesDialogEvent) svPlaylistSessionEvent;
            if (onDuplicatesDialogEvent.f37806c == 1) {
                string = getString(R.string.duplicates_message_one_of_one_dupe);
            } else {
                string = onDuplicatesDialogEvent.f37805b == 1 ? getString(R.string.duplicates_message_one_of_many_dupe) : getString(R.string.duplicates_message_many_of_many_dupe);
            }
            kotlin.jvm.internal.l.d(string);
            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C3368b.d(getString(R.string.button_add_again), new ViewOnClickListenerC1148a(onDuplicatesDialogEvent, 1)));
            C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(getString(R.string.button_skip), new View.OnClickListener() { // from class: com.apple.android.music.common.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseActivityFragment.onSVPlaylistSessionEvent$lambda$15(onDuplicatesDialogEvent, this, view);
                }
            }));
            cVarD.f40223a = null;
            cVarD.f40224b = string;
            cVarD.f40225c = arrayList;
            cVarD.f40226d = false;
            showCommonDialog(cVarD);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        C3551l0 c3551l0 = this.scrollStateHolder;
        if (c3551l0 == null || c3551l0 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        c3551l0.b(bundle);
        outState.putBundle("scroll_state_bundle", bundle);
    }

    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
        super.onStop();
        if (getF48986g0()) {
            N8.d metricImpressionLogger = getF26924a();
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            if (metricImpressionLogger == null) {
                return;
            }
            ArrayList arrayListF = metricImpressionLogger.f();
            if (arrayListF.isEmpty()) {
                return;
            }
            N8.j.c().d(new ImpressionEvent(this, arrayListF));
        }
    }

    public void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
    }

    public void onTitleViewScrolled(int targetViewId, float percentage) {
        I0.b bVar = this.titleScrollCallback;
        if (bVar == null || bVar == null) {
            return;
        }
        bVar.onTitleViewScrolled(targetViewId, percentage);
    }

    public void onUndoRemoveFromLibraryEvent(UndoRemoveFromLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeChangesForNavigationFragment();
        getFloatingElementsViewModel().isTopGradientVisible().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new F7.r(this, 6)));
        getFloatingElementsViewModel().isBottomGradientVisible().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new g1(this, 5)));
        getFloatingElementsViewModel().getContainerGradientsBaseColor().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new Sa.L(this, 4)));
        getFloatingElementsViewModel().getContainerTopGradientOverlayColor().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new Aa.a(this, 7)));
        getFloatingElementsViewModel().getContainerBottomGradientOverlayColor().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new S.M0(this, 7)));
        getFloatingElementsViewModel().getFloatingElementColorScheme().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new O4.D(this, 4)));
        getFloatingElementsViewModel().getSystemBarAppearance().observe(getViewLifecycleOwner(), new BaseActivityFragment$sam$androidx_lifecycle_Observer$0(new U5.N(this, 3)));
    }

    public final void popFragmentsInAddToPlaylist(Context context, int count) {
        for (int i10 = 0; i10 < count; i10++) {
            E1.M.g(this).f();
        }
    }

    public final void popUntilAddMusicFragment() {
        E1.M.g(this).g(R.id.action_add_music, false);
    }

    public void postAndNotifyActivityAttributeChange(int code, Object payload) {
        com.apple.android.music.viewmodel.c cVar;
        kotlin.jvm.internal.l.g(payload, "payload");
        if (shouldNotify() && (cVar = this.notifyActivityOfChanges) != null) {
            cVar.setAndPostAttributeChange(code, payload);
        }
    }

    @InterfaceC2824d
    public final void pushPlayActivityFeatureName(String featureName) {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("playActivityFeatureName")) {
            return;
        }
        arguments.getString("playActivityFeatureName");
    }

    public void refreshViews() {
        RecyclerView.f<?> adapter;
        if (getAdapter() == null || !adapterAllowsExternalRefresh() || (adapter = getAdapter()) == null) {
            return;
        }
        adapter.g();
    }

    public void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
    }

    public void reloadViews() {
        RecyclerView.f<?> adapter;
        if (getAdapter() == null || !adapterAllowsExternalRefresh() || (adapter = getAdapter()) == null) {
            return;
        }
        adapter.g();
    }

    public final void setActivityLevelAttributesReaderInterface(com.apple.android.music.viewmodel.a aVar) {
        this.activityLevelAttributesReaderInterface = aVar;
    }

    public final void setAddMusicMode(boolean isPlaylistAddToMusicMode) {
        notifyActivityOfEvent(69, Boolean.valueOf(isPlaylistAddToMusicMode));
    }

    public void setAndNotifyActivityAttributeChange(int code, Object payload) {
        com.apple.android.music.viewmodel.c cVar;
        if (shouldNotify() && (cVar = this.notifyActivityOfChanges) != null) {
            cVar.setAndNotifyAttributeChange(code, payload);
        }
    }

    public final void setDisplayOfflineBanner(final boolean offlineBannerDisplay) {
        final p308oi.a aVar = new p308oi.a() { // from class: com.apple.android.music.common.e
            @Override // p308oi.a
            public final Object invoke() {
                return BaseActivityFragment.setDisplayOfflineBanner$lambda$17(this.f41422a, offlineBannerDisplay);
            }
        };
        if (getViewLifecycleOwnerLiveData().getValue() != null) {
            aVar.invoke();
        } else {
            getViewLifecycleOwnerLiveData().observe(this, new androidx.lifecycle.K<androidx.lifecycle.C>() { // from class: com.apple.android.music.common.BaseActivityFragment.setDisplayOfflineBanner.1
                @Override // androidx.lifecycle.K
                public void onChanged(androidx.lifecycle.C value) {
                    kotlin.jvm.internal.l.g(value, "value");
                    BaseActivityFragment.this.getViewLifecycleOwnerLiveData().removeObserver(this);
                    aVar.invoke();
                }
            });
        }
    }

    public final void setDownloadedMusicMode(boolean downloadedMusicMode) {
        notifyActivityOfEvent(70, Boolean.valueOf(downloadedMusicMode));
    }

    public final void setEditSessionBannerText() {
        if (getPlaylistSession() != null) {
            J9.a playlistSession = getPlaylistSession();
            setAndNotifyActivityAttributeChange(46, playlistSession != null ? Integer.valueOf(playlistSession.z().a()) : null);
            J9.a playlistSession2 = getPlaylistSession();
            writeAttribute(46, playlistSession2 != null ? Integer.valueOf(playlistSession2.z().a()) : null);
        }
    }

    public void setIsShowLibrarySectionEditMode(boolean editMode) {
        notifyActivityOfEvent(71, Boolean.valueOf(editMode));
    }

    public final void setObserveChangesFromPlayer(com.apple.android.music.viewmodel.d dVar) {
        this.observeChangesFromPlayer = dVar;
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

    @InterfaceC2824d
    public final void setPlayActivityFeatureName(String featureName) {
        kotlin.jvm.internal.l.g(featureName, "featureName");
    }

    public final void setPlayerLevelAttributesReaderInterface(com.apple.android.music.viewmodel.a aVar) {
        this.playerLevelAttributesReaderInterface = aVar;
    }

    public final void setShowOfflineBanner(boolean z10) {
        this.showOfflineBanner = z10;
    }

    public final void setTitleScrollCallback(I0.b callback) {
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
                p144gc.d dVarD = p144gc.d.d();
                Context context = getContext();
                dVarD.getClass();
                p144gc.d.i(context);
                return false;
            }
            if (!item.isExplicit() || p202ja.U.c()) {
                return true;
            }
            item.getTitle();
            item.getId();
            ActivityC2871t activity = getActivity();
            if (activity != null && !activity.isFinishing()) {
                shouldAllowPreviewPlayForItem$lambda$18(androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class), new y(), new z(), new A())).notifyEvent(14, Boolean.TRUE);
            }
        }
        return false;
    }

    public boolean shouldNotify() {
        if (getActivity() == null || !(getActivity() instanceof TopNavigationActivity)) {
            return false;
        }
        ActivityC2871t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if ((topNavigationActivity != null ? topNavigationActivity.Z0() : null) != this) {
            ActivityC2871t activity2 = getActivity();
            TopNavigationActivity topNavigationActivity2 = activity2 instanceof TopNavigationActivity ? (TopNavigationActivity) activity2 : null;
            if ((topNavigationActivity2 != null ? topNavigationActivity2.Y0() : null) != this) {
                return false;
            }
        }
        Bundle arguments = getArguments();
        return arguments == null || !DialogHostFragmentKt.c(arguments);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void showCommonDialog(C3368b.c builder) {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            cVar.notifyEvent(17, builder);
        }
    }

    public final void showContextualUpsell(MediaEntity entity) {
        CommerceUIPageEventPayload commerceUIPageEventPayload = new CommerceUIPageEventPayload();
        commerceUIPageEventPayload.f51550a = "contextualUpsell";
        commerceUIPageEventPayload.f51551b = null;
        commerceUIPageEventPayload.f51552c = null;
        commerceUIPageEventPayload.f51553d = entity;
        notifyActivityOfEvent(15, commerceUIPageEventPayload);
    }

    public final void showUpsell() {
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    public final void startActivityOrFragment(Intent intent, int resultCode) {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            p225kc.b bVar = new p225kc.b();
            bVar.f62817a = resultCode;
            bVar.f62818b = intent;
            cVar.notifyEvent(52, bVar);
        }
    }

    public void updateItemAt(int position, CollectionItemView item) {
        Objects.toString(item);
        if (item instanceof M9.t) {
            Objects.toString(((M9.t) item).f12369a.getProfileImage());
        }
    }

    public void updateLikedState(ItemLoveSuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    public boolean useWidescreenLayout() {
        return getResources().getBoolean(R.bool.is_tablet);
    }

    public void v0() {
        isDownloadedMusicMode();
    }

    public final void writeAttribute(int attributeCode, Object payload) {
        com.apple.android.music.viewmodel.b bVar = this.fragmentAttributesReaderWriterInterface;
        if (bVar == null || bVar == null) {
            return;
        }
        bVar.setAttributeValue(attributeCode, payload);
    }

    public final void configureTooltipPointer(Bf.n nVar, View view, View view2) {
        configureTooltipPointer$default(this, nVar, view, view2, null, 8, null);
    }

    public final void notifyActivityOfEvent(int code, Object payload) {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            cVar.notifyEvent(code, payload);
        }
    }

    public final void configureTooltipPointer(Bf.n tooltipShape, View tooltipRootView, View anchorView, p252m1.A anchorCoordinates) {
        float f10;
        float fA;
        if (tooltipShape == null || tooltipRootView == null) {
            return;
        }
        if (anchorView == null && anchorCoordinates == null) {
            return;
        }
        Bf.f fVar = tooltipShape.getShapeAppearanceModel().f1356i;
        kotlin.jvm.internal.l.f(fVar, "getTopEdge(...)");
        boolean z10 = fVar instanceof V7.a;
        if (z10) {
            f10 = ((V7.a) fVar).f23513b;
        } else {
            f10 = fVar instanceof C4010b ? ((C4010b) fVar).f47699a : 0.0f;
        }
        if (f10 < 0.0f) {
            if (anchorView != null) {
                int[] iArr = new int[2];
                anchorView.getLocationOnScreen(iArr);
                fA = (((anchorView.getWidth() - anchorView.getPaddingStart()) - anchorView.getPaddingEnd()) / 2.0f) + iArr[0] + anchorView.getPaddingLeft();
            } else if (anchorCoordinates == null) {
                return;
            } else {
                fA = (((int) (anchorCoordinates.a() >> 32)) / 2.0f) + Float.intBitsToFloat((int) (anchorCoordinates.y(0L) >> 32));
            }
            float fA2 = tooltipShape.getShapeAppearanceModel().f1352e.a(new RectF());
            int paddingLeft = tooltipRootView.getPaddingLeft();
            int[] iArr2 = new int[2];
            tooltipRootView.getLocationOnScreen(iArr2);
            float f11 = ((fA - fA2) - paddingLeft) - iArr2[0];
            if (z10) {
                ((V7.a) fVar).f23513b = f11;
            } else if (fVar instanceof C4010b) {
                ((C4010b) fVar).f47699a = f11;
            }
            tooltipShape.setShapeAppearanceModel(tooltipShape.getShapeAppearanceModel());
        }
    }

    public final <T> T getAttribute(int attributeCode, Class<T> expectedValue, T defaultValue) {
        com.apple.android.music.viewmodel.b bVar = this.fragmentAttributesReaderWriterInterface;
        if (bVar != null) {
            return (T) bVar.getAttributeValue(attributeCode, expectedValue, defaultValue);
        }
        return null;
    }

    public void onFragmentChange(com.apple.android.music.viewmodel.a fragmentAttributesReaderWriterInterface, I0.b callback, boolean isHiddenStateChange) {
        if (fragmentAttributesReaderWriterInterface == null) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        Object attributeValue = fragmentAttributesReaderWriterInterface.getAttributeValue(28, Boolean.class, bool);
        kotlin.jvm.internal.l.e(attributeValue, "null cannot be cast to non-null type kotlin.Boolean");
        setToolbarCollapseViewVisible(((Boolean) attributeValue).booleanValue());
        Object attributeValue2 = fragmentAttributesReaderWriterInterface.getAttributeValue(47, Boolean.class, bool);
        kotlin.jvm.internal.l.f(attributeValue2, "getAttributeValue(...)");
        setDisplayOfflineBanner(((Boolean) attributeValue2).booleanValue());
        p225kc.a aVar = (p225kc.a) fragmentAttributesReaderWriterInterface.getAttributeValue(29, p225kc.a.class, getDefaultConfigCollapsingToolbarPayload());
        aVar.f62815f = p202ja.Y.f();
        initializeToolbarCollapseViewVisible(aVar);
        if (isHiddenStateChange) {
            com.apple.android.music.metrics.c.i(this, null);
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

    @Override // com.apple.android.music.common.fragment.C3464a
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

package com.apple.android.music.collection.mediaapi.controller;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.AbstractC9453v;
import androidx.recyclerview.widget.C9436e;
import androidx.recyclerview.widget.C9444m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.C9541b;
import androidx.viewpager2.widget.ViewPager2;
import bi.C10075n;
import bi.C10085x;
import bi.C10087z;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.C10447q;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.C10552D0;
import com.apple.android.music.C10557E0;
import com.apple.android.music.C10599W;
import com.apple.android.music.C12565k1;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.player.fragment.C13817z0;
import com.apple.android.music.search.fragments.viewpager.ViewOnFocusChangeListenerC14730m;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p122Fd.C1415b;
import p149Gj.C1709B;
import p151H0.C1852h;
import p196J4.C2565F0;
import p196J4.C2570G0;
import p196J4.C2580I0;
import p196J4.C2756o3;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p292Nj.C4060K;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4853a0;
import p355Qj.C4873k0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4864g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p641fc.C18447d;
import p712ja.C19403T0;
import p776n7.C20765a;
import p792o7.C21066I;
import p792o7.C21069L;
import p792o7.C21071N;
import p792o7.InterfaceC21067J;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p828q7.AbstractC21862f;
import p828q7.C21861e;
import p828q7.C21863g;
import p829q8.AbstractC21940E2;
import p829q8.AbstractC22138Pd;
import p829q8.AbstractC22512l3;
import p829q8.AbstractC22638sa;
import p943x2.C24867K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\b\t*\u0002y\u007f\b\u0007\u0018\u0000 \u0082\u00012\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\b\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u0017\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J9\u0010+\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J%\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\"\u0010C\u001a\u0004\u0018\u00010\u001c2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ER\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010GR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010T\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010_\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010gR\u0016\u0010h\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010_R\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\"\u0010n\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010_\u001a\u0004\bo\u0010d\"\u0004\bp\u0010fR\"\u0010q\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010_\u001a\u0004\br\u0010d\"\u0004\bs\u0010fR\"\u0010t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010i\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\"\u0010}\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00030|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0087\u0001"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "", "Landroid/content/Context;", "ctx", "Lo7/J;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "playlistPresenter", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "selectedItemsPositionIndex", "playlistTitle", "buildModels", "(Ljava/util/Set;Ljava/lang/String;)V", "savePlaylistExpression", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageFileName", "Landroid/graphics/Bitmap;", "composeViewBitmap", "cacheExpressionArtwork", "(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "artworkFileName", "getCoverArtworkBitmap", "cleanup", "()V", "LJ9/a;", "data", "title", "", "colors", "Ln7/a$d;", "initState", "buildModelsNewPlaylist", "(LJ9/a;Ljava/lang/String;Ljava/util/List;Ln7/a$d;)V", "Lcom/apple/android/music/common/views/CustomEditText;", "titleEditText", "registerTitleChangesListener", "(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "createTabLayout", "(Lcom/google/android/material/tabs/TabLayout;)V", "Ln7/a$a;", "artworkCover", "adapterColors", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getRecipeForPosition", "(Ln7/a$a;Ljava/util/List;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lfc/d;", "expression9", "awaitExpression9Bitmap", "(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lo7/J;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "coverViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/google/android/material/tabs/c;", "artworkTabLayoutMediator", "Lcom/google/android/material/tabs/c;", "selectedItems", "Ljava/util/Set;", "getSelectedItems", "()Ljava/util/Set;", "setSelectedItems", "(Ljava/util/Set;)V", "session", "LJ9/a;", "getSession", "()LJ9/a;", "setSession", "(LJ9/a;)V", "Lcom/apple/android/music/mediaapi/models/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "Lcom/apple/android/music/mediaapi/models/Playlist;", "", "isPlaylistCollaborator", "Z", "firstItemId", "Ljava/lang/String;", "newPlaylistLook", "getNewPlaylistLook", "()Z", "setNewPlaylistLook", "(Z)V", "Ljava/util/List;", "currentGeneratedArt", "I", "isEditTextFocused", "LNj/r0;", "titleEditListenerJob", "LNj/r0;", "hidePublicSwitch", "getHidePublicSwitch", "setHidePublicSwitch", "shouldUpdateHeaderOnly", "getShouldUpdateHeaderOnly", "setShouldUpdateHeaderOnly", "RV_POSITION_ADJUSTMENT", "getRV_POSITION_ADJUSTMENT", "()I", "setRV_POSITION_ADJUSTMENT", "(I)V", "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k", "descTextWatcher", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;", "", "mDuplicateIds", "Ljava/util/Map;", "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m", "mModelBuildLstnr", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;", "Companion", "d", CarrierLinkQueryParameters.ADAM_ID, "c", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewPlaylistPageController extends Typed2EpoxyController<Set<? extends Integer>, String> {
    public static final int $stable = 8;
    private static final String DISCOVERY_OFF_TARGET_ID = "discoveryOff";
    private static final String DISCOVERY_ON_TARGET_ID = "discoveryOn";
    private static final long EXPRESSION_9_BITMAP_TIMEOUT_MS = 3000;
    private volatile int RV_POSITION_ADJUSTMENT;
    private C17681c artworkTabLayoutMediator;
    private final InterfaceC21067J callbacks;
    private List<String> colors;
    private ViewPager2 coverViewPager;
    private final Context ctx;
    private int currentGeneratedArt;
    private final C10705k descTextWatcher;
    private String firstItemId;
    private volatile boolean hidePublicSwitch;
    private boolean isEditTextFocused;
    private boolean isPlaylistCollaborator;
    private final Map<String, Integer> mDuplicateIds;
    private C10707m mModelBuildLstnr;
    private boolean newPlaylistLook;
    private Playlist playlist;
    private final C10746b playlistPresenter;
    public Set<Integer> selectedItems;
    public InterfaceC2854a session;
    private volatile boolean shouldUpdateHeaderOnly;
    private InterfaceC4124r0 titleEditListenerJob;
    private final NewPlaylistViewModel viewModel;
    private static final String TAG = C19965G.f64588a.mo26494b(NewPlaylistPageController.class).mo26515i();

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10695a extends C9444m.e<C20765a.a> {
        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: a */
        public final boolean mo13735a(C20765a.a aVar, C20765a.a aVar2) {
            C20765a.a oldItem = aVar;
            C20765a.a newItem = aVar2;
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            return C19981l.m26521c(oldItem.f67420a, newItem.f67420a) && C19981l.m26521c(oldItem.f67424e, newItem.f67424e) && C19981l.m26521c(oldItem.f67422c, newItem.f67422c) && C19981l.m26521c(oldItem.f67428i, newItem.f67428i);
        }

        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: b */
        public final boolean mo13736b(C20765a.a aVar, C20765a.a aVar2) {
            C20765a.a oldItem = aVar;
            C20765a.a newItem = aVar2;
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            return oldItem.f67421b == newItem.f67421b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class C10696b extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final AbstractC21940E2 f39627u;

        public C10696b(AbstractC21940E2 abstractC21940E2) {
            super(abstractC21940E2.f31017d);
            this.f39627u = abstractC21940E2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class C10697c extends AbstractC9453v<C20765a.a, C10696b> {

        /* JADX INFO: renamed from: e */
        public List<String> f39629e;

        /* JADX INFO: renamed from: f */
        public C20765a.d f39630f;

        /* JADX INFO: renamed from: g */
        public String[] f39631g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ NewPlaylistPageController f39632h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10697c(NewPlaylistPageController newPlaylistPageController, List<String> colors, C20765a.d initState, String[] strArr) {
            super(new C10695a());
            C19981l.m26525g(colors, "colors");
            C19981l.m26525g(initState, "initState");
            this.f39632h = newPlaylistPageController;
            this.f39629e = colors;
            this.f39630f = initState;
            this.f39631g = strArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: f */
        public final int mo10768f(int i10) {
            return R.layout.cover_expression_holder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: l */
        public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
            C10696b c10696b = (C10696b) abstractC9399D;
            int size = this.f34113d.f33907f.size();
            NewPlaylistPageController newPlaylistPageController = this.f39632h;
            if (i10 < size || newPlaylistPageController.isPlaylistCollaborator) {
                C20765a.a aVarM13786w = m13786w(i10);
                C19981l.m26524f(aVarM13786w, "getItem(...)");
                C20765a.a aVar = aVarM13786w;
                String unused = NewPlaylistPageController.TAG;
                aVar.toString();
                List<String> list = aVar.f67428i;
                Objects.toString(list);
                AbstractC21940E2 abstractC21940E2 = c10696b.f39627u;
                ComposeView composeView = abstractC21940E2.f71548b0;
                C19981l.m26524f(composeView, "composeView");
                if (aVar.f67427h != null) {
                    composeView.setContent(new C1852h(-1181904234, new C10747c(aVar), true));
                    composeView.setVisibility(0);
                } else {
                    composeView.m28173d();
                    composeView.setVisibility(8);
                    abstractC21940E2.mo28595o0(aVar.f67424e);
                    abstractC21940E2.mo28596p0(aVar.f67425f);
                    if (aVar.f67429j) {
                        abstractC21940E2.mo28597q0(NewPlaylistPageController.this.ctx.getDrawable(R.drawable.playlist_photo_take_drawable));
                    } else {
                        abstractC21940E2.mo28597q0(aVar.f67426g);
                    }
                    abstractC21940E2.setImageUrls(list != null ? (String[]) list.toArray(new String[0]) : null);
                }
                abstractC21940E2.setTitle(aVar.f67420a);
                abstractC21940E2.mo28598r0(aVar.f67423d);
                abstractC21940E2.m11694n();
                CustomTextView playlistTitleTextview = abstractC21940E2.f71550d0;
                C19981l.m26524f(playlistTitleTextview, "playlistTitleTextview");
                playlistTitleTextview.setVisibility((i10 != 0 || newPlaylistPageController.isPlaylistCollaborator) ? 0 : 8);
                if (i10 <= 0 || newPlaylistPageController.isPlaylistCollaborator) {
                    return;
                }
                playlistTitleTextview.setLetterSpacing(-0.034f);
                float dimension = playlistTitleTextview.getContext().getResources().getDimension(R.dimen.artwork_container_size);
                ViewGroup.LayoutParams layoutParams = playlistTitleTextview.getLayoutParams();
                float marginStart = dimension - (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
                ViewGroup.LayoutParams layoutParams2 = playlistTitleTextview.getLayoutParams();
                playlistTitleTextview.measure(View.MeasureSpec.makeMeasureSpec((int) (marginStart - (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0)), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                String unused2 = NewPlaylistPageController.TAG;
                playlistTitleTextview.getText().length();
                playlistTitleTextview.getTextSize();
                CharSequence text = playlistTitleTextview.getText();
                playlistTitleTextview.getMeasuredHeight();
                Objects.toString(text);
                if (playlistTitleTextview.getText().length() <= 30) {
                    playlistTitleTextview.setTextSize(playlistTitleTextview.getContext().getResources().getDimension(R.dimen.artwork_cover_textsize_1));
                    playlistTitleTextview.setLineSpacing(playlistTitleTextview.getContext().getResources().getDimension(R.dimen.artwork_cover_linespacing_1), 1.0f);
                } else {
                    playlistTitleTextview.setTextSize(playlistTitleTextview.getContext().getResources().getDimension(R.dimen.artwork_cover_textsize_2));
                    playlistTitleTextview.setLineSpacing(playlistTitleTextview.getContext().getResources().getDimension(R.dimen.artwork_cover_linespacing_2), 1.0f);
                }
                playlistTitleTextview.setTextAlignment(C15506L0.m19366a(playlistTitleTextview.getText().toString()) ? 6 : 5);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: n */
        public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
            AbstractC21940E2 abstractC21940E2 = (AbstractC21940E2) C8878g.m11715d(LayoutInflater.from(viewGroup.getContext()), i10, viewGroup, false, C8878g.f31039b);
            C19981l.m26522d(abstractC21940E2);
            return this.f39632h.new C10696b(abstractC21940E2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", m24904f = "NewPlaylistPageController.kt", m24905l = {771}, m24906m = "awaitExpression9Bitmap")
    public static final class C10699e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C18447d f39633a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f39634b;

        /* JADX INFO: renamed from: d */
        public int f39636d;

        public C10699e(Continuation<? super C10699e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f39634b = obj;
            this.f39636d |= Integer.MIN_VALUE;
            return NewPlaylistPageController.this.awaitExpression9Bitmap(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$awaitExpression9Bitmap$bitmap$1", m24904f = "NewPlaylistPageController.kt", m24905l = {772}, m24906m = "invokeSuspend")
    public static final class C10700f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39637a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18447d f39638b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10700f(C18447d c18447d, Continuation<? super C10700f> continuation) {
            super(2, continuation);
            this.f39638b = c18447d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10700f(this.f39638b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Bitmap> continuation) {
            return ((C10700f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39637a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C4853a0 c4853a0 = new C4853a0(this.f39638b.getOnBitmapGenerated());
            this.f39637a = 1;
            Object objM16692v = C12947Q0.m16692v(c4853a0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10701g implements InterfaceC10411b0<C10599W, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39640b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List<String> f39641c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20765a.d f39642d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19964F<String[]> f39643e;

        public C10701g(String str, List<String> list, C20765a.d dVar, C19964F<String[]> c19964f) {
            this.f39640b = str;
            this.f39641c = list;
            this.f39642d = dVar;
            this.f39643e = c19964f;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22512l3 abstractC22512l3 = viewDataBinding instanceof AbstractC22512l3 ? (AbstractC22512l3) viewDataBinding : null;
            if (abstractC22512l3 != null) {
                NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
                newPlaylistPageController.coverViewPager = abstractC22512l3.f74550X;
                ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
                if (viewPager2 != null) {
                    viewPager2.setOrientation(0);
                }
                ViewPager2 viewPager3 = newPlaylistPageController.coverViewPager;
                if (viewPager3 != null) {
                    viewPager3.setOffscreenPageLimit(1);
                }
                ViewPager2 viewPager4 = newPlaylistPageController.coverViewPager;
                View childAt = viewPager4 != null ? viewPager4.getChildAt(0) : null;
                RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                if (recyclerView != null) {
                    int dimensionPixelSize = (((!C15557f1.m19406j(recyclerView.getContext()) ? C15557f1.m19403g().widthPixels : recyclerView.getResources().getDimensionPixelSize(R.dimen.dialog_flow_container_width)) - newPlaylistPageController.callbacks.getDecorViewHorizontalPadding()) - recyclerView.getResources().getDimensionPixelSize(R.dimen.imageview_container_size)) / 2;
                    recyclerView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                    recyclerView.setClipToPadding(false);
                }
                NewPlaylistViewModel newPlaylistViewModel = newPlaylistPageController.viewModel;
                C20765a c20765a = C20765a.f67419a;
                Context applicationContext = newPlaylistPageController.ctx.getApplicationContext();
                C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                InterfaceC2854a session = newPlaylistPageController.getSession();
                C19964F<String[]> c19964f = this.f39643e;
                String[] strArr = c19964f.f64587a;
                List listM14379m0 = strArr != null ? C10075n.m14379m0(strArr) : null;
                boolean z10 = newPlaylistPageController.isPlaylistCollaborator;
                c20765a.getClass();
                String str = this.f39640b;
                List<String> list = this.f39641c;
                C20765a.d dVar = this.f39642d;
                newPlaylistViewModel.setCoversList(C20765a.m27360d(applicationContext, str, list, session, dVar, null, listM14379m0, z10));
                C13817z0 c13817z0 = new C13817z0(newPlaylistPageController, dVar, abstractC22512l3, 1);
                ViewPager2 viewPager5 = newPlaylistPageController.coverViewPager;
                if ((viewPager5 != null ? viewPager5.getAdapter() : null) == null) {
                    C10697c c10697c = new C10697c(newPlaylistPageController, list, dVar, c19964f.f64587a);
                    ViewPager2 viewPager6 = newPlaylistPageController.coverViewPager;
                    if (viewPager6 != null) {
                        viewPager6.setAdapter(c10697c);
                    }
                    c13817z0.invoke();
                    c10697c.mo13787x(newPlaylistPageController.viewModel.getCoversList());
                    ViewPager2 viewPager7 = newPlaylistPageController.coverViewPager;
                    if (viewPager7 != null) {
                        viewPager7.m13904b(new C10748d(dVar, newPlaylistPageController));
                    }
                } else {
                    ViewPager2 viewPager8 = newPlaylistPageController.coverViewPager;
                    RecyclerView.AbstractC9405f adapter = viewPager8 != null ? viewPager8.getAdapter() : null;
                    C10697c c10697c2 = adapter instanceof C10697c ? (C10697c) adapter : null;
                    if (!list.equals(c10697c2 != null ? c10697c2.f39629e : null) || dVar != c10697c2.f39630f || c10697c2.f39631g != c19964f.f64587a) {
                        if (c10697c2 != null) {
                            c10697c2.f39629e = list;
                        }
                        if (c10697c2 != null) {
                            c10697c2.f39630f = dVar;
                        }
                        if (c10697c2 != null) {
                            c10697c2.f39631g = c19964f.f64587a;
                        }
                        c13817z0.invoke();
                    }
                    if (c10697c2 != null) {
                        c10697c2.mo13787x(newPlaylistPageController.viewModel.getCoversList());
                    }
                }
                TabLayout editplaylistArtworkTablayout = abstractC22512l3.f74551Y;
                C19981l.m26524f(editplaylistArtworkTablayout, "editplaylistArtworkTablayout");
                if (newPlaylistPageController.coverViewPager != null) {
                    newPlaylistPageController.createTabLayout(editplaylistArtworkTablayout);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$buildModelsNewPlaylist$2$1$1$1", m24904f = "NewPlaylistPageController.kt", m24905l = {469}, m24906m = "invokeSuspend")
    public static final class C10702h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39644a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CustomEditText f39646c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10702h(CustomEditText customEditText, Continuation<? super C10702h> continuation) {
            super(2, continuation);
            this.f39646c = customEditText;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistPageController.this.new C10702h(this.f39646c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10702h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39644a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f39644a = 1;
                if (NewPlaylistPageController.this.registerTitleChangesListener(this.f39646c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$buildModelsNewPlaylist$2$1$1$3", m24904f = "NewPlaylistPageController.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIST}, m24906m = "invokeSuspend")
    public static final class C10703i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39647a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CustomEditText f39649c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10703i(CustomEditText customEditText, Continuation<? super C10703i> continuation) {
            super(2, continuation);
            this.f39649c = customEditText;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistPageController.this.new C10703i(this.f39649c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10703i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39647a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f39647a = 1;
                if (NewPlaylistPageController.this.registerTitleChangesListener(this.f39649c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", m24904f = "NewPlaylistPageController.kt", m24905l = {788}, m24906m = "cacheExpressionArtwork")
    public static final class C10704j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public NewPlaylistPageController f39650a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f39651b;

        /* JADX INFO: renamed from: d */
        public int f39653d;

        public C10704j(Continuation<? super C10704j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f39651b = obj;
            this.f39653d |= Integer.MIN_VALUE;
            return NewPlaylistPageController.this.cacheExpressionArtwork(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$getCoverArtworkBitmap$2", m24904f = "NewPlaylistPageController.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C10706l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f39656b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Bitmap f39657c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10706l(String str, Bitmap bitmap, Continuation<? super C10706l> continuation) {
            super(2, continuation);
            this.f39656b = str;
            this.f39657c = bitmap;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistPageController.this.new C10706l(this.f39656b, this.f39657c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C10706l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            int currentItem;
            RecyclerView.AbstractC9413n layoutManager;
            View viewMo13383E;
            int iE;
            Bitmap bitmapM19454v;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
            ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
            if (viewPager2 != null && (currentItem = viewPager2.getCurrentItem()) != 0) {
                RecyclerView.AbstractC9405f adapter = viewPager2.getAdapter();
                C10697c c10697c = adapter instanceof C10697c ? (C10697c) adapter : null;
                if (c10697c != null) {
                    C20765a.a aVar = (C20765a.a) c10697c.f34113d.f33907f.get(currentItem);
                    File file = new File(newPlaylistPageController.ctx.getCacheDir(), this.f39656b);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (aVar.f67421b > 0) {
                        View viewM30968a = C24867K.m30968a(viewPager2);
                        RecyclerView recyclerView = viewM30968a instanceof RecyclerView ? (RecyclerView) viewM30968a : null;
                        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (viewMo13383E = layoutManager.mo13383E(currentItem)) != null) {
                            View viewFindViewById = viewMo13383E.findViewById(R.id.artwork_container_view);
                            C19981l.m26524f(viewFindViewById, "findViewById(...)");
                            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                            int dimensionPixelSize = newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
                            int dimensionPixelSize2 = newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
                            C15566i1 c15566i1 = C15566i1.f52682b;
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize2, Bitmap.Config.ARGB_8888);
                            C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.drawColor(-1);
                            int childCount = viewGroup.getChildCount();
                            for (int i10 = 0; i10 < childCount; i10++) {
                                View childAt = viewGroup.getChildAt(i10);
                                if (childAt instanceof ComposeView) {
                                    Bitmap bitmap = this.f39657c;
                                    bitmapM19454v = bitmap != null ? bitmap.copy(Bitmap.Config.ARGB_8888, true) : null;
                                } else {
                                    C19981l.m26522d(childAt);
                                    C15566i1.f52682b.getClass();
                                    bitmapM19454v = C15566i1.m19454v(childAt, dimensionPixelSize, dimensionPixelSize2);
                                }
                                if (bitmapM19454v != null) {
                                    canvas.drawBitmap(bitmapM19454v, 0.0f, 0.0f, (Paint) null);
                                }
                            }
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                return Uri.fromFile(file).toString();
                            } catch (FileNotFoundException e10) {
                                iE = Log.e(NewPlaylistPageController.TAG, "getCoverArtworkBitmap(): unable to save artwork bitmap to file", e10);
                                C4060K.m6151c(iE);
                                return null;
                            } catch (IOException e11) {
                                iE = Log.e(NewPlaylistPageController.TAG, "getCoverArtworkBitmap(): unable to save artwork bitmap to file", e11);
                                C4060K.m6151c(iE);
                                return null;
                            } catch (Exception e12) {
                                iE = Log.e(NewPlaylistPageController.TAG, "getCoverArtworkBitmap: exception - unable to save artwork bitmap to file ", e12);
                                C4060K.m6151c(iE);
                                return null;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10707m implements InterfaceC10413c0 {
        public C10707m() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            String unused = NewPlaylistPageController.TAG;
            NewPlaylistPageController.this.mDuplicateIds.clear();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$registerTitleChangesListener$2", m24904f = "NewPlaylistPageController.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C10708n extends AbstractC18781i implements InterfaceC21237p<String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f39659a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CustomEditText f39661c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10708n(CustomEditText customEditText, Continuation<? super C10708n> continuation) {
            super(2, continuation);
            this.f39661c = customEditText;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C10708n c10708n = NewPlaylistPageController.this.new C10708n(this.f39661c, continuation);
            c10708n.f39659a = obj;
            return c10708n;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((C10708n) create(str, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            String str = (String) this.f39659a;
            String unused = NewPlaylistPageController.TAG;
            NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
            newPlaylistPageController.viewModel.getUserPlaylistTitle();
            if (!C19981l.m26521c(str, newPlaylistPageController.viewModel.getUserPlaylistTitle())) {
                newPlaylistPageController.viewModel.setUserPlaylistTitle(String.valueOf(this.f39661c.getText()));
                newPlaylistPageController.callbacks.titleWasChanged(newPlaylistPageController.viewModel.getUserPlaylistTitle());
                newPlaylistPageController.setData(newPlaylistPageController.getSelectedItems(), newPlaylistPageController.viewModel.getUserPlaylistTitle());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", m24904f = "NewPlaylistPageController.kt", m24905l = {728, 734}, m24906m = "savePlaylistExpression")
    public static final class C10709o extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public NewPlaylistPageController f39662a;

        /* JADX INFO: renamed from: b */
        public String f39663b;

        /* JADX INFO: renamed from: c */
        public C18447d f39664c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f39665d;

        /* JADX INFO: renamed from: f */
        public int f39667f;

        public C10709o(Continuation<? super C10709o> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f39665d = obj;
            this.f39667f |= Integer.MIN_VALUE;
            return NewPlaylistPageController.this.savePlaylistExpression(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPlaylistPageController(Context ctx, InterfaceC21067J callbacks, C10746b playlistPresenter, NewPlaylistViewModel viewModel) {
        super(C10447q.m14964a(), C10447q.m14964a());
        C19981l.m26525g(ctx, "ctx");
        C19981l.m26525g(callbacks, "callbacks");
        C19981l.m26525g(playlistPresenter, "playlistPresenter");
        C19981l.m26525g(viewModel, "viewModel");
        this.ctx = ctx;
        this.callbacks = callbacks;
        this.playlistPresenter = playlistPresenter;
        this.viewModel = viewModel;
        this.colors = C10085x.f36819a;
        this.currentGeneratedArt = -1;
        this.RV_POSITION_ADJUSTMENT = 3;
        this.descTextWatcher = new C10705k();
        this.mDuplicateIds = new LinkedHashMap();
        this.mModelBuildLstnr = new C10707m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitExpression9Bitmap(ViewPager2 viewPager2, C18447d c18447d, Continuation<? super Bitmap> continuation) {
        C10699e c10699e;
        if (continuation instanceof C10699e) {
            c10699e = (C10699e) continuation;
            int i10 = c10699e.f39636d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10699e.f39636d = i10 - Integer.MIN_VALUE;
            } else {
                c10699e = new C10699e(continuation);
            }
        } else {
            c10699e = new C10699e(continuation);
        }
        Object objM6185d = c10699e.f39634b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10699e.f39636d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6185d);
                if (!viewPager2.isAttachedToWindow()) {
                    return null;
                }
                c18447d.f59633k.setValue(null);
                c18447d.m24590j(true);
                C10700f c10700f = new C10700f(c18447d, null);
                c10699e.f39633a = c18447d;
                c10699e.f39636d = 1;
                objM6185d = C4076S0.m6185d(EXPRESSION_9_BITMAP_TIMEOUT_MS, c10700f, c10699e);
                if (objM6185d == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c18447d = c10699e.f39633a;
                C8541r.m11034b(objM6185d);
            }
            Bitmap bitmap = (Bitmap) objM6185d;
            c18447d.m24590j(false);
            c18447d.f59633k.setValue(null);
            return bitmap;
        } catch (Throwable th2) {
            c18447d.m24590j(false);
            c18447d.f59633k.setValue(null);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v65, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.String[]] */
    private final void buildModelsNewPlaylist(InterfaceC2854a data, String title, List<String> colors, C20765a.d initState) {
        String str;
        String name;
        String artistName;
        Long durationInMillis;
        Boolean isPlaying;
        String artistName2;
        String name2;
        Boolean boolValueOf;
        Pair pair;
        Attributes attributes;
        if (title == null || title.length() == 0) {
            String string = this.ctx.getString(R.string.playlist_default_title);
            C19981l.m26522d(string);
            str = string;
        } else {
            str = title;
        }
        C10599W c10599w = new C10599W();
        c10599w.m14988p("artwork_viewpager");
        c10599w.m14991t();
        c10599w.f39391l = str;
        boolean z10 = this.isPlaylistCollaborator;
        c10599w.m14991t();
        c10599w.f39389H = z10;
        c10599w.m14991t();
        c10599w.f39393y = colors;
        C19964F c19964f = new C19964F();
        if (initState == C20765a.d.CUSTOM_ARTWORK) {
            String playlistProperty = getSession().getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL);
            if (playlistProperty == null || playlistProperty.length() == 0) {
                playlistProperty = this.viewModel.getPlaylistImageUrl();
            }
            if (playlistProperty != null) {
                c19964f.f64587a = new String[]{playlistProperty};
            }
        } else if (initState == C20765a.d.FOUR_UP) {
            if (this.viewModel.getPlaylistImageUrls() == null) {
                String playlistImageUrl = this.viewModel.getPlaylistImageUrl();
                if (playlistImageUrl != null) {
                    c19964f.f64587a = new String[]{playlistImageUrl};
                }
            } else {
                c19964f.f64587a = this.viewModel.getPlaylistImageUrls();
            }
        }
        T t9 = c19964f.f64587a;
        if (t9 != 0) {
            c10599w.m14991t();
            c10599w.f39392x = (String[]) t9;
        }
        C10701g c10701g = new C10701g(str, colors, initState, c19964f);
        c10599w.m14991t();
        c10599w.f39390k = c10701g;
        add(c10599w);
        C10557E0 c10557e0 = new C10557E0();
        c10557e0.m14988p("Header");
        if (data != null) {
            c10557e0.m14991t();
            c10557e0.f38566x = title;
            boolean z11 = this.newPlaylistLook || !this.isPlaylistCollaborator;
            c10557e0.m14991t();
            c10557e0.f38567y = z11;
            if (!this.newPlaylistLook) {
                if (this.isPlaylistCollaborator) {
                    Playlist playlist = this.playlist;
                    LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
                    PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
                    if (C19981l.m26521c(playlistLibraryAttributes != null ? Boolean.valueOf(playlistLibraryAttributes.getIsPublic()) : null, Boolean.TRUE)) {
                        Playlist playlist2 = this.playlist;
                        String curatorName = (playlist2 == null || (attributes = playlist2.getAttributes()) == null) ? null : attributes.getCuratorName();
                        String string2 = curatorName != null ? this.ctx.getResources().getString(R.string.collaborator_playlist_edit_desc, curatorName) : this.viewModel.getUserPlaylistDescription();
                        C19981l.m26522d(string2);
                        c10557e0.m14991t();
                        c10557e0.f38561H = string2;
                    }
                } else {
                    String userPlaylistDescription = this.viewModel.getUserPlaylistDescription();
                    c10557e0.m14991t();
                    c10557e0.f38561H = userPlaylistDescription;
                }
            }
            if (this.newPlaylistLook) {
                Boolean bool = Boolean.FALSE;
                pair = new Pair(bool, bool);
            } else if (this.isPlaylistCollaborator) {
                Playlist playlist3 = this.playlist;
                LibraryAttributes libraryAttributes2 = playlist3 != null ? playlist3.getLibraryAttributes() : null;
                PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                pair = new Pair(Boolean.valueOf(C19981l.m26521c(playlistLibraryAttributes2 != null ? Boolean.valueOf(playlistLibraryAttributes2.getIsPublic()) : null, Boolean.TRUE)), Boolean.FALSE);
            } else {
                Boolean bool2 = Boolean.TRUE;
                pair = new Pair(bool2, bool2);
            }
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
            c10557e0.m14991t();
            c10557e0.f38562L = zBooleanValue;
            c10557e0.m14991t();
            c10557e0.f38563M = zBooleanValue2;
            C2756o3 c2756o3 = new C2756o3(this, 5);
            c10557e0.m14991t();
            c10557e0.f38564k = c2756o3;
            C2565F0 c2565f0 = new C2565F0(this);
            c10557e0.m14991t();
            c10557e0.f38565l = c2565f0;
        }
        add(c10557e0);
        if (!this.hidePublicSwitch) {
            C12565k1 c12565k1 = new C12565k1();
            c12565k1.m14988p("social_switch");
            Float fValueOf = Float.valueOf(this.ctx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
            c12565k1.m14991t();
            c12565k1.f44825M = fValueOf;
            String string3 = this.ctx.getResources().getString(R.string.playlist_public_label);
            c12565k1.m14991t();
            c12565k1.f44828x = string3;
            Playlist playlist4 = this.playlist;
            LibraryAttributes libraryAttributes3 = playlist4 != null ? playlist4.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes3 = libraryAttributes3 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes3 : null;
            if (playlistLibraryAttributes3 != null) {
                playlistLibraryAttributes3.getIsShareable();
            }
            if (playlistLibraryAttributes3 != null) {
                playlistLibraryAttributes3.getIsSharedPlaylist();
            }
            if (this.callbacks.didUserChangePlaylistVisibility()) {
                boolValueOf = data != null ? Boolean.valueOf(data.isPlaylistVisible()) : null;
            } else if (playlistLibraryAttributes3 == null) {
                boolean mInitialVisibility = this.viewModel.getMInitialVisibility();
                getSession().makePlaylistVisible(mInitialVisibility);
                boolValueOf = Boolean.valueOf(mInitialVisibility);
            } else {
                this.viewModel.storeInitialPlaylistVisibility(playlistLibraryAttributes3.getIsSharedPlaylist());
                boolValueOf = Boolean.valueOf(playlistLibraryAttributes3.getIsSharedPlaylist());
            }
            c12565k1.m14991t();
            c12565k1.f44823H = boolValueOf;
            C2570G0 c2570g0 = new C2570G0(this, 7);
            c12565k1.m14991t();
            c12565k1.f44826k = c2570g0;
            add(c12565k1);
        }
        if (data != null) {
            data.numOfItems();
        }
        if (data != null && data.numOfItems() > 0) {
            int iNumOfItems = data.numOfItems();
            for (int i10 = 0; i10 < iNumOfItems; i10++) {
                MediaEntity mediaEntityMo3686k = data.mo3686k(i10);
                if (mediaEntityMo3686k != null) {
                    if (this.shouldUpdateHeaderOnly) {
                        InterfaceC9131C interfaceC9131CLifecycleOwner = this.callbacks.lifecycleOwner();
                        C21861e c21861e = new C21861e(mediaEntityMo3686k);
                        c21861e.f37199l = interfaceC9131CLifecycleOwner;
                        int instanceCount = getInstanceCount(mediaEntityMo3686k);
                        c21861e.m14988p("entity: " + mediaEntityMo3686k.getId() + "-" + instanceCount);
                        Attributes attributes2 = mediaEntityMo3686k.getAttributes();
                        if (attributes2 != null && (name2 = attributes2.getName()) != null) {
                            c21861e.m14991t();
                            c21861e.f71150M = name2;
                        }
                        Attributes attributes3 = mediaEntityMo3686k.getAttributes();
                        if (attributes3 != null && (artistName2 = attributes3.getArtistName()) != null) {
                            c21861e.m14991t();
                            c21861e.f71151Q = artistName2;
                        }
                        Attributes attributes4 = mediaEntityMo3686k.getAttributes();
                        String contentRating = attributes4 != null ? attributes4.getContentRating() : null;
                        boolean z12 = contentRating == null || contentRating.length() == 0;
                        c21861e.m14991t();
                        c21861e.f71154V = !z12;
                        Attributes attributes5 = mediaEntityMo3686k.getAttributes();
                        if (attributes5 != null && (isPlaying = attributes5.getIsPlaying()) != null) {
                            boolean zBooleanValue3 = isPlaying.booleanValue();
                            c21861e.m14991t();
                            c21861e.f71153U = zBooleanValue3;
                        }
                        c21861e.m14991t();
                        c21861e.f71155W = false;
                        boolean zIsAvailable = mediaEntityMo3686k.isAvailable();
                        c21861e.m14991t();
                        c21861e.f71157Y = zIsAvailable;
                        Attributes attributes6 = mediaEntityMo3686k.getAttributes();
                        if (attributes6 != null && (durationInMillis = attributes6.getDurationInMillis()) != null) {
                            String strM15433d = C10746b.c.m15433d(durationInMillis.longValue());
                            c21861e.m14991t();
                            c21861e.f71152T = strM15433d;
                        }
                        int i11 = 100;
                        if (!mediaEntityMo3686k.isAvailable()) {
                            c21861e.m28550R(100);
                        } else if (mediaEntityMo3686k.getLibraryAttributes() != null) {
                            C10746b c10746b = this.playlistPresenter;
                            LibraryAttributes libraryAttributes4 = mediaEntityMo3686k.getLibraryAttributes();
                            Boolean boolValueOf2 = libraryAttributes4 != null ? Boolean.valueOf(libraryAttributes4.getInMyLibrary()) : null;
                            LibraryAttributes libraryAttributes5 = mediaEntityMo3686k.getLibraryAttributes();
                            Boolean boolValueOf3 = libraryAttributes5 != null ? Boolean.valueOf(libraryAttributes5.getIsDownloaded()) : null;
                            c10746b.getClass();
                            C19981l.m26522d(boolValueOf2);
                            if (boolValueOf2.booleanValue()) {
                                C19981l.m26522d(boolValueOf3);
                                if (!boolValueOf3.booleanValue()) {
                                    i11 = 1;
                                }
                            } else {
                                i11 = 0;
                            }
                            c21861e.m28550R(i11);
                        }
                        add(c21861e);
                    } else if (!this.newPlaylistLook) {
                        InterfaceC9131C interfaceC9131CLifecycleOwner2 = this.callbacks.lifecycleOwner();
                        C21863g c21863g = new C21863g(mediaEntityMo3686k);
                        c21863g.f37199l = interfaceC9131CLifecycleOwner2;
                        int instanceCount2 = getInstanceCount(mediaEntityMo3686k);
                        c21863g.m14988p("entity: " + mediaEntityMo3686k.getId() + "-" + instanceCount2);
                        Attributes attributes7 = mediaEntityMo3686k.getAttributes();
                        String str2 = "";
                        if (attributes7 == null || (name = attributes7.getName()) == null) {
                            name = "";
                        }
                        c21863g.m14991t();
                        c21863g.f71203y = name;
                        Attributes attributes8 = mediaEntityMo3686k.getAttributes();
                        if (attributes8 != null && (artistName = attributes8.getArtistName()) != null) {
                            str2 = artistName;
                        }
                        c21863g.m14991t();
                        c21863g.f71197H = str2;
                        Attributes attributes9 = mediaEntityMo3686k.getAttributes();
                        String contentRating2 = attributes9 != null ? attributes9.getContentRating() : null;
                        boolean z13 = contentRating2 == null || contentRating2.length() == 0;
                        c21863g.m14991t();
                        c21863g.f71198L = !z13;
                        c21863g.m14991t();
                        c21863g.f71199M = i10;
                        boolean zContains = getSelectedItems().contains(Integer.valueOf(i10));
                        c21863g.m14991t();
                        c21863g.f71200Q = zContains;
                        C21066I c21066i = new C21066I(this, i10);
                        c21863g.m14991t();
                        c21863g.f71212U = c21066i;
                        add(c21863g);
                    }
                }
            }
        }
        if (!this.shouldUpdateHeaderOnly && !this.newPlaylistLook) {
            C10552D0 c10552d0 = new C10552D0();
            c10552d0.m14988p("add_music");
            String string4 = this.ctx.getResources().getString(R.string.playlist_edit_add_music);
            c10552d0.m14991t();
            c10552d0.f38544k = string4;
            C1415b c1415b = new C1415b(this, 9);
            c10552d0.m14991t();
            c10552d0.f38545l = new ViewOnClickListenerC10448q0(c1415b);
            add(c10552d0);
        }
        this.mDuplicateIds.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$10$lambda$7(final NewPlaylistPageController newPlaylistPageController, C10557E0 c10557e0, AbstractC10432l.a aVar, int i10) {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22638sa abstractC22638sa = viewDataBinding instanceof AbstractC22638sa ? (AbstractC22638sa) viewDataBinding : null;
        if (abstractC22638sa != null) {
            CustomEditText collectionHeaderTitle = abstractC22638sa.f75166Y;
            C19981l.m26524f(collectionHeaderTitle, "collectionHeaderTitle");
            Editable text = collectionHeaderTitle.getText();
            CustomEditText customEditText = abstractC22638sa.f75165X;
            if (text == null || text.length() == 0) {
                InterfaceC4124r0 interfaceC4124r2 = newPlaylistPageController.titleEditListenerJob;
                if (interfaceC4124r2 != null && interfaceC4124r2.isActive() && (interfaceC4124r0 = newPlaylistPageController.titleEditListenerJob) != null) {
                    interfaceC4124r0.mo6132a(null);
                }
                newPlaylistPageController.titleEditListenerJob = C4101g.m6221c(C9161c0.m12808a(newPlaylistPageController.viewModel), null, null, newPlaylistPageController.new C10702h(collectionHeaderTitle, null), 3);
                collectionHeaderTitle.setOnFocusChangeListener(null);
                collectionHeaderTitle.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: o7.H
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z10) {
                        this.f68568a.isEditTextFocused = z10;
                    }
                });
                newPlaylistPageController.callbacks.openKeyboardForTitle(collectionHeaderTitle);
                customEditText.removeTextChangedListener(newPlaylistPageController.descTextWatcher);
                customEditText.addTextChangedListener(newPlaylistPageController.descTextWatcher);
                return;
            }
            if (newPlaylistPageController.isPlaylistCollaborator) {
                return;
            }
            InterfaceC4124r0 interfaceC4124r3 = newPlaylistPageController.titleEditListenerJob;
            if (interfaceC4124r3 != null && interfaceC4124r3.isActive() && (interfaceC4124r1 = newPlaylistPageController.titleEditListenerJob) != null) {
                interfaceC4124r1.mo6132a(null);
            }
            newPlaylistPageController.titleEditListenerJob = C4101g.m6221c(C9161c0.m12808a(newPlaylistPageController.viewModel), null, null, newPlaylistPageController.new C10703i(collectionHeaderTitle, null), 3);
            collectionHeaderTitle.setOnFocusChangeListener(null);
            collectionHeaderTitle.setOnFocusChangeListener(new ViewOnFocusChangeListenerC14730m(newPlaylistPageController, 1));
            customEditText.removeTextChangedListener(newPlaylistPageController.descTextWatcher);
            customEditText.addTextChangedListener(newPlaylistPageController.descTextWatcher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$10$lambda$9(NewPlaylistPageController newPlaylistPageController, C10557E0 c10557e0, AbstractC10432l.a aVar) {
        InterfaceC4124r0 interfaceC4124r0;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22638sa abstractC22638sa = viewDataBinding instanceof AbstractC22638sa ? (AbstractC22638sa) viewDataBinding : null;
        if (abstractC22638sa != null) {
            abstractC22638sa.f75166Y.setOnFocusChangeListener(null);
            abstractC22638sa.f75165X.removeTextChangedListener(newPlaylistPageController.descTextWatcher);
            InterfaceC4124r0 interfaceC4124r1 = newPlaylistPageController.titleEditListenerJob;
            if (interfaceC4124r1 == null || !interfaceC4124r1.isActive() || (interfaceC4124r0 = newPlaylistPageController.titleEditListenerJob) == null) {
                return;
            }
            interfaceC4124r0.mo6132a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$14$lambda$13(final NewPlaylistPageController newPlaylistPageController, C12565k1 c12565k1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        final AbstractC22138Pd abstractC22138Pd = viewDataBinding instanceof AbstractC22138Pd ? (AbstractC22138Pd) viewDataBinding : null;
        if (abstractC22138Pd != null) {
            int color = newPlaylistPageController.ctx.getColor(R.color.secondary_label_color);
            CustomTextView customTextView = abstractC22138Pd.f72553Y;
            customTextView.setTextColor(color);
            customTextView.setTextSize(C15557f1.m19399c(newPlaylistPageController.ctx.getResources().getDimension(R.dimen.collection_header_public_playlist_switch_textsize), newPlaylistPageController.ctx));
            abstractC22138Pd.f72554Z.setOnClickListener(new View.OnClickListener() { // from class: o7.F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewPlaylistPageController.buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(abstractC22138Pd, newPlaylistPageController, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(AbstractC22138Pd abstractC22138Pd, NewPlaylistPageController newPlaylistPageController, View view) {
        boolean zIsChecked = abstractC22138Pd.f72554Z.isChecked();
        newPlaylistPageController.callbacks.setUserChangedPlaylistVisibility(true);
        newPlaylistPageController.getSession().makePlaylistVisible(zIsChecked);
        Context context = newPlaylistPageController.ctx;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.TOGGLE;
        String str = zIsChecked ? DISCOVERY_ON_TARGET_ID : DISCOVERY_OFF_TARGET_ID;
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        EnumC13331b.m16921t(context, ClickEvent.ClickTargetType.button, clickActionType, str, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$22$lambda$21(final NewPlaylistPageController newPlaylistPageController, final int i10, C21863g c21863g, AbstractC21862f.a aVar, int i11) {
        CustomCheckBox customCheckBox = aVar.f71209f;
        if (customCheckBox != null) {
            customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.G
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    NewPlaylistPageController.buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(this.f68566a, i10, compoundButton, z10);
                }
            });
        } else {
            C19981l.m26531m("checkBox");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(NewPlaylistPageController newPlaylistPageController, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        newPlaylistPageController.callbacks.editPlaylistSelectItem(i10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$24$lambda$23(NewPlaylistPageController newPlaylistPageController, C10552D0 c10552d0, AbstractC10432l.a aVar, View view, int i10) {
        newPlaylistPageController.callbacks.startAddMusicMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createTabLayout(TabLayout tabLayout) {
        if (this.isPlaylistCollaborator) {
            return;
        }
        C9541b c9541b = new C9541b(this.ctx.getResources().getDimensionPixelSize(R.dimen.default_padding));
        ViewPager2 viewPager2 = this.coverViewPager;
        if (viewPager2 != null) {
            viewPager2.setPageTransformer(c9541b);
        }
        if (this.artworkTabLayoutMediator == null) {
            ViewPager2 viewPager3 = this.coverViewPager;
            C19981l.m26522d(viewPager3);
            RecyclerView.AbstractC9405f adapter = viewPager3.getAdapter();
            C19981l.m26523e(adapter, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter");
            if (((C10697c) adapter).f34113d.f33907f.size() > 1) {
                ViewPager2 viewPager4 = this.coverViewPager;
                C19981l.m26522d(viewPager4);
                C17681c c17681c = new C17681c(tabLayout, viewPager4, true, new C2580I0(this));
                this.artworkTabLayoutMediator = c17681c;
                c17681c.m22534a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createTabLayout$lambda$25(NewPlaylistPageController newPlaylistPageController, TabLayout.C17675g tab, int i10) {
        C19981l.m26525g(tab, "tab");
        if (i10 == 0) {
            tab.f56625g.setBackground(newPlaylistPageController.ctx.getDrawable(R.drawable.camera_pagecontrol_selector));
        } else {
            tab.f56625g.setBackground(newPlaylistPageController.ctx.getDrawable(R.drawable.tab_background));
        }
        tab.f56625g.setPaddingRelative(newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.smaller_margin_10), 0, newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.smaller_margin_10), 0);
    }

    public static /* synthetic */ Object getCoverArtworkBitmap$default(NewPlaylistPageController newPlaylistPageController, String str, Bitmap bitmap, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bitmap = null;
        }
        return newPlaylistPageController.getCoverArtworkBitmap(str, bitmap, continuation);
    }

    private final int getInstanceCount(MediaEntity entity) {
        Integer num = this.mDuplicateIds.get(entity.getId());
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        this.mDuplicateIds.put(entity.getId(), Integer.valueOf(iIntValue));
        return iIntValue;
    }

    private final CoverArtworkRecipe getRecipeForPosition(C20765a.a artworkCover, List<String> adapterColors) {
        Integer numValueOf = Integer.valueOf(artworkCover.f67421b);
        ColorInfo colorInfo = new ColorInfo(C1709B.m2882m0(1, adapterColors.get(0)), C1709B.m2882m0(1, adapterColors.get(1)), C1709B.m2882m0(1, adapterColors.get(2)), C1709B.m2882m0(1, adapterColors.get(3)));
        Integer num = artworkCover.f67423d;
        C19981l.m26522d(num);
        return new CoverArtworkRecipe((String) null, numValueOf, colorInfo, C1709B.m2882m0(1, String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(num.intValue() & 16777215)}, 1))), 1, (C19976g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object registerTitleChangesListener(CustomEditText editText, Continuation<? super Unit> continuation) {
        InterfaceC4864g interfaceC4864gM16685o;
        C21071N c21071n = new C21071N(C9161c0.m12808a(this.viewModel));
        C19981l.m26525g(editText, "editText");
        c21071n.f68577c = C4885q0.m7125b(0, 0, null, 7);
        editText.addTextChangedListener(new C21069L(c21071n));
        C4881o0 c4881o0 = c21071n.f68577c;
        C4873k0 c4873k0M16675e = c4881o0 != null ? C12947Q0.m16675e(c4881o0) : null;
        if (c4873k0M16675e == null || (interfaceC4864gM16685o = C12947Q0.m16685o(c4873k0M16675e)) == null) {
            return Unit.f64582a;
        }
        Object objM16681k = C12947Q0.m16681k(interfaceC4864gM16685o, new C10708n(editText, null), continuation);
        return objM16681k == EnumC18475a.COROUTINE_SUSPENDED ? objM16681k : Unit.f64582a;
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Set<? extends Integer> set, String str) {
        buildModels2((Set<Integer>) set, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cacheExpressionArtwork(String str, Bitmap bitmap, Continuation<? super Unit> continuation) {
        C10704j c10704j;
        if (continuation instanceof C10704j) {
            c10704j = (C10704j) continuation;
            int i10 = c10704j.f39653d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10704j.f39653d = i10 - Integer.MIN_VALUE;
            } else {
                c10704j = new C10704j(continuation);
            }
        } else {
            c10704j = new C10704j(continuation);
        }
        Object coverArtworkBitmap = c10704j.f39651b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10704j.f39653d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(coverArtworkBitmap);
                c10704j.f39650a = this;
                c10704j.f39653d = 1;
                coverArtworkBitmap = getCoverArtworkBitmap(str, bitmap, c10704j);
                if (coverArtworkBitmap == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c10704j.f39650a;
                C8541r.m11034b(coverArtworkBitmap);
            }
            String str2 = (String) coverArtworkBitmap;
            if (str2 != null && str2.length() != 0) {
                this.getSession().setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL, str2);
            }
        } catch (Exception unused) {
        }
        return Unit.f64582a;
    }

    public final void cleanup() {
        C17681c c17681c = this.artworkTabLayoutMediator;
        if (c17681c != null) {
            c17681c.m22535b();
        }
        this.artworkTabLayoutMediator = null;
    }

    public final Object getCoverArtworkBitmap(String str, Bitmap bitmap, Continuation<? super String> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C10706l(str, bitmap, null), continuation);
    }

    public final boolean getHidePublicSwitch() {
        return this.hidePublicSwitch;
    }

    public final boolean getNewPlaylistLook() {
        return this.newPlaylistLook;
    }

    public final int getRV_POSITION_ADJUSTMENT() {
        return this.RV_POSITION_ADJUSTMENT;
    }

    public final Set<Integer> getSelectedItems() {
        Set<Integer> set = this.selectedItems;
        if (set != null) {
            return set;
        }
        C19981l.m26531m("selectedItems");
        throw null;
    }

    public final InterfaceC2854a getSession() {
        InterfaceC2854a interfaceC2854a = this.session;
        if (interfaceC2854a != null) {
            return interfaceC2854a;
        }
        C19981l.m26531m("session");
        throw null;
    }

    public final boolean getShouldUpdateHeaderOnly() {
        return this.shouldUpdateHeaderOnly;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
        addModelBuildListener(this.mModelBuildLstnr);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d6, code lost:
    
        if (r13 == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
    
        if (r12.cacheExpressionArtwork(r2, r13, r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object savePlaylistExpression(Continuation<? super Unit> continuation) {
        C10709o c10709o;
        String strM2299c;
        C18447d c18447d;
        Bitmap bitmap;
        if (continuation instanceof C10709o) {
            c10709o = (C10709o) continuation;
            int i10 = c10709o.f39667f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10709o.f39667f = i10 - Integer.MIN_VALUE;
            } else {
                c10709o = new C10709o(continuation);
            }
        } else {
            c10709o = new C10709o(continuation);
        }
        Object objAwaitExpression9Bitmap = c10709o.f39665d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10709o.f39667f;
        if (i11 != 0) {
            if (i11 == 1) {
                C18447d c18447d2 = c10709o.f39664c;
                strM2299c = c10709o.f39663b;
                NewPlaylistPageController newPlaylistPageController = c10709o.f39662a;
                C8541r.m11034b(objAwaitExpression9Bitmap);
                c18447d = c18447d2;
                this = newPlaylistPageController;
                bitmap = (Bitmap) objAwaitExpression9Bitmap;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objAwaitExpression9Bitmap);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(objAwaitExpression9Bitmap);
        ViewPager2 viewPager2 = this.coverViewPager;
        if (viewPager2 != null) {
            viewPager2.getCurrentItem();
            RecyclerView.AbstractC9405f adapter = viewPager2.getAdapter();
            C10697c c10697c = adapter instanceof C10697c ? (C10697c) adapter : null;
            if (c10697c != null) {
                C9436e<T> c9436e = c10697c.f34113d;
                Collection collection = c9436e.f33907f;
                C19981l.m26524f(collection, "getCurrentList(...)");
                if (!collection.isEmpty()) {
                    C20765a.a aVar = (C20765a.a) c9436e.f33907f.get(viewPager2.getCurrentItem());
                    int i12 = aVar.f67421b;
                    if (i12 >= 1) {
                        CoverArtworkRecipe recipeForPosition = getRecipeForPosition(aVar, c10697c.f39629e);
                        this.viewModel.saveCoverRecipe(recipeForPosition);
                        getSession().mo3698w(recipeForPosition);
                        String str = aVar.f67420a;
                        if (str == null) {
                            str = "";
                        }
                        String strM19429l = C15564i.m19429l(str);
                        String strM19429l2 = C15564i.m19429l(recipeForPosition.toString());
                        long jPlaylistPersistentID = getSession().playlistPersistentID();
                        StringBuilder sb2 = new StringBuilder("artwork_converted_");
                        sb2.append(jPlaylistPersistentID);
                        sb2.append("_");
                        sb2.append(strM19429l);
                        strM2299c = C1365k.m2299c(sb2, "_", strM19429l2, ".png");
                        AbstractC21428a abstractC21428a = aVar.f67427h;
                        c18447d = abstractC21428a instanceof C18447d ? (C18447d) abstractC21428a : null;
                        if (c18447d != null) {
                            c10709o.f39662a = this;
                            c10709o.f39663b = strM2299c;
                            c10709o.f39664c = c18447d;
                            c10709o.f39667f = 1;
                            objAwaitExpression9Bitmap = awaitExpression9Bitmap(viewPager2, c18447d, c10709o);
                        } else {
                            bitmap = null;
                        }
                        return enumC18475a;
                    }
                    if (i12 != 0) {
                        this.viewModel.saveCoverRecipe(null);
                    } else if (aVar.f67428i != null) {
                        CoverArtworkRecipe coverArtworkRecipe = new CoverArtworkRecipe("0.0", (Integer) null, (ColorInfo) null, (String) null, 12, (C19976g) null);
                        getSession().mo3698w(coverArtworkRecipe);
                        this.viewModel.saveCoverRecipe(coverArtworkRecipe);
                    } else if (this.newPlaylistLook) {
                        this.viewModel.saveCoverRecipe(new CoverArtworkRecipe("0.1", (Integer) null, (ColorInfo) null, (String) null, 12, (C19976g) null));
                    }
                }
            }
        }
        return Unit.f64582a;
        if (c18447d == null || bitmap != null) {
            c10709o.f39662a = null;
            c10709o.f39663b = null;
            c10709o.f39664c = null;
            c10709o.f39667f = 2;
        }
        return Unit.f64582a;
    }

    public final void setHidePublicSwitch(boolean z10) {
        this.hidePublicSwitch = z10;
    }

    public final void setNewPlaylistLook(boolean z10) {
        this.newPlaylistLook = z10;
    }

    public final void setRV_POSITION_ADJUSTMENT(int i10) {
        this.RV_POSITION_ADJUSTMENT = i10;
    }

    public final void setSelectedItems(Set<Integer> set) {
        C19981l.m26525g(set, "<set-?>");
        this.selectedItems = set;
    }

    public final void setSession(InterfaceC2854a interfaceC2854a) {
        C19981l.m26525g(interfaceC2854a, "<set-?>");
        this.session = interfaceC2854a;
    }

    public final void setShouldUpdateHeaderOnly(boolean z10) {
        this.shouldUpdateHeaderOnly = z10;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(Set<Integer> selectedItemsPositionIndex, String playlistTitle) {
        boolean z10;
        boolean z11;
        boolean z12;
        Long persistentId;
        InterfaceC2854a playlistSession = this.viewModel.getPlaylistSession();
        if (playlistSession != null) {
            setSession(playlistSession);
            if (selectedItemsPositionIndex == null) {
                selectedItemsPositionIndex = C10087z.f36821a;
            }
            setSelectedItems(selectedItemsPositionIndex);
            MediaEntity existingPlaylist = this.viewModel.getExistingPlaylist();
            Playlist playlist = existingPlaylist instanceof Playlist ? (Playlist) existingPlaylist : null;
            this.playlist = playlist;
            this.isPlaylistCollaborator = playlist != null ? playlist.isCollaborator() : false;
            if (getSession().numOfItems() != 0) {
                z10 = false;
            } else {
                Playlist playlist2 = this.playlist;
                if ((playlist2 != null ? playlist2.getId() : null) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            this.newPlaylistLook = z10;
            Playlist playlist3 = this.playlist;
            LibraryAttributes libraryAttributes = playlist3 != null ? playlist3.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            if (playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmart() : false) {
                z11 = true;
            } else {
                if (playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmartGenius() : false) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.shouldUpdateHeaderOnly = z11;
            if (C19403T0.m25721i()) {
                if (playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmart() : false) {
                    z12 = true;
                } else {
                    if (playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmartGenius() : false) {
                        z12 = true;
                    } else {
                        if ((playlistLibraryAttributes == null || playlistLibraryAttributes.getIsOwner()) ? false : true) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                }
            } else {
                z12 = true;
            }
            this.hidePublicSwitch = z12;
            if (this.hidePublicSwitch) {
                this.RV_POSITION_ADJUSTMENT = 2;
            }
            MediaEntity mediaEntityMo3686k = getSession().mo3686k(0);
            if (mediaEntityMo3686k != null) {
                String id2 = (mediaEntityMo3686k.getPersistentId() == null || ((persistentId = mediaEntityMo3686k.getPersistentId()) != null && persistentId.longValue() == 0)) ? mediaEntityMo3686k.getId() : String.valueOf(mediaEntityMo3686k.getPersistentId());
                if (!C19981l.m26521c(this.firstItemId, id2)) {
                    this.colors = C20765a.m27358b(mediaEntityMo3686k);
                    this.firstItemId = id2;
                }
            }
            C20765a.d dVar = C20765a.d.NONE;
            String playlistImageUrl = this.viewModel.getPlaylistImageUrl();
            if (!(playlistImageUrl == null || playlistImageUrl.length() == 0) && !C19981l.m26521c(this.viewModel.getPlaylistImageUrl(), "error url")) {
                CoverArtworkRecipe coverArtworkRecipeMo3697v = getSession().mo3697v();
                String version = coverArtworkRecipeMo3697v != null ? coverArtworkRecipeMo3697v.getVersion() : null;
                Objects.toString(this.viewModel.getCoverArtworkRecipe());
                if (version == null || !version.equals("1.0") || this.viewModel.getTempArtwork()) {
                    dVar = C20765a.d.CUSTOM_ARTWORK;
                } else {
                    CoverArtworkRecipe coverArtworkRecipeMo3697v2 = getSession().mo3697v();
                    Integer id3 = coverArtworkRecipeMo3697v2 != null ? coverArtworkRecipeMo3697v2.getId() : null;
                    C19981l.m26522d(id3);
                    this.currentGeneratedArt = id3.intValue();
                    dVar = C20765a.d.GENERATED_ARTWORK;
                }
            } else if (this.viewModel.getPlaylistImageUrls() != null) {
                dVar = C20765a.d.FOUR_UP;
            }
            Objects.toString(dVar);
            buildModelsNewPlaylist(getSession(), playlistTitle, this.colors, dVar);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10705k implements TextWatcher {
        public C10705k() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
            newPlaylistPageController.getSession().setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_DESCRIPTION, newPlaylistPageController.viewModel.getUserPlaylistDescription());
            newPlaylistPageController.viewModel.getUserPlaylistDescription();
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String string;
            NewPlaylistViewModel newPlaylistViewModel = NewPlaylistPageController.this.viewModel;
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            newPlaylistViewModel.setUserPlaylistDescription(string);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}

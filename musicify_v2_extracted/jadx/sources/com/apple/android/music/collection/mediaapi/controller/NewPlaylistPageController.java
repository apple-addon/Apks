package com.apple.android.music.collection.mediaapi.controller;

import Gj.B;
import J4.C1443o3;
import J4.F0;
import J4.G0;
import J4.I0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.S0;
import Nj.Y;
import Qj.C1822a0;
import Qj.InterfaceC1832g;
import Qj.k0;
import Qj.o0;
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
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.C3240q;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.c0;
import com.airbnb.epoxy.q0;
import com.apple.android.music.C3614k1;
import com.apple.android.music.D0;
import com.apple.android.music.E0;
import com.apple.android.music.R;
import com.apple.android.music.W;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.player.fragment.z0;
import com.apple.android.music.utils.L0;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C;
import com.google.android.material.tabs.TabLayout;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.G;
import p020ai.r;
import p042bi.x;
import p042bi.z;
import p202ja.T0;
import p297o7.I;
import p297o7.J;
import p297o7.L;
import p297o7.N;
import p308oi.p;
import p338q8.AbstractC5988l3;
import p338q8.AbstractC6113sa;
import p338q8.E2;
import p338q8.Pd;
import p468x2.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\b\t*\u0002y\u007f\b\u0007\u0018\u0000 \u0082\u00012\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\b\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u0017\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J9\u0010+\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J%\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\"\u0010C\u001a\u0004\u0018\u00010\u001c2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ER\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010GR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010T\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010_\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010gR\u0016\u0010h\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010_R\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\"\u0010n\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010_\u001a\u0004\bo\u0010d\"\u0004\bp\u0010fR\"\u0010q\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010_\u001a\u0004\br\u0010d\"\u0004\bs\u0010fR\"\u0010t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010i\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\"\u0010}\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00030|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0087\u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "", "Landroid/content/Context;", "ctx", "Lo7/J;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "playlistPresenter", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "selectedItemsPositionIndex", "playlistTitle", "buildModels", "(Ljava/util/Set;Ljava/lang/String;)V", "savePlaylistExpression", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageFileName", "Landroid/graphics/Bitmap;", "composeViewBitmap", "cacheExpressionArtwork", "(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "artworkFileName", "getCoverArtworkBitmap", "cleanup", "()V", "LJ9/a;", "data", "title", "", "colors", "Ln7/a$d;", "initState", "buildModelsNewPlaylist", "(LJ9/a;Ljava/lang/String;Ljava/util/List;Ln7/a$d;)V", "Lcom/apple/android/music/common/views/CustomEditText;", "titleEditText", "registerTitleChangesListener", "(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "createTabLayout", "(Lcom/google/android/material/tabs/TabLayout;)V", "Ln7/a$a;", "artworkCover", "adapterColors", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getRecipeForPosition", "(Ln7/a$a;Ljava/util/List;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lfc/d;", "expression9", "awaitExpression9Bitmap", "(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lo7/J;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "coverViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/google/android/material/tabs/c;", "artworkTabLayoutMediator", "Lcom/google/android/material/tabs/c;", "selectedItems", "Ljava/util/Set;", "getSelectedItems", "()Ljava/util/Set;", "setSelectedItems", "(Ljava/util/Set;)V", "session", "LJ9/a;", "getSession", "()LJ9/a;", "setSession", "(LJ9/a;)V", "Lcom/apple/android/music/mediaapi/models/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "Lcom/apple/android/music/mediaapi/models/Playlist;", "", "isPlaylistCollaborator", "Z", "firstItemId", "Ljava/lang/String;", "newPlaylistLook", "getNewPlaylistLook", "()Z", "setNewPlaylistLook", "(Z)V", "Ljava/util/List;", "currentGeneratedArt", "I", "isEditTextFocused", "LNj/r0;", "titleEditListenerJob", "LNj/r0;", "hidePublicSwitch", "getHidePublicSwitch", "setHidePublicSwitch", "shouldUpdateHeaderOnly", "getShouldUpdateHeaderOnly", "setShouldUpdateHeaderOnly", "RV_POSITION_ADJUSTMENT", "getRV_POSITION_ADJUSTMENT", "()I", "setRV_POSITION_ADJUSTMENT", "(I)V", "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k", "descTextWatcher", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;", "", "mDuplicateIds", "Ljava/util/Map;", "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m", "mModelBuildLstnr", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;", "Companion", "d", CarrierLinkQueryParameters.ADAM_ID, "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlaylistPageController extends Typed2EpoxyController<Set<? extends Integer>, String> {
    public static final int $stable = 8;
    private static final String DISCOVERY_OFF_TARGET_ID = "discoveryOff";
    private static final String DISCOVERY_ON_TARGET_ID = "discoveryOn";
    private static final long EXPRESSION_9_BITMAP_TIMEOUT_MS = 3000;
    private volatile int RV_POSITION_ADJUSTMENT;
    private com.google.android.material.tabs.c artworkTabLayoutMediator;
    private final J callbacks;
    private List<String> colors;
    private ViewPager2 coverViewPager;
    private final Context ctx;
    private int currentGeneratedArt;
    private final k descTextWatcher;
    private String firstItemId;
    private volatile boolean hidePublicSwitch;
    private boolean isEditTextFocused;
    private boolean isPlaylistCollaborator;
    private final Map<String, Integer> mDuplicateIds;
    private m mModelBuildLstnr;
    private boolean newPlaylistLook;
    private Playlist playlist;
    private final com.apple.android.music.collection.mediaapi.controller.b playlistPresenter;
    public Set<Integer> selectedItems;
    public J9.a session;
    private volatile boolean shouldUpdateHeaderOnly;
    private InterfaceC1721r0 titleEditListenerJob;
    private final NewPlaylistViewModel viewModel;
    private static final String TAG = G.f62970a.b(NewPlaylistPageController.class).i();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.m.e<p277n7.a.C0776a> {
        @Override // androidx.recyclerview.widget.m.e
        public final boolean a(p277n7.a.C0776a c0776a, p277n7.a.C0776a c0776a2) {
            p277n7.a.C0776a oldItem = c0776a;
            p277n7.a.C0776a newItem = c0776a2;
            kotlin.jvm.internal.l.g(oldItem, "oldItem");
            kotlin.jvm.internal.l.g(newItem, "newItem");
            return kotlin.jvm.internal.l.c(oldItem.f65764a, newItem.f65764a) && kotlin.jvm.internal.l.c(oldItem.f65768e, newItem.f65768e) && kotlin.jvm.internal.l.c(oldItem.f65766c, newItem.f65766c) && kotlin.jvm.internal.l.c(oldItem.f65772i, newItem.f65772i);
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(p277n7.a.C0776a c0776a, p277n7.a.C0776a c0776a2) {
            p277n7.a.C0776a oldItem = c0776a;
            p277n7.a.C0776a newItem = c0776a2;
            kotlin.jvm.internal.l.g(oldItem, "oldItem");
            kotlin.jvm.internal.l.g(newItem, "newItem");
            return oldItem.f65765b == newItem.f65765b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final E2 f38458u;

        public b(E2 e10) {
            super(e10.f30564d);
            this.f38458u = e10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends v<p277n7.a.C0776a, b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<String> f38460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n7.a.d f38461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String[] f38462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ NewPlaylistPageController f38463h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(NewPlaylistPageController newPlaylistPageController, List<String> colors, n7.a.d initState, String[] strArr) {
            super(new a());
            kotlin.jvm.internal.l.g(colors, "colors");
            kotlin.jvm.internal.l.g(initState, "initState");
            this.f38463h = newPlaylistPageController;
            this.f38460e = colors;
            this.f38461f = initState;
            this.f38462g = strArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int i10) {
            return R.layout.cover_expression_holder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(RecyclerView.D d10, int i10) {
            b bVar = (b) d10;
            int size = this.f33600d.f33401f.size();
            NewPlaylistPageController newPlaylistPageController = this.f38463h;
            if (i10 < size || newPlaylistPageController.isPlaylistCollaborator) {
                p277n7.a.C0776a c0776aW = w(i10);
                kotlin.jvm.internal.l.f(c0776aW, "getItem(...)");
                p277n7.a.C0776a c0776a = c0776aW;
                String unused = NewPlaylistPageController.TAG;
                c0776a.toString();
                List<String> list = c0776a.f65772i;
                Objects.toString(list);
                E2 e10 = bVar.f38458u;
                ComposeView composeView = e10.f69840b0;
                kotlin.jvm.internal.l.f(composeView, "composeView");
                if (c0776a.f65771h != null) {
                    composeView.setContent(new H0.h(-1181904234, new com.apple.android.music.collection.mediaapi.controller.c(c0776a), true));
                    composeView.setVisibility(0);
                } else {
                    composeView.d();
                    composeView.setVisibility(8);
                    e10.o0(c0776a.f65768e);
                    e10.p0(c0776a.f65769f);
                    if (c0776a.f65773j) {
                        e10.q0(NewPlaylistPageController.this.ctx.getDrawable(R.drawable.playlist_photo_take_drawable));
                    } else {
                        e10.q0(c0776a.f65770g);
                    }
                    e10.setImageUrls(list != null ? (String[]) list.toArray(new String[0]) : null);
                }
                e10.setTitle(c0776a.f65764a);
                e10.r0(c0776a.f65767d);
                e10.n();
                CustomTextView playlistTitleTextview = e10.f69842d0;
                kotlin.jvm.internal.l.f(playlistTitleTextview, "playlistTitleTextview");
                playlistTitleTextview.setVisibility((i10 != 0 || newPlaylistPageController.isPlaylistCollaborator) ? 0 : 8);
                if (i10 <= 0 || newPlaylistPageController.isPlaylistCollaborator) {
                    return;
                }
                playlistTitleTextview.setLetterSpacing(-0.034f);
                float dimension = playlistTitleTextview.getContext().getResources().getDimension(R.dimen.artwork_container_size);
                ViewGroup.LayoutParams layoutParams = playlistTitleTextview.getLayoutParams();
                float marginStart = dimension - (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
                ViewGroup.LayoutParams layoutParams2 = playlistTitleTextview.getLayoutParams();
                playlistTitleTextview.measure(View.MeasureSpec.makeMeasureSpec((int) (marginStart - (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0)), C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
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
                playlistTitleTextview.setTextAlignment(L0.a(playlistTitleTextview.getText().toString()) ? 6 : 5);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
            E2 e10 = (E2) androidx.databinding.g.d(LayoutInflater.from(viewGroup.getContext()), i10, viewGroup, false, androidx.databinding.g.f30585b);
            kotlin.jvm.internal.l.d(e10);
            return this.f38463h.new b(e10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", f = "NewPlaylistPageController.kt", l = {771}, m = "awaitExpression9Bitmap")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p123fc.d f38464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f38465b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f38467d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f38465b = obj;
            this.f38467d |= Integer.MIN_VALUE;
            return NewPlaylistPageController.this.awaitExpression9Bitmap(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$awaitExpression9Bitmap$bitmap$1", f = "NewPlaylistPageController.kt", l = {772}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<Nj.G, Continuation<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p123fc.d f38469b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p123fc.d dVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f38469b = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f38469b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Bitmap> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38468a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C1822a0 c1822a0 = new C1822a0(this.f38469b.getOnBitmapGenerated());
            this.f38468a = 1;
            Object objV = Q0.v(c1822a0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements b0<W, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<String> f38472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ n7.a.d f38473d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F<String[]> f38474e;

        public g(String str, List<String> list, n7.a.d dVar, F<String[]> f10) {
            this.f38471b = str;
            this.f38472c = list;
            this.f38473d = dVar;
            this.f38474e = f10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC5988l3 abstractC5988l3 = viewDataBinding instanceof AbstractC5988l3 ? (AbstractC5988l3) viewDataBinding : null;
            if (abstractC5988l3 != null) {
                NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
                newPlaylistPageController.coverViewPager = abstractC5988l3.f72842X;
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
                    int dimensionPixelSize = (((!f1.j(recyclerView.getContext()) ? f1.g().widthPixels : recyclerView.getResources().getDimensionPixelSize(R.dimen.dialog_flow_container_width)) - newPlaylistPageController.callbacks.getDecorViewHorizontalPadding()) - recyclerView.getResources().getDimensionPixelSize(R.dimen.imageview_container_size)) / 2;
                    recyclerView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                    recyclerView.setClipToPadding(false);
                }
                NewPlaylistViewModel newPlaylistViewModel = newPlaylistPageController.viewModel;
                p277n7.a aVar3 = p277n7.a.f65763a;
                Context applicationContext = newPlaylistPageController.ctx.getApplicationContext();
                kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
                J9.a session = newPlaylistPageController.getSession();
                F<String[]> f10 = this.f38474e;
                String[] strArr = f10.f62969a;
                List listM0 = strArr != null ? p042bi.n.m0(strArr) : null;
                boolean z10 = newPlaylistPageController.isPlaylistCollaborator;
                aVar3.getClass();
                String str = this.f38471b;
                List<String> list = this.f38472c;
                n7.a.d dVar = this.f38473d;
                newPlaylistViewModel.setCoversList(p277n7.a.d(applicationContext, str, list, session, dVar, null, listM0, z10));
                z0 z0Var = new z0(newPlaylistPageController, dVar, abstractC5988l3, 1);
                ViewPager2 viewPager5 = newPlaylistPageController.coverViewPager;
                if ((viewPager5 != null ? viewPager5.getAdapter() : null) == null) {
                    c cVar = new c(newPlaylistPageController, list, dVar, f10.f62969a);
                    ViewPager2 viewPager6 = newPlaylistPageController.coverViewPager;
                    if (viewPager6 != null) {
                        viewPager6.setAdapter(cVar);
                    }
                    z0Var.invoke();
                    cVar.x(newPlaylistPageController.viewModel.getCoversList());
                    ViewPager2 viewPager7 = newPlaylistPageController.coverViewPager;
                    if (viewPager7 != null) {
                        viewPager7.b(new d(dVar, newPlaylistPageController));
                    }
                } else {
                    ViewPager2 viewPager8 = newPlaylistPageController.coverViewPager;
                    RecyclerView.f adapter = viewPager8 != null ? viewPager8.getAdapter() : null;
                    c cVar2 = adapter instanceof c ? (c) adapter : null;
                    if (!list.equals(cVar2 != null ? cVar2.f38460e : null) || dVar != cVar2.f38461f || cVar2.f38462g != f10.f62969a) {
                        if (cVar2 != null) {
                            cVar2.f38460e = list;
                        }
                        if (cVar2 != null) {
                            cVar2.f38461f = dVar;
                        }
                        if (cVar2 != null) {
                            cVar2.f38462g = f10.f62969a;
                        }
                        z0Var.invoke();
                    }
                    if (cVar2 != null) {
                        cVar2.x(newPlaylistPageController.viewModel.getCoversList());
                    }
                }
                TabLayout editplaylistArtworkTablayout = abstractC5988l3.f72843Y;
                kotlin.jvm.internal.l.f(editplaylistArtworkTablayout, "editplaylistArtworkTablayout");
                if (newPlaylistPageController.coverViewPager != null) {
                    newPlaylistPageController.createTabLayout(editplaylistArtworkTablayout);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$buildModelsNewPlaylist$2$1$1$1", f = "NewPlaylistPageController.kt", l = {469}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38475a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CustomEditText f38477c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(CustomEditText customEditText, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f38477c = customEditText;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistPageController.this.new h(this.f38477c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38475a;
            if (i10 == 0) {
                r.b(obj);
                this.f38475a = 1;
                if (NewPlaylistPageController.this.registerTitleChangesListener(this.f38477c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$buildModelsNewPlaylist$2$1$1$3", f = "NewPlaylistPageController.kt", l = {FcKind.MULTIPLY_RADIO_LIST}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38478a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CustomEditText f38480c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CustomEditText customEditText, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f38480c = customEditText;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistPageController.this.new i(this.f38480c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38478a;
            if (i10 == 0) {
                r.b(obj);
                this.f38478a = 1;
                if (NewPlaylistPageController.this.registerTitleChangesListener(this.f38480c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", f = "NewPlaylistPageController.kt", l = {788}, m = "cacheExpressionArtwork")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public NewPlaylistPageController f38481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f38482b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f38484d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f38482b = obj;
            this.f38484d |= Integer.MIN_VALUE;
            return NewPlaylistPageController.this.cacheExpressionArtwork(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$getCoverArtworkBitmap$2", f = "NewPlaylistPageController.kt", l = {}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p<Nj.G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Bitmap f38488c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, Bitmap bitmap, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f38487b = str;
            this.f38488c = bitmap;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewPlaylistPageController.this.new l(this.f38487b, this.f38488c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            int currentItem;
            RecyclerView.n layoutManager;
            View viewE;
            int iE;
            Bitmap bitmapV;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
            ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
            if (viewPager2 != null && (currentItem = viewPager2.getCurrentItem()) != 0) {
                RecyclerView.f adapter = viewPager2.getAdapter();
                c cVar = adapter instanceof c ? (c) adapter : null;
                if (cVar != null) {
                    p277n7.a.C0776a c0776a = (p277n7.a.C0776a) cVar.f33600d.f33401f.get(currentItem);
                    File file = new File(newPlaylistPageController.ctx.getCacheDir(), this.f38487b);
                    if (file.exists()) {
                        file.delete();
                    }
                    if (c0776a.f65765b > 0) {
                        View viewA = K.a(viewPager2);
                        RecyclerView recyclerView = viewA instanceof RecyclerView ? (RecyclerView) viewA : null;
                        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (viewE = layoutManager.E(currentItem)) != null) {
                            View viewFindViewById = viewE.findViewById(R.id.artwork_container_view);
                            kotlin.jvm.internal.l.f(viewFindViewById, "findViewById(...)");
                            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                            int dimensionPixelSize = newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
                            int dimensionPixelSize2 = newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
                            i1 i1Var = i1.f51301b;
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize2, Bitmap.Config.ARGB_8888);
                            kotlin.jvm.internal.l.f(bitmapCreateBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.drawColor(-1);
                            int childCount = viewGroup.getChildCount();
                            for (int i10 = 0; i10 < childCount; i10++) {
                                View childAt = viewGroup.getChildAt(i10);
                                if (childAt instanceof ComposeView) {
                                    Bitmap bitmap = this.f38488c;
                                    bitmapV = bitmap != null ? bitmap.copy(Bitmap.Config.ARGB_8888, true) : null;
                                } else {
                                    kotlin.jvm.internal.l.d(childAt);
                                    i1.f51301b.getClass();
                                    bitmapV = i1.v(childAt, dimensionPixelSize, dimensionPixelSize2);
                                }
                                if (bitmapV != null) {
                                    canvas.drawBitmap(bitmapV, 0.0f, 0.0f, (Paint) null);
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
                                Nj.K.c(iE);
                                return null;
                            } catch (IOException e11) {
                                iE = Log.e(NewPlaylistPageController.TAG, "getCoverArtworkBitmap(): unable to save artwork bitmap to file", e11);
                                Nj.K.c(iE);
                                return null;
                            } catch (Exception e12) {
                                iE = Log.e(NewPlaylistPageController.TAG, "getCoverArtworkBitmap: exception - unable to save artwork bitmap to file ", e12);
                                Nj.K.c(iE);
                                return null;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements c0 {
        public m() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            String unused = NewPlaylistPageController.TAG;
            NewPlaylistPageController.this.mDuplicateIds.clear();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$registerTitleChangesListener$2", f = "NewPlaylistPageController.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p<String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f38490a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CustomEditText f38492c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(CustomEditText customEditText, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f38492c = customEditText;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            n nVar = NewPlaylistPageController.this.new n(this.f38492c, continuation);
            nVar.f38490a = obj;
            return nVar;
        }

        @Override // p308oi.p
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((n) create(str, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            String str = (String) this.f38490a;
            String unused = NewPlaylistPageController.TAG;
            NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
            newPlaylistPageController.viewModel.getUserPlaylistTitle();
            if (!kotlin.jvm.internal.l.c(str, newPlaylistPageController.viewModel.getUserPlaylistTitle())) {
                newPlaylistPageController.viewModel.setUserPlaylistTitle(String.valueOf(this.f38492c.getText()));
                newPlaylistPageController.callbacks.titleWasChanged(newPlaylistPageController.viewModel.getUserPlaylistTitle());
                newPlaylistPageController.setData(newPlaylistPageController.getSelectedItems(), newPlaylistPageController.viewModel.getUserPlaylistTitle());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", f = "NewPlaylistPageController.kt", l = {728, 734}, m = "savePlaylistExpression")
    public static final class o extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public NewPlaylistPageController f38493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f38494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p123fc.d f38495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f38496d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f38498f;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f38496d = obj;
            this.f38498f |= Integer.MIN_VALUE;
            return NewPlaylistPageController.this.savePlaylistExpression(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPlaylistPageController(Context ctx, J callbacks, com.apple.android.music.collection.mediaapi.controller.b playlistPresenter, NewPlaylistViewModel viewModel) {
        super(C3240q.a(), C3240q.a());
        kotlin.jvm.internal.l.g(ctx, "ctx");
        kotlin.jvm.internal.l.g(callbacks, "callbacks");
        kotlin.jvm.internal.l.g(playlistPresenter, "playlistPresenter");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.ctx = ctx;
        this.callbacks = callbacks;
        this.playlistPresenter = playlistPresenter;
        this.viewModel = viewModel;
        this.colors = x.f36258a;
        this.currentGeneratedArt = -1;
        this.RV_POSITION_ADJUSTMENT = 3;
        this.descTextWatcher = new k();
        this.mDuplicateIds = new LinkedHashMap();
        this.mModelBuildLstnr = new m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitExpression9Bitmap(ViewPager2 viewPager2, p123fc.d dVar, Continuation<? super Bitmap> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f38467d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f38467d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objD = eVar.f38465b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f38467d;
        try {
            if (i11 == 0) {
                r.b(objD);
                if (!viewPager2.isAttachedToWindow()) {
                    return null;
                }
                dVar.f58088k.setValue(null);
                dVar.j(true);
                f fVar = new f(dVar, null);
                eVar.f38464a = dVar;
                eVar.f38467d = 1;
                objD = S0.d(EXPRESSION_9_BITMAP_TIMEOUT_MS, fVar, eVar);
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = eVar.f38464a;
                r.b(objD);
            }
            Bitmap bitmap = (Bitmap) objD;
            dVar.j(false);
            dVar.f58088k.setValue(null);
            return bitmap;
        } catch (Throwable th2) {
            dVar.j(false);
            dVar.f58088k.setValue(null);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v65, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.String[]] */
    private final void buildModelsNewPlaylist(J9.a data, String title, List<String> colors, n7.a.d initState) {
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
            kotlin.jvm.internal.l.d(string);
            str = string;
        } else {
            str = title;
        }
        W w = new W();
        w.p("artwork_viewpager");
        w.t();
        w.l = str;
        boolean z10 = this.isPlaylistCollaborator;
        w.t();
        w.f38232H = z10;
        w.t();
        w.f38235y = colors;
        F f10 = new F();
        if (initState == n7.a.d.CUSTOM_ARTWORK) {
            String playlistProperty = getSession().getPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL);
            if (playlistProperty == null || playlistProperty.length() == 0) {
                playlistProperty = this.viewModel.getPlaylistImageUrl();
            }
            if (playlistProperty != null) {
                f10.f62969a = new String[]{playlistProperty};
            }
        } else if (initState == n7.a.d.FOUR_UP) {
            if (this.viewModel.getPlaylistImageUrls() == null) {
                String playlistImageUrl = this.viewModel.getPlaylistImageUrl();
                if (playlistImageUrl != null) {
                    f10.f62969a = new String[]{playlistImageUrl};
                }
            } else {
                f10.f62969a = this.viewModel.getPlaylistImageUrls();
            }
        }
        T t9 = f10.f62969a;
        if (t9 != 0) {
            w.t();
            w.f38234x = (String[]) t9;
        }
        g gVar = new g(str, colors, initState, f10);
        w.t();
        w.f38233k = gVar;
        add(w);
        E0 e10 = new E0();
        e10.p("Header");
        if (data != null) {
            e10.t();
            e10.f37962x = title;
            boolean z11 = this.newPlaylistLook || !this.isPlaylistCollaborator;
            e10.t();
            e10.f37963y = z11;
            if (!this.newPlaylistLook) {
                if (this.isPlaylistCollaborator) {
                    Playlist playlist = this.playlist;
                    LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
                    PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
                    if (kotlin.jvm.internal.l.c(playlistLibraryAttributes != null ? Boolean.valueOf(playlistLibraryAttributes.getIsPublic()) : null, Boolean.TRUE)) {
                        Playlist playlist2 = this.playlist;
                        String curatorName = (playlist2 == null || (attributes = playlist2.getAttributes()) == null) ? null : attributes.getCuratorName();
                        String string2 = curatorName != null ? this.ctx.getResources().getString(R.string.collaborator_playlist_edit_desc, curatorName) : this.viewModel.getUserPlaylistDescription();
                        kotlin.jvm.internal.l.d(string2);
                        e10.t();
                        e10.f37958H = string2;
                    }
                } else {
                    String userPlaylistDescription = this.viewModel.getUserPlaylistDescription();
                    e10.t();
                    e10.f37958H = userPlaylistDescription;
                }
            }
            if (this.newPlaylistLook) {
                Boolean bool = Boolean.FALSE;
                pair = new Pair(bool, bool);
            } else if (this.isPlaylistCollaborator) {
                Playlist playlist3 = this.playlist;
                LibraryAttributes libraryAttributes2 = playlist3 != null ? playlist3.getLibraryAttributes() : null;
                PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                pair = new Pair(Boolean.valueOf(kotlin.jvm.internal.l.c(playlistLibraryAttributes2 != null ? Boolean.valueOf(playlistLibraryAttributes2.getIsPublic()) : null, Boolean.TRUE)), Boolean.FALSE);
            } else {
                Boolean bool2 = Boolean.TRUE;
                pair = new Pair(bool2, bool2);
            }
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
            e10.t();
            e10.f37959L = zBooleanValue;
            e10.t();
            e10.f37960M = zBooleanValue2;
            C1443o3 c1443o3 = new C1443o3(this, 5);
            e10.t();
            e10.f37961k = c1443o3;
            F0 f11 = new F0(this);
            e10.t();
            e10.l = f11;
        }
        add(e10);
        if (!this.hidePublicSwitch) {
            C3614k1 c3614k1 = new C3614k1();
            c3614k1.p("social_switch");
            Float fValueOf = Float.valueOf(this.ctx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
            c3614k1.t();
            c3614k1.f43604M = fValueOf;
            String string3 = this.ctx.getResources().getString(R.string.playlist_public_label);
            c3614k1.t();
            c3614k1.f43606x = string3;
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
            c3614k1.t();
            c3614k1.f43602H = boolValueOf;
            G0 g10 = new G0(this, 7);
            c3614k1.t();
            c3614k1.f43605k = g10;
            add(c3614k1);
        }
        if (data != null) {
            data.numOfItems();
        }
        if (data != null && data.numOfItems() > 0) {
            int iNumOfItems = data.numOfItems();
            for (int i10 = 0; i10 < iNumOfItems; i10++) {
                MediaEntity mediaEntityK = data.k(i10);
                if (mediaEntityK != null) {
                    if (this.shouldUpdateHeaderOnly) {
                        androidx.lifecycle.C cLifecycleOwner = this.callbacks.lifecycleOwner();
                        p337q7.e eVar = new p337q7.e(mediaEntityK);
                        eVar.l = cLifecycleOwner;
                        int instanceCount = getInstanceCount(mediaEntityK);
                        eVar.p("entity: " + mediaEntityK.getId() + "-" + instanceCount);
                        Attributes attributes2 = mediaEntityK.getAttributes();
                        if (attributes2 != null && (name2 = attributes2.getName()) != null) {
                            eVar.t();
                            eVar.f69443M = name2;
                        }
                        Attributes attributes3 = mediaEntityK.getAttributes();
                        if (attributes3 != null && (artistName2 = attributes3.getArtistName()) != null) {
                            eVar.t();
                            eVar.f69444Q = artistName2;
                        }
                        Attributes attributes4 = mediaEntityK.getAttributes();
                        String contentRating = attributes4 != null ? attributes4.getContentRating() : null;
                        boolean z12 = contentRating == null || contentRating.length() == 0;
                        eVar.t();
                        eVar.f69447V = !z12;
                        Attributes attributes5 = mediaEntityK.getAttributes();
                        if (attributes5 != null && (isPlaying = attributes5.getIsPlaying()) != null) {
                            boolean zBooleanValue3 = isPlaying.booleanValue();
                            eVar.t();
                            eVar.f69446U = zBooleanValue3;
                        }
                        eVar.t();
                        eVar.f69448W = false;
                        boolean zIsAvailable = mediaEntityK.isAvailable();
                        eVar.t();
                        eVar.f69450Y = zIsAvailable;
                        Attributes attributes6 = mediaEntityK.getAttributes();
                        if (attributes6 != null && (durationInMillis = attributes6.getDurationInMillis()) != null) {
                            String strD = com.apple.android.music.collection.mediaapi.controller.b.c.d(durationInMillis.longValue());
                            eVar.t();
                            eVar.f69445T = strD;
                        }
                        int i11 = 100;
                        if (!mediaEntityK.isAvailable()) {
                            eVar.R(100);
                        } else if (mediaEntityK.getLibraryAttributes() != null) {
                            com.apple.android.music.collection.mediaapi.controller.b bVar = this.playlistPresenter;
                            LibraryAttributes libraryAttributes4 = mediaEntityK.getLibraryAttributes();
                            Boolean boolValueOf2 = libraryAttributes4 != null ? Boolean.valueOf(libraryAttributes4.getInMyLibrary()) : null;
                            LibraryAttributes libraryAttributes5 = mediaEntityK.getLibraryAttributes();
                            Boolean boolValueOf3 = libraryAttributes5 != null ? Boolean.valueOf(libraryAttributes5.getIsDownloaded()) : null;
                            bVar.getClass();
                            kotlin.jvm.internal.l.d(boolValueOf2);
                            if (boolValueOf2.booleanValue()) {
                                kotlin.jvm.internal.l.d(boolValueOf3);
                                if (!boolValueOf3.booleanValue()) {
                                    i11 = 1;
                                }
                            } else {
                                i11 = 0;
                            }
                            eVar.R(i11);
                        }
                        add(eVar);
                    } else if (!this.newPlaylistLook) {
                        androidx.lifecycle.C cLifecycleOwner2 = this.callbacks.lifecycleOwner();
                        p337q7.g gVar2 = new p337q7.g(mediaEntityK);
                        gVar2.l = cLifecycleOwner2;
                        int instanceCount2 = getInstanceCount(mediaEntityK);
                        gVar2.p("entity: " + mediaEntityK.getId() + "-" + instanceCount2);
                        Attributes attributes7 = mediaEntityK.getAttributes();
                        String str2 = "";
                        if (attributes7 == null || (name = attributes7.getName()) == null) {
                            name = "";
                        }
                        gVar2.t();
                        gVar2.f69495y = name;
                        Attributes attributes8 = mediaEntityK.getAttributes();
                        if (attributes8 != null && (artistName = attributes8.getArtistName()) != null) {
                            str2 = artistName;
                        }
                        gVar2.t();
                        gVar2.f69489H = str2;
                        Attributes attributes9 = mediaEntityK.getAttributes();
                        String contentRating2 = attributes9 != null ? attributes9.getContentRating() : null;
                        boolean z13 = contentRating2 == null || contentRating2.length() == 0;
                        gVar2.t();
                        gVar2.f69490L = !z13;
                        gVar2.t();
                        gVar2.f69491M = i10;
                        boolean zContains = getSelectedItems().contains(Integer.valueOf(i10));
                        gVar2.t();
                        gVar2.f69492Q = zContains;
                        I i12 = new I(this, i10);
                        gVar2.t();
                        gVar2.f69504U = i12;
                        add(gVar2);
                    }
                }
            }
        }
        if (!this.shouldUpdateHeaderOnly && !this.newPlaylistLook) {
            D0 d10 = new D0();
            d10.p("add_music");
            String string4 = this.ctx.getResources().getString(R.string.playlist_edit_add_music);
            d10.t();
            d10.f37943k = string4;
            Fd.b bVar2 = new Fd.b(this, 9);
            d10.t();
            d10.l = new q0(bVar2);
            add(d10);
        }
        this.mDuplicateIds.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$10$lambda$7(final NewPlaylistPageController newPlaylistPageController, E0 e10, AbstractC3235l.a aVar, int i10) {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6113sa abstractC6113sa = viewDataBinding instanceof AbstractC6113sa ? (AbstractC6113sa) viewDataBinding : null;
        if (abstractC6113sa != null) {
            CustomEditText collectionHeaderTitle = abstractC6113sa.f73458Y;
            kotlin.jvm.internal.l.f(collectionHeaderTitle, "collectionHeaderTitle");
            Editable text = collectionHeaderTitle.getText();
            CustomEditText customEditText = abstractC6113sa.f73457X;
            if (text == null || text.length() == 0) {
                InterfaceC1721r0 interfaceC1721r2 = newPlaylistPageController.titleEditListenerJob;
                if (interfaceC1721r2 != null && interfaceC1721r2.isActive() && (interfaceC1721r0 = newPlaylistPageController.titleEditListenerJob) != null) {
                    interfaceC1721r0.a(null);
                }
                newPlaylistPageController.titleEditListenerJob = C1699g.c(androidx.lifecycle.c0.a(newPlaylistPageController.viewModel), null, null, newPlaylistPageController.new h(collectionHeaderTitle, null), 3);
                collectionHeaderTitle.setOnFocusChangeListener(null);
                collectionHeaderTitle.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: o7.H
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z10) {
                        this.f66894a.isEditTextFocused = z10;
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
            InterfaceC1721r0 interfaceC1721r3 = newPlaylistPageController.titleEditListenerJob;
            if (interfaceC1721r3 != null && interfaceC1721r3.isActive() && (interfaceC1721r1 = newPlaylistPageController.titleEditListenerJob) != null) {
                interfaceC1721r1.a(null);
            }
            newPlaylistPageController.titleEditListenerJob = C1699g.c(androidx.lifecycle.c0.a(newPlaylistPageController.viewModel), null, null, newPlaylistPageController.new i(collectionHeaderTitle, null), 3);
            collectionHeaderTitle.setOnFocusChangeListener(null);
            collectionHeaderTitle.setOnFocusChangeListener(new com.apple.android.music.search.fragments.viewpager.m(newPlaylistPageController, 1));
            customEditText.removeTextChangedListener(newPlaylistPageController.descTextWatcher);
            customEditText.addTextChangedListener(newPlaylistPageController.descTextWatcher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$10$lambda$9(NewPlaylistPageController newPlaylistPageController, E0 e10, AbstractC3235l.a aVar) {
        InterfaceC1721r0 interfaceC1721r0;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6113sa abstractC6113sa = viewDataBinding instanceof AbstractC6113sa ? (AbstractC6113sa) viewDataBinding : null;
        if (abstractC6113sa != null) {
            abstractC6113sa.f73458Y.setOnFocusChangeListener(null);
            abstractC6113sa.f73457X.removeTextChangedListener(newPlaylistPageController.descTextWatcher);
            InterfaceC1721r0 interfaceC1721r1 = newPlaylistPageController.titleEditListenerJob;
            if (interfaceC1721r1 == null || !interfaceC1721r1.isActive() || (interfaceC1721r0 = newPlaylistPageController.titleEditListenerJob) == null) {
                return;
            }
            interfaceC1721r0.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$14$lambda$13(final NewPlaylistPageController newPlaylistPageController, C3614k1 c3614k1, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        final Pd pd2 = viewDataBinding instanceof Pd ? (Pd) viewDataBinding : null;
        if (pd2 != null) {
            int color = newPlaylistPageController.ctx.getColor(R.color.secondary_label_color);
            CustomTextView customTextView = pd2.f70845Y;
            customTextView.setTextColor(color);
            customTextView.setTextSize(f1.c(newPlaylistPageController.ctx.getResources().getDimension(R.dimen.collection_header_public_playlist_switch_textsize), newPlaylistPageController.ctx));
            pd2.f70846Z.setOnClickListener(new View.OnClickListener() { // from class: o7.F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewPlaylistPageController.buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(pd2, newPlaylistPageController, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(Pd pd2, NewPlaylistPageController newPlaylistPageController, View view) {
        boolean zIsChecked = pd2.f70846Z.isChecked();
        newPlaylistPageController.callbacks.setUserChangedPlaylistVisibility(true);
        newPlaylistPageController.getSession().makePlaylistVisible(zIsChecked);
        Context context = newPlaylistPageController.ctx;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.TOGGLE;
        String str = zIsChecked ? DISCOVERY_ON_TARGET_ID : DISCOVERY_OFF_TARGET_ID;
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.b.t(context, ClickEvent.ClickTargetType.button, clickActionType, str, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$22$lambda$21(final NewPlaylistPageController newPlaylistPageController, final int i10, p337q7.g gVar, q7.f.a aVar, int i11) {
        CustomCheckBox customCheckBox = aVar.f69501f;
        if (customCheckBox != null) {
            customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.G
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    NewPlaylistPageController.buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(this.f66892a, i10, compoundButton, z10);
                }
            });
        } else {
            kotlin.jvm.internal.l.m("checkBox");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(NewPlaylistPageController newPlaylistPageController, int i10, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        newPlaylistPageController.callbacks.editPlaylistSelectItem(i10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsNewPlaylist$lambda$24$lambda$23(NewPlaylistPageController newPlaylistPageController, D0 d10, AbstractC3235l.a aVar, View view, int i10) {
        newPlaylistPageController.callbacks.startAddMusicMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createTabLayout(TabLayout tabLayout) {
        if (this.isPlaylistCollaborator) {
            return;
        }
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(this.ctx.getResources().getDimensionPixelSize(R.dimen.default_padding));
        ViewPager2 viewPager2 = this.coverViewPager;
        if (viewPager2 != null) {
            viewPager2.setPageTransformer(bVar);
        }
        if (this.artworkTabLayoutMediator == null) {
            ViewPager2 viewPager3 = this.coverViewPager;
            kotlin.jvm.internal.l.d(viewPager3);
            RecyclerView.f adapter = viewPager3.getAdapter();
            kotlin.jvm.internal.l.e(adapter, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter");
            if (((c) adapter).f33600d.f33401f.size() > 1) {
                ViewPager2 viewPager4 = this.coverViewPager;
                kotlin.jvm.internal.l.d(viewPager4);
                com.google.android.material.tabs.c cVar = new com.google.android.material.tabs.c(tabLayout, viewPager4, true, new I0(this));
                this.artworkTabLayoutMediator = cVar;
                cVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createTabLayout$lambda$25(NewPlaylistPageController newPlaylistPageController, TabLayout.g tab, int i10) {
        kotlin.jvm.internal.l.g(tab, "tab");
        if (i10 == 0) {
            tab.f55156g.setBackground(newPlaylistPageController.ctx.getDrawable(R.drawable.camera_pagecontrol_selector));
        } else {
            tab.f55156g.setBackground(newPlaylistPageController.ctx.getDrawable(R.drawable.tab_background));
        }
        tab.f55156g.setPaddingRelative(newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.smaller_margin_10), 0, newPlaylistPageController.ctx.getResources().getDimensionPixelSize(R.dimen.smaller_margin_10), 0);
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

    private final CoverArtworkRecipe getRecipeForPosition(p277n7.a.C0776a artworkCover, List<String> adapterColors) {
        Integer numValueOf = Integer.valueOf(artworkCover.f65765b);
        ColorInfo colorInfo = new ColorInfo(B.m0(1, adapterColors.get(0)), B.m0(1, adapterColors.get(1)), B.m0(1, adapterColors.get(2)), B.m0(1, adapterColors.get(3)));
        Integer num = artworkCover.f65767d;
        kotlin.jvm.internal.l.d(num);
        return new CoverArtworkRecipe((String) null, numValueOf, colorInfo, B.m0(1, String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(num.intValue() & 16777215)}, 1))), 1, (C5263g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object registerTitleChangesListener(CustomEditText editText, Continuation<? super Unit> continuation) {
        InterfaceC1832g interfaceC1832gO;
        N n10 = new N(androidx.lifecycle.c0.a(this.viewModel));
        kotlin.jvm.internal.l.g(editText, "editText");
        n10.f66903c = Qj.q0.b(0, 0, null, 7);
        editText.addTextChangedListener(new L(n10));
        o0 o0Var = n10.f66903c;
        k0 k0VarE = o0Var != null ? Q0.e(o0Var) : null;
        if (k0VarE == null || (interfaceC1832gO = Q0.o(k0VarE)) == null) {
            return Unit.f62964a;
        }
        Object objK = Q0.k(interfaceC1832gO, new n(editText, null), continuation);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Set<? extends Integer> set, String str) {
        buildModels2((Set<Integer>) set, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cacheExpressionArtwork(String str, Bitmap bitmap, Continuation<? super Unit> continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f38484d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f38484d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object coverArtworkBitmap = jVar.f38482b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f38484d;
        try {
            if (i11 == 0) {
                r.b(coverArtworkBitmap);
                jVar.f38481a = this;
                jVar.f38484d = 1;
                coverArtworkBitmap = getCoverArtworkBitmap(str, bitmap, jVar);
                if (coverArtworkBitmap == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = jVar.f38481a;
                r.b(coverArtworkBitmap);
            }
            String str2 = (String) coverArtworkBitmap;
            if (str2 != null && str2.length() != 0) {
                this.getSession().setPlaylistProperty(J6.f.a.PLAYLIST_ARTWORK_URL, str2);
            }
        } catch (Exception unused) {
        }
        return Unit.f62964a;
    }

    public final void cleanup() {
        com.google.android.material.tabs.c cVar = this.artworkTabLayoutMediator;
        if (cVar != null) {
            cVar.b();
        }
        this.artworkTabLayoutMediator = null;
    }

    public final Object getCoverArtworkBitmap(String str, Bitmap bitmap, Continuation<? super String> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new l(str, bitmap, null), continuation);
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
        kotlin.jvm.internal.l.m("selectedItems");
        throw null;
    }

    public final J9.a getSession() {
        J9.a aVar = this.session;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.l.m("session");
        throw null;
    }

    public final boolean getShouldUpdateHeaderOnly() {
        return this.shouldUpdateHeaderOnly;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
        addModelBuildListener(this.mModelBuildLstnr);
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object savePlaylistExpression(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.savePlaylistExpression(kotlin.coroutines.Continuation):java.lang.Object");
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
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.selectedItems = set;
    }

    public final void setSession(J9.a aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.session = aVar;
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
        J9.a playlistSession = this.viewModel.getPlaylistSession();
        if (playlistSession != null) {
            setSession(playlistSession);
            if (selectedItemsPositionIndex == null) {
                selectedItemsPositionIndex = z.f36260a;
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
            if (T0.i()) {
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
            MediaEntity mediaEntityK = getSession().k(0);
            if (mediaEntityK != null) {
                String id2 = (mediaEntityK.getPersistentId() == null || ((persistentId = mediaEntityK.getPersistentId()) != null && persistentId.longValue() == 0)) ? mediaEntityK.getId() : String.valueOf(mediaEntityK.getPersistentId());
                if (!kotlin.jvm.internal.l.c(this.firstItemId, id2)) {
                    this.colors = p277n7.a.b(mediaEntityK);
                    this.firstItemId = id2;
                }
            }
            n7.a.d dVar = n7.a.d.NONE;
            String playlistImageUrl = this.viewModel.getPlaylistImageUrl();
            if (!(playlistImageUrl == null || playlistImageUrl.length() == 0) && !kotlin.jvm.internal.l.c(this.viewModel.getPlaylistImageUrl(), "error url")) {
                CoverArtworkRecipe coverArtworkRecipeV = getSession().v();
                String version = coverArtworkRecipeV != null ? coverArtworkRecipeV.getVersion() : null;
                Objects.toString(this.viewModel.getCoverArtworkRecipe());
                if (version == null || !version.equals("1.0") || this.viewModel.getTempArtwork()) {
                    dVar = n7.a.d.CUSTOM_ARTWORK;
                } else {
                    CoverArtworkRecipe coverArtworkRecipeV2 = getSession().v();
                    Integer id3 = coverArtworkRecipeV2 != null ? coverArtworkRecipeV2.getId() : null;
                    kotlin.jvm.internal.l.d(id3);
                    this.currentGeneratedArt = id3.intValue();
                    dVar = n7.a.d.GENERATED_ARTWORK;
                }
            } else if (this.viewModel.getPlaylistImageUrls() != null) {
                dVar = n7.a.d.FOUR_UP;
            }
            Objects.toString(dVar);
            buildModelsNewPlaylist(getSession(), playlistTitle, this.colors, dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements TextWatcher {
        public k() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            NewPlaylistPageController newPlaylistPageController = NewPlaylistPageController.this;
            newPlaylistPageController.getSession().setPlaylistProperty(J6.f.a.PLAYLIST_DESCRIPTION, newPlaylistPageController.viewModel.getUserPlaylistDescription());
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

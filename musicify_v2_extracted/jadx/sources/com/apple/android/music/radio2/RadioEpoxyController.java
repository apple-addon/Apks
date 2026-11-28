package com.apple.android.music.radio2;

import J3.C1334e;
import J4.U2;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.util.TypedValue;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.Typed4EpoxyController;
import com.airbnb.epoxy.X;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.h0;
import com.airbnb.epoxy.i0;
import com.apple.android.music.C0;
import com.apple.android.music.C3587e1;
import com.apple.android.music.C3610j0;
import com.apple.android.music.C3616l0;
import com.apple.android.music.C4037r0;
import com.apple.android.music.C4193x0;
import com.apple.android.music.C4195y0;
import com.apple.android.music.C4197z0;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.o1;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.utils.L0;
import com.apple.android.music.utils.f1;
import com.apple.android.music.utils.i1;
import com.apple.android.music.v1;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.material.card.MaterialCardView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p202ja.C5143u0;
import p338q8.AbstractC5908g7;
import p338q8.AbstractC5945ia;
import p338q8.AbstractC6016me;
import p338q8.G8;
import p338q8.H7;
import p338q8.Kc;
import p338q8.Me;
import p338q8.O7;
import p338q8.S8;
import p338q8.W2;
import p338q8.X8;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\b\u0006*\u0002 \u0001\b\u0007\u0018\u0000 £\u00012N\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0002¤\u0001B/\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00172\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b$\u0010#Jc\u0010)\u001a\u00020\u00172\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010-J'\u00103\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104JQ\u00106\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b6\u00107JA\u0010B\u001a\u0004\u0018\u00010A2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00052\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u0007H\u0002¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020\u00172\u0006\u00109\u001a\u0002082\b\u0010D\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bE\u0010FJ/\u0010K\u001a\u00020>2\n\u0010H\u001a\u0006\u0012\u0002\b\u00030G2\n\u0010I\u001a\u0006\u0012\u0002\b\u00030G2\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0004\bK\u0010LJa\u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0S2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\b\u0010P\u001a\u0004\u0018\u00010\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020>H\u0002¢\u0006\u0004\bV\u0010WJO\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020U0S2\u0006\u0010;\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\b\u0010P\u001a\u0004\u0018\u00010\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020>H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\\\u0010]Jc\u0010`\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0010\b\u0002\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b`\u0010aJQ\u0010b\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bb\u00107J\u001f\u0010c\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bc\u0010dJ!\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010^\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bf\u0010gJ!\u0010j\u001a\u0002012\u0006\u0010h\u001a\u00020\u000b2\b\u0010i\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u00172\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bl\u0010mJ)\u0010o\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\b\u0010n\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bo\u0010pJ\u001f\u0010r\u001a\u00020\u00072\u0006\u0010;\u001a\u00020q2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\br\u0010sJ~\u0010|\u001a\u00020\u0017*\u00020t2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00170u2\u0014\b\u0004\u0010x\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00170u2\u0014\b\u0004\u0010y\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00170u2(\b\u0004\u0010{\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030G\u0012\u0004\u0012\u00020U\u0012\b\u0012\u0006\u0012\u0002\b\u00030G\u0012\u0004\u0012\u00020\u00170zH\u0082\b¢\u0006\u0004\b|\u0010}R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010~R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u007fR\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0080\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0081\u0001R\u0017\u0010\u0082\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0084\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0083\u0001R\u0017\u0010\u0085\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u0017\u0010\u0086\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0083\u0001R\u0017\u0010\u0087\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0083\u0001R\u0017\u0010\u0088\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0083\u0001R8\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020 0\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¡\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/apple/android/music/radio2/RadioEpoxyController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lcom/apple/android/music/common/w0;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/radio2/RadioViewModel;", "mViewModel", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "LXa/b;", "mSocialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;LXa/b;Landroidx/lifecycle/C;)V", "", "pauseMotion", "()V", "restartMotion", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "data", "radioRecents", "badgingMap", "banner", "buildModels", "(Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/common/w0;)V", "idStr", "addDivider", "(Ljava/lang/String;)V", "heroRadioList", "", "index", "Lcom/apple/android/music/common/S0;", "viewCtrl", "buildLegacyRadioHeroList", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V", "galileoRadioList", "buildGalileoRadioStations", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "Landroidx/databinding/ViewDataBinding;", "viewBinding", "multiplyLiveRadio", Relationship.STATION_RELATIONSHIP_KEY, "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", "videoFlavor", "", "doCenterCrop", "eventLocationType", "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "prepareVideoForStation", "(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "compEvent", "cleanupVideoForStation", "(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V", "Lcom/airbnb/epoxy/w;", "currentModel", "previouslyBoundModel", "binding", "modelNeedsVideoPreparation", "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z", "Lcom/apple/android/music/mediaapi/models/StationEvent;", "show", "multiplyRadioList", "cardHeading", "cardDescription", "isMotionAvailable", "Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/C0;", "Lcom/airbnb/epoxy/l$a;", "createMultiplyStationModelBoundListener", "(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/z0;", "createGalileoStationModelBoundListener", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;", "Landroid/os/Bundle;", "createGalileoStationLongClickExtras", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;", "element", "contentsOverride", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "buildExpandedSwoosh", "buildLinksList", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;", "ctx", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "determineNextUpdateTime", "(Lcom/apple/android/music/mediaapi/models/StationEvent;)V", "seeAllImpression", "logEditorialElementImpression", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V", "Lcom/apple/android/music/mediaapi/models/RadioStation;", "getCaption", "(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;)Ljava/lang/String;", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "handleViewAttached", "handleViewDetached", "Lkotlin/Function3;", "handleBind", "multiplyRadioShowcaseParamBasicTypes", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V", "Landroid/content/Context;", "Lcom/apple/android/music/radio2/RadioViewModel;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "LXa/b;", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "I", "EXPANDED_SWOOSH_COLUMNS_ON_SCREEN", "EXPANDED_SWOOSH_ROWS_ON_SCREEN", "endSpacing", "itemSpacing", "peek", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "Lq8/W2;", "mBindingComp", "Lq8/W2;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "Lc8/c;", "mEpoxyVisRegistry", "Lc8/c;", "Lcom/airbnb/epoxy/M;", "mParentVisibilityTracker", "Lcom/airbnb/epoxy/M;", "", "mImpressionRecyclerViews", "Ljava/util/Set;", "com/apple/android/music/radio2/RadioEpoxyController$Q", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/radio2/RadioEpoxyController$Q;", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioEpoxyController extends Typed4EpoxyController<List<? extends EditorialElement>, MediaEntity[], Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>>, w0> {
    public static final int $stable = 8;
    private static final C4039b Companion = new C4039b();

    @Deprecated
    public static final boolean DEBUG = false;

    @Deprecated
    public static final float MOTION_START_HEIGHT_PERCENT = 99.0f;

    @Deprecated
    public static final float MOTION_START_WIDTH_PERCENT = 60.0f;
    private static final String TAG = "RadioEpoxyController";
    private final int EXPANDED_SWOOSH_COLUMNS_ON_SCREEN;
    private final int EXPANDED_SWOOSH_ROWS_ON_SCREEN;
    private final int STANDARD_SWOOSH_ITEMS_ON_SCREEN;
    private final int endSpacing;
    private final FloatingElementsViewModel floatingElementsViewModel;
    private N8.d impressionLogger;
    private final int itemSpacing;
    private final W2 mBindingComp;
    private final Context mCtx;
    private final p054c8.c mEpoxyVisRegistry;
    private final Set<RecyclerView> mImpressionRecyclerViews;
    private final Y7.b mMotionMgrRegistry;
    private final com.airbnb.epoxy.M mParentVisibilityTracker;
    private final Q mRecyclerViewAttachStateChangeListener;
    private final Xa.b mSocialBadging;
    private final RadioViewModel mViewModel;
    private final int peek;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A implements b0<C3587e1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioStation f47995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f47996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ StationEvent f47997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f47998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f47999e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ S0 f48000f;

        public A(RadioStation radioStation, EditorialElement editorialElement, StationEvent stationEvent, RadioEpoxyController radioEpoxyController, EditorialVideo editorialVideo, S0 s10) {
            this.f47995a = radioStation;
            this.f47996b = editorialElement;
            this.f47997c = stationEvent;
            this.f47998d = radioEpoxyController;
            this.f47999e = editorialVideo;
            this.f48000f = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Kc kc2 = viewDataBinding instanceof Kc ? (Kc) viewDataBinding : null;
            if (kc2 != null) {
                final StationEvent stationEvent = this.f47997c;
                final RadioStation radioStation = this.f47995a;
                final S0 s10 = this.f48000f;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
                        Curator curator = stationEvent.getCurator();
                        S0 s11 = s10;
                        int i11 = i10;
                        if (curator != null) {
                            s11.j(curator, view, i11, null);
                        }
                        s11.j(radioStation, view, i11, null);
                    }
                };
                ConstraintLayout constraintLayout = kc2.f70363d0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new o(s10, radioStation, i10, 0));
                EditorialElement editorialElement = this.f47996b;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(radioStation, kc2.f30564d, i10, "EditorialHero", editorialElement.getId(), null, 96);
                bVarC.f13242j = stationEvent.getTitle();
                RadioEpoxyController radioEpoxyController = this.f47998d;
                bVarC.f13243k = C1334e.a(radioEpoxyController.mCtx.getString(com.apple.android.music.R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                EditorialVideo editorialVideo = this.f47999e;
                bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                kc2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B implements h0<C3587e1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ StationEvent f48003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48004d;

        public B(RadioStation radioStation, EditorialElement editorialElement, StationEvent stationEvent, RadioEpoxyController radioEpoxyController) {
            this.f48001a = radioStation;
            this.f48002b = editorialElement;
            this.f48003c = stationEvent;
            this.f48004d = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            Kc kc2 = viewDataBinding instanceof Kc ? (Kc) viewDataBinding : null;
            if (kc2 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = kc2.f70367h0.getSurfaceTextureListener();
                if (kc2.f70373n0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = RadioEpoxyController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                    Objects.toString(kc2.f70366g0);
                }
                RadioStation radioStation = this.f48001a;
                EditorialElement editorialElement = this.f48002b;
                StationEvent stationEvent = this.f48003c;
                RadioEpoxyController radioEpoxyController = this.f48004d;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        dVar.b();
                        N8.c.b bVarC = com.apple.android.music.metrics.c.c(radioStation, kc2.f30564d, -1, "EditorialHero", editorialElement.getId(), null, 96);
                        bVarC.f13242j = stationEvent.getTitle();
                        bVarC.f13243k = C1334e.a(radioEpoxyController.mCtx.getString(com.apple.android.music.R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                        bVarC.l = true;
                        bVarC.f13244m = true;
                        N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.k(bVarC.a(), editorialElement.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        dVar2.a();
                        N8.c.b bVarC2 = com.apple.android.music.metrics.c.c(radioStation, kc2.f30564d, -1, "EditorialHero", editorialElement.getId(), null, 96);
                        bVarC2.f13242j = stationEvent.getTitle();
                        bVarC2.f13243k = C1334e.a(radioEpoxyController.mCtx.getString(com.apple.android.music.R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                        bVarC2.l = true;
                        bVarC2.f13244m = false;
                        N8.d impressionLogger2 = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.k(bVarC2.a(), editorialElement.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C implements i0<C3587e1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ StationEvent f48007c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48008d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f48009e;

        public C(EditorialElement editorialElement, RadioStation radioStation, StationEvent stationEvent, EditorialVideo editorialVideo, RadioEpoxyController radioEpoxyController) {
            this.f48005a = radioStation;
            this.f48006b = editorialElement;
            this.f48007c = stationEvent;
            this.f48008d = radioEpoxyController;
            this.f48009e = editorialVideo;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Kc kc2 = viewDataBinding instanceof Kc ? (Kc) viewDataBinding : null;
                if (kc2 != null) {
                    Object tag = kc2.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f48006b;
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(this.f48005a, kc2.f30564d, iIntValue, "EditorialHero", editorialElement.getId(), null, 96);
                    StationEvent stationEvent = this.f48007c;
                    bVarC.f13242j = stationEvent.getTitle();
                    RadioEpoxyController radioEpoxyController = this.f48008d;
                    bVarC.f13243k = C1334e.a(radioEpoxyController.mCtx.getString(com.apple.android.music.R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                    EditorialVideo editorialVideo = this.f48009e;
                    bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements b0<C3587e1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48012c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48013d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ S0 f48014e;

        public D(RadioStation radioStation, EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController, S0 s10) {
            this.f48010a = radioStation;
            this.f48011b = editorialElement;
            this.f48012c = mediaEntity;
            this.f48013d = radioEpoxyController;
            this.f48014e = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Kc kc2 = viewDataBinding instanceof Kc ? (Kc) viewDataBinding : null;
            if (kc2 != null) {
                final RadioStation radioStation = this.f48010a;
                final S0 s10 = this.f48014e;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
                        s10.j(radioStation, view, i10, null);
                    }
                };
                ConstraintLayout constraintLayout = kc2.f70363d0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.q
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(radioStation, view, i10, null);
                    }
                });
                EditorialElement editorialElement = this.f48011b;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(radioStation, kc2.f30564d, i10, "EditorialHero", editorialElement.getId(), null, 96);
                MediaEntity mediaEntity = this.f48012c;
                Attributes attributes = mediaEntity.getAttributes();
                bVarC.f13242j = attributes != null ? attributes.getDesignBadge() : null;
                Attributes attributes2 = mediaEntity.getAttributes();
                bVarC.f13243k = attributes2 != null ? attributes2.getDesignTag() : null;
                N8.d impressionLogger = this.f48013d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                kc2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends p054c8.a {
        public E() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F implements b0<C4037r0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Link f48016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ S0 f48019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f48020e;

        public F(Link link, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController, S0 s10, int i10) {
            this.f48016a = link;
            this.f48017b = editorialElement;
            this.f48018c = radioEpoxyController;
            this.f48019d = s10;
            this.f48020e = i10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            G8 g10 = viewDataBinding instanceof G8 ? (G8) viewDataBinding : null;
            if (g10 != null) {
                final Link link = this.f48016a;
                final S0 s10 = this.f48019d;
                final int i11 = this.f48020e;
                g10.f70011X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.menuItem);
                        Link link2 = link;
                        view.setTag(R.id.metrics_action_detail, new Pair("genre", link2.getLabel()));
                        s10.j(link2.toMediaEntity(), view, i11, null);
                    }
                });
                EditorialElement editorialElement = this.f48017b;
                View view = g10.f30564d;
                N8.c.b bVarA = com.apple.android.music.metrics.c.a(link, view, i10, editorialElement);
                N8.d impressionLogger = this.f48018c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarA.a(), editorialElement.getId());
                }
                view.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G implements i0<C4037r0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Link f48021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48023c;

        public G(Link link, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController) {
            this.f48021a = link;
            this.f48022b = editorialElement;
            this.f48023c = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                G8 g10 = viewDataBinding instanceof G8 ? (G8) viewDataBinding : null;
                if (g10 != null) {
                    View view = g10.f30564d;
                    Object tag = view.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    Link link = this.f48021a;
                    EditorialElement editorialElement = this.f48022b;
                    N8.c.b bVarA = com.apple.android.music.metrics.c.a(link, view, iIntValue, editorialElement);
                    N8.d impressionLogger = this.f48023c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarA.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H implements b0<o1, AbstractC3235l.a> {
        public H() {
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC6016me abstractC6016me = viewDataBinding instanceof AbstractC6016me ? (AbstractC6016me) viewDataBinding : null;
            if (abstractC6016me != null) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                abstractC6016me.f72983a0.setOnClickListener(new Ca.b(radioEpoxyController.getViewController(radioEpoxyController.mCtx, null), 1));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I implements b0<C3610j0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionItemView f48026b;

        public I(BaseCollectionItemView baseCollectionItemView) {
            this.f48026b = baseCollectionItemView;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC5908g7 abstractC5908g7 = viewDataBinding instanceof AbstractC5908g7 ? (AbstractC5908g7) viewDataBinding : null;
            if (abstractC5908g7 != null) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                abstractC5908g7.f72423X.setOnClickListener(new com.apple.android.music.common.actionsheet.P(radioEpoxyController.getViewController(radioEpoxyController.mCtx, null), 1, this.f48026b));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f48030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48031e;

        public J(EditorialElement editorialElement, int i10, N8.c.b bVar, p054c8.b bVar2) {
            this.f48028b = editorialElement;
            this.f48029c = i10;
            this.f48030d = bVar;
            this.f48031e = bVar2;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f48031e;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f48028b, this.f48029c, this.f48030d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class K implements g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48032a;

        public K(p054c8.b bVar) {
            this.f48032a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f48032a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class L implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f48036d;

        public L(EditorialElement editorialElement, int i10, N8.c.b bVar) {
            this.f48034b = editorialElement;
            this.f48035c = i10;
            this.f48036d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f48034b, this.f48035c, this.f48036d);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class M implements b0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f48037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f48038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48039c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48040d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48041e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ S0 f48042f;

        public M(MediaEntity mediaEntity, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController, S0 s10) {
            this.f48039c = mediaEntity;
            this.f48040d = editorialElement;
            this.f48041e = radioEpoxyController;
            this.f48042f = s10;
        }

        public final void a(Me me2) {
            String str;
            Integer num = this.f48037a;
            kotlin.jvm.internal.l.d(num);
            me2.f70585b0.setVisibility((num.intValue() <= 1 || !((str = me2.f70593j0) == null || Gj.A.Q(str))) ? 0 : 8);
            this.f48037a = null;
            this.f48038b = null;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
            if (me2 != null) {
                me2.f70587d0.post(new U2(this, 3, me2));
                me2.f70585b0.post(new s(this, 0, me2));
                ConstraintLayout constraintLayout = me2.f70586c0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                final RadioEpoxyController radioEpoxyController = this.f48041e;
                layoutParams.height = radioEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final MediaEntity mediaEntity = this.f48039c;
                final S0 s10 = this.f48042f;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.j(mediaEntity, view, i10, null);
                    }
                });
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.u
                    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Bundle bundleCreateGalileoStationLongClickExtras;
                        MediaEntity mediaEntity2 = mediaEntity;
                        if (mediaEntity2 instanceof RadioStation) {
                            Attributes attributes = mediaEntity2.getAttributes();
                            if (attributes != null ? kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE) : false) {
                                bundleCreateGalileoStationLongClickExtras = radioEpoxyController.createGalileoStationLongClickExtras(mediaEntity2);
                            } else {
                                bundleCreateGalileoStationLongClickExtras = null;
                            }
                        } else {
                            bundleCreateGalileoStationLongClickExtras = null;
                        }
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(mediaEntity2, view, i10, bundleCreateGalileoStationLongClickExtras);
                    }
                });
                EditorialElement editorialElement = this.f48040d;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, i10, "ShelfItem", editorialElement.getId(), null, 96);
                N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                me2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class N implements g0<v1, AbstractC3235l.a> {
        public N() {
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
            if (me2 != null) {
                me2.f70586c0.getLayoutParams().height = RadioEpoxyController.this.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_wrap_content);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class O implements i0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48046c;

        public O(EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController) {
            this.f48044a = radioEpoxyController;
            this.f48045b = mediaEntity;
            this.f48046c = editorialElement;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = this.f48044a;
                Xa.b bVar = radioEpoxyController.mSocialBadging;
                MediaEntity mediaEntity = this.f48045b;
                bVar.a(mediaEntity);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
                if (me2 != null) {
                    Object tag = me2.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f48046c;
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, iIntValue, "ShelfItem", editorialElement.getId(), null, 96);
                    N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class P extends p054c8.a {
        public P() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Q implements View.OnAttachStateChangeListener {
        public Q() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.a((RecyclerView) v9);
                } else {
                    radioEpoxyController.mImpressionRecyclerViews.add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m((RecyclerView) v9);
                } else {
                    radioEpoxyController.mImpressionRecyclerViews.remove(v9);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class R implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48049a;

        public R(String str, String str2, RadioEpoxyController radioEpoxyController) {
            this.f48049a = radioEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = RadioEpoxyController.TAG;
            this.f48049a.mEpoxyVisRegistry.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class S implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView.SurfaceTextureListener f48050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48051b;

        public S(TextureView.SurfaceTextureListener surfaceTextureListener, String str, String str2, RadioEpoxyController radioEpoxyController) {
            this.f48050a = surfaceTextureListener;
            this.f48051b = radioEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = RadioEpoxyController.TAG;
            Objects.toString(this.f48050a);
            this.f48051b.mEpoxyVisRegistry.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class T implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48052a;

        public T(TextureView textureView, String str, String str2, RadioEpoxyController radioEpoxyController) {
            this.f48052a = radioEpoxyController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String unused = RadioEpoxyController.TAG;
            this.f48052a.mEpoxyVisRegistry.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class U extends C0 {

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<AbstractC3235l.a, Unit> f48053Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<AbstractC3235l.a, Unit> f48054Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ p308oi.q<AbstractC3245w<?>, AbstractC3235l.a, AbstractC3245w<?>, Unit> f48055a0;

        /* JADX WARN: Multi-variable type inference failed */
        public U(p308oi.l<? super AbstractC3235l.a, Unit> lVar, p308oi.l<? super AbstractC3235l.a, Unit> lVar2, p308oi.q<? super AbstractC3245w<?>, ? super AbstractC3235l.a, ? super AbstractC3245w<?>, Unit> qVar) {
            this.f48053Y = lVar;
            this.f48054Z = lVar2;
            this.f48055a0 = qVar;
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: E */
        public final void u(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f48053Y.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: F */
        public final void v(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f48054Z.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            this.f48055a0.invoke(this, holder, abstractC3245w);
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void u(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f48053Y.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f48054Z.invoke(vh2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class V implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView f48056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f48057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ D0.b f48058c;

        public V(TextureView textureView, Y7.d dVar, D0.b bVar) {
            this.f48056a = textureView;
            this.f48057b = dVar;
            this.f48058c = bVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            if (this.f48056a.getSurfaceTextureListener() == this.f48057b) {
                this.f48058c.invoke(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4038a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f48059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48060b;

        public C4038a(androidx.lifecycle.C c10, RadioEpoxyController radioEpoxyController) {
            this.f48059a = c10;
            this.f48060b = radioEpoxyController;
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f48060b.pauseMotion();
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = RadioEpoxyController.TAG;
            this.f48059a.getLifecycle().d(this);
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f48060b.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4039b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4040c implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f48064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48065e;

        public C4040c(EditorialElement editorialElement, int i10, N8.c.b bVar, p054c8.b bVar2) {
            this.f48062b = editorialElement;
            this.f48063c = i10;
            this.f48064d = bVar;
            this.f48065e = bVar2;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f48065e;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f48062b, this.f48063c, this.f48064d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4041d implements g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48066a;

        public C4041d(p054c8.b bVar) {
            this.f48066a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f48066a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4042e implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f48070d;

        public C4042e(EditorialElement editorialElement, int i10, N8.c.b bVar) {
            this.f48068b = editorialElement;
            this.f48069c = i10;
            this.f48070d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f48068b, this.f48069c, this.f48070d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4043f implements b0<C3616l0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ S0 f48074d;

        public C4043f(MediaEntity mediaEntity, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController, S0 s10) {
            this.f48071a = mediaEntity;
            this.f48072b = editorialElement;
            this.f48073c = radioEpoxyController;
            this.f48074d = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            O7 o10 = viewDataBinding instanceof O7 ? (O7) viewDataBinding : null;
            if (o10 != null) {
                final MediaEntity mediaEntity = this.f48071a;
                final S0 s10 = this.f48074d;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.j(mediaEntity, view, i10, null);
                    }
                };
                ConstraintLayout constraintLayout = o10.f70732a0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.m
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(mediaEntity, view, i10, null);
                    }
                });
                EditorialElement editorialElement = this.f48072b;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, o10.f30564d, i10, "ShelfItem", editorialElement.getId(), null, 96);
                N8.d impressionLogger = this.f48073c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), editorialElement.getId());
                }
                o10.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4044g implements i0<C3616l0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48077c;

        public C4044g(EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController) {
            this.f48075a = radioEpoxyController;
            this.f48076b = mediaEntity;
            this.f48077c = editorialElement;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = this.f48075a;
                Xa.b bVar = radioEpoxyController.mSocialBadging;
                MediaEntity mediaEntity = this.f48076b;
                bVar.a(mediaEntity);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                O7 o10 = viewDataBinding instanceof O7 ? (O7) viewDataBinding : null;
                if (o10 != null) {
                    Object tag = o10.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f48077c;
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, o10.f30564d, iIntValue, "ShelfItem", editorialElement.getId(), null, 96);
                    N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4045h extends p054c8.a {
        public C4045h() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4046i implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48082d;

        public C4046i(EditorialElement editorialElement, int i10, p054c8.b bVar) {
            this.f48080b = editorialElement;
            this.f48081c = i10;
            this.f48082d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f48082d;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f48080b, this.f48081c, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4047j implements g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48083a;

        public C4047j(p054c8.b bVar) {
            this.f48083a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f48083a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4048k implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48086c;

        public C4048k(EditorialElement editorialElement, int i10) {
            this.f48085b = editorialElement;
            this.f48086c = i10;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f48085b, this.f48086c, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4049l implements i0<C4197z0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48089c;

        public C4049l(EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController) {
            this.f48087a = mediaEntity;
            this.f48088b = editorialElement;
            this.f48089c = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            String subtitle;
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                X8 x10 = viewDataBinding instanceof X8 ? (X8) viewDataBinding : null;
                if (x10 != null) {
                    Object tag = x10.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f48088b;
                    String id2 = editorialElement.getId();
                    MediaEntity mediaEntity = this.f48087a;
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, x10.f30564d, iIntValue, "PowerSwooshItem", id2, null, 96);
                    bVarC.f13242j = mediaEntity.getTitle();
                    String title = mediaEntity.getTitle();
                    RadioStation radioStation = mediaEntity instanceof RadioStation ? (RadioStation) mediaEntity : null;
                    if (radioStation == null || (subtitle = radioStation.getTagline()) == null) {
                        subtitle = mediaEntity.getSubtitle();
                    }
                    bVarC.f13243k = C1334e.a(title, " ", subtitle);
                    bVarC.l = false;
                    N8.d impressionLogger = this.f48089c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4050m implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48093d;

        public C4050m(EditorialElement editorialElement, int i10, p054c8.b bVar) {
            this.f48091b = editorialElement;
            this.f48092c = i10;
            this.f48093d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f48093d;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f48091b, this.f48092c, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4051n implements g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48094a;

        public C4051n(p054c8.b bVar) {
            this.f48094a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f48094a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4052o implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48097c;

        public C4052o(EditorialElement editorialElement, int i10) {
            this.f48096b = editorialElement;
            this.f48097c = i10;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f48096b, this.f48097c, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4053p extends C0 {

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<ComponentRenderEvent> f48098Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48099Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48100a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48101b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo.Flavor f48102c0;

        public C4053p(kotlin.jvm.internal.F<ComponentRenderEvent> f10, RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, RadioStation radioStation, EditorialVideo.Flavor flavor) {
            this.f48098Y = f10;
            this.f48099Z = radioEpoxyController;
            this.f48100a0 = mediaEntity;
            this.f48101b0 = radioStation;
            this.f48102c0 = flavor;
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: F */
        public final void v(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a holder = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(holder, "holder");
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            this.f48099Z.cleanupVideoForStation(viewDataBinding, this.f48098Y.f62969a);
        }

        /* JADX WARN: Type inference failed for: r10v3, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            List<p020ai.u<String, String, String>> list;
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            RadioEpoxyController radioEpoxyController = this.f48099Z;
            if (radioEpoxyController.modelNeedsVideoPreparation(this, abstractC3245w, viewDataBinding)) {
                String unused = RadioEpoxyController.TAG;
                RadioStation radioStation = this.f48101b0;
                radioStation.getTitle();
                ViewDataBinding viewDataBinding2 = holder.f37500a;
                kotlin.jvm.internal.l.f(viewDataBinding2, "getDataBinding(...)");
                this.f48098Y.f62969a = radioEpoxyController.prepareVideoForStation(viewDataBinding2, this.f48100a0, radioStation, this.f48102c0, true, "PowerSwooshItem");
            }
            if ((abstractC3245w instanceof C0) && (list = this.f37918V) != null && list.isEmpty() && ((C0) abstractC3245w).f37918V == null) {
                String unused2 = RadioEpoxyController.TAG;
                radioEpoxyController.mEpoxyVisRegistry.a();
            }
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a holder) {
            kotlin.jvm.internal.l.g(holder, "holder");
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            this.f48098Y.f62969a = this.f48099Z.prepareVideoForStation(viewDataBinding, this.f48100a0, this.f48101b0, this.f48102c0, true, "PowerSwooshItem");
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(Object obj) {
            AbstractC3235l.a holder = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(holder, "holder");
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            this.f48099Z.cleanupVideoForStation(viewDataBinding, this.f48098Y.f62969a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4054q implements h0<C0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ StationEvent f48105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48106d;

        public C4054q(RadioStation radioStation, EditorialElement editorialElement, StationEvent stationEvent, RadioEpoxyController radioEpoxyController) {
            this.f48103a = radioStation;
            this.f48104b = editorialElement;
            this.f48105c = stationEvent;
            this.f48106d = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            AbstractC5945ia abstractC5945ia = viewDataBinding instanceof AbstractC5945ia ? (AbstractC5945ia) viewDataBinding : null;
            if (abstractC5945ia != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC5945ia.f72624l0.getSurfaceTextureListener();
                if (abstractC5945ia.f72629q0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = RadioEpoxyController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                RadioStation radioStation = this.f48103a;
                EditorialElement editorialElement = this.f48104b;
                StationEvent stationEvent = this.f48105c;
                RadioEpoxyController radioEpoxyController = this.f48106d;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        dVar.b();
                        N8.c.b bVarC = com.apple.android.music.metrics.c.c(radioStation, abstractC5945ia.f30564d, -1, "PowerSwooshItem", editorialElement.getId(), null, 96);
                        bVarC.f13242j = radioStation.getTitle();
                        bVarC.f13243k = C1334e.a(stationEvent.getTitle(), " ", stationEvent.getSubtitle());
                        bVarC.l = true;
                        bVarC.f13244m = true;
                        N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.k(bVarC.a(), editorialElement.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        dVar2.a();
                        N8.c.b bVarC2 = com.apple.android.music.metrics.c.c(radioStation, abstractC5945ia.f30564d, -1, "PowerSwooshItem", editorialElement.getId(), null, 96);
                        bVarC2.f13242j = radioStation.getTitle();
                        bVarC2.f13243k = C1334e.a(stationEvent.getTitle(), " ", stationEvent.getSubtitle());
                        bVarC2.l = true;
                        bVarC2.f13244m = false;
                        N8.d impressionLogger2 = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.k(bVarC2.a(), editorialElement.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4055r implements i0<C0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ StationEvent f48110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f48111e;

        public C4055r(EditorialElement editorialElement, RadioStation radioStation, StationEvent stationEvent, EditorialVideo editorialVideo, RadioEpoxyController radioEpoxyController) {
            this.f48107a = radioEpoxyController;
            this.f48108b = radioStation;
            this.f48109c = editorialElement;
            this.f48110d = stationEvent;
            this.f48111e = editorialVideo;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = this.f48107a;
                Xa.b bVar = radioEpoxyController.mSocialBadging;
                RadioStation radioStation = this.f48108b;
                bVar.a(radioStation);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                AbstractC5945ia abstractC5945ia = viewDataBinding instanceof AbstractC5945ia ? (AbstractC5945ia) viewDataBinding : null;
                if (abstractC5945ia != null) {
                    Object tag = abstractC5945ia.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f48109c;
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(radioStation, abstractC5945ia.f30564d, iIntValue, "PowerSwooshItem", editorialElement.getId(), null, 96);
                    bVarC.f13242j = radioStation.getTitle();
                    StationEvent stationEvent = this.f48110d;
                    bVarC.f13243k = C1334e.a(stationEvent.getTitle(), " ", stationEvent.getSubtitle());
                    EditorialVideo editorialVideo = this.f48111e;
                    bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4056s extends C0 {
        public C4056s() {
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            List<p020ai.u<String, String, String>> list;
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            if ((abstractC3245w instanceof C0) && (list = this.f37918V) != null && list.isEmpty() && ((C0) abstractC3245w).f37918V == null) {
                String unused = RadioEpoxyController.TAG;
                RadioEpoxyController.this.mEpoxyVisRegistry.a();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4057t implements i0<C0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48115c;

        public C4057t(RadioStation radioStation, EditorialElement editorialElement) {
            this.f48114b = radioStation;
            this.f48115c = editorialElement;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                Xa.b bVar = radioEpoxyController.mSocialBadging;
                RadioStation radioStation = this.f48114b;
                bVar.a(radioStation);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                AbstractC5945ia abstractC5945ia = viewDataBinding instanceof AbstractC5945ia ? (AbstractC5945ia) viewDataBinding : null;
                if (abstractC5945ia != null) {
                    Object tag = abstractC5945ia.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f48115c;
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(radioStation, abstractC5945ia.f30564d, iIntValue, "PowerSwooshItem", editorialElement.getId(), null, 96);
                    bVarC.f13242j = radioStation.getTitle();
                    String title = radioStation.getTitle();
                    String tagline = radioStation.getTagline();
                    if (tagline == null) {
                        tagline = radioStation.getSubtitle();
                    }
                    bVarC.f13243k = C1334e.a(title, " ", tagline);
                    bVarC.l = false;
                    N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.k(bVarC.a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4058u extends p054c8.a {
        public C4058u() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C4059v extends p054c8.a {
        public C4059v() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            N8.d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w implements b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48121d;

        public w(EditorialElement editorialElement, int i10, p054c8.b bVar) {
            this.f48119b = editorialElement;
            this.f48120c = i10;
            this.f48121d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f48121d;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f48119b, this.f48120c, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x implements g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f48122a;

        public x(p054c8.b bVar) {
            this.f48122a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f48122a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y implements i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f48124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48125c;

        public y(EditorialElement editorialElement, int i10) {
            this.f48124b = editorialElement;
            this.f48125c = i10;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f48124b, this.f48125c, null);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends C3587e1 {

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<ComponentRenderEvent> f48126Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ RadioEpoxyController f48127Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48128a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final /* synthetic */ RadioStation f48129b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo.Flavor f48130c0;

        public z(kotlin.jvm.internal.F<ComponentRenderEvent> f10, RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, RadioStation radioStation, EditorialVideo.Flavor flavor) {
            this.f48126Y = f10;
            this.f48127Z = radioEpoxyController;
            this.f48128a0 = mediaEntity;
            this.f48129b0 = radioStation;
            this.f48130c0 = flavor;
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: F */
        public final void v(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            this.f48127Z.cleanupVideoForStation(viewDataBinding, this.f48126Y.f62969a);
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J */
        public final void h(AbstractC3235l.a vh2, AbstractC3245w<?> abstractC3245w) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            super.h(vh2, abstractC3245w);
            ViewDataBinding viewDataBinding = vh2.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            RadioEpoxyController radioEpoxyController = this.f48127Z;
            if (radioEpoxyController.modelNeedsVideoPreparation(this, abstractC3245w, viewDataBinding)) {
                String unused = RadioEpoxyController.TAG;
                RadioStation radioStation = this.f48129b0;
                radioStation.getTitle();
                ViewDataBinding viewDataBinding2 = vh2.f37500a;
                kotlin.jvm.internal.l.f(viewDataBinding2, "getDataBinding(...)");
                this.f48126Y.f62969a = radioEpoxyController.prepareVideoForStation(viewDataBinding2, this.f48128a0, radioStation, this.f48130c0, true, "EditorialHero");
            }
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            this.f48126Y.f62969a = this.f48127Z.prepareVideoForStation(viewDataBinding, this.f48128a0, this.f48129b0, this.f48130c0, true, "EditorialHero");
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            kotlin.jvm.internal.l.f(viewDataBinding, "getDataBinding(...)");
            this.f48127Z.cleanupVideoForStation(viewDataBinding, this.f48126Y.f62969a);
        }
    }

    public RadioEpoxyController(Context mCtx, RadioViewModel mViewModel, FloatingElementsViewModel floatingElementsViewModel, Xa.b mSocialBadging, androidx.lifecycle.C viewLifecycleOwner) {
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(mViewModel, "mViewModel");
        kotlin.jvm.internal.l.g(floatingElementsViewModel, "floatingElementsViewModel");
        kotlin.jvm.internal.l.g(mSocialBadging, "mSocialBadging");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.floatingElementsViewModel = floatingElementsViewModel;
        this.mSocialBadging = mSocialBadging;
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN = mCtx.getResources().getInteger(com.apple.android.music.R.integer.grid_b_column_count);
        this.EXPANDED_SWOOSH_COLUMNS_ON_SCREEN = mCtx.getResources().getInteger(com.apple.android.music.R.integer.grid_a_column_count);
        this.EXPANDED_SWOOSH_ROWS_ON_SCREEN = mCtx.getResources().getInteger(com.apple.android.music.R.integer.radio_station_expanded_swoosh_rows);
        this.endSpacing = mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.endMargin);
        this.itemSpacing = mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.dynamic_grid_peek);
        this.mBindingComp = new W2();
        this.mMotionMgrRegistry = new Y7.b();
        p054c8.c cVar = new p054c8.c();
        this.mEpoxyVisRegistry = cVar;
        this.mParentVisibilityTracker = new p054c8.b(cVar);
        this.mImpressionRecyclerViews = new LinkedHashSet();
        this.mRecyclerViewAttachStateChangeListener = new Q();
        viewLifecycleOwner.getLifecycle().a(new C4038a(viewLifecycleOwner, this));
    }

    private final void addDivider(String idStr) {
        com.apple.android.music.V v9 = new com.apple.android.music.V();
        v9.p(idStr);
        float dimension = this.mCtx.getResources().getDimension(com.apple.android.music.R.dimen.endMargin);
        v9.O(dimension);
        v9.N(dimension);
        add(v9);
    }

    private final N8.c.b addSectionHeader(EditorialElement element, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        MediaEntity[] entities2;
        Map<String, Relationship> relationships = element.getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship2 = relationships.get(EditorialElement.Relationship.ROOM)) == null || (entities2 = relationship2.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities2);
        Map<String, Relationship> relationships2 = element.getRelationships();
        MediaEntity mediaEntity2 = (relationships2 == null || (relationship = relationships2.get(Relationship.PRIMARY_CONTENT)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
        p020ai.t tVar = p223ka.d.f62653a;
        ka.d.a.a(this, this.mCtx, this.mBindingComp, element, mediaEntity2, viewCtrl, element.getTitle(), Boolean.valueOf(mediaEntity != null), true);
        return null;
    }

    private final void buildExpandedSwoosh(EditorialElement element, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        C3616l0 c3616l0;
        N8.c.b bVarAddSectionHeader = addSectionHeader(element, viewCtrl);
        Map<String, Relationship> relationships = element.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C4045h c4045h = new C4045h();
        c4045h.p("element:" + element.getId() + ":carousel");
        int i10 = this.EXPANDED_SWOOSH_ROWS_ON_SCREEN;
        int i11 = 0;
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                i11++;
            }
        }
        c4045h.D(Math.max(1, Math.min(i10, i11)));
        c4045h.G(this.EXPANDED_SWOOSH_COLUMNS_ON_SCREEN);
        c4045h.L(this.peek);
        int i12 = this.endSpacing;
        c4045h.K(new Carousel.b(i12, 0, i12, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
        c4045h.E(element.getId());
        p054c8.c registry = this.mEpoxyVisRegistry;
        kotlin.jvm.internal.l.g(registry, "registry");
        p054c8.b bVar = new p054c8.b(registry);
        c4045h.H(new C4040c(element, index, bVarAddSectionHeader, bVar));
        c4045h.I(new C4041d(bVar));
        c4045h.J(new C4042e(element, index, bVarAddSectionHeader));
        element.getId();
        element.getTitle();
        ArrayList arrayList = new ArrayList();
        int length = entities.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            MediaEntity mediaEntity2 = entities[i13];
            int i16 = i14 + 1;
            List<p020ai.u<String, String, String>> listB = this.mSocialBadging.b(mediaEntity2, badgingMap);
            if (mediaEntity2.getAttributes() != null) {
                MutableLiveData mutableLiveData = new MutableLiveData();
                String imageUrl = mediaEntity2.getImageUrl();
                if (imageUrl != null) {
                    mutableLiveData.setValue(new String[]{imageUrl});
                }
                CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null, false);
                C3616l0 c3616l1 = new C3616l0();
                int i17 = i14;
                c3616l1.p("element:" + element.getId() + ":relationship:" + mediaEntity2.getId());
                String artworkBGColor = mediaEntity2.getArtworkBGColor();
                c3616l1.t();
                c3616l1.f43619M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                c3616l1.t();
                c3616l1.f43629b0 = numValueOf;
                EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                c3616l1.t();
                c3616l1.f43621T = enumC3607i0;
                c3616l1.t();
                c3616l1.f43634y = mutableLiveData;
                Integer numValueOf2 = Integer.valueOf(this.mBindingComp.b(collectionItemView));
                c3616l1.t();
                c3616l1.f43620Q = numValueOf2;
                String strA = UtilsKt.a(mediaEntity2);
                c3616l1.t();
                c3616l1.f43617H = strA;
                boolean z10 = mediaEntity2.getUniversalCloudLibraryId() != null;
                c3616l1.t();
                c3616l1.f43618L = z10;
                String strM = H7.M(this.mCtx, collectionItemView);
                c3616l1.t();
                c3616l1.f43622U = strM;
                Integer numValueOf3 = Integer.valueOf(H7.N(this.mCtx, collectionItemView));
                c3616l1.t();
                c3616l1.f43623V = numValueOf3;
                String title = mediaEntity2.getTitle();
                c3616l1.t();
                c3616l1.f43624W = title;
                boolean zIsExplicit = mediaEntity2.isExplicit();
                c3616l1.t();
                c3616l1.f43630c0 = zIsExplicit;
                String strO = H7.O(collectionItemView);
                c3616l1.t();
                c3616l1.f43625X = strO;
                Integer numValueOf4 = Integer.valueOf(H7.L(collectionItemView));
                c3616l1.t();
                c3616l1.f43626Y = numValueOf4;
                String string = this.mCtx.getString(com.apple.android.music.R.string.station_provider_from, W2.B(collectionItemView));
                c3616l1.t();
                c3616l1.f43627Z = string;
                Integer numValueOf5 = Integer.valueOf(H7.K(collectionItemView));
                c3616l1.t();
                c3616l1.f43628a0 = numValueOf5;
                c3616l1.t();
                c3616l1.f43631d0 = listB;
                int i18 = (i17 - i15) % this.EXPANDED_SWOOSH_ROWS_ON_SCREEN;
                c3616l1.t();
                c3616l1.f43633x = i18;
                C4043f c4043f = new C4043f(mediaEntity2, element, this, viewCtrl);
                c3616l1.t();
                c3616l1.f43632k = c4043f;
                C4044g c4044g = new C4044g(element, mediaEntity2, this);
                c3616l1.t();
                c3616l1.l = c4044g;
                c3616l0 = c3616l1;
            } else {
                mediaEntity2.getTitle();
                i15++;
                c3616l0 = null;
            }
            if (c3616l0 != null) {
                arrayList.add(c3616l0);
            }
            i13++;
            i14 = i16;
            length = length;
            entities = entities;
        }
        c4045h.F(arrayList);
        add(c4045h);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0241  */
    private final void buildGalileoRadioStations(EditorialElement galileoRadioList, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        Object[] objArr;
        C0 c4056s;
        String str;
        EditorialElement editorialElement;
        Relationship relationship2;
        MediaEntity[] entities2;
        int i10;
        String str2;
        EditorialElement editorialElement2;
        C4197z0 c4197z0;
        Relationship relationship3;
        MediaEntity[] entities3;
        String subtitle;
        String strA;
        Relationship relationship4;
        MediaEntity[] entities4;
        MediaEntity mediaEntity;
        RadioEpoxyController radioEpoxyController = this;
        EditorialElement editorialElement3 = galileoRadioList;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
        boolean z10 = radioEpoxyController.mCtx.getResources().getBoolean(com.apple.android.music.R.bool.isrtl);
        Map<String, Relationship> relationships = editorialElement3.getRelationships();
        if (relationships == null || (relationship = relationships.get("children")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        int integer = radioEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.radio_live_showcase_column_count);
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity2 : entities) {
            Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
            if (((relationships2 == null || (relationship4 = relationships2.get("contents")) == null || (entities4 = relationship4.getEntities()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities4)) == null) ? null : mediaEntity.getAttributes()) != null) {
                buildGalileoRadioStations$lambda$44$lambda$25(arrayList, integer).add(mediaEntity2);
            }
        }
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (true) {
            String str3 = ":relationship:";
            String str4 = null;
            if (!it.hasNext()) {
                EditorialElement editorialElement4 = editorialElement3;
                C4195y0 c4195y0 = new C4195y0();
                c4195y0.p("header:multiplyRadioList:" + editorialElement4.getId());
                String editorialTitle = editorialElement4.getEditorialTitle();
                c4195y0.t();
                c4195y0.f51699k = editorialTitle;
                Attributes attributes = editorialElement4.getAttributes();
                String subtitle2 = attributes != null ? attributes.getSubtitle() : null;
                c4195y0.t();
                c4195y0.l = subtitle2;
                c4195y0.t();
                c4195y0.f51700x = true;
                radioEpoxyController.add(c4195y0);
                C4058u c4058u = radioEpoxyController.new C4058u();
                c4058u.p("element:" + editorialElement4.getId() + ":showcase-carousel");
                c4058u.G((float) radioEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.grid_a_column_count));
                c4058u.L(radioEpoxyController.peek);
                int i12 = radioEpoxyController.endSpacing;
                c4058u.K(new Carousel.b(i12, 0, i12, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.editorial_grouping_swoosh_margin_bottom), radioEpoxyController.itemSpacing));
                c4058u.E(editorialElement4.getId());
                p054c8.c registry = radioEpoxyController.mEpoxyVisRegistry;
                kotlin.jvm.internal.l.g(registry, "registry");
                p054c8.b bVar = new p054c8.b(registry);
                c4058u.H(radioEpoxyController.new C4050m(editorialElement4, index, bVar));
                c4058u.I(new C4051n(bVar));
                c4058u.J(radioEpoxyController.new C4052o(editorialElement4, index));
                ArrayList arrayList2 = new ArrayList();
                for (MediaEntity mediaEntity3 : entities) {
                    Map<String, Relationship> relationships3 = mediaEntity3.getRelationships();
                    if (relationships3 != null && (relationship2 = relationships3.get("contents")) != null && (entities2 = relationship2.getEntities()) != null) {
                        MediaEntity mediaEntity4 = (MediaEntity) p042bi.n.S(entities2);
                        if (mediaEntity4 != null) {
                            if (mediaEntity4 instanceof RadioStation) {
                                arrayList2.add(new Pair(mediaEntity4, mediaEntity3));
                            } else {
                                mediaEntity4.toString();
                            }
                        }
                        Unit unit = Unit.f62964a;
                    }
                }
                Object[] array = arrayList2.toArray(new Pair[0]);
                ArrayList arrayList3 = new ArrayList();
                int length = array.length;
                int i13 = 0;
                int i14 = 0;
                while (i14 < length) {
                    int i15 = i13 + 1;
                    Pair pair = (Pair) array[i14];
                    RadioStation radioStation = (RadioStation) pair.getFirst();
                    MediaEntity mediaEntity5 = (MediaEntity) pair.getSecond();
                    List<p020ai.u<String, String, String>> listB = radioEpoxyController.mSocialBadging.b(radioStation, badgingMap);
                    int i16 = i13;
                    StationEvent currentlyPlayingShow = radioEpoxyController.mViewModel.getCurrentlyPlayingShow(radioStation.getId());
                    int i17 = length;
                    if (currentlyPlayingShow != null) {
                        radioStation.getTitle();
                        currentlyPlayingShow.getTitle();
                        simpleDateFormat.format(currentlyPlayingShow.getStartTime());
                        simpleDateFormat.format(currentlyPlayingShow.getEndTime());
                        radioEpoxyController.determineNextUpdateTime(currentlyPlayingShow);
                        EditorialVideo.Flavor flavor = EditorialVideo.Flavor.MEDIUM_16x9;
                        EditorialVideo editorialVideo = currentlyPlayingShow.getEditorialVideo(flavor);
                        String heroImageUrl = (!C5143u0.c() || editorialVideo == null) ? currentlyPlayingShow.getHeroImageUrl() : editorialVideo.getPreviewFrameImageUrl();
                        String heroArtworkBGColor = (!C5143u0.c() || editorialVideo == null) ? currentlyPlayingShow.getHeroArtworkBGColor() : editorialVideo.getPreviewFrameArtworkBGColor();
                        String str5 = heroImageUrl;
                        objArr = array;
                        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                        C0 c4053p = new C4053p(new kotlin.jvm.internal.F(), this, mediaEntity5, radioStation, flavor);
                        String id2 = galileoRadioList.getId();
                        String id3 = mediaEntity5.getId();
                        String id4 = radioStation.getId();
                        StringBuilder sbB = A6.m.b("multiplyRadioList:", id2, ":multiplyLiveRadio:", id3, ":relationship:");
                        sbB.append(id4);
                        sbB.append(":showcase");
                        c4053p.p(sbB.toString());
                        c4053p.t();
                        c4053p.f37919W = true;
                        c4053p.t();
                        c4053p.f37920X = true;
                        c4053p.t();
                        c4053p.f37917U = i16;
                        c4053p.t();
                        c4053p.f37923y = heroArtworkBGColor;
                        c4053p.t();
                        c4053p.f37912H = str5;
                        String hlsVideoUrl = (!C5143u0.c() || editorialVideo == null) ? str4 : editorialVideo.getVideo();
                        c4053p.t();
                        c4053p.f37913L = hlsVideoUrl;
                        String caption = getCaption(radioStation, currentlyPlayingShow);
                        c4053p.t();
                        c4053p.f37914M = caption;
                        String title = currentlyPlayingShow.getTitle();
                        c4053p.t();
                        c4053p.f37915Q = title;
                        String subtitle3 = currentlyPlayingShow.getSubtitle();
                        c4053p.t();
                        c4053p.f37916T = subtitle3;
                        c4053p.t();
                        c4053p.f37918V = listB;
                        b0<C0, AbstractC3235l.a> b0VarCreateMultiplyStationModelBoundListener = createMultiplyStationModelBoundListener(currentlyPlayingShow, radioStation, mediaEntity5, galileoRadioList, viewCtrl, radioStation.getTitle(), C1334e.a(currentlyPlayingShow.getTitle(), " ", currentlyPlayingShow.getSubtitle()), (editorialVideo != null ? editorialVideo.getVideo() : str4) != null);
                        c4053p.t();
                        c4053p.f37921k = b0VarCreateMultiplyStationModelBoundListener;
                        C4054q c4054q = new C4054q(radioStation, galileoRadioList, currentlyPlayingShow, this);
                        c4053p.t();
                        c4053p.f37922x = c4054q;
                        C4055r c4055r = new C4055r(galileoRadioList, radioStation, currentlyPlayingShow, editorialVideo, this);
                        radioEpoxyController = this;
                        c4053p.t();
                        c4053p.l = c4055r;
                        editorialElement = galileoRadioList;
                        c4056s = c4053p;
                        str = str4;
                        simpleDateFormat = simpleDateFormat2;
                    } else {
                        objArr = array;
                        radioStation.getTitle();
                        simpleDateFormat.format(new Date());
                        c4056s = radioEpoxyController.new C4056s();
                        String id5 = galileoRadioList.getId();
                        String id6 = mediaEntity5.getId();
                        String id7 = radioStation.getId();
                        StringBuilder sbB2 = A6.m.b("multiplyRadioList:", id5, ":multiplyLiveRadio:", id6, ":relationship:");
                        sbB2.append(id7);
                        sbB2.append(":showcase");
                        c4056s.p(sbB2.toString());
                        c4056s.t();
                        c4056s.f37919W = true;
                        c4056s.t();
                        c4056s.f37920X = true;
                        c4056s.t();
                        c4056s.f37917U = i16;
                        String artworkBGColor = radioStation.getArtworkBGColor();
                        c4056s.t();
                        c4056s.f37923y = artworkBGColor;
                        String imageUrl = radioStation.getImageUrl();
                        c4056s.t();
                        c4056s.f37912H = imageUrl;
                        c4056s.t();
                        str = str4;
                        c4056s.f37913L = str;
                        c4056s.t();
                        c4056s.f37914M = str;
                        String title2 = radioStation.getTitle();
                        c4056s.t();
                        c4056s.f37915Q = title2;
                        String tagline = radioStation.getTagline();
                        if (tagline == null) {
                            tagline = radioStation.getSubtitle();
                        }
                        c4056s.t();
                        c4056s.f37916T = tagline;
                        c4056s.t();
                        c4056s.f37918V = listB;
                        String title3 = radioStation.getTitle();
                        String title4 = radioStation.getTitle();
                        String tagline2 = radioStation.getTagline();
                        if (tagline2 == null) {
                            tagline2 = radioStation.getSubtitle();
                        }
                        String strA2 = C1334e.a(title4, " ", tagline2);
                        editorialElement = galileoRadioList;
                        b0<C0, AbstractC3235l.a> b0VarCreateMultiplyStationModelBoundListener2 = radioEpoxyController.createMultiplyStationModelBoundListener(null, radioStation, mediaEntity5, editorialElement, viewCtrl, title3, strA2, false);
                        c4056s.t();
                        c4056s.f37921k = b0VarCreateMultiplyStationModelBoundListener2;
                        C4057t c4057t = radioEpoxyController.new C4057t(radioStation, editorialElement);
                        c4056s.t();
                        c4056s.l = c4057t;
                    }
                    ArrayList arrayList4 = arrayList3;
                    arrayList4.add(c4056s);
                    i14++;
                    arrayList3 = arrayList4;
                    str4 = str;
                    i13 = i15;
                    length = i17;
                    c4058u = c4058u;
                    array = objArr;
                }
                C4058u c4058u2 = c4058u;
                c4058u2.F(arrayList3);
                radioEpoxyController.add(c4058u2);
                Unit unit2 = Unit.f62964a;
                return;
            }
            Object next = it.next();
            int i18 = i11 + 1;
            if (i11 < 0) {
                p042bi.o.z();
                throw null;
            }
            List list = (List) next;
            C4059v c4059v = radioEpoxyController.new C4059v();
            c4059v.p("element:" + editorialElement3.getId() + ":carousel:" + i11);
            c4059v.G((float) integer);
            int dimensionPixelSize = radioEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.radio_live_item_spacing);
            c4059v.L(radioEpoxyController.endSpacing - dimensionPixelSize);
            c4059v.K(new Carousel.b(radioEpoxyController.endSpacing, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.default_padding), z10 ? radioEpoxyController.endSpacing : 0, dimensionPixelSize, dimensionPixelSize));
            c4059v.E(editorialElement3.getId());
            p054c8.c registry2 = radioEpoxyController.mEpoxyVisRegistry;
            kotlin.jvm.internal.l.g(registry2, "registry");
            p054c8.b bVar2 = new p054c8.b(registry2);
            c4059v.H(radioEpoxyController.new C4046i(editorialElement3, index, bVar2));
            c4059v.I(new C4047j(bVar2));
            c4059v.J(radioEpoxyController.new C4048k(editorialElement3, index));
            Object[] array2 = list.toArray(new MediaEntity[0]);
            ArrayList arrayList5 = new ArrayList();
            int length2 = array2.length;
            int i19 = 0;
            while (i19 < length2) {
                MediaEntity mediaEntity6 = (MediaEntity) array2[i19];
                ArrayList arrayList6 = arrayList5;
                Map<String, Relationship> relationships4 = mediaEntity6.getRelationships();
                if (relationships4 == null || (relationship3 = relationships4.get("contents")) == null || (entities3 = relationship3.getEntities()) == null) {
                    i10 = length2;
                } else {
                    MediaEntity mediaEntity7 = (MediaEntity) p042bi.n.S(entities3);
                    i10 = length2;
                    if (mediaEntity7 != null) {
                        StationEvent currentlyPlayingShow2 = radioEpoxyController.mViewModel.getCurrentlyPlayingShow(mediaEntity7.getId());
                        if (currentlyPlayingShow2 != null) {
                            mediaEntity7.getTitle();
                            currentlyPlayingShow2.getTitle();
                            simpleDateFormat.format(currentlyPlayingShow2.getStartTime());
                            simpleDateFormat.format(currentlyPlayingShow2.getEndTime());
                        } else {
                            mediaEntity7.getTitle();
                            simpleDateFormat.format(new Date());
                        }
                        Artwork.EditorialFlavor editorialFlavor = Artwork.EditorialFlavor.BACKGROUND_STATIC_1X1;
                        String editorialArtworkBGColor = mediaEntity7.getEditorialArtworkBGColor(editorialFlavor, true);
                        String editorialArtworkImageUrl = mediaEntity7.getEditorialArtworkImageUrl(editorialFlavor, true);
                        C4197z0 c4197z1 = new C4197z0();
                        String id8 = galileoRadioList.getId();
                        String id9 = mediaEntity6.getId();
                        String id10 = mediaEntity7.getId();
                        StringBuilder sbB3 = A6.m.b("galileoRadioList:", id8, ":galileoLiveRadio:", id9, str3);
                        sbB3.append(id10);
                        c4197z1.p(sbB3.toString());
                        String title5 = mediaEntity7.getTitle();
                        c4197z1.t();
                        c4197z1.f51719x = title5;
                        c4197z1.t();
                        c4197z1.f51720y = editorialArtworkBGColor;
                        c4197z1.t();
                        c4197z1.f51717H = editorialArtworkImageUrl;
                        String title6 = mediaEntity7.getTitle();
                        if (currentlyPlayingShow2 != null) {
                            strA = C1334e.a(currentlyPlayingShow2.getTitle(), " ", currentlyPlayingShow2.getSubtitle());
                        } else {
                            String title7 = mediaEntity7.getTitle();
                            RadioStation radioStation2 = mediaEntity7 instanceof RadioStation ? (RadioStation) mediaEntity7 : null;
                            if (radioStation2 == null || (subtitle = radioStation2.getTagline()) == null) {
                                subtitle = mediaEntity7.getSubtitle();
                            }
                            strA = C1334e.a(title7, " ", subtitle);
                        }
                        c4197z0 = c4197z1;
                        str2 = str3;
                        radioEpoxyController = this;
                        b0<C4197z0, AbstractC3235l.a> b0VarCreateGalileoStationModelBoundListener = radioEpoxyController.createGalileoStationModelBoundListener(mediaEntity7, galileoRadioList, viewCtrl, title6, strA, false);
                        editorialElement2 = galileoRadioList;
                        c4197z0.t();
                        c4197z0.f51718k = b0VarCreateGalileoStationModelBoundListener;
                        C4049l c4049l = new C4049l(editorialElement2, mediaEntity7, radioEpoxyController);
                        c4197z0.t();
                        c4197z0.l = c4049l;
                    }
                    if (c4197z0 != null) {
                        arrayList6.add(c4197z0);
                    }
                    i19++;
                    editorialElement3 = editorialElement2;
                    str3 = str2;
                    arrayList5 = arrayList6;
                    length2 = i10;
                    z10 = z10;
                    integer = integer;
                    array2 = array2;
                }
                str2 = str3;
                editorialElement2 = editorialElement3;
                c4197z0 = null;
                if (c4197z0 != null) {
                    arrayList6.add(c4197z0);
                }
                i19++;
                editorialElement3 = editorialElement2;
                str3 = str2;
                arrayList5 = arrayList6;
                length2 = i10;
                z10 = z10;
                integer = integer;
                array2 = array2;
            }
            c4059v.F(arrayList5);
            radioEpoxyController.add(c4059v);
            i11 = i18;
        }
    }

    private static final List buildGalileoRadioStations$lambda$44$lambda$25(List list, int i10) {
        List list2 = (List) p042bi.v.m0(list);
        if (list2 != null && list2.size() != i10) {
            return list2;
        }
        ArrayList arrayList = new ArrayList();
        list.add(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void buildLegacyRadioHeroList(EditorialElement heroRadioList, int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        Object obj;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity;
        RadioEpoxyController radioEpoxyController = this;
        Map<String, Relationship> relationships = heroRadioList.getRelationships();
        if (relationships == null || (relationship = relationships.get("children")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        float integer = !radioEpoxyController.mCtx.getResources().getBoolean(com.apple.android.music.R.bool.is_tablet) ? 1.0f : radioEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.grid_b_column_count) / radioEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.grid_b_span_count);
        E e10 = radioEpoxyController.new E();
        e10.p("element:" + heroRadioList.getId() + ":carousel");
        e10.D(1);
        e10.G(integer);
        e10.L(radioEpoxyController.peek);
        e10.K(new Carousel.b(radioEpoxyController.endSpacing, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.margin_26), radioEpoxyController.endSpacing, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.margin_24), radioEpoxyController.itemSpacing));
        e10.E(heroRadioList.getId());
        p054c8.c registry = radioEpoxyController.mEpoxyVisRegistry;
        kotlin.jvm.internal.l.g(registry, "registry");
        p054c8.b bVar = new p054c8.b(registry);
        e10.H(radioEpoxyController.new w(heroRadioList, index, bVar));
        e10.I(new x(bVar));
        e10.J(radioEpoxyController.new y(heroRadioList, index));
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity2 : entities) {
            Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
            if (relationships2 != null && (relationship2 = relationships2.get("contents")) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(entities2)) != null) {
                if (mediaEntity instanceof RadioStation) {
                    arrayList.add(new Pair(mediaEntity, mediaEntity2));
                } else {
                    mediaEntity.toString();
                }
            }
        }
        Object[] array = arrayList.toArray(new Pair[0]);
        ArrayList arrayList2 = new ArrayList();
        int length = array.length;
        int i10 = 0;
        while (i10 < length) {
            Pair pair = (Pair) array[i10];
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
            RadioStation radioStation = (RadioStation) pair.getFirst();
            MediaEntity mediaEntity3 = (MediaEntity) pair.getSecond();
            Object imageUrl = null;
            if (kotlin.jvm.internal.l.c(mediaEntity3.getKind(), "383")) {
                StationEvent currentlyPlayingShow = radioEpoxyController.mViewModel.getCurrentlyPlayingShow(radioStation.getId());
                if (currentlyPlayingShow != null) {
                    radioStation.getTitle();
                    currentlyPlayingShow.getTitle();
                    simpleDateFormat.format(currentlyPlayingShow.getStartTime());
                    simpleDateFormat.format(currentlyPlayingShow.getEndTime());
                    radioEpoxyController.determineNextUpdateTime(currentlyPlayingShow);
                    EditorialVideo.Flavor flavor = EditorialVideo.Flavor.MEDIUM_16x9;
                    EditorialVideo editorialVideo = currentlyPlayingShow.getEditorialVideo(flavor);
                    String heroImageUrl = (!C5143u0.c() || editorialVideo == null) ? currentlyPlayingShow.getHeroImageUrl() : editorialVideo.getPreviewFrameImageUrl();
                    String heroArtworkBGColor = (!C5143u0.c() || editorialVideo == null) ? currentlyPlayingShow.getHeroArtworkBGColor() : editorialVideo.getPreviewFrameArtworkBGColor();
                    String str = heroImageUrl;
                    RadioEpoxyController radioEpoxyController2 = radioEpoxyController;
                    z zVar = new z(new kotlin.jvm.internal.F(), radioEpoxyController2, mediaEntity3, radioStation, flavor);
                    String id2 = heroRadioList.getId();
                    String id3 = mediaEntity3.getId();
                    String id4 = radioStation.getId();
                    StringBuilder sbB = A6.m.b("buildLegacyRadioHeroList:", id2, ":heroLiveRadio:", id3, ":relationship:");
                    sbB.append(id4);
                    zVar.p(sbB.toString());
                    String caption = radioEpoxyController2.getCaption(radioStation, currentlyPlayingShow);
                    zVar.t();
                    zVar.f43075y = caption;
                    String title = currentlyPlayingShow.getTitle();
                    zVar.t();
                    zVar.f43064H = title;
                    String string = radioEpoxyController2.mCtx.getString(com.apple.android.music.R.string.app_name);
                    zVar.t();
                    zVar.f43065L = string;
                    zVar.t();
                    zVar.f43067Q = heroArtworkBGColor;
                    zVar.t();
                    zVar.f43066M = str;
                    String hlsVideoUrl = (!C5143u0.c() || editorialVideo == null) ? null : editorialVideo.getVideo();
                    zVar.t();
                    zVar.f43068T = hlsVideoUrl;
                    String string2 = radioEpoxyController2.mCtx.getString(com.apple.android.music.R.string.radio_showcase_play_now);
                    zVar.t();
                    zVar.f43069U = string2;
                    String subtitle = currentlyPlayingShow.getSubtitle();
                    zVar.t();
                    zVar.f43070V = subtitle;
                    Attributes attributes = mediaEntity3.getAttributes();
                    imageUrl = attributes != null ? kotlin.jvm.internal.l.c(attributes.getSuppressBeatsOneLogo(), Boolean.FALSE) : false ? radioStation.getImageUrl() : null;
                    zVar.t();
                    zVar.f43071W = imageUrl;
                    String artworkBGColor = radioStation.getArtworkBGColor();
                    zVar.t();
                    zVar.f43072X = artworkBGColor;
                    A a10 = new A(radioStation, heroRadioList, currentlyPlayingShow, radioEpoxyController2, editorialVideo, viewCtrl);
                    zVar.t();
                    zVar.f43073k = a10;
                    B b10 = new B(radioStation, heroRadioList, currentlyPlayingShow, radioEpoxyController2);
                    zVar.t();
                    zVar.f43074x = b10;
                    C c10 = new C(heroRadioList, radioStation, currentlyPlayingShow, editorialVideo, radioEpoxyController2);
                    zVar.t();
                    zVar.l = c10;
                    imageUrl = zVar;
                } else {
                    radioStation.getTitle();
                    simpleDateFormat.format(new Date());
                }
                radioEpoxyController = this;
                obj = imageUrl;
            } else {
                array = array;
                C3587e1 c3587e1 = new C3587e1();
                String id5 = heroRadioList.getId();
                String id6 = mediaEntity3.getId();
                String id7 = radioStation.getId();
                StringBuilder sbB2 = A6.m.b("buildLegacyRadioHeroList:", id5, ":heroLiveRadio:", id6, ":relationship:");
                sbB2.append(id7);
                c3587e1.p(sbB2.toString());
                Attributes attributes2 = mediaEntity3.getAttributes();
                String designBadge = attributes2 != null ? attributes2.getDesignBadge() : null;
                c3587e1.t();
                c3587e1.f43075y = designBadge;
                Attributes attributes3 = mediaEntity3.getAttributes();
                String designTag = attributes3 != null ? attributes3.getDesignTag() : null;
                c3587e1.t();
                c3587e1.f43064H = designTag;
                String artworkBGColor2 = radioStation.getArtworkBGColor();
                c3587e1.t();
                c3587e1.f43067Q = artworkBGColor2;
                String imageUrl2 = radioStation.getImageUrl();
                c3587e1.t();
                c3587e1.f43066M = imageUrl2;
                Attributes attributes4 = mediaEntity3.getAttributes();
                imageUrl = attributes4 != null ? kotlin.jvm.internal.l.c(attributes4.getSuppressBeatsOneLogo(), Boolean.FALSE) : false ? radioStation.getImageUrl() : null;
                c3587e1.t();
                c3587e1.f43071W = imageUrl;
                String artworkBGColor3 = radioStation.getArtworkBGColor();
                c3587e1.t();
                c3587e1.f43072X = artworkBGColor3;
                radioEpoxyController = this;
                D d10 = new D(radioStation, heroRadioList, mediaEntity3, radioEpoxyController, viewCtrl);
                c3587e1.t();
                c3587e1.f43073k = d10;
                obj = c3587e1;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
            i10++;
            array = array;
        }
        e10.F(arrayList2);
        radioEpoxyController.add(e10);
    }

    private final void buildLinksList(EditorialElement element, S0 viewCtrl) {
        addSectionHeader(element, viewCtrl);
        Link[] links = element.getLinks();
        if (links != null) {
            int length = links.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                Link link = links[i10];
                com.apple.android.music.V v9 = new com.apple.android.music.V();
                v9.p("divider:link:" + link.getUrl());
                v9.O(this.mCtx.getResources().getDimension(com.apple.android.music.R.dimen.endMargin));
                v9.N(0.0f);
                this.add(v9);
                C4037r0 c4037r0 = new C4037r0();
                c4037r0.p("element:" + element.getId() + ":link:" + link.getUrl());
                String label = link.getLabel();
                c4037r0.t();
                c4037r0.f47984x = label;
                RadioEpoxyController radioEpoxyController = this;
                EditorialElement editorialElement = element;
                S0 s10 = viewCtrl;
                F f10 = new F(link, editorialElement, radioEpoxyController, s10, i11);
                c4037r0.t();
                c4037r0.f47983k = f10;
                G g10 = new G(link, editorialElement, radioEpoxyController);
                c4037r0.t();
                c4037r0.l = g10;
                radioEpoxyController.add(c4037r0);
                i10++;
                element = editorialElement;
                this = radioEpoxyController;
                viewCtrl = s10;
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$10(RadioEpoxyController radioEpoxyController, C4193x0 c4193x0, AbstractC3235l.a aVar, int i10) {
        if (i10 == 0) {
            radioEpoxyController.floatingElementsViewModel.setPageTitleVisible(true);
        } else {
            if (i10 != 1) {
                return;
            }
            radioEpoxyController.floatingElementsViewModel.setPageTitleVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$5(boolean z10, C4193x0 c4193x0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
        if (s10 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = s10.f71088X;
        headerPageCListenNowContainer.setTag(com.apple.android.music.R.id.original_height, Integer.valueOf(headerPageCListenNowContainer.getHeight()));
        kotlin.jvm.internal.l.f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
        ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = f1.d(s10.f30564d.getContext());
        headerPageCListenNowContainer.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9(boolean z10, C4193x0 c4193x0, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
        if (s10 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = s10.f71088X;
        Object tag = headerPageCListenNowContainer.getTag(com.apple.android.music.R.id.original_height);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
            ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            headerPageCListenNowContainer.setLayoutParams(layoutParams);
        }
    }

    private final void buildStandardSwoosh(EditorialElement element, MediaEntity[] contentsOverride, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl) {
        MediaEntity[] entities;
        v1 v1Var;
        Relationship relationship;
        N8.c.b bVarAddSectionHeader = addSectionHeader(element, viewCtrl);
        if (contentsOverride == null) {
            Map<String, Relationship> relationships = element.getRelationships();
            entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        } else {
            entities = contentsOverride;
        }
        if (entities != null) {
            P p8 = new P();
            p8.p("element:" + element.getId() + ":carousel");
            p8.G((float) this.STANDARD_SWOOSH_ITEMS_ON_SCREEN);
            p8.L(this.peek);
            p8.K(new Carousel.b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
            p8.E(element.getId());
            p054c8.c registry = this.mEpoxyVisRegistry;
            kotlin.jvm.internal.l.g(registry, "registry");
            p054c8.b bVar = new p054c8.b(registry);
            p8.H(new J(element, index, bVarAddSectionHeader, bVar));
            p8.I(new K(bVar));
            p8.J(new L(element, index, bVarAddSectionHeader));
            element.getId();
            element.getTitle();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (int length = entities.length; i10 < length; length = length) {
                MediaEntity mediaEntity = entities[i10];
                List<p020ai.u<String, String, String>> listB = this.mSocialBadging.b(mediaEntity, badgingMap);
                if (mediaEntity.getAttributes() != null) {
                    v1Var = new v1();
                    v1Var.p("element:" + element.getId() + ":relationship:" + mediaEntity.getId());
                    String artworkBGColor = mediaEntity.getArtworkBGColor();
                    v1Var.t();
                    v1Var.f51508H = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                    v1Var.t();
                    v1Var.f51514V = numValueOf;
                    EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                    v1Var.t();
                    v1Var.f51510M = enumC3607i0;
                    String imageUrl = mediaEntity.getImageUrl();
                    v1Var.t();
                    v1Var.f51525y = imageUrl;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    v1Var.t();
                    v1Var.f51515W = imageAspectRatio;
                    Integer numValueOf2 = Integer.valueOf(this.mBindingComp.b(mediaEntity.toCollectionItemView(null, false)));
                    v1Var.t();
                    v1Var.f51509L = numValueOf2;
                    String title = mediaEntity.getTitle();
                    v1Var.t();
                    v1Var.f51511Q = title;
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    v1Var.t();
                    v1Var.f51517Y = zIsExplicit;
                    String subtitle = mediaEntity.getSubtitle();
                    v1Var.t();
                    v1Var.f51512T = subtitle;
                    v1Var.t();
                    v1Var.f51516X = listB;
                    M m10 = new M(mediaEntity, element, this, viewCtrl);
                    v1Var.t();
                    v1Var.f51523k = m10;
                    N n10 = new N();
                    v1Var.t();
                    v1Var.l = n10;
                    O o10 = new O(element, mediaEntity, this);
                    v1Var.t();
                    v1Var.f51524x = o10;
                } else {
                    mediaEntity.getTitle();
                    v1Var = null;
                }
                if (v1Var != null) {
                    arrayList.add(v1Var);
                }
                i10++;
            }
            p8.F(arrayList);
            add(p8);
        }
    }

    public static /* synthetic */ void buildStandardSwoosh$default(RadioEpoxyController radioEpoxyController, EditorialElement editorialElement, MediaEntity[] mediaEntityArr, Map map, int i10, S0 s10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            mediaEntityArr = null;
        }
        radioEpoxyController.buildStandardSwoosh(editorialElement, mediaEntityArr, map, i10, s10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanupVideoForStation(ViewDataBinding viewBinding, ComponentRenderEvent compEvent) {
        TextureView textureView;
        if (viewBinding instanceof AbstractC5945ia) {
            textureView = ((AbstractC5945ia) viewBinding).f72624l0;
        } else {
            textureView = viewBinding instanceof Kc ? ((Kc) viewBinding).f70367h0 : null;
        }
        if (textureView != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
            Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
            if (dVar != null) {
                dVar.e();
                textureView.setSurfaceTextureListener(null);
                if (compEvent != null) {
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    compEvent.collectData();
                    com.apple.android.music.metrics.f.f().d(compEvent);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle createGalileoStationLongClickExtras(MediaEntity station) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_multiply_radio_upcoming_shows", this.mViewModel.getUpcomingShows(station.getId()));
        return bundle;
    }

    private final b0<C4197z0, AbstractC3235l.a> createGalileoStationModelBoundListener(final MediaEntity station, final MediaEntity galileoRadioList, final S0 viewCtrl, final String cardHeading, final String cardDescription, final boolean isMotionAvailable) {
        return new b0() { // from class: com.apple.android.music.radio2.h
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                RadioEpoxyController radioEpoxyController = this;
                S0 s10 = viewCtrl;
                RadioEpoxyController.createGalileoStationModelBoundListener$lambda$66(station, galileoRadioList, cardHeading, cardDescription, isMotionAvailable, radioEpoxyController, s10, (C4197z0) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createGalileoStationModelBoundListener$lambda$66(final MediaEntity mediaEntity, MediaEntity mediaEntity2, String str, String str2, boolean z10, final RadioEpoxyController radioEpoxyController, final S0 s10, C4197z0 c4197z0, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        X8 x10 = viewDataBinding instanceof X8 ? (X8) viewDataBinding : null;
        if (x10 != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$63(s10, mediaEntity, i10, view);
                }
            };
            MaterialCardView materialCardView = x10.f71541Y;
            materialCardView.setOnClickListener(onClickListener);
            materialCardView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return RadioEpoxyController.createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$64(radioEpoxyController, mediaEntity, s10, i10, view);
                }
            });
            N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, x10.f30564d, i10, "PowerSwooshItem", mediaEntity2.getId(), null, 96);
            bVarC.f13242j = str;
            bVarC.f13243k = str2;
            bVarC.l = z10;
            N8.d dVar = radioEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.k(bVarC.a(), mediaEntity2.getId());
            }
            x10.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$63(S0 s10, MediaEntity mediaEntity, int i10, View view) {
        view.setTag(com.apple.android.music.R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
        view.setTag(com.apple.android.music.R.id.metrics_action_detail, new Pair("actionSubType", "navigate"));
        s10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$64(RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, S0 s10, int i10, View view) {
        Bundle bundleCreateGalileoStationLongClickExtras = radioEpoxyController.createGalileoStationLongClickExtras(mediaEntity);
        kotlin.jvm.internal.l.d(view);
        return s10.q(mediaEntity, view, i10, bundleCreateGalileoStationLongClickExtras);
    }

    private final b0<C0, AbstractC3235l.a> createMultiplyStationModelBoundListener(final StationEvent show, final MediaEntity station, final MediaEntity multiplyLiveRadio, final MediaEntity multiplyRadioList, final S0 viewCtrl, final String cardHeading, final String cardDescription, final boolean isMotionAvailable) {
        return new b0() { // from class: com.apple.android.music.radio2.k
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                RadioEpoxyController radioEpoxyController = this;
                MediaEntity mediaEntity = multiplyLiveRadio;
                StationEvent stationEvent = show;
                RadioEpoxyController.createMultiplyStationModelBoundListener$lambda$62(station, multiplyRadioList, cardHeading, cardDescription, isMotionAvailable, radioEpoxyController, viewCtrl, mediaEntity, stationEvent, (C0) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMultiplyStationModelBoundListener$lambda$62(final MediaEntity mediaEntity, MediaEntity mediaEntity2, String str, String str2, boolean z10, final RadioEpoxyController radioEpoxyController, final S0 s10, final MediaEntity mediaEntity3, final StationEvent stationEvent, C0 c10, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC5945ia abstractC5945ia = viewDataBinding instanceof AbstractC5945ia ? (AbstractC5945ia) viewDataBinding : null;
        if (abstractC5945ia != null) {
            abstractC5945ia.f72611Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$56(s10, mediaEntity3, i10, mediaEntity, radioEpoxyController, view);
                }
            });
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$58(stationEvent, s10, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = abstractC5945ia.f72622j0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return RadioEpoxyController.createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$59(radioEpoxyController, mediaEntity, s10, i10, view);
                }
            });
            abstractC5945ia.f72619g0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$60(s10, mediaEntity, i10, view);
                }
            });
            N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC5945ia.f30564d, i10, "PowerSwooshItem", mediaEntity2.getId(), null, 96);
            bVarC.f13242j = str;
            bVarC.f13243k = str2;
            bVarC.l = z10;
            N8.d dVar = radioEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.k(bVarC.a(), mediaEntity2.getId());
            }
            abstractC5945ia.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$56(S0 s10, MediaEntity mediaEntity, int i10, MediaEntity mediaEntity2, RadioEpoxyController radioEpoxyController, View view) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_CONTENT_ITEM", mediaEntity2.toCollectionItemView(null, false));
        bundle.putSerializable("key_multiply_radio_upcoming_shows", radioEpoxyController.mViewModel.getUpcomingShows(mediaEntity2.getId()));
        kotlin.jvm.internal.l.d(view);
        s10.j(mediaEntity, view, i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$58(StationEvent stationEvent, S0 s10, MediaEntity mediaEntity, int i10, View view) {
        Curator curator;
        view.setTag(com.apple.android.music.R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
        view.setTag(com.apple.android.music.R.id.metrics_action_detail, new Pair("actionSubType", "navigate"));
        if (stationEvent != null && (curator = stationEvent.getCurator()) != null) {
            C3492t0 c3492t0 = s10 instanceof C3492t0 ? (C3492t0) s10 : null;
            if (c3492t0 != null) {
                c3492t0.f41772X = true;
            }
            s10.j(curator, view, i10, null);
        }
        s10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$59(RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, S0 s10, int i10, View view) {
        Bundle bundleCreateGalileoStationLongClickExtras = radioEpoxyController.createGalileoStationLongClickExtras(mediaEntity);
        kotlin.jvm.internal.l.d(view);
        return s10.q(mediaEntity, view, i10, bundleCreateGalileoStationLongClickExtras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$60(S0 s10, MediaEntity mediaEntity, int i10, View view) {
        view.setTag(com.apple.android.music.R.id.metrics_target_type, ClickEvent.ClickTargetType.button);
        s10.j(mediaEntity, view, i10, null);
    }

    private final void determineNextUpdateTime(StationEvent show) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
        if (this.mViewModel.getNextLiveRadioUpdateTime() == null) {
            simpleDateFormat.format(show.getEndTime());
            show.getTitle();
            simpleDateFormat.format(show.getStartTime());
            simpleDateFormat.format(show.getEndTime());
            this.mViewModel.setNextLiveRadioUpdateTime(show.getEndTime());
            return;
        }
        Date endTime = show.getEndTime();
        if (endTime != null) {
            if (endTime.before(this.mViewModel.getNextLiveRadioUpdateTime()) || !new Date().before(this.mViewModel.getNextLiveRadioUpdateTime())) {
                simpleDateFormat.format(show.getEndTime());
                show.getTitle();
                simpleDateFormat.format(show.getStartTime());
                simpleDateFormat.format(show.getEndTime());
                this.mViewModel.setNextLiveRadioUpdateTime(endTime);
            }
        }
    }

    private final String getCaption(RadioStation station, StationEvent show) {
        return (show.getStartTime() == null || show.getEndTime() == null) ? "" : A.c.d(A.c.d(station.getTitle(), " · "), L0.d(show.getStartTime(), show.getEndTime(), kotlin.jvm.internal.l.c(Locale.getDefault(), Locale.US), com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final S0 getViewController(Context ctx, MediaEntity parent) {
        C3492t0 c3492t0 = new C3492t0(ctx, null);
        c3492t0.f41771W = parent;
        return c3492t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEditorialElementImpression(EditorialElement element, int index, N8.c.b seeAllImpression) {
        N8.d dVar;
        N8.c.b bVarC = com.apple.android.music.metrics.c.c(element, null, index, "shelf", null, null, 112);
        N8.d dVar2 = this.impressionLogger;
        if (dVar2 != null) {
            dVar2.k(bVarC.a(), null);
        }
        if (seeAllImpression == null || (dVar = this.impressionLogger) == null) {
            return;
        }
        dVar.k(seeAllImpression.a(), element.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean modelNeedsVideoPreparation(AbstractC3245w<?> currentModel, AbstractC3245w<?> previouslyBoundModel, ViewDataBinding binding) {
        String str;
        String str2;
        String str3;
        TextureView textureView;
        if ((currentModel instanceof C0) && (previouslyBoundModel instanceof C0) && (binding instanceof AbstractC5945ia)) {
            str = ((C0) currentModel).f37913L;
            String str4 = ((C0) previouslyBoundModel).f37913L;
            textureView = ((AbstractC5945ia) binding).f72624l0;
            str3 = str4;
            str2 = null;
        } else if ((currentModel instanceof C3587e1) && (previouslyBoundModel instanceof C3587e1) && (binding instanceof Kc)) {
            C3587e1 c3587e1 = (C3587e1) currentModel;
            String str5 = c3587e1.f43068T;
            String str6 = ((C3587e1) previouslyBoundModel).f43068T;
            textureView = ((Kc) binding).f70367h0;
            str2 = c3587e1.f43064H;
            str = str5;
            str3 = str6;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            textureView = null;
        }
        if ((str == null || str3 != null) && (str == null || str3 == null || str.equals(str3))) {
            return false;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView != null ? textureView.getSurfaceTextureListener() : null;
        if (!(surfaceTextureListener instanceof Y7.d)) {
            if (textureView != null) {
                textureView.addOnLayoutChangeListener(new S(surfaceTextureListener, str2, str, this));
            }
            return true;
        }
        Y7.d dVar = (Y7.d) surfaceTextureListener;
        if (kotlin.jvm.internal.l.c(str, dVar.f26792a)) {
            textureView.addOnLayoutChangeListener(new R(str2, str, this));
            return false;
        }
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            dVar.onSurfaceTextureDestroyed(surfaceTexture);
        }
        cleanupVideoForStation(binding, dVar.f26794c);
        ViewTreeObserverOnPreDrawListenerC6775t.a(textureView, new T(textureView, str2, str, this));
        return true;
    }

    private final void multiplyRadioShowcaseParamBasicTypes(X x10, p308oi.l<Object, Unit> lVar, p308oi.l<? super AbstractC3235l.a, Unit> lVar2, p308oi.l<? super AbstractC3235l.a, Unit> lVar3, p308oi.q<? super AbstractC3245w<?>, ? super AbstractC3235l.a, ? super AbstractC3245w<?>, Unit> qVar) {
        U u9 = new U(lVar2, lVar3, qVar);
        lVar.invoke(u9);
        x10.add(u9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentRenderEvent prepareVideoForStation(ViewDataBinding viewBinding, MediaEntity multiplyLiveRadio, MediaEntity station, EditorialVideo.Flavor videoFlavor, boolean doCenterCrop, String eventLocationType) {
        TextureView textureView;
        Integer numValueOf;
        String str;
        String str2;
        if (!(viewBinding instanceof AbstractC5945ia)) {
            if (viewBinding instanceof Kc) {
                Kc kc2 = (Kc) viewBinding;
                str2 = kc2.f70373n0;
                numValueOf = Integer.valueOf(com.apple.android.music.R.dimen.default_showcase_aspect_ratio);
                textureView = kc2.f70367h0;
            } else {
                textureView = null;
                numValueOf = null;
                str = null;
            }
            if (str != null || textureView == null || numValueOf == null) {
                return null;
            }
            if (doCenterCrop) {
                float aspectRatio = videoFlavor.getAspectRatio();
                TypedValue typedValue = new TypedValue();
                this.mCtx.getResources().getValue(numValueOf.intValue(), typedValue, true);
                Unit unit = Unit.f62964a;
                i1.r(textureView, aspectRatio, typedValue.getFloat());
            }
            ComponentRenderEvent componentRenderEvent = new ComponentRenderEvent(multiplyLiveRadio.getId(), eventLocationType);
            componentRenderEvent.setComponentPlaceholderAppearTime(System.currentTimeMillis());
            Y7.d dVar = new Y7.d(str, this.mMotionMgrRegistry, componentRenderEvent, station.getTitle(), 48);
            D0.b bVar = new D0.b(dVar, 5);
            if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                bVar.invoke(textureView);
            } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
                textureView.addOnLayoutChangeListener(new V(textureView, dVar, bVar));
            } else if (textureView.getSurfaceTextureListener() == dVar) {
                bVar.invoke(textureView);
            }
            textureView.setSurfaceTextureListener(dVar);
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                dVar.d(surfaceTexture);
            }
            return componentRenderEvent;
        }
        AbstractC5945ia abstractC5945ia = (AbstractC5945ia) viewBinding;
        str2 = abstractC5945ia.f72629q0;
        numValueOf = Integer.valueOf(com.apple.android.music.R.dimen.multiply_showcase_aspect_ratio);
        textureView = abstractC5945ia.f72624l0;
        str = str2;
        if (str != null) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareVideoForStation$lambda$46(Y7.d dVar, View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        dVar.f(view.getWidth(), view.getHeight());
        return Unit.f62964a;
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends EditorialElement> list, MediaEntity[] mediaEntityArr, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map, w0 w0Var) {
        buildModels2(list, mediaEntityArr, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map, w0Var);
    }

    public final N8.d getImpressionLogger() {
        return this.impressionLogger;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mParentVisibilityTracker.c(recyclerView);
        this.mParentVisibilityTracker.a(recyclerView);
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.a(recyclerView);
        } else {
            this.mImpressionRecyclerViews.add(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mParentVisibilityTracker.c(recyclerView);
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.m(recyclerView);
        } else {
            this.mImpressionRecyclerViews.remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
    }

    @Override // com.airbnb.epoxy.r
    public void onExceptionSwallowed(RuntimeException exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.c();
    }

    public final void restartMotion() {
        this.mEpoxyVisRegistry.a();
    }

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
        Iterator<RecyclerView> it = this.mImpressionRecyclerViews.iterator();
        while (it.hasNext()) {
            if (dVar != null) {
                dVar.a(it.next());
            }
            it.remove();
        }
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(List<? extends EditorialElement> data, MediaEntity[] radioRecents, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, w0 banner) {
        RadioEpoxyController radioEpoxyController;
        MediaEntity[] mediaEntityArr;
        Map<String, ? extends List<C4175t0<String, SocialProfile>>> map;
        String str;
        Q7.n.f15730a.getClass();
        BaseCollectionItemView baseCollectionItemViewE = Q7.n.a.e(banner);
        int i10 = 0;
        if (baseCollectionItemViewE != null) {
            if (banner == null || banner.getItemCount() <= 0 || banner.f(0) != 1112) {
                C3610j0 c3610j0 = new C3610j0();
                c3610j0.p("banner");
                c3610j0.t();
                c3610j0.l = baseCollectionItemViewE;
                I i11 = new I(baseCollectionItemViewE);
                c3610j0.t();
                c3610j0.f43592k = i11;
                add(c3610j0);
            } else {
                o1 o1Var = new o1();
                o1Var.p("upsell-banner");
                o1Var.t();
                o1Var.l = baseCollectionItemViewE;
                H h3 = new H();
                o1Var.t();
                o1Var.f45680k = h3;
                add(o1Var);
            }
        }
        final boolean z10 = this.mCtx.getResources().getBoolean(com.apple.android.music.R.bool.is_tablet);
        C4193x0 c4193x0 = new C4193x0();
        c4193x0.p("header");
        String string = !z10 ? this.mCtx.getString(com.apple.android.music.R.string.radio) : null;
        c4193x0.t();
        c4193x0.f51687y = string;
        b0<C4193x0, AbstractC3235l.a> b0Var = new b0() { // from class: com.apple.android.music.radio2.i
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i12) {
                RadioEpoxyController.buildModels$lambda$11$lambda$5(z10, (C4193x0) abstractC3245w, (AbstractC3235l.a) obj, i12);
            }
        };
        c4193x0.t();
        c4193x0.f51685k = b0Var;
        g0<C4193x0, AbstractC3235l.a> g0Var = new g0() { // from class: com.apple.android.music.radio2.j
            @Override // com.airbnb.epoxy.g0
            public final void d(AbstractC3245w abstractC3245w, Object obj) {
                RadioEpoxyController.buildModels$lambda$11$lambda$9(z10, (C4193x0) abstractC3245w, (AbstractC3235l.a) obj);
            }
        };
        c4193x0.t();
        c4193x0.l = g0Var;
        G8.w wVar = new G8.w(this, 7);
        c4193x0.t();
        c4193x0.f51686x = wVar;
        add(c4193x0);
        if (!z10) {
            addDivider("header-divider");
        }
        if (data == null) {
            return;
        }
        Iterator<T> it = data.iterator();
        while (true) {
            int i12 = i10;
            if (!it.hasNext()) {
                return;
            }
            Object next = it.next();
            i10 = i12 + 1;
            if (i12 < 0) {
                p042bi.o.z();
                throw null;
            }
            EditorialElement editorialElement = (EditorialElement) next;
            String kind = editorialElement.getKind();
            Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
            S0 viewController = this.getViewController(this.mCtx, editorialElement);
            if (numValueOf != null && numValueOf.intValue() == 316) {
                this.buildLegacyRadioHeroList(editorialElement, i12, viewController);
                str = "EditorialHero";
            } else {
                if (numValueOf != null && numValueOf.intValue() == 488) {
                    this.buildGalileoRadioStations(editorialElement, badgingMap, i12, viewController);
                    str = "PowerSwooshItem";
                } else if (numValueOf == null || numValueOf.intValue() != 332) {
                    radioEpoxyController = this;
                    mediaEntityArr = radioRecents;
                    map = badgingMap;
                    if (numValueOf != null && numValueOf.intValue() == 326) {
                        String displayStyle = editorialElement.getDisplayStyle();
                        if (kotlin.jvm.internal.l.c(displayStyle, EditorialElement.DisplayStyle.COMPACT)) {
                            buildStandardSwoosh$default(radioEpoxyController, editorialElement, null, map, i12, viewController, 2, null);
                        } else if (kotlin.jvm.internal.l.c(displayStyle, EditorialElement.DisplayStyle.EXPANDED)) {
                            radioEpoxyController.buildExpandedSwoosh(editorialElement, map, i12, viewController);
                        } else {
                            editorialElement.getDisplayStyle();
                        }
                        str = "ShelfItem";
                    } else if (numValueOf != null && numValueOf.intValue() == 391) {
                        radioEpoxyController.buildLinksList(editorialElement, viewController);
                        str = "MenuItem";
                    }
                    str = null;
                } else if (radioRecents == null || radioRecents.length == 0) {
                    radioEpoxyController = this;
                    mediaEntityArr = radioRecents;
                    map = badgingMap;
                    str = null;
                } else {
                    radioEpoxyController = this;
                    MediaEntity[] mediaEntityArr2 = radioRecents;
                    map = badgingMap;
                    radioEpoxyController.buildStandardSwoosh(editorialElement, mediaEntityArr2, map, i12, viewController);
                    mediaEntityArr = mediaEntityArr2;
                    str = "ShelfItem";
                }
                viewController.a(str);
                viewController.p(com.apple.android.music.metrics.c.d(editorialElement, i12));
                radioRecents = mediaEntityArr;
                this = radioEpoxyController;
                badgingMap = map;
            }
            radioEpoxyController = this;
            mediaEntityArr = radioRecents;
            map = badgingMap;
            viewController.a(str);
            viewController.p(com.apple.android.music.metrics.c.d(editorialElement, i12));
            radioRecents = mediaEntityArr;
            this = radioEpoxyController;
            badgingMap = map;
        }
    }
}

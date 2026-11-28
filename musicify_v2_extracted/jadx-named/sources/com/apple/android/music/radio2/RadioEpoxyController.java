package com.apple.android.music.radio2;

import ai.C8543t;
import ai.C8544u;
import ai.InterfaceC8527d;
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
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10405X;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.airbnb.epoxy.Typed4EpoxyController;
import com.apple.android.music.C10549C0;
import com.apple.android.music.C10597V;
import com.apple.android.music.C12372e1;
import com.apple.android.music.C12561j0;
import com.apple.android.music.C12567l0;
import com.apple.android.music.C13439o1;
import com.apple.android.music.C14180r0;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15655x0;
import com.apple.android.music.C15658y0;
import com.apple.android.music.C15661z0;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11631P;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.C15588t0;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.C16311C;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p006A6.C0087m;
import p054Ca.ViewOnClickListenerC0612b;
import p066D0.C0732b;
import p138G8.C1602w;
import p149Gj.C1708A;
import p195J3.C2495e;
import p196J4.RunnableC2641U2;
import p282N8.C3931c;
import p282N8.C3932d;
import p343Q7.C4755n;
import p487Xa.C7753b;
import p505Y7.C7943b;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p579c8.C10150a;
import p579c8.C10151b;
import p579c8.C10152c;
import p712ja.C19465u0;
import p733ka.C19876d;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p829q8.AbstractC21980G8;
import p829q8.AbstractC22052Kc;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22115O7;
import p829q8.AbstractC22183S8;
import p829q8.AbstractC22268X8;
import p829q8.AbstractC22426g7;
import p829q8.AbstractC22465ia;
import p829q8.AbstractC22540me;
import p829q8.C21996H7;
import p829q8.C22245W2;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\b\u0006*\u0002 \u0001\b\u0007\u0018\u0000 £\u00012N\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0002¤\u0001B/\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00172\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b$\u0010#Jc\u0010)\u001a\u00020\u00172\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010-J'\u00103\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104JQ\u00106\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b6\u00107JA\u0010B\u001a\u0004\u0018\u00010A2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00052\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u0007H\u0002¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020\u00172\u0006\u00109\u001a\u0002082\b\u0010D\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bE\u0010FJ/\u0010K\u001a\u00020>2\n\u0010H\u001a\u0006\u0012\u0002\b\u00030G2\n\u0010I\u001a\u0006\u0012\u0002\b\u00030G2\u0006\u0010J\u001a\u000208H\u0002¢\u0006\u0004\bK\u0010LJa\u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0S2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\b\u0010P\u001a\u0004\u0018\u00010\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020>H\u0002¢\u0006\u0004\bV\u0010WJO\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020U0S2\u0006\u0010;\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\b\u0010P\u001a\u0004\u0018\u00010\u00072\b\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020>H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\\\u0010]Jc\u0010`\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0010\b\u0002\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b`\u0010aJQ\u0010b\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bb\u00107J\u001f\u0010c\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bc\u0010dJ!\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010^\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bf\u0010gJ!\u0010j\u001a\u0002012\u0006\u0010h\u001a\u00020\u000b2\b\u0010i\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u00172\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bl\u0010mJ)\u0010o\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\b\u0010n\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bo\u0010pJ\u001f\u0010r\u001a\u00020\u00072\u0006\u0010;\u001a\u00020q2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\br\u0010sJ~\u0010|\u001a\u00020\u0017*\u00020t2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00170u2\u0014\b\u0004\u0010x\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00170u2\u0014\b\u0004\u0010y\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00170u2(\b\u0004\u0010{\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030G\u0012\u0004\u0012\u00020U\u0012\b\u0012\u0006\u0012\u0002\b\u00030G\u0012\u0004\u0012\u00020\u00170zH\u0082\b¢\u0006\u0004\b|\u0010}R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010~R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u007fR\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0080\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0081\u0001R\u0017\u0010\u0082\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0084\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0083\u0001R\u0017\u0010\u0085\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u0017\u0010\u0086\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0083\u0001R\u0017\u0010\u0087\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0083\u0001R\u0017\u0010\u0088\u0001\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0083\u0001R8\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020 0\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¡\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001¨\u0006¥\u0001"}, m26487d2 = {"Lcom/apple/android/music/radio2/RadioEpoxyController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lcom/apple/android/music/common/w0;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/radio2/RadioViewModel;", "mViewModel", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "LXa/b;", "mSocialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;LXa/b;Landroidx/lifecycle/C;)V", "", "pauseMotion", "()V", "restartMotion", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "data", "radioRecents", "badgingMap", "banner", "buildModels", "(Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/common/w0;)V", "idStr", "addDivider", "(Ljava/lang/String;)V", "heroRadioList", "", "index", "Lcom/apple/android/music/common/S0;", "viewCtrl", "buildLegacyRadioHeroList", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V", "galileoRadioList", "buildGalileoRadioStations", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "Landroidx/databinding/ViewDataBinding;", "viewBinding", "multiplyLiveRadio", Relationship.STATION_RELATIONSHIP_KEY, "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", "videoFlavor", "", "doCenterCrop", "eventLocationType", "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "prepareVideoForStation", "(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "compEvent", "cleanupVideoForStation", "(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V", "Lcom/airbnb/epoxy/w;", "currentModel", "previouslyBoundModel", "binding", "modelNeedsVideoPreparation", "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z", "Lcom/apple/android/music/mediaapi/models/StationEvent;", "show", "multiplyRadioList", "cardHeading", "cardDescription", "isMotionAvailable", "Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/C0;", "Lcom/airbnb/epoxy/l$a;", "createMultiplyStationModelBoundListener", "(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/z0;", "createGalileoStationModelBoundListener", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;", "Landroid/os/Bundle;", "createGalileoStationLongClickExtras", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;", "element", "contentsOverride", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V", "buildExpandedSwoosh", "buildLinksList", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;", "ctx", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "determineNextUpdateTime", "(Lcom/apple/android/music/mediaapi/models/StationEvent;)V", "seeAllImpression", "logEditorialElementImpression", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V", "Lcom/apple/android/music/mediaapi/models/RadioStation;", "getCaption", "(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;)Ljava/lang/String;", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "handleViewAttached", "handleViewDetached", "Lkotlin/Function3;", "handleBind", "multiplyRadioShowcaseParamBasicTypes", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V", "Landroid/content/Context;", "Lcom/apple/android/music/radio2/RadioViewModel;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "LXa/b;", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "I", "EXPANDED_SWOOSH_COLUMNS_ON_SCREEN", "EXPANDED_SWOOSH_ROWS_ON_SCREEN", "endSpacing", "itemSpacing", "peek", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "Lq8/W2;", "mBindingComp", "Lq8/W2;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "Lc8/c;", "mEpoxyVisRegistry", "Lc8/c;", "Lcom/airbnb/epoxy/M;", "mParentVisibilityTracker", "Lcom/airbnb/epoxy/M;", "", "mImpressionRecyclerViews", "Ljava/util/Set;", "com/apple/android/music/radio2/RadioEpoxyController$Q", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/radio2/RadioEpoxyController$Q;", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioEpoxyController extends Typed4EpoxyController<List<? extends EditorialElement>, MediaEntity[], Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>>, C12174w0> {
    public static final int $stable = 8;
    private static final C14205b Companion = new C14205b();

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
    private C3932d impressionLogger;
    private final int itemSpacing;
    private final C22245W2 mBindingComp;
    private final Context mCtx;
    private final C10152c mEpoxyVisRegistry;
    private final Set<RecyclerView> mImpressionRecyclerViews;
    private final C7943b mMotionMgrRegistry;
    private final C10395M mParentVisibilityTracker;
    private final ViewOnAttachStateChangeListenerC14198Q mRecyclerViewAttachStateChangeListener;
    private final C7753b mSocialBadging;
    private final RadioViewModel mViewModel;
    private final int peek;

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14182A implements InterfaceC10411b0<C12372e1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioStation f49295a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49296b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StationEvent f49297c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioEpoxyController f49298d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EditorialVideo f49299e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC11585S0 f49300f;

        public C14182A(RadioStation radioStation, EditorialElement editorialElement, StationEvent stationEvent, RadioEpoxyController radioEpoxyController, EditorialVideo editorialVideo, InterfaceC11585S0 interfaceC11585S0) {
            this.f49295a = radioStation;
            this.f49296b = editorialElement;
            this.f49297c = stationEvent;
            this.f49298d = radioEpoxyController;
            this.f49299e = editorialVideo;
            this.f49300f = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22052Kc abstractC22052Kc = viewDataBinding instanceof AbstractC22052Kc ? (AbstractC22052Kc) viewDataBinding : null;
            if (abstractC22052Kc != null) {
                final StationEvent stationEvent = this.f49297c;
                final RadioStation radioStation = this.f49295a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f49300f;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
                        Curator curator = stationEvent.getCurator();
                        InterfaceC11585S0 interfaceC11585S1 = interfaceC11585S0;
                        int i11 = i10;
                        if (curator != null) {
                            interfaceC11585S1.mo2719j(curator, view, i11, null);
                        }
                        interfaceC11585S1.mo2719j(radioStation, view, i11, null);
                    }
                };
                ConstraintLayout constraintLayout = abstractC22052Kc.f72071d0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC14254o(interfaceC11585S0, radioStation, i10, 0));
                EditorialElement editorialElement = this.f49296b;
                C3931c.b bVarM16932c = C13332c.m16932c(radioStation, abstractC22052Kc.f31017d, i10, "EditorialHero", editorialElement.getId(), null, 96);
                bVarM16932c.f13410j = stationEvent.getTitle();
                RadioEpoxyController radioEpoxyController = this.f49298d;
                bVarM16932c.f13411k = C2495e.m3980a(radioEpoxyController.mCtx.getString(R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                EditorialVideo editorialVideo = this.f49299e;
                bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22052Kc.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14183B implements InterfaceC10425h0<C12372e1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioStation f49301a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49302b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StationEvent f49303c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioEpoxyController f49304d;

        public C14183B(RadioStation radioStation, EditorialElement editorialElement, StationEvent stationEvent, RadioEpoxyController radioEpoxyController) {
            this.f49301a = radioStation;
            this.f49302b = editorialElement;
            this.f49303c = stationEvent;
            this.f49304d = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC22052Kc abstractC22052Kc = viewDataBinding instanceof AbstractC22052Kc ? (AbstractC22052Kc) viewDataBinding : null;
            if (abstractC22052Kc != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22052Kc.f72075h0.getSurfaceTextureListener();
                if (abstractC22052Kc.f72081n0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = RadioEpoxyController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                    Objects.toString(abstractC22052Kc.f72074g0);
                }
                RadioStation radioStation = this.f49301a;
                EditorialElement editorialElement = this.f49302b;
                StationEvent stationEvent = this.f49303c;
                RadioEpoxyController radioEpoxyController = this.f49304d;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        C3931c.b bVarM16932c = C13332c.m16932c(radioStation, abstractC22052Kc.f31017d, -1, "EditorialHero", editorialElement.getId(), null, 96);
                        bVarM16932c.f13410j = stationEvent.getTitle();
                        bVarM16932c.f13411k = C2495e.m3980a(radioEpoxyController.mCtx.getString(R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                        bVarM16932c.f13412l = true;
                        bVarM16932c.f13413m = true;
                        C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                        C3931c.b bVarM16932c2 = C13332c.m16932c(radioStation, abstractC22052Kc.f31017d, -1, "EditorialHero", editorialElement.getId(), null, 96);
                        bVarM16932c2.f13410j = stationEvent.getTitle();
                        bVarM16932c2.f13411k = C2495e.m3980a(radioEpoxyController.mCtx.getString(R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                        bVarM16932c2.f13412l = true;
                        bVarM16932c2.f13413m = false;
                        C3932d impressionLogger2 = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.m6038k(bVarM16932c2.m6022a(), editorialElement.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14184C implements InterfaceC10427i0<C12372e1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioStation f49305a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49306b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StationEvent f49307c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioEpoxyController f49308d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EditorialVideo f49309e;

        public C14184C(EditorialElement editorialElement, RadioStation radioStation, StationEvent stationEvent, EditorialVideo editorialVideo, RadioEpoxyController radioEpoxyController) {
            this.f49305a = radioStation;
            this.f49306b = editorialElement;
            this.f49307c = stationEvent;
            this.f49308d = radioEpoxyController;
            this.f49309e = editorialVideo;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22052Kc abstractC22052Kc = viewDataBinding instanceof AbstractC22052Kc ? (AbstractC22052Kc) viewDataBinding : null;
                if (abstractC22052Kc != null) {
                    Object tag = abstractC22052Kc.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f49306b;
                    C3931c.b bVarM16932c = C13332c.m16932c(this.f49305a, abstractC22052Kc.f31017d, iIntValue, "EditorialHero", editorialElement.getId(), null, 96);
                    StationEvent stationEvent = this.f49307c;
                    bVarM16932c.f13410j = stationEvent.getTitle();
                    RadioEpoxyController radioEpoxyController = this.f49308d;
                    bVarM16932c.f13411k = C2495e.m3980a(radioEpoxyController.mCtx.getString(R.string.radio_showcase_play_now), " ", stationEvent.getSubtitle());
                    EditorialVideo editorialVideo = this.f49309e;
                    bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14185D implements InterfaceC10411b0<C12372e1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioStation f49310a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49311b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f49312c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioEpoxyController f49313d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11585S0 f49314e;

        public C14185D(RadioStation radioStation, EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f49310a = radioStation;
            this.f49311b = editorialElement;
            this.f49312c = mediaEntity;
            this.f49313d = radioEpoxyController;
            this.f49314e = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22052Kc abstractC22052Kc = viewDataBinding instanceof AbstractC22052Kc ? (AbstractC22052Kc) viewDataBinding : null;
            if (abstractC22052Kc != null) {
                final RadioStation radioStation = this.f49310a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f49314e;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
                        interfaceC11585S0.mo2719j(radioStation, view, i10, null);
                    }
                };
                ConstraintLayout constraintLayout = abstractC22052Kc.f72071d0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.q
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(radioStation, view, i10, null);
                    }
                });
                EditorialElement editorialElement = this.f49311b;
                C3931c.b bVarM16932c = C13332c.m16932c(radioStation, abstractC22052Kc.f31017d, i10, "EditorialHero", editorialElement.getId(), null, 96);
                MediaEntity mediaEntity = this.f49312c;
                Attributes attributes = mediaEntity.getAttributes();
                bVarM16932c.f13410j = attributes != null ? attributes.getDesignBadge() : null;
                Attributes attributes2 = mediaEntity.getAttributes();
                bVarM16932c.f13411k = attributes2 != null ? attributes2.getDesignTag() : null;
                C3932d impressionLogger = this.f49313d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22052Kc.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14186E extends C10150a {
        public C14186E() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14187F implements InterfaceC10411b0<C14180r0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Link f49316a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49317b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RadioEpoxyController f49318c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11585S0 f49319d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f49320e;

        public C14187F(Link link, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController, InterfaceC11585S0 interfaceC11585S0, int i10) {
            this.f49316a = link;
            this.f49317b = editorialElement;
            this.f49318c = radioEpoxyController;
            this.f49319d = interfaceC11585S0;
            this.f49320e = i10;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC21980G8 abstractC21980G8 = viewDataBinding instanceof AbstractC21980G8 ? (AbstractC21980G8) viewDataBinding : null;
            if (abstractC21980G8 != null) {
                final Link link = this.f49316a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f49319d;
                final int i11 = this.f49320e;
                abstractC21980G8.f71719X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.menuItem);
                        Link link2 = link;
                        view.setTag(R.id.metrics_action_detail, new Pair("genre", link2.getLabel()));
                        interfaceC11585S0.mo2719j(link2.toMediaEntity(), view, i11, null);
                    }
                });
                EditorialElement editorialElement = this.f49317b;
                View view = abstractC21980G8.f31017d;
                C3931c.b bVarM16930a = C13332c.m16930a(link, view, i10, editorialElement);
                C3932d impressionLogger = this.f49318c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16930a.m6022a(), editorialElement.getId());
                }
                view.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$G */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14188G implements InterfaceC10427i0<C14180r0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Link f49321a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49322b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RadioEpoxyController f49323c;

        public C14188G(Link link, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController) {
            this.f49321a = link;
            this.f49322b = editorialElement;
            this.f49323c = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC21980G8 abstractC21980G8 = viewDataBinding instanceof AbstractC21980G8 ? (AbstractC21980G8) viewDataBinding : null;
                if (abstractC21980G8 != null) {
                    View view = abstractC21980G8.f31017d;
                    Object tag = view.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    Link link = this.f49321a;
                    EditorialElement editorialElement = this.f49322b;
                    C3931c.b bVarM16930a = C13332c.m16930a(link, view, iIntValue, editorialElement);
                    C3932d impressionLogger = this.f49323c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16930a.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$H */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14189H implements InterfaceC10411b0<C13439o1, AbstractC10432l.a> {
        public C14189H() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22540me abstractC22540me = viewDataBinding instanceof AbstractC22540me ? (AbstractC22540me) viewDataBinding : null;
            if (abstractC22540me != null) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                abstractC22540me.f74691a0.setOnClickListener(new ViewOnClickListenerC0612b(radioEpoxyController.getViewController(radioEpoxyController.mCtx, null), 1));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$I */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14190I implements InterfaceC10411b0<C12561j0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionItemView f49326b;

        public C14190I(BaseCollectionItemView baseCollectionItemView) {
            this.f49326b = baseCollectionItemView;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22426g7 abstractC22426g7 = viewDataBinding instanceof AbstractC22426g7 ? (AbstractC22426g7) viewDataBinding : null;
            if (abstractC22426g7 != null) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                abstractC22426g7.f74131X.setOnClickListener(new ViewOnClickListenerC11631P(radioEpoxyController.getViewController(radioEpoxyController.mCtx, null), 1, this.f49326b));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$J */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14191J implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49328b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49329c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f49330d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10151b f49331e;

        public C14191J(EditorialElement editorialElement, int i10, C3931c.b bVar, C10151b c10151b) {
            this.f49328b = editorialElement;
            this.f49329c = i10;
            this.f49330d = bVar;
            this.f49331e = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f49331e;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f49328b, this.f49329c, this.f49330d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$K */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14192K implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f49332a;

        public C14192K(C10151b c10151b) {
            this.f49332a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f49332a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$L */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14193L implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49334b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49335c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f49336d;

        public C14193L(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f49334b = editorialElement;
            this.f49335c = i10;
            this.f49336d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f49334b, this.f49335c, this.f49336d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$M */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14194M implements InterfaceC10411b0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public Integer f49337a;

        /* JADX INFO: renamed from: b */
        public Integer f49338b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f49339c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialElement f49340d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RadioEpoxyController f49341e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC11585S0 f49342f;

        public C14194M(MediaEntity mediaEntity, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f49339c = mediaEntity;
            this.f49340d = editorialElement;
            this.f49341e = radioEpoxyController;
            this.f49342f = interfaceC11585S0;
        }

        /* JADX INFO: renamed from: a */
        public final void m17685a(AbstractC22088Me abstractC22088Me) {
            String str;
            Integer num = this.f49337a;
            C19981l.m26522d(num);
            abstractC22088Me.f72293b0.setVisibility((num.intValue() <= 1 || !((str = abstractC22088Me.f72301j0) == null || C1708A.m2860Q(str))) ? 0 : 8);
            this.f49337a = null;
            this.f49338b = null;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
            if (abstractC22088Me != null) {
                abstractC22088Me.f72295d0.post(new RunnableC2641U2(this, 3, abstractC22088Me));
                abstractC22088Me.f72293b0.post(new RunnableC14258s(this, 0, abstractC22088Me));
                ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                final RadioEpoxyController radioEpoxyController = this.f49341e;
                layoutParams.height = radioEpoxyController.mCtx.getResources().getInteger(R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final MediaEntity mediaEntity = this.f49339c;
                final InterfaceC11585S0 interfaceC11585S0 = this.f49342f;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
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
                            if (attributes != null ? C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE) : false) {
                                bundleCreateGalileoStationLongClickExtras = radioEpoxyController.createGalileoStationLongClickExtras(mediaEntity2);
                            } else {
                                bundleCreateGalileoStationLongClickExtras = null;
                            }
                        } else {
                            bundleCreateGalileoStationLongClickExtras = null;
                        }
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(mediaEntity2, view, i10, bundleCreateGalileoStationLongClickExtras);
                    }
                });
                EditorialElement editorialElement = this.f49340d;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, i10, "ShelfItem", editorialElement.getId(), null, 96);
                C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22088Me.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$N */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14195N implements InterfaceC10423g0<C15603v1, AbstractC10432l.a> {
        public C14195N() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
            if (abstractC22088Me != null) {
                abstractC22088Me.f72294c0.getLayoutParams().height = RadioEpoxyController.this.mCtx.getResources().getInteger(R.integer.custom_wrap_content);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$O */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14196O implements InterfaceC10427i0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioEpoxyController f49344a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f49345b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f49346c;

        public C14196O(EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController) {
            this.f49344a = radioEpoxyController;
            this.f49345b = mediaEntity;
            this.f49346c = editorialElement;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = this.f49344a;
                C7753b c7753b = radioEpoxyController.mSocialBadging;
                MediaEntity mediaEntity = this.f49345b;
                c7753b.m10231a(mediaEntity);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
                if (abstractC22088Me != null) {
                    Object tag = abstractC22088Me.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f49346c;
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, iIntValue, "ShelfItem", editorialElement.getId(), null, 96);
                    C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$P */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14197P extends C10150a {
        public C14197P() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$Q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnAttachStateChangeListenerC14198Q implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC14198Q() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6028a((RecyclerView) v9);
                } else {
                    radioEpoxyController.mImpressionRecyclerViews.add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6040m((RecyclerView) v9);
                } else {
                    radioEpoxyController.mImpressionRecyclerViews.remove(v9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$R */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14199R implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioEpoxyController f49349a;

        public ViewOnLayoutChangeListenerC14199R(String str, String str2, RadioEpoxyController radioEpoxyController) {
            this.f49349a = radioEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = RadioEpoxyController.TAG;
            this.f49349a.mEpoxyVisRegistry.m14698a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$S */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14200S implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView.SurfaceTextureListener f49350a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RadioEpoxyController f49351b;

        public ViewOnLayoutChangeListenerC14200S(TextureView.SurfaceTextureListener surfaceTextureListener, String str, String str2, RadioEpoxyController radioEpoxyController) {
            this.f49350a = surfaceTextureListener;
            this.f49351b = radioEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = RadioEpoxyController.TAG;
            Objects.toString(this.f49350a);
            this.f49351b.mEpoxyVisRegistry.m14698a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$T */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC14201T implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioEpoxyController f49352a;

        public RunnableC14201T(TextureView textureView, String str, String str2, RadioEpoxyController radioEpoxyController) {
            this.f49352a = radioEpoxyController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String unused = RadioEpoxyController.TAG;
            this.f49352a.mEpoxyVisRegistry.m14698a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$U */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14202U extends C10549C0 {

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ InterfaceC21233l<AbstractC10432l.a, Unit> f49353Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ InterfaceC21233l<AbstractC10432l.a, Unit> f49354Z;

        /* JADX INFO: renamed from: a0 */
        public final /* synthetic */ InterfaceC21238q<AbstractC10469w<?>, AbstractC10432l.a, AbstractC10469w<?>, Unit> f49355a0;

        /* JADX WARN: Multi-variable type inference failed */
        public C14202U(InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l2, InterfaceC21238q<? super AbstractC10469w<?>, ? super AbstractC10432l.a, ? super AbstractC10469w<?>, Unit> interfaceC21238q) {
            this.f49353Y = interfaceC21233l;
            this.f49354Z = interfaceC21233l2;
            this.f49355a0 = interfaceC21238q;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: E */
        public final void mo2366u(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            this.f49353Y.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: F */
        public final void mo10216v(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            this.f49354Z.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            this.f49355a0.invoke(this, holder, abstractC10469w);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            this.f49353Y.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            this.f49354Z.invoke(vh2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$V */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14203V implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView f49356a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC7945d f49357b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0732b f49358c;

        public ViewOnLayoutChangeListenerC14203V(TextureView textureView, TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d, C0732b c0732b) {
            this.f49356a = textureView;
            this.f49357b = textureViewSurfaceTextureListenerC7945d;
            this.f49358c = c0732b;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            if (this.f49356a.getSurfaceTextureListener() == this.f49357b) {
                this.f49358c.invoke(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14204a implements InterfaceC9130B {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9131C f49359a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RadioEpoxyController f49360b;

        public C14204a(InterfaceC9131C interfaceC9131C, RadioEpoxyController radioEpoxyController) {
            this.f49359a = interfaceC9131C;
            this.f49360b = radioEpoxyController;
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f49360b.pauseMotion();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = RadioEpoxyController.TAG;
            this.f49359a.getLifecycle().mo12772d(this);
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f49360b.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14205b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14206c implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49362b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49363c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f49364d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10151b f49365e;

        public C14206c(EditorialElement editorialElement, int i10, C3931c.b bVar, C10151b c10151b) {
            this.f49362b = editorialElement;
            this.f49363c = i10;
            this.f49364d = bVar;
            this.f49365e = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f49365e;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f49362b, this.f49363c, this.f49364d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14207d implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f49366a;

        public C14207d(C10151b c10151b) {
            this.f49366a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f49366a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14208e implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49368b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49369c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f49370d;

        public C14208e(EditorialElement editorialElement, int i10, C3931c.b bVar) {
            this.f49368b = editorialElement;
            this.f49369c = i10;
            this.f49370d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f49368b, this.f49369c, this.f49370d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14209f implements InterfaceC10411b0<C12567l0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f49371a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49372b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RadioEpoxyController f49373c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11585S0 f49374d;

        public C14209f(MediaEntity mediaEntity, EditorialElement editorialElement, RadioEpoxyController radioEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f49371a = mediaEntity;
            this.f49372b = editorialElement;
            this.f49373c = radioEpoxyController;
            this.f49374d = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22115O7 abstractC22115O7 = viewDataBinding instanceof AbstractC22115O7 ? (AbstractC22115O7) viewDataBinding : null;
            if (abstractC22115O7 != null) {
                final MediaEntity mediaEntity = this.f49371a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f49374d;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
                    }
                };
                ConstraintLayout constraintLayout = abstractC22115O7.f72440a0;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.m
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, null);
                    }
                });
                EditorialElement editorialElement = this.f49372b;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22115O7.f31017d, i10, "ShelfItem", editorialElement.getId(), null, 96);
                C3932d impressionLogger = this.f49373c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                }
                abstractC22115O7.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14210g implements InterfaceC10427i0<C12567l0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioEpoxyController f49375a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f49376b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f49377c;

        public C14210g(EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController) {
            this.f49375a = radioEpoxyController;
            this.f49376b = mediaEntity;
            this.f49377c = editorialElement;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = this.f49375a;
                C7753b c7753b = radioEpoxyController.mSocialBadging;
                MediaEntity mediaEntity = this.f49376b;
                c7753b.m10231a(mediaEntity);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22115O7 abstractC22115O7 = viewDataBinding instanceof AbstractC22115O7 ? (AbstractC22115O7) viewDataBinding : null;
                if (abstractC22115O7 != null) {
                    Object tag = abstractC22115O7.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f49377c;
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22115O7.f31017d, iIntValue, "ShelfItem", editorialElement.getId(), null, 96);
                    C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14211h extends C10150a {
        public C14211h() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14212i implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49380b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49381c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C10151b f49382d;

        public C14212i(EditorialElement editorialElement, int i10, C10151b c10151b) {
            this.f49380b = editorialElement;
            this.f49381c = i10;
            this.f49382d = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f49382d;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f49380b, this.f49381c, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14213j implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f49383a;

        public C14213j(C10151b c10151b) {
            this.f49383a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f49383a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14214k implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49385b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49386c;

        public C14214k(EditorialElement editorialElement, int i10) {
            this.f49385b = editorialElement;
            this.f49386c = i10;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f49385b, this.f49386c, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14215l implements InterfaceC10427i0<C15661z0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f49387a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49388b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RadioEpoxyController f49389c;

        public C14215l(EditorialElement editorialElement, MediaEntity mediaEntity, RadioEpoxyController radioEpoxyController) {
            this.f49387a = mediaEntity;
            this.f49388b = editorialElement;
            this.f49389c = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            String subtitle;
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22268X8 abstractC22268X8 = viewDataBinding instanceof AbstractC22268X8 ? (AbstractC22268X8) viewDataBinding : null;
                if (abstractC22268X8 != null) {
                    Object tag = abstractC22268X8.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f49388b;
                    String id2 = editorialElement.getId();
                    MediaEntity mediaEntity = this.f49387a;
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22268X8.f31017d, iIntValue, "PowerSwooshItem", id2, null, 96);
                    bVarM16932c.f13410j = mediaEntity.getTitle();
                    String title = mediaEntity.getTitle();
                    RadioStation radioStation = mediaEntity instanceof RadioStation ? (RadioStation) mediaEntity : null;
                    if (radioStation == null || (subtitle = radioStation.getTagline()) == null) {
                        subtitle = mediaEntity.getSubtitle();
                    }
                    bVarM16932c.f13411k = C2495e.m3980a(title, " ", subtitle);
                    bVarM16932c.f13412l = false;
                    C3932d impressionLogger = this.f49389c.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14216m implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49391b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49392c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C10151b f49393d;

        public C14216m(EditorialElement editorialElement, int i10, C10151b c10151b) {
            this.f49391b = editorialElement;
            this.f49392c = i10;
            this.f49393d = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f49393d;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f49391b, this.f49392c, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14217n implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f49394a;

        public C14217n(C10151b c10151b) {
            this.f49394a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f49394a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14218o implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49396b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49397c;

        public C14218o(EditorialElement editorialElement, int i10) {
            this.f49396b = editorialElement;
            this.f49397c = i10;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f49396b, this.f49397c, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14219p extends C10549C0 {

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ C19964F<ComponentRenderEvent> f49398Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ RadioEpoxyController f49399Z;

        /* JADX INFO: renamed from: a0 */
        public final /* synthetic */ MediaEntity f49400a0;

        /* JADX INFO: renamed from: b0 */
        public final /* synthetic */ RadioStation f49401b0;

        /* JADX INFO: renamed from: c0 */
        public final /* synthetic */ EditorialVideo.Flavor f49402c0;

        public C14219p(C19964F<ComponentRenderEvent> c19964f, RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, RadioStation radioStation, EditorialVideo.Flavor flavor) {
            this.f49398Y = c19964f;
            this.f49399Z = radioEpoxyController;
            this.f49400a0 = mediaEntity;
            this.f49401b0 = radioStation;
            this.f49402c0 = flavor;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: F */
        public final void mo10216v(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a holder = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(holder, "holder");
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            this.f49399Z.cleanupVideoForStation(viewDataBinding, this.f49398Y.f64587a);
        }

        /* JADX WARN: Type inference failed for: r10v3, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            List<C8544u<String, String, String>> list;
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            RadioEpoxyController radioEpoxyController = this.f49399Z;
            if (radioEpoxyController.modelNeedsVideoPreparation(this, abstractC10469w, viewDataBinding)) {
                String unused = RadioEpoxyController.TAG;
                RadioStation radioStation = this.f49401b0;
                radioStation.getTitle();
                ViewDataBinding viewDataBinding2 = holder.f38088a;
                C19981l.m26524f(viewDataBinding2, "getDataBinding(...)");
                this.f49398Y.f64587a = radioEpoxyController.prepareVideoForStation(viewDataBinding2, this.f49400a0, radioStation, this.f49402c0, true, "PowerSwooshItem");
            }
            if ((abstractC10469w instanceof C10549C0) && (list = this.f38517V) != null && list.isEmpty() && ((C10549C0) abstractC10469w).f38517V == null) {
                String unused2 = RadioEpoxyController.TAG;
                radioEpoxyController.mEpoxyVisRegistry.m14698a();
            }
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a holder) {
            C19981l.m26525g(holder, "holder");
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            this.f49398Y.f64587a = this.f49399Z.prepareVideoForStation(viewDataBinding, this.f49400a0, this.f49401b0, this.f49402c0, true, "PowerSwooshItem");
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(Object obj) {
            AbstractC10432l.a holder = (AbstractC10432l.a) obj;
            C19981l.m26525g(holder, "holder");
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            this.f49399Z.cleanupVideoForStation(viewDataBinding, this.f49398Y.f64587a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14220q implements InterfaceC10425h0<C10549C0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioStation f49403a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49404b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StationEvent f49405c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioEpoxyController f49406d;

        public C14220q(RadioStation radioStation, EditorialElement editorialElement, StationEvent stationEvent, RadioEpoxyController radioEpoxyController) {
            this.f49403a = radioStation;
            this.f49404b = editorialElement;
            this.f49405c = stationEvent;
            this.f49406d = radioEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC22465ia abstractC22465ia = viewDataBinding instanceof AbstractC22465ia ? (AbstractC22465ia) viewDataBinding : null;
            if (abstractC22465ia != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22465ia.f74332l0.getSurfaceTextureListener();
                if (abstractC22465ia.f74337q0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = RadioEpoxyController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                RadioStation radioStation = this.f49403a;
                EditorialElement editorialElement = this.f49404b;
                StationEvent stationEvent = this.f49405c;
                RadioEpoxyController radioEpoxyController = this.f49406d;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        C3931c.b bVarM16932c = C13332c.m16932c(radioStation, abstractC22465ia.f31017d, -1, "PowerSwooshItem", editorialElement.getId(), null, 96);
                        bVarM16932c.f13410j = radioStation.getTitle();
                        bVarM16932c.f13411k = C2495e.m3980a(stationEvent.getTitle(), " ", stationEvent.getSubtitle());
                        bVarM16932c.f13412l = true;
                        bVarM16932c.f13413m = true;
                        C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                        C3931c.b bVarM16932c2 = C13332c.m16932c(radioStation, abstractC22465ia.f31017d, -1, "PowerSwooshItem", editorialElement.getId(), null, 96);
                        bVarM16932c2.f13410j = radioStation.getTitle();
                        bVarM16932c2.f13411k = C2495e.m3980a(stationEvent.getTitle(), " ", stationEvent.getSubtitle());
                        bVarM16932c2.f13412l = true;
                        bVarM16932c2.f13413m = false;
                        C3932d impressionLogger2 = radioEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.m6038k(bVarM16932c2.m6022a(), editorialElement.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14221r implements InterfaceC10427i0<C10549C0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RadioEpoxyController f49407a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RadioStation f49408b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f49409c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ StationEvent f49410d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EditorialVideo f49411e;

        public C14221r(EditorialElement editorialElement, RadioStation radioStation, StationEvent stationEvent, EditorialVideo editorialVideo, RadioEpoxyController radioEpoxyController) {
            this.f49407a = radioEpoxyController;
            this.f49408b = radioStation;
            this.f49409c = editorialElement;
            this.f49410d = stationEvent;
            this.f49411e = editorialVideo;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = this.f49407a;
                C7753b c7753b = radioEpoxyController.mSocialBadging;
                RadioStation radioStation = this.f49408b;
                c7753b.m10231a(radioStation);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22465ia abstractC22465ia = viewDataBinding instanceof AbstractC22465ia ? (AbstractC22465ia) viewDataBinding : null;
                if (abstractC22465ia != null) {
                    Object tag = abstractC22465ia.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f49409c;
                    C3931c.b bVarM16932c = C13332c.m16932c(radioStation, abstractC22465ia.f31017d, iIntValue, "PowerSwooshItem", editorialElement.getId(), null, 96);
                    bVarM16932c.f13410j = radioStation.getTitle();
                    StationEvent stationEvent = this.f49410d;
                    bVarM16932c.f13411k = C2495e.m3980a(stationEvent.getTitle(), " ", stationEvent.getSubtitle());
                    EditorialVideo editorialVideo = this.f49411e;
                    bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14222s extends C10549C0 {
        public C14222s() {
        }

        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            List<C8544u<String, String, String>> list;
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            if ((abstractC10469w instanceof C10549C0) && (list = this.f38517V) != null && list.isEmpty() && ((C10549C0) abstractC10469w).f38517V == null) {
                String unused = RadioEpoxyController.TAG;
                RadioEpoxyController.this.mEpoxyVisRegistry.m14698a();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14223t implements InterfaceC10427i0<C10549C0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RadioStation f49414b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialElement f49415c;

        public C14223t(RadioStation radioStation, EditorialElement editorialElement) {
            this.f49414b = radioStation;
            this.f49415c = editorialElement;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            if (i10 == 0) {
                RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
                C7753b c7753b = radioEpoxyController.mSocialBadging;
                RadioStation radioStation = this.f49414b;
                c7753b.m10231a(radioStation);
                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
                AbstractC22465ia abstractC22465ia = viewDataBinding instanceof AbstractC22465ia ? (AbstractC22465ia) viewDataBinding : null;
                if (abstractC22465ia != null) {
                    Object tag = abstractC22465ia.f31017d.getTag(R.id.metrics_position_index);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    int iIntValue = num != null ? num.intValue() : -1;
                    EditorialElement editorialElement = this.f49415c;
                    C3931c.b bVarM16932c = C13332c.m16932c(radioStation, abstractC22465ia.f31017d, iIntValue, "PowerSwooshItem", editorialElement.getId(), null, 96);
                    bVarM16932c.f13410j = radioStation.getTitle();
                    String title = radioStation.getTitle();
                    String tagline = radioStation.getTagline();
                    if (tagline == null) {
                        tagline = radioStation.getSubtitle();
                    }
                    bVarM16932c.f13411k = C2495e.m3980a(title, " ", tagline);
                    bVarM16932c.f13412l = false;
                    C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
                    if (impressionLogger != null) {
                        impressionLogger.m6038k(bVarM16932c.m6022a(), editorialElement.getId());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14224u extends C10150a {
        public C14224u() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14225v extends C10150a {
        public C14225v() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            RadioEpoxyController radioEpoxyController = RadioEpoxyController.this;
            C3932d impressionLogger = radioEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                radioEpoxyController.mImpressionRecyclerViews.remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14226w implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49419b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49420c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C10151b f49421d;

        public C14226w(EditorialElement editorialElement, int i10, C10151b c10151b) {
            this.f49419b = editorialElement;
            this.f49420c = i10;
            this.f49421d = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f49421d;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            RadioEpoxyController.this.logEditorialElementImpression(this.f49419b, this.f49420c, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14227x implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f49422a;

        public C14227x(C10151b c10151b) {
            this.f49422a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f49422a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14228y implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditorialElement f49424b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f49425c;

        public C14228y(EditorialElement editorialElement, int i10) {
            this.f49424b = editorialElement;
            this.f49425c = i10;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                RadioEpoxyController.this.logEditorialElementImpression(this.f49424b, this.f49425c, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.RadioEpoxyController$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14229z extends C12372e1 {

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ C19964F<ComponentRenderEvent> f49426Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ RadioEpoxyController f49427Z;

        /* JADX INFO: renamed from: a0 */
        public final /* synthetic */ MediaEntity f49428a0;

        /* JADX INFO: renamed from: b0 */
        public final /* synthetic */ RadioStation f49429b0;

        /* JADX INFO: renamed from: c0 */
        public final /* synthetic */ EditorialVideo.Flavor f49430c0;

        public C14229z(C19964F<ComponentRenderEvent> c19964f, RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, RadioStation radioStation, EditorialVideo.Flavor flavor) {
            this.f49426Y = c19964f;
            this.f49427Z = radioEpoxyController;
            this.f49428a0 = mediaEntity;
            this.f49429b0 = radioStation;
            this.f49430c0 = flavor;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: F */
        public final void mo10216v(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            this.f49427Z.cleanupVideoForStation(viewDataBinding, this.f49426Y.f64587a);
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J */
        public final void mo14691h(AbstractC10432l.a vh2, AbstractC10469w<?> abstractC10469w) {
            C19981l.m26525g(vh2, "vh");
            super.mo14691h(vh2, abstractC10469w);
            ViewDataBinding viewDataBinding = vh2.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            RadioEpoxyController radioEpoxyController = this.f49427Z;
            if (radioEpoxyController.modelNeedsVideoPreparation(this, abstractC10469w, viewDataBinding)) {
                String unused = RadioEpoxyController.TAG;
                RadioStation radioStation = this.f49429b0;
                radioStation.getTitle();
                ViewDataBinding viewDataBinding2 = vh2.f38088a;
                C19981l.m26524f(viewDataBinding2, "getDataBinding(...)");
                this.f49426Y.f64587a = radioEpoxyController.prepareVideoForStation(viewDataBinding2, this.f49428a0, radioStation, this.f49430c0, true, "EditorialHero");
            }
        }

        /* JADX WARN: Type inference failed for: r9v2, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            this.f49426Y.f64587a = this.f49427Z.prepareVideoForStation(viewDataBinding, this.f49428a0, this.f49429b0, this.f49430c0, true, "EditorialHero");
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            C19981l.m26524f(viewDataBinding, "getDataBinding(...)");
            this.f49427Z.cleanupVideoForStation(viewDataBinding, this.f49426Y.f64587a);
        }
    }

    public RadioEpoxyController(Context mCtx, RadioViewModel mViewModel, FloatingElementsViewModel floatingElementsViewModel, C7753b mSocialBadging, InterfaceC9131C viewLifecycleOwner) {
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewModel, "mViewModel");
        C19981l.m26525g(floatingElementsViewModel, "floatingElementsViewModel");
        C19981l.m26525g(mSocialBadging, "mSocialBadging");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.floatingElementsViewModel = floatingElementsViewModel;
        this.mSocialBadging = mSocialBadging;
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN = mCtx.getResources().getInteger(R.integer.grid_b_column_count);
        this.EXPANDED_SWOOSH_COLUMNS_ON_SCREEN = mCtx.getResources().getInteger(R.integer.grid_a_column_count);
        this.EXPANDED_SWOOSH_ROWS_ON_SCREEN = mCtx.getResources().getInteger(R.integer.radio_station_expanded_swoosh_rows);
        this.endSpacing = mCtx.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
        this.mBindingComp = new C22245W2();
        this.mMotionMgrRegistry = new C7943b();
        C10152c c10152c = new C10152c();
        this.mEpoxyVisRegistry = c10152c;
        this.mParentVisibilityTracker = new C10151b(c10152c);
        this.mImpressionRecyclerViews = new LinkedHashSet();
        this.mRecyclerViewAttachStateChangeListener = new ViewOnAttachStateChangeListenerC14198Q();
        viewLifecycleOwner.getLifecycle().mo12769a(new C14204a(viewLifecycleOwner, this));
    }

    private final void addDivider(String idStr) {
        C10597V c10597v = new C10597V();
        c10597v.m14988p(idStr);
        float dimension = this.mCtx.getResources().getDimension(R.dimen.endMargin);
        c10597v.m15216O(dimension);
        c10597v.m15215N(dimension);
        add(c10597v);
    }

    private final C3931c.b addSectionHeader(EditorialElement element, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        MediaEntity[] entities2;
        Map<String, Relationship> relationships = element.getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship2 = relationships.get(EditorialElement.Relationship.ROOM)) == null || (entities2 = relationship2.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2);
        Map<String, Relationship> relationships2 = element.getRelationships();
        MediaEntity mediaEntity2 = (relationships2 == null || (relationship = relationships2.get(Relationship.PRIMARY_CONTENT)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
        C8543t c8543t = C19876d.f64268a;
        C19876d.a.m26333a(this, this.mCtx, this.mBindingComp, element, mediaEntity2, viewCtrl, element.getTitle(), Boolean.valueOf(mediaEntity != null), true);
        return null;
    }

    private final void buildExpandedSwoosh(EditorialElement element, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        C12567l0 c12567l0;
        C3931c.b bVarAddSectionHeader = addSectionHeader(element, viewCtrl);
        Map<String, Relationship> relationships = element.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C14211h c14211h = new C14211h();
        c14211h.m14988p("element:" + element.getId() + ":carousel");
        int i10 = this.EXPANDED_SWOOSH_ROWS_ON_SCREEN;
        int i11 = 0;
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                i11++;
            }
        }
        c14211h.m14682D(Math.max(1, Math.min(i10, i11)));
        c14211h.m14685G(this.EXPANDED_SWOOSH_COLUMNS_ON_SCREEN);
        c14211h.m14690L(this.peek);
        int i12 = this.endSpacing;
        c14211h.m14689K(new Carousel.C10380b(i12, 0, i12, this.mCtx.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
        c14211h.m14683E(element.getId());
        C10152c registry = this.mEpoxyVisRegistry;
        C19981l.m26525g(registry, "registry");
        C10151b c10151b = new C10151b(registry);
        c14211h.m14686H(new C14206c(element, index, bVarAddSectionHeader, c10151b));
        c14211h.m14687I(new C14207d(c10151b));
        c14211h.m14688J(new C14208e(element, index, bVarAddSectionHeader));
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
            List<C8544u<String, String, String>> listM10232b = this.mSocialBadging.m10232b(mediaEntity2, badgingMap);
            if (mediaEntity2.getAttributes() != null) {
                MutableLiveData mutableLiveData = new MutableLiveData();
                String imageUrl = mediaEntity2.getImageUrl();
                if (imageUrl != null) {
                    mutableLiveData.setValue(new String[]{imageUrl});
                }
                CollectionItemView collectionItemView = mediaEntity2.toCollectionItemView(null, false);
                C12567l0 c12567l1 = new C12567l0();
                int i17 = i14;
                c12567l1.m14988p("element:" + element.getId() + ":relationship:" + mediaEntity2.getId());
                String artworkBGColor = mediaEntity2.getArtworkBGColor();
                c12567l1.m14991t();
                c12567l1.f44842M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                c12567l1.m14991t();
                c12567l1.f44852b0 = numValueOf;
                EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                c12567l1.m14991t();
                c12567l1.f44844T = enumC12444i0;
                c12567l1.m14991t();
                c12567l1.f44858y = mutableLiveData;
                Integer numValueOf2 = Integer.valueOf(this.mBindingComp.mo16509b(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44843Q = numValueOf2;
                String strM15592a = UtilsKt.m15592a(mediaEntity2);
                c12567l1.m14991t();
                c12567l1.f44840H = strM15592a;
                boolean z10 = mediaEntity2.getUniversalCloudLibraryId() != null;
                c12567l1.m14991t();
                c12567l1.f44841L = z10;
                String strM28648M = C21996H7.m28648M(this.mCtx, collectionItemView);
                c12567l1.m14991t();
                c12567l1.f44845U = strM28648M;
                Integer numValueOf3 = Integer.valueOf(C21996H7.m28649N(this.mCtx, collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44846V = numValueOf3;
                String title = mediaEntity2.getTitle();
                c12567l1.m14991t();
                c12567l1.f44847W = title;
                boolean zIsExplicit = mediaEntity2.isExplicit();
                c12567l1.m14991t();
                c12567l1.f44853c0 = zIsExplicit;
                String strM28650O = C21996H7.m28650O(collectionItemView);
                c12567l1.m14991t();
                c12567l1.f44848X = strM28650O;
                Integer numValueOf4 = Integer.valueOf(C21996H7.m28647L(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44849Y = numValueOf4;
                String string = this.mCtx.getString(R.string.station_provider_from, C22245W2.m28822B(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44850Z = string;
                Integer numValueOf5 = Integer.valueOf(C21996H7.m28646K(collectionItemView));
                c12567l1.m14991t();
                c12567l1.f44851a0 = numValueOf5;
                c12567l1.m14991t();
                c12567l1.f44854d0 = listM10232b;
                int i18 = (i17 - i15) % this.EXPANDED_SWOOSH_ROWS_ON_SCREEN;
                c12567l1.m14991t();
                c12567l1.f44857x = i18;
                C14209f c14209f = new C14209f(mediaEntity2, element, this, viewCtrl);
                c12567l1.m14991t();
                c12567l1.f44855k = c14209f;
                C14210g c14210g = new C14210g(element, mediaEntity2, this);
                c12567l1.m14991t();
                c12567l1.f44856l = c14210g;
                c12567l0 = c12567l1;
            } else {
                mediaEntity2.getTitle();
                i15++;
                c12567l0 = null;
            }
            if (c12567l0 != null) {
                arrayList.add(c12567l0);
            }
            i13++;
            i14 = i16;
            length = length;
            entities = entities;
        }
        c14211h.m14684F(arrayList);
        add(c14211h);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0241  */
    private final void buildGalileoRadioStations(EditorialElement galileoRadioList, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        Object[] objArr;
        C10549C0 c14222s;
        String str;
        EditorialElement editorialElement;
        Relationship relationship2;
        MediaEntity[] entities2;
        int i10;
        String str2;
        EditorialElement editorialElement2;
        C15661z0 c15661z0;
        Relationship relationship3;
        MediaEntity[] entities3;
        String subtitle;
        String strM3980a;
        Relationship relationship4;
        MediaEntity[] entities4;
        MediaEntity mediaEntity;
        RadioEpoxyController radioEpoxyController = this;
        EditorialElement editorialElement3 = galileoRadioList;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
        boolean z10 = radioEpoxyController.mCtx.getResources().getBoolean(R.bool.isrtl);
        Map<String, Relationship> relationships = editorialElement3.getRelationships();
        if (relationships == null || (relationship = relationships.get("children")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        int integer = radioEpoxyController.mCtx.getResources().getInteger(R.integer.radio_live_showcase_column_count);
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity2 : entities) {
            Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
            if (((relationships2 == null || (relationship4 = relationships2.get("contents")) == null || (entities4 = relationship4.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities4)) == null) ? null : mediaEntity.getAttributes()) != null) {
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
                C15658y0 c15658y0 = new C15658y0();
                c15658y0.m14988p("header:multiplyRadioList:" + editorialElement4.getId());
                String editorialTitle = editorialElement4.getEditorialTitle();
                c15658y0.m14991t();
                c15658y0.f53089k = editorialTitle;
                Attributes attributes = editorialElement4.getAttributes();
                String subtitle2 = attributes != null ? attributes.getSubtitle() : null;
                c15658y0.m14991t();
                c15658y0.f53090l = subtitle2;
                c15658y0.m14991t();
                c15658y0.f53091x = true;
                radioEpoxyController.add(c15658y0);
                C14224u c14224u = radioEpoxyController.new C14224u();
                c14224u.m14988p("element:" + editorialElement4.getId() + ":showcase-carousel");
                c14224u.m14685G((float) radioEpoxyController.mCtx.getResources().getInteger(R.integer.grid_a_column_count));
                c14224u.m14690L(radioEpoxyController.peek);
                int i12 = radioEpoxyController.endSpacing;
                c14224u.m14689K(new Carousel.C10380b(i12, 0, i12, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), radioEpoxyController.itemSpacing));
                c14224u.m14683E(editorialElement4.getId());
                C10152c registry = radioEpoxyController.mEpoxyVisRegistry;
                C19981l.m26525g(registry, "registry");
                C10151b c10151b = new C10151b(registry);
                c14224u.m14686H(radioEpoxyController.new C14216m(editorialElement4, index, c10151b));
                c14224u.m14687I(new C14217n(c10151b));
                c14224u.m14688J(radioEpoxyController.new C14218o(editorialElement4, index));
                ArrayList arrayList2 = new ArrayList();
                for (MediaEntity mediaEntity3 : entities) {
                    Map<String, Relationship> relationships3 = mediaEntity3.getRelationships();
                    if (relationships3 != null && (relationship2 = relationships3.get("contents")) != null && (entities2 = relationship2.getEntities()) != null) {
                        MediaEntity mediaEntity4 = (MediaEntity) C10075n.m14359S(entities2);
                        if (mediaEntity4 != null) {
                            if (mediaEntity4 instanceof RadioStation) {
                                arrayList2.add(new Pair(mediaEntity4, mediaEntity3));
                            } else {
                                mediaEntity4.toString();
                            }
                        }
                        Unit unit = Unit.f64582a;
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
                    List<C8544u<String, String, String>> listM10232b = radioEpoxyController.mSocialBadging.m10232b(radioStation, badgingMap);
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
                        String heroImageUrl = (!C19465u0.m25821c() || editorialVideo == null) ? currentlyPlayingShow.getHeroImageUrl() : editorialVideo.getPreviewFrameImageUrl();
                        String heroArtworkBGColor = (!C19465u0.m25821c() || editorialVideo == null) ? currentlyPlayingShow.getHeroArtworkBGColor() : editorialVideo.getPreviewFrameArtworkBGColor();
                        String str5 = heroImageUrl;
                        objArr = array;
                        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                        C10549C0 c14219p = new C14219p(new C19964F(), this, mediaEntity5, radioStation, flavor);
                        String id2 = galileoRadioList.getId();
                        String id3 = mediaEntity5.getId();
                        String id4 = radioStation.getId();
                        StringBuilder sbM226b = C0087m.m226b("multiplyRadioList:", id2, ":multiplyLiveRadio:", id3, ":relationship:");
                        sbM226b.append(id4);
                        sbM226b.append(":showcase");
                        c14219p.m14988p(sbM226b.toString());
                        c14219p.m14991t();
                        c14219p.f38518W = true;
                        c14219p.m14991t();
                        c14219p.f38519X = true;
                        c14219p.m14991t();
                        c14219p.f38516U = i16;
                        c14219p.m14991t();
                        c14219p.f38523y = heroArtworkBGColor;
                        c14219p.m14991t();
                        c14219p.f38511H = str5;
                        String hlsVideoUrl = (!C19465u0.m25821c() || editorialVideo == null) ? str4 : editorialVideo.getVideo();
                        c14219p.m14991t();
                        c14219p.f38512L = hlsVideoUrl;
                        String caption = getCaption(radioStation, currentlyPlayingShow);
                        c14219p.m14991t();
                        c14219p.f38513M = caption;
                        String title = currentlyPlayingShow.getTitle();
                        c14219p.m14991t();
                        c14219p.f38514Q = title;
                        String subtitle3 = currentlyPlayingShow.getSubtitle();
                        c14219p.m14991t();
                        c14219p.f38515T = subtitle3;
                        c14219p.m14991t();
                        c14219p.f38517V = listM10232b;
                        InterfaceC10411b0<C10549C0, AbstractC10432l.a> interfaceC10411b0CreateMultiplyStationModelBoundListener = createMultiplyStationModelBoundListener(currentlyPlayingShow, radioStation, mediaEntity5, galileoRadioList, viewCtrl, radioStation.getTitle(), C2495e.m3980a(currentlyPlayingShow.getTitle(), " ", currentlyPlayingShow.getSubtitle()), (editorialVideo != null ? editorialVideo.getVideo() : str4) != null);
                        c14219p.m14991t();
                        c14219p.f38520k = interfaceC10411b0CreateMultiplyStationModelBoundListener;
                        C14220q c14220q = new C14220q(radioStation, galileoRadioList, currentlyPlayingShow, this);
                        c14219p.m14991t();
                        c14219p.f38522x = c14220q;
                        C14221r c14221r = new C14221r(galileoRadioList, radioStation, currentlyPlayingShow, editorialVideo, this);
                        radioEpoxyController = this;
                        c14219p.m14991t();
                        c14219p.f38521l = c14221r;
                        editorialElement = galileoRadioList;
                        c14222s = c14219p;
                        str = str4;
                        simpleDateFormat = simpleDateFormat2;
                    } else {
                        objArr = array;
                        radioStation.getTitle();
                        simpleDateFormat.format(new Date());
                        c14222s = radioEpoxyController.new C14222s();
                        String id5 = galileoRadioList.getId();
                        String id6 = mediaEntity5.getId();
                        String id7 = radioStation.getId();
                        StringBuilder sbM226b2 = C0087m.m226b("multiplyRadioList:", id5, ":multiplyLiveRadio:", id6, ":relationship:");
                        sbM226b2.append(id7);
                        sbM226b2.append(":showcase");
                        c14222s.m14988p(sbM226b2.toString());
                        c14222s.m14991t();
                        c14222s.f38518W = true;
                        c14222s.m14991t();
                        c14222s.f38519X = true;
                        c14222s.m14991t();
                        c14222s.f38516U = i16;
                        String artworkBGColor = radioStation.getArtworkBGColor();
                        c14222s.m14991t();
                        c14222s.f38523y = artworkBGColor;
                        String imageUrl = radioStation.getImageUrl();
                        c14222s.m14991t();
                        c14222s.f38511H = imageUrl;
                        c14222s.m14991t();
                        str = str4;
                        c14222s.f38512L = str;
                        c14222s.m14991t();
                        c14222s.f38513M = str;
                        String title2 = radioStation.getTitle();
                        c14222s.m14991t();
                        c14222s.f38514Q = title2;
                        String tagline = radioStation.getTagline();
                        if (tagline == null) {
                            tagline = radioStation.getSubtitle();
                        }
                        c14222s.m14991t();
                        c14222s.f38515T = tagline;
                        c14222s.m14991t();
                        c14222s.f38517V = listM10232b;
                        String title3 = radioStation.getTitle();
                        String title4 = radioStation.getTitle();
                        String tagline2 = radioStation.getTagline();
                        if (tagline2 == null) {
                            tagline2 = radioStation.getSubtitle();
                        }
                        String strM3980a2 = C2495e.m3980a(title4, " ", tagline2);
                        editorialElement = galileoRadioList;
                        InterfaceC10411b0<C10549C0, AbstractC10432l.a> interfaceC10411b0CreateMultiplyStationModelBoundListener2 = radioEpoxyController.createMultiplyStationModelBoundListener(null, radioStation, mediaEntity5, editorialElement, viewCtrl, title3, strM3980a2, false);
                        c14222s.m14991t();
                        c14222s.f38520k = interfaceC10411b0CreateMultiplyStationModelBoundListener2;
                        C14223t c14223t = radioEpoxyController.new C14223t(radioStation, editorialElement);
                        c14222s.m14991t();
                        c14222s.f38521l = c14223t;
                    }
                    ArrayList arrayList4 = arrayList3;
                    arrayList4.add(c14222s);
                    i14++;
                    arrayList3 = arrayList4;
                    str4 = str;
                    i13 = i15;
                    length = i17;
                    c14224u = c14224u;
                    array = objArr;
                }
                C14224u c14224u2 = c14224u;
                c14224u2.m14684F(arrayList3);
                radioEpoxyController.add(c14224u2);
                Unit unit2 = Unit.f64582a;
                return;
            }
            Object next = it.next();
            int i18 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            List list = (List) next;
            C14225v c14225v = radioEpoxyController.new C14225v();
            c14225v.m14988p("element:" + editorialElement3.getId() + ":carousel:" + i11);
            c14225v.m14685G((float) integer);
            int dimensionPixelSize = radioEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.radio_live_item_spacing);
            c14225v.m14690L(radioEpoxyController.endSpacing - dimensionPixelSize);
            c14225v.m14689K(new Carousel.C10380b(radioEpoxyController.endSpacing, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.default_padding), z10 ? radioEpoxyController.endSpacing : 0, dimensionPixelSize, dimensionPixelSize));
            c14225v.m14683E(editorialElement3.getId());
            C10152c registry2 = radioEpoxyController.mEpoxyVisRegistry;
            C19981l.m26525g(registry2, "registry");
            C10151b c10151b2 = new C10151b(registry2);
            c14225v.m14686H(radioEpoxyController.new C14212i(editorialElement3, index, c10151b2));
            c14225v.m14687I(new C14213j(c10151b2));
            c14225v.m14688J(radioEpoxyController.new C14214k(editorialElement3, index));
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
                    MediaEntity mediaEntity7 = (MediaEntity) C10075n.m14359S(entities3);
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
                        C15661z0 c15661z1 = new C15661z0();
                        String id8 = galileoRadioList.getId();
                        String id9 = mediaEntity6.getId();
                        String id10 = mediaEntity7.getId();
                        StringBuilder sbM226b3 = C0087m.m226b("galileoRadioList:", id8, ":galileoLiveRadio:", id9, str3);
                        sbM226b3.append(id10);
                        c15661z1.m14988p(sbM226b3.toString());
                        String title5 = mediaEntity7.getTitle();
                        c15661z1.m14991t();
                        c15661z1.f53112x = title5;
                        c15661z1.m14991t();
                        c15661z1.f53113y = editorialArtworkBGColor;
                        c15661z1.m14991t();
                        c15661z1.f53109H = editorialArtworkImageUrl;
                        String title6 = mediaEntity7.getTitle();
                        if (currentlyPlayingShow2 != null) {
                            strM3980a = C2495e.m3980a(currentlyPlayingShow2.getTitle(), " ", currentlyPlayingShow2.getSubtitle());
                        } else {
                            String title7 = mediaEntity7.getTitle();
                            RadioStation radioStation2 = mediaEntity7 instanceof RadioStation ? (RadioStation) mediaEntity7 : null;
                            if (radioStation2 == null || (subtitle = radioStation2.getTagline()) == null) {
                                subtitle = mediaEntity7.getSubtitle();
                            }
                            strM3980a = C2495e.m3980a(title7, " ", subtitle);
                        }
                        c15661z0 = c15661z1;
                        str2 = str3;
                        radioEpoxyController = this;
                        InterfaceC10411b0<C15661z0, AbstractC10432l.a> interfaceC10411b0CreateGalileoStationModelBoundListener = radioEpoxyController.createGalileoStationModelBoundListener(mediaEntity7, galileoRadioList, viewCtrl, title6, strM3980a, false);
                        editorialElement2 = galileoRadioList;
                        c15661z0.m14991t();
                        c15661z0.f53110k = interfaceC10411b0CreateGalileoStationModelBoundListener;
                        C14215l c14215l = new C14215l(editorialElement2, mediaEntity7, radioEpoxyController);
                        c15661z0.m14991t();
                        c15661z0.f53111l = c14215l;
                    }
                    if (c15661z0 != null) {
                        arrayList6.add(c15661z0);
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
                c15661z0 = null;
                if (c15661z0 != null) {
                    arrayList6.add(c15661z0);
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
            c14225v.m14684F(arrayList5);
            radioEpoxyController.add(c14225v);
            i11 = i18;
        }
    }

    private static final List buildGalileoRadioStations$lambda$44$lambda$25(List list, int i10) {
        List list2 = (List) C10083v.m14457m0(list);
        if (list2 != null && list2.size() != i10) {
            return list2;
        }
        ArrayList arrayList = new ArrayList();
        list.add(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void buildLegacyRadioHeroList(EditorialElement heroRadioList, int index, InterfaceC11585S0 viewCtrl) {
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
        float integer = !radioEpoxyController.mCtx.getResources().getBoolean(R.bool.is_tablet) ? 1.0f : radioEpoxyController.mCtx.getResources().getInteger(R.integer.grid_b_column_count) / radioEpoxyController.mCtx.getResources().getInteger(R.integer.grid_b_span_count);
        C14186E c14186e = radioEpoxyController.new C14186E();
        c14186e.m14988p("element:" + heroRadioList.getId() + ":carousel");
        c14186e.m14682D(1);
        c14186e.m14685G(integer);
        c14186e.m14690L(radioEpoxyController.peek);
        c14186e.m14689K(new Carousel.C10380b(radioEpoxyController.endSpacing, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.margin_26), radioEpoxyController.endSpacing, radioEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.margin_24), radioEpoxyController.itemSpacing));
        c14186e.m14683E(heroRadioList.getId());
        C10152c registry = radioEpoxyController.mEpoxyVisRegistry;
        C19981l.m26525g(registry, "registry");
        C10151b c10151b = new C10151b(registry);
        c14186e.m14686H(radioEpoxyController.new C14226w(heroRadioList, index, c10151b));
        c14186e.m14687I(new C14227x(c10151b));
        c14186e.m14688J(radioEpoxyController.new C14228y(heroRadioList, index));
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity2 : entities) {
            Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
            if (relationships2 != null && (relationship2 = relationships2.get("contents")) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities2)) != null) {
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
            if (C19981l.m26521c(mediaEntity3.getKind(), "383")) {
                StationEvent currentlyPlayingShow = radioEpoxyController.mViewModel.getCurrentlyPlayingShow(radioStation.getId());
                if (currentlyPlayingShow != null) {
                    radioStation.getTitle();
                    currentlyPlayingShow.getTitle();
                    simpleDateFormat.format(currentlyPlayingShow.getStartTime());
                    simpleDateFormat.format(currentlyPlayingShow.getEndTime());
                    radioEpoxyController.determineNextUpdateTime(currentlyPlayingShow);
                    EditorialVideo.Flavor flavor = EditorialVideo.Flavor.MEDIUM_16x9;
                    EditorialVideo editorialVideo = currentlyPlayingShow.getEditorialVideo(flavor);
                    String heroImageUrl = (!C19465u0.m25821c() || editorialVideo == null) ? currentlyPlayingShow.getHeroImageUrl() : editorialVideo.getPreviewFrameImageUrl();
                    String heroArtworkBGColor = (!C19465u0.m25821c() || editorialVideo == null) ? currentlyPlayingShow.getHeroArtworkBGColor() : editorialVideo.getPreviewFrameArtworkBGColor();
                    String str = heroImageUrl;
                    RadioEpoxyController radioEpoxyController2 = radioEpoxyController;
                    C14229z c14229z = new C14229z(new C19964F(), radioEpoxyController2, mediaEntity3, radioStation, flavor);
                    String id2 = heroRadioList.getId();
                    String id3 = mediaEntity3.getId();
                    String id4 = radioStation.getId();
                    StringBuilder sbM226b = C0087m.m226b("buildLegacyRadioHeroList:", id2, ":heroLiveRadio:", id3, ":relationship:");
                    sbM226b.append(id4);
                    c14229z.m14988p(sbM226b.toString());
                    String caption = radioEpoxyController2.getCaption(radioStation, currentlyPlayingShow);
                    c14229z.m14991t();
                    c14229z.f44287y = caption;
                    String title = currentlyPlayingShow.getTitle();
                    c14229z.m14991t();
                    c14229z.f44275H = title;
                    String string = radioEpoxyController2.mCtx.getString(R.string.app_name);
                    c14229z.m14991t();
                    c14229z.f44276L = string;
                    c14229z.m14991t();
                    c14229z.f44278Q = heroArtworkBGColor;
                    c14229z.m14991t();
                    c14229z.f44277M = str;
                    String hlsVideoUrl = (!C19465u0.m25821c() || editorialVideo == null) ? null : editorialVideo.getVideo();
                    c14229z.m14991t();
                    c14229z.f44279T = hlsVideoUrl;
                    String string2 = radioEpoxyController2.mCtx.getString(R.string.radio_showcase_play_now);
                    c14229z.m14991t();
                    c14229z.f44280U = string2;
                    String subtitle = currentlyPlayingShow.getSubtitle();
                    c14229z.m14991t();
                    c14229z.f44281V = subtitle;
                    Attributes attributes = mediaEntity3.getAttributes();
                    imageUrl = attributes != null ? C19981l.m26521c(attributes.getSuppressBeatsOneLogo(), Boolean.FALSE) : false ? radioStation.getImageUrl() : null;
                    c14229z.m14991t();
                    c14229z.f44282W = imageUrl;
                    String artworkBGColor = radioStation.getArtworkBGColor();
                    c14229z.m14991t();
                    c14229z.f44283X = artworkBGColor;
                    C14182A c14182a = new C14182A(radioStation, heroRadioList, currentlyPlayingShow, radioEpoxyController2, editorialVideo, viewCtrl);
                    c14229z.m14991t();
                    c14229z.f44284k = c14182a;
                    C14183B c14183b = new C14183B(radioStation, heroRadioList, currentlyPlayingShow, radioEpoxyController2);
                    c14229z.m14991t();
                    c14229z.f44286x = c14183b;
                    C14184C c14184c = new C14184C(heroRadioList, radioStation, currentlyPlayingShow, editorialVideo, radioEpoxyController2);
                    c14229z.m14991t();
                    c14229z.f44285l = c14184c;
                    imageUrl = c14229z;
                } else {
                    radioStation.getTitle();
                    simpleDateFormat.format(new Date());
                }
                radioEpoxyController = this;
                obj = imageUrl;
            } else {
                array = array;
                C12372e1 c12372e1 = new C12372e1();
                String id5 = heroRadioList.getId();
                String id6 = mediaEntity3.getId();
                String id7 = radioStation.getId();
                StringBuilder sbM226b2 = C0087m.m226b("buildLegacyRadioHeroList:", id5, ":heroLiveRadio:", id6, ":relationship:");
                sbM226b2.append(id7);
                c12372e1.m14988p(sbM226b2.toString());
                Attributes attributes2 = mediaEntity3.getAttributes();
                String designBadge = attributes2 != null ? attributes2.getDesignBadge() : null;
                c12372e1.m14991t();
                c12372e1.f44287y = designBadge;
                Attributes attributes3 = mediaEntity3.getAttributes();
                String designTag = attributes3 != null ? attributes3.getDesignTag() : null;
                c12372e1.m14991t();
                c12372e1.f44275H = designTag;
                String artworkBGColor2 = radioStation.getArtworkBGColor();
                c12372e1.m14991t();
                c12372e1.f44278Q = artworkBGColor2;
                String imageUrl2 = radioStation.getImageUrl();
                c12372e1.m14991t();
                c12372e1.f44277M = imageUrl2;
                Attributes attributes4 = mediaEntity3.getAttributes();
                imageUrl = attributes4 != null ? C19981l.m26521c(attributes4.getSuppressBeatsOneLogo(), Boolean.FALSE) : false ? radioStation.getImageUrl() : null;
                c12372e1.m14991t();
                c12372e1.f44282W = imageUrl;
                String artworkBGColor3 = radioStation.getArtworkBGColor();
                c12372e1.m14991t();
                c12372e1.f44283X = artworkBGColor3;
                radioEpoxyController = this;
                C14185D c14185d = new C14185D(radioStation, heroRadioList, mediaEntity3, radioEpoxyController, viewCtrl);
                c12372e1.m14991t();
                c12372e1.f44284k = c14185d;
                obj = c12372e1;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
            i10++;
            array = array;
        }
        c14186e.m14684F(arrayList2);
        radioEpoxyController.add(c14186e);
    }

    private final void buildLinksList(EditorialElement element, InterfaceC11585S0 viewCtrl) {
        addSectionHeader(element, viewCtrl);
        Link[] links = element.getLinks();
        if (links != null) {
            int length = links.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                Link link = links[i10];
                C10597V c10597v = new C10597V();
                c10597v.m14988p("divider:link:" + link.getUrl());
                c10597v.m15216O(this.mCtx.getResources().getDimension(R.dimen.endMargin));
                c10597v.m15215N(0.0f);
                this.add(c10597v);
                C14180r0 c14180r0 = new C14180r0();
                c14180r0.m14988p("element:" + element.getId() + ":link:" + link.getUrl());
                String label = link.getLabel();
                c14180r0.m14991t();
                c14180r0.f49283x = label;
                RadioEpoxyController radioEpoxyController = this;
                EditorialElement editorialElement = element;
                InterfaceC11585S0 interfaceC11585S0 = viewCtrl;
                C14187F c14187f = new C14187F(link, editorialElement, radioEpoxyController, interfaceC11585S0, i11);
                c14180r0.m14991t();
                c14180r0.f49281k = c14187f;
                C14188G c14188g = new C14188G(link, editorialElement, radioEpoxyController);
                c14180r0.m14991t();
                c14180r0.f49282l = c14188g;
                radioEpoxyController.add(c14180r0);
                i10++;
                element = editorialElement;
                this = radioEpoxyController;
                viewCtrl = interfaceC11585S0;
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$10(RadioEpoxyController radioEpoxyController, C15655x0 c15655x0, AbstractC10432l.a aVar, int i10) {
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
    public static final void buildModels$lambda$11$lambda$5(boolean z10, C15655x0 c15655x0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
        if (abstractC22183S8 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = abstractC22183S8.f72796X;
        headerPageCListenNowContainer.setTag(R.id.original_height, Integer.valueOf(headerPageCListenNowContainer.getHeight()));
        C19981l.m26524f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
        ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = C15557f1.m19400d(abstractC22183S8.f31017d.getContext());
        headerPageCListenNowContainer.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9(boolean z10, C15655x0 c15655x0, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
        if (abstractC22183S8 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = abstractC22183S8.f72796X;
        Object tag = headerPageCListenNowContainer.getTag(R.id.original_height);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            C19981l.m26524f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
            ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            headerPageCListenNowContainer.setLayoutParams(layoutParams);
        }
    }

    private final void buildStandardSwoosh(EditorialElement element, MediaEntity[] contentsOverride, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl) {
        MediaEntity[] entities;
        C15603v1 c15603v1;
        Relationship relationship;
        C3931c.b bVarAddSectionHeader = addSectionHeader(element, viewCtrl);
        if (contentsOverride == null) {
            Map<String, Relationship> relationships = element.getRelationships();
            entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        } else {
            entities = contentsOverride;
        }
        if (entities != null) {
            C14197P c14197p = new C14197P();
            c14197p.m14988p("element:" + element.getId() + ":carousel");
            c14197p.m14685G((float) this.STANDARD_SWOOSH_ITEMS_ON_SCREEN);
            c14197p.m14690L(this.peek);
            c14197p.m14689K(new Carousel.C10380b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
            c14197p.m14683E(element.getId());
            C10152c registry = this.mEpoxyVisRegistry;
            C19981l.m26525g(registry, "registry");
            C10151b c10151b = new C10151b(registry);
            c14197p.m14686H(new C14191J(element, index, bVarAddSectionHeader, c10151b));
            c14197p.m14687I(new C14192K(c10151b));
            c14197p.m14688J(new C14193L(element, index, bVarAddSectionHeader));
            element.getId();
            element.getTitle();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (int length = entities.length; i10 < length; length = length) {
                MediaEntity mediaEntity = entities[i10];
                List<C8544u<String, String, String>> listM10232b = this.mSocialBadging.m10232b(mediaEntity, badgingMap);
                if (mediaEntity.getAttributes() != null) {
                    c15603v1 = new C15603v1();
                    c15603v1.m14988p("element:" + element.getId() + ":relationship:" + mediaEntity.getId());
                    String artworkBGColor = mediaEntity.getArtworkBGColor();
                    c15603v1.m14991t();
                    c15603v1.f52893H = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                    c15603v1.m14991t();
                    c15603v1.f52899V = numValueOf;
                    EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                    c15603v1.m14991t();
                    c15603v1.f52895M = enumC12444i0;
                    String imageUrl = mediaEntity.getImageUrl();
                    c15603v1.m14991t();
                    c15603v1.f52911y = imageUrl;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    c15603v1.m14991t();
                    c15603v1.f52900W = imageAspectRatio;
                    Integer numValueOf2 = Integer.valueOf(this.mBindingComp.mo16509b(mediaEntity.toCollectionItemView(null, false)));
                    c15603v1.m14991t();
                    c15603v1.f52894L = numValueOf2;
                    String title = mediaEntity.getTitle();
                    c15603v1.m14991t();
                    c15603v1.f52896Q = title;
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    c15603v1.m14991t();
                    c15603v1.f52902Y = zIsExplicit;
                    String subtitle = mediaEntity.getSubtitle();
                    c15603v1.m14991t();
                    c15603v1.f52897T = subtitle;
                    c15603v1.m14991t();
                    c15603v1.f52901X = listM10232b;
                    C14194M c14194m = new C14194M(mediaEntity, element, this, viewCtrl);
                    c15603v1.m14991t();
                    c15603v1.f52908k = c14194m;
                    C14195N c14195n = new C14195N();
                    c15603v1.m14991t();
                    c15603v1.f52909l = c14195n;
                    C14196O c14196o = new C14196O(element, mediaEntity, this);
                    c15603v1.m14991t();
                    c15603v1.f52910x = c14196o;
                } else {
                    mediaEntity.getTitle();
                    c15603v1 = null;
                }
                if (c15603v1 != null) {
                    arrayList.add(c15603v1);
                }
                i10++;
            }
            c14197p.m14684F(arrayList);
            add(c14197p);
        }
    }

    public static /* synthetic */ void buildStandardSwoosh$default(RadioEpoxyController radioEpoxyController, EditorialElement editorialElement, MediaEntity[] mediaEntityArr, Map map, int i10, InterfaceC11585S0 interfaceC11585S0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            mediaEntityArr = null;
        }
        radioEpoxyController.buildStandardSwoosh(editorialElement, mediaEntityArr, map, i10, interfaceC11585S0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanupVideoForStation(ViewDataBinding viewBinding, ComponentRenderEvent compEvent) {
        TextureView textureView;
        if (viewBinding instanceof AbstractC22465ia) {
            textureView = ((AbstractC22465ia) viewBinding).f74332l0;
        } else {
            textureView = viewBinding instanceof AbstractC22052Kc ? ((AbstractC22052Kc) viewBinding).f72075h0 : null;
        }
        if (textureView != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
            TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
            if (textureViewSurfaceTextureListenerC7945d != null) {
                textureViewSurfaceTextureListenerC7945d.m10406e();
                textureView.setSurfaceTextureListener(null);
                if (compEvent != null) {
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    compEvent.collectData();
                    C13335f.m16940f().m6046d(compEvent);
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

    private final InterfaceC10411b0<C15661z0, AbstractC10432l.a> createGalileoStationModelBoundListener(final MediaEntity station, final MediaEntity galileoRadioList, final InterfaceC11585S0 viewCtrl, final String cardHeading, final String cardDescription, final boolean isMotionAvailable) {
        return new InterfaceC10411b0() { // from class: com.apple.android.music.radio2.h
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                RadioEpoxyController radioEpoxyController = this;
                InterfaceC11585S0 interfaceC11585S0 = viewCtrl;
                RadioEpoxyController.createGalileoStationModelBoundListener$lambda$66(station, galileoRadioList, cardHeading, cardDescription, isMotionAvailable, radioEpoxyController, interfaceC11585S0, (C15661z0) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createGalileoStationModelBoundListener$lambda$66(final MediaEntity mediaEntity, MediaEntity mediaEntity2, String str, String str2, boolean z10, final RadioEpoxyController radioEpoxyController, final InterfaceC11585S0 interfaceC11585S0, C15661z0 c15661z0, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22268X8 abstractC22268X8 = viewDataBinding instanceof AbstractC22268X8 ? (AbstractC22268X8) viewDataBinding : null;
        if (abstractC22268X8 != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.m17670x7fbf7c41(interfaceC11585S0, mediaEntity, i10, view);
                }
            };
            MaterialCardView materialCardView = abstractC22268X8.f73249Y;
            materialCardView.setOnClickListener(onClickListener);
            materialCardView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return RadioEpoxyController.m17671x7fbf7c42(radioEpoxyController, mediaEntity, interfaceC11585S0, i10, view);
                }
            });
            C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22268X8.f31017d, i10, "PowerSwooshItem", mediaEntity2.getId(), null, 96);
            bVarM16932c.f13410j = str;
            bVarM16932c.f13411k = str2;
            bVarM16932c.f13412l = z10;
            C3932d c3932d = radioEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6038k(bVarM16932c.m6022a(), mediaEntity2.getId());
            }
            abstractC22268X8.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$63 */
    public static final void m17670x7fbf7c41(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, View view) {
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
        view.setTag(R.id.metrics_action_detail, new Pair("actionSubType", "navigate"));
        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$64 */
    public static final boolean m17671x7fbf7c42(RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, InterfaceC11585S0 interfaceC11585S0, int i10, View view) {
        Bundle bundleCreateGalileoStationLongClickExtras = radioEpoxyController.createGalileoStationLongClickExtras(mediaEntity);
        C19981l.m26522d(view);
        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundleCreateGalileoStationLongClickExtras);
    }

    private final InterfaceC10411b0<C10549C0, AbstractC10432l.a> createMultiplyStationModelBoundListener(final StationEvent show, final MediaEntity station, final MediaEntity multiplyLiveRadio, final MediaEntity multiplyRadioList, final InterfaceC11585S0 viewCtrl, final String cardHeading, final String cardDescription, final boolean isMotionAvailable) {
        return new InterfaceC10411b0() { // from class: com.apple.android.music.radio2.k
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                RadioEpoxyController radioEpoxyController = this;
                MediaEntity mediaEntity = multiplyLiveRadio;
                StationEvent stationEvent = show;
                RadioEpoxyController.createMultiplyStationModelBoundListener$lambda$62(station, multiplyRadioList, cardHeading, cardDescription, isMotionAvailable, radioEpoxyController, viewCtrl, mediaEntity, stationEvent, (C10549C0) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMultiplyStationModelBoundListener$lambda$62(final MediaEntity mediaEntity, MediaEntity mediaEntity2, String str, String str2, boolean z10, final RadioEpoxyController radioEpoxyController, final InterfaceC11585S0 interfaceC11585S0, final MediaEntity mediaEntity3, final StationEvent stationEvent, C10549C0 c10549c0, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22465ia abstractC22465ia = viewDataBinding instanceof AbstractC22465ia ? (AbstractC22465ia) viewDataBinding : null;
        if (abstractC22465ia != null) {
            abstractC22465ia.f74319Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.m17672x4a8a2980(interfaceC11585S0, mediaEntity3, i10, mediaEntity, radioEpoxyController, view);
                }
            });
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.radio2.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.m17673x4a8a2982(stationEvent, interfaceC11585S0, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = abstractC22465ia.f74330j0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.radio2.f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return RadioEpoxyController.m17674x4a8a2983(radioEpoxyController, mediaEntity, interfaceC11585S0, i10, view);
                }
            });
            abstractC22465ia.f74327g0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.radio2.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RadioEpoxyController.m17675x4a8a2999(interfaceC11585S0, mediaEntity, i10, view);
                }
            });
            C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22465ia.f31017d, i10, "PowerSwooshItem", mediaEntity2.getId(), null, 96);
            bVarM16932c.f13410j = str;
            bVarM16932c.f13411k = str2;
            bVarM16932c.f13412l = z10;
            C3932d c3932d = radioEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6038k(bVarM16932c.m6022a(), mediaEntity2.getId());
            }
            abstractC22465ia.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$56 */
    public static final void m17672x4a8a2980(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, MediaEntity mediaEntity2, RadioEpoxyController radioEpoxyController, View view) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_CONTENT_ITEM", mediaEntity2.toCollectionItemView(null, false));
        bundle.putSerializable("key_multiply_radio_upcoming_shows", radioEpoxyController.mViewModel.getUpcomingShows(mediaEntity2.getId()));
        C19981l.m26522d(view);
        interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$58 */
    public static final void m17673x4a8a2982(StationEvent stationEvent, InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, View view) {
        Curator curator;
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.card);
        view.setTag(R.id.metrics_action_detail, new Pair("actionSubType", "navigate"));
        if (stationEvent != null && (curator = stationEvent.getCurator()) != null) {
            C11950t0 c11950t0 = interfaceC11585S0 instanceof C11950t0 ? (C11950t0) interfaceC11585S0 : null;
            if (c11950t0 != null) {
                c11950t0.f42966X = true;
            }
            interfaceC11585S0.mo2719j(curator, view, i10, null);
        }
        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$59 */
    public static final boolean m17674x4a8a2983(RadioEpoxyController radioEpoxyController, MediaEntity mediaEntity, InterfaceC11585S0 interfaceC11585S0, int i10, View view) {
        Bundle bundleCreateGalileoStationLongClickExtras = radioEpoxyController.createGalileoStationLongClickExtras(mediaEntity);
        C19981l.m26522d(view);
        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundleCreateGalileoStationLongClickExtras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$60 */
    public static final void m17675x4a8a2999(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, View view) {
        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.button);
        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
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
        return (show.getStartTime() == null || show.getEndTime() == null) ? "" : C0002c.m10d(C0002c.m10d(station.getTitle(), " · "), C15506L0.m19369d(show.getStartTime(), show.getEndTime(), C19981l.m26521c(Locale.getDefault(), Locale.US), C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC11585S0 getViewController(Context ctx, MediaEntity parent) {
        C11950t0 c11950t0 = new C11950t0(ctx, null);
        c11950t0.f42965W = parent;
        return c11950t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEditorialElementImpression(EditorialElement element, int index, C3931c.b seeAllImpression) {
        C3932d c3932d;
        C3931c.b bVarM16932c = C13332c.m16932c(element, null, index, "shelf", null, null, 112);
        C3932d c3932d2 = this.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6038k(bVarM16932c.m6022a(), null);
        }
        if (seeAllImpression == null || (c3932d = this.impressionLogger) == null) {
            return;
        }
        c3932d.m6038k(seeAllImpression.m6022a(), element.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean modelNeedsVideoPreparation(AbstractC10469w<?> currentModel, AbstractC10469w<?> previouslyBoundModel, ViewDataBinding binding) {
        String str;
        String str2;
        String str3;
        TextureView textureView;
        if ((currentModel instanceof C10549C0) && (previouslyBoundModel instanceof C10549C0) && (binding instanceof AbstractC22465ia)) {
            str = ((C10549C0) currentModel).f38512L;
            String str4 = ((C10549C0) previouslyBoundModel).f38512L;
            textureView = ((AbstractC22465ia) binding).f74332l0;
            str3 = str4;
            str2 = null;
        } else if ((currentModel instanceof C12372e1) && (previouslyBoundModel instanceof C12372e1) && (binding instanceof AbstractC22052Kc)) {
            C12372e1 c12372e1 = (C12372e1) currentModel;
            String str5 = c12372e1.f44279T;
            String str6 = ((C12372e1) previouslyBoundModel).f44279T;
            textureView = ((AbstractC22052Kc) binding).f72075h0;
            str2 = c12372e1.f44275H;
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
        if (!(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
            if (textureView != null) {
                textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14200S(surfaceTextureListener, str2, str, this));
            }
            return true;
        }
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
        if (C19981l.m26521c(str, textureViewSurfaceTextureListenerC7945d.f27156a)) {
            textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14199R(str2, str, this));
            return false;
        }
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            textureViewSurfaceTextureListenerC7945d.onSurfaceTextureDestroyed(surfaceTexture);
        }
        cleanupVideoForStation(binding, textureViewSurfaceTextureListenerC7945d.f27158c);
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(textureView, new RunnableC14201T(textureView, str2, str, this));
        return true;
    }

    private final void multiplyRadioShowcaseParamBasicTypes(InterfaceC10405X interfaceC10405X, InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l2, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l3, InterfaceC21238q<? super AbstractC10469w<?>, ? super AbstractC10432l.a, ? super AbstractC10469w<?>, Unit> interfaceC21238q) {
        C14202U c14202u = new C14202U(interfaceC21233l2, interfaceC21233l3, interfaceC21238q);
        interfaceC21233l.invoke(c14202u);
        interfaceC10405X.add(c14202u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentRenderEvent prepareVideoForStation(ViewDataBinding viewBinding, MediaEntity multiplyLiveRadio, MediaEntity station, EditorialVideo.Flavor videoFlavor, boolean doCenterCrop, String eventLocationType) {
        TextureView textureView;
        Integer numValueOf;
        String str;
        String str2;
        if (!(viewBinding instanceof AbstractC22465ia)) {
            if (viewBinding instanceof AbstractC22052Kc) {
                AbstractC22052Kc abstractC22052Kc = (AbstractC22052Kc) viewBinding;
                str2 = abstractC22052Kc.f72081n0;
                numValueOf = Integer.valueOf(R.dimen.default_showcase_aspect_ratio);
                textureView = abstractC22052Kc.f72075h0;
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
                Unit unit = Unit.f64582a;
                C15566i1.m19450r(textureView, aspectRatio, typedValue.getFloat());
            }
            ComponentRenderEvent componentRenderEvent = new ComponentRenderEvent(multiplyLiveRadio.getId(), eventLocationType);
            componentRenderEvent.setComponentPlaceholderAppearTime(System.currentTimeMillis());
            TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = new TextureViewSurfaceTextureListenerC7945d(str, this.mMotionMgrRegistry, componentRenderEvent, station.getTitle(), 48);
            C0732b c0732b = new C0732b(textureViewSurfaceTextureListenerC7945d, 5);
            if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                c0732b.invoke(textureView);
            } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
                textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14203V(textureView, textureViewSurfaceTextureListenerC7945d, c0732b));
            } else if (textureView.getSurfaceTextureListener() == textureViewSurfaceTextureListenerC7945d) {
                c0732b.invoke(textureView);
            }
            textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC7945d);
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                textureViewSurfaceTextureListenerC7945d.m10405d(surfaceTexture);
            }
            return componentRenderEvent;
        }
        AbstractC22465ia abstractC22465ia = (AbstractC22465ia) viewBinding;
        str2 = abstractC22465ia.f74337q0;
        numValueOf = Integer.valueOf(R.dimen.multiply_showcase_aspect_ratio);
        textureView = abstractC22465ia.f74332l0;
        str = str2;
        if (str != null) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareVideoForStation$lambda$46(TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d, View view) {
        C19981l.m26525g(view, "<this>");
        textureViewSurfaceTextureListenerC7945d.m10407f(view.getWidth(), view.getHeight());
        return Unit.f64582a;
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends EditorialElement> list, MediaEntity[] mediaEntityArr, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map, C12174w0 c12174w0) {
        buildModels2(list, mediaEntityArr, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map, c12174w0);
    }

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mParentVisibilityTracker.mo14697c(recyclerView);
        this.mParentVisibilityTracker.mo14696a(recyclerView);
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
        } else {
            this.mImpressionRecyclerViews.add(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mParentVisibilityTracker.mo14697c(recyclerView);
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
        } else {
            this.mImpressionRecyclerViews.remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onExceptionSwallowed(RuntimeException exception) {
        C19981l.m26525g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.mo10403c();
    }

    public final void restartMotion() {
        this.mEpoxyVisRegistry.m14698a();
    }

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
        Iterator<RecyclerView> it = this.mImpressionRecyclerViews.iterator();
        while (it.hasNext()) {
            if (c3932d != null) {
                c3932d.m6028a(it.next());
            }
            it.remove();
        }
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(List<? extends EditorialElement> data, MediaEntity[] radioRecents, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, C12174w0 banner) {
        RadioEpoxyController radioEpoxyController;
        MediaEntity[] mediaEntityArr;
        Map<String, ? extends List<C15588t0<String, SocialProfile>>> map;
        String str;
        C4755n.f15926a.getClass();
        BaseCollectionItemView baseCollectionItemViewM7038e = C4755n.a.m7038e(banner);
        int i10 = 0;
        if (baseCollectionItemViewM7038e != null) {
            if (banner == null || banner.getItemCount() <= 0 || banner.mo7344f(0) != 1112) {
                C12561j0 c12561j0 = new C12561j0();
                c12561j0.m14988p("banner");
                c12561j0.m14991t();
                c12561j0.f44811l = baseCollectionItemViewM7038e;
                C14190I c14190i = new C14190I(baseCollectionItemViewM7038e);
                c12561j0.m14991t();
                c12561j0.f44810k = c14190i;
                add(c12561j0);
            } else {
                C13439o1 c13439o1 = new C13439o1();
                c13439o1.m14988p("upsell-banner");
                c13439o1.m14991t();
                c13439o1.f46930l = baseCollectionItemViewM7038e;
                C14189H c14189h = new C14189H();
                c13439o1.m14991t();
                c13439o1.f46929k = c14189h;
                add(c13439o1);
            }
        }
        final boolean z10 = this.mCtx.getResources().getBoolean(R.bool.is_tablet);
        C15655x0 c15655x0 = new C15655x0();
        c15655x0.m14988p("header");
        String string = !z10 ? this.mCtx.getString(R.string.radio) : null;
        c15655x0.m14991t();
        c15655x0.f53076y = string;
        InterfaceC10411b0<C15655x0, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.radio2.i
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i11) {
                RadioEpoxyController.buildModels$lambda$11$lambda$5(z10, (C15655x0) abstractC10469w, (AbstractC10432l.a) obj, i11);
            }
        };
        c15655x0.m14991t();
        c15655x0.f53073k = interfaceC10411b0;
        InterfaceC10423g0<C15655x0, AbstractC10432l.a> interfaceC10423g0 = new InterfaceC10423g0() { // from class: com.apple.android.music.radio2.j
            @Override // com.airbnb.epoxy.InterfaceC10423g0
            /* JADX INFO: renamed from: d */
            public final void mo220d(AbstractC10469w abstractC10469w, Object obj) {
                RadioEpoxyController.buildModels$lambda$11$lambda$9(z10, (C15655x0) abstractC10469w, (AbstractC10432l.a) obj);
            }
        };
        c15655x0.m14991t();
        c15655x0.f53074l = interfaceC10423g0;
        C1602w c1602w = new C1602w(this, 7);
        c15655x0.m14991t();
        c15655x0.f53075x = c1602w;
        add(c15655x0);
        if (!z10) {
            addDivider("header-divider");
        }
        if (data == null) {
            return;
        }
        Iterator<T> it = data.iterator();
        while (true) {
            int i11 = i10;
            if (!it.hasNext()) {
                return;
            }
            Object next = it.next();
            i10 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            EditorialElement editorialElement = (EditorialElement) next;
            String kind = editorialElement.getKind();
            Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
            InterfaceC11585S0 viewController = this.getViewController(this.mCtx, editorialElement);
            if (numValueOf != null && numValueOf.intValue() == 316) {
                this.buildLegacyRadioHeroList(editorialElement, i11, viewController);
                str = "EditorialHero";
            } else {
                if (numValueOf != null && numValueOf.intValue() == 488) {
                    this.buildGalileoRadioStations(editorialElement, badgingMap, i11, viewController);
                    str = "PowerSwooshItem";
                } else if (numValueOf == null || numValueOf.intValue() != 332) {
                    radioEpoxyController = this;
                    mediaEntityArr = radioRecents;
                    map = badgingMap;
                    if (numValueOf != null && numValueOf.intValue() == 326) {
                        String displayStyle = editorialElement.getDisplayStyle();
                        if (C19981l.m26521c(displayStyle, EditorialElement.DisplayStyle.COMPACT)) {
                            buildStandardSwoosh$default(radioEpoxyController, editorialElement, null, map, i11, viewController, 2, null);
                        } else if (C19981l.m26521c(displayStyle, EditorialElement.DisplayStyle.EXPANDED)) {
                            radioEpoxyController.buildExpandedSwoosh(editorialElement, map, i11, viewController);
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
                    radioEpoxyController.buildStandardSwoosh(editorialElement, mediaEntityArr2, map, i11, viewController);
                    mediaEntityArr = mediaEntityArr2;
                    str = "ShelfItem";
                }
                viewController.mo2717a(str);
                viewController.mo15845p(C13332c.m16933d(editorialElement, i11));
                radioRecents = mediaEntityArr;
                this = radioEpoxyController;
                badgingMap = map;
            }
            radioEpoxyController = this;
            mediaEntityArr = radioRecents;
            map = badgingMap;
            viewController.mo2717a(str);
            viewController.mo15845p(C13332c.m16933d(editorialElement, i11));
            radioRecents = mediaEntityArr;
            this = radioEpoxyController;
            badgingMap = map;
        }
    }
}

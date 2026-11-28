package com.apple.android.music.collection.mediaapi.controller;

import G4.C1138f;
import Gj.w;
import M9.p;
import O4.Q;
import X8.D;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.L;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.C3240q;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.M;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.c0;
import com.airbnb.epoxy.h0;
import com.airbnb.epoxy.q0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C1;
import com.apple.android.music.C3608i1;
import com.apple.android.music.C3843p;
import com.apple.android.music.C4034q;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.F0;
import com.apple.android.music.I1;
import com.apple.android.music.J;
import com.apple.android.music.K;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.DialogInterfaceOnClickListenerC3489s;
import com.apple.android.music.common.DialogInterfaceOnClickListenerC3491t;
import com.apple.android.music.common.DialogInterfaceOnClickListenerC3493u;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.N;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.C3427s;
import com.apple.android.music.common.actionsheet.a0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.Work;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.o1;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.L0;
import com.apple.android.music.profiles.C4013e;
import com.apple.android.music.profiles.V;
import com.apple.android.music.utils.F;
import com.apple.android.music.v1;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.flexbox.FlexboxLayout;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p020ai.InterfaceC2824d;
import p020ai.t;
import p042bi.v;
import p042bi.x;
import p202ja.C5143u0;
import p297o7.A;
import p297o7.C5604n;
import p297o7.E;
import p297o7.ViewOnClickListenerC5602l;
import p297o7.ViewOnClickListenerC5603m;
import p297o7.ViewOnClickListenerC5605o;
import p297o7.r;
import p337q7.a;
import p337q7.c;
import p338q8.AbstractC5848cf;
import p338q8.AbstractC6016me;
import p338q8.AbstractC6019n0;
import p338q8.AbstractC6020n1;
import p338q8.AbstractC6120t0;
import p338q8.J3;
import p338q8.M1;
import p338q8.M3;
import p338q8.Me;
import p338q8.O3;
import p338q8.X2;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002¨\u0001\b\u0007\u0018\u0000 Å\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u00020\u0005:\u0002Æ\u0001B=\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u001a\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0016J#\u0010+\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b+\u0010,J/\u00105\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J%\u00109\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00108\u001a\u00020\u0004¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020)¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bA\u0010@J!\u0010B\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bB\u0010@J!\u0010C\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bC\u0010@J!\u0010D\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bD\u0010@J\u0015\u0010F\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u0002¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0014¢\u0006\u0004\bH\u0010\u0016J\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00142\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010I\u001a\u00020)H\u0002¢\u0006\u0004\bT\u0010UJ+\u0010Z\u001a\u00020\u00142\u0006\u0010W\u001a\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bZ\u0010[J'\u0010\\\u001a\u00020\u0014*\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\\\u0010[J3\u0010b\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0012\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040`0_H\u0002¢\u0006\u0004\bb\u0010cJ-\u0010g\u001a\u0004\u0018\u00010\u00042\u0006\u0010^\u001a\u00020]2\b\u0010d\u001a\u0004\u0018\u00010\u00042\b\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bi\u0010GJ'\u0010k\u001a\u00020!2\u0006\u0010I\u001a\u00020\u00022\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010`H\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020m2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\bp\u0010=J\u0019\u0010q\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\bq\u0010=J\u0019\u0010s\u001a\u00020\u00142\b\u0010r\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bs\u0010SJ\u0019\u0010t\u001a\u00020\u00142\b\u0010r\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bt\u0010SJ\u0017\u0010v\u001a\u00020!2\u0006\u0010u\u001a\u00020)H\u0002¢\u0006\u0004\bv\u0010wJ'\u0010}\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u00042\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b}\u0010~J!\u0010\u007f\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0002¢\u0006\u0004\b\u007f\u0010@J\u0012\u0010\u0080\u0001\u001a\u000203H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u0002032\u0006\u0010x\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010>\u001a\u00020!H\u0002¢\u0006\u0005\b\u0084\u0001\u0010$J\u0011\u0010\u0085\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0016JB\u0010\u008a\u0001\u001a\u00020!2\u0007\u0010\u0086\u0001\u001a\u00020)2\u001c\u0010\u0088\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0003\u0018\u00010\u0087\u00012\u0007\u0010\u0089\u0001\u001a\u00020!H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008c\u0001R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\t\u0010\u008d\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0091\u0001R\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001e\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u000e\n\u0005\b\"\u0010\u0095\u0001\u0012\u0005\b\u0096\u0001\u0010\u0016R\u0017\u0010\u0097\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u0017\u0010\u0098\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R$\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R&\u0010¤\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u009d\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R!\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040`0_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010§\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R(\u0010I\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bI\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0005\bµ\u0001\u0010GR\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0017\u0010¸\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010\u0095\u0001R\u0017\u0010¹\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u0095\u0001R\u0017\u0010º\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0095\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010¿\u0001\u001a\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u0081\u0001R\u0017\u0010Â\u0001\u001a\u00020!8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010½\u0001¨\u0006É\u0001²\u0006\u000e\u0010È\u0001\u001a\u00030Ç\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/Album;", "", "", "LHa/a;", "Le/i;", "context", "Lo7/A;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "albumPresenter", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V", "", "pauseMotion", "()V", "restartMotion", "data", "data2", "buildModels", "(Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Set;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "launchMode", "setLaunchMode", "(I)V", "bannerTitle", "setUpsellBannerTitle", "(Ljava/lang/String;)V", "clearCachedHeader", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "albumCollection", "onActionButtonClicked", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V", "Landroidx/fragment/app/t;", "activity", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "LF9/a;", "filter", "", "libraryMode", "showActionSheet", "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V", "Landroid/content/Context;", "shareTitle", "shareItem", "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V", "track", "constructTrackItemId", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "position", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "autoPlayAlbum", "automaticPlay", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "clear", Relationship.ALBUM_RELATIONSHIP_KEY, "Lcom/airbnb/epoxy/l;", "buildHeaderModelInternal", "(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;", "Lq8/n1;", "buttonGroup", "setupPlaybackButtonListeners", "(Lq8/n1;)V", "Landroid/view/ViewGroup;", "clearPlaybackButtonListeners", "(Landroid/view/ViewGroup;)V", "handleAlbumActionButtonClick", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/view/TextureView;", "motionView", "videoAssetUrl", "albumName", "startCatalogHeaderMotionIfNeeded", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "createAndAssignMotionManager", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkTokenFlavor", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrls", "populateNonUberArtwork", "(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V", "libraryArtworkToken", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "getMotionAssetUrl", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;", "buildModelsInternal", "albumTracks", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getDurationInMillis", "(Lcom/apple/android/music/mediaapi/models/Album;)J", "getItemTitle", "getTrackSubTitle", "container", "setAudioBadgingListeners", "clearAudioBadgingListeners", "entity", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "view", "Lm7/j;", TtmlNode.TAG_STYLE, "addExtraSection", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lm7/j;)V", "onSwipeItem", "isMediaLibraryReady", "()Z", "isDirectlyRelatedContentSection", "(Ljava/lang/String;)Z", "putBackSwipedItem", "postError", "mediaEntity", "", "idsToIndex", "defaultIndex", "getMediaEntityIndex", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I", "Le/i;", "Lo7/A;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "getAlbumPresenter", "()Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroid/os/Bundle;", "staticUpsellBannerTitle", "Ljava/lang/String;", "I", "getLaunchMode$annotations", "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT", "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT", "Lo7/E;", "albumPageViewController", "Lo7/E;", "", "Ljava/util/Map;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "mDuplicateIds", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "com/apple/android/music/collection/mediaapi/controller/AlbumPageController$n", "mModelBuildLstnr", "Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageData", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageData", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageData", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Lcom/apple/android/music/mediaapi/models/Album;", "getAlbum", "()Lcom/apple/android/music/mediaapi/models/Album;", "setAlbum", "cachedHeader", "Lcom/airbnb/epoxy/l;", "endSpacing", "itemSpacing", "peek", "Lm7/f;", "getColorScheme", "()Lm7/f;", "colorScheme", "isDarkArtwork", "getArtworkBGColor", "()I", "artworkBGColor", "getArtworkColorScheme", "artworkColorScheme", "Companion", "b", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumPageController extends Typed2EpoxyController<Album, Set<? extends String>> implements Ha.a {
    public static final int $stable = 8;
    public static final String HEADER_KEY = "Header";
    private static final String TAG = "AlbumPageController";
    private final int PROFILE_SWOOSH_ITEMS_COLUMN_COUNT;
    private final int STANDARD_SWOOSH_ITEMS_COLUMN_COUNT;
    private Album album;
    private final E albumPageViewController;
    private final b albumPresenter;
    private final Bundle arguments;
    private AbstractC3235l cachedHeader;
    private A callbacks;
    private final p089e.i context;
    private MediaEntity currentlyPreviewingSuggestedItem;
    private final int endSpacing;
    private final FloatingElementsViewModel floatingElementsViewModel;
    private final Map<String, Integer> idsToIndex;
    private final int itemSpacing;
    private int launchMode;
    private final MutableLiveData<String[]> liveImageUrls;
    private final Map<String, Integer> mDuplicateIds;
    private n mModelBuildLstnr;
    private final Y7.b mMotionMgrRegistry;
    private final M mVisibilityTracker;
    private MediaApiResponse pageData;
    private final int peek;
    private String staticUpsellBannerTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C f38438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AlbumPageController f38439b;

        public a(C c10, AlbumPageController albumPageController) {
            this.f38438a = c10;
            this.f38439b = albumPageController;
        }

        @L(AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f38439b.pauseMotion();
        }

        @L(AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = AlbumPageController.TAG;
            this.f38438a.getLifecycle().d(this);
        }

        @L(AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f38439b.restartMotion();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends K {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ Album f38441f0;

        public c(Album album) {
            this.f38441f0 = album;
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            String str;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
            if (j10 == null || (str = j10.f70242s0) == null) {
                return;
            }
            TextureView videoTexture = j10.f70239p0;
            kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
            AlbumPageController.this.createAndAssignMotionManager(videoTexture, str, this.f38441f0.getTitle());
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
            if (j10 != null) {
                TextureView textureView = j10.f70239p0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
                if (dVar != null) {
                    dVar.e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.L {

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ Album f38443i0;

        public d(Album album) {
            this.f38443i0 = album;
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            String str;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
            if (m10 == null || (str = m10.f70503s0) == null) {
                return;
            }
            TextureView motionView = m10.f70497m0;
            kotlin.jvm.internal.l.f(motionView, "motionView");
            AlbumPageController.this.createAndAssignMotionManager(motionView, str, this.f38443i0.getTitle());
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
            if (m10 != null) {
                TextureView textureView = m10.f70497m0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
                if (dVar != null) {
                    dVar.e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements h0<com.apple.android.music.L, AbstractC3235l.a> {
        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
            if (m10 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = m10.f70497m0.getSurfaceTextureListener();
                if (m10.f70503s0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = AlbumPageController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                if (f10 > 0.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        String unused2 = AlbumPageController.TAG;
                        dVar.b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        String unused3 = AlbumPageController.TAG;
                        dVar2.a();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements h0<K, AbstractC3235l.a> {
        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
            if (j10 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = j10.f70239p0.getSurfaceTextureListener();
                if (j10.f70242s0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = AlbumPageController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                if (f10 > 0.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        String unused2 = AlbumPageController.TAG;
                        dVar.b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        String unused3 = AlbumPageController.TAG;
                        dVar2.a();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38444a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p089e.i iVar) {
            super(0);
            this.f38444a = iVar;
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return this.f38444a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38445a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p089e.i iVar) {
            super(0);
            this.f38445a = iVar;
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return this.f38445a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38446a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p089e.i iVar) {
            super(0);
            this.f38446a = iVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f38446a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M3 f38447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AlbumPageController f38448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Integer f38449c;

        public j(FlexboxLayout flexboxLayout, M3 m10, AlbumPageController albumPageController, Integer num) {
            this.f38447a = m10;
            this.f38448b = albumPageController;
            this.f38449c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            M3 m10 = this.f38447a;
            int size = m10.f70484Z.getFlexLines().size();
            CustomTextView customTextView = m10.f70483Y;
            CustomTextView customTextView2 = m10.f70485a0;
            if (size != 1 || !b.c.h(this.f38448b.context, this.f38449c)) {
                customTextView2.setVisibility(8);
                customTextView.setVisibility(8);
                return;
            }
            String str = m10.f70507w0;
            if (str == null || Gj.A.Q(str)) {
                customTextView2.setVisibility(8);
                customTextView.setVisibility(8);
            } else {
                customTextView2.setVisibility(0);
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J3 f38450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AlbumPageController f38451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Integer f38452c;

        public k(FlexboxLayout flexboxLayout, J3 j10, AlbumPageController albumPageController, Integer num) {
            this.f38450a = j10;
            this.f38451b = albumPageController;
            this.f38452c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J3 j10 = this.f38450a;
            int size = j10.f70225b0.getFlexLines().size();
            CustomTextView customTextView = j10.f70224a0;
            CustomTextView customTextView2 = j10.f70226c0;
            if (size != 1 || !b.c.h(this.f38451b.context, this.f38452c)) {
                customTextView2.setVisibility(4);
                if (customTextView != null) {
                    customTextView.setVisibility(4);
                    return;
                }
                return;
            }
            String str = j10.f70246w0;
            if (str == null || Gj.A.Q(str)) {
                customTextView2.setVisibility(8);
                if (customTextView != null) {
                    customTextView.setVisibility(8);
                    return;
                }
                return;
            }
            customTextView2.setVisibility(0);
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements b0<C3608i1, AbstractC3235l.a> {
        public l() {
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
            PageRenderEvent pageRenderEventMetricsPageRenderEvent;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            O3 o10 = viewDataBinding instanceof O3 ? (O3) viewDataBinding : null;
            if (o10 != null) {
                AlbumPageController albumPageController = AlbumPageController.this;
                com.apple.android.music.collection.mediaapi.controller.a aVar3 = new com.apple.android.music.collection.mediaapi.controller.a(albumPageController);
                A a10 = albumPageController.callbacks;
                o10.g0(a10 != null ? a10.getViewLifecycleOwner() : null);
                o10.o0(aVar3);
                o10.p0(albumPageController.albumPageViewController);
                o10.f70708Z.setOnClickListener(new com.apple.android.music.settings2.fragment.E(albumPageController, 1));
                A a11 = albumPageController.callbacks;
                if (a11 == null || (gVarJ = a11.j()) == null || (pageRenderEventMetricsPageRenderEvent = gVarJ.getMetricsPageRenderEvent()) == null) {
                    return;
                }
                pageRenderEventMetricsPageRenderEvent.setPageEndTime(System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView f38454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f38455b;

        public m(TextureView textureView, Y7.d dVar) {
            this.f38454a = textureView;
            this.f38455b = dVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            TextureView textureView = this.f38454a;
            TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
            Y7.d dVar = this.f38455b;
            if (surfaceTextureListener == dVar) {
                dVar.f(view.getWidth(), view.getHeight());
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                if (surfaceTexture != null) {
                    dVar.d(surfaceTexture);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements c0 {
        public n() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            AlbumPageController.this.mDuplicateIds.clear();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements View.OnLayoutChangeListener {
        public o() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            AlbumPageController.this.restartMotion();
        }
    }

    public /* synthetic */ AlbumPageController(p089e.i iVar, A a10, b bVar, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle, C c10, int i10, C5263g c5263g) {
        this(iVar, a10, bVar, floatingElementsViewModel, (i10 & 16) != 0 ? null : bundle, c10);
    }

    private final void addExtraSection(final String key, Relationship view, p258m7.j style) {
        SpannableString spannableString;
        final Relationship relationship;
        com.airbnb.epoxy.e0 e0Var;
        Object obj;
        String subtitle;
        Integer trackCount;
        int i10 = 6;
        MediaEntity[] entities = view.getEntities();
        MediaEntity mediaEntity = entities != null ? (MediaEntity) p042bi.n.S(entities) : null;
        boolean z10 = this.albumPresenter.f38571b;
        view.getTitle();
        if (mediaEntity != null) {
            mediaEntity.getContentType();
        }
        String next = view.getNext();
        boolean z11 = next == null || Gj.A.Q(next);
        F0 f10 = new F0();
        f10.p("extra:header:" + key);
        if (z11) {
            spannableString = new SpannableString(view.getTitle());
        } else {
            t tVar = p223ka.d.f62653a;
            spannableString = ka.d.a.j(this.context, view.getTitle());
        }
        f10.O(spannableString);
        f10.N(false);
        Float fValueOf = Float.valueOf(style.f65159a);
        f10.t();
        f10.f37977Q = fValueOf;
        int i11 = style.f65161c;
        Integer numValueOf = Integer.valueOf(i11);
        f10.t();
        f10.f37980V = numValueOf;
        f10.t();
        Integer num = style.f65162d;
        f10.f37979U = num;
        Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
        f10.t();
        f10.f37978T = boolValueOf;
        if (z11) {
            relationship = view;
            e0Var = null;
        } else {
            relationship = view;
            e0Var = new com.airbnb.epoxy.e0() { // from class: o7.z
                @Override // com.airbnb.epoxy.e0
                public final void i(AbstractC3245w abstractC3245w, Object obj2, View view2, int i12) {
                    AlbumPageController.addExtraSection$lambda$109$lambda$108(this.f67055a, relationship, key, (F0) abstractC3245w, (AbstractC3235l.a) obj2, view2, i12);
                }
            };
        }
        f10.t();
        if (e0Var == null) {
            f10.f37981W = null;
        } else {
            f10.f37981W = new q0(e0Var);
        }
        add(f10);
        p054c8.a aVar = new p054c8.a();
        aVar.p("extra:carousel:" + key);
        if (mediaEntity != null) {
            if (mediaEntity.getContentType() == 6 || mediaEntity.getContentType() == 37) {
                aVar.G(this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT);
            } else {
                aVar.G(this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT);
            }
        }
        aVar.L(this.peek);
        aVar.K(new Carousel.b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
        aVar.t();
        aVar.f36609L = i11;
        if (relationship.getEntities() != null) {
            MediaEntity[] entities2 = relationship.getEntities();
            if (entities2 == null) {
                entities2 = new MediaEntity[0];
            }
            ArrayList arrayList = new ArrayList();
            for (final MediaEntity mediaEntity2 : entities2) {
                if (mediaEntity2.getAttributes() == null) {
                    obj = null;
                } else if (mediaEntity2 instanceof SocialProfile) {
                    C1 c10 = new C1();
                    c10.p(mediaEntity2.getId());
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    c10.t();
                    c10.f37932x = artworkBGColor;
                    SocialProfile socialProfile = (SocialProfile) mediaEntity2;
                    Integer numValueOf2 = Integer.valueOf(socialProfile.getContentType());
                    c10.t();
                    c10.f37927Q = numValueOf2;
                    String imageUrl = mediaEntity2.getImageUrl();
                    c10.t();
                    c10.l = imageUrl;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    c10.t();
                    c10.f37928T = imageAspectRatio;
                    EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity2);
                    c10.t();
                    c10.f37924H = enumC3607i0A;
                    String title = socialProfile.getTitle();
                    c10.t();
                    c10.f37925L = title;
                    String subtitle2 = socialProfile.getSubtitle();
                    c10.t();
                    c10.f37926M = subtitle2;
                    Boolean boolValueOf2 = Boolean.valueOf(isDarkArtwork());
                    c10.t();
                    c10.f37929U = boolValueOf2;
                    c10.t();
                    c10.f37930V = num;
                    Ea.l lVar = new Ea.l(this, 2, mediaEntity2);
                    c10.t();
                    c10.f37931k = lVar;
                    obj = c10;
                } else {
                    if (kotlin.jvm.internal.l.c(key, "other-versions")) {
                        Attributes attributes = mediaEntity2.getAttributes();
                        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
                        subtitle = this.context.getResources().getQuantityString(R.plurals.song_number, iIntValue, Integer.valueOf(iIntValue));
                    } else {
                        subtitle = mediaEntity2.getSubtitle();
                    }
                    v1 v1Var = new v1();
                    v1Var.p(mediaEntity2.getId());
                    String artworkBGColor2 = mediaEntity2.getArtworkBGColor();
                    v1Var.t();
                    v1Var.f51508H = artworkBGColor2;
                    Integer numValueOf3 = Integer.valueOf(mediaEntity2.getContentType());
                    v1Var.t();
                    v1Var.f51514V = numValueOf3;
                    String imageUrl2 = mediaEntity2.getImageUrl();
                    v1Var.t();
                    v1Var.f51525y = imageUrl2;
                    float imageAspectRatio2 = mediaEntity2.getImageAspectRatio();
                    v1Var.t();
                    v1Var.f51515W = imageAspectRatio2;
                    EnumC3607i0 enumC3607i0A2 = EnumC3607i0.a(mediaEntity2);
                    v1Var.t();
                    v1Var.f51510M = enumC3607i0A2;
                    String title2 = mediaEntity2.getTitle();
                    v1Var.t();
                    v1Var.f51511Q = title2;
                    boolean zG = b.c.g(mediaEntity2);
                    v1Var.t();
                    v1Var.f51518Z = zG;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    v1Var.t();
                    v1Var.f51517Y = zIsExplicit;
                    v1Var.t();
                    v1Var.f51512T = subtitle;
                    Boolean boolValueOf3 = Boolean.valueOf(isDarkArtwork());
                    v1Var.t();
                    v1Var.f51521c0 = boolValueOf3;
                    v1Var.t();
                    v1Var.f51522d0 = num;
                    b0<v1, AbstractC3235l.a> b0Var = new b0() { // from class: o7.g
                        @Override // com.airbnb.epoxy.b0
                        public final void onModelBound(AbstractC3245w abstractC3245w, Object obj2, int i12) {
                            AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(this.f66968a, mediaEntity2, (v1) abstractC3245w, (AbstractC3235l.a) obj2, i12);
                        }
                    };
                    v1Var.t();
                    v1Var.f51523k = b0Var;
                    H6.b bVar = new H6.b(subtitle, i10, this);
                    v1Var.t();
                    v1Var.l = bVar;
                    obj = v1Var;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            aVar.F(arrayList);
        }
        add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$109$lambda$108(AlbumPageController albumPageController, Relationship relationship, String str, F0 f10, AbstractC3235l.a aVar, View view, int i10) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.B0(relationship, view, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113(AlbumPageController albumPageController, MediaEntity mediaEntity, C1 c10, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC5848cf abstractC5848cf = viewDataBinding instanceof AbstractC5848cf ? (AbstractC5848cf) viewDataBinding : null;
        if (abstractC5848cf != null) {
            int i11 = 1;
            D d10 = new D(albumPageController, mediaEntity, i10, i11);
            ConstraintLayout constraintLayout = abstractC5848cf.f72067b0;
            constraintLayout.setOnClickListener(d10);
            constraintLayout.setOnLongClickListener(new com.apple.android.music.radio2.o(albumPageController, mediaEntity, i10, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        return e10.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(final AlbumPageController albumPageController, final MediaEntity mediaEntity, v1 v1Var, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: o7.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114(this.f66971a, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = me2.f70586c0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: o7.i
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115(this.f66976a, mediaEntity, i10, view);
                }
            });
            me2.f70587d0.setMaxLines(2);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = albumPageController.context.getResources().getInteger(R.integer.custom_match_parent);
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        return e10.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121(String str, AlbumPageController albumPageController, v1 v1Var, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            me2.f70587d0.setMaxLines(TextUtils.isEmpty(str) ? 2 : 1);
            ConstraintLayout constraintLayout = me2.f70586c0;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = albumPageController.context.getResources().getInteger(R.integer.custom_wrap_content);
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    private final AbstractC3235l buildHeaderModelInternal(final Album album) {
        String str;
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        EditorialNotes editorialNotes;
        String standard;
        Artwork artworkI;
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ2;
        EditorialNotes editorialNotes2;
        String standard2;
        String[] imageTraits;
        Boolean boolD;
        boolean zBooleanValue = false;
        if (this.albumPresenter.f38571b) {
            album.getTitle();
            album.getId();
            Objects.toString(album.getAllArtworkTokens());
            C3843p c3843p = new C3843p();
            c3843p.p("Header");
            Attributes attributes = album.getAttributes();
            String name = attributes != null ? attributes.getName() : null;
            c3843p.t();
            c3843p.f45691H = name;
            Attributes attributes2 = album.getAttributes();
            String artistName = attributes2 != null ? attributes2.getArtistName() : null;
            c3843p.t();
            c3843p.f45692L = artistName;
            String strE = this.albumPresenter.e(album, ArtworkVariantType.DEFAULT, null, true);
            if (strE != null) {
                this.liveImageUrls.postValue(new String[]{strE});
            }
            MutableLiveData<String[]> mutableLiveData = this.liveImageUrls;
            c3843p.t();
            c3843p.f45697x = mutableLiveData;
            c3843p.t();
            c3843p.f45698y = 0;
            int trackCount = getTrackCount(album, album.getTrackEntities());
            String quantityString = this.context.getResources().getQuantityString(R.plurals.song_number, trackCount, Integer.valueOf(trackCount));
            c3843p.t();
            c3843p.f45694Q = quantityString;
            A a10 = this.callbacks;
            if (a10 != null && (boolD = a10.d(album)) != null) {
                zBooleanValue = boolD.booleanValue();
            }
            c3843p.t();
            c3843p.f45693M = zBooleanValue;
            C5604n c5604n = new C5604n(strE, this, album);
            c3843p.t();
            c3843p.f45696k = c5604n;
            C1138f c1138f = new C1138f(6);
            c3843p.t();
            c3843p.l = c1138f;
            add(c3843p);
            return null;
        }
        Attributes attributes3 = album.getAttributes();
        final Integer audioTraits = attributes3 != null ? attributes3.getAudioTraits() : null;
        boolean zO = this.albumPresenter.o(album);
        album.getTitle();
        album.getId();
        if (!zO) {
            AbstractC3235l abstractC3235l = this.cachedHeader;
            if (abstractC3235l instanceof com.apple.android.music.L) {
                add(abstractC3235l);
                return abstractC3235l;
            }
            this.albumPresenter.getClass();
            EditorialVideo editorialVideoG = b.g(album, true);
            String str2 = this.staticUpsellBannerTitle;
            if (str2 != null) {
                o1 o1Var = new o1();
                o1Var.p("upsell-banner");
                o1Var.t();
                o1Var.f45681x = str2;
                Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
                o1Var.t();
                o1Var.f45682y = boolValueOf;
                C2.d dVar = new C2.d(this);
                o1Var.t();
                o1Var.f45680k = dVar;
                add(o1Var);
            }
            c cVar = new c(album);
            cVar.p("Header");
            String title = album.getTitle();
            cVar.t();
            cVar.f38032Q = title;
            boolean zG = b.c.g(album);
            cVar.t();
            cVar.f38040a0 = zG;
            Attributes attributes4 = album.getAttributes();
            String artistName2 = attributes4 != null ? attributes4.getArtistName() : null;
            cVar.t();
            cVar.f38033T = artistName2;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a().getResources().getBoolean(R.bool.isrtl);
            String strB = this.albumPresenter.b(album);
            str = strB != null ? strB : "";
            cVar.t();
            cVar.f38034U = str;
            Boolean boolValueOf2 = Boolean.valueOf(this.albumPresenter.f38571b);
            cVar.t();
            cVar.f38036W = boolValueOf2;
            Attributes attributes5 = album.getAttributes();
            if (attributes5 != null && (editorialNotes = attributes5.getEditorialNotes()) != null && (standard = editorialNotes.getStandard()) != null) {
                cVar.t();
                cVar.f38035V = standard;
            }
            ArtworkVariantType artworkVariantTypeH = this.albumPresenter.h(album);
            String motionAssetUrl = getMotionAssetUrl(artworkVariantTypeH, this.albumPresenter.f(album), editorialVideoG);
            album.toString();
            Objects.toString(artworkVariantTypeH);
            String strE2 = this.albumPresenter.e(album, ArtworkVariantType.DEFAULT, editorialVideoG, true);
            if (strE2 != null) {
                this.liveImageUrls.postValue(new String[]{strE2});
            }
            MutableLiveData<String[]> mutableLiveData2 = this.liveImageUrls;
            cVar.t();
            cVar.f38046y = mutableLiveData2;
            Integer numValueOf = Integer.valueOf(getArtworkBGColor());
            cVar.t();
            cVar.f38029H = numValueOf;
            boolean zIsDarkArtwork = isDarkArtwork();
            cVar.t();
            cVar.f38041b0 = zIsDarkArtwork;
            Integer numValueOf2 = Integer.valueOf(getColorScheme().f65150j);
            cVar.t();
            cVar.f38043d0 = numValueOf2;
            cVar.t();
            cVar.f38030L = motionAssetUrl;
            cVar.t();
            cVar.f38038Y = audioTraits;
            Integer numValueOf3 = Integer.valueOf(R.drawable.placeholder_music_default_artwork);
            cVar.t();
            cVar.f38031M = numValueOf3;
            A a11 = this.callbacks;
            C3348b actionButtonState = (a11 == null || (gVarJ = a11.j()) == null) ? null : gVarJ.getActionButtonState(album);
            cVar.t();
            cVar.f38042c0 = actionButtonState;
            b0<K, AbstractC3235l.a> b0Var = new b0() { // from class: o7.y
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41(this.f67052a, album, audioTraits, (K) abstractC3245w, (AbstractC3235l.a) obj, i10);
                }
            };
            cVar.t();
            cVar.f38044k = b0Var;
            C2.f fVar = new C2.f(this);
            cVar.t();
            cVar.l = fVar;
            f fVar2 = new f();
            cVar.t();
            cVar.f38045x = fVar2;
            add(cVar);
            return cVar;
        }
        this.albumPresenter.getClass();
        EditorialVideo editorialVideoG2 = b.g(album, false);
        ArtworkVariantType artworkVariantTypeD = this.albumPresenter.d(album);
        String strF = this.albumPresenter.f(album);
        String strE3 = this.albumPresenter.e(album, ArtworkVariantType.PORTRAIT, editorialVideoG2, false);
        album.toString();
        if (!C5143u0.c() || editorialVideoG2 == null || (artworkI = editorialVideoG2.getPreviewFrame()) == null) {
            this.albumPresenter.getClass();
            artworkI = b.i(album);
        }
        int iB = getArtworkColorScheme().b();
        byte[] bArr = kk.b.f62957a;
        String hexString = Integer.toHexString(iB);
        kotlin.jvm.internal.l.f(hexString, "toHexString(this)");
        Boolean boolValueOf3 = (artworkI == null || (imageTraits = artworkI.getImageTraits()) == null) ? null : Boolean.valueOf(p042bi.n.N(imageTraits, Artwork.ImageTrait.HAS_TITLE));
        String motionAssetUrl2 = getMotionAssetUrl(artworkVariantTypeD, strF, editorialVideoG2);
        int iL = this.albumPresenter.l(album, editorialVideoG2, artworkI, strE3, motionAssetUrl2, getArtworkColorScheme().d());
        d dVar2 = new d(album);
        dVar2.p("Header");
        p089e.i iVar = this.context;
        MutableLiveData<Integer> liveStatusBarHeight = buildHeaderModelInternal$lambda$21$lambda$9(new d0(G.f62970a.b(MainActivityViewModel.class), new h(iVar), new g(iVar), new i(iVar))).getLiveStatusBarHeight();
        dVar2.t();
        dVar2.f38056L = liveStatusBarHeight;
        String title2 = album.getTitle();
        dVar2.t();
        dVar2.f38059T = title2;
        boolean zG2 = b.c.g(album);
        dVar2.t();
        dVar2.f38070e0 = zG2;
        Attributes attributes6 = album.getAttributes();
        String artistName3 = attributes6 != null ? attributes6.getArtistName() : null;
        dVar2.t();
        dVar2.f38060U = artistName3;
        String strB2 = this.albumPresenter.b(album);
        str = strB2 != null ? strB2 : "";
        dVar2.t();
        dVar2.f38061V = str;
        Boolean boolValueOf4 = Boolean.valueOf(this.albumPresenter.f38571b);
        dVar2.t();
        dVar2.f38064Y = boolValueOf4;
        Attributes attributes7 = album.getAttributes();
        if (attributes7 != null && (editorialNotes2 = attributes7.getEditorialNotes()) != null && (standard2 = editorialNotes2.getStandard()) != null) {
            dVar2.t();
            dVar2.f38062W = standard2;
        }
        Integer numValueOf4 = Integer.valueOf(getArtworkColorScheme().b());
        dVar2.t();
        dVar2.f38068c0 = numValueOf4;
        boolean zD = getArtworkColorScheme().d();
        dVar2.t();
        dVar2.f38066a0 = zD;
        Integer numValueOf5 = Integer.valueOf(F.o(hexString));
        dVar2.t();
        dVar2.f38069d0 = numValueOf5;
        MutableLiveData<String[]> mutableLiveData3 = this.liveImageUrls;
        dVar2.t();
        dVar2.f38055H = mutableLiveData3;
        if (strE3 != null) {
            this.liveImageUrls.postValue(new String[]{strE3});
        }
        Integer numValueOf6 = Integer.valueOf(iL);
        dVar2.t();
        dVar2.f38071f0 = numValueOf6;
        boolean zC = kotlin.jvm.internal.l.c(boolValueOf3, Boolean.TRUE);
        dVar2.t();
        dVar2.f38067b0 = zC;
        Integer numValueOf7 = Integer.valueOf(album.getContentType());
        dVar2.t();
        dVar2.f38058Q = numValueOf7;
        dVar2.t();
        dVar2.f38057M = motionAssetUrl2;
        dVar2.t();
        dVar2.f38063X = audioTraits;
        A a12 = this.callbacks;
        C3348b actionButtonState2 = (a12 == null || (gVarJ2 = a12.j()) == null) ? null : gVarJ2.getActionButtonState(album);
        dVar2.t();
        dVar2.f38072g0 = actionButtonState2;
        C4013e c4013e = new C4013e(this, album, audioTraits);
        dVar2.t();
        dVar2.f38073k = c4013e;
        C2.b bVar = new C2.b(this, 8);
        dVar2.t();
        dVar2.l = bVar;
        e eVar = new e();
        dVar2.t();
        dVar2.f38075y = eVar;
        C2.c cVar2 = new C2.c(this, 9);
        dVar2.t();
        dVar2.f38074x = cVar2;
        add(dVar2);
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17(final AlbumPageController albumPageController, final Album album, Integer num, com.apple.android.music.L l10, AbstractC3235l.a aVar, int i10) {
        Boolean boolD;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
        if (m10 != null) {
            b bVar = albumPageController.albumPresenter;
            ArtworkVariantType artworkVariantType = ArtworkVariantType.PORTRAIT;
            MutableLiveData<String[]> mutableLiveData = albumPageController.liveImageUrls;
            bVar.getClass();
            b.r(album, artworkVariantType, mutableLiveData);
            TextureView motionView = m10.f70497m0;
            kotlin.jvm.internal.l.f(motionView, "motionView");
            albumPageController.startCatalogHeaderMotionIfNeeded(motionView, m10.f70503s0, album.getTitle());
            boolean z10 = albumPageController.albumPresenter.f38571b;
            CustomCheckBox customCheckBox = m10.f70500p0;
            if (z10) {
                A a10 = albumPageController.callbacks;
                customCheckBox.setChecked((a10 == null || (boolD = a10.d(album)) == null) ? false : boolD.booleanValue());
            }
            if (albumPageController.pageData != null) {
                customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.k
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(this.f66983a, album, compoundButton, z11);
                    }
                });
            }
            m10.f70486b0.setOnClickListener(new ViewOnClickListenerC5602l(albumPageController, 0, album));
            AbstractC6020n1 playbackButtonsUber = m10.f70498n0;
            kotlin.jvm.internal.l.f(playbackButtonsUber, "playbackButtonsUber");
            albumPageController.setupPlaybackButtonListeners(playbackButtonsUber);
            m10.f70488d0.setOnClickListener(new ViewOnClickListenerC5603m(albumPageController, 0, album));
            A a11 = albumPageController.callbacks;
            m10.g0(a11 != null ? a11.getViewLifecycleOwner() : null);
            albumPageController.setAudioBadgingListeners(m10.f70482X.f69777X);
            FlexboxLayout captionAndAudioBadgesFlexbox = m10.f70484Z;
            kotlin.jvm.internal.l.f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC6775t.a(captionAndAudioBadgesFlexbox, new j(captionAndAudioBadgesFlexbox, m10, albumPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(AlbumPageController albumPageController, Album album, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            A a10 = albumPageController.callbacks;
            if (a10 != null) {
                MediaApiResponse mediaApiResponse = albumPageController.pageData;
                kotlin.jvm.internal.l.d(mediaApiResponse);
                a10.g(mediaApiResponse, album);
                return;
            }
            return;
        }
        A a11 = albumPageController.callbacks;
        if (a11 != null) {
            MediaApiResponse mediaApiResponse2 = albumPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse2);
            a11.n(mediaApiResponse2, album);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13(AlbumPageController albumPageController, Album album, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.A(album, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14(AlbumPageController albumPageController, Album album, View view) {
        EditorialNotes editorialNotes;
        E e10 = albumPageController.albumPageViewController;
        Attributes attributes = album.getAttributes();
        String standard = null;
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = album.getAttributes();
        if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null) {
            standard = editorialNotes.getStandard();
        }
        e10.N0(name, standard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$19(AlbumPageController albumPageController, com.apple.android.music.L l10, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
        if (m10 != null) {
            m10.f70485a0.setVisibility(0);
            m10.f70483Y.setVisibility(8);
            albumPageController.clearAudioBadgingListeners(m10.f70482X.f69777X);
            m10.f70500p0.setOnCheckedChangeListener(null);
            m10.f70486b0.setOnClickListener(null);
            m10.f70488d0.setOnClickListener(null);
            LinearLayout linearLayout = m10.f70498n0.f73021Y;
            if (linearLayout == null) {
                linearLayout = null;
            }
            albumPageController.clearPlaybackButtonListeners(linearLayout);
            m10.g0(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$20(AlbumPageController albumPageController, com.apple.android.music.L l10, AbstractC3235l.a aVar, int i10) {
        if (i10 == 0) {
            albumPageController.floatingElementsViewModel.setTopGradientVisible(false);
        } else {
            if (i10 != 1) {
                return;
            }
            albumPageController.floatingElementsViewModel.setTopGradientVisible(true);
        }
    }

    private static final MainActivityViewModel buildHeaderModelInternal$lambda$21$lambda$9(p020ai.k<MainActivityViewModel> kVar) {
        return kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$33$lambda$32$lambda$31(AlbumPageController albumPageController, o1 o1Var, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6016me abstractC6016me = viewDataBinding instanceof AbstractC6016me ? (AbstractC6016me) viewDataBinding : null;
        if (abstractC6016me != null) {
            abstractC6016me.f72983a0.setOnClickListener(new V(albumPageController, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(AlbumPageController albumPageController, View view) {
        albumPageController.albumPageViewController.h(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41(final AlbumPageController albumPageController, final Album album, Integer num, K k10, AbstractC3235l.a aVar, int i10) {
        Boolean boolD;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
        if (j10 != null) {
            boolean z10 = albumPageController.albumPresenter.f38571b;
            CustomCheckBox customCheckBox = j10.f70237n0;
            if (z10) {
                A a10 = albumPageController.callbacks;
                customCheckBox.setChecked((a10 == null || (boolD = a10.d(album)) == null) ? false : boolD.booleanValue());
            }
            if (albumPageController.pageData != null) {
                customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.w
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(this.f67048a, album, compoundButton, z11);
                    }
                });
            }
            j10.f70227d0.setOnClickListener(new View.OnClickListener() { // from class: o7.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(this.f67050a, album, view);
                }
            });
            AbstractC6020n1 playbackButtons = j10.f70235l0;
            kotlin.jvm.internal.l.f(playbackButtons, "playbackButtons");
            albumPageController.setupPlaybackButtonListeners(playbackButtons);
            A a11 = albumPageController.callbacks;
            j10.g0(a11 != null ? a11.getViewLifecycleOwner() : null);
            albumPageController.populateNonUberArtwork(album, ArtworkVariantType.DEFAULT, albumPageController.liveImageUrls);
            j10.f70229f0.setOnClickListener(new p122fb.a(albumPageController, album, 1));
            albumPageController.setAudioBadgingListeners(j10.f70223Z.f69777X);
            TextureView videoTexture = j10.f70239p0;
            kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
            albumPageController.startCatalogHeaderMotionIfNeeded(videoTexture, j10.f70242s0, album.getTitle());
            FlexboxLayout captionAndAudioBadgesFlexbox = j10.f70225b0;
            kotlin.jvm.internal.l.f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC6775t.a(captionAndAudioBadgesFlexbox, new k(captionAndAudioBadgesFlexbox, j10, albumPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(AlbumPageController albumPageController, Album album, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            A a10 = albumPageController.callbacks;
            if (a10 != null) {
                MediaApiResponse mediaApiResponse = albumPageController.pageData;
                kotlin.jvm.internal.l.d(mediaApiResponse);
                a10.g(mediaApiResponse, album);
                return;
            }
            return;
        }
        A a11 = albumPageController.callbacks;
        if (a11 != null) {
            MediaApiResponse mediaApiResponse2 = albumPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse2);
            a11.n(mediaApiResponse2, album);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(AlbumPageController albumPageController, Album album, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.A(album, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38(AlbumPageController albumPageController, Album album, View view) {
        EditorialNotes editorialNotes;
        E e10 = albumPageController.albumPageViewController;
        Attributes attributes = album.getAttributes();
        String standard = null;
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = album.getAttributes();
        if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null) {
            standard = editorialNotes.getStandard();
        }
        e10.N0(name, standard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$43(AlbumPageController albumPageController, K k10, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
        if (j10 != null) {
            j10.f70226c0.setVisibility(0);
            CustomTextView customTextView = j10.f70224a0;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
            albumPageController.clearAudioBadgingListeners(j10.f70223Z.f69777X);
            j10.f70237n0.setOnCheckedChangeListener(null);
            j10.f70227d0.setOnClickListener(null);
            j10.f70229f0.setOnClickListener(null);
            LinearLayout linearLayout = j10.f70235l0.f73021Y;
            if (linearLayout == null) {
                linearLayout = null;
            }
            albumPageController.clearPlaybackButtonListeners(linearLayout);
            j10.g0(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$8$lambda$5(final AlbumPageController albumPageController, String str, final Album album, C3843p c3843p, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6019n0 abstractC6019n0 = viewDataBinding instanceof AbstractC6019n0 ? (AbstractC6019n0) viewDataBinding : null;
        if (abstractC6019n0 != null) {
            abstractC6019n0.f73010c0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.j
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(this.f66980a, album, compoundButton, z10);
                }
            });
            A a10 = albumPageController.callbacks;
            abstractC6019n0.g0(a10 != null ? a10.getViewLifecycleOwner() : null);
            if (str == null) {
                albumPageController.populateNonUberArtwork(album, ArtworkVariantType.DEFAULT, albumPageController.liveImageUrls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(AlbumPageController albumPageController, Album album, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            A a10 = albumPageController.callbacks;
            if (a10 != null) {
                MediaApiResponse mediaApiResponse = albumPageController.pageData;
                kotlin.jvm.internal.l.d(mediaApiResponse);
                a10.g(mediaApiResponse, album);
                return;
            }
            return;
        }
        A a11 = albumPageController.callbacks;
        if (a11 != null) {
            MediaApiResponse mediaApiResponse2 = albumPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse2);
            a11.n(mediaApiResponse2, album);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$8$lambda$7(C3843p c3843p, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6019n0 abstractC6019n0 = viewDataBinding instanceof AbstractC6019n0 ? (AbstractC6019n0) viewDataBinding : null;
        if (abstractC6019n0 != null) {
            abstractC6019n0.f73010c0.setOnCheckedChangeListener(null);
            abstractC6019n0.g0(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:309:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:312:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:316:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:318:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:320:0x0600  */
    /* JADX WARN: Code duplicated, block: B:340:0x0637  */
    /* JADX WARN: Code duplicated, block: B:342:0x063a  */
    /* JADX WARN: Code duplicated, block: B:359:0x066d  */
    /* JADX WARN: Code duplicated, block: B:363:0x067d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0687  */
    /* JADX WARN: Code duplicated, block: B:367:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:368:0x06a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:371:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:372:0x06af  */
    /* JADX WARN: Code duplicated, block: B:374:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:375:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:378:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:379:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:382:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:386:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:391:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:394:0x0725  */
    /* JADX WARN: Code duplicated, block: B:398:0x0733 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:408:0x06f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x072d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x072a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r2v7, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    private final void buildModelsInternal(final Album album) {
        MediaEntity[] mediaEntityArr;
        String str;
        int i10;
        int i11;
        Map<String, Relationship> views;
        boolean z10;
        Meta meta;
        ?? arrayList;
        int i12;
        int i13;
        p089e.i iVar;
        boolean z11;
        int artworkBGColor;
        Integer numValueOf;
        boolean z12;
        Boolean bool;
        float dimension;
        Boolean bool2;
        int iL;
        Views views2;
        String[] order;
        Pair pair;
        Relationship relationship;
        boolean z13;
        MediaEntity mediaEntity;
        int i14;
        int i15;
        MediaEntity[] entities;
        String name;
        MediaEntity[] entities2;
        MediaEntity[] entities3;
        Date releaseDate;
        Integer trackCount;
        Float downloadProgress;
        Map<String, Set<Integer>> map;
        A a10;
        Boolean boolIsItemInSession;
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        Long durationInMillis;
        Float previewProgress;
        Boolean boolIsPreviewPlaying;
        Boolean boolIsPlaying;
        String composerName;
        Attributes attributes;
        String composerName2;
        Attributes attributes2;
        Attributes attributes3;
        Attributes attributes4;
        Attributes attributes5;
        Relationship relationship2;
        final AlbumPageController albumPageController = this;
        int i16 = 1;
        Bundle bundle = albumPageController.arguments;
        if (bundle != null) {
            bundle.putString(MediaEntity.KEY_COLLECTION_ID, album.getId());
            Unit unit = Unit.f62964a;
        }
        Attributes attributes6 = album.getAttributes();
        boolean zC = attributes6 != null ? kotlin.jvm.internal.l.c(attributes6.getIsMasteredForItunes(), Boolean.TRUE) : false;
        MediaEntity[] trackEntities = album.getTrackEntities();
        Map<String, Relationship> relationships = album.getRelationships();
        final Map<String, Set<Integer>> idsToIndex = (relationships == null || (relationship2 = relationships.get("tracks")) == null) ? null : relationship2.getIdsToIndex();
        if (trackEntities != null) {
            int length = trackEntities.length;
            final int i17 = 0;
            int i18 = 0;
            while (i18 < length) {
                final MediaEntity mediaEntity2 = trackEntities[i18];
                int i19 = i17 + 1;
                if (mediaEntity2.getAttributes() == null) {
                    mediaEntity2.getId();
                    map = idsToIndex;
                } else {
                    if (mediaEntity2.getContentType() == 35) {
                        J j10 = new J();
                        j10.p("albumWorkItem:" + mediaEntity2.getId() + "-" + albumPageController.getInstanceCount(mediaEntity2) + ":listItem");
                        String title = mediaEntity2.getTitle();
                        if (title != null) {
                            j10.t();
                            j10.f38024x = title;
                        }
                        MediaEntity mediaEntity3 = (MediaEntity) p042bi.n.W(i19, trackEntities);
                        String artistName = (mediaEntity3 == null || (attributes5 = mediaEntity3.getAttributes()) == null) ? null : attributes5.getArtistName();
                        MediaEntity mediaEntity4 = (MediaEntity) p042bi.n.W(i19, trackEntities);
                        String composerName3 = (mediaEntity4 == null || (attributes4 = mediaEntity4.getAttributes()) == null) ? null : attributes4.getComposerName();
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if ((attributes7 != null ? attributes7.getArtistName() : null) == null && (attributes3 = mediaEntity2.getAttributes()) != null) {
                            attributes3.setArtistName(artistName);
                            Unit unit2 = Unit.f62964a;
                        }
                        Attributes attributes8 = album.getAttributes();
                        if (kotlin.jvm.internal.l.c(attributes8 != null ? attributes8.getArtistName() : null, artistName)) {
                            Attributes attributes9 = mediaEntity2.getAttributes();
                            if (attributes9 == null || (composerName = attributes9.getComposerName()) == null) {
                                composerName = composerName3;
                            }
                            if (composerName != null && (attributes = mediaEntity2.getAttributes()) != null) {
                                p089e.i iVar2 = albumPageController.context;
                                Attributes attributes10 = mediaEntity2.getAttributes();
                                if (attributes10 != null && (composerName2 = attributes10.getComposerName()) != null) {
                                    composerName3 = composerName2;
                                }
                                attributes.setSubtitle(iVar2.getString(R.string.by, composerName3));
                                Unit unit3 = Unit.f62964a;
                            }
                        } else {
                            Attributes attributes11 = mediaEntity2.getAttributes();
                            if ((attributes11 != null ? attributes11.getComposerName() : null) != null) {
                                Attributes attributes12 = mediaEntity2.getAttributes();
                                if (attributes12 != null) {
                                    p089e.i iVar3 = albumPageController.context;
                                    Attributes attributes13 = mediaEntity2.getAttributes();
                                    attributes12.setSubtitle(iVar3.getString(R.string.classical_subtitle__by_composer_artist, attributes13 != null ? attributes13.getComposerName() : null, artistName));
                                    Unit unit4 = Unit.f62964a;
                                }
                            } else if (artistName != null && (attributes2 = mediaEntity2.getAttributes()) != null) {
                                attributes2.setSubtitle(albumPageController.context.getString(R.string.by, artistName));
                                Unit unit5 = Unit.f62964a;
                            }
                        }
                        Attributes attributes14 = mediaEntity2.getAttributes();
                        if ((attributes14 != null ? attributes14.getSubtitle() : null) != null) {
                            Attributes attributes15 = mediaEntity2.getAttributes();
                            String subtitle = attributes15 != null ? attributes15.getSubtitle() : null;
                            j10.t();
                            j10.f38025y = subtitle;
                        }
                        Boolean boolValueOf = Boolean.valueOf(albumPageController.isDarkArtwork());
                        j10.t();
                        j10.f38022H = boolValueOf;
                        AlbumPageController albumPageController2 = albumPageController;
                        int i20 = i17;
                        Map<String, Set<Integer>> map2 = idsToIndex;
                        r rVar = new r(i20, albumPageController2, album, map2, trackEntities);
                        albumPageController = albumPageController2;
                        j10.t();
                        j10.f38023k = rVar;
                        A6.f fVar = new A6.f(3);
                        j10.t();
                        j10.l = fVar;
                        albumPageController.add(j10);
                        map = map2;
                    } else {
                        trackEntities = trackEntities;
                        mediaEntity2.getTitle();
                        mediaEntity2.getId();
                        mediaEntity2.isFavorite();
                        p337q7.c cVar = new p337q7.c(mediaEntity2);
                        cVar.p(albumPageController.constructTrackItemId(mediaEntity2));
                        String id2 = mediaEntity2.getId();
                        if (id2 != null) {
                            albumPageController.idsToIndex.put(id2, Integer.valueOf(i17));
                            Unit unit6 = Unit.f62964a;
                        }
                        String itemTitle = albumPageController.getItemTitle(mediaEntity2);
                        if (itemTitle != null) {
                            cVar.t();
                            cVar.l = itemTitle;
                        }
                        Attributes attributes16 = mediaEntity2.getAttributes();
                        if ((attributes16 != null ? attributes16.getTrackNumber() : null) != null) {
                            Attributes attributes17 = mediaEntity2.getAttributes();
                            String strValueOf = String.valueOf(attributes17 != null ? attributes17.getTrackNumber() : null);
                            cVar.t();
                            cVar.f69415L = strValueOf;
                        }
                        Attributes attributes18 = mediaEntity2.getAttributes();
                        if (attributes18 != null && (boolIsPlaying = attributes18.getIsPlaying()) != null) {
                            boolean zBooleanValue = boolIsPlaying.booleanValue();
                            cVar.t();
                            cVar.f69414H = zBooleanValue;
                        }
                        Attributes attributes19 = mediaEntity2.getAttributes();
                        String contentRating = attributes19 != null ? attributes19.getContentRating() : null;
                        boolean z14 = contentRating == null || contentRating.length() == 0;
                        cVar.t();
                        cVar.f69418T = !z14;
                        boolean zIsAvailable = mediaEntity2.isAvailable();
                        cVar.t();
                        cVar.f69421W = zIsAvailable;
                        boolean z15 = albumPageController.albumPresenter.f38571b;
                        cVar.t();
                        cVar.f69419U = z15;
                        Attributes attributes20 = mediaEntity2.getAttributes();
                        if (attributes20 != null && (boolIsPreviewPlaying = attributes20.getIsPreviewPlaying()) != null) {
                            boolean zBooleanValue2 = boolIsPreviewPlaying.booleanValue();
                            cVar.t();
                            cVar.f69426b0 = zBooleanValue2;
                        }
                        Attributes attributes21 = mediaEntity2.getAttributes();
                        if (attributes21 != null && (previewProgress = attributes21.getPreviewProgress()) != null) {
                            float fFloatValue = previewProgress.floatValue();
                            cVar.t();
                            cVar.f69427c0 = fFloatValue;
                        }
                        Attributes attributes22 = mediaEntity2.getAttributes();
                        if (attributes22 != null && (durationInMillis = attributes22.getDurationInMillis()) != null) {
                            String strD = b.c.d(durationInMillis.longValue());
                            cVar.t();
                            cVar.f69416M = strD;
                        }
                        A a11 = albumPageController.callbacks;
                        String highlightedTrackId = (a11 == null || (gVarJ = a11.j()) == null) ? null : gVarJ.getHighlightedTrackId();
                        cVar.t();
                        cVar.f69417Q = highlightedTrackId;
                        if (albumPageController.albumPresenter.f38571b && (a10 = albumPageController.callbacks) != null && (boolIsItemInSession = a10.isItemInSession(mediaEntity2)) != null) {
                            boolean zBooleanValue3 = boolIsItemInSession.booleanValue();
                            cVar.t();
                            cVar.f69420V = zBooleanValue3;
                        }
                        String trackSubTitle = albumPageController.getTrackSubTitle(mediaEntity2);
                        if (trackSubTitle != null) {
                            cVar.t();
                            cVar.f69437x = trackSubTitle;
                        }
                        Attributes attributes23 = mediaEntity2.getAttributes();
                        String artistName2 = attributes23 != null ? attributes23.getArtistName() : null;
                        Attributes attributes24 = album.getAttributes();
                        if (!w.y(artistName2, attributes24 != null ? attributes24.getArtistName() : null, false)) {
                            Song song = mediaEntity2 instanceof Song ? (Song) mediaEntity2 : null;
                            if (!((song != null ? song.getParentEntity() : null) instanceof Work)) {
                                cVar.t();
                                cVar.f69422X = true;
                            }
                        }
                        if (kotlin.jvm.internal.l.c(mediaEntity2.getType(), Type.MUSIC_VIDEOS.getType())) {
                            cVar.t();
                            cVar.f69423Y = true;
                        }
                        if (mediaEntity2.isAvailable()) {
                            if (mediaEntity2.getLibraryAttributes() != null && ((mediaEntity2 instanceof Song) || (mediaEntity2 instanceof MusicVideo))) {
                                com.apple.android.music.download.controller.a.f43025a.getClass();
                                int i21 = com.apple.android.music.download.controller.a.i(mediaEntity2);
                                cVar.t();
                                cVar.f69424Z = i21;
                            }
                            Unit unit7 = Unit.f62964a;
                        } else {
                            cVar.t();
                            cVar.f69424Z = 100;
                        }
                        LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                        if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                            Attributes attributes25 = mediaEntity2.getAttributes();
                            if (attributes25 != null && (downloadProgress = attributes25.getDownloadProgress()) != null) {
                                float fFloatValue2 = downloadProgress.floatValue();
                                cVar.t();
                                cVar.f69425a0 = fFloatValue2;
                            }
                        } else {
                            Attributes attributes26 = mediaEntity2.getAttributes();
                            if (attributes26 != null) {
                                attributes26.setDownloadProgress(Float.valueOf(0.0f));
                                Unit unit8 = Unit.f62964a;
                            }
                        }
                        A a12 = albumPageController.callbacks;
                        Object objJ = a12 != null ? a12.j() : null;
                        BaseViewModel baseViewModel = objJ instanceof BaseViewModel ? (BaseViewModel) objJ : null;
                        boolean z16 = (baseViewModel == null || baseViewModel.getHasNetworkConnection()) ? false : true;
                        cVar.t();
                        cVar.f69428d0 = z16;
                        boolean zIsPopular = mediaEntity2.isPopular();
                        cVar.t();
                        cVar.f69438y = zIsPopular;
                        boolean zG = b.c.g(mediaEntity2);
                        cVar.t();
                        cVar.f69429e0 = zG;
                        p258m7.f colorScheme = albumPageController.getColorScheme();
                        cVar.t();
                        cVar.f69430f0 = colorScheme;
                        com.airbnb.epoxy.e0 e0Var = new com.airbnb.epoxy.e0() { // from class: o7.s
                            @Override // com.airbnb.epoxy.e0
                            public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i22) {
                                AlbumPageController albumPageController3 = this.f67027a;
                                MediaEntity mediaEntity5 = mediaEntity2;
                                Album album2 = album;
                                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$79(albumPageController3, mediaEntity5, idsToIndex, i17, album2, (c) abstractC3245w, (a) obj, view, i22);
                            }
                        };
                        final int i22 = i17;
                        map = idsToIndex;
                        cVar.t();
                        cVar.f69431g0 = new q0(e0Var);
                        com.airbnb.epoxy.f0 f0Var = new com.airbnb.epoxy.f0() { // from class: o7.t
                            @Override // com.airbnb.epoxy.f0
                            public final boolean a(AbstractC3245w abstractC3245w, Object obj, View view, int i23) {
                                return AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$80(this.f67034a, album, mediaEntity2, i22, (c) abstractC3245w, (a) obj, view, i23);
                            }
                        };
                        cVar.t();
                        cVar.f69432h0 = new q0(f0Var);
                        a0 a0Var = new a0(i16, album, albumPageController, mediaEntity2);
                        cVar.t();
                        cVar.f69439l0 = a0Var;
                        G4.A a13 = new G4.A(8);
                        cVar.t();
                        cVar.f69440m0 = a13;
                        albumPageController.add(cVar);
                    }
                    i18++;
                    idsToIndex = map;
                    trackEntities = trackEntities;
                    i17 = i19;
                }
                i18++;
                idsToIndex = map;
                trackEntities = trackEntities;
                i17 = i19;
            }
            mediaEntityArr = trackEntities;
            Unit unit9 = Unit.f62964a;
        } else {
            mediaEntityArr = trackEntities;
        }
        Attributes attributes27 = album.getAttributes();
        int iIntValue = (attributes27 == null || (trackCount = attributes27.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        Integer numValueOf2 = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
        LibraryAttributes libraryAttributes3 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
        int downloadedItemCount = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getDownloadedItemCount() : 0;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
        C4034q c4034q = new C4034q();
        c4034q.p("footer");
        c4034q.t();
        c4034q.f47972k = zC;
        Boolean boolValueOf2 = Boolean.valueOf(albumPageController.isDarkArtwork());
        c4034q.t();
        c4034q.l = boolValueOf2;
        Integer numValueOf3 = Integer.valueOf(albumPageController.getArtworkBGColor());
        c4034q.t();
        c4034q.f47973x = numValueOf3;
        String strC = albumPageController.albumPresenter.c(albumPageController.getTrackCount(album, mediaEntityArr), getDurationInMillis(album));
        c4034q.t();
        c4034q.f47974y = strC;
        Attributes attributes28 = album.getAttributes();
        if (attributes28 == null || (releaseDate = attributes28.getReleaseDate()) == null) {
            str = null;
        } else {
            b bVar = albumPageController.albumPresenter;
            bVar.getClass();
            str = bVar.f38574e.format((Object) releaseDate);
            kotlin.jvm.internal.l.f(str, "format(...)");
        }
        c4034q.t();
        c4034q.f47968H = str;
        Attributes attributes29 = album.getAttributes();
        String copyright = attributes29 != null ? attributes29.getCopyright() : null;
        c4034q.t();
        c4034q.f47969L = copyright;
        if (albumPageController.albumPresenter.f38571b || !((i15 = albumPageController.launchMode) == 0 || i15 == 1)) {
            i10 = 1;
        } else {
            Map<String, Relationship> relationships2 = album.getRelationships();
            Relationship relationship3 = relationships2 != null ? relationships2.get(Relationship.RECORD_LABEL_RELATIONSHIP_KEY) : null;
            if (((relationship3 == null || (entities3 = relationship3.getEntities()) == null) ? 0 : entities3.length) > 0) {
                ArrayList arrayList2 = new ArrayList();
                Integer numValueOf4 = (relationship3 == null || (entities2 = relationship3.getEntities()) == null) ? null : Integer.valueOf(entities2.length);
                c4034q.t();
                c4034q.f47970M = numValueOf4;
                if (relationship3 == null || (entities = relationship3.getEntities()) == null) {
                    i10 = 1;
                } else {
                    int length2 = entities.length;
                    int i23 = 0;
                    while (i23 < length2) {
                        final MediaEntity mediaEntity5 = entities[i23];
                        int i24 = i16;
                        AbstractC6120t0 abstractC6120t0 = (AbstractC6120t0) androidx.databinding.g.d(LayoutInflater.from(albumPageController.context), R.layout.album_recordlabel_view, null, false, androidx.databinding.g.f30585b);
                        Attributes attributes30 = mediaEntity5.getAttributes();
                        if (attributes30 == null || (name = attributes30.getName()) == null) {
                            name = "";
                        }
                        abstractC6120t0.q0(new SpannableStringBuilder(name));
                        abstractC6120t0.p0(Boolean.valueOf(albumPageController.isDarkArtwork()));
                        abstractC6120t0.o0(Integer.valueOf(albumPageController.getArtworkBGColor()));
                        View view = abstractC6120t0.f30564d;
                        kotlin.jvm.internal.l.f(view, "getRoot(...)");
                        view.setOnClickListener(new View.OnClickListener() { // from class: o7.u
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                AlbumPageController.buildModelsInternal$lambda$91$lambda$90$lambda$89(this.f67041a, mediaEntity5, view2);
                            }
                        });
                        arrayList2.add(view);
                        i23++;
                        i16 = i24;
                    }
                    i10 = i16;
                    Unit unit10 = Unit.f62964a;
                }
                c4034q.t();
                c4034q.f47971Q = arrayList2;
            } else {
                i10 = 1;
                c4034q.t();
                c4034q.f47970M = 0;
            }
        }
        albumPageController.add(c4034q);
        Objects.toString(albumPageController.callbacks);
        if (iIntValue > downloadedItemCount) {
            A a14 = albumPageController.callbacks;
            if (a14 != null) {
                i11 = i10;
                i14 = a14.isShowOfflineContentOnly() == i11 ? i11 : 0;
                if (i14 == 0) {
                    C3608i1 c3608i1 = new C3608i1();
                    c3608i1.p("showCompleteAlbum");
                    new BaseCollectionItemView();
                    Boolean boolValueOf3 = Boolean.valueOf(albumPageController.isDarkArtwork());
                    c3608i1.t();
                    c3608i1.f43283x = boolValueOf3;
                    l lVar = albumPageController.new l();
                    c3608i1.t();
                    c3608i1.f43282k = lVar;
                    A6.m mVar = new A6.m();
                    c3608i1.t();
                    c3608i1.l = mVar;
                    albumPageController.add(c3608i1);
                }
                Unit unit11 = Unit.f62964a;
                views = album.getViews();
                if (views != null || views.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                }
                meta = album.getMeta();
                if (meta != null || (views2 = meta.getViews()) == null || (order = views2.getOrder()) == null) {
                    arrayList = x.f36258a;
                } else {
                    arrayList = new ArrayList();
                    for (String str2 : order) {
                        Map<String, Relationship> views3 = album.getViews();
                        if (views3 == null || (relationship = views3.get(str2)) == null) {
                            pair = null;
                        } else {
                            MediaEntity[] entities4 = relationship.getEntities();
                            if (entities4 == null) {
                                z13 = true;
                            } else if (entities4.length == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                pair = null;
                            } else {
                                if (albumPageController.albumPresenter.f38571b) {
                                    MediaEntity[] entities5 = relationship.getEntities();
                                    if ((entities5 == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities5)) == null || mediaEntity.getContentType() != 6) ? false : true) {
                                        pair = null;
                                    }
                                }
                                pair = new Pair(str2, relationship);
                            }
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                }
                i12 = 0;
                for (Object obj : (Iterable) arrayList) {
                    i13 = i12 + 1;
                    if (i12 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    Pair pair2 = (Pair) obj;
                    String str3 = (String) pair2.component1();
                    Relationship relationship4 = (Relationship) pair2.component2();
                    iVar = albumPageController.context;
                    z11 = albumPageController.albumPresenter.f38571b;
                    artworkBGColor = albumPageController.getArtworkBGColor();
                    numValueOf = Integer.valueOf(artworkBGColor);
                    if (z11 && i12 == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                        bool = null;
                    } else {
                        bool = Boolean.FALSE;
                    }
                    if (z12) {
                        dimension = iVar.getResources().getDimension(R.dimen.default_padding);
                    } else {
                        dimension = iVar.getResources().getDimension(R.dimen.smaller_margin_0);
                    }
                    bool2 = Boolean.FALSE;
                    if (kotlin.jvm.internal.l.c(bool, bool2)) {
                        iL = F.l(0.04f, artworkBGColor, -16777216);
                    } else {
                        iL = 0;
                    }
                    if (!kotlin.jvm.internal.l.c(bool, Boolean.TRUE) && !kotlin.jvm.internal.l.c(bool, bool2)) {
                        if (bool != null) {
                            throw new p020ai.n();
                        }
                        numValueOf = null;
                    }
                    p258m7.j jVar = new p258m7.j(dimension, z12, iL, numValueOf);
                    if (z12) {
                        I1 i25 = new I1();
                        i25.p("relatedContentSpacer");
                        float dimension2 = albumPageController.context.getResources().getDimension(R.dimen.margin_26);
                        i25.t();
                        i25.f38021k = dimension2;
                        albumPageController.add(i25);
                    }
                    albumPageController.addExtraSection(str3, relationship4, jVar);
                    if (i12 == p042bi.o.s(arrayList)) {
                        albumPageController.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iL);
                    }
                    i12 = i13;
                }
            }
            i11 = i10;
            if (i14 == 0) {
                C3608i1 c3608i2 = new C3608i1();
                c3608i2.p("showCompleteAlbum");
                new BaseCollectionItemView();
                Boolean boolValueOf4 = Boolean.valueOf(albumPageController.isDarkArtwork());
                c3608i2.t();
                c3608i2.f43283x = boolValueOf4;
                l lVar2 = albumPageController.new l();
                c3608i2.t();
                c3608i2.f43282k = lVar2;
                A6.m mVar2 = new A6.m();
                c3608i2.t();
                c3608i2.l = mVar2;
                albumPageController.add(c3608i2);
            }
            Unit unit12 = Unit.f62964a;
            views = album.getViews();
            if (views != null) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (z10) {
                meta = album.getMeta();
                if (meta != null) {
                    arrayList = x.f36258a;
                } else {
                    arrayList = x.f36258a;
                }
                i12 = 0;
                while (r0.hasNext()) {
                    i13 = i12 + 1;
                    if (i12 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    Pair pair3 = (Pair) obj;
                    String str4 = (String) pair3.component1();
                    Relationship relationship5 = (Relationship) pair3.component2();
                    iVar = albumPageController.context;
                    z11 = albumPageController.albumPresenter.f38571b;
                    artworkBGColor = albumPageController.getArtworkBGColor();
                    numValueOf = Integer.valueOf(artworkBGColor);
                    if (z11) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z11) {
                        bool = null;
                    } else {
                        bool = Boolean.FALSE;
                    }
                    if (z12) {
                        dimension = iVar.getResources().getDimension(R.dimen.default_padding);
                    } else {
                        dimension = iVar.getResources().getDimension(R.dimen.smaller_margin_0);
                    }
                    bool2 = Boolean.FALSE;
                    if (kotlin.jvm.internal.l.c(bool, bool2)) {
                        iL = F.l(0.04f, artworkBGColor, -16777216);
                    } else {
                        iL = 0;
                    }
                    if (!kotlin.jvm.internal.l.c(bool, Boolean.TRUE)) {
                        if (bool != null) {
                            throw new p020ai.n();
                        }
                        numValueOf = null;
                    }
                    p258m7.j jVar2 = new p258m7.j(dimension, z12, iL, numValueOf);
                    if (z12) {
                        I1 i26 = new I1();
                        i26.p("relatedContentSpacer");
                        float dimension3 = albumPageController.context.getResources().getDimension(R.dimen.margin_26);
                        i26.t();
                        i26.f38021k = dimension3;
                        albumPageController.add(i26);
                    }
                    albumPageController.addExtraSection(str4, relationship5, jVar2);
                    if (i12 == p042bi.o.s(arrayList)) {
                        albumPageController.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iL);
                    }
                    i12 = i13;
                }
            }
        }
        i11 = i10;
        if (iIntValue > iIntValue2 && albumPageController.launchMode == i11 && !albumPageController.albumPresenter.f38571b) {
            C3608i1 c3608i3 = new C3608i1();
            c3608i3.p("showCompleteAlbum");
            new BaseCollectionItemView();
            Boolean boolValueOf5 = Boolean.valueOf(albumPageController.isDarkArtwork());
            c3608i3.t();
            c3608i3.f43283x = boolValueOf5;
            l lVar3 = albumPageController.new l();
            c3608i3.t();
            c3608i3.f43282k = lVar3;
            A6.m mVar3 = new A6.m();
            c3608i3.t();
            c3608i3.l = mVar3;
            albumPageController.add(c3608i3);
        }
        Unit unit13 = Unit.f62964a;
        views = album.getViews();
        if (views != null) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (z10) {
            meta = album.getMeta();
            if (meta != null) {
                arrayList = x.f36258a;
            } else {
                arrayList = x.f36258a;
            }
            i12 = 0;
            while (r0.hasNext()) {
                i13 = i12 + 1;
                if (i12 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                Pair pair4 = (Pair) obj;
                String str5 = (String) pair4.component1();
                Relationship relationship6 = (Relationship) pair4.component2();
                iVar = albumPageController.context;
                z11 = albumPageController.albumPresenter.f38571b;
                artworkBGColor = albumPageController.getArtworkBGColor();
                numValueOf = Integer.valueOf(artworkBGColor);
                if (z11) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z11) {
                    bool = null;
                } else {
                    bool = Boolean.FALSE;
                }
                if (z12) {
                    dimension = iVar.getResources().getDimension(R.dimen.default_padding);
                } else {
                    dimension = iVar.getResources().getDimension(R.dimen.smaller_margin_0);
                }
                bool2 = Boolean.FALSE;
                if (kotlin.jvm.internal.l.c(bool, bool2)) {
                    iL = F.l(0.04f, artworkBGColor, -16777216);
                } else {
                    iL = 0;
                }
                if (!kotlin.jvm.internal.l.c(bool, Boolean.TRUE)) {
                    if (bool != null) {
                        throw new p020ai.n();
                    }
                    numValueOf = null;
                }
                p258m7.j jVar3 = new p258m7.j(dimension, z12, iL, numValueOf);
                if (z12) {
                    I1 i27 = new I1();
                    i27.p("relatedContentSpacer");
                    float dimension4 = albumPageController.context.getResources().getDimension(R.dimen.margin_26);
                    i27.t();
                    i27.f38021k = dimension4;
                    albumPageController.add(i27);
                }
                albumPageController.addExtraSection(str5, relationship6, jVar3);
                if (i12 == p042bi.o.s(arrayList)) {
                    albumPageController.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iL);
                }
                i12 = i13;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$69$lambda$66(final AlbumPageController albumPageController, final MediaEntity[] mediaEntityArr, final int i10, final Map map, final Album album, J j10, AbstractC3235l.a aVar, int i11) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        M1 m10 = viewDataBinding instanceof M1 ? (M1) viewDataBinding : null;
        if (m10 != null) {
            A a10 = albumPageController.callbacks;
            m10.g0(a10 != null ? a10.getViewLifecycleOwner() : null);
            m10.f30564d.setOnClickListener(new View.OnClickListener() { // from class: o7.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPageController.buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64(mediaEntityArr, i10, albumPageController, map, album, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64(MediaEntity[] mediaEntityArr, int i10, AlbumPageController albumPageController, Map map, Album album, View view) {
        MediaEntity mediaEntity = (MediaEntity) p042bi.n.W(i10 + 1, mediaEntityArr);
        if (mediaEntity == null || mediaEntity.getAttributes() == null) {
            return;
        }
        int mediaEntityIndex = albumPageController.getMediaEntityIndex(mediaEntity, map, i10);
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null) {
            attributes.getName();
        }
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.L0(album, mediaEntity, view, mediaEntityIndex, albumPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$69$lambda$68(J j10, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        M1 m10 = viewDataBinding instanceof M1 ? (M1) viewDataBinding : null;
        if (m10 != null) {
            m10.g0(null);
            m10.f30564d.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$79(AlbumPageController albumPageController, MediaEntity mediaEntity, Map map, int i10, Album album, p337q7.c cVar, p337q7.a aVar, View view, int i11) {
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        if (!albumPageController.albumPresenter.f38571b) {
            int mediaEntityIndex = albumPageController.getMediaEntityIndex(mediaEntity, map, i10);
            mediaEntity.getId();
            Attributes attributes3 = mediaEntity.getAttributes();
            if (attributes3 != null) {
                attributes3.getName();
            }
            E e10 = albumPageController.albumPageViewController;
            kotlin.jvm.internal.l.d(view);
            e10.L0(album, mediaEntity, view, mediaEntityIndex, albumPageController.arguments);
            return;
        }
        if (!kotlin.jvm.internal.l.c(albumPageController.currentlyPreviewingSuggestedItem, mediaEntity)) {
            MediaEntity mediaEntity3 = albumPageController.currentlyPreviewingSuggestedItem;
            if (((mediaEntity3 == null || (attributes2 = mediaEntity3.getAttributes()) == null) ? false : kotlin.jvm.internal.l.c(attributes2.getIsPreviewPlaying(), Boolean.TRUE)) && (mediaEntity2 = albumPageController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                attributes.setPreviewPlaying(Boolean.FALSE);
            }
        }
        A a10 = albumPageController.callbacks;
        if (a10 != null) {
            a10.k(mediaEntity);
        }
        albumPageController.currentlyPreviewingSuggestedItem = mediaEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModelsInternal$lambda$87$lambda$86$lambda$80(AlbumPageController albumPageController, Album album, MediaEntity mediaEntity, int i10, p337q7.c cVar, p337q7.a aVar, View view, int i11) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        return e10.M0(album, mediaEntity, view, i10, albumPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84(final Album album, final AlbumPageController albumPageController, final MediaEntity mediaEntity, p337q7.c cVar, p337q7.a aVar, final int i10) {
        Integer trackCount;
        aVar.h().setOnClickListener(new ViewOnClickListenerC5605o());
        aVar.c().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(this.f67007a, mediaEntity, album, compoundButton, z10);
            }
        });
        aVar.d().setOnClickListener(new View.OnClickListener() { // from class: o7.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(this.f67013a, mediaEntity, i10, view);
            }
        });
        View view = aVar.f69412m;
        if (view == null) {
            kotlin.jvm.internal.l.m("divider");
            throw null;
        }
        ViewParent parent = view.getParent();
        kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.e(constraintLayout);
        Attributes attributes = album.getAttributes();
        if (attributes == null || (trackCount = attributes.getTrackCount()) == null) {
            trackCount = 0;
        }
        if (i10 == trackCount.intValue()) {
            cVar2.f(R.id.song_index);
        } else {
            cVar2.f(R.id.title);
        }
        cVar2.b(constraintLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(AlbumPageController albumPageController, MediaEntity mediaEntity, Album album, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            A a10 = albumPageController.callbacks;
            if (a10 != null) {
                a10.o(mediaEntity, album, -1);
                return;
            }
            return;
        }
        A a11 = albumPageController.callbacks;
        if (a11 != null) {
            a11.a(mediaEntity, album, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$85(p337q7.c cVar, p337q7.a aVar) {
        aVar.h().setOnClickListener(null);
        aVar.c().setOnCheckedChangeListener(null);
        aVar.d().setOnClickListener(null);
        aVar.i().setOnLongClickListener(null);
        aVar.i().setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$91$lambda$90$lambda$89(AlbumPageController albumPageController, MediaEntity item, View view) {
        E e10 = albumPageController.albumPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.getClass();
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getContentType() == 45) {
            Bundle bundle = new Bundle();
            bundle.putString("adamId", item.getId());
            bundle.putInt("intent_key_content_type", 45);
            com.apple.android.music.metrics.b.t(e10.K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, item.getId(), null, null, null);
            p.p(Q.a(view), R.id.curator_label_fragment, bundle, null, null, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$95$lambda$94$lambda$93(C3608i1 c3608i1, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        O3 o10 = viewDataBinding instanceof O3 ? (O3) viewDataBinding : null;
        if (o10 != null) {
            o10.g0(null);
            o10.f70708Z.setOnClickListener(null);
        }
    }

    private final void clearAudioBadgingListeners(ViewGroup container) {
        if (container != null) {
            int childCount = container.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                container.getChildAt(i10).setOnClickListener(null);
            }
        }
    }

    private final void clearPlaybackButtonListeners(ViewGroup buttonGroup) {
        Objects.toString(buttonGroup);
        if (buttonGroup != null) {
            int childCount = buttonGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                buttonGroup.getChildAt(i10).setOnClickListener(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAndAssignMotionManager(TextureView textureView, String str, String str2) {
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        if (dVar != null) {
            dVar.e();
        }
        Y7.d dVar2 = new Y7.d(str, this.mMotionMgrRegistry, null, str2, 52);
        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            dVar2.f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                dVar2.d(surfaceTexture);
            }
        } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
            textureView.addOnLayoutChangeListener(new m(textureView, dVar2));
        } else if (textureView.getSurfaceTextureListener() == dVar2) {
            dVar2.f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture2 = textureView.getSurfaceTexture();
            if (surfaceTexture2 != null) {
                dVar2.d(surfaceTexture2);
            }
        }
        textureView.setSurfaceTextureListener(dVar2);
    }

    private final int getArtworkBGColor() {
        return getColorScheme().b();
    }

    private final p258m7.f getArtworkColorScheme() {
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        p258m7.f artworkColorScheme;
        A a10 = this.callbacks;
        if (a10 != null && (gVarJ = a10.j()) != null && (artworkColorScheme = gVarJ.get_artworkColorScheme()) != null) {
            return artworkColorScheme;
        }
        int i10 = p258m7.f.f65148k;
        return m7.f.a.d();
    }

    private final p258m7.f getColorScheme() {
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        p258m7.f colorScheme;
        A a10 = this.callbacks;
        if (a10 != null && (gVarJ = a10.j()) != null && (colorScheme = gVarJ.getColorScheme()) != null) {
            return colorScheme;
        }
        int i10 = p258m7.f.f65148k;
        return m7.f.a.d();
    }

    private final long getDurationInMillis(Album album) {
        Long durationInMillis;
        if (this.launchMode == 1 && (album instanceof LibraryAlbum) && !this.albumPresenter.f38571b) {
            LibraryAttributes libraryAttributes = album.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
            if (albumLibraryAttributes != null) {
                return albumLibraryAttributes.getLibraryDurationInMillis();
            }
            return 0L;
        }
        Attributes attributes = album.getAttributes();
        if (attributes == null || (durationInMillis = attributes.getDurationInMillis()) == null) {
            return 0L;
        }
        return durationInMillis.longValue();
    }

    private final int getInstanceCount(MediaEntity entity) {
        Integer num = this.mDuplicateIds.get(entity.getId());
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        this.mDuplicateIds.put(entity.getId(), Integer.valueOf(iIntValue));
        entity.getTitle();
        return iIntValue;
    }

    private final String getItemTitle(MediaEntity track) {
        MediaEntity parentEntity;
        Relationship relationship;
        MediaEntity[] entities;
        Song song = track instanceof Song ? (Song) track : null;
        if (song != null && (parentEntity = song.getParentEntity()) != null) {
            Attributes attributes = parentEntity.getAttributes();
            String name = attributes != null ? attributes.getName() : null;
            Map<String, Relationship> relationships = parentEntity.getRelationships();
            Integer numValueOf = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : Integer.valueOf(entities.length);
            if (numValueOf != null && name != null && numValueOf.intValue() > 1) {
                String title = track.getTitle();
                if (title != null) {
                    return Gj.A.e0(title, name.concat(": "));
                }
                return null;
            }
        }
        return track.getTitle();
    }

    private final int getMediaEntityIndex(MediaEntity mediaEntity, Map<String, ? extends Set<Integer>> idsToIndex, int defaultIndex) {
        Meta meta;
        String[] formerIds;
        Set<Integer> set;
        Set<Integer> set2;
        int iIntValue = (idsToIndex == null || (set2 = idsToIndex.get(mediaEntity.getId())) == null) ? -1 : ((Number) v.a0(set2)).intValue();
        Meta meta2 = mediaEntity.getMeta();
        String[] formerIds2 = meta2 != null ? meta2.getFormerIds() : null;
        boolean z10 = formerIds2 == null || formerIds2.length == 0;
        if (iIntValue == -1 && !z10 && (meta = mediaEntity.getMeta()) != null && (formerIds = meta.getFormerIds()) != null) {
            for (String str : formerIds) {
                if (idsToIndex != null ? idsToIndex.containsKey(str) : false) {
                    if (str != null) {
                        iIntValue = (idsToIndex == null || (set = idsToIndex.get(str)) == null) ? -1 : ((Number) v.a0(set)).intValue();
                        Unit unit = Unit.f62964a;
                    }
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        return iIntValue == -1 ? defaultIndex : iIntValue;
    }

    private final String getMotionAssetUrl(ArtworkVariantType artworkTokenFlavor, String libraryArtworkToken, EditorialVideo editorialVideo) {
        Long persistentId;
        if (!C5143u0.c()) {
            return null;
        }
        Album album = this.album;
        if ((album instanceof LibraryAlbum) && (artworkTokenFlavor == ArtworkVariantType.PORTRAIT_MOTION || artworkTokenFlavor == ArtworkVariantType.MOTION)) {
            String strQ = N.q((album == null || (persistentId = album.getPersistentId()) == null) ? 0L : persistentId.longValue(), libraryArtworkToken, artworkTokenFlavor);
            if (strQ != null) {
                return p179i7.j.INSTANCE.q(strQ);
            }
            return null;
        }
        if (album instanceof LibraryAlbum) {
            Objects.toString(artworkTokenFlavor);
            return null;
        }
        if (editorialVideo != null) {
            return editorialVideo.getVideo();
        }
        return null;
    }

    private final int getTrackCount(Album album, MediaEntity[] albumTracks) {
        Integer trackCount;
        Attributes attributes = album.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        Integer numValueOf = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
        if (this.launchMode != 1 || !(album instanceof LibraryAlbum) || this.albumPresenter.f38571b) {
            return iIntValue;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (albumTracks != null) {
                return albumTracks.length;
            }
            return 0;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    private final String getTrackSubTitle(MediaEntity track) {
        Attributes attributes;
        String artistName;
        Album album;
        String artistName2;
        Attributes attributes2;
        Attributes attributes3;
        String artistName3;
        Attributes attributes4;
        Attributes attributes5;
        MediaEntity parentEntity;
        Attributes attributes6;
        Song song = track instanceof Song ? (Song) track : null;
        if (song == null || (parentEntity = song.getParentEntity()) == null) {
            attributes = track.getAttributes();
            if (attributes != null) {
                artistName = attributes.getArtistName();
            } else {
                artistName = null;
            }
            album = this.album;
            if (album != null || (attributes5 = album.getAttributes()) == null) {
                artistName2 = null;
            } else {
                artistName2 = attributes5.getArtistName();
            }
            if (w.y(artistName, artistName2, false)) {
                attributes2 = track.getAttributes();
                if (attributes2 != null) {
                    return attributes2.getArtistName();
                }
            } else {
                attributes3 = track.getAttributes();
                if (attributes3 != null) {
                    artistName3 = attributes3.getArtistName();
                } else {
                    artistName3 = null;
                }
                if (artistName3 != null) {
                    attributes4 = track.getAttributes();
                    if (attributes4 != null) {
                        return attributes4.getArtistName();
                    }
                } else {
                    attributes2 = track.getAttributes();
                    if (attributes2 != null) {
                        return attributes2.getArtistName();
                    }
                }
            }
        } else {
            Attributes attributes7 = parentEntity.getAttributes();
            if (attributes7 != null) {
                attributes7.getArtistName();
            }
            Attributes attributes8 = track.getAttributes();
            if (attributes8 != null) {
                attributes8.getArtistName();
            }
            Album album2 = this.album;
            if (album2 != null && (attributes6 = album2.getAttributes()) != null) {
                attributes6.getArtistName();
            }
            Attributes attributes9 = parentEntity.getAttributes();
            String artistName4 = attributes9 != null ? attributes9.getArtistName() : null;
            Attributes attributes10 = track.getAttributes();
            if (!w.y(artistName4, attributes10 != null ? attributes10.getArtistName() : null, false)) {
                attributes = track.getAttributes();
                if (attributes != null) {
                    artistName = attributes.getArtistName();
                } else {
                    artistName = null;
                }
                album = this.album;
                if (album != null) {
                    artistName2 = null;
                } else {
                    artistName2 = null;
                }
                if (w.y(artistName, artistName2, false)) {
                    attributes2 = track.getAttributes();
                    if (attributes2 != null) {
                        return attributes2.getArtistName();
                    }
                } else {
                    attributes3 = track.getAttributes();
                    if (attributes3 != null) {
                        artistName3 = attributes3.getArtistName();
                    } else {
                        artistName3 = null;
                    }
                    if (artistName3 != null) {
                        attributes4 = track.getAttributes();
                        if (attributes4 != null) {
                            return attributes4.getArtistName();
                        }
                    } else {
                        attributes2 = track.getAttributes();
                        if (attributes2 != null) {
                            return attributes2.getArtistName();
                        }
                    }
                }
            }
        }
        return null;
    }

    private final void handleAlbumActionButtonClick(MediaEntity album) {
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        album.getTitle();
        album.getId();
        LibraryAttributes libraryAttributes = album.getLibraryAttributes();
        if (libraryAttributes != null && libraryAttributes.getActionButtonState() == 2) {
            A a10 = this.callbacks;
            if (a10 != null) {
                a10.m();
                return;
            }
            return;
        }
        A a11 = this.callbacks;
        onActionButtonClicked(album, (a11 == null || (gVarJ = a11.j()) == null) ? null : Integer.valueOf(gVarJ.getLaunchMode()));
        A a12 = this.callbacks;
        if (a12 != null) {
            a12.e(album);
        }
    }

    private final boolean isDarkArtwork() {
        return getColorScheme().d();
    }

    private final boolean isDirectlyRelatedContentSection(String key) {
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        Boolean boolIsDirectlyRelatedContent;
        A a10 = this.callbacks;
        if (a10 == null || (gVarJ = a10.j()) == null || (boolIsDirectlyRelatedContent = gVarJ.isDirectlyRelatedContent(key)) == null) {
            return false;
        }
        return boolIsDirectlyRelatedContent.booleanValue();
    }

    private final boolean isMediaLibraryReady() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady();
    }

    public static /* synthetic */ void onActionButtonClicked$default(AlbumPageController albumPageController, MediaEntity mediaEntity, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        albumPageController.onActionButtonClicked(mediaEntity, num);
    }

    private final void onSwipeItem(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (!isMediaLibraryReady() || item == null) {
            postError();
        } else {
            this.albumPageViewController.K0(item, this.arguments);
        }
    }

    private final void populateNonUberArtwork(Album album, ArtworkVariantType artworkTokenFlavor, MutableLiveData<String[]> liveImageUrls) {
        if (album.getPersistentId() == null) {
            album.getTitle();
            return;
        }
        CollectionItemView collectionItemView = album.toCollectionItemView(null);
        if (collectionItemView == null) {
            album.getTitle();
            return;
        }
        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, liveImageUrls, false, 4, null);
        album.getTitle();
        Objects.toString(artworkTokenFlavor);
        N.INSTANCE.x(delegatingCollectionItemView, artworkTokenFlavor);
    }

    private final void postError() {
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ;
        com.apple.android.music.collection.mediaapi.viewmodel.g gVarJ2;
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                A a10 = this.callbacks;
                if (a10 == null || (gVarJ2 = a10.j()) == null) {
                    return;
                }
                gVarJ2.postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY));
                return;
            }
        }
        A a11 = this.callbacks;
        if (a11 == null || (gVarJ = a11.j()) == null) {
            return;
        }
        gVarJ.postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL));
    }

    private final void putBackSwipedItem(int position) {
        int i10 = getAdapter().l;
        if (position < 0 || position >= getAdapter().l || isBuildingModels() || hasPendingModelBuild()) {
            return;
        }
        notifyModelChanged(position);
    }

    private final void setAudioBadgingListeners(ViewGroup container) {
        final int i10;
        if (container != null) {
            Iterator<Integer> it = p425ui.j.n(0, container.getChildCount()).iterator();
            while (((p425ui.e) it).f76981c) {
                View childAt = container.getChildAt(((p042bi.D) it).a());
                switch (childAt.getId()) {
                    case R.id.digital_master_badge /* 2131362560 */:
                        i10 = 1;
                        break;
                    case R.id.dolby_atmos_badge /* 2131362578 */:
                        i10 = 4;
                        break;
                    case R.id.hi_res_lossless_badge /* 2131363424 */:
                        i10 = 3;
                        break;
                    case R.id.lossless_badge /* 2131363628 */:
                        i10 = 2;
                        break;
                    default:
                        i10 = -1;
                        break;
                }
                if (childAt.isEnabled() && i10 != -1) {
                    childAt.setOnClickListener(new View.OnClickListener() { // from class: o7.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AlbumPageController.setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102(this.f66965a, i10, view);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102(AlbumPageController albumPageController, int i10, View view) {
        E e10 = albumPageController.albumPageViewController;
        X2 x10 = (X2) androidx.databinding.g.d(LayoutInflater.from(e10.K()), R.layout.dialog_quality_disclosure, null, false, androidx.databinding.g.f30585b);
        DialogInterface.OnClickListener dialogInterfaceOnClickListenerC3489s = new DialogInterfaceOnClickListenerC3489s(e10);
        int i11 = R.string.learn_more;
        if (i10 == 1) {
            x10.o0(R.drawable.ic_disclosure_appledigitalmasters);
            x10.r0(R.string.digital_master_title);
            x10.q0(e10.K().getString(R.string.product_header_digital_master_source_message));
            dialogInterfaceOnClickListenerC3489s = new DialogInterfaceOnClickListenerC3493u(e10);
        } else if (i10 == 2) {
            x10.o0(R.drawable.ic_disclosure_lossless);
            x10.r0(R.string.player_lossless_indicator);
            x10.q0(e10.K().getString(R.string.product_header_lossless_source_message));
        } else if (i10 == 3) {
            x10.o0(R.drawable.ic_disclosure_lossless);
            x10.r0(R.string.player_hi_res_lossless_indicator);
            x10.q0(e10.K().getString(R.string.product_header_hi_res_lossless_source_message));
        } else if (i10 == 4) {
            x10.o0(R.drawable.ic_disclosure_dolby);
            x10.r0(R.string.product_header_dolby_atmos_title);
            x10.q0(e10.K().getString(R.string.product_header_dolby_atmos_source_message));
            dialogInterfaceOnClickListenerC3489s = new DialogInterfaceOnClickListenerC3491t(e10);
            i11 = R.string.settings;
        }
        androidx.appcompat.app.d.a positiveButton = new androidx.appcompat.app.d.a(e10.K()).setView(x10.f30564d).setPositiveButton(R.string.OK, null);
        positiveButton.b(e10.K().getString(i11).toUpperCase(), dialogInterfaceOnClickListenerC3489s);
        positiveButton.create().show();
    }

    private final void setupPlaybackButtonListeners(AbstractC6020n1 buttonGroup) {
        Objects.toString(buttonGroup);
        View[] viewArr = {buttonGroup.f73022Z.f30564d, buttonGroup.f73023a0.f30564d};
        for (int i10 = 0; i10 < 2; i10++) {
            viewArr[i10].setOnClickListener(new p035bb.c(this, 2));
        }
        buttonGroup.f73020X.f30564d.setOnClickListener(new p035bb.d(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPlaybackButtonListeners$lambda$52$lambda$51(AlbumPageController albumPageController, View view) {
        Album album = albumPageController.album;
        Objects.toString(album);
        if (album != null) {
            E e10 = albumPageController.albumPageViewController;
            kotlin.jvm.internal.l.d(view);
            e10.J0(album, view, albumPageController.arguments);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPlaybackButtonListeners$lambda$53(AlbumPageController albumPageController, View view) {
        Album album = albumPageController.album;
        Objects.toString(album);
        if (album == null) {
            return;
        }
        albumPageController.handleAlbumActionButtonClick(album);
    }

    private final void startCatalogHeaderMotionIfNeeded(TextureView motionView, String videoAssetUrl, String albumName) {
        TextureView.SurfaceTextureListener surfaceTextureListener = motionView.getSurfaceTextureListener();
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        boolean zC = dVar != null ? true ^ kotlin.jvm.internal.l.c(dVar.f26792a, videoAssetUrl) : true;
        if (videoAssetUrl == null || !zC) {
            return;
        }
        createAndAssignMotionManager(motionView, videoAssetUrl, albumName);
        if (!motionView.isLaidOut() || motionView.isLayoutRequested()) {
            motionView.addOnLayoutChangeListener(new o());
        } else {
            restartMotion();
        }
    }

    public final void automaticPlay(Album autoPlayAlbum) {
        kotlin.jvm.internal.l.g(autoPlayAlbum, "autoPlayAlbum");
        E e10 = this.albumPageViewController;
        Bundle bundle = this.arguments;
        e10.getClass();
        CollectionItemView collectionItemView = autoPlayAlbum.toCollectionItemView(bundle);
        F9.a aVarG0 = E.G0(bundle);
        BaseActivity baseActivityK = e10.K();
        kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
        L0.N(collectionItemView, aVarG0, baseActivityK, false, null);
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Album album, Set<? extends String> set) {
        buildModels2(album, (Set<String>) set);
    }

    public final void clear() {
        this.callbacks = null;
    }

    public final void clearCachedHeader() {
        this.cachedHeader = null;
    }

    public final String constructTrackItemId(MediaEntity track) {
        kotlin.jvm.internal.l.g(track, "track");
        int instanceCount = getInstanceCount(track);
        return "albumItem:" + track.getId() + "-" + instanceCount + ":listItem";
    }

    public final Album getAlbum() {
        return this.album;
    }

    public final b getAlbumPresenter() {
        return this.albumPresenter;
    }

    public final MediaApiResponse getPageData() {
        return this.pageData;
    }

    public final void onActionButtonClicked(MediaEntity albumCollection, Integer launchMode) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady();
        }
        Objects.toString(albumCollection);
        if (albumCollection == null) {
            return;
        }
        MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD1 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD1).isReady()) {
            postError();
            return;
        }
        E e10 = this.albumPageViewController;
        Bundle bundle = new Bundle();
        bundle.putInt("launch_mode", launchMode != null ? launchMode.intValue() : 0);
        Unit unit = Unit.f62964a;
        e10.I0(albumCollection, bundle);
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        onSwipeItem(item, position);
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.albumPageViewController.X(item);
        } else {
            postError();
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mVisibilityTracker.a(recyclerView);
        removeModelBuildListener(this.mModelBuildLstnr);
        addModelBuildListener(this.mModelBuildLstnr);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (!isMediaLibraryReady() || item == null) {
            postError();
            return;
        }
        p089e.i iVar = this.context;
        if (C3427s.g(iVar instanceof BaseActivity ? (BaseActivity) iVar : null, item, this.launchMode == 1, true)) {
            return;
        }
        this.albumPageViewController.Y(item, null, false);
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mVisibilityTracker.c(recyclerView);
        removeModelBuildListener(this.mModelBuildLstnr);
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        onSwipeItem(item, position);
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.albumPageViewController.e0(item, this.album);
        } else {
            postError();
        }
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.c();
    }

    public final void restartMotion() {
        this.mVisibilityTracker.b();
        this.mVisibilityTracker.d(true);
    }

    public final void setAlbum(Album album) {
        this.album = album;
    }

    public final void setLaunchMode(int launchMode) {
        this.launchMode = launchMode;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            bundle.putInt("launchMode", launchMode);
        }
    }

    public final void setPageData(MediaApiResponse mediaApiResponse) {
        this.pageData = mediaApiResponse;
    }

    public final void setUpsellBannerTitle(String bannerTitle) {
        this.staticUpsellBannerTitle = bannerTitle;
    }

    public final void shareItem(Context context, CollectionItemView item, String shareTitle) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(shareTitle, "shareTitle");
        this.albumPageViewController.j0(context, item, shareTitle, null);
    }

    public final void showActionSheet(ActivityC2871t activity, CollectionItemView item, F9.a filter, boolean libraryMode) {
        kotlin.jvm.internal.l.g(activity, "activity");
        kotlin.jvm.internal.l.g(filter, "filter");
        ActionSheetDialogFragment.a aVar = new ActionSheetDialogFragment.a(item);
        aVar.f40750b = false;
        aVar.f40751c = filter;
        aVar.f40755g = libraryMode;
        aVar.f40753e = item;
        aVar.f40757i = true;
        ActionSheetDialogFragment actionSheetDialogFragmentD1 = ActionSheetDialogFragment.d1(aVar);
        actionSheetDialogFragmentD1.f40740c = this.albumPageViewController;
        actionSheetDialogFragmentD1.show(activity.M(), "actionsheet");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumPageController(p089e.i context, A a10, b albumPresenter, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle, C viewLifecycleOwner) {
        super(com.airbnb.epoxy.r.defaultModelBuildingHandler, C3240q.a());
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(albumPresenter, "albumPresenter");
        kotlin.jvm.internal.l.g(floatingElementsViewModel, "floatingElementsViewModel");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.context = context;
        this.callbacks = a10;
        this.albumPresenter = albumPresenter;
        this.floatingElementsViewModel = floatingElementsViewModel;
        this.arguments = bundle;
        this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_b_column_count);
        this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_c_column_count);
        E e10 = new E(context);
        A a11 = this.callbacks;
        p297o7.B b10 = a11 instanceof p297o7.B ? (p297o7.B) a11 : null;
        J9.a aVar = b10 != null ? b10.f66872d : null;
        if (aVar != null) {
            e10.f41695b = aVar;
        }
        this.albumPageViewController = e10;
        this.idsToIndex = new LinkedHashMap();
        this.mVisibilityTracker = new M();
        this.mMotionMgrRegistry = new Y7.b();
        this.mDuplicateIds = new LinkedHashMap();
        this.liveImageUrls = new MutableLiveData<>();
        this.mModelBuildLstnr = new n();
        this.endSpacing = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
        setDebugLoggingEnabled(true);
        viewLifecycleOwner.getLifecycle().a(new a(viewLifecycleOwner, this));
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(Album data, Set<String> data2) {
        if (data != null) {
            this.album = data;
            this.cachedHeader = buildHeaderModelInternal(data);
            buildModelsInternal(data);
        }
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$81(View view) {
    }
}
